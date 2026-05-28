package com.Scripts.Models;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_cc9dce58d5;

public class C_ad1b886588 {
    public int id;

    public String text;

    public boolean isNotClear;

    public long time;

    public long endTime;

    public C_ad1b886588(int id) {
        this.id = id;
    }

    public void setInfo(String text, long time) {
        if (time == -1) {
            isNotClear = true;
        } else {
            isNotClear = false;
        }
        this.time = time;
        endTime = C_2851929e80.m_2f44611abc() + time;
        this.text = text;
    }

    public String m_69dbb0437e() {
        long num = time / 1000;
        if (num < 1000) {
            return num + "s";
        } else if (num < 3600) {
            return (num / 60) + "'";
        } else {
            return (num / 3600) + "h";
        }
    }

    public void Paint(C_a97feab23d g, int x, int y) {
        if (isNotClear) {
            C_7cc051e905.text_yellow.m_c444e8768f(g, text, x, y, 0, C_7cc051e905.text_grey);
        } else {
            C_7cc051e905.text_yellow.m_c444e8768f(g, text + " " + m_69dbb0437e(), x, y, 0, C_7cc051e905.text_grey);
        }
    }

    public void Update() {
        time = endTime - C_2851929e80.m_2f44611abc();
        if (time <= 0 && !isNotClear) {
            C_cc9dce58d5.messageTimes.Remove(this);
        }
    }
}