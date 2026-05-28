package com.Scripts.Skills;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Sounds.C_8cd067c951;

import java.io.IOException;

public class C_f1c5a455d1 {
    public static C_f1c5a455d1 instance = new C_f1c5a455d1();

    public C_0a98f7f7c1<Integer, C_acffcd2b9d> effects;
    public C_0a98f7f7c1<Integer, C_b6a425cb3d> darts;
    public C_0a98f7f7c1<Integer, C_61205e54ec> paints;

    public int versionSkillPaint;

    public C_f1c5a455d1() {
        effects = new C_0a98f7f7c1<>();
        darts = new C_0a98f7f7c1<>();
        paints = new C_0a98f7f7c1<>();
        versionSkillPaint = -1;
    }

    public void m_394630e8d7() {
        try {
            for (C_acffcd2b9d v_4193853ccb : effects.values()) {
                for (int icon : v_4193853ccb.icons) {
                    C_26cac87e5f.instance.m_394630e8d7(icon);
                }
            }
            for (C_b6a425cb3d v_11dd04be10 : darts.values()) {
                if (v_11dd04be10.bullet != null) {
                    for (int icon : v_11dd04be10.bullet.icon) {
                        C_26cac87e5f.instance.m_394630e8d7(icon);
                    }
                }
                if (v_11dd04be10.explode != null) {
                    for (int icon : v_11dd04be10.explode.icon) {
                        C_26cac87e5f.instance.m_394630e8d7(icon);
                    }
                }
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void Init() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("skill_paint");
            if (data == null) {
                versionSkillPaint = -1;
                paints.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionSkillPaint = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_b6a425cb3d template = new C_b6a425cb3d();
                template.id = reader.m_6d90971102();
                template.isTarget = reader.m_b6616d8b37();
                template.isLine = reader.m_b6616d8b37();
                template.bullet = new C_5e95de53b2();
                int v_ff26be0c07 = reader.m_e28209e45c();
                for (int j = 0; j < v_ff26be0c07; j++) {
                    template.bullet.icon.Add(reader.m_6d90971102());
                }
                template.bullet.dx = reader.m_6d90971102();
                template.bullet.dy = reader.m_6d90971102();
                template.bullet.delay = reader.m_6d90971102();
                template.explode = new C_5e95de53b2();
                v_ff26be0c07 = reader.m_e28209e45c();
                for (int j = 0; j < v_ff26be0c07; j++) {
                    template.explode.icon.Add(reader.m_6d90971102());
                }
                template.explode.dx = reader.m_6d90971102();
                template.explode.dy = reader.m_6d90971102();
                template.explode.delay = reader.m_6d90971102();
                darts.Add(template.id, template);
            }
            count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_acffcd2b9d effectInfo = new C_acffcd2b9d();
                effectInfo.id = reader.m_6d90971102();
                int v_ff26be0c07 = reader.m_e28209e45c();
                for (int j = 0; j < v_ff26be0c07; j++) {
                    effectInfo.icons.Add(reader.m_6d90971102());
                }
                effectInfo.dx = reader.m_6d90971102();
                effectInfo.dy = reader.m_6d90971102();
                effects.Add(effectInfo.id, effectInfo);
            }
            count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_61205e54ec skillPaint = new C_61205e54ec();
                skillPaint.id = reader.m_6d90971102();
                skillPaint.dxFly = reader.m_6d90971102();
                skillPaint.dyFly = reader.m_6d90971102();
                int v_a2e4b60341 = reader.m_e28209e45c();
                for (int j = 0; j < v_a2e4b60341; j++) {
                    C_e18252d67c v_747091aa53 = new C_e18252d67c();
                    int v_04dbf05d6a = reader.m_6d90971102();
                    if (v_04dbf05d6a != -1) {
                        v_747091aa53.sound = C_8cd067c951.instance.sounds.Get(v_04dbf05d6a);
                    }
                    int v_3468b1cb12 = reader.m_6d90971102();
                    if (v_3468b1cb12 != -1) {
                        v_747091aa53.dart = darts.Get(v_3468b1cb12);
                    }
                    v_747091aa53.timeOut = reader.m_6d90971102();
                    int v_e2ae65b04f = reader.m_e28209e45c();
                    for (int k = 0; k < v_e2ae65b04f; k++) {
                        v_747091aa53.action.Add(reader.m_6d90971102());
                    }
                    ;
                    int v_7d42c1da69 = reader.m_e28209e45c();
                    for (int k = 0; k < v_7d42c1da69; k++) {
                        C_112cdf85f3 v_2d0e957b83 = new C_112cdf85f3();
                        v_2d0e957b83.effectInfo = effects.Get((int) reader.m_6d90971102());
                        v_2d0e957b83.loop = reader.m_e28209e45c();
                        v_747091aa53.effects.Add(v_2d0e957b83);
                    }
                    skillPaint.info.Add(v_747091aa53);
                }
                paints.Add(skillPaint.id, skillPaint);
            }
        } catch (Exception ex) {
            versionSkillPaint = -1;
            darts.Clear();
            effects.Clear();
            paints.Clear();
        }
    }

    public void m_2b7d75675e() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionSkillPaint);
        writer.m_9349723376(darts.Count());
        for (int i = 0; i < darts.Count(); i++) {
            C_b6a425cb3d template = darts.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_3a746f13c3(template.isTarget);
            writer.m_3a746f13c3(template.isLine);
            writer.m_cd6c81cd6c(template.bullet.icon.Count());
            for (int icon : template.bullet.icon) {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(template.bullet.dx);
            writer.m_9349723376(template.bullet.dy);
            writer.m_9349723376(template.bullet.delay);
            writer.m_cd6c81cd6c(template.explode.icon.Count());
            for (int icon : template.explode.icon) {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(template.explode.dx);
            writer.m_9349723376(template.explode.dy);
            writer.m_9349723376(template.explode.delay);
        }
        writer.m_9349723376(effects.Count());
        for (int i = 0; i < effects.Count(); i++) {
            C_acffcd2b9d effectInfo = effects.ElementAt(i).getValue();
            writer.m_9349723376(effectInfo.id);
            writer.m_cd6c81cd6c(effectInfo.icons.Count());
            for (int icon : effectInfo.icons) {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(effectInfo.dx);
            writer.m_9349723376(effectInfo.dy);
        }
        writer.m_9349723376(paints.Count());
        for (int i = 0; i < paints.Count(); i++) {
            C_61205e54ec skillPaint = paints.ElementAt(i).getValue();
            writer.m_9349723376(skillPaint.id);
            writer.m_9349723376(skillPaint.dxFly);
            writer.m_9349723376(skillPaint.dyFly);
            writer.m_cd6c81cd6c(skillPaint.info.Count());
            for (C_e18252d67c info : skillPaint.info) {
                writer.m_9349723376(info.sound == null ? -1 : info.sound.id);
                writer.m_9349723376(info.dart == null ? -1 : info.dart.id);
                writer.m_9349723376((int) (short) info.timeOut);
                writer.m_cd6c81cd6c(info.action.Count());
                for (int action : info.action) {
                    writer.m_9349723376(action);
                }
                writer.m_cd6c81cd6c(info.effects.Count());
                for (C_112cdf85f3 v_d2e543a01e : info.effects) {
                    writer.m_9349723376(v_d2e543a01e.effectInfo.id);
                    writer.m_cd6c81cd6c(v_d2e543a01e.loop);
                }
            }
        }
        C_e4b8f6ee35.m_0fe31a47dc("skill_paint", writer.m_79da3fda32());
    }


}