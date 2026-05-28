package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;
import com.badlogic.gdx.graphics.Color;

public class C_aff364bdb4 extends C_a99e28ac79 {
    public C_22ff7b969a player;
    public long createTime;
    public String message;
    private String[] subMessage;
    private int wScroll;
    private int hScroll;
    private int xScroll;
    private int yScroll;
    public boolean isServer;


    public C_aff364bdb4(C_e925b2220a actionListener, int action, C_22ff7b969a player, String message) {
        actionId = action;
        this.actionListener = actionListener;
        wScroll = 400;
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
        createTime = C_2851929e80.m_2f44611abc();
        this.message = message;
        this.player = player;
        subMessage = C_7cc051e905.text_white.m_4ac840b2ce(message, wScroll - 20);
        int max = C_7cc051e905.text_white.m_07a912561e(subMessage[0]);
        for (int i = 0; i < subMessage.length; i++) {
            int width = C_7cc051e905.text_white.m_07a912561e(subMessage[i]);
            if (max < width) {
                max = width;
            }
        }
        wScroll = max + 20;
        if (player.id == C_22ff7b969a.me.id) {
            w = wScroll;
            hScroll = 14 + subMessage.length * C_7cc051e905.text_white.m_831f5eb1fe() + (subMessage.length - 1) * 7;
        } else {
            int v_293f06dd62 = C_7cc051e905.text_green.m_07a912561e(player.name);
            if (max < v_293f06dd62) {
                wScroll = v_293f06dd62 + 20;
            }
            hScroll = C_7cc051e905.text_green.m_831f5eb1fe() + 14 + subMessage.length * C_7cc051e905.text_white.m_831f5eb1fe() + (subMessage.length - 1) * 7;
            w = C_8060f2da14.imgGender[3].m_07a912561e() + 10 + wScroll;
        }
        h = hScroll;
        if (player.name == "Thông báo Server") {
            isServer = true;
        }
        this._object = player;
    }

    public void Paint(C_a97feab23d g) {
        try {
            if (C_22ff7b969a.me.id == player.id && !isServer) {
                xScroll = x;
                yScroll = y;
                g.m_d217a1c998(84, 238, 255, 0.7f);
                g.m_6391a24dcf(xScroll, yScroll, wScroll, hScroll, 8);
                g.m_d217a1c998(Color.BLACK, 0.7f);
                g.m_6391a24dcf(xScroll + 2, yScroll + 2, wScroll - 4, hScroll - 4, 6);
                int v_b871f2923e = C_7cc051e905.text_white.m_831f5eb1fe();
                for (int i = 0; i < subMessage.length; i++) {
                    C_7cc051e905.text_white.m_c444e8768f(g, subMessage[i], xScroll + 10, yScroll + 7 + (v_b871f2923e + 7) * i, 0);
                }
                C_7cc051e905.text_mini_black.m_c444e8768f(g, C_d5b16f76be.toHHmm(createTime), xScroll - 5, y + 5, 1);
                return;
            }
            if (player.id == 0) {
                g.m_ce36af8041(C_8060f2da14.imgGender[3], x, y);
            } else if (player.head != null && player.head.template.chat != -1) {
                C_26cac87e5f.instance.m_e54fff262e(g, player.head.template.chat, x, y, 0, C_e21e0cb3e3.TOP_LEFT);
            }

            xScroll = x + C_8060f2da14.imgGender[3].m_07a912561e() + 10;
            yScroll = y;
            g.m_d217a1c998(84, 238, 255, 0.7f);
            g.m_6391a24dcf(xScroll, yScroll, wScroll, hScroll, 8);
            g.m_d217a1c998(Color.BLACK, 0.7f);
            g.m_6391a24dcf(xScroll + 2, yScroll + 2, wScroll - 4, hScroll - 4, 6);

            C_7cc051e905.text_green.m_c444e8768f(g, player.name, xScroll + 10, yScroll + 7, 0);
            int v_1e6291d815 = C_7cc051e905.text_white.m_831f5eb1fe();
            int v_82bbefafac = C_7cc051e905.text_green.m_831f5eb1fe();
            for (int i = 0; i < subMessage.length; i++) {
                C_7cc051e905.text_white.m_c444e8768f(g, subMessage[i], xScroll + 10, yScroll + 7 + v_82bbefafac + (v_1e6291d815 + 7) * i, 0);
            }
            C_7cc051e905.text_mini_black.m_c444e8768f(g, C_d5b16f76be.toHHmm(createTime), xScroll + wScroll + 5, y + 5, 0);
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }

    }
}