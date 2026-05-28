package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_5006adf33a extends C_a99e28ac79
{
    public int areaId;

    public int numPlayer;

    public int maxPlayer;

    public int numTeam;

    public boolean isColorRed;

    public C_5006adf33a(C_e925b2220a actionListener, int action, Object p)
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
        int v_c98038863a = 0;
        if (isClick)
        {
            v_c98038863a += 10;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        }
        else
        {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        if (!isColorRed)
        {
            g.m_ce36af8041(C_8060f2da14.imgBgrItem, x + v_c98038863a + 15, y + 15);
        }
        else
        {
            g.m_d217a1c998(246, 89, 68);
            g.m_6391a24dcf(x + v_c98038863a + 15, y + 15, 55, 55, 6);
        }
        C_7cc051e905.text_big_white.m_c444e8768f(g, String.valueOf(areaId), x + v_c98038863a + 43, y + 25, 2);
        int dis = 5;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick)
        {
            myFont = C_7cc051e905.text_mini_white;
        }
        int v_5553306bb3 = myFont.m_831f5eb1fe();
        int v_be5fe81a32 = y + (h - v_5553306bb3 * 2 - dis) / 2;
        myFont.m_c444e8768f(g, "Dân số: " + numPlayer + "/" + maxPlayer, x + v_c98038863a + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_be5fe81a32, 0);
        myFont.m_c444e8768f(g, "Tổ đội: " + numTeam, x + v_c98038863a + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_be5fe81a32 + v_5553306bb3 + dis, 0);
    }
}