package com.Scripts.Models;

import com.Scripts.Commands.C_aff364bdb4;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_d52334bc0e;

public class C_7b6e259ead {
    private int x;

    private int y;

    private String text;

    private int w;

    private int h;

    public C_2f74640b42<C_aff364bdb4> infos = new C_2f74640b42<>();

    private int xText;

    private long last;

    private static C_05bd58bbbc imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_bgr_chat_global.png");

    public C_7b6e259ead() {
        w = imgBgr.m_07a912561e();
        h = imgBgr.m_831f5eb1fe();
        x = (C_d52334bc0e.instance.w - w) / 2;
        y = 125;
        xText = x + 80;
    }

    public void Paint(C_a97feab23d g) {
        g.m_6a84df0078();
        try {
            if (infos.Count() > 0) {
                g.m_ce36af8041(imgBgr, x, y);
                C_aff364bdb4 info = infos.Get(0);
                if (info.player.id == 0) {
                    g.m_ce36af8041(C_cc9dce58d5.imgGender[4], x + 15, y + 9);
                } else if (info.player.head != null && info.player.head.template.chat != -1) {
                    C_26cac87e5f.instance.m_e54fff262e(g, info.player.head.template.chat, x + 15, y + 62, 0, C_e21e0cb3e3.BOTTOM_LEFT);
                }
                C_7cc051e905.text_yellow.m_c444e8768f(g, info.player.name, x + 80, y + 8, 0, C_7cc051e905.text_grey);
                g.m_6b5041ff9a(x + 80, y, w - 85, h);
                C_7cc051e905.text_mini_white.m_c444e8768f(g, info.message, xText, y + 38, 0, C_7cc051e905.text_mini_grey);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        g.m_6a84df0078();
    }


    public void update() {
        if (infos.Count() > 0) {
            long v_3ce79110f3 = C_2851929e80.m_2f44611abc();
            if (last == 0) {
                last = v_3ce79110f3;
            }
            if (v_3ce79110f3 - last > 5000) {
                int v_e2c26b8d43 = C_7cc051e905.text_white.m_07a912561e(infos.Get(0).message);
                if (v_e2c26b8d43 > w - 85) {
                    xText -= 4;
                    if (xText + v_e2c26b8d43 < x + 150) {
                        xText = x + 80;
                        infos.RemoveAt(0);
                        last = 0;
                    }
                } else {
                    xText = x + 80;
                    infos.RemoveAt(0);
                    last = 0;
                }
            }
        }

    }
}