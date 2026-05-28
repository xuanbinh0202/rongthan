package com.Scripts.Dialogs;

import com.Scripts.Commands.C_24715ca426;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.C_fa37b48a16;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_d52334bc0e;
import com.badlogic.gdx.Input;

public class C_8838541d69 extends C_5ccb5d9b47 {

    private static final int DIALOG_W = 720;
    private static final int DIALOG_MIN_H = 130;
    private static final int DIALOG_PADDING_X = 55;
    private static final int DIALOG_PADDING_Y = 22;
    private static final int DIALOG_LINE_SPACE = 4;
    private boolean isPointerDownOnMenu;
    private static final int DRAG_THRESHOLD = 15;

    public C_8838541d69() {
    }

    public void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands) {
        if (commands.Count() == 0) {
            return;
        }
        m_4ac98cbd3d(commands, C_2851929e80.Empty, 0);
    }

    public void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands, String title, int iconId) {
        this.commands = commands;
        this.iconId = iconId;
        this.title = title;
        indexSelect = C_fa37b48a16.isPC ? 0 : (-1);
        int v_e6695619dd = 10;
        int v_db4e0b81f3 = commands.Count() * C_24715ca426.imgMenu.m_07a912561e() + (commands.Count() - 1) * v_e6695619dd;
        x = (C_19d3544ad4.w - v_db4e0b81f3) / 2;
        if (x < v_e6695619dd) {
            x = v_e6695619dd;
        }
        y = C_19d3544ad4.h - C_24715ca426.imgMenu.m_831f5eb1fe() - 20;
        for (int i = 0; i < this.commands.Count(); i++) {
            C_24715ca426 cmdMenu = this.commands.Get(i);
            cmdMenu.x = x + (cmdMenu.w + v_e6695619dd) * i;
            cmdMenu.y = y;
        }
        xScroll = x;
        yScroll = y;
        wScroll = v_db4e0b81f3;
        if (wScroll > C_19d3544ad4.w - v_e6695619dd) {
            wScroll = C_19d3544ad4.w - v_e6695619dd;
        }
        hScroll = C_24715ca426.imgMenu.m_831f5eb1fe();
        cmxLim = v_db4e0b81f3 - C_19d3544ad4.w + v_e6695619dd * 2;
        if (cmxLim < 0) {
            cmxLim = 0;
        }
        cmx = cmxTo = 0;
        C_7cc051e905 v_df6ef98fe2 = C_7cc051e905.text_menu_main;

        wPopup = DIALOG_W;

        if (wPopup > C_19d3544ad4.w - 40) {
            wPopup = C_19d3544ad4.w - 40;
        }

        subTitle = v_df6ef98fe2.m_4ac840b2ce(title, wPopup - DIALOG_PADDING_X * 2);

        int v_ccd17805db = v_df6ef98fe2.m_831f5eb1fe();
        int v_6c8170b609 = subTitle.length * v_ccd17805db + (subTitle.length - 1) * DIALOG_LINE_SPACE;

        hPopup = v_6c8170b609 + DIALOG_PADDING_Y * 2;

        if (hPopup < DIALOG_MIN_H) {
            hPopup = DIALOG_MIN_H;
        }

        xPopup = (C_19d3544ad4.w - wPopup) / 2;
        yPopup = y - 12 - hPopup;

        if (yPopup < 20) {
            yPopup = 20;
        }
        isPointerDownInScroll = false;
        isShow = true;
    }

    public void Paint(C_a97feab23d g) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }
        g.m_6a84df0078();
        if (!title.isEmpty()) {
            C_26cac87e5f.instance.m_e54fff262e(g, iconId, xPopup + 20, yPopup + 4, 0, C_e21e0cb3e3.BOTTOM_LEFT);

            C_19d3544ad4.m_bacc16ca77(g, xPopup, yPopup, wPopup, hPopup);
            C_7cc051e905 v_df6ef98fe2 = C_7cc051e905.text_menu_main;

            int v_0892c1c0b5 = 4;
            int v_ccd17805db = v_df6ef98fe2.m_831f5eb1fe();
            int v_08f0edecfb = subTitle.length * v_ccd17805db + (subTitle.length - 1) * v_0892c1c0b5;

            int v_7db268c39d = yPopup + (hPopup - v_08f0edecfb) / 2 - 2;

            for (int i = 0; i < subTitle.length; i++) {
                int yy = v_7db268c39d + i * (v_ccd17805db + v_0892c1c0b5);
                v_df6ef98fe2.m_c444e8768f(g, subTitle[i], xPopup + wPopup / 2, yy, 2);
            }
        }
        g.m_f6cf0ddff8(-cmx, 0);
        for (int i = 0; i < commands.Count(); i++) {
            commands.Get(i).Paint(g, indexSelect == i);
        }
        g.m_6a84df0078();
    }

    @Override
    public void Update() {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }

        if (isPointerDownInScroll) {
            int dx = pointerX - xPointerDown;
            if (dx != 0) {
                cmxTo -= dx;
                xPointerDown = pointerX;
            }
        }

        if (!isPointerDownInScroll) {
            if (cmxTo < 0) {
                cmxTo = 0;
            }
            if (cmxTo > cmxLim) {
                cmxTo = cmxLim;
            }
        }

        if (cmx > cmxTo) {
            int num = cmx - cmxTo >> 1;
            if (num < 1) {
                num = 1;
            }
            cmx -= num;
        } else if (cmx < cmxTo) {
            int num = cmxTo - cmx >> 1;
            if (num < 1) {
                num = 1;
            }
            cmx += num;
        }
    }

    @Override
    public void KeyPress(int v_d6d875c4a1) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }
        boolean v_e58af88ea8 = false;
        switch (v_d6d875c4a1) {
            case Input.Keys.F2: {
                Close();
                break;
            }
            case Input.Keys.TAB:
            case Input.Keys.UP:
            case Input.Keys.RIGHT: {
                if (indexSelect < commands.Count() - 1) {
                    indexSelect++;
                } else {
                    indexSelect = 0;
                }
                v_e58af88ea8 = true;
                break;
            }
            case Input.Keys.DOWN:
            case Input.Keys.LEFT: {
                if (indexSelect > 0) {
                    indexSelect--;
                } else {
                    indexSelect = commands.Count() - 1;
                }
                v_e58af88ea8 = true;
                break;
            }
            case Input.Keys.F1:
            case Input.Keys.ENTER: {
                if (indexSelect >= 0 && indexSelect < commands.Count()) {
                    Close();
                    commands.Get(indexSelect).PerformAction();
                }
                break;
            }
        }
        if (v_e58af88ea8 && commands.Count() > 0) {
            cmxTo = (indexSelect + 1) * (commands.Get(0).w + 10) - C_19d3544ad4.w / 2;
        }
    }

    @Override
    public void PointerClicked(int x, int y) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }

        isPointerDownOnMenu = (x >= xScroll && x <= xScroll + wScroll
                && y >= yScroll && y <= yScroll + hScroll);

        isPointerDownInScroll = false;
        xPointerDown = x;
        yPointerDown = y;
        pointerX = x;
        pointerY = y;

        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerClicked(x + cmx, y)) {
                indexSelect = i;
                return;
            }
        }
    }

    @Override
    public void PointerReleased(int x, int y) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }

        if (isPointerDownInScroll) {
            isPointerDownInScroll = false;
            isPointerDownOnMenu = false;
            return;
        }

        if ((x < xScroll || x > xScroll + wScroll || y < yScroll || y > yScroll + hScroll) && !isPointerDownOnMenu) {
            Close();
            return;
        }

        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerReleased(x + cmx, y)) {
                isPointerDownOnMenu = false;
                Close();
                return;
            }
        }

        isPointerDownOnMenu = false;
        isPointerDownInScroll = false;
    }

    @Override
    public void PointerMove(int x, int y) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }

        pointerX = x;
        pointerY = y;

        if (isPointerDownOnMenu) {
            if (Math.abs(x - xPointerDown) > DRAG_THRESHOLD) {
                isPointerDownInScroll = true;
            }
        }

        if (isPointerDownInScroll) {
            return;
        }

        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerMove(x + cmx, y)) {
                indexSelect = i;
                return;
            }
        }
    }

    @Override
    public void Close() {
        C_9ea9b939e7.m_3d629a3fde();
        isPointerDownInScroll = false;
        C_8a16424191.m_d6a29fff52();
        isShow = false;
    }
}
