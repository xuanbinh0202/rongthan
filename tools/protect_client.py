#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Rong Than Client Protect Tool V4
- Copy project dev sang project release riêng.
- Pack + mã hóa assets/resource thành 1 file rt_assets.pack.
- Xóa asset gốc trong bản release, giữ lại các file whitelist cần cho launcher.
- Patch loader Rms để đọc asset pack bằng hàm load asset có sẵn.
- Rename source code trong core/src trên bản release copy, rồi vẫn bật thêm ProGuard/R8.

Cách chạy từ thư mục gốc project:
    python tools/protect_client.py --output ../RongThanClient_PROTECTED --key "doi-key-rieng-cua-ban" --source-rename full

Sau đó build desktop:
    cd ../RongThanClient_PROTECTED
    gradlew.bat desktop:dist

File desktop obfuscate:
    desktop/build/libs/rongthan-obf.jar

Build Android release:
    gradlew.bat android:assembleRelease

Build / chạy iOS simulator:
    ./gradlew ios:launchIPhoneSimulator
"""
from __future__ import annotations

import argparse
import fnmatch
import hashlib
import os
import re
import shutil
import struct
import sys
import zlib
from dataclasses import dataclass
from pathlib import Path
from typing import Iterable

MAGIC = b"RTAP2\0\0\1"
PACK_NAME = "rt_assets.pack"
RUNTIME_KEY_MARK = "// <RT_PROTECT_RUNTIME>"

# Các file này được giữ raw vì launcher/manifest có thể gọi trực tiếp, không đi qua Rms.
DEFAULT_KEEP_RAW = [
    "logo_16.png",
    "logo_32.png",
    "logo_128.png",
]

EXCLUDE_COPY_DIRS = {
    ".git",
    ".gradle",
    ".idea/caches",
    "build",
    "core/build",
    "desktop/build",
    "android/build",
    "ios/build",
    "out",
}

EXCLUDE_COPY_FILES = {
    ".DS_Store",
    "launch4j.log",
}


def norm_rel(path: Path) -> str:
    return path.as_posix().replace("\\", "/").strip("/")


def fnv1a64(text: str) -> int:
    h = 0xCBF29CE484222325
    for b in text.encode("utf-8"):
        h ^= b
        h = (h * 0x100000001B3) & 0xFFFFFFFFFFFFFFFF
    return h


def seed_from_key(key: str) -> int:
    h = 2166136261
    for b in key.encode("utf-8"):
        h ^= b
        h = (h * 16777619) & 0xFFFFFFFF
    h ^= 0x9E3779B9
    if h == 0:
        h = 0x13579BDF
    return h & 0xFFFFFFFF


def xorshift_stream(data: bytes, seed: int, path_hash: int) -> bytes:
    x = (seed ^ (path_hash & 0xFFFFFFFF) ^ ((path_hash >> 32) & 0xFFFFFFFF) ^ 0xA5A5A5A5) & 0xFFFFFFFF
    if x == 0:
        x = 0x6D2B79F5
    out = bytearray(len(data))
    for i, b in enumerate(data):
        x ^= (x << 13) & 0xFFFFFFFF
        x ^= (x >> 17) & 0xFFFFFFFF
        x ^= (x << 5) & 0xFFFFFFFF
        out[i] = b ^ (x & 0xFF)
    return bytes(out)


@dataclass
class Entry:
    rel: str
    path_hash: int
    offset: int
    packed_len: int
    raw_len: int
    crc32: int


def should_exclude(rel: str, is_dir: bool) -> bool:
    r = rel.replace("\\", "/").strip("/")
    if not r:
        return False
    if is_dir:
        for d in EXCLUDE_COPY_DIRS:
            d = d.strip("/")
            if r == d or r.startswith(d + "/"):
                return True
    else:
        if Path(r).name in EXCLUDE_COPY_FILES:
            return True
    return False


def copy_project(src: Path, dst: Path) -> None:
    if dst.exists():
        shutil.rmtree(dst)
    dst.mkdir(parents=True, exist_ok=True)

    for root, dirs, files in os.walk(src):
        root_path = Path(root)
        rel_root = norm_rel(root_path.relative_to(src)) if root_path != src else ""
        dirs[:] = [d for d in dirs if not should_exclude(norm_rel((root_path / d).relative_to(src)), True)]
        for file_name in files:
            from_file = root_path / file_name
            rel = norm_rel(from_file.relative_to(src))
            if should_exclude(rel, False):
                continue
            to_file = dst / rel
            to_file.parent.mkdir(parents=True, exist_ok=True)
            shutil.copy2(from_file, to_file)


def iter_asset_files(resources_dir: Path, keep_raw: Iterable[str]) -> list[Path]:
    keep = {p.replace("\\", "/") for p in keep_raw}
    result = []
    for p in sorted(resources_dir.rglob("*")):
        if not p.is_file():
            continue
        rel = norm_rel(p.relative_to(resources_dir))
        if rel == PACK_NAME:
            continue
        if rel in keep:
            continue
        result.append(p)
    return result


def write_pack(resources_dir: Path, key: str, keep_raw: Iterable[str]) -> tuple[int, int, int]:
    files = iter_asset_files(resources_dir, keep_raw)
    seed = seed_from_key(key)
    entries: list[Entry] = []
    encrypted_blobs: list[bytes] = []
    offset = 0

    seen_hashes: dict[int, str] = {}
    for p in files:
        rel = norm_rel(p.relative_to(resources_dir))
        ph = fnv1a64(rel.lower())
        if ph in seen_hashes:
            raise RuntimeError(f"Hash trùng: {rel} và {seen_hashes[ph]}")
        seen_hashes[ph] = rel

        raw = p.read_bytes()
        comp = zlib.compress(raw, 9)
        enc = xorshift_stream(comp, seed, ph)
        entries.append(Entry(rel, ph, offset, len(enc), len(raw), zlib.crc32(raw) & 0xFFFFFFFF))
        encrypted_blobs.append(enc)
        offset += len(enc)

    index = bytearray()
    index += MAGIC
    index += struct.pack(">I", len(entries))
    # entry = hash(8) offset(8) packedLen(4) rawLen(4) crc32(4)
    for e in entries:
        index += struct.pack(">QQIII", e.path_hash, e.offset, e.packed_len, e.raw_len, e.crc32)

    pack = bytes(index) + b"".join(encrypted_blobs)
    (resources_dir / PACK_NAME).write_bytes(pack)

    for p in files:
        p.unlink()

    # Xóa thư mục rỗng sau khi đã pack.
    for d in sorted(resources_dir.rglob("*"), reverse=True):
        if d.is_dir():
            try:
                d.rmdir()
            except OSError:
                pass

    return len(entries), sum(e.raw_len for e in entries), len(pack)


def replace_between(text: str, start: str, end: str, replacement: str) -> str:
    s = text.find(start)
    e = text.find(end)
    if s >= 0 and e >= 0 and e > s:
        return text[:s] + start + "\n" + replacement.rstrip() + "\n" + end + text[e + len(end):]
    return text


def java_asset_pack(seed: int) -> str:
    # Seed được tách/xor nhẹ để không hiện nguyên key seed trong source.
    a = seed ^ 0x41C64E6D
    b = ((seed << 7) | (seed >> 25)) & 0xFFFFFFFF
    c = seed ^ a ^ b
    return f'''package com.Scripts.IOs;

import com.Scripts.Cores.Debug;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.zip.CRC32;
import java.util.zip.InflaterInputStream;

{RUNTIME_KEY_MARK}
public final class AssetPack {{
    private static final byte[] MAGIC = new byte[] {{ 'R', 'T', 'A', 'P', '2', 0, 0, 1 }};
    private static final String PACK_FILE = "resource/{PACK_NAME}";
    private static final int KEY_A = 0x{a:08X};
    private static final int KEY_B = 0x{b:08X};
    private static final int KEY_C = 0x{c:08X};

    private static final HashMap<Long, Entry> entries = new HashMap<Long, Entry>();
    private static byte[] packBytes;
    private static int dataStart;
    private static boolean loaded;
    private static boolean available;

    private AssetPack() {{
    }}

    public static FileHandle get(String fileName) {{
        ensureLoaded();
        if (!available) return null;
        String name = normalize(fileName);
        Entry e = entries.get(hash64(name.toLowerCase()));
        if (e == null) return null;

        // Backend âm thanh Android/iOS của LibGDX cần FileHandle thật từ backend.
        // FileHandle tự tạo chỉ hợp cho ảnh/data đọc bằng stream, không hợp cho Music/Sound.
        // Vì vậy các file âm thanh được giải mã ra cache local rồi trả về Gdx.files.local(...).
        if (needsRealFileHandle(name)) {{
            FileHandle real = extractToLocalFile(name, e);
            if (real != null && real.exists()) return real;
        }}

        return new AssetPackFileHandle(name, e);
    }}

    static FileHandle extractToLocalFile(String name, Entry e) {{
        try {{
            String normalized = normalize(name);
            String baseName = normalized;
            int idx = baseName.lastIndexOf('/');
            if (idx >= 0) baseName = baseName.substring(idx + 1);
            String safe = Long.toHexString(e.pathHash)
                    + "_" + Integer.toHexString(e.crc32)
                    + "_" + e.rawLen
                    + "_" + baseName.replaceAll("[^a-zA-Z0-9._-]", "_");
            FileHandle cache = Gdx.files.local("TanRongThan/_asset_cache/" + safe);
            if (!cache.exists() || cache.length() != e.rawLen) {{
                byte[] data = readEntry(e, normalized);
                if (data == null || data.length == 0) return null;
                cache.writeBytes(data, false);
            }}
            return cache;
        }} catch (Exception ex) {{
            Debug.Log(ex);
            return null;
        }}
    }}

    private static boolean needsRealFileHandle(String path) {{
        String p = normalize(path).toLowerCase();
        return p.endsWith(".wav") || p.endsWith(".mp3") || p.endsWith(".ogg");
    }}

    public static boolean exists(String fileName) {{
        ensureLoaded();
        if (!available) return false;
        return entries.containsKey(hash64(normalize(fileName).toLowerCase()));
    }}

    static byte[] readEntry(Entry e, String path) {{
        ensureLoaded();
        if (!available || e == null || packBytes == null) return null;
        try {{
            byte[] encrypted = new byte[e.packedLen];
            System.arraycopy(packBytes, dataStart + (int) e.offset, encrypted, 0, e.packedLen);
            byte[] compressed = crypt(encrypted, e.pathHash);
            ByteArrayOutputStream baos = new ByteArrayOutputStream(e.rawLen > 0 ? e.rawLen : 1024);
            InflaterInputStream in = new InflaterInputStream(new ByteArrayInputStream(compressed));
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {{
                baos.write(buf, 0, n);
            }}
            in.close();
            byte[] raw = baos.toByteArray();
            if (raw.length != e.rawLen) {{
                throw new RuntimeException("Sai kích thước asset: " + path);
            }}
            CRC32 crc = new CRC32();
            crc.update(raw);
            if (((int) crc.getValue()) != e.crc32) {{
                throw new RuntimeException("Sai CRC asset: " + path);
            }}
            return raw;
        }} catch (Exception ex) {{
            Debug.Log(ex);
            return null;
        }}
    }}

    private static void ensureLoaded() {{
        if (loaded) return;
        loaded = true;
        available = false;
        try {{
            FileHandle pack = Gdx.files.internal(PACK_FILE);
            if (pack == null || !pack.exists()) return;
            packBytes = pack.readBytes();
            if (packBytes == null || packBytes.length < MAGIC.length + 4) return;
            int pos = 0;
            for (int i = 0; i < MAGIC.length; i++) {{
                if (packBytes[pos++] != MAGIC[i]) return;
            }}
            int count = readInt(pos); pos += 4;
            for (int i = 0; i < count; i++) {{
                long hash = readLong(pos); pos += 8;
                long offset = readLong(pos); pos += 8;
                int packedLen = readInt(pos); pos += 4;
                int rawLen = readInt(pos); pos += 4;
                int crc = readInt(pos); pos += 4;
                entries.put(hash, new Entry(hash, offset, packedLen, rawLen, crc));
            }}
            dataStart = pos;
            available = true;
        }} catch (Exception ex) {{
            Debug.Log(ex);
            available = false;
            entries.clear();
            packBytes = null;
        }}
    }}

    private static int getSeed() {{
        int b = (KEY_B >>> 7) | (KEY_B << 25);
        return KEY_A ^ 0x41C64E6D;
    }}

    private static byte[] crypt(byte[] data, long pathHash) {{
        byte[] out = new byte[data.length];
        int x = getSeed() ^ (int) pathHash ^ (int) (pathHash >>> 32) ^ 0xA5A5A5A5;
        if (x == 0) x = 0x6D2B79F5;
        for (int i = 0; i < data.length; i++) {{
            x ^= x << 13;
            x ^= x >>> 17;
            x ^= x << 5;
            out[i] = (byte) (data[i] ^ (x & 0xFF));
        }}
        return out;
    }}

    private static String normalize(String path) {{
        if (path == null) return "";
        path = path.replace('\\\\', '/');
        while (path.startsWith("/")) path = path.substring(1);
        if (path.startsWith("resource/")) path = path.substring("resource/".length());
        return path;
    }}

    private static long hash64(String text) {{
        long h = 0xcbf29ce484222325L;
        for (int i = 0; i < text.length(); i++) {{
            char ch = text.charAt(i);
            if (ch <= 0x7F) {{
                h ^= ch;
                h *= 0x100000001b3L;
            }} else {{
                byte[] bs;
                try {{
                    bs = String.valueOf(ch).getBytes("UTF-8");
                }} catch (Exception ex) {{
                    bs = new byte[] {{ (byte) ch }};
                }}
                for (int j = 0; j < bs.length; j++) {{
                    h ^= (bs[j] & 0xFF);
                    h *= 0x100000001b3L;
                }}
            }}
        }}
        return h;
    }}

    private static int readInt(int p) {{
        return ((packBytes[p] & 255) << 24) | ((packBytes[p + 1] & 255) << 16) | ((packBytes[p + 2] & 255) << 8) | (packBytes[p + 3] & 255);
    }}

    private static long readLong(int p) {{
        return ((long)(packBytes[p] & 255) << 56)
                | ((long)(packBytes[p + 1] & 255) << 48)
                | ((long)(packBytes[p + 2] & 255) << 40)
                | ((long)(packBytes[p + 3] & 255) << 32)
                | ((long)(packBytes[p + 4] & 255) << 24)
                | ((long)(packBytes[p + 5] & 255) << 16)
                | ((long)(packBytes[p + 6] & 255) << 8)
                | ((long)(packBytes[p + 7] & 255));
    }}

    static final class Entry {{
        final long pathHash;
        final long offset;
        final int packedLen;
        final int rawLen;
        final int crc32;

        Entry(long pathHash, long offset, int packedLen, int rawLen, int crc32) {{
            this.pathHash = pathHash;
            this.offset = offset;
            this.packedLen = packedLen;
            this.rawLen = rawLen;
            this.crc32 = crc32;
        }}
    }}
}}
'''


def java_asset_pack_file_handle() -> str:
    return f'''package com.Scripts.IOs;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;

{RUNTIME_KEY_MARK}
public class AssetPackFileHandle extends FileHandle {{
    private final String assetPath;
    private final AssetPack.Entry entry;

    public AssetPackFileHandle(String assetPath, AssetPack.Entry entry) {{
        super(assetPath, Files.FileType.Internal);
        this.assetPath = assetPath;
        this.entry = entry;
    }}

    @Override
    public String path() {{
        return assetPath;
    }}

    @Override
    public String name() {{
        int idx = assetPath.lastIndexOf('/');
        return idx >= 0 ? assetPath.substring(idx + 1) : assetPath;
    }}

    @Override
    public boolean exists() {{
        return true;
    }}

    @Override
    public long length() {{
        return entry.rawLen;
    }}

    @Override
    public InputStream read() {{
        byte[] data = readBytes();
        if (data == null) data = new byte[0];
        return new ByteArrayInputStream(data);
    }}

    @Override
    public byte[] readBytes() {{
        return AssetPack.readEntry(entry, assetPath);
    }}

    /**
     * Một vài backend âm thanh/font của LibGDX cần java.io.File thật.
     * Khi gặp trường hợp đó, file sẽ được giải mã vào cache local của bản client release.
     */
    @Override
    public File file() {{
        try {{
            FileHandle cache = AssetPack.extractToLocalFile(assetPath, entry);
            if (cache != null) return cache.file();
        }} catch (Exception ex) {{
            // fallback bên dưới
        }}
        return super.file();
    }}
}}
'''


def patch_rms(project: Path) -> None:
    rms = project / "core/src/com/Scripts/IOs/Rms.java"
    text = rms.read_text(encoding="utf-8")

    # Patch các chỗ gọi thẳng Gdx.files.internal để đều đi qua GetInternal.
    text = text.replace('FileHandle internalFile = Gdx.files.internal("resource/" + path);', 'FileHandle internalFile = GetInternal(path);')

    old = '''    public static FileHandle GetInternal(String fileName) {
        if (fileHandlers.containsKey(fileName))
            return fileHandlers.Get(fileName);
        FileHandle file = Gdx.files.internal("resource/" + fileName);
        fileHandlers.put(fileName, file);
        return file;
    }'''
    new = '''    public static FileHandle GetInternal(String fileName) {
        String cacheKey = "internal:" + fileName;
        if (fileHandlers.containsKey(cacheKey))
            return fileHandlers.Get(cacheKey);

        FileHandle packed = AssetPack.get(fileName);
        if (packed != null && packed.exists()) {
            fileHandlers.put(cacheKey, packed);
            return packed;
        }

        FileHandle file = Gdx.files.internal("resource/" + fileName);
        fileHandlers.put(cacheKey, file);
        return file;
    }'''
    if old in text:
        text = text.replace(old, new)
    elif 'AssetPack.get(fileName)' not in text:
        raise RuntimeError("Không tìm thấy block Rms.GetInternal để patch")

    old_ext = '''    public static FileHandle GetExternal(String fileName) {
        if (fileHandlers.containsKey(fileName))
            return fileHandlers.Get(fileName);
        FileHandle file = Gdx.files.local(root + fileName);
        fileHandlers.put(fileName, file);
        return file;
    }'''
    new_ext = '''    public static FileHandle GetExternal(String fileName) {
        String cacheKey = "external:" + fileName;
        if (fileHandlers.containsKey(cacheKey))
            return fileHandlers.Get(cacheKey);
        FileHandle file = Gdx.files.local(root + fileName);
        fileHandlers.put(cacheKey, file);
        return file;
    }'''
    if old_ext in text:
        text = text.replace(old_ext, new_ext)

    rms.write_text(text, encoding="utf-8")


def patch_sound_manager(project: Path) -> None:
    sound = project / "core/src/com/Scripts/Models/SoundMn.java"
    if not sound.exists():
        return
    text = sound.read_text(encoding="utf-8")
    if "import com.Scripts.Cores.Debug;" not in text:
        text = text.replace("import com.Scripts.Commons.Utils;\n", "import com.Scripts.Commons.Utils;\nimport com.Scripts.Cores.Debug;\n")

    old_load = """    public static void Load() {
        soundBGLoop = Gdx.audio.newMusic(
                Rms.GetInternal("Sounds/train.wav")
        );
        soundBGLoop.setLooping(true);

        sounds = new Sound[SOUND_COUNT];
        for (int i = 0; i < SOUND_COUNT; i++) {
            loadSound("Sounds/" + i + ".wav", i);
        }
    }

    private static void loadSound(String filename, int pos) {
        sounds[pos] = Gdx.audio.newSound(
                Rms.GetInternal(filename)
        );
    }"""
    new_load = """    public static void Load() {
        try {
            soundBGLoop = Gdx.audio.newMusic(
                    Rms.GetInternal("Sounds/train.wav")
            );
            if (soundBGLoop != null) {
                soundBGLoop.setLooping(true);
            }
        } catch (Exception ex) {
            Debug.Log(ex);
            soundBGLoop = null;
        }

        sounds = new Sound[SOUND_COUNT];
        for (int i = 0; i < SOUND_COUNT; i++) {
            loadSound("Sounds/" + i + ".wav", i);
        }
    }

    private static void loadSound(String filename, int pos) {
        try {
            FileHandle file = Rms.GetInternal(filename);
            if (file != null && file.exists()) {
                sounds[pos] = Gdx.audio.newSound(file);
            }
        } catch (Exception ex) {
            Debug.Log(ex);
            sounds[pos] = null;
        }
    }"""
    if old_load in text:
        text = text.replace(old_load, new_load)
        if "import com.badlogic.gdx.files.FileHandle;" not in text:
            text = text.replace("import com.badlogic.gdx.audio.Sound;\n", "import com.badlogic.gdx.audio.Sound;\nimport com.badlogic.gdx.files.FileHandle;\n")

    old_stop_all = """    public static void stopAll() {
        stopSoundBgr();
        for (Sound s : sounds) {
            if (s != null) {
                s.stop();
            }
        }
    }"""
    new_stop_all = """    public static void stopAll() {
        stopSoundBgr();
        if (sounds == null) return;
        for (Sound s : sounds) {
            if (s != null) {
                s.stop();
            }
        }
    }"""
    text = text.replace(old_stop_all, new_stop_all)

    old_play = """    public static void playSound(int id, float volume) {
        if (isNotPlay || !isPlay) return;
        if (id < 0 || id >= sounds.length) return;

        Sound s = sounds[id];
        if (s != null) {
            s.play(volume);
        }
    }"""
    new_play = """    public static void playSound(int id, float volume) {
        if (isNotPlay || !isPlay || sounds == null) return;
        if (id < 0 || id >= sounds.length) return;

        Sound s = sounds[id];
        if (s != null) {
            s.play(volume);
        }
    }"""
    text = text.replace(old_play, new_play)

    old_dispose = """    public static void dispose() {
        if (soundBGLoop != null) {
            soundBGLoop.dispose();
        }
        for (Sound s : sounds) {
            if (s != null) {
                s.dispose();
            }
        }
    }"""
    new_dispose = """    public static void dispose() {
        if (soundBGLoop != null) {
            soundBGLoop.dispose();
        }
        if (sounds == null) return;
        for (Sound s : sounds) {
            if (s != null) {
                s.dispose();
            }
        }
    }"""
    text = text.replace(old_dispose, new_dispose)

    sound.write_text(text, encoding="utf-8")


def patch_ios_compat(project: Path) -> None:
    """Vá các điểm dễ làm RoboVM/iOS lỗi phantom class hoặc warning runtime."""
    mysystem = project / "core/src/com/Scripts/Cores/MySystem.java"
    if mysystem.exists():
        text = mysystem.read_text(encoding="utf-8")
        text = text.replace("import java.time.Instant;\n", "")
        text = text.replace("import java.time.LocalDateTime;\n", "")
        text = text.replace("import java.time.ZoneId;\n", "")
        text = text.replace("import java.time.format.DateTimeFormatter;\n", "")
        text = text.replace("import java.util.Base64;\n", "")
        if "import java.text.SimpleDateFormat;" not in text:
            text = text.replace("import java.security.MessageDigest;\n", "import java.security.MessageDigest;\nimport java.text.SimpleDateFormat;\nimport java.util.Date;\n")
        if "import com.badlogic.gdx.utils.Base64Coder;" not in text:
            text = text.replace("import com.badlogic.gdx.utils.TimeUtils;\n", "import com.badlogic.gdx.utils.TimeUtils;\nimport com.badlogic.gdx.utils.Base64Coder;\n")
        old_time = """    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern(\"HH:mm\");

    public static String toHHmm(long timeMillis) {
        LocalDateTime dt = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(timeMillis),
                ZoneId.systemDefault()
        );
        return dt.format(HH_MM);
    }"""
        new_time = """    public static String toHHmm(long timeMillis) {
        try {
            return new SimpleDateFormat(\"HH:mm\").format(new Date(timeMillis));
        } catch (Exception e) {
            return \"00:00\";
        }
    }"""
        text = text.replace(old_time, new_time)
        text = text.replace("return Base64.getEncoder().encodeToString(encrypted);", "return String.valueOf(Base64Coder.encode(encrypted));")
        text = text.replace("byte[] encrypted = Base64.getDecoder().decode(text);", "byte[] encrypted = Base64Coder.decode(text);")
        mysystem.write_text(text, encoding="utf-8")

    utils = project / "core/src/com/Scripts/Commons/Utils.java"
    if utils.exists():
        text = utils.read_text(encoding="utf-8")
        text = text.replace("import java.util.Base64;\n", "")
        if "import com.badlogic.gdx.utils.Base64Coder;" not in text:
            text = text.replace("import com.Scripts.Cores.MyRandom;\n", "import com.Scripts.Cores.MyRandom;\nimport com.badlogic.gdx.utils.Base64Coder;\n")
        text = text.replace("byte[] combined = Base64.getDecoder().decode(tokenBase64);", "byte[] combined = Base64Coder.decode(tokenBase64);")
        utils.write_text(text, encoding="utf-8")

    # Info.plist đã có MinimumOSVersion=11.0 trong project gốc, giữ chắc lại để khỏi bị mất khi copy.
    plist = project / "ios/Info.plist"
    if plist.exists():
        text = plist.read_text(encoding="utf-8")
        if "<key>MinimumOSVersion</key>" not in text:
            text = text.replace("<key>UIStatusBarHidden</key>\n    <true/>", "<key>UIStatusBarHidden</key>\n    <true/>\n    <key>MinimumOSVersion</key>\n    <string>11.0</string>")
        else:
            text = re.sub(r"(<key>MinimumOSVersion</key>\s*<string>)[^<]+(</string>)", r"\g<1>11.0\2", text)
        plist.write_text(text, encoding="utf-8")

    # Thêm vài option tiện chạy simulator 64-bit; vẫn có thể override bằng -P trên lệnh Gradle.
    gp = project / "gradle.properties"
    old = gp.read_text(encoding="utf-8") if gp.exists() else ""
    lines = old.splitlines()
    def ensure_prop(key: str, value: str):
        nonlocal lines
        if not any(line.strip().startswith(key + "=") for line in lines):
            lines.append(f"{key}={value}")
    gp.write_text("\n".join(lines).rstrip() + "\n", encoding="utf-8")

def patch_gradle(project: Path) -> None:
    desktop = project / "desktop/build.gradle"
    text = desktop.read_text(encoding="utf-8")
    if "printconfiguration" not in text:
        text = text.replace(
            '    printmapping "$buildDir/outputs/proguard/mapping.txt"\n}',
            '    printmapping "$buildDir/outputs/proguard/mapping.txt"\n    printconfiguration "$buildDir/outputs/proguard/configuration.txt"\n}'
        )
    desktop.write_text(text, encoding="utf-8")

    android = project / "android/build.gradle"
    text = android.read_text(encoding="utf-8")
    text = text.replace(
        '''        release {
            minifyEnabled false
            signingConfig signingConfigs.release
        }''',
        '''        release {
            minifyEnabled true
            shrinkResources false
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
            signingConfig signingConfigs.release
        }'''
    )
    android.write_text(text, encoding="utf-8")

    rules = project / "android/proguard-rules.pro"
    if not rules.exists():
        rules.write_text('''# Giữ launcher Android vì Manifest cần gọi đúng tên class.
-keep class com.Scripts.AndroidLauncher { *; }

# Giữ enum helpers.
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# LibGDX/backend/native.
-keep class com.badlogic.gdx.** { *; }
-dontwarn com.badlogic.gdx.**
-dontwarn org.lwjgl.**
-dontwarn com.apple.**

# Vẫn rename code game/core, nhưng hạn chế optimize để tránh lỗi runtime khó debug.
-dontoptimize
-allowaccessmodification
-adaptclassstrings
-overloadaggressively
-renamesourcefileattribute SourceFile
-keepattributes Signature,InnerClasses,EnclosingMethod,*Annotation*
''', encoding="utf-8")


# =========================
# Source-level renamer
# =========================
JAVA_KEYWORDS = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
    "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
    "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
    "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp", "super",
    "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void", "volatile", "while",
    "true", "false", "null"
}

# Những tên này không rename ở source-level để tránh đụng framework, Java/LibGDX, manifest, override callback,
# collection API, hoặc các tên quá chung dễ làm vỡ code khi không có Java AST đầy đủ.
KEEP_IDENTIFIERS = JAVA_KEYWORDS | {
    # Android/desktop/iOS launchers và callback framework
    "main", "onCreate", "create", "resize", "render", "pause", "resume", "dispose",
    "keyDown", "keyUp", "keyTyped", "touchDown", "touchUp", "touchCancelled", "touchDragged",
    "mouseMoved", "scrolled", "run", "compareTo", "equals", "hashCode", "toString", "clone", "finalize",
    # Java/collections/FileHandle hay bị gọi trên object ngoài core
    "get", "set", "put", "add", "remove", "clear", "size", "length", "exists", "read", "write", "close",
    "path", "name", "file", "readBytes", "writeBytes", "containsKey", "contains", "indexOf", "isEmpty",
    "iterator", "next", "hasNext", "valueOf", "values", "ordinal", "compare", "sort", "start", "stop",
    # tên ngắn/chung
    "i", "j", "k", "x", "y", "w", "h", "dx", "dy", "id", "to", "in", "ex", "e", "g", "p", "b",
    "mx", "my", "rx", "ry", "sx", "sy", "px", "py", "vx", "vy", "tx", "ty",
    # type/phổ biến
    "String", "Object", "Class", "Exception", "RuntimeException", "Thread", "Runnable", "Math", "System",
    "File", "InputStream", "OutputStream", "ByteArrayInputStream", "ByteArrayOutputStream", "HashMap", "Map",
    "ArrayList", "List", "Vector", "Random", "CRC32", "InflaterInputStream", "FileHandle", "Gdx",
    # LibGDX/Java external class names thường xuất hiện trong import/type; không rename source-level.
    "Application", "ApplicationAdapter", "InputProcessor", "Input", "Files", "Color", "Texture", "TextureRegion",
    "SpriteBatch", "GlyphLayout", "BitmapFont", "FreeTypeFontGenerator", "Pixmap", "Vector2", "Vector3",
    "Rectangle", "Matrix4", "Sound", "Music", "Preferences", "LwjglApplication", "LwjglApplicationConfiguration",
    "AndroidApplication", "AndroidApplicationConfiguration", "IOSApplication", "IOSApplicationConfiguration",
    "DateTimeFormatter", "Instant", "LocalDateTime", "ZoneId", "Closeable", "IOException", "DataInputStream",
    "DataOutputStream", "BufferedReader", "InputStreamReader", "URL", "HttpURLConnection", "Cipher",
    "SecretKeySpec", "IvParameterSpec", "Base64", "Collections", "Comparator", "Arrays", "Objects",
    "Entry", "Viewport", "FillViewport", "ScreenViewport", "FitViewport", "time", "width", "height",
    "input", "graphics", "app", "audio", "files", "net", "gl", "gl20", "cache", "options", "effects",
    "readInt", "readShort", "readByte", "readUnsignedByte", "readUTF", "readBoolean", "readLong", "readFloat",
    "writeInt", "writeShort", "writeByte", "writeUTF", "writeBoolean", "writeLong", "writeFloat",
    "max", "min", "abs", "round", "floor", "ceil", "sin", "cos", "atan2",
}

METHOD_FORCE_KEEP = KEEP_IDENTIFIERS | {
    # Các API custom dạng collection/tên chung đang giống Java API; giữ lại để tránh replace nhầm external call.
    "Add", "AddRange", "Clear", "Contains", "ContainsKey", "Count", "ElementAt", "Get", "IndexOf", "Insert",
    "KeyAt", "Remove", "RemoveAt", "Reverse", "ToArray", "TryGetValue",
    # Các callback interface/game loop dễ liên kết override nội bộ nhiều class; vẫn có thể để ProGuard rename bytecode sau.
    "Paint", "Update", "IsClear", "PerformAction", "PointerClicked", "PointerReleased", "PointerMove",
    "KeyPress", "Close", "Init", "Exit",
}

IDENT_RE = re.compile(r"[A-Za-z_$][A-Za-z0-9_$]*")
CLASS_DECL_RE = re.compile(r"\b(?:public|protected|private|abstract|final|static|strictfp|\s)*\b(class|interface|enum)\s+([A-Za-z_$][A-Za-z0-9_$]*)")
METHOD_DECL_RE = re.compile(
    r"((?:@[A-Za-z_$][\w$]*(?:\([^)]*\))?\s*)*"
    r"(?:(?:public|protected|private|static|final|native|synchronized|abstract|strictfp)\s+)*)"
    r"(?:<[^;{}()]*>\s*)?"
    r"[A-Za-z_$][A-Za-z0-9_$<>\[\].?,\s]*\s+"
    r"([A-Za-z_$][A-Za-z0-9_$]*)\s*\(",
    re.MULTILINE,
)


def java_code_mask(text: str) -> str:
    """Giữ nguyên độ dài text nhưng thay string/comment bằng khoảng trắng để regex không bắt nhầm."""
    out = list(text)
    i = 0
    n = len(text)
    state = "code"
    while i < n:
        ch = text[i]
        if state == "code":
            if ch == '"':
                out[i] = ' '
                i += 1
                state = "string"
                continue
            if ch == "'":
                out[i] = ' '
                i += 1
                state = "char"
                continue
            if ch == '/' and i + 1 < n and text[i + 1] == '/':
                out[i] = out[i + 1] = ' '
                i += 2
                state = "line_comment"
                continue
            if ch == '/' and i + 1 < n and text[i + 1] == '*':
                out[i] = out[i + 1] = ' '
                i += 2
                state = "block_comment"
                continue
            i += 1
            continue
        if state == "string":
            out[i] = ' '
            if ch == '\\' and i + 1 < n:
                out[i + 1] = ' '
                i += 2
                continue
            if ch == '"':
                state = "code"
            i += 1
            continue
        if state == "char":
            out[i] = ' '
            if ch == '\\' and i + 1 < n:
                out[i + 1] = ' '
                i += 2
                continue
            if ch == "'":
                state = "code"
            i += 1
            continue
        if state == "line_comment":
            if ch == '\n':
                state = "code"
            else:
                out[i] = ' '
            i += 1
            continue
        if state == "block_comment":
            out[i] = ' '
            if ch == '*' and i + 1 < n and text[i + 1] == '/':
                out[i + 1] = ' '
                i += 2
                state = "code"
            else:
                i += 1
            continue
    return ''.join(out)


def previous_non_space(text: str, idx: int) -> str:
    while idx >= 0 and text[idx].isspace():
        idx -= 1
    return text[idx] if idx >= 0 else ''


def next_non_space(text: str, idx: int) -> str:
    n = len(text)
    while idx < n and text[idx].isspace():
        idx += 1
    return text[idx] if idx < n else ''


def obf_name(prefix: str, old: str, index: int, seed: int, used: set[str]) -> str:
    base = f"{seed:08x}:{prefix}:{index}:{old}".encode("utf-8", "ignore")
    digest = hashlib.sha1(base).hexdigest()
    # Luôn bắt đầu bằng chữ để Java hợp lệ.
    name = f"{prefix}_{digest[:10]}"
    k = 0
    while name in used or name in JAVA_KEYWORDS:
        k += 1
        name = f"{prefix}_{digest[:8]}_{k}"
    used.add(name)
    return name


def should_rename_identifier(name: str, min_len: int = 3) -> bool:
    if not name or name in KEEP_IDENTIFIERS or name in JAVA_KEYWORDS:
        return False
    if len(name) < min_len:
        return False
    if name.startswith("_") or name.startswith("$"):
        return False
    return True


def collect_core_classes(core_src: Path) -> dict[str, str]:
    names: list[str] = []
    for p in sorted(core_src.rglob("*.java")):
        masked = java_code_mask(p.read_text(encoding="utf-8", errors="ignore"))
        for m in CLASS_DECL_RE.finditer(masked):
            name = m.group(2)
            if should_rename_identifier(name, 2):
                names.append(name)
    names = sorted(set(names))
    used = set(names) | set(KEEP_IDENTIFIERS)
    return {old: obf_name("C", old, i, 0xC0DEC0DE, used) for i, old in enumerate(names)}


def is_override_before(masked: str, start: int) -> bool:
    cut = max(masked.rfind(";", 0, start), masked.rfind("{", 0, start), masked.rfind("}", 0, start), masked.rfind("\n\n", 0, start))
    snippet = masked[cut + 1:start]
    return "@Override" in snippet


def collect_core_methods(core_src: Path, class_names: set[str]) -> dict[str, str]:
    names: list[str] = []
    for p in sorted(core_src.rglob("*.java")):
        text = p.read_text(encoding="utf-8", errors="ignore")
        masked = java_code_mask(text)
        for m in METHOD_DECL_RE.finditer(masked):
            name = m.group(2)
            if name in class_names or name in METHOD_FORCE_KEEP or name in KEEP_IDENTIFIERS:
                continue
            if is_override_before(masked, m.start()):
                continue
            # Tránh bắt nhầm if/for/while/switch/catch/super/new.
            name_start = m.start(2)
            prev = masked[max(0, name_start - 20):name_start]
            if re.search(r"\b(new|if|for|while|switch|catch|return|throw)\s*$", prev):
                continue
            # Source-level method rename chỉ đổi hàm custom viết hoa để tránh đụng API ngoài như getTexture/readInt/currentTimeMillis.
            # Các hàm camelCase/lowercase còn lại vẫn được ProGuard/R8 rename ở bytecode release.
            if not name[:1].isupper():
                continue
            if should_rename_identifier(name, 3):
                names.append(name)
    names = sorted(set(names))
    used = set(names) | set(KEEP_IDENTIFIERS)
    return {old: obf_name("m", old, i, 0x51A7E123, used) for i, old in enumerate(names)}


def split_vars_from_decl(decl: str) -> list[str]:
    # Nhận dạng tên biến trong khai báo đơn giản: Type a; Type a = ...; Type a, b;
    # Không cố parse initializer phức tạp có dấu phẩy trong method call.
    decl = decl.strip().rstrip(';').strip()
    decl = re.sub(r"\b(final|volatile|transient|static|public|protected|private)\b", " ", decl)
    decl = re.sub(r"\s+", " ", decl).strip()
    if not decl:
        return []
    # bỏ annotation nếu có
    decl = re.sub(r"@[A-Za-z_$][\w$]*(?:\([^)]*\))?", " ", decl).strip()
    parts = decl.split(None, 1)
    if len(parts) < 2:
        return []
    rest = parts[1]
    result = []
    # Chỉ lấy các segment đơn giản để tránh initializer có dấu phẩy.
    for seg in rest.split(','):
        seg = seg.strip()
        m = re.match(r"([A-Za-z_$][A-Za-z0-9_$]*)\b", seg)
        if m:
            result.append(m.group(1))
    return result



def find_matching_paren(masked: str, open_pos: int) -> int:
    depth = 0
    for i in range(open_pos, len(masked)):
        ch = masked[i]
        if ch == '(':
            depth += 1
        elif ch == ')':
            depth -= 1
            if depth == 0:
                return i
    return -1

def collect_file_variables(masked: str) -> set[str]:
    vars_found: set[str] = set()
    # Tham số method declaration. Không quét tất cả dấu ngoặc để tránh bắt nhầm method call/new Color(...).
    for m in METHOD_DECL_RE.finditer(masked):
        name_start = m.start(2)
        prev = masked[max(0, name_start - 20):name_start]
        if re.search(r"\b(new|if|for|while|switch|catch|return|throw)\s*$", prev):
            continue
        open_pos = m.end() - 1
        close_pos = find_matching_paren(masked, open_pos)
        if close_pos < 0:
            continue
        inside = masked[open_pos + 1:close_pos]
        if not inside or any(k in inside for k in ["=", ";"]):
            continue
        for param in inside.split(','):
            param = param.strip()
            if not param or param in ("void",):
                continue
            param = re.sub(r"@[A-Za-z_$][\w$]*(?:\([^)]*\))?", " ", param)
            param = re.sub(r"\bfinal\b", " ", param).strip()
            mm = re.search(r"([A-Za-z_$][A-Za-z0-9_$]*)\s*(?:\[\s*\])?\s*$", param)
            if mm:
                vars_found.add(mm.group(1))
    # Khai báo local phổ biến: chỉ quét trong method body depth >= 2, không quét field ở class body.
    local_decl = re.compile(
        r"\b(?:final\s+)?(?:byte|short|int|long|float|double|boolean|char|String|Object|[A-Z][A-Za-z0-9_$]*(?:\s*<[^;{}()]*>)?(?:\s*\[\s*\])*)\s+"
        r"([A-Za-z_$][A-Za-z0-9_$]*)\b\s*(?==|;|,|:)")
    depth = 0
    for line in masked.splitlines():
        depth_before = depth
        if depth_before >= 2:
            for m in local_decl.finditer(line):
                vars_found.add(m.group(1))
        for ch in line:
            if ch == '{':
                depth += 1
            elif ch == '}':
                depth = max(0, depth - 1)
    # catch (Exception ex)
    for m in re.finditer(r"\bcatch\s*\([^)]*\s+([A-Za-z_$][A-Za-z0-9_$]*)\s*\)", masked):
        vars_found.add(m.group(1))
    return vars_found


def collect_core_fields_and_variables(core_src: Path) -> tuple[dict[str, str], dict[Path, dict[str, str]]]:
    field_names: set[str] = set()
    file_vars_raw: dict[Path, set[str]] = {}
    for p in sorted(core_src.rglob("*.java")):
        text = p.read_text(encoding="utf-8", errors="ignore")
        masked = java_code_mask(text)
        file_vars_raw[p] = collect_file_variables(masked)
        depth = 0
        for line in masked.splitlines():
            stripped = line.strip()
            depth_before = depth
            # Field thường nằm ngay trong class body. Bỏ line method/call.
            if depth_before == 1 and ";" in stripped and not stripped.startswith(("import ", "package ")):
                for n in split_vars_from_decl(stripped):
                    if should_rename_identifier(n, 3):
                        field_names.add(n)
            for ch in line:
                if ch == '{':
                    depth += 1
                elif ch == '}':
                    depth = max(0, depth - 1)
    used = set(field_names) | set(KEEP_IDENTIFIERS)
    field_map = {old: obf_name("f", old, i, 0xF13D2026, used) for i, old in enumerate(sorted(field_names)) if should_rename_identifier(old, 3)}

    file_var_maps: dict[Path, dict[str, str]] = {}
    for pi, (p, raw) in enumerate(file_vars_raw.items()):
        names = sorted(n for n in raw if should_rename_identifier(n, 3) and n not in field_map)
        used_local = set(names) | set(KEEP_IDENTIFIERS) | set(field_map.values())
        file_var_maps[p] = {old: obf_name("v", old, pi * 10000 + i, 0xA11CE123, used_local) for i, old in enumerate(names)}
    return field_map, file_var_maps


def replace_code_identifiers(text: str, global_map: dict[str, str], local_map: dict[str, str] | None = None) -> str:
    local_map = local_map or {}
    out: list[str] = []
    i = 0
    n = len(text)
    state = "code"
    code_buf: list[str] = []
    code_start = 0

    def flush_code(abs_end: int):
        nonlocal code_buf, code_start
        if not code_buf:
            return
        chunk = ''.join(code_buf)
        pieces = []
        last = 0
        for m in IDENT_RE.finditer(chunk):
            name = m.group(0)
            repl = None
            abs_s = code_start + m.start()
            abs_e = code_start + m.end()
            # Không đụng phần chữ trong numeric literal như 0xFF, 10L, 2f.
            if abs_s > 0 and (text[abs_s - 1].isdigit() or text[abs_s - 1] == '0'):
                pieces.append(chunk[last:m.end()])
                last = m.end()
                continue
            if name in global_map:
                repl = global_map[name]
            elif name in local_map:
                prev = previous_non_space(text, abs_s - 1)
                nxt = next_non_space(text, abs_e)
                # Local chỉ đổi khi không phải property/method access.
                if prev != '.' and nxt != '(':
                    repl = local_map[name]
            if repl:
                pieces.append(chunk[last:m.start()])
                pieces.append(repl)
                last = m.end()
        pieces.append(chunk[last:])
        out.append(''.join(pieces))
        code_buf = []
        code_start = abs_end

    while i < n:
        ch = text[i]
        if state == "code":
            if ch == '"':
                flush_code(i)
                out.append(ch)
                i += 1
                state = "string"
                continue
            if ch == "'":
                flush_code(i)
                out.append(ch)
                i += 1
                state = "char"
                continue
            if ch == '/' and i + 1 < n and text[i + 1] == '/':
                flush_code(i)
                out.append(text[i:i+2])
                i += 2
                state = "line_comment"
                continue
            if ch == '/' and i + 1 < n and text[i + 1] == '*':
                flush_code(i)
                out.append(text[i:i+2])
                i += 2
                state = "block_comment"
                continue
            if not code_buf:
                code_start = i
            code_buf.append(ch)
            i += 1
            continue
        if state == "string":
            out.append(ch)
            if ch == '\\' and i + 1 < n:
                out.append(text[i + 1])
                i += 2
                continue
            if ch == '"':
                state = "code"
            i += 1
            continue
        if state == "char":
            out.append(ch)
            if ch == '\\' and i + 1 < n:
                out.append(text[i + 1])
                i += 2
                continue
            if ch == "'":
                state = "code"
            i += 1
            continue
        if state == "line_comment":
            out.append(ch)
            if ch == '\n':
                state = "code"
            i += 1
            continue
        if state == "block_comment":
            out.append(ch)
            if ch == '*' and i + 1 < n and text[i + 1] == '/':
                out.append('/')
                i += 2
                state = "code"
            else:
                i += 1
            continue
    flush_code(n)
    return ''.join(out)




def collect_dot_access_names(java_file: Path) -> set[str]:
    masked = java_code_mask(java_file.read_text(encoding="utf-8", errors="ignore"))
    return set(re.findall(r"\.\s*([A-Za-z_$][A-Za-z0-9_$]*)", masked))

def collect_fields_in_file(java_file: Path) -> set[str]:
    text = java_file.read_text(encoding="utf-8", errors="ignore")
    masked = java_code_mask(text)
    fields: set[str] = set()
    depth = 0
    for line in masked.splitlines():
        stripped = line.strip()
        depth_before = depth
        if depth_before == 1 and ";" in stripped and not stripped.startswith(("import ", "package ")):
            for n in split_vars_from_decl(stripped):
                fields.add(n)
        for ch in line:
            if ch == '{':
                depth += 1
            elif ch == '}':
                depth = max(0, depth - 1)
    return fields

def rename_source_code(project: Path, level: str = "full") -> tuple[int, int, int, int]:
    """Rename source trên bản release copy. Không chạy trên bản dev gốc."""
    if level == "none":
        return (0, 0, 0, 0)
    core_src = project / "core/src"
    if not core_src.exists():
        raise RuntimeError("Không tìm thấy core/src để rename source")

    class_map = collect_core_classes(core_src)
    class_names = set(class_map.keys())
    method_map = collect_core_methods(core_src, class_names) if level in {"members", "full"} else {}
    method_map = {k: v for k, v in method_map.items() if k not in class_map and k not in KEEP_IDENTIFIERS}
    _field_map_raw, file_var_maps = collect_core_fields_and_variables(core_src) if level in {"members", "full"} else ({}, {})
    # Field source-level rename cần type resolver để tuyệt đối an toàn. Tool giữ field ở source để tránh vỡ reference
    # kiểu this.options / obj.options, và để ProGuard/R8 rename field trong bytecode khi build release.
    field_map = {}
    # Local map cũng không được đè class/method/field.
    cleaned_file_var_maps = {}
    blocked = set(class_map) | set(method_map) | set(field_map) | set(KEEP_IDENTIFIERS)
    for fp, mp in file_var_maps.items():
        file_fields = collect_fields_in_file(fp)
        dot_names = collect_dot_access_names(fp)
        cleaned_file_var_maps[fp] = {k: v for k, v in mp.items() if k not in blocked and k not in file_fields and k not in dot_names}
    file_var_maps = cleaned_file_var_maps

    global_map = {}
    global_map.update(field_map)
    global_map.update(method_map)
    global_map.update(class_map)

    # Replace trong tất cả source roots để DesktopLauncher/AndroidLauncher/IOSLauncher biết Main mới.
    source_roots = [project / "core/src", project / "desktop/src", project / "android/src", project / "ios/src"]
    changed_files = 0
    for root in source_roots:
        if not root.exists():
            continue
        for p in sorted(root.rglob("*.java")):
            old = p.read_text(encoding="utf-8", errors="ignore")
            lm = file_var_maps.get(p, {}) if level == "full" else {}
            new = replace_code_identifiers(old, global_map, lm)
            if new != old:
                p.write_text(new, encoding="utf-8")
                changed_files += 1

    # Đổi tên file .java trong core theo class map.
    renamed_files = 0
    for p in sorted(core_src.rglob("*.java"), reverse=True):
        old_name = p.stem
        if old_name in class_map:
            new_path = p.with_name(class_map[old_name] + ".java")
            if new_path != p:
                if new_path.exists():
                    raise RuntimeError(f"File rename bị trùng: {new_path}")
                p.rename(new_path)
                renamed_files += 1

    # Ghi mapping để bạn giữ riêng, không đưa người chơi.
    mapping = project / "tools/protect_source_mapping.txt"
    lines = [
        "# Mapping source-level rename. Giữ file này riêng, không gửi cho người chơi.",
        f"# level={level}",
        "",
        "[classes]",
    ]
    lines += [f"{k} -> {v}" for k, v in sorted(class_map.items())]
    lines += ["", "[methods]"]
    lines += [f"{k} -> {v}" for k, v in sorted(method_map.items())]
    lines += ["", "[fields]"]
    lines += [f"{k} -> {v}" for k, v in sorted(field_map.items())]
    lines += ["", "[locals_by_file]"]
    for p, mp in sorted(file_var_maps.items(), key=lambda x: str(x[0])):
        if not mp:
            continue
        rel = norm_rel(p.relative_to(project))
        lines.append(f"## {rel}")
        lines += [f"{k} -> {v}" for k, v in sorted(mp.items())]
    mapping.write_text("\n".join(lines) + "\n", encoding="utf-8")

    return (len(class_map), len(method_map), len(field_map), changed_files + renamed_files)


def write_runtime(project: Path, key: str) -> None:
    seed = seed_from_key(key)
    io_dir = project / "core/src/com/Scripts/IOs"
    (io_dir / "AssetPack.java").write_text(java_asset_pack(seed), encoding="utf-8")
    (io_dir / "AssetPackFileHandle.java").write_text(java_asset_pack_file_handle(), encoding="utf-8")
    patch_rms(project)
    patch_sound_manager(project)
    patch_ios_compat(project)
    patch_gradle(project)


def write_helpers(project: Path) -> None:
    (project / "tools").mkdir(parents=True, exist_ok=True)
    bat = project / "tools/protect_build.bat"
    bat.write_text(r'''@echo off
setlocal
cd /d "%~dp0\.."
set OUT=..\RongThanClient_PROTECTED
set KEY=doi-key-release-cua-ban
python tools\protect_client.py --output "%OUT%" --key "%KEY%"
if errorlevel 1 pause
pause
''', encoding="utf-8")

    sh = project / "tools/protect_build.sh"
    sh.write_text('''#!/usr/bin/env bash
set -e
cd "$(dirname "$0")/.."
OUT="../RongThanClient_PROTECTED"
KEY="doi-key-release-cua-ban"
python3 tools/protect_client.py --output "$OUT" --key "$KEY"
''', encoding="utf-8")
    try:
        sh.chmod(0o755)
    except Exception:
        pass

    readme = project / "tools/README_PROTECT_BUILD.md"
    readme.write_text('''# Tool đóng gói client release

## Mục tiêu

Tool này tạo một bản client release riêng, không đụng vào bản source dev chính.

Nó làm 5 việc:

1. Copy project sang thư mục release.
2. Rename source code trong `core/src` trên bản release copy: class/file/method/local variable. Field để ProGuard/R8 rename ở bytecode để tránh lỗi reference source.
3. Pack và mã hóa toàn bộ `assets/resource` thành `assets/resource/rt_assets.pack`.
4. Patch loader `Rms.GetInternal(...)` để asset cũ vẫn load bằng đường cũ, nhưng dữ liệu được đọc từ file pack.
5. Vẫn bật thêm obfuscation/rename bytecode cho desktop bằng ProGuard và Android release bằng R8/ProGuard.

## Cách chạy trên Windows

Mở CMD tại thư mục gốc project rồi chạy:

```bat
python tools/protect_client.py --output ../RongThanClient_PROTECTED --key "doi-key-rieng-cua-ban" --source-rename full
```

Hoặc sửa biến `KEY` trong:

```bat
tools/protect_build.bat
```

rồi double click file `.bat`.

## Build desktop release

```bat
cd ../RongThanClient_PROTECTED
gradlew.bat desktop:dist
```

File cần đưa người chơi:

```text
desktop/build/libs/rongthan-obf.jar
```

Mapping rename source nằm ở:

```text
tools/protect_source_mapping.txt
```

Mapping rename ProGuard nằm ở:

```text
desktop/build/outputs/proguard/mapping.txt
```

Giữ file mapping này riêng, không gửi cho người chơi.

## Build Android release

```bat
cd ../RongThanClient_PROTECTED
gradlew.bat android:assembleRelease
```

APK release nằm trong:

```text
android/build/outputs/apk/release/
```

## Lưu ý quan trọng

- Bản dev vẫn giữ code/asset gốc để chỉnh sửa bình thường.
- Bản release mở `core/src` ra sẽ thấy code đã được rename.
- Bản release chỉ còn `rt_assets.pack` và các logo launcher được whitelist.
- Không đổi tên asset path trong code. Các lệnh như `GameCanvas.LoadImage("imgAdd.png")`, `Rms.GetInternal("Sounds/1.wav")` vẫn chạy như cũ.
- V4 có fix cho Android/iOS audio: `.wav/.mp3/.ogg` được giải mã ra cache local rồi trả về `Gdx.files.local(...)`, tránh lỗi backend audio không nhận `FileHandle` tự tạo.
- V4 vá thêm iOS/RoboVM: bỏ `java.time.*` và `java.util.Base64` trong `MySystem/Utils`, thay bằng API hợp RoboVM/LibGDX hơn để hết cảnh báo phantom class.
- Nếu đổi key, phải tạo lại bản protected mới.
- `mapping.txt` dùng để debug crash bản release, tuyệt đối không public.
''', encoding="utf-8")


def verify_pack(resources_dir: Path, key: str) -> None:
    pack = resources_dir / PACK_NAME
    if not pack.exists():
        raise RuntimeError("Không tạo được file pack")
    if pack.stat().st_size < 16:
        raise RuntimeError("File pack quá nhỏ, có thể bị lỗi")


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description="Rong Than Client protect/release tool")
    parser.add_argument("--input", default=".", help="Thư mục project dev gốc")
    parser.add_argument("--output", required=True, help="Thư mục project release sẽ tạo")
    parser.add_argument("--key", required=True, help="Key mã hóa asset release")
    parser.add_argument("--keep-raw", action="append", default=[], help="Giữ thêm asset raw, path tương đối trong assets/resource")
    parser.add_argument("--source-rename", choices=["none", "classes", "members", "full"], default="full",
                        help="Rename source trong bản release copy. full = class/file + method + field + local variable")
    args = parser.parse_args(argv)

    src = Path(args.input).resolve()
    dst = Path(args.output).resolve()
    resources = src / "assets/resource"
    if not (src / "settings.gradle").exists() or not resources.exists():
        raise SystemExit("Sai thư mục input. Hãy chạy tại thư mục gốc project có settings.gradle và assets/resource")

    keep_raw = DEFAULT_KEEP_RAW + list(args.keep_raw)

    print(f"[1/6] Copy project: {src} -> {dst}")
    copy_project(src, dst)

    print("[2/6] Patch runtime loader + Gradle/iOS compatibility")
    write_runtime(dst, args.key)
    write_helpers(dst)

    print(f"[3/6] Rename source code trong core/src: {args.source_rename}")
    class_count, method_count, field_count, renamed_count = rename_source_code(dst, args.source_rename)

    print("[4/6] Pack + mã hóa assets/resource")
    count, raw_size, pack_size = write_pack(dst / "assets/resource", args.key, keep_raw)

    print("[5/6] Verify pack")
    verify_pack(dst / "assets/resource", args.key)

    print("[6/6] Hoàn tất")
    print(f"Source renamed: classes={class_count}, methods={method_count}, fields={field_count}, files_changed={renamed_count}")
    print(f"Asset packed: {count} files | raw={raw_size:,} bytes | pack={pack_size:,} bytes")
    print(f"Output: {dst}")
    print("Build desktop: gradlew.bat desktop:dist")
    print("Build Android:  gradlew.bat android:assembleRelease")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
