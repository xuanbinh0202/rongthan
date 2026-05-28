package com.Scripts.Models;

import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public class C_f5ff327e35 {
    public C_7cc051e905 myFont;

    public String text;

    public int x;

    public int y;

    public int dx;

    public int dy;

    public int tick;

    public int limitTime = 25;

    public int indexFirework;

    public static int[] imgFireworks = new int[]{310, 311, 313, 314, 315};

    public static C_05bd58bbbc levelUp1;

    public static C_05bd58bbbc levelUp2;

    public static C_05bd58bbbc completeTask1;

    public static C_05bd58bbbc completeTask2;

    public static int TYPE_LEVEL_UP = 1;

    public static int TYPE_COMPLETE_TASK = 2;

    public int type;

    static {
        levelUp1 = C_19d3544ad4.m_641c80751b("imgLevelUp1.png");
        levelUp2 = C_19d3544ad4.m_641c80751b("imgLevelUp2.png");
        completeTask1 = C_19d3544ad4.m_641c80751b("imgCompleteTask1.png");
        completeTask2 = C_19d3544ad4.m_641c80751b("imgCompleteTask2.png");
    }

    public C_f5ff327e35() {

    }

    public void Paint(C_a97feab23d g) {
        if (type == 1 || type == 2) {
            if (indexFirework < imgFireworks.length) {
                C_26cac87e5f.instance.m_e54fff262e(g, imgFireworks[indexFirework], x, y - 30, 0, C_a97feab23d.HCENTER | C_a97feab23d.BOTTOM);
            }
            if (type == 1) {
                g.m_ce36af8041(C_19d3544ad4.gameTick % 10 < 5 ? levelUp1 : levelUp2, x, y, C_e21e0cb3e3.BOTTOM_HCENTER);
            } else if (type == 2) {
                g.m_ce36af8041(C_19d3544ad4.gameTick % 10 < 5 ? completeTask1 : completeTask2, x, y, C_e21e0cb3e3.BOTTOM_HCENTER);
            }
        } else {
            myFont.m_2e9920980b(g, text, x, y, 2);
        }
    }

    public void updateFirework() {
        if (type == 0) {
            return;
        }
        if (C_19d3544ad4.gameTick % 2 == 0) {
            indexFirework++;
        }
    }
}