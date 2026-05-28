package com.Scripts.Items;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;

import java.io.IOException;

public class C_a7d679783a
{
    public static C_a7d679783a instance = new C_a7d679783a();

    public C_0a98f7f7c1<Integer, C_0d3a5508fa> itemTemplates ;
    public C_0a98f7f7c1<Integer, C_15e8cc47b9> itemOptionTemplates;

    public int versionItemTemplate;
    public int versionItemOptionTemplate;

    public C_a7d679783a()
    {
        itemTemplates = new C_0a98f7f7c1<>();
        itemOptionTemplates  = new C_0a98f7f7c1<>();
        versionItemTemplate = -1;
        versionItemOptionTemplate = -1;
    }

    public void Init()
    {
        m_59b91b1546();
        m_46e2fd5389();
    }

    private void m_59b91b1546()
    {
        try
        {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("item_template");
            if (data == null) {
                versionItemTemplate = -1;
                itemTemplates.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionItemTemplate = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++)
            {
                C_0d3a5508fa template = new C_0d3a5508fa();
                template.id = reader.m_6d90971102();
                template.name = reader.m_c8aef3f062();
                template.description = reader.m_c8aef3f062();
                template.gender = reader.m_e28209e45c();
                template.type = reader.m_e28209e45c();
                template.iconId = reader.m_6d90971102();
                template.isUp = reader.m_b6616d8b37();
                template.levelRequire = reader.m_6d90971102();
                template.isMaster = reader.m_b6616d8b37();
                template.isDisciple = reader.m_b6616d8b37();
                template.isPet = reader.m_b6616d8b37();
                itemTemplates.Add(template.id, template);
            }
        }
        catch (Exception e)
        {
            C_c1ab3d310e.m_0a0c2016d4(e);
            versionItemTemplate = -1;
            itemTemplates.Clear();
        }
    }

    private void m_46e2fd5389()
    {
        try
        {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("item_option_template");
            if (data == null) {
                versionItemOptionTemplate = -1;
                itemOptionTemplates.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionItemOptionTemplate = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++)
            {
                C_15e8cc47b9 template = new C_15e8cc47b9();
                template.id = reader.m_6d90971102();
                template.name = reader.m_c8aef3f062();
                template.type = reader.m_e28209e45c();
                itemOptionTemplates.Add(template.id, template);
            }
        }
        catch (Exception e)
        {
            C_c1ab3d310e.m_0a0c2016d4(e);
            versionItemOptionTemplate = -1;
            itemOptionTemplates.Clear();
        }
    }


    public void m_44baafd03a() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionItemTemplate);
        writer.m_9349723376(itemTemplates.Count());
        for (int i = 0; i < itemTemplates.Count(); i++)
        {
            C_0d3a5508fa template = itemTemplates.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_c30ed01d39(template.name);
            writer.m_c30ed01d39(template.description);
            writer.m_cd6c81cd6c(template.gender);
            writer.m_cd6c81cd6c(template.type);
            writer.m_9349723376(template.iconId);
            writer.m_3a746f13c3(template.isUp);
            writer.m_9349723376(template.levelRequire);
            writer.m_3a746f13c3(template.isMaster);
            writer.m_3a746f13c3(template.isDisciple);
            writer.m_3a746f13c3(template.isPet);
        }
        C_e4b8f6ee35.m_0fe31a47dc("item_template", writer.m_79da3fda32());
    }

    public void m_6667a904db() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionItemOptionTemplate);
        writer.m_9349723376(itemOptionTemplates.Count());
        for (int i = 0; i < itemOptionTemplates.Count(); i++)
        {
            C_15e8cc47b9 template = itemOptionTemplates.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_c30ed01d39(template.name);
            writer.m_cd6c81cd6c(template.type);
        }
        C_e4b8f6ee35.m_0fe31a47dc("item_option_template", writer.m_79da3fda32());
    }


}