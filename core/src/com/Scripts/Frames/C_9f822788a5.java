package com.Scripts.Frames;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;

import java.io.IOException;
import java.util.Map;

public class C_9f822788a5 {
    public static C_9f822788a5 instance = new C_9f822788a5();

    public C_0a98f7f7c1<Integer, C_dc61b094ba> medals = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, C_03f42adab5> auras = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, C_3062ce2873> mounts = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, C_19f31cec1c> frames = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, C_1beaec1009> bags = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, int[]> effectPowers = new C_0a98f7f7c1<>();
    public C_0a98f7f7c1<Integer, int[]> effectEquips = new C_0a98f7f7c1<>();

    public int versionMedal;
    public int versionAura;
    public int versionFrame;
    public int versionMount;
    public int versionBag;


    public C_9f822788a5() {
        versionMedal = -1;
        versionFrame = -1;
        versionAura = -1;
        versionMount = -1;
        versionBag = -1;

        effectPowers.Add(0, new int[]{600, 601, 602, 603, 604, 605});
        effectPowers.Add(1, new int[]{600, 601, 602, 603, 604, 605});
        effectPowers.Add(2, new int[]{606, 607, 608, 609, 610, 611});
        effectPowers.Add(3, new int[]{612, 613, 614, 615});
        effectPowers.Add(4, new int[]{616, 617, 618, 619});
        effectPowers.Add(5, new int[]{620, 621, 622, 623});
        effectPowers.Add(6, new int[]{624, 625, 626, 627, 628, 629});
        effectPowers.Add(7, new int[]{630, 631, 632, 633, 634, 635});
        effectPowers.Add(8, new int[]{4900, 4901, 4902, 4903, 4904, 4905});
        effectPowers.Add(9, new int[]{4906, 4907, 4908, 4909, 4910, 4911});
        effectPowers.Add(10, new int[]{1312, 1313, 1314, 1315, 1316, 1317, 1318});

        effectEquips.Add(0, new int[]{3008, 3009, 3010, 3011, 3012, 3013, 3014, 3015});
        effectEquips.Add(1, new int[]{3016, 3017, 3018, 3019, 3020, 3021, 3022, 3023});
        effectEquips.Add(2, new int[]{3000, 3001, 3002, 3003, 3004, 3005, 3006, 3007});
        effectEquips.Add(3, new int[]{3040, 3041, 3042, 3043, 3044, 3045, 3046, 3047});
        effectEquips.Add(4, new int[]{3024, 3025, 3026, 3027, 3028, 3029, 3030, 3031});

    }

    public void Init() {
        m_3ef8402a5a();
        m_2f4c0c7111();
        m_8ba3377bd9();
        m_1d1038948c();
        m_eb6a5ff163();
    }

    public void Update() {
        long v_384e12341d = C_2851929e80.m_2f44611abc();
        for (int i = 0; i < medals.Count(); i++) {
            medals.ElementAt(i).getValue().Update(v_384e12341d);
        }
        for (int i = 0; i < mounts.Count(); i++) {
            mounts.ElementAt(i).getValue().Update(v_384e12341d);
        }
        for (int i = 0; i < bags.Count(); i++) {
            bags.ElementAt(i).getValue().Update(v_384e12341d);
        }
        for (int i = 0; i < auras.Count(); i++) {
            auras.ElementAt(i).getValue().Update(v_384e12341d);
        }
    }

    public C_8f7b3e391a m_d656b5e21b(int id) {
        if (frames.ContainsKey(id)) {
            C_8f7b3e391a v_1e09c6edcf = new C_8f7b3e391a();
            v_1e09c6edcf.template = frames.Get(id);
            v_1e09c6edcf.icon = -1;
            return v_1e09c6edcf;
        }
        return null;
    }

    public C_a4571c7196 m_12aada5a3c(int id) {
        if (mounts.ContainsKey(id)) {
            C_a4571c7196 v_1e09c6edcf = new C_a4571c7196();
            v_1e09c6edcf.template = mounts.Get(id);
            return v_1e09c6edcf;

        }
        return null;
    }

    public C_1beaec1009 m_73ba615b88(int id) {
        if (bags.ContainsKey(id)) {
            return bags.Get(id);
        }
        return null;
    }

