package com.Scripts.GraphicCustoms;

import com.Scripts.GraphicCustoms.event.C_df28d25eb5;
import com.Scripts.GraphicCustoms.event.C_1c1fd257b9;
import com.Scripts.GraphicCustoms.event.C_18c1252575;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

public class C_a97feab23d {

    public static final int HCENTER = 1;
    public static final int VCENTER = 2;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int TOP = 16;
    public static final int BOTTOM = 32;
    public static float zoomLevel = 1.0F;

    public int clipX;

    public int clipY;

    public int clipW;

    public int clipH;

    public boolean isClip;

    public boolean isTranslate = true;

    private int translateX;

    private int translateY;

    private float translateXf;

    private float translateYf;

    private int clipTX;

    private int clipTY;

    private Color color = Color.CLEAR;

    private final GlyphLayout layout = new GlyphLayout();
    private final Rectangle scissor = new Rectangle();
    private final Rectangle clipRect = new Rectangle();
    private Matrix4 backMatrix4 = null;

    public static int getImageWidth(C_05bd58bbbc image) {
        return image.m_07a912561e();
    }

    public static int getImageHeight(C_05bd58bbbc image) {
        return image.m_831f5eb1fe();
    }

    public void m_d217a1c998(int v_6e1983a252) {
        float r = ((v_6e1983a252 >> 16) & 0xFF) / 255f;
        float g = ((v_6e1983a252 >> 8) & 0xFF) / 255f;
        float b = (v_6e1983a252 & 0xFF) / 255f;
        color = new Color(r, g, b, 1f);
    }

    public void m_d217a1c998(float r, float g, float b) {
        r = r / 255f;
        g = g / 255f;
        b = b / 255f;
        color = new Color(r, g, b, 1.0f);
    }

    public void m_d217a1c998(float r, float g, float b, float a) {
        r = r / 255f;
        g = g / 255f;
        b = b / 255f;
        color = new Color(r, g, b, 1.0f);
    }

    public void m_d217a1c998(Color color) {
        this.color = color;
    }

    public void m_d217a1c998(Color color, float a) {
        float r = color.r;
        float g = color.g;
        float b = color.b;
        this.color = new Color(r, g, b, a);
    }

    public void m_d217a1c998(int v_6e1983a252, float a) {
        float r = ((v_6e1983a252 >> 16) & 0xFF) / 255f;
        float g = ((v_6e1983a252 >> 8) & 0xFF) / 255f;
        float b = (v_6e1983a252 & 0xFF) / 255f;
        this.color = new Color(r, g, b, a);
    }

    public void m_ce36af8041(C_05bd58bbbc image, int x, int y) {
        if (image != null) {
            drawRegion(image, 0, 0, getImageWidth(image), getImageHeight(image), 0, x, y, TOP | LEFT);
        }
    }

    public void m_78dba77061(C_05bd58bbbc image, int x, int y, int w, int h) {
        if (image == null || w <= 0 || h <= 0) {
            return;
        }

        if (isTranslate) {
            x += translateX;
            y += translateY;
        }

        C_80f5da5e8b.spriteBatch.setColor(Color.WHITE);
        C_80f5da5e8b.spriteBatch.draw(image.getTexture(), x, C_80f5da5e8b.toScreenY(y) - h, w, h);
        C_80f5da5e8b.spriteBatch.setColor(Color.WHITE);
    }

    public void m_ce36af8041(C_05bd58bbbc image, int x, int y, int anchor) {
        if (image != null) {
            drawRegion(image, 0, 0, getImageWidth(image), getImageHeight(image), 0, x, y, anchor);
        }
    }

    public void m_ce36af8041(int x, int y, C_05bd58bbbc image, int transform, int anchor) {
        if (image != null) {
            drawRegion(image, 0, 0, getImageWidth(image), getImageHeight(image), transform, x, y, anchor);
        }
    }

