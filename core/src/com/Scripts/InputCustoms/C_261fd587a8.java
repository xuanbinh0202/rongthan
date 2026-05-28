package com.Scripts.InputCustoms;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Actions.C_fe57871858;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Networks.C_a7c56f31b9;
import com.badlogic.gdx.Input;

public class C_261fd587a8 implements C_e925b2220a {
    public C_fe57871858 chatable;

    public C_2f74640b42<C_44fa36fcc2> textFields;

    private int x;

    private int y;

    private int yMin;

    private int yMax;

    private boolean isClose;

    private String name;

    private int w;

    private int h;

    public boolean isShow;

    private C_a99e28ac79 cmdOk;

    private C_a99e28ac79 cmdClose;

    private int wTitle;

    public C_261fd587a8() {
        cmdOk = new C_a99e28ac79("Ok", this, 1, null);
        cmdClose = new C_a99e28ac79("Đóng", this, 2, null);
        textFields = new C_2f74640b42<>();
    }

    public void Paint(C_a97feab23d g) {
        g.m_6a84df0078();
        C_19d3544ad4.m_b160ad0253(g, x, y, w, h);
        for (C_44fa36fcc2 item : textFields) {
            item.Paint(g);
        }
        cmdClose.Paint(g);
        cmdOk.Paint(g);
    }

    public void Init() {
        w = 600;
        x = C_19d3544ad4.w / 2 - w / 2;
        y = C_19d3544ad4.h - 20 - cmdOk.h - 10 - 60 - (textFields.Count() - 1) * 20 - textFields.Count() * textFields.Get(0).h;
        wTitle = C_7cc051e905.text_white.m_07a912561e(name) + 80;
        int h = -20;
        for (int i = 0; i < textFields.Count(); i++) {
            C_44fa36fcc2 _tf = textFields.Get(i);
            _tf.x = x + (w - _tf.w) / 2;
            _tf.y = 30 + y + 20 * i + _tf.h * i;
            h += _tf.h + 20;
        }
        this.h = h + 60;
        cmdOk.x = C_19d3544ad4.w / 2 - cmdOk.w - 10;
        cmdOk.y = y + this.h + 10;
        cmdClose.x = C_19d3544ad4.w / 2 + 10;
        cmdClose.y = cmdOk.y;
    }

    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1: {
                Close();
                if (chatable == null) {
                    C_a7c56f31b9.C_261fd587a8(textFields);
                } else {
                    chatable.m_27a685c3d8(name, textFields);
                }
                break;
            }
            case 2: {
                Close();
                break;
            }
        }
    }

    public void PointerClicked(int x, int y) {
        if (cmdOk.PointerClicked(x, y)) {
            return;
        }
        if (cmdClose.PointerClicked(x, y)) {
            return;
        }
        for (int i = 0; i < textFields.Count(); i++) {
            textFields.Get(i).PointerClicked(x, y);
        }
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
        for (C_44fa36fcc2 textField : textFields) {
            textField.Update();
        }
    }

    public void KeyPress(int v_c7ce6c45e2) {
        if (v_c7ce6c45e2 == Input.Keys.ENTER) {
            cmdOk.PerformAction();
            return;
        }
        if (v_c7ce6c45e2 == Input.Keys.F2) {
            cmdClose.PerformAction();
            return;
        }
        if (v_c7ce6c45e2 == Input.Keys.TAB) {
            for (int i = 0; i < textFields.Count(); i++) {
                C_44fa36fcc2 textField = textFields.Get(i);
                if (textField.isFocus) {
                    textField.isFocus = false;
                    if (i < textFields.Count() - 1) {
                        textFields.Get(i + 1).isFocus = true;
                    } else {
                        textFields.Get(0).isFocus = true;
                    }
                    break;
                }
            }
            return;
        }
        for (C_44fa36fcc2 textField : textFields) {
            textField.KeyPress(v_c7ce6c45e2);
        }
    }

    private void Close() {
        isShow = false;
    }

    public void m_30e852c0f7(String name, C_2f74640b42<C_44fa36fcc2> textFields) {
        this.name = name;
        this.textFields.Clear();
        this.textFields.AddRange(textFields);
        this.textFields.Get(0).isFocus = true;
        Init();
        isShow = true;
    }

}