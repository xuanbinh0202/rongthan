package com.Scripts.Screens;

import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_8a16424191;

public abstract class C_dba850d58b {

    public C_d52334bc0e screenManager;

    public C_dba850d58b(C_d52334bc0e screenManager) {
        this.screenManager = screenManager;
    }

    public abstract void Update();

    public abstract void Paint(C_a97feab23d g);

    public void m_a0e0abbc0c() {
        C_d52334bc0e.instance.currentScreen = this;
        C_8a16424191.stopAll();
    }

    public abstract void KeyPress(int v_e5bcb891ec);

    public abstract void PointerClicked(int x, int y);

    public abstract void PointerReleased(int x, int y);

    public abstract void PointerMove(int x, int y);
}