    public void m_1d1038948c() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("bag");
            if (data == null) {
                versionBag = -1;
                bags.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionBag = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_1beaec1009 bag = new C_1beaec1009();
                bag.id = reader.m_e28209e45c();
                bag.dxFly = reader.m_6d90971102();
                bag.dyFly = reader.m_6d90971102();
                bag.delay = reader.m_6d90971102();
                int v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    bag.icons.Add(reader.m_6d90971102());
                }
                bags.Add(bag.id, bag);
            }
            for (int i = 0; i < count; i++) {
                bags.ElementAt(i).getValue().isFly = reader.m_b6616d8b37();
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
            versionBag = -1;
            bags.Clear();
        }
    }

    public void m_ace9105748() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionBag);
        writer.m_9349723376(bags.Count());
        for (int i = 0; i < bags.Count(); i++) {
            C_1beaec1009 bag = bags.ElementAt(i).getValue();
            writer.m_cd6c81cd6c(bag.id);
            writer.m_9349723376(bag.dxFly);
            writer.m_9349723376(bag.dyFly);
            writer.m_9349723376(bag.delay);
            writer.m_cd6c81cd6c(bag.icons.Count());
            for (int icon : bag.icons) {
                writer.m_9349723376(icon);
            }
        }
        for (int i = 0; i < bags.Count(); i++) {
            C_1beaec1009 bag = bags.ElementAt(i).getValue();
            writer.m_3a746f13c3(bag.isFly);
        }
        C_e4b8f6ee35.m_0fe31a47dc("bag", writer.m_79da3fda32());
    }

    public void m_8ba3377bd9() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("frame");
            if (data == null) {
                versionFrame = -1;
                frames.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionFrame = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_19f31cec1c template = new C_19f31cec1c();
                template.id = reader.m_6d90971102();
                template.hpBar = reader.m_6d90971102();
                template.chat = reader.m_6d90971102();
                int v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    template.dead.Add(reader.m_6d90971102());
                }
                v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    template.stand.Add(reader.m_6d90971102());
                }
                v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    template.run.Add(reader.m_6d90971102());
                }
                template.fly = reader.m_6d90971102();
                template.jump = reader.m_6d90971102();
                template.fall = reader.m_6d90971102();
                template.injure = reader.m_6d90971102();
                v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    template.action.Add((int) reader.m_e28209e45c(), reader.m_6d90971102());
                }
                template.dx = reader.m_6d90971102();
                template.dy = reader.m_6d90971102();
                template.width = reader.m_6d90971102();
                template.height = reader.m_6d90971102();
                frames.Add(template.id, template);
            }
        } catch (Exception ex) {
            versionFrame = -1;
            frames.Clear();
        }
    }

    public void m_120822b75a() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionFrame);
        writer.m_9349723376(frames.Count());
        for (int i = 0; i < frames.Count(); i++) {
            C_19f31cec1c template = frames.ElementAt(i).getValue();
            writer.m_9349723376(template.id);
            writer.m_9349723376(template.hpBar);
            writer.m_9349723376(template.chat);
            writer.m_cd6c81cd6c(template.dead.Count());
            for (int iconId : template.dead) {
                writer.m_9349723376(iconId);
            }
            writer.m_cd6c81cd6c(template.stand.Count());
            for (int iconId : template.stand) {
                writer.m_9349723376(iconId);
            }
            writer.m_cd6c81cd6c(template.run.Count());
            for (int iconId : template.run) {
                writer.m_9349723376(iconId);
            }
            writer.m_9349723376(template.fly);
            writer.m_9349723376(template.jump);
            writer.m_9349723376(template.fall);
            writer.m_9349723376(template.injure);
            writer.m_cd6c81cd6c(template.action.Count());
            for (Map.Entry<Integer, Integer> entry : template.action.entrySet()) {
                writer.m_cd6c81cd6c(entry.getKey());
                writer.m_9349723376(entry.getValue());
            }
            writer.m_9349723376(template.dx);
            writer.m_9349723376(template.dy);
            writer.m_9349723376(template.width);
            writer.m_9349723376(template.height);
        }
        C_e4b8f6ee35.m_0fe31a47dc("frame", writer.m_79da3fda32());
    }

    private void m_2f4c0c7111() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("mount");
            if (data == null) {
                versionMount = -1;
                mounts.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionMount = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_3062ce2873 mount = new C_3062ce2873();
                mount.id = reader.m_e28209e45c();
                mount.dx = reader.m_6d90971102();
                mount.dy = reader.m_6d90971102();
                mount.delay = reader.m_6d90971102();
                int v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    mount.icons.Add(reader.m_6d90971102());
                }
                mount.layer = reader.m_e28209e45c();
                mounts.Add(mount.id, mount);
            }
        } catch (Exception ex) {
            versionMount = -1;
            mounts.Clear();
        }
    }

    public void m_a985ee0c55() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionMount);
        writer.m_9349723376(mounts.Count());
        for (int i = 0; i < mounts.Count(); i++) {
            C_3062ce2873 mount = mounts.ElementAt(i).getValue();
            writer.m_cd6c81cd6c(mount.id);
            writer.m_9349723376(mount.dx);
            writer.m_9349723376(mount.dy);
            writer.m_9349723376(mount.delay);
            writer.m_cd6c81cd6c(mount.icons.Count());
            for (int icon : mount.icons) {
                writer.m_9349723376(icon);
            }
            writer.m_cd6c81cd6c(mount.layer);
        }
        C_e4b8f6ee35.m_0fe31a47dc("mount", writer.m_79da3fda32());
    }

    private void m_3ef8402a5a() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("medal");
            if (data == null) {
                versionMedal = -1;
                medals.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionMedal = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_dc61b094ba medal = new C_dc61b094ba();
                medal.id = reader.m_e28209e45c();
                medal.dx = reader.m_6d90971102();
                medal.dy = reader.m_6d90971102();
                medal.delay = reader.m_6d90971102();
                int v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    medal.icons.Add(reader.m_6d90971102());
                }
                medals.Add(medal.id, medal);
            }
        } catch (Exception ex) {
            versionMedal = -1;
            medals.Clear();
        }
    }

    public void m_8ee7145ea5() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionMedal);
        writer.m_9349723376(medals.Count());
        for (int i = 0; i < medals.Count(); i++) {
            C_dc61b094ba medal = medals.ElementAt(i).getValue();
            writer.m_cd6c81cd6c(medal.id);
            writer.m_9349723376(medal.dx);
            writer.m_9349723376(medal.dy);
            writer.m_9349723376(medal.delay);
            writer.m_cd6c81cd6c(medal.icons.Count());
            for (int icon : medal.icons) {
                writer.m_9349723376(icon);
            }
        }
        C_e4b8f6ee35.m_0fe31a47dc("medal", writer.m_79da3fda32());
    }

    private void m_eb6a5ff163() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("aura");
            if (data == null) {
                versionAura = -1;
                auras.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionAura = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_03f42adab5 aura = new C_03f42adab5();
                aura.id = reader.m_e28209e45c();
                aura.dx = reader.m_6d90971102();
                aura.dy = reader.m_6d90971102();
                aura.delay = reader.m_6d90971102();
                int v_e58f9b7eef = reader.m_e28209e45c();
                for (int j = 0; j < v_e58f9b7eef; j++) {
                    aura.icons.Add(reader.m_6d90971102());
                }
                auras.Add(aura.id, aura);
            }
        } catch (Exception ex) {
            versionAura = -1;
            auras.Clear();
        }
    }

    public void m_b504e6fdf2() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionAura);
        writer.m_9349723376(auras.Count());
        for (int i = 0; i < auras.Count(); i++) {
            C_03f42adab5 aura = auras.ElementAt(i).getValue();
            writer.m_cd6c81cd6c(aura.id);
            writer.m_9349723376(aura.dx);
            writer.m_9349723376(aura.dy);
            writer.m_9349723376(aura.delay);
            writer.m_cd6c81cd6c(aura.icons.Count());
            for (int icon : aura.icons) {
                writer.m_9349723376(icon);
            }
        }
        C_e4b8f6ee35.m_0fe31a47dc("aura", writer.m_79da3fda32());
    }
}