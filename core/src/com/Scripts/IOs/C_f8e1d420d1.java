package com.Scripts.IOs;

import com.Scripts.Cores.C_c1ab3d310e;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.zip.CRC32;
import java.util.zip.InflaterInputStream;

// <RT_PROTECT_RUNTIME>
public final class C_f8e1d420d1 {
    private static final byte[] MAGIC = new byte[] { 'R', 'T', 'A', 'P', '2', 0, 0, 1 };
    private static final String PACK_FILE = "resource/rt_assets.pack";
    private static final int KEY_A = 0x9BD14197;
    private static final int KEY_B = 0x0B87FD6D;
    private static final int KEY_C = 0x4A41B300;

    private static final HashMap<Long, Entry> entries = new HashMap<Long, Entry>();
    private static byte[] packBytes;
    private static int dataStart;
    private static boolean loaded;
    private static boolean available;

    private C_f8e1d420d1() {
    }

    public static FileHandle get(String v_2258d04e87) {
        ensureLoaded();
        if (!available) return null;
        String name = normalize(v_2258d04e87);
        Entry e = entries.get(hash64(name.toLowerCase()));
        if (e == null) return null;

        // Backend âm thanh Android/iOS của LibGDX cần FileHandle thật từ backend.
        // FileHandle tự tạo chỉ hợp cho ảnh/data đọc bằng stream, không hợp cho Music/Sound.
        // Vì vậy các file âm thanh được giải mã ra cache local rồi trả về Gdx.files.local(...).
        if (needsRealFileHandle(name)) {
            FileHandle v_44a271ded8 = extractToLocalFile(name, e);
            if (v_44a271ded8 != null && v_44a271ded8.exists()) return v_44a271ded8;
        }

        return new C_8210ead1c5(name, e);
    }

    static FileHandle extractToLocalFile(String name, Entry e) {
        try {
            String v_f066cf5090 = normalize(name);
            String v_55524c98c4 = v_f066cf5090;
            int v_437346fee2 = v_55524c98c4.lastIndexOf('/');
            if (v_437346fee2 >= 0) v_55524c98c4 = v_55524c98c4.substring(v_437346fee2 + 1);
            String v_0f8d5162f9 = Long.toHexString(e.pathHash)
                    + "_" + Integer.toHexString(e.crc32)
                    + "_" + e.rawLen
                    + "_" + v_55524c98c4.replaceAll("[^a-zA-Z0-9._-]", "_");
            FileHandle cache = Gdx.files.local("TanRongThan/_asset_cache/" + v_0f8d5162f9);
            if (!cache.exists() || cache.length() != e.rawLen) {
                byte[] data = readEntry(e, v_f066cf5090);
                if (data == null || data.length == 0) return null;
                cache.writeBytes(data, false);
            }
            return cache;
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            return null;
        }
    }

    private static boolean needsRealFileHandle(String path) {
        String p = normalize(path).toLowerCase();
        return p.endsWith(".wav") || p.endsWith(".mp3") || p.endsWith(".ogg");
    }

    public static boolean exists(String v_2258d04e87) {
        ensureLoaded();
        if (!available) return false;
        return entries.containsKey(hash64(normalize(v_2258d04e87).toLowerCase()));
    }

