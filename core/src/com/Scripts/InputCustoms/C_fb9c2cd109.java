package com.Scripts.InputCustoms;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class C_fb9c2cd109 {

    public static C_2f74640b42<Integer> KeyInputs;
    public static C_2f74640b42<Integer> KeyActions;

    static {
        KeyInputs = new C_2f74640b42<>();
        KeyInputs.add(Input.Keys.A);
        KeyInputs.add(Input.Keys.B);
        KeyInputs.add(Input.Keys.C);
        KeyInputs.add(Input.Keys.D);
        KeyInputs.add(Input.Keys.E);
        KeyInputs.add(Input.Keys.F);
        KeyInputs.add(Input.Keys.G);
        KeyInputs.add(Input.Keys.H);
        KeyInputs.add(Input.Keys.I);
        KeyInputs.add(Input.Keys.J);
        KeyInputs.add(Input.Keys.K);
        KeyInputs.add(Input.Keys.L);
        KeyInputs.add(Input.Keys.M);
        KeyInputs.add(Input.Keys.N);
        KeyInputs.add(Input.Keys.O);
        KeyInputs.add(Input.Keys.P);
        KeyInputs.add(Input.Keys.Q);
        KeyInputs.add(Input.Keys.R);
        KeyInputs.add(Input.Keys.S);
        KeyInputs.add(Input.Keys.T);
        KeyInputs.add(Input.Keys.U);
        KeyInputs.add(Input.Keys.V);
        KeyInputs.add(Input.Keys.W);
        KeyInputs.add(Input.Keys.X);
        KeyInputs.add(Input.Keys.Y);
        KeyInputs.add(Input.Keys.Z);

        // Space, ký tự số, và các ký tự khác
        KeyInputs.add(Input.Keys.SPACE);
        KeyInputs.add(Input.Keys.GRAVE); // backquote `
        KeyInputs.add(Input.Keys.NUM_0);
        KeyInputs.add(Input.Keys.NUM_1);
        KeyInputs.add(Input.Keys.NUM_2);
        KeyInputs.add(Input.Keys.NUM_3);
        KeyInputs.add(Input.Keys.NUM_4);
        KeyInputs.add(Input.Keys.NUM_5);
        KeyInputs.add(Input.Keys.NUM_6);
        KeyInputs.add(Input.Keys.NUM_7);
        KeyInputs.add(Input.Keys.NUM_8);
        KeyInputs.add(Input.Keys.NUM_9);

        // Một số ký tự đặc biệt
        KeyInputs.add(Input.Keys.MINUS);
        KeyInputs.add(Input.Keys.PLUS);
        KeyInputs.add(Input.Keys.AT);
        KeyInputs.add(Input.Keys.STAR);
        KeyInputs.add(Input.Keys.LEFT_BRACKET);
        KeyInputs.add(Input.Keys.RIGHT_BRACKET);
        KeyInputs.add(Input.Keys.BACKSLASH);
        KeyInputs.add(Input.Keys.SEMICOLON);
        KeyInputs.add(Input.Keys.PERIOD);
        KeyInputs.add(Input.Keys.COMMA);
        KeyInputs.add(Input.Keys.SLASH);
        KeyInputs.add(Input.Keys.COLON);
        KeyInputs.add(Input.Keys.EQUALS);

        // KeyActions
        KeyActions = new C_2f74640b42<>();
        KeyActions.add(Input.Keys.F1);
        KeyActions.add(Input.Keys.F2);
        KeyActions.add(Input.Keys.TAB);
        KeyActions.add(Input.Keys.UP);
        KeyActions.add(Input.Keys.DOWN);
        KeyActions.add(Input.Keys.LEFT);
        KeyActions.add(Input.Keys.RIGHT);
        KeyActions.add(Input.Keys.ENTER);      // Return
        KeyActions.add(Input.Keys.BACKSPACE);
        KeyActions.add(Input.Keys.SHIFT_LEFT);
        KeyActions.add(Input.Keys.SHIFT_RIGHT);
        KeyActions.add(Input.Keys.ESCAPE);
    }

    public static int mapShiftKey(int v_b657e0d1ad) {
        boolean v_e6898d8fa3 = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) || Gdx.input.isKeyPressed(Input.Keys.SHIFT_RIGHT);
        if (!v_e6898d8fa3) return v_b657e0d1ad;
        switch (v_b657e0d1ad) {
            case Input.Keys.NUM_1: return '!';
            case Input.Keys.NUM_2: return '@';
            case Input.Keys.NUM_3: return '#';
            case Input.Keys.NUM_4: return '$';
            case Input.Keys.NUM_5: return '%';
            case Input.Keys.NUM_6: return '^';
            case Input.Keys.NUM_7: return '&';
            case Input.Keys.NUM_8: return '*';
            case Input.Keys.NUM_9: return '(';
            case Input.Keys.NUM_0: return ')';
            case Input.Keys.MINUS: return '_';
            case Input.Keys.EQUALS: return '+';
            case Input.Keys.BACKSLASH: return '|';
            case Input.Keys.LEFT_BRACKET: return '{';
            case Input.Keys.RIGHT_BRACKET: return '}';
            case Input.Keys.SEMICOLON: return ':';
            case Input.Keys.APOSTROPHE: return '"';
            case Input.Keys.COMMA: return '<';
            case Input.Keys.PERIOD: return '>';
            case Input.Keys.SLASH: return '?';
        }
        return v_b657e0d1ad;
    }

    public static boolean keyDown(int v_b657e0d1ad) {
        if (C_fb9c2cd109.KeyInputs.contains(v_b657e0d1ad) || C_fb9c2cd109.KeyActions.contains(v_b657e0d1ad)) {
            int v_273bbe40bb = mapShiftKey(v_b657e0d1ad);
            C_19d3544ad4.KeyPress(v_273bbe40bb);
        }
        switch (v_b657e0d1ad) {
            case Input.Keys.UP:
                C_22ff7b969a.isMoveUp = true;
                break;
            case Input.Keys.LEFT:
                C_22ff7b969a.isMoveLeft = true;
                break;
            case Input.Keys.RIGHT:
                C_22ff7b969a.isMoveRight = true;
                break;
        }
        return true;
    }

    public static boolean keyUp(int v_b657e0d1ad) {
        switch (v_b657e0d1ad) {
            case Input.Keys.UP:
                C_22ff7b969a.isMoveUp = false;
                break;
            case Input.Keys.LEFT:
                C_22ff7b969a.isMoveLeft = false;
                break;
            case Input.Keys.RIGHT:
                C_22ff7b969a.isMoveRight = false;
                break;
        }
        return true;
    }


}

