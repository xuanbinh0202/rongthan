package com.Scripts.Frames;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_dc61b094ba {
    public int id;

    public C_2f74640b42<Integer> icons = new C_2f74640b42<>();

    public int dx;

    public int dy;

    public int delay;

    public long updateTime;

    public int tick;

    public void Update(long v_435590d053) {
        if (v_435590d053 - updateTime > delay) {
            if (tick < icons.Count() - 1) {
                tick++;
            } else {
                tick = 0;
            }
            updateTime = v_435590d053;
        }
    }

    public void Paint(C_a97feab23d g, int x, int y) {
        C_26cac87e5f.instance.m_e54fff262e(g, icons.Get(tick), x + dx, y + dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

}