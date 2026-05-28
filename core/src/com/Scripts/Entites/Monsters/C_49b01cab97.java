package com.Scripts.Entites.Monsters;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.Skills.C_5e95de53b2;

import java.io.IOException;

public class C_49b01cab97 {
    public static C_49b01cab97 instance = new C_49b01cab97();

    public C_0a98f7f7c1<Integer, C_eb149aa34d> monsterTemplates;

    public C_0a98f7f7c1<Integer, C_96314e1451> monsterDartTemplates;

    public C_2f74640b42<C_03a9584b3b> darts;

    public int versionMonster;

    public C_49b01cab97() {
        monsterTemplates = new C_0a98f7f7c1<>();
        monsterDartTemplates = new C_0a98f7f7c1<>();
        darts = new C_2f74640b42<>();
        versionMonster = -1;
    }

    public void Init() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("monster");
            if (data == null) {
                versionMonster = -1;
                monsterTemplates.Clear();
                monsterDartTemplates.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionMonster = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_96314e1451 template = new C_96314e1451();
                template.id = reader.m_6d90971102();
                template.isMeteorite = reader.m_b6616d8b37();
                template.light = new C_5e95de53b2();
                int v_323bceb40e = reader.m_e28209e45c();
                for (int j = 0; j < v_323bceb40e; j++) {
                    template.light.icon.Add(reader.m_6d90971102());
                }
                template.light.dx = reader.m_6d90971102();
                template.light.dy = reader.m_6d90971102();
                template.light.delay = reader.m_6d90971102();
                template.bullet = new C_5e95de53b2();
                v_323bceb40e = reader.m_e28209e45c();
                for (int j = 0; j < v_323bceb40e; j++) {
                    template.bullet.icon.Add(reader.m_6d90971102());
                }
                template.bullet.dx = reader.m_6d90971102();
                template.bullet.dy = reader.m_6d90971102();
                template.bullet.delay = reader.m_6d90971102();
                template.explode = new C_5e95de53b2();
                v_323bceb40e = reader.m_e28209e45c();
                for (int j = 0; j < v_323bceb40e; j++) {
                    template.explode.icon.Add(reader.m_6d90971102());
                }
                template.explode.dx = reader.m_6d90971102();
                template.explode.dy = reader.m_6d90971102();
                template.explode.delay = reader.m_6d90971102();
                monsterDartTemplates.Add(template.id, template);
            }
            count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_eb149aa34d template = new C_eb149aa34d();
                template.id = reader.m_6d90971102();
                template.name = reader.m_c8aef3f062();
                template.rangeMove = reader.m_6d90971102();
                template.speed = reader.m_e28209e45c();
                template.type = reader.m_e28209e45c();
                template.dart = monsterDartTemplates.Get((int) reader.m_e28209e45c());
                int v_323bceb40e = reader.m_e28209e45c();
                for (int j = 0; j < v_323bceb40e; j++) {
                    template.iconsMove.Add(reader.m_6d90971102());
                }
                template.iconInjure = reader.m_6d90971102();
                template.iconAttack = reader.m_6d90971102();
                template.w = reader.m_6d90971102();
                template.h = reader.m_6d90971102();
                template.dx = reader.m_e28209e45c();
                template.dy = reader.m_e28209e45c();
                monsterTemplates.Add(template.id, template);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            versionMonster = -1;
            monsterTemplates.Clear();
            monsterDartTemplates.Clear();
        }
    }

    public void m_d96852f6cb() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionMonster);
        writer.m_9349723376(monsterDartTemplates.Count());
        for (int i = 0; i < monsterDartTemplates.Count(); i++) {
            C_96314e1451 template = monsterDartTemplates.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_3a746f13c3(template.isMeteorite);
            writer.m_cd6c81cd6c(template.light.icon.Count());
            for (int icon : template.light.icon) {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(template.light.dx);
            writer.m_9349723376(template.light.dy);
            writer.m_9349723376(template.light.delay);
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
        writer.m_9349723376(monsterTemplates.Count());
        for (int i = 0; i < monsterTemplates.Count(); i++) {
            C_eb149aa34d template = monsterTemplates.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_c30ed01d39(template.name);
            writer.m_9349723376(template.rangeMove);
            writer.m_cd6c81cd6c(template.speed);
            writer.m_cd6c81cd6c(template.type);
            writer.m_cd6c81cd6c(template.dart.id);
            writer.m_cd6c81cd6c(template.iconsMove.Count());
            for (int icon : template.iconsMove) {
                writer.m_9349723376(icon);
            }
            writer.m_9349723376(template.iconInjure);
            writer.m_9349723376(template.iconAttack);
            writer.m_9349723376(template.w);
            writer.m_9349723376(template.h);
            writer.m_cd6c81cd6c(template.dx);
            writer.m_cd6c81cd6c(template.dy);
        }
        C_e4b8f6ee35.m_0fe31a47dc("monster", writer.m_79da3fda32());
    }

}