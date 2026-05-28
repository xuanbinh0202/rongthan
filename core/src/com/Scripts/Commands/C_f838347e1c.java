package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_f838347e1c extends C_a99e28ac79 {

    public String name;
    public String description;

    public C_f838347e1c(C_e925b2220a actionListener, int action, Object p) {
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
        int v_5565efca0e = 0;
        if (isClick) {
            v_5565efca0e += 10;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        int dis = 5;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick) {
            myFont = C_7cc051e905.text_mini_white;
        }
        int v_d15b95cdc9 = myFont.m_831f5eb1fe();
        int v_ef1e273cf2 = y + (h - v_d15b95cdc9 * 2 - dis) / 2;
        myFont.m_c444e8768f(g, name, x + v_5565efca0e + 15, v_ef1e273cf2, 0);
        myFont.m_c444e8768f(g, description, x + v_5565efca0e + 15, v_ef1e273cf2 + v_d15b95cdc9 + dis, 0);
    }
}