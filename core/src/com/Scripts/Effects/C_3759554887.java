package com.Scripts.Effects;

import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;

import java.io.IOException;

public class C_3759554887 {
    public static C_3759554887 instance = new C_3759554887();

    public C_0a98f7f7c1<Integer, C_e881af25e9> effectImages;
    public C_0a98f7f7c1<Integer, C_9741f3f69e> effectTemplates;
    public int versionEffect;

    public C_3759554887() {
        effectImages = new C_0a98f7f7c1<>();
        effectTemplates = new C_0a98f7f7c1<>();
        versionEffect = -1;
    }

    public void Init() {
        m_0903344ad0();
    }

    private void m_0903344ad0() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("effect");
            if (data == null) {
                versionEffect = -1;
                effectTemplates.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionEffect = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_e881af25e9 v_74ab3fde58 = new C_e881af25e9();
                v_74ab3fde58.id = reader.m_6d90971102();
                v_74ab3fde58.dx = reader.m_6d90971102();
                v_74ab3fde58.dy = reader.m_6d90971102();
                v_74ab3fde58.delay = reader.m_6d90971102();
                v_74ab3fde58.icons = new C_2f74640b42<>();
                int v_1ca08dc970 = reader.m_e28209e45c();
                for (int j = 0; j < v_1ca08dc970; j++) {
                    int iconId = reader.m_6d90971102();
                    v_74ab3fde58.icons.Add(iconId);
                }
                effectImages.Add(v_74ab3fde58.id, v_74ab3fde58);
            }
            count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_9741f3f69e template = new C_9741f3f69e();
                template.id = reader.m_6d90971102();
                int v_9351784c1d = reader.m_6d90971102();
                if (v_9351784c1d != -1) {
                    template.effectImage = effectImages.Get(v_9351784c1d);
                }
                template.iconId = reader.m_6d90971102();
                template.isClearWhenDie = reader.m_b6616d8b37();
                template.isStun = reader.m_b6616d8b37();
                effectTemplates.Add(template.id, template);
            }
        } catch (Exception ex) {
            versionEffect = -1;
            effectImages.Clear();
        }
    }

    public void m_cb35da6898() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionEffect);
        writer.m_9349723376(effectImages.Count());
        for (int i = 0; i < effectImages.Count(); i++) {
            C_e881af25e9 v_74ab3fde58 = effectImages.ElementAt(i).getValue();
            writer.m_9349723376(v_74ab3fde58.id);
            writer.m_9349723376(v_74ab3fde58.dx);
            writer.m_9349723376(v_74ab3fde58.dy);
            writer.m_9349723376((int) (short) v_74ab3fde58.delay);
            writer.m_cd6c81cd6c(v_74ab3fde58.icons.Count());
            for (int icon : v_74ab3fde58.icons) {
                writer.m_9349723376(icon);
            }
        }
        writer.m_9349723376(effectTemplates.Count());
        for (int i = 0; i < effectTemplates.Count(); i++) {
            C_9741f3f69e template = effectTemplates.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            if (template.effectImage != null) {
                writer.m_9349723376(template.effectImage.id);
            } else {
                writer.m_9349723376(-1);
            }
            writer.m_9349723376(template.iconId);
            writer.m_3a746f13c3(template.isClearWhenDie);
            writer.m_3a746f13c3(template.isStun);
        }
        C_e4b8f6ee35.m_0fe31a47dc("effect", writer.m_79da3fda32());
    }

}
