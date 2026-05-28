package com.Scripts.Effects;

import com.Scripts.Cores.C_2f74640b42;

public class C_e881af25e9 {
    public int id;

    public int dx;

    public int dy;

    public long delay;

    public C_2f74640b42<Integer> icons;

    public C_e881af25e9() {

    }

    public C_e881af25e9(int id, int dx, int dy, int delay, C_2f74640b42<Integer> v_1ad600fa63) {
        this.id = id;
        this.dx = dx;
        this.dy = dy;
        this.delay = delay;
        this.icons = new C_2f74640b42<>();
        this.icons.AddRange(v_1ad600fa63);
    }
}
