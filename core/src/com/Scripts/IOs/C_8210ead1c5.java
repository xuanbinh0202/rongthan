package com.Scripts.IOs;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;

// <RT_PROTECT_RUNTIME>
public class C_8210ead1c5 extends FileHandle {
    private final String assetPath;
    private final C_f8e1d420d1.Entry entry;

    public C_8210ead1c5(String assetPath, C_f8e1d420d1.Entry entry) {
        super(assetPath, Files.FileType.Internal);
        this.assetPath = assetPath;
        this.entry = entry;
    }

    @Override
    public String path() {
        return assetPath;
    }

    @Override
    public String name() {
        int v_d8ccfc09e7 = assetPath.lastIndexOf('/');
        return v_d8ccfc09e7 >= 0 ? assetPath.substring(v_d8ccfc09e7 + 1) : assetPath;
    }

    @Override
    public boolean exists() {
        return true;
    }

    @Override
    public long length() {
        return entry.rawLen;
    }

    @Override
    public InputStream read() {
        byte[] data = readBytes();
        if (data == null) data = new byte[0];
        return new ByteArrayInputStream(data);
    }

    @Override
    public byte[] readBytes() {
        return C_f8e1d420d1.readEntry(entry, assetPath);
    }

    /**
     * Một vài backend âm thanh/font của LibGDX cần java.io.File thật.
     * Khi gặp trường hợp đó, file sẽ được giải mã vào cache local của bản client release.
     */
    @Override
    public File file() {
        try {
            FileHandle cache = C_f8e1d420d1.extractToLocalFile(assetPath, entry);
            if (cache != null) return cache.file();
        } catch (Exception ex) {
            // fallback bên dưới
        }
        return super.file();
    }
}