    public void m_c444e8768f(BitmapFont font, String text, int x, int y, int anchor) {
        if (text == null || text.isEmpty()) {
            return;
        }
        float dx = x;
        float dy = y;
        if (isTranslate) {
            dx += translateX;
            dy += translateY;
        }
        layout.setText(font, text);
        float v_6dee04a649 = layout.width;
        float v_cb46b1877d = layout.height;
        if ((anchor & HCENTER) != 0) {
            dx -= v_6dee04a649 / 2f;
        } else if ((anchor & RIGHT) != 0) {
            dx -= v_6dee04a649;
        }
        if ((anchor & VCENTER) != 0) {
            dy -= v_cb46b1877d / 2f;
        } else if ((anchor & BOTTOM) != 0) {
            dy -= v_cb46b1877d;
        }
        float v_fa59953608 = C_80f5da5e8b.toScreenY(dy);
        font.draw(C_80f5da5e8b.spriteBatch, layout, dx, v_fa59953608 - font.getAscent());
    }

    public void m_0b7f7273b3(Texture tex, float srcX, float srcY, int w, int h, float angle, int x, int y, int anchor) {

        if (tex == null) {
            return;
        }
        int transform = 5;
        if (isTranslate) {
            x += translateX;
            y += translateY;
        }

        float dw = w;
        float dh = h;

        float ax = 0, ay = 0;

        float v_d283fb3358 = 1f;
        float v_3a4af7c381 = 1f;
        float v_3b3bd623d7 = 0;
        float v_dd201076d9 = 0;

        if ((anchor & HCENTER) != 0) {
            ax -= dw / 2f;
        }
        if ((anchor & VCENTER) != 0) {
            ay -= dh / 2f;
        }
        if ((anchor & RIGHT) != 0) {
            ax -= dw;
        }
        if ((anchor & BOTTOM) != 0) {
            ay -= dh;
        }

        x += (int) ax;
        y += (int) ay;

        switch (transform) {
            case 2:
                v_3b3bd623d7 += dw;
                v_d283fb3358 = -1f;
                break;

            case 1:
                v_3a4af7c381 = -1f;
                v_dd201076d9 += dh;
                break;

            case 3:
                v_d283fb3358 = -1f;
                v_3a4af7c381 = -1f;
                v_3b3bd623d7 += dw;
                v_dd201076d9 += dh;
                break;
        }

        // ===== UNITY → libGDX Y =====
        float v_98d0a20b6d = x;
        float v_fa59953608 = C_80f5da5e8b.worldH - y - dh;

        // ===== ROTATE AROUND PIVOT =====
        if (transform == 5 || transform == 6 || transform == 4 || transform == 7) {

            oldMatrix.set(C_80f5da5e8b.spriteBatch.getTransformMatrix());
            pivot.set(v_98d0a20b6d + dw / 2f, v_fa59953608 + dh / 2f, 0);

            float v_c9cbee74ce = angle;
            if (transform == 6 || transform == 4 || transform == 7) {
                v_c9cbee74ce = 270f;
            }

            tmpMatrix.idt();
            tmpMatrix.translate(pivot.x, pivot.y, 0);
            tmpMatrix.rotate(0, 0, 1, v_c9cbee74ce);
            tmpMatrix.translate(-pivot.x, -pivot.y, 0);

            C_80f5da5e8b.spriteBatch.setTransformMatrix(tmpMatrix);

            if (transform == 4) {
                v_d283fb3358 = -1f;
                v_3b3bd623d7 += dw;
            }
            if (transform == 7) {
                v_3a4af7c381 = -1f;
                v_dd201076d9 += dh;
            }
        }

        // ===== DRAW =====
        C_80f5da5e8b.spriteBatch.draw(
                tex,
                v_98d0a20b6d + v_3b3bd623d7,
                v_fa59953608 + v_dd201076d9,
                0, 0,
                dw, dh,
                v_d283fb3358, v_3a4af7c381,
                0,
                (int) srcX,
                (int) srcY,
                (int) dw,
                (int) dh,
                false, false
        );
        if (oldMatrix != null) {
            C_80f5da5e8b.spriteBatch.setTransformMatrix(oldMatrix);
        }
    }

