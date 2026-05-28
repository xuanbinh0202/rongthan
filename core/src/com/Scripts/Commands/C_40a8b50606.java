package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_40a8b50606 extends C_a99e28ac79 {
    public static C_05bd58bbbc imgOn;

    public static C_05bd58bbbc imgOnClick;

    public static C_05bd58bbbc imgOnFocus;

    public static C_05bd58bbbc imgOff;

    public static C_05bd58bbbc imgOffClick;

    public static C_05bd58bbbc imgOffFocus;

    static {
        imgOn = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1_on");
        imgOnClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1_on");
        imgOnFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1_on");
        imgOff = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1");
        imgOffClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1");
        imgOffFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/3NutGocAuto1");
    }

    public C_40a8b50606(C_e925b2220a actionListener, int action, Object p) {
        this.image = imgOn;
        this.imageClick = imgOnClick;
        this.imageFocus = imgOnFocus;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public void Paint(C_a97feab23d g, boolean v_c667af6f37) {
        if (v_c667af6f37) {
            if (isClick) {
                g.m_ce36af8041(imageClick, x, y);
            } else {
                g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
            }
        } else {
            if (isClick) {
                g.m_ce36af8041(imgOffClick, x, y);
            } else {
                g.m_ce36af8041(!isFocus ? imgOff : imgOffFocus, x, y);
            }
        }
    }
}