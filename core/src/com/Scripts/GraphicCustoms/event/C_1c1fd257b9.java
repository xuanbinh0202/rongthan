/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Scripts.GraphicCustoms.event;

import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

/**
 *
 * @author Administrator
 */
public class C_1c1fd257b9 implements C_8526fa982c{

    public BitmapFont font;
    public String text;

    public float x, y;
    public int anchor;

    public float translateX, translateY;

    public Color color;

    public boolean hasClip;
    public int clipX, clipY, clipW, clipH;

    @Override
    public void draw(SpriteBatch v_0253ed3aa4) {
        C_1c1fd257b9 c = this;
        
        BitmapFont font = c.font;
        font.setColor(c.color);

        float dx = c.x + c.translateX;
        float dy = c.y + c.translateY;
        
        GlyphLayout layout = C_80f5da5e8b.layout;

        layout.setText(font, c.text);

        float v_a82be108ed = layout.width;
        float v_5941e4f99d = layout.height;

        if ((c.anchor & C_a97feab23d.HCENTER) != 0) {
            dx -= v_a82be108ed / 2f;
        } else if ((c.anchor & C_a97feab23d.RIGHT) != 0) {
            dx -= v_a82be108ed;
        }

        if ((c.anchor & C_a97feab23d.VCENTER) != 0) {
            dy -= v_5941e4f99d / 2f;
        } else if ((c.anchor & C_a97feab23d.BOTTOM) != 0) {
            dy -= v_5941e4f99d;
        }

        float v_fbe6e5d97f = C_80f5da5e8b.toScreenY(dy);

        // ===== CLIP =====
        if (c.hasClip) {
            C_80f5da5e8b.spriteBatch.flush();
            ScissorStack.pushScissors(
                new Rectangle(
                    c.clipX,
                    C_80f5da5e8b.worldH - c.clipY - c.clipH,
                    c.clipW,
                    c.clipH
                )
            );
        }

        font.draw(
            C_80f5da5e8b.spriteBatch,
            layout,
            dx,
            v_fbe6e5d97f - font.getAscent()   // GIỮ ĐÚNG BASELINE JavaME
        );

        if (c.hasClip) {
            //Gfx.spriteBatch.flush();
            //ScissorStack.popScissors();
        }
    }
}
