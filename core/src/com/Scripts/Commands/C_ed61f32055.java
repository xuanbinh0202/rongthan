package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_ed61f32055 extends C_a99e28ac79 {
    public int id;

    public C_22ff7b969a player;

    public boolean isOnline;

    public String description;

    public C_ed61f32055(C_e925b2220a actionListener, int action, Object p) {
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
        int v_6bdbc32d8f = 0;
        if (isClick) {
            v_6bdbc32d8f += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_e2932e60d2 = C_7cc051e905.text_white;
        C_7cc051e905 v_75808c46c0 = C_7cc051e905.text_green;
        C_7cc051e905 v_6ab1a20026 = C_7cc051e905.text_white;
        if (isClick) {
            v_75808c46c0 = C_7cc051e905.text_mini_green;
            v_e2932e60d2 = C_7cc051e905.text_mini_white;
            v_6ab1a20026 = C_7cc051e905.text_mini_white;
        }
        if (player != null) {
            int dis = 5;
            int v_d9e1566004 = v_e2932e60d2.m_831f5eb1fe();
            int v_ca1acde2b2 = y + (h - v_d9e1566004 * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_6bdbc32d8f, y + 15, 0);
            if (isOnline) {
                v_75808c46c0.m_c444e8768f(g, (id + 1) + ": " + player.name, x + 90 + v_6bdbc32d8f, v_ca1acde2b2, 0);
            } else {
                v_e2932e60d2.m_c444e8768f(g, (id + 1) + ": " + player.name, x + 90 + v_6bdbc32d8f, v_ca1acde2b2, 0);
            }
            v_6ab1a20026.m_c444e8768f(g, description, x + 90 + v_6bdbc32d8f, v_ca1acde2b2 + v_d9e1566004 + dis, 0);
        }
    }

}