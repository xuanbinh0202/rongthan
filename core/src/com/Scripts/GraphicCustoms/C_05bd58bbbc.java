package com.Scripts.GraphicCustoms;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class C_05bd58bbbc {

    public Texture texture;
    public Pixmap pixmap;
    public int w;
    public int h;
    public static C_05bd58bbbc createImage(String v_22cea59f1a) {
        return C_e4b8f6ee35.createImage(v_22cea59f1a);
    }

    public static C_05bd58bbbc createImage(byte[] data) {
        try {
            C_05bd58bbbc v_1171ffa297 = new C_05bd58bbbc();
            v_1171ffa297.pixmap = new Pixmap(data, 0, data.length);
            v_1171ffa297.w = v_1171ffa297.pixmap.getWidth();
            v_1171ffa297.h = v_1171ffa297.pixmap.getHeight();
            return v_1171ffa297;
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
            return C_80f5da5e8b.image;
        }
    }

    public static C_05bd58bbbc createImage(int w, int h) {
        try {
            C_05bd58bbbc v_1171ffa297 = new C_05bd58bbbc();
            v_1171ffa297.pixmap = new Pixmap(w, h, Pixmap.Format.RGBA8888);
            v_1171ffa297.w = v_1171ffa297.pixmap.getWidth();
            v_1171ffa297.h = v_1171ffa297.pixmap.getHeight();
            return v_1171ffa297;
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
            return null;
        }
    }

    public int m_07a912561e() {
        return w;
    }

    public int m_831f5eb1fe() {
        return h;
    }

    public Texture getTexture() {
        if (this.texture != null)
            return this.texture;
        if (this.pixmap != null) {
            this.texture = new Texture(pixmap);
            this.texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            this.pixmap.dispose();
            this.pixmap = null;
            return texture;
        }
        return null;
    }

    public Pixmap getPixmap(){
        return this.pixmap;
    }

    public void dispose(){
        if (this.texture != null){
            this.texture.dispose();
            this.texture = null;
        }
        if (this.pixmap != null){
            this.pixmap.dispose();
            this.pixmap = null;
        }
    }
}
