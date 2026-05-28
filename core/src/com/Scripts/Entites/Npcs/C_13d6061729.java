package com.Scripts.Entites.Npcs;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Displays.C_e48a7381e5;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Tasks.C_777a6df75a;

public class C_13d6061729 extends C_aa912bb9b3 {
    public C_3ea4e1bc81 template;

    public int tick;

    public C_e48a7381e5 chatInfo;

    public static C_05bd58bbbc imgQuesion = C_19d3544ad4.m_641c80751b("imgQuesion.png");

    public C_13d6061729() {
        chatInfo = new C_e48a7381e5();
    }

    public void Paint(C_a97feab23d g) {
        if (C_22ff7b969a.isLoadingMap || !m_f7cb118140()) {
            return;
        }
        if (template.id == 3) {
            return;
        }
        try {
            C_26cac87e5f.instance.m_e54fff262e(g, template.icons.Get(frame), x + template.dx, y + template.dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
            if (template.id != 3) {
                int num = h + C_7cc051e905.text_yellow.m_831f5eb1fe() + 10;
                if (C_22ff7b969a.me.npcFocus != null && C_22ff7b969a.me.npcFocus.equals(this)) {
                    g.m_ce36af8041(C_cc9dce58d5.imgSelect, x, y + template.dy - h - 15, 3);
                    C_7cc051e905.text_yellow.m_c444e8768f(g, template.name, x, y + template.dy - (num += 15), 2, C_7cc051e905.text_grey);
                } else {
                    C_7cc051e905.text_yellow.m_c444e8768f(g, template.name, x, y + template.dy - num, 2, C_7cc051e905.text_grey);
                }
                try {
                    if (C_22ff7b969a.me.task != null) {
                        C_777a6df75a v_ca104b34a1 = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index);
                        if (v_ca104b34a1.npcId != -1 && v_ca104b34a1.npcId == template.id) {
                            g.m_ce36af8041(imgQuesion, x, y + template.dy - num - (frame == 0 ? 0 : 2), C_e21e0cb3e3.BOTTOM_HCENTER);
                        }
                    }
                } catch (Exception ex) {
                    C_c1ab3d310e.m_0a0c2016d4(ex);
                }
            }
            chatInfo.Paint(g, x, y - h, dir);
            for (C_92db69fc0e v_42d29f3af6 : effects) {
                v_42d29f3af6.Paint(g);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void Update() {
        super.m_b2a51ba69d();
        chatInfo.Update();
        tick++;
        if (template.icons.Count() == 2) {
            if (tick > 30) {
                tick = 0;
            }
            if (tick % 15 < 5) {
                frame = 0;
            } else {
                frame = 1;
            }
        } else {
            if (tick > 5) {
                tick = 0;
                if (frame >= template.icons.Count() - 1) {
                    frame = 0;
                } else {
                    frame++;
                }
            }
        }
    }

    public void Init() {
        w = template.w;
        h = template.h;
    }

    public void m_baff664666(String info) {
        chatInfo.m_baff664666(info);
    }
}