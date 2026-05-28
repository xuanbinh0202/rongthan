package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_cc9dce58d5;

public class C_a648415c34 extends C_a99e28ac79 {
    public C_05bd58bbbc imgCooldown;

    public long lastTimeUseBean;

    public C_a648415c34(C_e925b2220a actionListener, int action, Object p) {
        this.imageFocus = this.image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_pean");
        this.imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_pean_click");
        imgCooldown = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_pean_cool_down");
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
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
        long num = 10000 - (C_2851929e80.m_2f44611abc() - lastTimeUseBean);
        if (num > 0) {
            g.m_ce36af8041(imgCooldown, x + w / 2, y + h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
            if (num > 1000L) {
                C_7cc051e905.text_mini_yellow.m_c444e8768f(g, C_2851929e80.m_bd1197958c(num).substring(0, 3), x + w / 2 + 2, y + h / 2 - 10, 2, C_7cc051e905.text_mini_grey);
                return;
            }

            String s = String.format("%02d", num).substring(0, 2);
            C_7cc051e905.text_mini_yellow.m_c444e8768f(g, "0." + s, x + w / 2 + 2, y + h / 2 - 10, 2, C_7cc051e905.text_mini_grey);
//            MyFont.text_mini_yellow.DrawString(g, "0." + String.valueOf(num).substring(0, 2), x + w / 2 + 2, y + h / 2 - 10, 2, MyFont.text_mini_grey);
        } else {
            C_cc9dce58d5.hpPoint = C_cc9dce58d5.m_5f96971b98();
            C_7cc051e905.text_mini_yellow.m_c444e8768f(g, String.valueOf(C_cc9dce58d5.hpPoint), x + w / 2 + 2, y + h / 2, 2, C_7cc051e905.text_mini_grey);
        }
    }
}