package com.Scripts.Entites.Monsters;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_26cac87e5f;

public class C_eb149aa34d {
    public int id;

    public int rangeMove;

    public int speed;

    public int type;

    public String name;

    public C_2f74640b42<Integer> iconsMove = new C_2f74640b42<>();
    public C_2f74640b42<Integer> iconsStand = new C_2f74640b42<>();

    public int iconInjure;

    public int iconAttack;

    public C_96314e1451 dart;

    public int w;

    public int h;

    public int dx;

    public int dy;

    public void m_0c86764b9a() {
        try {
            for (int id : iconsMove) {
                C_26cac87e5f.instance.m_394630e8d7(id);
            }
            for (int id : iconsStand) {
                C_26cac87e5f.instance.m_394630e8d7(id);
            }
            C_26cac87e5f.instance.m_394630e8d7(iconInjure);
            C_26cac87e5f.instance.m_394630e8d7(iconAttack);
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }
}
