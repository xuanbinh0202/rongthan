/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Scripts.GraphicCustoms.event;

import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

/**
 *
 * @author Administrator
 */
public class C_df28d25eb5 implements C_8526fa982c{

    public Texture tex;

    public float srcX, srcY;
    public float w, h;
    public float x, y;

    public int transform;
    public int finalTrans = -1;
    public int anchor;

    public boolean hasClip;
    public int clipX, clipY, clipW, clipH;

    public float translateX, translateY;


    @Override
    public void draw(SpriteBatch spriteBatch) {
        C_df28d25eb5 c = this;
       
        float x = c.x + c.translateX;
        float y = c.y + c.translateY;

        float ax = 0, ay = 0;
        if ((c.anchor & C_a97feab23d.HCENTER) != 0) ax -= c.w / 2f;
        if ((c.anchor & C_a97feab23d.VCENTER) != 0) ay -= c.h / 2f;
        if ((c.anchor & C_a97feab23d.RIGHT) != 0) ax -= c.w;
        if ((c.anchor & C_a97feab23d.BOTTOM) != 0) ay -= c.h;

        x += ax;
        y += ay;

        float v_d622ba7035 = C_80f5da5e8b.worldH - y - c.h;

        // ===== CLIP =====
        if (c.hasClip) {
            //spriteBatch.flush();         
            //ScissorStack.pushScissors(new Rectangle(c.clipX, c.clipY, c.clipW, c.clipH));
        }

        // ===== TRANSFORM =====
        boolean v_1d5a6b9e15 = false, flipY = false;
        float v_82632a6cc7 = 0f;

        switch (c.transform) {
            case 1:
                flipY = true;
                break;
            case 2:
                v_1d5a6b9e15 = true;
                break;
            case 3:
                v_1d5a6b9e15 = flipY = true;
                break;
            case 5:
                v_82632a6cc7 = 90f;
                break;
            case 6:
                v_82632a6cc7 = 270f;
                break;
            case 4:
                v_82632a6cc7 = 270f;
                v_1d5a6b9e15 = true;
                break;
            case 7:
                v_82632a6cc7 = 270f;
                flipY = true;
                break;
        }

        spriteBatch.draw(
                c.tex,
                x, v_d622ba7035,
                c.w / 2f, c.h / 2f,
                c.w, c.h,
                1, 1,
                v_82632a6cc7,
                (int) c.srcX, (int) c.srcY,
                (int) c.w, (int) c.h,
                v_1d5a6b9e15, flipY
        );

        if (c.hasClip) {
            //spriteBatch.flush();
            //ScissorStack.popScissors();
        }
    }
}