    static byte[] readEntry(Entry e, String path) {
        ensureLoaded();
        if (!available || e == null || packBytes == null) return null;
        try {
            byte[] encrypted = new byte[e.packedLen];
            System.arraycopy(packBytes, dataStart + (int) e.offset, encrypted, 0, e.packedLen);
            byte[] compressed = crypt(encrypted, e.pathHash);
            ByteArrayOutputStream v_d767be3534 = new ByteArrayOutputStream(e.rawLen > 0 ? e.rawLen : 1024);
            InflaterInputStream in = new InflaterInputStream(new ByteArrayInputStream(compressed));
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                v_d767be3534.write(buf, 0, n);
            }
            in.close();
            byte[] raw = v_d767be3534.toByteArray();
            if (raw.length != e.rawLen) {
                throw new RuntimeException("Sai kích thước asset: " + path);
            }
            CRC32 v_ab62a3c5dc = new CRC32();
            v_ab62a3c5dc.update(raw);
            if (((int) v_ab62a3c5dc.getValue()) != e.crc32) {
                throw new RuntimeException("Sai CRC asset: " + path);
            }
            return raw;
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            return null;
        }
    }

    private static void ensureLoaded() {
        if (loaded) return;
        loaded = true;
        available = false;
        try {
            FileHandle v_2448537cba = Gdx.files.internal(PACK_FILE);
            if (v_2448537cba == null || !v_2448537cba.exists()) return;
            packBytes = v_2448537cba.readBytes();
            if (packBytes == null || packBytes.length < MAGIC.length + 4) return;
            int v_b67634e1cf = 0;
            for (int i = 0; i < MAGIC.length; i++) {
                if (packBytes[v_b67634e1cf++] != MAGIC[i]) return;
            }
            int count = readInt(v_b67634e1cf); v_b67634e1cf += 4;
            for (int i = 0; i < count; i++) {
                long v_7e895d245e = readLong(v_b67634e1cf); v_b67634e1cf += 8;
                long offset = readLong(v_b67634e1cf); v_b67634e1cf += 8;
                int packedLen = readInt(v_b67634e1cf); v_b67634e1cf += 4;
                int rawLen = readInt(v_b67634e1cf); v_b67634e1cf += 4;
                int v_ab62a3c5dc = readInt(v_b67634e1cf); v_b67634e1cf += 4;
                entries.put(v_7e895d245e, new Entry(v_7e895d245e, offset, packedLen, rawLen, v_ab62a3c5dc));
            }
            dataStart = v_b67634e1cf;
            available = true;
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            available = false;
            entries.clear();
            packBytes = null;
        }
    }

    private static int getSeed() {
        int b = (KEY_B >>> 7) | (KEY_B << 25);
        return KEY_A ^ 0x41C64E6D;
    }

    private static byte[] crypt(byte[] data, long pathHash) {
        byte[] out = new byte[data.length];
        int x = getSeed() ^ (int) pathHash ^ (int) (pathHash >>> 32) ^ 0xA5A5A5A5;
        if (x == 0) x = 0x6D2B79F5;
        for (int i = 0; i < data.length; i++) {
            x ^= x << 13;
            x ^= x >>> 17;
            x ^= x << 5;
            out[i] = (byte) (data[i] ^ (x & 0xFF));
        }
        return out;
    }

    private static String normalize(String path) {
        if (path == null) return "";
        path = path.replace('\\', '/');
        while (path.startsWith("/")) path = path.substring(1);
        if (path.startsWith("resource/")) path = path.substring("resource/".length());
        return path;
    }

    private static long hash64(String text) {
        long h = 0xcbf29ce484222325L;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch <= 0x7F) {
                h ^= ch;
                h *= 0x100000001b3L;
            } else {
                byte[] bs;
                try {
                    bs = String.valueOf(ch).getBytes("UTF-8");
                } catch (Exception ex) {
                    bs = new byte[] { (byte) ch };
                }
                for (int j = 0; j < bs.length; j++) {
                    h ^= (bs[j] & 0xFF);
                    h *= 0x100000001b3L;
                }
            }
        }
        return h;
    }

    private static int readInt(int p) {
        return ((packBytes[p] & 255) << 24) | ((packBytes[p + 1] & 255) << 16) | ((packBytes[p + 2] & 255) << 8) | (packBytes[p + 3] & 255);
    }

    private static long readLong(int p) {
        return ((long)(packBytes[p] & 255) << 56)
                | ((long)(packBytes[p + 1] & 255) << 48)
                | ((long)(packBytes[p + 2] & 255) << 40)
                | ((long)(packBytes[p + 3] & 255) << 32)
                | ((long)(packBytes[p + 4] & 255) << 24)
                | ((long)(packBytes[p + 5] & 255) << 16)
                | ((long)(packBytes[p + 6] & 255) << 8)
                | ((long)(packBytes[p + 7] & 255));
    }

    static final class Entry {
        final long pathHash;
        final long offset;
        final int packedLen;
        final int rawLen;
        final int crc32;

        Entry(long pathHash, long offset, int packedLen, int rawLen, int crc32) {
            this.pathHash = pathHash;
            this.offset = offset;
            this.packedLen = packedLen;
            this.rawLen = rawLen;
            this.crc32 = crc32;
        }
    }
}
