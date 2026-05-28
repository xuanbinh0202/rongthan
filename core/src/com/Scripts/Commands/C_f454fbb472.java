package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_f454fbb472 extends C_a99e28ac79 {

    public C_f454fbb472(String caption, C_e925b2220a actionListener, int action, Object p) {
        this.image = imgButtonMini;
        this.imageFocus = imgButtonMiniFocus;
        this.imageClick = imgButtonMiniClicked;
        this.caption = caption;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        if (this.image != null) {
            w = this.image.m_07a912561e();
            h = this.image.m_831f5eb1fe();
        } else {
            w = 130;
            h = 40;
        }
        isShow = true;
    }

    public void Paint(C_a97feab23d g) {
        if (!isShow) {
            return;
        }
        if (anchor == C_e21e0cb3e3.TOP_LEFT) {
            if (isClick) {
                g.m_ce36af8041(imageClick, x, y);
            } else {
                g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
            }
        } else if (anchor == C_e21e0cb3e3.VCENTER_HCENTER) {
            if (isClick) {
                g.m_ce36af8041(imageClick, x, y, C_e21e0cb3e3.VCENTER_HCENTER);
            } else {
                g.m_ce36af8041(!isFocus ? image : imageFocus, x, y, C_e21e0cb3e3.VCENTER_HCENTER);
            }
        }
        if (isClick) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, caption,
                    x + w / 2,
                    y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2,
                    2);
        } else if (isFocus) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, caption,
                    x + w / 2,
                    y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2,
                    2);
        } else {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, caption,
                    x + w / 2,
                    y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2,
                    2);
        }
    }
}