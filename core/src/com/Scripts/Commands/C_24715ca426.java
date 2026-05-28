package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_24715ca426 extends C_a99e28ac79 {

    public static C_05bd58bbbc imgMenu;
    public static C_05bd58bbbc imgMenuClick;
    public static C_05bd58bbbc imgMenuFocus;
    public static C_05bd58bbbc imgContent;

    public boolean isActiveAction;
    public boolean isMini;

    static {
        imgMenu = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/img_menu");
        imgMenuClick = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/img_menu_click");
        imgMenuFocus = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/img_menu_focus");
        imgContent = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/img_content");
    }

    public C_24715ca426(String caption, C_e925b2220a actionListener, int action, Object p) {
        image = imgMenu;
        imageFocus = imgMenuFocus;
        imageClick = imgMenuClick;
        actionId = action;
        this.caption = caption.replace("\n", " ");
        this.actionListener = actionListener;
        this._object = p;
          /* w = MenuNpc.imgBgr.w - 30;
           h = MyFont.text_big_white.GetHeight();*/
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

    public void Paint(C_a97feab23d g, boolean v_fd45e1d8c5) {
        if (isMini) {
            int v_dc89d9ad6b = isClick ? 2 : 0;
            int disX = isClick ? 2 : 0;

            if (imgContent != null) {
                g.m_ce36af8041(imgContent, x + disX, y + v_dc89d9ad6b);
            }

            m_a42d17a5de(g, x + 40 + disX, y + v_dc89d9ad6b, w, h, 0);
        } else {
            if (isClick) {
                g.m_ce36af8041(imageClick, x, y);
            } else {
                g.m_ce36af8041(!v_fd45e1d8c5 ? image : imageFocus, x, y);
            }

            m_a42d17a5de(g, x + w / 2, y, w, h, 2);
        }
    }
    private void m_a42d17a5de(C_a97feab23d g, int xText, int v_97cb01a57f, int v_209d89ac7c, int v_ae2863f9f5, int v_fd3191d65f) {
        C_7cc051e905 myFont = C_7cc051e905.text_menu_main;

        String[] v_85d515488c = myFont.m_4ac840b2ce(caption, w - 34);

        int v_d1ea4c4fd3 = myFont.m_831f5eb1fe();
        int v_ae79cd2917 = -1;

        int v_f96be137e8 = v_85d515488c.length * v_d1ea4c4fd3 + (v_85d515488c.length - 1) * v_ae79cd2917;
        int v_ab1ea905f9 = v_97cb01a57f + (v_ae2863f9f5 - v_f96be137e8) / 2 - 2;

        for (int i = 0; i < v_85d515488c.length; i++) {
            int yy = v_ab1ea905f9 + i * (v_d1ea4c4fd3 + v_ae79cd2917);
            m_3d5ead31dc(g, v_85d515488c[i], xText, yy, v_fd3191d65f);
        }
    }

    private void m_3d5ead31dc(C_a97feab23d g, String text, int xText, int v_5305e6ccda, int v_fd3191d65f) {

        C_7cc051e905.text_menu_main.m_c444e8768f(g, text, xText, v_5305e6ccda, v_fd3191d65f);
    }

    public void PerformAction() {
        super.PerformAction();
        isActiveAction = true;
    }

}