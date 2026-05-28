package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_84b510341e extends C_a99e28ac79 {
    public int teamId;

    public C_22ff7b969a player;

    public boolean isOnline;

    public String description;

    public String name;

    public C_84b510341e(C_e925b2220a actionListener, int action, Object p) {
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

    @Override
    public void Paint(C_a97feab23d g) {
        int v_bd6c287a0c = 0;
        if (isClick) {
            v_bd6c287a0c += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_f11fd0d50a = C_7cc051e905.text_white;
        C_7cc051e905 v_f2ead8812e = C_7cc051e905.text_green;
        C_7cc051e905 v_2c10c71e53 = C_7cc051e905.text_white;
        if (isClick) {
            v_f2ead8812e = C_7cc051e905.text_mini_green;
            v_f11fd0d50a = C_7cc051e905.text_mini_white;
            v_2c10c71e53 = C_7cc051e905.text_mini_white;
        }
        if (player != null) {
            int dis = 5;
            int v_ff7670eb6b = v_f11fd0d50a.m_831f5eb1fe();
            int v_27b224a8bf = y + (h - v_ff7670eb6b * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_bd6c287a0c, y + 15, 0);
            if (isOnline) {
                v_f2ead8812e.m_c444e8768f(g, name + " (lv" + C_22ff7b969a.m_2a096dbe70(player.power) + ")", x + 90 + v_bd6c287a0c, v_27b224a8bf, 0);
            } else {
                v_f11fd0d50a.m_c444e8768f(g, name + " (lv" + C_22ff7b969a.m_2a096dbe70(player.power) + ")", x + 90 + v_bd6c287a0c, v_27b224a8bf, 0);
            }
            v_2c10c71e53.m_c444e8768f(g, description, x + 90 + v_bd6c287a0c, v_27b224a8bf + v_ff7670eb6b + dis, 0);
        }
    }
}
