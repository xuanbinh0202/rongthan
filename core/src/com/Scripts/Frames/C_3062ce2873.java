package com.Scripts.Frames;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_3062ce2873 {
    public int id;

    public C_2f74640b42<Integer> icons = new C_2f74640b42<>();

    public int dx;

    public int dy;

    public int delay;

    public long updateTime;

    public int tick;

    public int layer;

    public void Update(long v_36d8633421) {
        if (v_36d8633421 - updateTime > delay) {
            if (tick < icons.Count() - 1) {
                tick++;
            } else {
                tick = 0;
            }
            updateTime = v_36d8633421;
        }
    }

    public void Paint(C_a97feab23d g, int x, int y, int dir) {
        int _dx = (int) (dx * C_a97feab23d.zoomLevel);
        ;
        int _dy = (int) (dy * C_a97feab23d.zoomLevel);
        C_26cac87e5f.instance.m_257a3bb7d8(g, icons.Get(tick), x + _dx * dir, y + _dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.TOP_CENTER);

        //GraphicManager.instance.Draw(g, icons[tick], x + dx * dir, y + dy, (dir == 1) ? 0 : 2, StaticObj.TOP_CENTER);
    }
}
