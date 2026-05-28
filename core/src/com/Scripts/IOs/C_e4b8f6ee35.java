package com.Scripts.IOs;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.Networks.C_86e622d440;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

public class C_e4b8f6ee35 {
    private final static String root = "TanRongThan/";
    private final static C_0a98f7f7c1<String, FileHandle> fileHandlers = new C_0a98f7f7c1<>();

    public static void m_0fe31a47dc(String v_fdb2fead5b, byte[] data) {
        v_fdb2fead5b = C_d5b16f76be.m_98148aa4d5(C_d5b16f76be.m_9da448a98b(v_fdb2fead5b, C_86e622d440.VERSION)).toLowerCase();
        FileHandle file = m_6c38f78279(v_fdb2fead5b);
        try {
            file.writeBytes(data, false);
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static byte[] m_79b17d4e1c(String v_fdb2fead5b) {
        v_fdb2fead5b = C_d5b16f76be.m_98148aa4d5(C_d5b16f76be.m_9da448a98b(v_fdb2fead5b, C_86e622d440.VERSION)).toLowerCase();
        FileHandle file = m_6c38f78279(v_fdb2fead5b);
        if (!file.exists()) {
            return null;
        }
        return file.readBytes();
    }

    public static String m_d2b54f2933(String v_7496c05b32) {
        v_7496c05b32 = C_d5b16f76be.m_98148aa4d5(C_d5b16f76be.m_9da448a98b(v_7496c05b32, C_86e622d440.VERSION)).toLowerCase();
        FileHandle file = m_6c38f78279(v_7496c05b32);
        if (!file.exists()) {
            return C_2851929e80.Empty;
        }
        C_f4e34ae757 reader = new C_f4e34ae757(file.readBytes());
        try {
            return reader.m_c8aef3f062();
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        } finally {
            reader.Close();
        }
        return C_2851929e80.Empty;
    }

    public static void m_e763c694e2(String v_fdb2fead5b, String data) {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        try {
            writer.m_c30ed01d39(data);
            m_0fe31a47dc(v_fdb2fead5b, writer.m_79da3fda32());
            writer.Close();
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static int m_242dfece3e(String file) {
        byte[] array = m_79b17d4e1c(file);
        if (array == null) {
            return -1;
        }
        C_f4e34ae757 reader = new C_f4e34ae757(array);
        try {
            return reader.m_fb73652565();
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        } finally {
            reader.Close();
        }
        return -1;
    }

    public static void m_ce4ce3bde7(String file, int v_e62bef33d8) {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        try {
            writer.m_2d31059fbc(v_e62bef33d8);
            m_0fe31a47dc(file, writer.m_79da3fda32());
            writer.Close();
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }
    private static int m_d4a5c04aa9() {
        int v = m_242dfece3e("asset_cache_target_version");
        if (v < 0) {
            v = m_242dfece3e("asset_cache_version");
        }
        if (v < 0) {
            v = 0;
        }
        return v;
    }

    private static String m_516a9f7804(int type, String id) {
        return "mapbin_" + m_d4a5c04aa9() + "_" + type + "_" + id;
    }

    private static String m_89f29d6429(int type, String id) {
        switch (type) {
            case 0:
                return "maps/" + id;
            case 1:
                return "maps/Backgrounds/" + id;
            case 2:
                return "maps/BackgroundEffects/" + id;
            default:
                return null;
        }
    }

    public static void m_4a3f186e25(int type, String id, byte[] data) {
        m_0fe31a47dc(m_516a9f7804(type, id), data);
    }

    public static byte[] m_fbc262a3ee(int type, String id) {
        return m_79b17d4e1c(m_516a9f7804(type, id));
    }

    public static boolean m_faedfeda6c(int type, String id) {
        String v_3890bb60d0 = m_89f29d6429(type, id);
        if (v_3890bb60d0 != null) {
            FileHandle v_8bd3c77bdb = m_53363dccf5(v_3890bb60d0 + ".png");
            if (v_8bd3c77bdb.exists()) {
                return true;
            }
        }
        byte[] data = m_fbc262a3ee(type, id);
        return data != null && data.length > 0;
    }

    public static C_05bd58bbbc createMapImage(int type, String id) {
        String v_3890bb60d0 = m_89f29d6429(type, id);
        if (v_3890bb60d0 != null) {
            FileHandle v_8bd3c77bdb = m_53363dccf5(v_3890bb60d0 + ".png");
            if (v_8bd3c77bdb.exists()) {
                return C_05bd58bbbc.createImage(v_8bd3c77bdb.readBytes());
            }
        }

        byte[] data = m_fbc262a3ee(type, id);
        if (data != null && data.length > 0) {
            return C_05bd58bbbc.createImage(data);
        }
        return null;
    }

    public static String m_bc3f28deca() {
        return root;
    }
    public static C_05bd58bbbc createImage(String v_fdb2fead5b) {
        FileHandle file = m_53363dccf5(v_fdb2fead5b + ".png");
        if (file.exists()) {
            return C_05bd58bbbc.createImage(file.readBytes());
        }
        return null;
    }

    public static C_05bd58bbbc createImageFromExternal(String path) {
        FileHandle v_8bd3c77bdb = m_53363dccf5(path);
        if (v_8bd3c77bdb.exists()) {
            return C_05bd58bbbc.createImage(v_8bd3c77bdb.readBytes());
        } 
        FileHandle file = m_6c38f78279(path);
        if (file.exists()) {
            return C_05bd58bbbc.createImage(file.readBytes());
        }
        return null;
    }

    public static void saveToExternal(String path, byte[] data) {
        FileHandle file = m_6c38f78279(path);
        file.writeBytes(data, false);
    }

    public static boolean m_3a024d4724(String path) {
        FileHandle v_8bd3c77bdb = m_53363dccf5(path);
        if (v_8bd3c77bdb.exists()) {
            return true;
        }
        return m_6c38f78279(path).exists();
    }

    public static void m_e24e2678fc() {

    }

    public static void deleteRecord(String name) {

    }

    public static FileHandle m_53363dccf5(String v_7496c05b32) {
        String v_31b25a1052 = "internal:" + v_7496c05b32;
        if (fileHandlers.containsKey(v_31b25a1052))
            return fileHandlers.Get(v_31b25a1052);

        FileHandle v_2de9543784 = C_f8e1d420d1.get(v_7496c05b32);
        if (v_2de9543784 != null && v_2de9543784.exists()) {
            fileHandlers.put(v_31b25a1052, v_2de9543784);
            return v_2de9543784;
        }

        FileHandle file = Gdx.files.internal("resource/" + v_7496c05b32);
        fileHandlers.put(v_31b25a1052, file);
        return file;
    }

    public static FileHandle m_6c38f78279(String v_7496c05b32) {
        String v_31b25a1052 = "external:" + v_7496c05b32;
        if (fileHandlers.containsKey(v_31b25a1052))
            return fileHandlers.Get(v_31b25a1052);
        FileHandle file = Gdx.files.local(root + v_7496c05b32);
        fileHandlers.put(v_31b25a1052, file);
        return file;
    }

}
