package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_23f2ed9546 extends C_a99e28ac79
{
    public C_23f2ed9546(C_e925b2220a actionListener, int action, Object p, String caption)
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
        this.caption = caption;
    }

    public void Paint(C_a97feab23d g, boolean v_4050fecd9c)
    {
        if (isClick)
        {
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        }
        else
        {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, caption, x + 15, y + (h - C_7cc051e905.text_white.m_831f5eb1fe()) / 2, 0);
        C_05bd58bbbc image;
        C_05bd58bbbc imageClick;
        C_05bd58bbbc imageFocus;
        if (v_4050fecd9c)
        {
            image = C_6f03f50c3f.imgOn;
            imageClick = C_6f03f50c3f.imgOnClick;
            imageFocus = C_6f03f50c3f.imgOnFocus;
        }
        else
        {
            image = C_6f03f50c3f.imgOff;
            imageClick = C_6f03f50c3f.imgOffClick;
            imageFocus = C_6f03f50c3f.imgOffFocus;
        }
        int v_5eb4aa90cd = image.m_07a912561e();
        int v_2e3e5e66c4 = image.m_831f5eb1fe();
        if (isClick)
        {
            g.m_ce36af8041(imageClick, x + w - 15 - v_5eb4aa90cd, y + (h - v_2e3e5e66c4) / 2);
        }
        else
        {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x + w - 15 - v_5eb4aa90cd, y + (h - v_2e3e5e66c4) / 2);
        }

    }
}