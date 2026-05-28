package com.Scripts.InputCustoms;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class C_808a5449ef {

    public enum C_5051a1e805 {
        Visible,
        Done,
        Canceled
    }

    public String text = "";
    public boolean active = false;
    public C_5051a1e805 status = C_5051a1e805.Visible;

    public static C_808a5449ef m_d114d40503(
            String text,
            C_4c4e1a8a50 v_0340ce4f60,
            boolean v_db710394a0,
            boolean v_a8e046a659,
            boolean v_d060f90df0,
            boolean v_c31bbd1d9a,
            String v_e5fa92d9ce
    ) {
        C_808a5449ef keyboard = new C_808a5449ef();
        keyboard.text = text == null ? "" : text;
        keyboard.active = true;
        keyboard.status = C_5051a1e805.Visible;



        Gdx.input.getTextInput(new Input.TextInputListener() {
                                   @Override
                                   public void input(String input) {
                                       keyboard.text = input;
                                       keyboard.status = C_5051a1e805.Done;
                                       keyboard.active = false;
                                   }

                                   @Override
                                   public void canceled() {
                                       keyboard.status = C_5051a1e805.Canceled;
                                       keyboard.active = false;
                                   }
                               },
                v_e5fa92d9ce == null ? "" : v_e5fa92d9ce,
                keyboard.text,
                "");

        return keyboard;
    }

    public static C_808a5449ef m_d114d40503(String text) {
        return m_d114d40503(text, C_4c4e1a8a50.Default,
                false, false, false, false, "");
    }
}


