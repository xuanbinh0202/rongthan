package com.Scripts.Dialogs;

import com.Scripts.Commands.C_24715ca426;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Screens.C_d52334bc0e;

public class C_6ef36aca5a extends C_5ccb5d9b47 {
    public static C_05bd58bbbc imgBgr;
    public static C_05bd58bbbc[] imgClose;

    private C_a99e28ac79 cmdClose;
    private static final int DRAG_THRESHOLD = 18;
    private boolean isTouchDownInScroll;
    private int touchStartX;
    private int touchStartY;
    private int lastDragY;

    static {
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/img_bgr_menu");
        imgClose = new C_05bd58bbbc[3];
        imgClose[0] = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/btn_close");
        imgClose[1] = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/btn_close_focus");
        imgClose[2] = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Menus/btn_close_click");
    }

    public C_6ef36aca5a() {
        cmdClose = new C_a99e28ac79(imgClose[0], imgClose[1], imgClose[2], this, 1, null);
        w = imgBgr.w;
        h = imgBgr.h;
        x = 2;
        y = C_80f5da5e8b.worldH - 2 - h;
        cmdClose.x = x + w + 5;
        cmdClose.y = y + h - cmdClose.h;
    }

    public void Paint(C_a97feab23d g) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }
        g.m_6a84df0078();
        g.m_ce36af8041(imgBgr, x, y);
        cmdClose.Paint(g);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        for (int i = 0; i < commands.Count(); i++) {
            commands.Get(i).Paint(g, indexSelect == i);
        }
        g.m_6a84df0078();
        if (!title.isEmpty()) {
            //GraphicManager.instance.Draw(g, iconId, xPopup + 20, yPopup, 0, StaticObj.BOTTOM_LEFT);
            C_19d3544ad4.m_b160ad0253(g, xPopup, yPopup, wPopup, hPopup);
            for (int i = 0; i < subTitle.length; i++) {
                C_7cc051e905.text_white.m_c444e8768f(g, subTitle[i], xPopup + 20, yPopup + 25 + i * (C_7cc051e905.text_white.m_831f5eb1fe() + 10), 0);
            }
        }
    }

    @Deprecated
    public void Update() {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }
        if (isPointerDownInScroll) {
            int dy = pointerY - lastDragY;
            if (dy != 0) {
                cmyTo -= dy;
                lastDragY = pointerY;
            }
        }
        if (!isPointerDownInScroll) {
            if (cmyTo < 0) {
                cmyTo = 0;
            }
            if (cmyTo > cmyLim) {
                cmyTo = cmyLim;
            }
        }
        if (cmy > cmyTo) {
            int num = cmy - cmyTo >> 1;
            if (num < 1) {
                num = 1;
            }
            cmy -= num;
        } else if (cmy < cmyTo) {
            int num = cmyTo - cmy >> 1;
            if (num < 1) {
                num = 1;
            }
            cmy += num;
        }
    }

    @Override
    public void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> v_6b5b83261e) {
        if (v_6b5b83261e.Count() == 0) {
            return;
        }
        m_4ac98cbd3d(v_6b5b83261e, C_2851929e80.Empty, 0);
    }

    @Override
    public void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands, String title, int iconId) {
        this.commands = commands;
        this.iconId = iconId;
        this.title = title;
        indexSelect = -1;
        xScroll = x + 15;
        yScroll = y + 15;
        wScroll = w - 30;
        hScroll = this.h - 30;
        int v_1a5244448c = 20;
        int yMax = yScroll;
        for (int i = 0; i < this.commands.Count(); i++) {
            C_24715ca426 _cmd = this.commands.Get(i);
            _cmd.x = xScroll;
            _cmd.y = yMax;
            _cmd.w = imgBgr.w - 30;
            _cmd.isMini = true;
            String[] vs = C_7cc051e905.text_white.m_4ac840b2ce(_cmd.caption, _cmd.w - 40);
            if (vs.length > 1) {
                _cmd.h = vs.length * C_7cc051e905.text_white.m_831f5eb1fe() + (vs.length - 1) * 5;
            } else {
                _cmd.h = C_7cc051e905.text_white.m_831f5eb1fe();
            }
            yMax += _cmd.h + v_1a5244448c;
        }
        cmyLim = yMax - 5 - hScroll - yScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
        wPopup = 800;
        subTitle = C_7cc051e905.text_white.m_4ac840b2ce(title, wPopup - 40);
        if (subTitle.length == 1) {
            wPopup = C_7cc051e905.text_white.m_07a912561e(title) + 60;
            if (wPopup < this.w) {
                wPopup = this.w;
            }
        } else if (subTitle.length > 1) {
            int v_9c3bc1c2ff = C_7cc051e905.text_white.m_07a912561e(subTitle[0]) + 60;
            for (int i = 1; i < subTitle.length; i++) {
                int width = C_7cc051e905.text_white.m_07a912561e(subTitle[i]) + 60;
                if (v_9c3bc1c2ff < width) {
                    v_9c3bc1c2ff = width;
                }
            }
            wPopup = v_9c3bc1c2ff;
            if (wPopup < this.w) {
                wPopup = this.w;
            }
        }
        hPopup = subTitle.length * C_7cc051e905.text_white.m_831f5eb1fe() + (subTitle.length - 1) * 10 + 50;
        int h = C_19d3544ad4.imgPopups[0].m_07a912561e();
        if (hPopup % h != 0) {
            hPopup = (hPopup / h + 1) * h;
        }
        xPopup = x;
        yPopup = y - hPopup - 10;
        isPointerDownInScroll = false;
        isShow = true;
    }

    @Override
    public void KeyPress(int key) {

    }

    @Override
    public void PointerReleased(int x, int y) {
        if (cmdClose.PointerReleased(x, y)) {
            return;
        }
        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerReleased(x, y + cmy) && commands.Get(i).isActiveAction) {
                Close();
                return;
            }
        }
        isPointerDownInScroll = false;
        isTouchDownInScroll = false;
    }

    @Override
    public void PointerClicked(int x, int y) {
        if (cmdClose.PointerClicked(x, y)) {
            return;
        }
        pointerX = x;
        pointerY = y;

        isPointerDownInScroll = false;
        isTouchDownInScroll = (x >= xScroll && x <= xScroll + wScroll
                && y >= yScroll && y <= yScroll + hScroll);

        if (isTouchDownInScroll) {
            touchStartX = x;
            touchStartY = y;
            lastDragY = y;
        }
        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerClicked(x, y + cmy)) {
                indexSelect = i;
                return;
            }
        }
    }

    @Override
    public void PointerMove(int x, int y) {
        if (C_d52334bc0e.instance.gameScreen.isPaintCombine) {
            return;
        }

        pointerX = x;
        pointerY = y;

        if (isTouchDownInScroll && !isPointerDownInScroll) {
            if (Math.abs(x - touchStartX) > DRAG_THRESHOLD
                    || Math.abs(y - touchStartY) > DRAG_THRESHOLD) {
                isPointerDownInScroll = true;
                lastDragY = y;
                C_19d3544ad4.PointerClickX = -100000;
                C_19d3544ad4.PointerClickY = -100000;
                return;
            }
        }

        if (isPointerDownInScroll) {
            return;
        }

        if (cmdClose.PointerMove(x, y)) {
            return;
        }

        for (int i = 0; i < commands.Count(); i++) {
            if (commands.Get(i).PointerMove(x, y + cmy)) {
                indexSelect = i;
                return;
            }
        }
    }

    @Override
    public void Close() {
        C_9ea9b939e7.m_3d629a3fde();
        C_8a16424191.m_d6a29fff52();
        isShow = false;
    }

}
