package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_e50562982d extends C_a99e28ac79
{
    public int topId;

    public C_22ff7b969a player;

    public boolean isOnline;

    public String description;

     public C_e50562982d(C_e925b2220a actionListener, int action, Object p)
    {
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
    public void Paint(C_a97feab23d g)
    {
        int v_540f46cdc5 = 0;
        if (isClick)
        {
            v_540f46cdc5 += 5;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        }
        else
        {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905 v_c9e60f86bf = C_7cc051e905.text_white;
        C_7cc051e905 v_2112d796fe = C_7cc051e905.text_green;
        C_7cc051e905 v_13e185f869 = C_7cc051e905.text_white;
        if (isClick)
        {
            v_2112d796fe = C_7cc051e905.text_mini_green;
            v_c9e60f86bf = C_7cc051e905.text_mini_white;
            v_13e185f869 = C_7cc051e905.text_mini_white;
        }
        if (player != null)
        {
            int dis = 5;
            int v_d4c0720ce1 = v_c9e60f86bf.m_831f5eb1fe();
            int v_f191139976 = y + (h - v_d4c0720ce1 * 2 - dis) / 2;
            g.m_ce36af8041(C_8060f2da14.imgGender[player.gender], x + 15 + v_540f46cdc5, y + 15, 0);
            if (isOnline)
            {
                v_2112d796fe.m_c444e8768f(g, "Top " + (topId + 1) + ": " + player.name, x + 90 + v_540f46cdc5, v_f191139976, 0);
            }
            else
            {
                v_c9e60f86bf.m_c444e8768f(g, "Top " + (topId + 1) + ": " + player.name, x + 90 + v_540f46cdc5, v_f191139976, 0);
            }
            v_13e185f869.m_c444e8768f(g, description, x + 90 + v_540f46cdc5, v_f191139976 + v_d4c0720ce1 + dis, 0);
        }
    }

}