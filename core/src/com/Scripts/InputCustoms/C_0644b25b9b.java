package com.Scripts.InputCustoms;

import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public class C_0644b25b9b {
    public int x;

    public int y;

    public int width;

    public int height;

    public boolean isFocus;

    public boolean isCheck;

    public static C_05bd58bbbc[] images;

    static {
        images = new C_05bd58bbbc[4];
        for (int i = 0; i < images.length; i++) {
            images[i] = C_19d3544ad4.m_641c80751b("imgCheck" + i);
        }
    }

    public C_0644b25b9b() {
        isFocus = false;
        isCheck = false;
        width = 40;
        height = 40;
    }

    public C_0644b25b9b(int x, int y) {
        isFocus = false;
        isCheck = false;
        width = 40;
        height = 40;
        this.x = x;
        this.y = y;
    }

    public void paint(C_a97feab23d g) {
        if (isFocus) {
            if (isCheck) {
                g.m_ce36af8041(images[3], x, y);
            } else {
                g.m_ce36af8041(images[1], x, y);
            }
        } else {
            if (isCheck) {
                g.m_ce36af8041(images[2], x, y);
            } else {
                g.m_ce36af8041(images[0], x, y);
            }
        }
    }

    public void pointerClicked(int x, int y) {
        if (x >= this.x && x <= this.x + width && y >= this.y && y <= this.y + height) {
            isCheck = !isCheck;
        }
    }

    public void pointerReleased(int x, int y) {

    }

    public void pointerMove(int x, int y) {
        if (x >= this.x && x <= this.x + width && y >= this.y && y <= this.y + height) {
            isFocus = true;
        } else {
            isFocus = false;
        }
    }
}