    public void m_9ecd8c6ed6(C_05bd58bbbc v_8890c3f8e7, int x0, int y0, int w0, int h0, int v_6df4960c7a, int x, int y, int v_c9b031678c) {
        drawRegion(v_8890c3f8e7, x0, y0, w0, h0, v_6df4960c7a, x, y, v_c9b031678c);
    }

    public void m_6391a24dcf(int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) {
            return;
        }
        if (isTranslate) {
            x += translateX;
            y += translateY;
        }
        if (!color.equals(Color.CLEAR)) {
            C_80f5da5e8b.spriteBatch.setColor(color);
        }
        C_80f5da5e8b.spriteBatch.draw(C_80f5da5e8b.pix, x, C_80f5da5e8b.toScreenY(y) - h, w, h);
        C_80f5da5e8b.spriteBatch.setColor(Color.WHITE);
    }

    public void m_6391a24dcf(int x, int y, int w, int h, int b) {
        if (b <= 0) {
            m_6391a24dcf(x, y, w, h);
            return;
        }
        if (isTranslate) {
            x += translateX;
            y += translateY;
        }
        String key = "fr_" + w + "_" + h + "_" + b;
        Texture texture = C_80f5da5e8b.cache.get(key);
        if (texture == null) {
            texture = C_80f5da5e8b.createRoundedRect(w, h, b);
            C_80f5da5e8b.cache.put(key, texture);
        }
        C_80f5da5e8b.spriteBatch.setColor(color);
        C_80f5da5e8b.spriteBatch.draw(texture, x, C_80f5da5e8b.toScreenY(y) - h, w, h);
        C_80f5da5e8b.spriteBatch.setColor(Color.WHITE);
    }

    public void m_a4c9c8359f(int x, int y, int w, int h) {
        m_6391a24dcf(x, y, w, 1);
        m_6391a24dcf(x, y, 1, h);
        m_6391a24dcf(x + w, y, 1, h + 1);
        m_6391a24dcf(x, y + h, w + 1, 1);
    }

    private static final Matrix4 tmpMatrix = new Matrix4();
    private static final Matrix4 oldMatrix = new Matrix4();
    private static final Vector3 pivot = new Vector3();

    public void drawRegion(C_05bd58bbbc image, float srcX, float srcY, int w, int h, int v_d6a73fdf82, int x, int y, int anchor) {
        if (isTranslate) {
            x += translateX;
            y += translateY;
        }

        float dw = w * zoomLevel;
        float dh = h * zoomLevel;

        float v_1c7edaae5a = 0, clipOffY = 0;
        float ax = 0, ay = 0;
        float v_d283fb3358 = 1f;
        float v_3a4af7c381 = 1f;
        float v_3b3bd623d7 = 0;
        float v_dd201076d9 = 0;

        // ===== ANCHOR =====
        if ((anchor & HCENTER) != 0) {
            ax -= dw / 2f;
        }
        if ((anchor & VCENTER) != 0) {
            ay -= dh / 2f;
        }
        if ((anchor & RIGHT) != 0) {
            ax -= dw;
        }
        if ((anchor & BOTTOM) != 0) {
            ay -= dh;
        }

        x += (int) ax;
        y += (int) ay;

        switch (v_d6a73fdf82) {
            case 2:
                v_3b3bd623d7 += dw;
                v_d283fb3358 = -1f;
                break;
            case 1:
                v_dd201076d9 += dh;
                v_3a4af7c381 = -1f;
                break;
            case 3:
                v_3b3bd623d7 += dw;
                v_dd201076d9 += dh;
                v_d283fb3358 = -1f;
                v_3a4af7c381 = -1f;
                break;
        }

        float v_98d0a20b6d = x;
        float v_fa59953608 = C_80f5da5e8b.worldH - y - dh;

        boolean v_fd8d15656d = (v_d6a73fdf82 >= 4 && v_d6a73fdf82 <= 7);
        if (v_fd8d15656d) {
            oldMatrix.set(C_80f5da5e8b.spriteBatch.getTransformMatrix());

            pivot.set(v_98d0a20b6d + dw / 2f, v_fa59953608 + dh / 2f, 0);

            float v_c9cbee74ce = 0f;
            if (v_d6a73fdf82 == 5) {
                v_c9cbee74ce = 90f;
            }
            if (v_d6a73fdf82 == 4 || v_d6a73fdf82 == 6 || v_d6a73fdf82 == 7) {
                v_c9cbee74ce = 270f;
            }

            tmpMatrix.idt();
            tmpMatrix.translate(pivot.x, pivot.y, 0);
            tmpMatrix.rotate(0, 0, 1, v_c9cbee74ce);
            tmpMatrix.translate(-pivot.x, -pivot.y, 0);

            C_80f5da5e8b.spriteBatch.setTransformMatrix(tmpMatrix);
            if (v_d6a73fdf82 == 4) {
                v_3b3bd623d7 += dw;
                v_d283fb3358 = -1f;
            }
            if (v_d6a73fdf82 == 7) {
                v_dd201076d9 += dh;
                v_3a4af7c381 = -1f;
            }
        }

        // ===== DRAW =====
        C_80f5da5e8b.spriteBatch.draw(
                image.getTexture(),
                v_98d0a20b6d + v_1c7edaae5a + v_3b3bd623d7,
                v_fa59953608 + clipOffY + v_dd201076d9,
                0, 0,
                dw, dh,
                v_d283fb3358, v_3a4af7c381,
                0,
                (int) (srcX + v_1c7edaae5a),
                (int) (srcY + clipOffY),
                w, h,
                false, false
        );
        if (v_fd8d15656d) {
            C_80f5da5e8b.spriteBatch.setTransformMatrix(oldMatrix);
        }
    }

    public void m_6b5041ff9a(int x, int y, int w, int h) {
        clipTX = translateX;
        clipTY = translateY;
        clipX = x;
        clipY = y;
        clipW = w;
        clipH = h;
        if (isClip) {
            C_80f5da5e8b.spriteBatch.flush();
            ScissorStack.popScissors();
        }
        if (canClip()){
            C_80f5da5e8b.spriteBatch.flush();
            float v_78600fdb72 = clipX + (isTranslate ? clipTX : 0);
            float v_f5f118043a = clipY + (isTranslate ? clipTY : 0);
            clipRect.set(v_78600fdb72, C_80f5da5e8b.worldH - (v_f5f118043a + clipH), clipW, clipH);
            ScissorStack.calculateScissors(C_80f5da5e8b.camera, C_80f5da5e8b.spriteBatch.getTransformMatrix(), clipRect, scissor);
            ScissorStack.pushScissors(scissor);
            isClip = true;
        }
    }

    public void m_f6cf0ddff8(int tx, int ty) {
        translateX += tx;
        translateY += ty;
        isTranslate = translateX != 0 || translateY != 0;
    }

    public boolean canClip(){
        if (clipW > 0 && clipH > 0)
            return true;
        return false;
    }

    public int m_565f3ee32c() {
        return translateX;
    }

    public int m_7b076e210a() {
        return translateY;
    }

    public void m_6a84df0078() {
        if (isClip) {
            C_80f5da5e8b.spriteBatch.flush();
            ScissorStack.popScissors();
        }
        isClip = false;
        isTranslate = false;
        translateX = 0;
        translateY = 0;
        translateXf = 0;
        translateYf = 0;
        clipTX = 0;
        clipTY = 0;
        color = Color.CLEAR;
    }
}
