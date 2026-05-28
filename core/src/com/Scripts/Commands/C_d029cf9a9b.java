package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_d029cf9a9b extends C_a99e28ac79 {
    public C_d029cf9a9b(String caption, C_05bd58bbbc image, C_05bd58bbbc imageFocus, C_05bd58bbbc imageClick, C_e925b2220a actionListener, int action, Object p) {
        this.caption = caption;
        this.image = image;
        this.imageFocus = imageFocus;
        this.imageClick = imageClick;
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

    public void Paint(C_a97feab23d g, boolean v_13ac93cd7c) {
        if (v_13ac93cd7c) {
            g.m_ce36af8041(imageClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
        }
        if (v_13ac93cd7c) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 2);
        } else {
            C_7cc051e905.text_small_grey.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_small_grey.m_831f5eb1fe()) / 2, 2);
        }
    }
}