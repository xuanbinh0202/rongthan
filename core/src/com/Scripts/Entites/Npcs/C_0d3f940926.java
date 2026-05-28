package com.Scripts.Entites.Npcs;

import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;

import java.io.IOException;

public class C_0d3f940926
{
    public static C_0d3f940926 instance = new C_0d3f940926();

    public C_0a98f7f7c1<Integer, C_3ea4e1bc81> npcTemplates;

    public int versionNpcTemplate;

    public C_0d3f940926()
    {
        npcTemplates = new C_0a98f7f7c1<>();
        versionNpcTemplate = 1;
    }

    public void Init()
    {
        m_f0d2a57d91();
    }

    private void m_f0d2a57d91()
    {
        try
        {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("npc_template");
            if (data == null) {
                versionNpcTemplate = -1;
                npcTemplates.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionNpcTemplate = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++)
            {
                C_3ea4e1bc81 template = new C_3ea4e1bc81();
                template.id = reader.m_e28209e45c();
                template.name = reader.m_c8aef3f062();
                int v_af057839a0 = reader.m_e28209e45c();
                for (int j = 0; j < v_af057839a0; j++)
                {
                    template.icons.Add(reader.m_6d90971102());
                }
                template.avatar = reader.m_6d90971102();
                template.dx = reader.m_e28209e45c();
                template.dy = reader.m_e28209e45c();
                template.w = reader.m_6d90971102();
                template.h = reader.m_6d90971102();
                npcTemplates.Add(template.id, template);
            }
        }
        catch (Exception e) {
            versionNpcTemplate = -1;
            npcTemplates.Clear();
        }
    }

    public void m_fcde1ff27a() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionNpcTemplate);
        writer.m_9349723376(npcTemplates.Count());
        for (int i = 0; i < npcTemplates.Count(); i++)
        {
            C_3ea4e1bc81 template = npcTemplates.ElementAt(i).getValue();
            writer.m_cd6c81cd6c(template.id);
            writer.m_c30ed01d39(template.name);
            writer.m_cd6c81cd6c(template.icons.Count());
            for (int icon : template.icons)
            {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(template.avatar);
            writer.m_cd6c81cd6c(template.dx);
            writer.m_cd6c81cd6c(template.dy);
            writer.m_9349723376(template.w);
            writer.m_9349723376(template.h);
        }
        C_e4b8f6ee35.m_0fe31a47dc("npc_template", writer.m_79da3fda32());
    }

}
