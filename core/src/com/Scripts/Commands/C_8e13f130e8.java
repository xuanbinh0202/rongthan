package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_8e13f130e8 extends C_a99e28ac79 {
    public C_22ff7b969a player;

    public boolean isOnline;

    public String description;

    public C_8e13f130e8(C_e925b2220a actionListener, int action, Object p) {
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
        isOnline = false;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        int v_4c3d0829e6 = 0;
        if (isClick) {
            v_4c3d0829e6 += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_ee33dd6e68 = C_7cc051e905.text_white;
        C_7cc051e905 v_d98d42f89a = C_7cc051e905.text_green;
        C_7cc051e905 v_62ab636f32 = C_7cc051e905.text_white;
        if (isClick) {
            v_d98d42f89a = C_7cc051e905.text_mini_green;
            v_ee33dd6e68 = C_7cc051e905.text_mini_white;
            v_62ab636f32 = C_7cc051e905.text_mini_white;
        }
        if (player != null) {
            int dis = 5;
            int v_2f3c37e8d5 = v_ee33dd6e68.m_831f5eb1fe();
            int v_516196fc3e = y + (h - v_2f3c37e8d5 * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_4c3d0829e6, y + 15, 0);
            if (isOnline) {
                v_d98d42f89a.m_c444e8768f(g, player.name + " (lv" + C_22ff7b969a.m_2a096dbe70(player.power) + ")", x + 90 + v_4c3d0829e6, v_516196fc3e, 0);
            } else {
                v_ee33dd6e68.m_c444e8768f(g, player.name + " (lv" + C_22ff7b969a.m_2a096dbe70(player.power) + ")", x + 90 + v_4c3d0829e6, v_516196fc3e, 0);
            }
            v_62ab636f32.m_c444e8768f(g, description, x + 90 + v_4c3d0829e6, v_516196fc3e + v_2f3c37e8d5 + dis, 0);
        }
    }
}