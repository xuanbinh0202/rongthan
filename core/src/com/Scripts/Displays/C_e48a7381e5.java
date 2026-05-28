package com.Scripts.Displays;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public class C_e48a7381e5 {
    private static C_05bd58bbbc imgGoc = C_19d3544ad4.m_641c80751b("imgGoc.png");

    public int limitTime = 100;

    public int tick;

    public String content;

    public C_2f74640b42<String> contents = new C_2f74640b42<>();

    public int sayWidth = 400;

    public String[] says;

    public int w;

    public int h;

    public C_e48a7381e5() {

    }

    public void Paint(C_a97feab23d g, int x, int y, int dir) {
        if (says != null && says.length > 0) {
            m_0d3fd5101c(g, x - w / 2 - 1, y - h - 40, w, h);
            g.m_ce36af8041(x - dir * 20, y - 42, imgGoc, (dir != 1) ? 2 : 0, C_a97feab23d.TOP | C_a97feab23d.HCENTER);
            int v_d017d24935 = C_7cc051e905.text_black.m_831f5eb1fe();
            int dis = (h - v_d017d24935 * says.length - 5 * (says.length - 1)) / 2;
            for (int i = 0; i < says.length; i++) {
                C_7cc051e905.text_black.m_c444e8768f(g, says[i], x, y - h - 40 + dis + (v_d017d24935 + 5) * i, 2);
            }
        }
    }

    private void m_0d3fd5101c(C_a97feab23d g, int x, int y, int w, int h) {
        g.m_d217a1c998(0);
        g.m_6391a24dcf(x, y, w, h, 16);
        g.m_d217a1c998(16777215);
        g.m_6391a24dcf(x + 2, y + 2, w - 4, h - 4, 14);
    }

    public void Update() {
        tick++;
        if (tick >= limitTime) {
            tick = 0;
            contents.RemoveAt(0);
            if (contents.Count() != 0) {
                content = contents.Get(0);
                m_4fc378f716();
            }
        }
        if (contents.Count() == 0) {
            tick = 0;
            says = null;
        }
    }

    public void m_baff664666(String text) {
        if (contents.Count() > 10) {
            contents.RemoveAt(0);
        }
        if (contents.Count() > 10 && contents.Contains(text)) {
            return;
        }
        contents.Add(text);
        if (contents.Count() == 1) {
            content = contents.Get(0);
            m_4fc378f716();
        }
    }

    public void m_4fc378f716() {
        sayWidth = 350;
        says = C_7cc051e905.text_black.m_4ac840b2ce(content, sayWidth);
        w = sayWidth + 20;
        if (says.length == 1) {
            w = C_7cc051e905.text_black.getWidthExactOf(says[0]) + 40;
            if (w < 200) {
                w = 200;
            }
        }
        h = says.length * (C_7cc051e905.text_black.m_831f5eb1fe() + 5) + 15;
        if (h < 80) {
            h = 80;
        }
        limitTime = content.length();
        if (limitTime < 200) {
            limitTime = 200;
        }
    }

}