package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_4a34c9410d extends C_a99e28ac79 {
    public C_22ff7b969a player;

    public int index;

    public C_4a34c9410d(C_22ff7b969a player, int index, C_e925b2220a actionListener, int action, Object p) {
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
        this.player = player;
        this.index = index;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        int v_f328bb3f78 = 0;
        if (isClick) {
            v_f328bb3f78 += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_dd2015bce9 = C_7cc051e905.text_white;
        C_7cc051e905 v_6622f0ee03 = C_7cc051e905.text_green;
        C_7cc051e905 v_bb5a149a05 = C_7cc051e905.text_white;
        if (isClick) {
            v_6622f0ee03 = C_7cc051e905.text_mini_green;
            v_dd2015bce9 = C_7cc051e905.text_mini_white;
            v_bb5a149a05 = C_7cc051e905.text_mini_white;
        }
        if (player != null) {
            int dis = 5;
            int v_60d3b0cd06 = v_dd2015bce9.m_831f5eb1fe();
            int v_2c80f95b5b = y + (h - v_60d3b0cd06 * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_f328bb3f78, y + 15, 0);
            v_6622f0ee03.m_c444e8768f(g, (index + 1) + ". " + player.name + " (" + player.level + ")", x + 90 + v_f328bb3f78, v_2c80f95b5b, 0);
            v_bb5a149a05.m_c444e8768f(g, "Bang hội: " + (player.clan != null ? player.clan.name : "chưa có"), x + 90 + v_f328bb3f78, v_2c80f95b5b + v_60d3b0cd06 + dis, 0);
            if (player.typePk == 2) {
                C_26cac87e5f.instance.m_e54fff262e(g, 77, x + w - 40, y + h / 2, 0, C_e21e0cb3e3.VCENTER_HCENTER);
            } else if (player.typeFlag > 0) {
                C_26cac87e5f.instance.m_e54fff262e(g, C_22ff7b969a.imgsFlag[player.typeFlag - 1], x + w - 40, y + h / 2, 0, C_e21e0cb3e3.VCENTER_HCENTER);
            }
        }
    }
}