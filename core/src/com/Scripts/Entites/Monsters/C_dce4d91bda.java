package com.Scripts.Entites.Monsters;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_df178e1a02;
import com.Scripts.Models.C_e21e0cb3e3;
import com.badlogic.gdx.graphics.Color;
import java.util.Map;

public class C_dce4d91bda extends C_d91bd453f1 {
    public static C_05bd58bbbc shadowBig = C_19d3544ad4.m_641c80751b("shadowBig.png");

    public C_dce4d91bda(int templateId) {
        super(templateId);
    }

    public void m_9ae5870a21(C_a97feab23d g, int x, int y) {
        int num = (int) (hp * 150L / maxHp);
        if (num != 0) {
            g.m_d217a1c998(0);
            g.m_6391a24dcf(x - 72, y, 154, 16);
            g.m_d217a1c998(Color.RED);
            g.m_6391a24dcf(x - 70, y + 2, num, 12);
        }
    }

    public void m_68c5357817(C_a97feab23d g) {
        if (!m_f7cb118140()) {
            return;
        }
        g.m_ce36af8041(shadowBig, xSd, ySd, 3);
    }

    public void m_9be481cf44(C_0a98f7f7c1<C_22ff7b969a, Long> targets) {
        for (Map.Entry<C_22ff7b969a, Long> entry : targets.entrySet()) {
            C_22ff7b969a p = entry.getKey();
            long v_247dc2d095 = entry.getValue();
            Long v_a227980870 = this.targets.get(p);
            if (v_a227980870 != null) {
                this.targets.put(p, v_a227980870 + v_247dc2d095);
            } else {
                this.targets.put(p, v_247dc2d095);
            }
        }
        status = C_e7c316101f.ATTACK;
        C_df178e1a02.tShock = 10;
        effects.Add(new C_ae0c266a56(this, 8, 1, -80, h * 2 / 3 - 30, C_e21e0cb3e3.VCENTER_HCENTER));
    }

    public void m_0fbcfe27ce() {
        iconPaint = template.iconInjure;
        if (C_19d3544ad4.gameTick % 10 == 0) {
            effects.Add(new C_ae0c266a56(this, 9, 1, C_2851929e80.random(0, w / 2) * (C_2851929e80.r.m_b8937570f2(2) == 0 ? 1 : (-1)), C_2851929e80.random(h / 4, h), C_e21e0cb3e3.VCENTER_HCENTER));
        }
    }
}
