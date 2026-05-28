package com.Scripts.InputCustoms;

import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.C_fa37b48a16;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

public class C_44fa36fcc2 {
    public boolean isFocus;

    public int x;

    public int y;

    public int w;

    public int h;

    public int maxTextLength = 500;

    public int type;

    public String text = C_2851929e80.Empty;

    private String textPaint = C_2851929e80.Empty;

    public String name = C_2851929e80.Empty;

    public static int TYPE_NORMAL = 0;

    public static int TYPE_PASSWORD = 1;

    public static int TYPE_NUMBER = 2;

    public static int TYPE_USERNAME = 3;

    public static int TYPE_EMAIL = 4;

    public static final int STYLE_GAME = 0;
    public static final int STYLE_LOGIN = 1;

    public int inputStyle = STYLE_GAME;

    private static String numbers = "0123456789";

    private static String passwords = "abcdefghijklmnopqrstuvwxyz0123456789";

    private static String usernames = "abcdefghijklmnopqrstuvwxyz0123456789";

    private static String emails = "abcdefghijklmnopqrstuvwxyz0123456789@.";

    private static C_05bd58bbbc imgClear = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/img_clear_input.png");

    public static C_05bd58bbbc imgDefault = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/input_chat_popup");

    public C_a99e28ac79 command;

    public C_05bd58bbbc image;

    private C_808a5449ef keyboard;

    public C_44fa36fcc2() {
        image = imgDefault;
        text = C_2851929e80.Empty;
        type = TYPE_NORMAL;
        isFocus = false;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
    }

    public C_44fa36fcc2(String name, int v_11a83de989) {
        this.image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/input_chat_popup");
        this.name = name;
        text = C_2851929e80.Empty;
        type = v_11a83de989;
        isFocus = false;
        w = this.image.m_07a912561e();
        h = this.image.m_831f5eb1fe();
    }

    public C_44fa36fcc2(String image) {
        this.image = C_19d3544ad4.m_641c80751b(image);
        text = C_2851929e80.Empty;
        type = TYPE_NORMAL;
        isFocus = false;
        w = this.image.m_07a912561e();
        h = this.image.m_831f5eb1fe();
    }
    private C_7cc051e905 m_1ee829ca97() {
        if (inputStyle == STYLE_LOGIN) {
            return C_7cc051e905.text_input_login;
        }
        return C_7cc051e905.text_input_game;
    }

    private C_7cc051e905 m_213d2c6a32() {
        if (inputStyle == STYLE_LOGIN) {
            return C_7cc051e905.text_input_hint_login;
        }
        return C_7cc051e905.text_input_hint_game;
    }

    public void Paint(C_a97feab23d g) {
        g.m_6a84df0078();
        if (image != null) {
            g.m_ce36af8041(image, x, y);
        } else {
            g.m_d217a1c998(223, 116, 20);
            g.m_6391a24dcf(x, y, w, h, 16);

            if (isFocus) {
                g.m_d217a1c998(255, 255, 255);
            } else {
                g.m_d217a1c998(207, 203, 204);
            }
            g.m_6391a24dcf(x + 2, y + 2, w - 4, h - 4, 14);
        }

        g.m_6b5041ff9a(x + 2, y + 2, w - 4, h - 4);
        C_7cc051e905 v_65daeb1089 = m_1ee829ca97();
        C_7cc051e905 v_34dc426b02 = m_213d2c6a32();

        if (text != null && !text.equals(C_2851929e80.Empty)) {
            if (isFocus) {
                v_65daeb1089.m_c444e8768f(g, textPaint, x + 20, y + (h - v_65daeb1089.m_831f5eb1fe()) / 2 + (type == TYPE_PASSWORD ? 3 : 0) + 2, 0);
                g.m_ce36af8041(imgClear, x + w - 45, y + 16);

            } else {
                v_65daeb1089.m_c444e8768f(g, textPaint, x + 20, y + (h - v_65daeb1089.m_831f5eb1fe()) / 2 + (type == TYPE_PASSWORD ? 3 : 0) + 2, 0);
            }
        } else if (name != null) {
            v_34dc426b02.m_c444e8768f(g, name, x + 20, y + (h - v_34dc426b02.m_831f5eb1fe()) / 2 + 2, 0);
        }
        if (isFocus) {
            if (C_19d3544ad4.gameTick % 20 > 9) {
                int v_54a1da5380 = x + 20;
                if (text != null && text != C_2851929e80.Empty) {
                    v_54a1da5380 = x + v_65daeb1089.m_07a912561e(textPaint) + 20;
                }
                g.m_d217a1c998(v_65daeb1089.color);
                g.m_6391a24dcf(v_54a1da5380, y + 12, 2, h - 20);
            }
        }

        g.m_6a84df0078();
    }

