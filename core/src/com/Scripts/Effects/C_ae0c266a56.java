package com.Scripts.Effects;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_ae0c266a56 extends C_92db69fc0e {
    public C_e881af25e9 effectImage;

    public int countLoop;

    public int x;

    public int y;

    public int anchor;

    public int dx;

    public int dy;

    public int transform;

    public C_ae0c266a56(C_aa912bb9b3 entity, int v_1b0c588e53, int countLoop, int dx, int dy, int anchor) {
        this.entity = entity;
        effectImage = C_3759554887.instance.effectImages.Get(v_1b0c588e53);
        this.countLoop = countLoop;
        this.x = entity.x;
        this.y = entity.y;
        this.dx = dx;
        this.dy = dy;
        this.anchor = anchor;
        transform = -1;
    }

    public C_ae0c266a56(C_aa912bb9b3 entity, int v_1b0c588e53, int countLoop, int dx, int dy, int anchor, int transform) {
        this.entity = entity;
        effectImage = C_3759554887.instance.effectImages.Get(v_1b0c588e53);
        this.countLoop = countLoop;
        this.x = entity.x;
        this.y = entity.y;
        this.dx = dx;
        this.dy = dy;
        this.anchor = anchor;
        this.transform = transform;
    }

    public C_ae0c266a56(int v_1b0c588e53, int countLoop, int x, int y, int anchor, int transform) {
        effectImage = C_3759554887.instance.effectImages.Get(v_1b0c588e53);
        this.countLoop = countLoop;
        this.x = x;
        this.y = y;
        this.anchor = anchor;
        this.transform = transform;
    }

    public C_ae0c266a56(C_aa912bb9b3 entity, C_e881af25e9 effectImage, int countLoop, int dx, int dy, int anchor, int transform) {
        this.entity = entity;
        this.effectImage = effectImage;
        this.countLoop = countLoop;
        this.x = entity.x;
        this.y = entity.y;
        this.dx = dx;
        this.dy = dy;
        this.anchor = anchor;
        this.transform = transform;
    }

    @Override
    public boolean IsClear() {
        return countLoop <= 0;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        if (entity == null && countLoop <= 0) {
            return;
        }
        if (effectImage == null || effectImage.icons.Count() == 0) {
            return;
        }
        if (entity != null) {
            C_26cac87e5f.instance.m_e54fff262e(g, effectImage.icons.Get(tick), x - dx * entity.dir, y - dy, transform == -1 ? (entity.dir == 1 ? 0 : 2) : transform, anchor == -1 ? ((entity.dir == -1) ? C_e21e0cb3e3.BOTTOM_LEFT : C_e21e0cb3e3.BOTTOM_RIGHT) : anchor);
        } else {
            C_26cac87e5f.instance.m_e54fff262e(g, effectImage.icons.Get(tick), x, y, transform, anchor);
        }
    }

    @Override
    public void Update() {
        if (countLoop <= 0) {
            return;
        }
        if (effectImage != null && effectImage.icons.Count() > 0) {
            long v_ad18b07a34 = C_2851929e80.m_2f44611abc();
            if (currentTick == 0) {
                currentTick = v_ad18b07a34;
            } else if (v_ad18b07a34 - currentTick > effectImage.delay) {
                if (tick < effectImage.icons.Count() - 1) {
                    tick++;
                } else {
                    tick = 0;
                    countLoop--;
                }
                currentTick = v_ad18b07a34;
            }
        }
    }
}
