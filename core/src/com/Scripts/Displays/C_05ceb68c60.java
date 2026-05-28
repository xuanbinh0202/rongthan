package com.Scripts.Displays;

import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Screens.C_d52334bc0e;
import com.badlogic.gdx.Input;

public class C_05ceb68c60 {
    public boolean isShow;
    private String[] info;
    private C_a99e28ac79 cmdLeft;
    public C_a99e28ac79 cmdCenter;
    private C_a99e28ac79 cmdRight;
    private int w;
    private int h;
    private int x;
    private int y;
    private C_05bd58bbbc imgBgr;
    private long timeStart;
    private long timeRemaining;

    public C_05ceb68c60() {
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/Displays/Dialogs/img_bgr_dialog");
    }

    public void Paint(C_a97feab23d g) {
        if (!isShow) {
            return;
        }
        g.m_6a84df0078();
        g.m_ce36af8041(imgBgr, x, y);
        int v_36881e908b = C_7cc051e905.text_brown.m_831f5eb1fe();
        int num = y + (h - info.length * v_36881e908b) / 2 - 10;
        for (int i = 0; i < info.length; i++) {
            String text = info[i];
            if (i == info.length - 1) {
                text += " (" + timeRemaining + ")";
            }
            C_7cc051e905.text_brown.m_c444e8768f(g, text, C_d52334bc0e.instance.w / 2, num, 2);
            num += v_36881e908b;
        }
        if (cmdLeft != null) {
            cmdLeft.Paint(g);
        }
        if (cmdCenter != null) {
            cmdCenter.Paint(g);
        }
        if (cmdRight != null) {
            cmdRight.Paint(g);
        }
    }

    public void KeyPress(int v_e65e2c39ef) {
        switch (v_e65e2c39ef) {
            case Input.Keys.F2:
                if (cmdRight != null) {
                    cmdRight.PerformAction();
                }
                break;
            case Input.Keys.F1:
                if (cmdLeft != null) {
                    cmdLeft.PerformAction();
                }
                break;
            case Input.Keys.ENTER:
                if (cmdCenter != null) {
                    cmdCenter.PerformAction();
                }
                break;
        }
    }

    public void PointerClicked(int x, int y) {
        if (cmdCenter != null && cmdCenter.PointerClicked(x, y)) {
            return;
        }
        if (cmdLeft != null && cmdLeft.PointerClicked(x, y)) {
            return;
        }
        if (cmdRight != null && cmdRight.PointerClicked(x, y)) {
            return;
        }
    }

    public void PointerReleased(int x, int y) {
        if (cmdCenter != null && cmdCenter.PointerReleased(x, y)) {
            return;
        }
        if (cmdLeft != null && cmdLeft.PointerReleased(x, y)) {
            return;
        }
        if (cmdRight != null && cmdRight.PointerReleased(x, y)) {
            return;
        }
    }

    public void PointerMove(int x, int y) {
        if (cmdCenter != null && cmdCenter.PointerMove(x, y)) {
            return;
        }
        if (cmdLeft != null && cmdLeft.PointerMove(x, y)) {
            return;
        }
        if (cmdRight != null && cmdRight.PointerMove(x, y)) {
            return;
        }
    }

    public void Update() {
        if (!isShow) {
            return;
        }
        long v_3a741002f2 = C_2851929e80.m_2f44611abc();
        timeRemaining = (timeStart + 10000 - v_3a741002f2) / 1000;
        if (timeRemaining <= 0) {
            Close();
        }
    }

    public void Close() {
        isShow = false;
    }

    public void m_f27374bb26(String text, C_a99e28ac79 v_61c99bc99f, C_a99e28ac79 v_ea5a2c59c4, C_a99e28ac79 v_3b273b9835) {
        C_8a16424191.m_ad1de5e13a();
        w = 800;
        info = C_7cc051e905.text_brown.m_4ac840b2ce(text, w - 100);
        h = 190;
        cmdLeft = v_61c99bc99f;
        cmdCenter = v_ea5a2c59c4;
        cmdRight = v_3b273b9835;
        h = info.length * C_7cc051e905.text_brown.m_831f5eb1fe() + 60;
        if (info.length < 4) {
            h = 4 * C_7cc051e905.text_brown.m_831f5eb1fe() + 60;
        }
        y = C_19d3544ad4.h - 30 - h;
        x = C_19d3544ad4.w / 2 - w / 2;
        if (v_61c99bc99f != null) {
            cmdLeft.x = C_19d3544ad4.w / 2 - cmdLeft.w - 20;
            cmdLeft.y = y + h - cmdLeft.h / 2 - 24;
        }
        if (v_3b273b9835 != null) {
            cmdRight.x = C_19d3544ad4.w / 2 + 20;
            cmdRight.y = y + h - cmdRight.h / 2 - 24;
        }
        if (v_ea5a2c59c4 != null) {
            cmdCenter.x = C_19d3544ad4.w / 2 - v_ea5a2c59c4.w / 2;
            cmdCenter.y = y + h - cmdCenter.h / 2 - 24;
        }
        timeStart = C_2851929e80.m_2f44611abc();
        isShow = true;
    }
}
