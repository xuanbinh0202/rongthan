package com.Scripts.InputCustoms;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Actions.C_fe57871858;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.badlogic.gdx.Input;

public class C_1ea83e5603 implements C_e925b2220a {
    public C_fe57871858 parentScreen;

    private int x;

    private int y;

    public String name;

    private int w;

    private int h;

    public C_44fa36fcc2 textField;

    public boolean isShow;

    private C_a99e28ac79 cmdOk;

    private C_a99e28ac79 cmdClose;

    private C_05bd58bbbc imgBgr;

    public Object p;

    public C_1ea83e5603() {
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_bgr_popup_chat");
        w = imgBgr.m_07a912561e();
        h = imgBgr.m_831f5eb1fe();
        x = C_19d3544ad4.w / 2 - w / 2;
        y = C_19d3544ad4.h - 240;

        textField = new C_44fa36fcc2("MainImages/GameScrs/input_chat_popup");
        textField.name = "";
        cmdOk = new C_a99e28ac79("Ok", this, 1, null);
        cmdClose = new C_a99e28ac79("Đóng", this, 2, null);
        Init();
    }

    public void Paint(C_a97feab23d g) {
        g.m_ce36af8041(imgBgr, x, y);

        textField.Paint(g);


        Init();
        cmdClose.Paint(g);
        cmdOk.Paint(g);
    }

    public void Init() {
        textField.x = x + 30;
        textField.y = y + 28;

        h = textField.h + 60;

        cmdOk.x = C_19d3544ad4.w / 2 - cmdOk.w - 10;
        cmdOk.y = textField.y + textField.h + 40;

        cmdClose.x = C_19d3544ad4.w / 2 + 10;
        cmdClose.y = textField.y + textField.h + 40;
    }

    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1:
                if (parentScreen != null) {
                    parentScreen.m_27a685c3d8(textField.m_76c80bba0e());
                    textField.m_b252ee0485(C_2851929e80.Empty);
                    textField.m_85946c2c4b();
                }
                break;
            case 2:
                Close();
                break;
        }
    }

    public void PointerClicked(int x, int y) {
        if (cmdOk.PointerClicked(x, y)) {
            return;
        }
        if (cmdClose.PointerClicked(x, y)) {
            return;
        }
        textField.PointerClicked(x, y);
    }

    public void PointerReleased(int x, int y) {
        if (cmdOk.PointerReleased(x, y)) {
            return;
        }
        if (cmdClose.PointerReleased(x, y)) {
            return;
        }
    }

    public void PointerMove(int x, int y) {
        if (cmdOk.PointerMove(x, y)) {
            return;
        }
        if (cmdClose.PointerMove(x, y)) {
            return;
        }
    }

    public void Update() {
        textField.Update();
    }

    public void Close() {
        isShow = false;
    }

    public void KeyPress(int v_36abd5732e) {
        if (v_36abd5732e == Input.Keys.ENTER) {
            cmdOk.PerformAction();
            return;
        }
        if (v_36abd5732e == Input.Keys.F2) {
            cmdClose.PerformAction();
            return;
        }
        textField.KeyPress(v_36abd5732e);
    }

    public void m_9f2738d680(String name, String info) {
        if (isShow) {
            return;
        }
        this.name = name;
        textField.name = info;
        textField.type = C_44fa36fcc2.TYPE_NORMAL;
        textField.maxTextLength = 500;
        textField.isFocus = true;
        isShow = true;
    }

    public void m_9f2738d680(String name, String info, int length) {
        if (isShow) {
            return;
        }
        this.name = name;
        textField.name = info;
        textField.type = C_44fa36fcc2.TYPE_NORMAL;
        textField.maxTextLength = length;
        textField.isFocus = true;
        p = null;
        isShow = true;
    }

    public void m_59e359fe6e(String name, String info, int length) {
        if (isShow) {
            return;
        }
        this.name = name;
        textField.name = info;
        textField.type = C_44fa36fcc2.TYPE_NUMBER;
        textField.maxTextLength = length;
        textField.isFocus = true;
        isShow = true;
    }
}