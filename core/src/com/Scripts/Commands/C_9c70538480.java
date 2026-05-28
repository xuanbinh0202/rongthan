package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_9c70538480 extends C_a99e28ac79 {
    public int index;

    public String name;

    public String info;

    public C_9c70538480(C_e925b2220a actionListener, int action, Object p) {
        this.image = C_8060f2da14.imgItemShop;
        this.imageClick = C_8060f2da14.imgItemShopClick;
        this.imageFocus = C_8060f2da14.imgItemShopFocus;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public void Paint(C_a97feab23d g) {
        int v_205385fa15 = 0;
        if (isClick) {
            v_205385fa15 += 10;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        g.m_ce36af8041(C_8060f2da14.imgGender[3], x + 15 + v_205385fa15, y + 15, 0);
        int dis = 5;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick) {
            myFont = C_7cc051e905.text_mini_white;
        }
        int v_0eb47c6053 = myFont.m_831f5eb1fe();
        int v_8f35245ca9 = y + (h - v_0eb47c6053 * 2 - dis) / 2;
        myFont.m_c444e8768f(g, name, x + v_205385fa15 + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_8f35245ca9, 0);
        myFont.m_c444e8768f(g, info, x + v_205385fa15 + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_8f35245ca9 + v_0eb47c6053 + dis, 0);
    }
}