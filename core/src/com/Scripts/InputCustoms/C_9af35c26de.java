package com.Scripts.InputCustoms;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class C_9af35c26de {

    public static char keycodeToChar(int v_5a7839e408, boolean v_bb905f9215) {
        if (v_5a7839e408 >= Input.Keys.A && v_5a7839e408 <= Input.Keys.Z) {
            char c = (char) ('a' + (v_5a7839e408 - Input.Keys.A));
            return v_bb905f9215 ? Character.toUpperCase(c) : c;
        }
        if (v_5a7839e408 >= Input.Keys.NUM_0 && v_5a7839e408 <= Input.Keys.NUM_9) {
            char c = (char) ('0' + (v_5a7839e408 - Input.Keys.NUM_0));
            if (!v_bb905f9215) return c;
            switch (c) {
                case '1': return '!';
                case '2': return '@';
                case '3': return '#';
                case '4': return '$';
                case '5': return '%';
                case '6': return '^';
                case '7': return '&';
                case '8': return '*';
                case '9': return '(';
                case '0': return ')';
            }
        }
        if (v_5a7839e408 >= Input.Keys.NUMPAD_0 && v_5a7839e408 <= Input.Keys.NUMPAD_9) {
            return (char) ('0' + (v_5a7839e408 - Input.Keys.NUMPAD_0));
        }
        switch (v_5a7839e408) {
            case Input.Keys.SPACE: return ' ';
            case Input.Keys.ENTER: return '\n';
            case Input.Keys.TAB: return '\t';
            case Input.Keys.COMMA: return v_bb905f9215 ? '<' : ',';
            case Input.Keys.PERIOD: return v_bb905f9215 ? '>' : '.';
            case Input.Keys.SLASH: return v_bb905f9215 ? '?' : '/';
            case Input.Keys.BACKSLASH: return v_bb905f9215 ? '|' : '\\';
            case Input.Keys.SEMICOLON: return v_bb905f9215 ? ':' : ';';
            case Input.Keys.APOSTROPHE: return v_bb905f9215 ? '"' : '\'';
            case Input.Keys.LEFT_BRACKET: return v_bb905f9215 ? '{' : '[';
            case Input.Keys.RIGHT_BRACKET: return v_bb905f9215 ? '}' : ']';
            case Input.Keys.MINUS: return v_bb905f9215 ? '_' : '-';
            case Input.Keys.EQUALS: return v_bb905f9215 ? '+' : '=';
            case Input.Keys.GRAVE: return v_bb905f9215 ? '~' : '`';
        }

        return 0;
    }

    public static boolean isShiftPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) || Gdx.input.isKeyPressed(Input.Keys.SHIFT_RIGHT);
    }
}
