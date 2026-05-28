package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_8060f2da14;

public class C_429b671d1b extends C_a99e28ac79 {
    public C_22ff7b969a player;

    public C_2f74640b42<C_aff364bdb4> messages;

    public boolean isNew;

    public C_429b671d1b(C_e925b2220a actionListener, int action, C_22ff7b969a player) {
        this.image = C_8060f2da14.imgBtnMini;
        this.imageClick = C_8060f2da14.imgBtnMiniClick;
        this.imageFocus = C_8060f2da14.imgBtnMiniFocus;
        actionId = action;
        this.actionListener = actionListener;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
        this.player = player;
        messages = new C_2f74640b42<>();
        isNew = true;
    }

    public void Paint(C_a97feab23d g) {
        if (isClick) {
            g.m_ce36af8041(imageClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
        }
        if (isNew && C_19d3544ad4.gameTick % 30 < 15) {
            g.m_ce36af8041(C_cc9dce58d5.imgLight, x + w / 2, y + h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
        }
        if (isClick) {
            C_7cc051e905.text_small_white.m_c444e8768f(g, player.name, x + w / 2, y + (h - C_7cc051e905.text_small_white.m_831f5eb1fe()) / 2, 2);
        } else if (isFocus) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, player.name, x + w / 2, y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 2);
        } else {
            C_7cc051e905.text_mini_blue.m_c444e8768f(g, player.name, x + w / 2, y + (h - C_7cc051e905.text_mini_blue.m_831f5eb1fe()) / 2, 2);
        }
    }

}