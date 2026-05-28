package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_3a6b0180d2 extends C_a99e28ac79 {
    public String description;

    public C_05bd58bbbc icon;

    public C_3a6b0180d2(C_e925b2220a actionListener, int action, Object p) {
        this.image = C_8060f2da14.imgBgrPotential;
        this.imageFocus = C_8060f2da14.imgBgrPotentialFocus;
        this.imageClick = C_8060f2da14.imgBgrPotentialFocus;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        if (image != null) {
            w = image.m_07a912561e();
            h = image.m_831f5eb1fe();
        } else {
            w = 90;
            h = 90;
        }
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        if (isClick) {
            g.m_ce36af8041(imageClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
        }
        int dis = 5;
        g.m_ce36af8041(icon, x + 10, y + 10);
        int v_42bfb10e77 = C_7cc051e905.text_white.m_831f5eb1fe();
        int v_f531a99523 = y + (h - v_42bfb10e77 * 2 - dis) / 2;
        C_7cc051e905.text_white.m_c444e8768f(g, caption, x + 80, v_f531a99523, 0);
        C_7cc051e905.text_white.m_c444e8768f(g, description, x + 80, v_f531a99523 + dis + v_42bfb10e77, 0);
    }
}