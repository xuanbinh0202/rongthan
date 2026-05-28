package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_6f03f50c3f extends C_a99e28ac79 {
    public static C_05bd58bbbc imgOn;

    public static C_05bd58bbbc imgOnFocus;

    public static C_05bd58bbbc imgOnClick;

    public static C_05bd58bbbc imgOff;

    public static C_05bd58bbbc imgOffFocus;

    public static C_05bd58bbbc imgOffClick;

    static {
        imgOn = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_on");
        imgOnFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_on_focus");
        imgOnClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_on_click");
        imgOff = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_off");
        imgOffFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_off_focus");
        imgOffClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_off_click");
    }

    public C_6f03f50c3f(C_e925b2220a actionListener, int action, Object p, String caption) {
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

    public void Paint(C_a97feab23d g, boolean v_45ed712526) {
        if (isClick) {
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, caption, x + 15, y + (h - C_7cc051e905.text_white.m_831f5eb1fe()) / 2, 0);
        C_05bd58bbbc image;
        C_05bd58bbbc imageClick;
        C_05bd58bbbc imageFocus;
        if (v_45ed712526) {
            image = imgOn;
            imageClick = imgOnClick;
            imageFocus = imgOnFocus;
        } else {
            image = imgOff;
            imageClick = imgOffClick;
            imageFocus = imgOffFocus;
        }
        int v_6132f0d0b4 = image.m_07a912561e();
        int v_b8d1ad15b5 = image.m_831f5eb1fe();
        if (isClick) {
            g.m_ce36af8041(imageClick, x + w - 15 - v_6132f0d0b4, y + (h - v_b8d1ad15b5) / 2);
        } else {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x + w - 15 - v_6132f0d0b4, y + (h - v_b8d1ad15b5) / 2);
        }

    }
}