    public void m_85946c2c4b() {
        text = C_2851929e80.Empty;
        m_14cbba3053();
    }

    public void Clear() {
        if (text.length() > 0) {
            text = text.substring(0, text.length() - 1);
            m_14cbba3053();
        }
    }

    public void m_14cbba3053() {
        C_7cc051e905 v_65daeb1089 = m_1ee829ca97();

        int w = v_65daeb1089.m_07a912561e(text);
        if (w > this.w - 90) {
            for (int i = text.length() - 1; i >= 0; i--) {
                String content = text.substring(i);
                if (v_65daeb1089.m_07a912561e(content) > this.w - 90) {
                    textPaint = content;
                    break;
                }
            }
        } else {
            textPaint = text;
        }
        if (type == TYPE_PASSWORD) {
            String v_72321f1231 = "";
            for (int i = 0; i < textPaint.length(); i++) {
                v_72321f1231 += "*";
            }
            textPaint = v_72321f1231;
        }
    }

    public void PointerClicked(int x, int y) {
        if (x >= this.x + w - 40 && x <= this.x + w && y >= this.y && y <= this.y + h) {
            m_85946c2c4b();
            isFocus = true;
        } else if (x >= this.x && x <= this.x + w - 40 && y >= this.y && y <= this.y + h) {
            isFocus = true;
            if (!C_fa37b48a16.isPC) {
                keyboard = C_808a5449ef.m_d114d40503(text, type == TYPE_NUMBER ? C_4c4e1a8a50.NumberPad : C_4c4e1a8a50.Default, false, false, type == TYPE_PASSWORD, false, this.name);
            }
        } else {
            isFocus = false;
            if (keyboard != null) {
                keyboard = null;
            }
        }
    }

    public void KeyPress(int v_46566f00c5) {
        if (!isFocus) {
            return;
        }
        if (v_46566f00c5 == Input.Keys.BACKSPACE) {
            Clear();
            return;
        }
        if ((v_46566f00c5 == Input.Keys.ENTER) && command != null) {
            command.PerformAction();
        }
        //if (MyKeyMap.KeyInputs.Contains(keyCode) && text.length() < maxTextLength)
        if (text.length() < maxTextLength) {
            char v_0f1ee8b12a = C_9af35c26de.keycodeToChar(v_46566f00c5, C_9af35c26de.isShiftPressed());
            if (type == TYPE_NORMAL) {
                text += v_0f1ee8b12a;
            }
            if (type == TYPE_NUMBER && numbers.contains(String.valueOf(v_0f1ee8b12a))) {
                text += v_0f1ee8b12a;
            }
            if (type == TYPE_USERNAME && usernames.contains(String.valueOf(v_0f1ee8b12a))) {
                text += v_0f1ee8b12a;
            }
            if (type == TYPE_PASSWORD && passwords.contains(String.valueOf(v_0f1ee8b12a))) {
                text += v_0f1ee8b12a;
            }
            if (C_fa37b48a16.isPC && type != TYPE_PASSWORD && type != TYPE_USERNAME) {
                text = C_d9a438cf4e.m_76c80bba0e(text);
            }
            m_14cbba3053();
        }
    }

    public String m_76c80bba0e() {
        return text;
    }

    public void m_b252ee0485(String text) {
        if (text != null) {
            this.text = text;
            m_14cbba3053();
        }
    }

    public void Update() {
        if (isFocus && keyboard != null && !C_fa37b48a16.isPC) {
            String text = keyboard.text;
            m_b252ee0485(text);
            if (keyboard.status == C_808a5449ef.C_5051a1e805.Done && command != null) {
                command.PerformAction();
                isFocus = false;
                keyboard = null;
            }
            if (keyboard.status == C_808a5449ef.C_5051a1e805.Canceled) {
                isFocus = false;
                keyboard = null;
            }
        }
    }
}