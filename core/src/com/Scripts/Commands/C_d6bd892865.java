package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_d6bd892865 extends C_a99e28ac79 {
    public int templateId;

    public int iconId;

    public String name;

    public String description;

    public int param;

    public C_d6bd892865(C_e925b2220a actionListener, int action, Object p) {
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

    public void Paint(C_a97feab23d g) {
        g.m_ce36af8041(C_8060f2da14.imgBgrAchivement, x, y);
        g.m_ce36af8041(C_e0060ff81a.imgBgr, x + 7, y + 6);
        C_26cac87e5f.instance.m_e54fff262e(g, iconId, x + 12, y + 11, 0, C_e21e0cb3e3.TOP_LEFT);
        int dis = 5;
        int v_c3b358bb60 = C_7cc051e905.text_white.m_831f5eb1fe();
        int v_71cbad2762 = y + (h - v_c3b358bb60 * 2 - dis) / 2;
        C_7cc051e905.text_white.m_c444e8768f(g, name.replace("#", String.valueOf(param)), x + 90, v_71cbad2762, 0);
        C_7cc051e905.text_white.m_c444e8768f(g, description, x + 90, v_71cbad2762 + v_c3b358bb60 + dis, 0);
        int v_a89b752221 = C_8060f2da14.imgBtnSmall.m_07a912561e();
        int v_84eab9bf0d = x + w - 15 - v_a89b752221;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick) {
            myFont = C_7cc051e905.text_mini_white;
            g.m_ce36af8041(C_8060f2da14.imgBtnSmallClick, v_84eab9bf0d, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
        } else {
            if (isFocus) {
                myFont = C_7cc051e905.text_white;
            }
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgBtnSmallFocus : C_8060f2da14.imgBtnSmallFocus, v_84eab9bf0d, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
        }
        v_c3b358bb60 = myFont.m_831f5eb1fe();
        if (param > 0) {
            myFont.m_c444e8768f(g, "Thay đổi", v_84eab9bf0d + v_a89b752221 / 2, y + (h - v_c3b358bb60) / 2, 2);
        } else {
            myFont.m_c444e8768f(g, "Mở", v_84eab9bf0d + v_a89b752221 / 2, y + (h - v_c3b358bb60) / 2, 2);
        }
    }
}