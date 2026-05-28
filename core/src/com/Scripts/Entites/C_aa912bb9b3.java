package com.Scripts.Entites;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Effects.C_e27ef2caa5;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.Map;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_d52334bc0e;

public abstract class C_aa912bb9b3 {
    public int id;

    public String name;

    public int gender = -1;

    public long hp;

    public long mp;

    public long maxHp;

    public long maxMp;

    public int speed;

    public int dir = 1;

    public String status;

    public int lastStatus;

    public int w;

    public int h;

    public int x;

    public int y;

    public int frame;

    public int frameIndex;

    public int frameIcon;

    public long timeFrame;

    public int xSd;

    public int ySd;

    public boolean isDie;

    public boolean isBlind;

    public boolean isBindByAmulet;

    public C_2f74640b42<C_92db69fc0e> effects = new C_2f74640b42<>();

    public boolean isChocolate;

    public boolean isIce;

    public long hpShow;

    public int frameTick;

    public boolean isLockMove;

     /*public int id;

     public int level;

     public long hp;

     public long maxHp;

     public boolean isLockMove;

     public boolean isDie;

     public int x;

     public int y;

     public int dir;

     public int w;

     public int h;

     public long hpShow;


     public List<Effect> effects = new List<Effect>();

     public abstract void StartDie();*/

    public boolean m_848e599ccb() {
        return hp <= 0 || isDie;
    }

    public abstract void Paint(C_a97feab23d g);

    public void m_68c5357817(C_a97feab23d g) {
        if (!m_f7cb118140()) {
            return;
        }
        g.m_ce36af8041(Map.bong, xSd, ySd - 3, C_e21e0cb3e3.VCENTER_HCENTER);
    }

    public boolean m_f7cb118140() {
        if (y < C_d52334bc0e.instance.gameScreen.cmy - 100) {
            return false;
        }
        if (y > C_d52334bc0e.instance.gameScreen.cmy + C_19d3544ad4.h + 100) {
            return false;
        }
        if (x < C_d52334bc0e.instance.gameScreen.cmx - 100) {
            return false;
        }
        if (x > C_d52334bc0e.instance.gameScreen.cmx + C_19d3544ad4.w + 100) {
            return false;
        }
        return true;
    }


    public void Update() {
        m_b2a51ba69d();
        if (hp < hpShow) {
            hpShow -= Math.max((hpShow - hp) / 2, 1);
        } else if (hp > hpShow) {
            hpShow += Math.max((hp - hpShow) / 2, 1);
        }
        m_78251409c7();
    }

    public void m_b2a51ba69d() {
        boolean isBlind = false;
        boolean isChocolate = false;
        boolean isStun = false;
        for (int i = 0; i < effects.Count(); i++) {
            C_92db69fc0e v_b7d333491d = effects.Get(i);
            try {
                if (v_b7d333491d.IsClear()) {
                    effects.RemoveAt(i);
                    i--;
                } else {
                    v_b7d333491d.Update();
                    if (v_b7d333491d instanceof C_e27ef2caa5) {
                        C_e27ef2caa5 v_2d89c0bbd2 = (C_e27ef2caa5) v_b7d333491d;
                        if (v_2d89c0bbd2.template != null) {
                            if (v_2d89c0bbd2.template.isStun) {
                                isStun = true;
                            }
                            if (v_2d89c0bbd2.template.id == 0) {
                                isBlind = true;
                            }
                            if (v_2d89c0bbd2.template.id == 2) {
                                isChocolate = true;
                            }
                        }
                    }
                }
            } catch (Exception ex) {
                C_c1ab3d310e.m_0a0c2016d4(ex);
            }
        }
        this.isChocolate = isChocolate;
        this.isLockMove = isStun;
        this.isBlind = isBlind;
    }

    public void m_78251409c7() {
        int num = 0;
        xSd = x;
        if (Map.m_e83343874a(x, y)) {
            ySd = y;
            return;
        }
        ySd = y;
        while (num < 30) {
            num++;
            ySd += Map.size;
            if (Map.m_e83343874a(xSd, ySd)) {
                if (ySd % Map.size != 0) {
                    ySd -= ySd % Map.size;
                }
                break;
            }
        }
    }

}
