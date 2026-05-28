package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_ab6d298874 extends C_a99e28ac79
{
    public int index;

    public String name;

    public String description;

    public int ruby;

    public int param;

    public int maxParam;

    public boolean isReceive;

        public C_ab6d298874(C_e925b2220a actionListener, int action, Object p)
    {
        this.image = C_8060f2da14.imgBgrAchivement;
        this.imageClick = C_8060f2da14.imgBgrAchivement;
        this.imageFocus = C_8060f2da14.imgBgrAchivement;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public void Paint(C_a97feab23d g)
    {
        g.m_ce36af8041(C_8060f2da14.imgBgrAchivement, x, y);
        int dis = 5;
        int v_c833a803e8 = C_7cc051e905.text_white.m_831f5eb1fe();
        int v_e035e62cd8 = y + (h - v_c833a803e8 * 2 - dis) / 2;
        C_7cc051e905.text_white.m_c444e8768f(g, index + ". " + name, x + 15, v_e035e62cd8, 0);
        C_7cc051e905.text_white.m_c444e8768f(g, description + " (" + param + "/" + maxParam + ")", x + 15, v_e035e62cd8 + v_c833a803e8 + dis, 0);
        int v_41f54e1703 = C_8060f2da14.imgBtnSmall.m_07a912561e();
        int v_7db7092f27 = x + w - 15 - v_41f54e1703;
        int v_661583cbfd = 0;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick)
        {
            v_661583cbfd += 5;
            myFont = C_7cc051e905.text_mini_white;
            g.m_ce36af8041(C_8060f2da14.imgBtnSmallClick, v_7db7092f27, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
        }
        else
        {
            if (isFocus)
            {
                myFont = C_7cc051e905.text_white;
            }
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgBtnSmall : C_8060f2da14.imgBtnSmallFocus, v_7db7092f27, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
        }
        v_c833a803e8 = myFont.m_831f5eb1fe();
        if (isReceive)
        {
            myFont.m_c444e8768f(g, "Đã nhận", v_7db7092f27 + v_41f54e1703 / 2, y + (h - v_c833a803e8) / 2, 2);
        }
        else
        {
            g.m_ce36af8041(C_8060f2da14.imgDiamond, v_7db7092f27 + v_661583cbfd + 15, y + (h - C_8060f2da14.imgDiamond.m_831f5eb1fe()) / 2);
            myFont.m_c444e8768f(g, String.valueOf(ruby), v_7db7092f27 + v_661583cbfd + 15 + C_8060f2da14.imgDiamond.m_07a912561e() + 5, y + (h - v_c833a803e8) / 2, 0);
        }
    }
}
