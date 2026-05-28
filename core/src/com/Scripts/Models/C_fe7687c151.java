package com.Scripts.Models;

import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public class C_fe7687c151 {
    public int minX;
    public int minY;
    public int maxX;
    public int maxY;
    public int x;
    public int y;
    public int w;
    public int h;
    public String name;
    public boolean isShow;
    public int type;
    public int goMap;

    public C_fe7687c151() {

    }

    public C_fe7687c151(int x, int y, int type, int goMap, String name) {
        this.type = type;
        this.goMap = goMap;
        this.name = name;

        this.maxY = y;
        this.minY = y - 150;

        if (type == 0) {
            maxX = x + 20;
            minX = x;
        } else if (type == 1) {
            maxX = x;
            minX = x - 20;
        } else if (type == 2) {
            maxX = x + 100;
            minX = x - 100;
        }

        w = 270;

        if (minX != 0) {
            this.x = minX - w - 20;
        } else {
            this.x = maxX + 20;
        }

        this.y = minY - 100;
        if (type == 2) {
            this.x = x - w / 2;
        }
        h = 60;
    }

    public void paint(C_a97feab23d g) {
        if (isShow) {
            g.m_d217a1c998(0, 0.5f);
            g.m_6391a24dcf(x, y, w, h, 10);
            C_7cc051e905.text_white.m_c444e8768f(g, name, x + w / 2, y + 16, 2);
        }
    }

    public void update() {
        if (type == 1) {
            if (C_22ff7b969a.me.x >= x - 200 && C_22ff7b969a.me.y >= y - 200) {
                isShow = true;
            } else {
                isShow = false;
            }
        } else if (type == 0) {
            if (C_22ff7b969a.me.x <= x + w + 200 && C_22ff7b969a.me.y >= y - 200) {
                isShow = true;
            } else {
                isShow = false;
            }
        } else if (type == 2) {
            if (C_22ff7b969a.me.x >= x - 200 && C_22ff7b969a.me.x <= x + w + 200 && C_22ff7b969a.me.y >= y - 200) {
                isShow = true;
            } else {
                isShow = false;
            }
        }
    }
}