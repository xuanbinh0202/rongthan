/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Scripts.GraphicCustoms.event;

import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

/**
 *
 * @author Administrator
 */
public class C_18c1252575 implements C_8526fa982c {

    public Texture tex;      // null = dùng pix
    public float x, y;
    public float w, h;

    public float translateX, translateY;

    public Color color;

    public boolean hasClip;
    public int clipX, clipY, clipW, clipH;

    @Override
    public void draw(SpriteBatch v_f2352361f2) {
        C_18c1252575 c = this;
        float dx = c.x + c.translateX;
        float dy = c.y + c.translateY;

        float v_ea47d55183 = C_80f5da5e8b.toScreenY(dy) - c.h;

        // ===== CLIP =====
        if (c.hasClip) {
            /*
            Gfx.spriteBatch.flush();
            ScissorStack.pushScissors(
                    new Rectangle(
                            c.clipX,
                            Gfx.worldH - c.clipY - c.clipH,
                            c.clipW,
                            c.clipH
                    )
            );
            */
        }

        C_80f5da5e8b.spriteBatch.setColor(c.color);
        C_80f5da5e8b.spriteBatch.draw(c.tex, dx, v_ea47d55183, c.w, c.h);
        C_80f5da5e8b.spriteBatch.setColor(Color.WHITE);

        if (c.hasClip) {
            /*
            Gfx.spriteBatch.flush();
            ScissorStack.popScissors();
            */
        }
    }
}
