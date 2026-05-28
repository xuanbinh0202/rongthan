package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_1bb6fca641 extends C_a99e28ac79 {
    public C_22ff7b969a player;

    public boolean isOnline;

    public C_1bb6fca641(C_e925b2220a actionListener, int action, Object p) {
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
        int v_8625ca9391 = 0;
        if (isClick) {
            v_8625ca9391 += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_2e61cbe000 = C_7cc051e905.text_white;
        C_7cc051e905 v_b90343dfd5 = C_7cc051e905.text_green;
        C_7cc051e905 v_87b02d937c = C_7cc051e905.text_white;
        if (isClick) {
            v_b90343dfd5 = C_7cc051e905.text_mini_green;
            v_2e61cbe000 = C_7cc051e905.text_mini_white;
            v_87b02d937c = C_7cc051e905.text_mini_white;
        }
        if (player != null) {
            int dis = 5;
            int v_983d8b5be9 = v_2e61cbe000.m_831f5eb1fe();
            int v_4a84096a5a = y + (h - v_983d8b5be9 * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_8625ca9391, y + 15, 0);
            if (isOnline) {
                v_b90343dfd5.m_c444e8768f(g, player.name, x + 90 + v_8625ca9391, v_4a84096a5a, 0);
            } else {
                v_2e61cbe000.m_c444e8768f(g, player.name, x + 90 + v_8625ca9391, v_4a84096a5a, 0);
            }
            v_87b02d937c.m_c444e8768f(g, "Lv" + C_22ff7b969a.m_2a096dbe70(player.power) + ": " + C_2851929e80.m_61731449d4(player.power) + " sm", x + 90 + v_8625ca9391, v_4a84096a5a + v_983d8b5be9 + dis, 0);
        }
    }
}