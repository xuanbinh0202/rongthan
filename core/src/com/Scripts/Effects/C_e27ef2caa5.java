package com.Scripts.Effects;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_e27ef2caa5 extends C_92db69fc0e {
    public C_9741f3f69e template;
    public long time;
    public long endTime;
    public static C_05bd58bbbc imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_effect_bgr");
    public int w;
    public int h;

    public C_e27ef2caa5(C_aa912bb9b3 entity, int templateId, long time) {
        this.entity = entity;
        template = C_3759554887.instance.effectTemplates.Get(templateId);
        this.time = time;
        endTime = C_2851929e80.m_2f44611abc() + time;
        w = imgBgr.m_07a912561e();
        h = imgBgr.m_831f5eb1fe();
    }

    public void Paint(C_a97feab23d g) {
        if (entity == null || time <= 0) {
            return;
        }
        C_e881af25e9 effectImage = template.effectImage;
        if (effectImage == null || effectImage.icons.Count() == 0) {
            return;
        }
        if (entity instanceof C_22ff7b969a) {
            C_22ff7b969a player = (C_22ff7b969a) entity;
            if (player.body != null && player.body.icon == player.body.template.fly) {
                float angle = player.dir == 1 ? 270 : 90;
                C_26cac87e5f.instance.m_e54fff262e(g, effectImage.icons.Get(tick), entity.x - effectImage.dx * entity.dir + entity.w * entity.dir, entity.y - entity.h * 2 / 3, angle, entity.dir == 1 ? C_a97feab23d.VCENTER | C_a97feab23d.RIGHT : C_a97feab23d.VCENTER | C_a97feab23d.LEFT);
                return;
            }
        }
        C_26cac87e5f.instance.m_e54fff262e(g, effectImage.icons.Get(tick), entity.x - effectImage.dx * entity.dir, entity.y + effectImage.dy, entity.dir == 1 ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

    public void m_5d7b90f479(C_a97feab23d g, int x, int y) {
        if (template.iconId == -1) {
            return;
        }
        g.m_ce36af8041(imgBgr, x, y, C_e21e0cb3e3.BOTTOM_RIGHT);
        C_26cac87e5f.instance.m_e54fff262e(g, template.iconId, x - w / 2, y - h / 2, 0, C_e21e0cb3e3.VCENTER_HCENTER);
        C_7cc051e905.text_mini_yellow.m_c444e8768f(g, m_69dbb0437e(), x - w / 2 + 2, y - h / 2, 2, C_7cc051e905.text_mini_grey);
    }

    public String m_69dbb0437e() {
        long num = time / 1000;
        if (num < 1000) {
            return num + "s";
        } else if (num < 60000) {
            return (num / 60) + "'";
        } else {
            return (num / 3600) + "h";
        }
    }

    public void Update() {
        if (template.isClearWhenDie && entity.m_848e599ccb()) {
            time = 0;
        } else {
            time = endTime - System.currentTimeMillis();
        }
        C_e881af25e9 effectImage = template.effectImage;
        if (effectImage != null && effectImage.icons.Count() > 0) {
            long v_cf1a1b1089 = C_2851929e80.m_2f44611abc();
            if (v_cf1a1b1089 - currentTick > effectImage.delay) {
                if (tick < effectImage.icons.Count() - 1) {
                    tick++;
                } else {
                    tick = 0;
                }
                currentTick = v_cf1a1b1089;
            }
        }
    }

    public boolean IsClear() {
        return time <= 0;
    }
}