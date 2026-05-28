package com.Scripts.Networks;

import com.Scripts.Commands.*;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Dialogs.C_b5511762f1;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Effects.*;
import com.Scripts.Entites.ItemMaps.C_0104442951;
import com.Scripts.Entites.Monsters.*;
import com.Scripts.Entites.Npcs.C_13d6061729;
import com.Scripts.Entites.Npcs.C_0d3f940926;
import com.Scripts.Entites.Npcs.C_3ea4e1bc81;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.Frames.*;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Items.*;
import com.Scripts.C_fa37b48a16;
import com.Scripts.Models.*;
import com.Scripts.Screens.C_3c7fac316a;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_8060f2da14;
import com.Scripts.Screens.C_d52334bc0e;
import com.Scripts.Skills.*;
import com.Scripts.Sounds.C_8cd067c951;
import com.Scripts.Tasks.C_27c1b12de6;
import com.Scripts.Tasks.C_0e8d36bfee;
import com.Scripts.Tasks.C_777a6df75a;
import com.badlogic.gdx.utils.Base64Coder;
import java.util.ArrayList;


public class C_a540a610b4 implements C_f25245f70f {
    public static boolean isStopReadMessage;

    public C_d52334bc0e screenManager;

    public C_a540a610b4(C_d52334bc0e screenManager) {
        this.screenManager = screenManager;
    }

    public static int serverVersion;
    public static String keyVersion;

    public void m_7d8bf38127(C_1ebf745150 message) {
        try {
            switch (message.command) {
                case C_54767b3f5c.VERSION_SOURCE: {
                    // connect ok
                    C_9ea9b939e7.m_3d629a3fde();
                    keyVersion = message.m_c8aef3f062();
                    serverVersion = Integer.parseInt(keyVersion.replace(".", ""));
                    if (serverVersion <= Integer.parseInt(C_86e622d440.VERSION.replace(".", ""))) {
                        C_a7c56f31b9.instance.m_a347366b64(-1);
                        C_d52334bc0e.instance.loginScreen.m_a0e0abbc0c();
                    } else {
                        if (C_fa37b48a16.isPC) {
                            C_19d3544ad4.m_a486ea16eb(C_f59fe6739a.HAVE_NEW_VERSION);
                        } else {
                            C_19d3544ad4.m_a486ea16eb(
                                    "Vui lòng cập nhật phiên bản mới tại CHplay, App Store, Testflight hoặc tải phiên bản mới tại "
                                            + C_86e622d440.LINKWEB);
                        }
                    }
                    break;
                }
                case C_54767b3f5c.CHECK_KEY_CONNECTION: {
                    String v_89bd3fc2d2 = message.m_c8aef3f062();
                    String v_f9a49963b9 = C_2851929e80.m_f1a21e9c75(v_89bd3fc2d2, keyVersion);
                    C_a7c56f31b9.instance.m_3a2b7fac11(v_f9a49963b9);
                    break;
                }
                case C_54767b3f5c.DIALOG_OK: {
                    // dialog ok
                    C_9ea9b939e7.m_3d629a3fde();
                    String text = message.m_c8aef3f062();
                    C_19d3544ad4.m_92defbae6f(text);
                    C_22ff7b969a.isLoadingMap = false;
                    break;
                }
                case C_54767b3f5c.UPDATE_DATA: {
                    int type = message.m_e28209e45c();
                    if (type == -1) {
                        C_26cac87e5f.instance.versionImage = message.m_e28209e45c();
                        C_173cd0f459.instance.requestManifestIfNeeded();
                        C_86e622d440.instance.isUpdateCompleted[0] = C_a7d679783a.instance.versionItemTemplate == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[0]) {
                            C_a7c56f31b9.instance.m_a347366b64(0);
                        }
                        C_86e622d440.instance.isUpdateCompleted[1] = C_a7d679783a.instance.versionItemOptionTemplate == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[1]) {
                            C_a7c56f31b9.instance.m_a347366b64(1);
                        }
                        C_86e622d440.instance.isUpdateCompleted[2] = C_0d3f940926.instance.versionNpcTemplate == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[2]) {
                            C_a7c56f31b9.instance.m_a347366b64(2);
                        }
                        C_86e622d440.instance.isUpdateCompleted[3] = C_3759554887.instance.versionEffect == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[3]) {
                            C_a7c56f31b9.instance.m_a347366b64(3);
                        }
                        C_86e622d440.instance.isUpdateCompleted[4] = C_49b01cab97.instance.versionMonster == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[4]) {
                            C_a7c56f31b9.instance.m_a347366b64(4);
                        }
                        C_86e622d440.instance.isUpdateCompleted[5] = C_9f822788a5.instance.versionMedal == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[5]) {
                            C_a7c56f31b9.instance.m_a347366b64(5);
                        }
                        C_86e622d440.instance.isUpdateCompleted[6] = C_19d3544ad4.versionLevel == message.m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[6]) {
                            C_a7c56f31b9.instance.m_a347366b64(6);
                        }
                        C_86e622d440.instance.isUpdateCompleted[7] = C_9f822788a5.instance.versionFrame == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[7]) {
                            C_a7c56f31b9.instance.m_a347366b64(7);
                        }
                        C_86e622d440.instance.isUpdateCompleted[8] = C_9f822788a5.instance.versionMount == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[8]) {
                            C_a7c56f31b9.instance.m_a347366b64(8);
                        }
                        C_86e622d440.instance.isUpdateCompleted[9] = C_9f822788a5.instance.versionBag == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[9]) {
                            C_a7c56f31b9.instance.m_a347366b64(9);
                        }
                        C_86e622d440.instance.isUpdateCompleted[10] = C_f1c5a455d1.instance.versionSkillPaint == message
                                .m_e28209e45c();
                        if (!C_86e622d440.instance.isUpdateCompleted[10]) {
                            C_a7c56f31b9.instance.m_a347366b64(10);
                        }
                        if (serverVersion >= 91) {
                            C_86e622d440.instance.isUpdateCompleted[11] = C_9f822788a5.instance.versionAura == message
                                    .m_e28209e45c();
                            if (!C_86e622d440.instance.isUpdateCompleted[11]) {
                                C_a7c56f31b9.instance.m_a347366b64(11);
                            }
                        } else {
                            C_86e622d440.instance.isUpdateCompleted[11] = true;
                        }
                    } else if (type == 0) {
                        C_a7d679783a.instance.versionItemTemplate = message.m_e28209e45c();
                        C_a7d679783a.instance.itemTemplates.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_0d3a5508fa template = new C_0d3a5508fa();
                            template.id = message.m_6d90971102();
                            template.name = message.m_c8aef3f062();
                            template.description = message.m_c8aef3f062();
                            template.gender = message.m_e28209e45c();
                            template.type = message.m_e28209e45c();
                            template.iconId = message.m_6d90971102();
                            template.isUp = message.m_b6616d8b37();
                            template.levelRequire = message.m_6d90971102();
                            template.isMaster = message.m_b6616d8b37();
                            template.isDisciple = message.m_b6616d8b37();
                            template.isPet = message.m_b6616d8b37();
                            C_a7d679783a.instance.itemTemplates.Add(template.id, template);
                        }
                        C_a7d679783a.instance.m_44baafd03a();
                    } else if (type == 1) {
                        C_a7d679783a.instance.versionItemOptionTemplate = message.m_e28209e45c();
                        C_a7d679783a.instance.itemOptionTemplates.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_15e8cc47b9 template = new C_15e8cc47b9();
                            template.id = message.m_6d90971102();
                            template.name = message.m_c8aef3f062();
                            template.type = message.m_e28209e45c();
                            C_a7d679783a.instance.itemOptionTemplates.Add(template.id, template);
                        }
                        C_a7d679783a.instance.m_6667a904db();
                    } else if (type == 2) {
                        C_0d3f940926.instance.versionNpcTemplate = message.m_e28209e45c();
                        C_0d3f940926.instance.npcTemplates.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_3ea4e1bc81 template = new C_3ea4e1bc81();
                            template.id = message.m_e28209e45c();
                            template.name = message.m_c8aef3f062();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.icons.Add(message.m_6d90971102());
                            }
                            template.avatar = message.m_6d90971102();
                            template.dx = message.m_e28209e45c();
                            template.dy = message.m_e28209e45c();
                            template.w = message.m_6d90971102();
                            template.h = message.m_6d90971102();
                            C_0d3f940926.instance.npcTemplates.Add(template.id, template);
                        }
                        C_0d3f940926.instance.m_fcde1ff27a();
                    } else if (type == 3) {
                        C_3759554887.instance.versionEffect = message.m_e28209e45c();
                        C_3759554887.instance.effectImages.Clear();
                        C_3759554887.instance.effectTemplates.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_e881af25e9 v_bc87dcedc7 = new C_e881af25e9();
                            v_bc87dcedc7.id = message.m_6d90971102();
                            v_bc87dcedc7.dx = message.m_6d90971102();
                            v_bc87dcedc7.dy = message.m_6d90971102();
                            v_bc87dcedc7.delay = message.m_6d90971102();
                            v_bc87dcedc7.icons = new C_2f74640b42<>();
                            int v_d1a2159b35 = message.m_e28209e45c();
                            for (int j = 0; j < v_d1a2159b35; j++) {
                                v_bc87dcedc7.icons.Add(message.m_6d90971102());
                            }
                            C_3759554887.instance.effectImages.Add(v_bc87dcedc7.id, v_bc87dcedc7);
                        }
                        count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_9741f3f69e template = new C_9741f3f69e();
                            template.id = message.m_6d90971102();
                            int v_4b1ed0e32f = message.m_6d90971102();
                            if (v_4b1ed0e32f != -1) {
                                template.effectImage = C_3759554887.instance.effectImages.Get(v_4b1ed0e32f);
                            }
                            template.iconId = message.m_6d90971102();
                            template.isClearWhenDie = message.m_b6616d8b37();
                            template.isStun = message.m_b6616d8b37();
                            C_3759554887.instance.effectTemplates.Add(template.id, template);
                        }
                        C_3759554887.instance.m_cb35da6898();
                    } else if (type == 4) {
                        C_49b01cab97.instance.versionMonster = message.m_e28209e45c();
                        C_49b01cab97.instance.monsterTemplates.Clear();
                        C_49b01cab97.instance.monsterDartTemplates.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_96314e1451 template = new C_96314e1451();
                            template.id = message.m_6d90971102();
                            template.isMeteorite = message.m_b6616d8b37();
                            template.light = new C_5e95de53b2();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.light.icon.Add(message.m_6d90971102());
                            }
                            template.light.dx = message.m_6d90971102();
                            template.light.dy = message.m_6d90971102();
                            template.light.delay = message.m_6d90971102();
                            template.bullet = new C_5e95de53b2();
                            v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.bullet.icon.Add(message.m_6d90971102());
                            }
                            template.bullet.dx = message.m_6d90971102();
                            template.bullet.dy = message.m_6d90971102();
                            template.bullet.delay = message.m_6d90971102();
                            template.explode = new C_5e95de53b2();
                            v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.explode.icon.Add(message.m_6d90971102());
                            }
                            template.explode.dx = message.m_6d90971102();
                            template.explode.dy = message.m_6d90971102();
                            template.explode.delay = message.m_6d90971102();
                            C_49b01cab97.instance.monsterDartTemplates.Add(template.id, template);

                        }
                        count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_eb149aa34d template = new C_eb149aa34d();
                            template.id = message.m_6d90971102();
                            template.name = message.m_c8aef3f062();
                            template.rangeMove = message.m_6d90971102();
                            template.speed = message.m_e28209e45c();
                            template.type = message.m_e28209e45c();
                            template.dart = C_49b01cab97.instance.monsterDartTemplates.Get((int) message.m_e28209e45c());
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.iconsMove.Add(message.m_6d90971102());
                            }
                            template.iconInjure = message.m_6d90971102();
                            template.iconAttack = message.m_6d90971102();
                            template.w = message.m_6d90971102();
                            template.h = message.m_6d90971102();
                            template.dx = message.m_e28209e45c();
                            template.dy = message.m_e28209e45c();
                            C_49b01cab97.instance.monsterTemplates.Add(template.id, template);
                        }
                        C_49b01cab97.instance.m_d96852f6cb();
                    } else if (type == 5) {
                        C_9f822788a5.instance.versionMedal = message.m_e28209e45c();
                        C_9f822788a5.instance.medals.Clear();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_dc61b094ba medal = new C_dc61b094ba();
                            medal.id = message.m_e28209e45c();
                            medal.dx = message.m_6d90971102();
                            medal.dy = message.m_6d90971102();
                            medal.delay = message.m_6d90971102();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                medal.icons.Add(message.m_6d90971102());
                            }
                            C_9f822788a5.instance.medals.Add(medal.id, medal);
                        }
                        C_9f822788a5.instance.m_8ee7145ea5();
                    } else if (type == 6) {
                        C_19d3544ad4.versionLevel = message.m_e28209e45c();
                        C_19d3544ad4.levels.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_3617d00dfc level = new C_3617d00dfc();
                            level.id = message.m_6d90971102();
                            level.name = message.m_c8aef3f062();
                            level.power = message.m_181ad26332();
                            C_19d3544ad4.levels.Add(level.id, level);
                        }
                        C_19d3544ad4.m_cee4c3ca69();
                    } else if (type == 7) {
                        C_9f822788a5.instance.versionFrame = message.m_e28209e45c();
                        C_9f822788a5.instance.frames.Clear();
                        int count = message.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_19f31cec1c template = new C_19f31cec1c();
                            template.id = message.m_6d90971102();
                            template.hpBar = message.m_6d90971102();
                            template.chat = message.m_6d90971102();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.dead.Add(message.m_6d90971102());
                            }
                            v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.stand.Add(message.m_6d90971102());
                            }
                            v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.run.Add(message.m_6d90971102());
                            }
                            template.fly = message.m_6d90971102();
                            template.jump = message.m_6d90971102();
                            template.fall = message.m_6d90971102();
                            template.injure = message.m_6d90971102();
                            v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.action.Add((int) message.m_e28209e45c(), message.m_6d90971102());
                            }
                            template.dx = message.m_6d90971102();
                            template.dy = message.m_6d90971102();
                            template.width = message.m_6d90971102();
                            template.height = message.m_6d90971102();
                            C_9f822788a5.instance.frames.Add(template.id, template);
                        }
                        C_9f822788a5.instance.m_120822b75a();
                    } else if (type == 8) {
                        C_9f822788a5.instance.versionMount = message.m_e28209e45c();
                        C_9f822788a5.instance.mounts.Clear();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_3062ce2873 mount = new C_3062ce2873();
                            mount.id = message.m_e28209e45c();
                            mount.dx = message.m_6d90971102();
                            mount.dy = message.m_6d90971102();
                            mount.delay = message.m_6d90971102();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                mount.icons.Add(message.m_6d90971102());
                            }
                            mount.layer = message.m_e28209e45c();
                            C_9f822788a5.instance.mounts.Add(mount.id, mount);
                        }
                        C_9f822788a5.instance.m_a985ee0c55();
                    } else if (type == 9) {
                        C_9f822788a5.instance.versionBag = message.m_e28209e45c();
                        C_9f822788a5.instance.bags.Clear();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_1beaec1009 bag = new C_1beaec1009();
                            bag.id = message.m_e28209e45c();
                            bag.dxFly = message.m_6d90971102();
                            bag.dyFly = message.m_6d90971102();
                            bag.delay = message.m_6d90971102();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                bag.icons.Add(message.m_6d90971102());
                            }
                            C_9f822788a5.instance.bags.Add(bag.id, bag);
                        }
                        for (int i = 0; i < count; i++) {
                            C_9f822788a5.instance.bags.ElementAt(i).getValue().isFly = message.m_b6616d8b37();
                        }
                        C_9f822788a5.instance.m_ace9105748();
                    } else if (type == 10) {
                        C_f4e34ae757 reader = message.reader();
                        C_f1c5a455d1.instance.versionSkillPaint = reader.m_e28209e45c();

                        C_f1c5a455d1.instance.darts.Clear();
                        C_f1c5a455d1.instance.effects.Clear();
                        C_f1c5a455d1.instance.paints.Clear();

                        int count = reader.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_b6a425cb3d template = new C_b6a425cb3d();
                            template.id = reader.m_6d90971102();
                            template.isTarget = reader.m_b6616d8b37();
                            template.isLine = reader.m_b6616d8b37();
                            template.bullet = new C_5e95de53b2();
                            int v_e40fb57bb0 = reader.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.bullet.icon.Add(reader.m_6d90971102());
                            }
                            template.bullet.dx = reader.m_6d90971102();
                            template.bullet.dy = reader.m_6d90971102();
                            template.bullet.delay = reader.m_6d90971102();
                            template.explode = new C_5e95de53b2();
                            v_e40fb57bb0 = reader.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                template.explode.icon.Add(reader.m_6d90971102());
                            }
                            template.explode.dx = reader.m_6d90971102();
                            template.explode.dy = reader.m_6d90971102();
                            template.explode.delay = reader.m_6d90971102();
                            C_f1c5a455d1.instance.darts.Add(template.id, template);
                        }

                        count = reader.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_acffcd2b9d effectInfo = new C_acffcd2b9d();
                            effectInfo.id = reader.m_6d90971102();
                            int v_e40fb57bb0 = reader.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                effectInfo.icons.Add(reader.m_6d90971102());
                            }
                            effectInfo.dx = reader.m_6d90971102();
                            effectInfo.dy = reader.m_6d90971102();
                            C_f1c5a455d1.instance.effects.Add(effectInfo.id, effectInfo);
                        }

                        count = reader.m_6d90971102();
                        for (int i = 0; i < count; i++) {
                            C_61205e54ec skillPaint = new C_61205e54ec();
                            skillPaint.id = reader.m_6d90971102();
                            skillPaint.dxFly = reader.m_6d90971102();
                            skillPaint.dyFly = reader.m_6d90971102();
                            int v_9152984036 = reader.m_e28209e45c();
                            for (int j = 0; j < v_9152984036; j++) {
                                C_e18252d67c v_c52159a612 = new C_e18252d67c();
                                int v_267bdaf002 = reader.m_6d90971102();
                                if (v_267bdaf002 != -1) {
                                    v_c52159a612.sound = C_8cd067c951.instance.sounds.Get(v_267bdaf002);
                                }
                                int v_a0e2c3eb41 = reader.m_6d90971102();
                                if (v_a0e2c3eb41 != -1) {
                                    v_c52159a612.dart = C_f1c5a455d1.instance.darts.Get(v_a0e2c3eb41);
                                }
                                v_c52159a612.timeOut = reader.m_6d90971102();
                                int v_7666609786 = reader.m_e28209e45c();
                                for (int k = 0; k < v_7666609786; k++) {
                                    v_c52159a612.action.Add(reader.m_6d90971102());
                                }
                                int v_e453b42a1f = reader.m_e28209e45c();
                                for (int k = 0; k < v_e453b42a1f; k++) {
                                    C_112cdf85f3 v_62d3ec1b29 = new C_112cdf85f3();
                                    v_62d3ec1b29.effectInfo = C_f1c5a455d1.instance.effects
                                            .Get((int) reader.m_6d90971102());
                                    v_62d3ec1b29.loop = reader.m_e28209e45c();
                                    v_c52159a612.effects.Add(v_62d3ec1b29);
                                }
                                skillPaint.info.Add(v_c52159a612);
                            }
                            C_f1c5a455d1.instance.paints.Add(skillPaint.id, skillPaint);
                        }
                        C_f1c5a455d1.instance.m_2b7d75675e();
                    } else if (type == 11) {
                        C_9f822788a5.instance.versionAura = message.m_e28209e45c();
                        C_9f822788a5.instance.auras.Clear();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_03f42adab5 aura = new C_03f42adab5();
                            aura.id = message.m_e28209e45c();
                            aura.dx = message.m_6d90971102();
                            aura.dy = message.m_6d90971102();
                            aura.delay = message.m_6d90971102();
                            int v_e40fb57bb0 = message.m_e28209e45c();
                            for (int j = 0; j < v_e40fb57bb0; j++) {
                                aura.icons.Add(message.m_6d90971102());
                            }
                            C_9f822788a5.instance.auras.Add(aura.id, aura);
                        }
                        C_9f822788a5.instance.m_b504e6fdf2();
                    }
                    if (type >= 0) {
                        C_86e622d440.instance.isUpdateCompleted[type] = true;
                    }
                    break;
                }
                case C_54767b3f5c.START_CREATE_PLAYER_SCREEN: {
                    if (screenManager.createPlayerScreen == null) {
                        screenManager.createPlayerScreen = new C_3c7fac316a(screenManager);
                    }
                    screenManager.createPlayerScreen.m_a0e0abbc0c();
                    C_22ff7b969a.isLoadingMap = false;
                    break;
                }
                case C_54767b3f5c.ASSET_MANIFEST: {
                    int assetVersion = message.m_fb73652565();

                    int v_91af04c875 = message.m_6d90971102();
                    ArrayList<C_173cd0f459.C_a4b99e756a> v_9607ed217f = new ArrayList<>(v_91af04c875);
                    for (int i = 0; i < v_91af04c875; i++) {
                        String id = message.m_c8aef3f062();
                        int size = message.m_fb73652565();
                        v_9607ed217f.add(new C_173cd0f459.C_a4b99e756a(C_173cd0f459.TYPE_MAP, id, size));
                    }

                    int v_1ce6090182 = message.m_6d90971102();
                    ArrayList<C_173cd0f459.C_a4b99e756a> v_63db82508e = new ArrayList<>(v_1ce6090182);
                    for (int i = 0; i < v_1ce6090182; i++) {
                        String id = message.m_c8aef3f062();
                        int size = message.m_fb73652565();
                        v_63db82508e.add(new C_173cd0f459.C_a4b99e756a(C_173cd0f459.TYPE_BACKGROUND, id, size));
                    }

                    int v_1e38175064 = message.m_6d90971102();
                    ArrayList<C_173cd0f459.C_a4b99e756a> v_3b4493d8d6 = new ArrayList<>(v_1e38175064);
                    for (int i = 0; i < v_1e38175064; i++) {
                        String id = message.m_c8aef3f062();
                        int size = message.m_fb73652565();
                        v_3b4493d8d6.add(new C_173cd0f459.C_a4b99e756a(C_173cd0f459.TYPE_EFFECT, id, size));
                    }

                    C_173cd0f459.instance.onManifest(assetVersion, v_9607ed217f, v_63db82508e, v_3b4493d8d6);
                    break;
                }
                case C_54767b3f5c.MAP_INFO: {
                    C_8a16424191.stopAll();
                    C_22ff7b969a.isLoadingMap = true;
                    Map.waypoints.Clear();
                    screenManager.gameScreen.monsters.Clear();
                    screenManager.gameScreen.players.Clear();
                    screenManager.gameScreen.npcs.Clear();
                    screenManager.gameScreen.itemMaps.Clear();
                    screenManager.gameScreen.spaceships.Clear();
                    screenManager.gameScreen.effects.Clear();
                    C_224785491b.effects.Clear();
                    if (screenManager.gameScreen.cmdDie != null) {
                        screenManager.gameScreen.cmdDie.isShow = false;
                    }
                    if (C_22ff7b969a.me.dart != null) {
                        C_22ff7b969a.me.dart.m_d13e04f132();
                    }
                    C_49b01cab97.instance.darts.Clear();
                    int mapId = message.m_6d90971102();
                    if (!Map.mapTemplates.ContainsKey(mapId)) {
                        Map.template = new C_fbd273b1e5();
                        Map.template.bgrId = message.m_6d90971102();
                        Map.template.id = Map.mapId = mapId;
                        Map.template.name = Map.name = message.m_c8aef3f062();
                        Map.template.row = Map.row = message.m_6d90971102();
                        Map.template.column = Map.column = message.m_6d90971102();
                        Map.template.data = Map.data = message.m_c8aef3f062();
                        for (int i = 0; i < 3; i++) {
                            int v_68274df324 = message.m_6d90971102();
                            if (!Map.imgBgrs.ContainsKey(v_68274df324)) {
                                if (C_e4b8f6ee35.m_faedfeda6c(1, String.valueOf(v_68274df324))) {
                                    Map.imgBgrs.Add(v_68274df324, C_e4b8f6ee35.createMapImage(1, String.valueOf(v_68274df324)));
                                } else {
                                    C_cc522a27ed.instance.request(1, String.valueOf(v_68274df324), 0, true);                                }
                            }
                            Map.template.imgsBgr.Add(v_68274df324);
                        }
                        for (int i = 0; i < 4; i++) {
                            for (int j = 0; j < 3; j++) {
                                Map.template.colorsBgr[i][j] = message.m_6d90971102();
                            }
                        }

                        if (C_e4b8f6ee35.m_faedfeda6c(0, String.valueOf(Map.template.bgrId))) {
                            Map.template.imgBgr = C_e4b8f6ee35.createMapImage(0, String.valueOf(Map.template.bgrId));
                        } else {
                            C_cc522a27ed.instance.request(0, String.valueOf(Map.template.bgrId), 0, true);
                        }
                        Map.template.datas = new int[Map.row][Map.column + 1];
                        String data = Map.template.data;
                        for (int i = 0; i < Map.row; i++) {
                            for (int j = 0; j < Map.column; j++) {
                                Map.template.datas[i][j] = Integer.parseInt(data.substring(0, 1));
                                data = data.substring(1);
                            }
                            Map.template.datas[i][Map.column] = 0;
                        }
                        Map.mapTemplates.Add(mapId, Map.template);
                    } else {
                        Map.template = Map.mapTemplates.Get(mapId);
                        Map.mapId = Map.template.id;
                        Map.name = Map.template.name;
                        Map.row = Map.template.row;
                        Map.column = Map.template.column;
                    }
                    C_22ff7b969a.me.vx = 0;
                    C_22ff7b969a.me.m_477a571782(C_36d1d728bc.FALL);
                    C_22ff7b969a.me.monsterFocus = null;
                    C_22ff7b969a.me.playerFocus = null;
                    C_22ff7b969a.me.npcFocus = null;
                    C_22ff7b969a.me.itemFocus = null;
                    C_22ff7b969a.me.skillPaint = null;
                    C_22ff7b969a.me.isDie = false;
                    Map.maps = Map.template.datas;
                    Map.width = Map.column * Map.size;
                    Map.height = Map.row * Map.size;
                    Map.areaId = message.m_e28209e45c();
                    C_22ff7b969a.me.xSend = C_22ff7b969a.me.x = message.m_6d90971102();
                    C_22ff7b969a.me.ySend = C_22ff7b969a.me.y = message.m_6d90971102();
                    int v_2130167815 = message.m_e28209e45c();
                    for (int i = 0; i < v_2130167815; i++) {
                        Map.waypoints.Add(new C_fe7687c151(message.m_6d90971102(), message.m_6d90971102(), message.m_e28209e45c(),
                                message.m_6d90971102(), message.m_c8aef3f062()));
                    }
                    int v_9c8e4d1104 = message.m_e28209e45c();
                    for (int i = 0; i < v_9c8e4d1104; i++) {
                        C_13d6061729 v_1c0542e4da = new C_13d6061729();
                        v_1c0542e4da.template = C_0d3f940926.instance.npcTemplates.Get((int) message.m_e28209e45c());
                        v_1c0542e4da.x = message.m_6d90971102();
                        v_1c0542e4da.y = message.m_6d90971102();
                        v_1c0542e4da.Init();
                        screenManager.gameScreen.npcs.Add(v_1c0542e4da);
                    }
                    int v_ae85988c3e = message.m_e28209e45c();
                    for (int i = 0; i < v_ae85988c3e; i++) {
                        C_d91bd453f1 monster;
                        int type = message.m_e28209e45c();
                        int templateId = message.m_6d90971102();
                        if (type == 2) {
                            monster = new C_e0315be8d1(templateId);
                        } else if (type == 1) {
                            monster = new C_dce4d91bda(templateId);
                        } else {
                            monster = new C_d91bd453f1(templateId);
                        }
                        monster.template.m_0c86764b9a();
                        monster.id = message.m_fb73652565();
                        monster.level = message.m_6d90971102();
                        monster.levelStatus = message.m_e28209e45c();
                        monster.xFirst = message.m_6d90971102();
                        monster.yFirst = message.m_6d90971102();
                        monster.maxHp = message.m_181ad26332();
                        monster.hp = message.m_181ad26332();
                        monster.m_d2aae66d31(message.m_e28209e45c());
                        monster.x = monster.xFirst;
                        monster.y = monster.yFirst;
                        monster.x += 30 - i;
                        monster.dir = (monster.id % 2 == 1 ? 1 : -1);
                        monster.hpShow = monster.hp;
                        screenManager.gameScreen.monsters.Add(monster);
                    }
                    int v_dad424bce5 = message.m_6d90971102();
                    for (int i = 0; i < v_dad424bce5; i++) {
                        C_0104442951 v_f5612785b0 = new C_0104442951();
                        v_f5612785b0.id = message.m_fb73652565();
                        v_f5612785b0.template = C_a7d679783a.instance.itemTemplates.Get(message.m_6d90971102());
                        v_f5612785b0.x = v_f5612785b0.xEnd = message.m_6d90971102();
                        v_f5612785b0.y = v_f5612785b0.yEnd = message.m_6d90971102();
                        v_f5612785b0.m_0cd6e7b880();
                        screenManager.gameScreen.itemMaps.Add(v_f5612785b0);
                    }
                    screenManager.gameScreen.isShowDragon = message.m_b6616d8b37();
                    if (C_22ff7b969a.me.y <= 10) {
                        C_22ff7b969a.me.isSpaceship = true;
                        screenManager.gameScreen.spaceships.Add(new C_df178e1a02(C_22ff7b969a.me, 1));
                    }
                    C_9ea9b939e7.m_3d629a3fde();
                    C_9ea9b939e7.m_30e852c0f7(Map.name, C_f59fe6739a.Area + ": " + Map.areaId, 30);
                    C_22ff7b969a.isChangingMap = false;
                    C_22ff7b969a.isLoadingMap = false;
                    C_22ff7b969a.isLockKey = false;
                    C_22ff7b969a.me.isLockMove = false;
                    screenManager.gameScreen.isPaintSkill = true;
                    C_d52334bc0e.instance.panel.Close();
                    screenManager.gameScreen.m_44451e8480(C_22ff7b969a.me.x, C_22ff7b969a.me.y);
                    screenManager.gameScreen.cmx = screenManager.gameScreen.cmxTo;
                    screenManager.gameScreen.cmy = screenManager.gameScreen.cmyTo;
                    screenManager.gameScreen.auto = 0;
                    screenManager.gameScreen.isAutoPlay = false;
                    C_22ff7b969a.isMoveDown = false;
                    C_22ff7b969a.isMoveUp = false;
                    C_22ff7b969a.isMoveRight = false;
                    C_22ff7b969a.isMoveLeft = false;
                    Map.m_f82c9c924c();
                    C_224785491b.m_6a75346059(mapId);
                    screenManager.gameScreen.m_a0e0abbc0c();
                    screenManager.gameScreen.m_ca3ce287f8();
                    break;
                }
                case C_54767b3f5c.ADD_MONSTER: {
                    C_d91bd453f1 monster;
                    int type = message.m_e28209e45c();
                    if (type == 2) {
                        monster = new C_e0315be8d1(message.m_6d90971102());
                    } else if (type == 1) {
                        monster = new C_dce4d91bda(message.m_6d90971102());
                    } else {
                        monster = new C_d91bd453f1(message.m_6d90971102());
                    }
                    monster.template.m_0c86764b9a();
                    monster.id = message.m_fb73652565();
                    monster.level = message.m_6d90971102();
                    monster.levelStatus = message.m_e28209e45c();
                    monster.xFirst = message.m_6d90971102();
                    monster.yFirst = message.m_6d90971102();
                    monster.maxHp = message.m_181ad26332();
                    monster.hp = message.m_181ad26332();
                    monster.m_d2aae66d31(message.m_e28209e45c());
                    monster.x = monster.xFirst;
                    monster.y = monster.yFirst;
                    monster.dir = (monster.id % 2 == 1 ? 1 : -1);
                    monster.hpShow = monster.hp;
                    screenManager.gameScreen.monsters.Add(monster);
                    break;
                }
                case C_54767b3f5c.REMOVE_MONSTER: {
                    int v_64edf309a0 = message.m_fb73652565();
                    for (int i = 0; i < screenManager.gameScreen.monsters.Count(); i++) {
                        C_d91bd453f1 monster = screenManager.gameScreen.monsters.Get(i);
                        if (monster.id == v_64edf309a0) {
                            screenManager.gameScreen.monsters.RemoveAt(i);
                            screenManager.gameScreen.effects.Add(new C_ae0c266a56(17, 1, monster.x,
                                    monster.y - monster.h / 2, C_e21e0cb3e3.VCENTER_HCENTER, 0));
                            break;
                        }
                    }
                    break;
                }
                case C_54767b3f5c.TASK_GO_TO_MAP: {
                    byte type = message.m_e28209e45c();
                    if (type == 0) {
                        int v_995498382e = message.m_6d90971102();
                        int v_da115d59bd = message.m_6d90971102();
                        screenManager.gameScreen.m_88b9d62ff2(v_995498382e, v_da115d59bd);
                    }else if (type == 1) {
                        int v_da115d59bd = message.m_6d90971102();
                        screenManager.gameScreen.m_a8f1028eaf();
                        screenManager.gameScreen.m_279eeb6529(v_da115d59bd);
                    }
                    break;
                }
                case -117: {
                    C_22ff7b969a player = new C_22ff7b969a();
                    player.id = message.m_fb73652565();
                    player.name = message.m_c8aef3f062();
                    if (player.name.startsWith("$")) {
                        player.name = player.name.substring(1);
                        player.isDisciple = true;
                    }
                    if (player.name.startsWith("#")) {
                        player.name = player.name.substring(1);
                        player.isBoss = true;
                    }
                    player.gender = message.m_e28209e45c();
                    player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    player.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    player.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                    player.m_66c9efde35();
                    player.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                    player.medal = message.m_6d90971102();
                    if (serverVersion >= 91) {
                        player.aura = message.m_6d90971102();
                    }
                    player.x = message.m_6d90971102();
                    player.y = message.m_6d90971102();
                    player.xSd = player.x;
                    player.ySd = player.y;
                    player.maxHp = message.m_181ad26332();
                    player.hp = message.m_181ad26332();
                    player.typePk = message.m_e28209e45c();
                    player.typeFlag = message.m_e28209e45c();
                    player.level = message.m_6d90971102();
                    player.spaceship = message.m_e28209e45c();
                    player.speed = message.m_e28209e45c();
                    int v_8e067ae046 = message.m_fb73652565();
                    if (v_8e067ae046 == -1) {
                        player.clan = null;
                    } else {
                        C_647d249717 clan = new C_647d249717();
                        clan.m_da9d00af1c(v_8e067ae046);
                        clan.m_3735585ae9(message.m_c8aef3f062());
                        player.clan = clan;
                    }
                    player.levelEquip = message.m_e28209e45c();
                    int v_dac078ef52 = message.m_e28209e45c();
                    for (int i = 0; i < v_dac078ef52; i++) {
                        int id = message.m_6d90971102();
                        if (id != -1) {
                            player.effects.Add(new C_e27ef2caa5(player, id, message.m_181ad26332()));
                        }
                    }
                    if (player.y <= 10) {
                        player.isSpaceship = true;
                        C_df178e1a02 spaceship = new C_df178e1a02(player, 1);
                        screenManager.gameScreen.spaceships.Add(spaceship);
                    } else if (screenManager.gameScreen.m_149eb8d0f9(player.id) == null) {
                        screenManager.gameScreen.players.Add(player);
                    }
                    break;
                }
                case -116: {
                    int playerId = message.m_fb73652565();
                    for (int i = 0; i < screenManager.gameScreen.players.Count(); i++) {
                        C_22ff7b969a player = screenManager.gameScreen.players.Get(i);
                        if (player.id == playerId) {
                            if (C_22ff7b969a.me.playerFocus == player) {
                                C_22ff7b969a.me.playerFocus = null;
                                C_22ff7b969a.isManualFocus = false;
                            }
                            screenManager.gameScreen.players.RemoveAt(i);
                            screenManager.gameScreen.effects
                                    .Add(new C_ae0c266a56(17, 1, player.x, player.y - 20, C_e21e0cb3e3.BOTTOM_HCENTER, 0));
                            break;
                        }
                    }
                    break;
                }
                case -114: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.m_266d74f177(message.m_6d90971102(), message.m_6d90971102());
                    }
                    break;
                }
                case -112: {
                    int playerId = message.m_fb73652565();
                    String text = message.m_c8aef3f062();
                    if (C_22ff7b969a.me.id == playerId) {
                        C_22ff7b969a.me.m_baff664666(text);
                    } else {
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            player.m_baff664666(text);
                        }
                    }
                    break;
                }
                case -111: {
                    int playerId = message.m_fb73652565();
                    if (screenManager.panel.cmdChatGlobals.Count() > 20) {
                        screenManager.panel.cmdChatGlobals.RemoveAt(0);
                    }
                    if (C_22ff7b969a.me.id == playerId) {
                        C_aff364bdb4 v_921187636b = new C_aff364bdb4(screenManager.panel, 52, C_22ff7b969a.me, message.m_c8aef3f062());
                        screenManager.panel.cmdChatGlobals.Add(v_921187636b);
                        screenManager.gameScreen.textGlobal.infos.Add(v_921187636b);
                    } else {
                        C_22ff7b969a player = new C_22ff7b969a();
                        player.id = playerId;
                        player.name = message.m_c8aef3f062();
                        player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        C_aff364bdb4 v_921187636b = new C_aff364bdb4(screenManager.panel, 52, player, message.m_c8aef3f062());
                        screenManager.panel.cmdChatGlobals.Add(v_921187636b);
                        screenManager.gameScreen.textGlobal.infos.Add(v_921187636b);
                    }
                    if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabChatGlobal.type) {
                        screenManager.panel.m_15c1c359d8();
                    }
                    break;
                }
                case -109:
                    m_72d183a05b(message);
                    break;
                case -107: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        int type = message.m_e28209e45c();
                        if (type == -1) {
                            player.monsterFocus = null;
                            player.playerFocus = null;
                        } else if (type == 0) {
                            int v_0bf691cb78 = message.m_fb73652565();
                            if (C_22ff7b969a.me.id == v_0bf691cb78) {
                                player.playerFocus = C_22ff7b969a.me;
                            } else {
                                player.playerFocus = screenManager.gameScreen.m_149eb8d0f9(v_0bf691cb78);
                            }
                            if (player.playerFocus != null) {
                                player.dir = (player.x < player.playerFocus.x ? 1 : -1);
                            }
                            player.monsterFocus = null;
                        } else if (type == 1) {
                            player.monsterFocus = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                            if (player.monsterFocus != null) {
                                player.dir = (player.x < player.monsterFocus.x ? 1 : -1);
                            }
                            player.playerFocus = null;
                        }
                        player.m_37ccb03b26(message.m_6d90971102());
                    }
                    break;
                }
                case -106: {
                    // monster injure
                    C_d91bd453f1 v_eabea795ba = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (v_eabea795ba != null) {
                        long v_54edd2500c = message.m_181ad26332();
                        if (v_54edd2500c != 0) {
                            v_eabea795ba.hp = message.m_181ad26332();

                            boolean v_f30dbdeeec = message.m_b6616d8b37();
                            if (v_f30dbdeeec) {
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_yellow,
                                        "-" + C_2851929e80.m_bd1197958c(v_54edd2500c), v_eabea795ba.x, v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                            } else {
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red,
                                        "-" + C_2851929e80.m_bd1197958c(v_54edd2500c), v_eabea795ba.x, v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                            }
                        } else {
                            screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_white, C_f59fe6739a.miss, v_eabea795ba.x,
                                    v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                        }
                    }
                    break;
                }
                case -105: {
                    // monster start live
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null) {
                        monster.levelStatus = message.m_e28209e45c();
                        monster.maxHp = message.m_181ad26332();
                        monster.hp = monster.maxHp;
                        monster.hpShow = monster.hp;
                        monster.x = monster.xFirst;
                        monster.y = monster.yFirst;
                        monster.isDie = false;
                        monster.status = C_e7c316101f.MOVE;
                    }
                    break;
                }
                case -104: {
                    C_d91bd453f1 v_eabea795ba = screenManager.gameScreen.m_7bb03ee768(message.m_e28209e45c());
                    if (v_eabea795ba == null) {
                        break;
                    }
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        player.dir = player.x < v_eabea795ba.x ? 1 : (-1);
                        v_eabea795ba.dir = v_eabea795ba.x < player.x ? 1 : (-1);
                        player.m_37ccb03b26(message.m_6d90971102());
                        player.playerFocus = null;
                        player.monsterFocus = v_eabea795ba;
                        v_eabea795ba.hp = message.m_181ad26332();
                        long v_54edd2500c = message.m_181ad26332();

                        if (v_54edd2500c == 0) {
                            screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_white, C_f59fe6739a.miss, v_eabea795ba.x,
                                    v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                        } else {
                            boolean v_f30dbdeeec = message.m_b6616d8b37();
                            if (v_f30dbdeeec) {
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_yellow,
                                        "-" + C_2851929e80.m_bd1197958c(v_54edd2500c), v_eabea795ba.x, v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                            } else {
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red,
                                        "-" + C_2851929e80.m_bd1197958c(v_54edd2500c), v_eabea795ba.x, v_eabea795ba.y - v_eabea795ba.h, 0, -2);
                            }
                        }
                    }
                    break;
                }
                /*
                 * case -102:
                 * {
                 * Monster monster =
                 * screenManager.gameScreen.FindMonsterInMap(message.ReadByte());
                 * if (monster != null)
                 * {
                 * monster.damage = message.ReadLong();
                 * monster.SetAttack(Player.me);
                 * }
                 * break;
                 * }
                 */
                case -101: {
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null) {
                        int type = message.m_e28209e45c();
                        if (type == 0) {
                            int playerId = message.m_fb73652565();
                            long damage = message.m_181ad26332();
                            if (C_22ff7b969a.me.id == playerId) {
                                monster.m_9be481cf44(C_22ff7b969a.me, damage);
                            } else {
                                C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                                if (player != null) {
                                    monster.m_9be481cf44(player, damage);
                                }
                            }
                        } else {
                            int v_64edf309a0 = message.m_fb73652565();
                            long damage = message.m_181ad26332();
                            C_d91bd453f1 target = screenManager.gameScreen.m_7bb03ee768(v_64edf309a0);
                            monster.m_9be481cf44(target, damage);
                        }
                    }
                    break;
                }
                case -100: {
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null && !monster.m_848e599ccb()) {
                        long v_54edd2500c = message.m_181ad26332();
                        boolean v_f30dbdeeec = message.m_b6616d8b37();
                        monster.m_5b60d303b9();
                        if (v_f30dbdeeec) {
                            screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_yellow,
                                    "-" + C_2851929e80.m_bd1197958c(v_54edd2500c), monster.x, monster.y - monster.h, 0, -2);
                        } else {
                            screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red, "-" + C_2851929e80.m_bd1197958c(v_54edd2500c),
                                    monster.x, monster.y - monster.h, 0, -2);
                        }
                    }
                    break;
                }
                case -99: {
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null && !monster.m_848e599ccb()) {
                        monster.effects.Add(new C_e27ef2caa5(monster, message.m_6d90971102(), message.m_181ad26332()));
                    }
                    break;
                }
                case -98: {
                    C_22ff7b969a.me.isDie = true;
                    C_22ff7b969a.me.m_5b60d303b9(message.m_6d90971102(), message.m_6d90971102());
                    break;
                }
                case -96: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = C_22ff7b969a.me;
                    if (C_22ff7b969a.me.id != playerId) {
                        player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    }
                    if (player == null) {
                        break;
                    }
                    player.x = message.m_6d90971102();
                    player.y = message.m_6d90971102();
                    player.hp = message.m_181ad26332();
                    player.mp = message.m_181ad26332();
                    player.m_477a571782(C_36d1d728bc.FALL);
                    if (C_22ff7b969a.me.id == playerId) {
                        screenManager.gameScreen.cmdDie.isShow = false;
                        screenManager.gameScreen.isPaintSkill = true;
                        C_22ff7b969a.isLockKey = false;
                        C_22ff7b969a.me.isLockMove = false;
                        C_22ff7b969a.me.isDie = false;
                    }
                    break;
                }
                case -95: {
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        C_22ff7b969a.me.maxHp = message.m_181ad26332();
                        C_22ff7b969a.me.hp = message.m_181ad26332();
                        break;
                    }
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.maxHp = message.m_181ad26332();
                        player.hp = message.m_181ad26332();
                        if (C_22ff7b969a.disciple != null && playerId == C_22ff7b969a.disciple.id) {
                            C_22ff7b969a.disciple.maxHp = player.maxHp;
                            C_22ff7b969a.disciple.hp = player.hp;
                        }
                    }
                    break;
                }
                case -94: {
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        C_22ff7b969a.me.effects.Add(new C_e27ef2caa5(C_22ff7b969a.me, message.m_6d90971102(), message.m_181ad26332()));
                        break;
                    }
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.effects.Add(new C_e27ef2caa5(player, message.m_6d90971102(), message.m_181ad26332()));
                    }
                    break;
                }
                case -93: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int npcId = message.m_e28209e45c();
                    String chat = message.m_c8aef3f062();
                    int v_229654ca91 = message.m_e28209e45c();
                    C_2f74640b42<String> v_7b84dc0eae = new C_2f74640b42<>();
                    for (int i = 0; i < v_229654ca91; i++) {
                        v_7b84dc0eae.Add(message.m_c8aef3f062());
                    }
                    screenManager.gameScreen.m_dd1bd2bea9(chat, v_7b84dc0eae, screenManager.gameScreen.m_1a27d2bd2b(npcId));
                    break;
                }
                case C_54767b3f5c.NPC_CHAT: {
                    C_9ea9b939e7.m_3d629a3fde();
                    C_13d6061729 v_1c0542e4da = screenManager.gameScreen.m_1a27d2bd2b(message.m_e28209e45c());
                    if (v_1c0542e4da != null) {
                        v_1c0542e4da.m_baff664666(message.m_c8aef3f062());
                    }
                    break;
                }
                case -87: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    C_b5511762f1.addInfo(message.m_c8aef3f062(), type);
                    break;
                }
                case -85: {
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.panel.areas.Clear();
                    int v_81e7d64acb = message.m_e28209e45c();
                    for (int i = 0; i < v_81e7d64acb; i++) {
                        C_5006adf33a v_f87f045cc2 = new C_5006adf33a(screenManager.panel, 32, i);
                        v_f87f045cc2.areaId = message.m_e28209e45c();
                        v_f87f045cc2.maxPlayer = message.m_e28209e45c();
                        v_f87f045cc2.numPlayer = message.m_e28209e45c();
                        v_f87f045cc2.numTeam = message.m_e28209e45c();
                        v_f87f045cc2.isColorRed = message.m_b6616d8b37();
                        screenManager.panel.areas.Add(v_f87f045cc2);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabArea.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case -83: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        player.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        player.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                        player.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                        player.medal = message.m_6d90971102();
                        player.aura = message.m_6d90971102();
                    }
                    break;
                }
                case -82: {
                    screenManager.panel.itemsShop.Clear();
                    screenManager.panel.typeShop = message.m_e28209e45c();
                    int v_7a55801d30 = message.m_e28209e45c();
                    for (int i = 0; i < v_7a55801d30; i++) {
                        String v_f22c0c8454 = message.m_c8aef3f062();
                        int v_f3800fe18e = message.m_6d90971102();
                        C_2f74640b42<C_02a89de396> items = new C_2f74640b42<>();
                        for (int j = 0; j < v_f3800fe18e; j++) {
                            C_02a89de396 item = new C_02a89de396();
                            item.id = message.m_fb73652565();
                            item.template = C_a7d679783a.instance.itemTemplates.Get(message.m_6d90971102());
                            item.typePrice = message.m_e28209e45c();
                            item.price = message.m_fb73652565();
                            item.quantity = message.m_fb73652565();
                            item.isLock = message.m_b6616d8b37();
                            int v_3454b5e1ee = message.m_e28209e45c();
                            for (int k = 0; k < v_3454b5e1ee; k++) {
                                C_132fe1c121 v_2389f7a65f = new C_132fe1c121();
                                v_2389f7a65f.template = C_a7d679783a.instance.itemOptionTemplates.Get(message.m_6d90971102());
                                v_2389f7a65f.param = message.m_fb73652565();
                                item.options.Add(v_2389f7a65f);
                            }
                            if (screenManager.panel.typeShop == 1) {
                                item.sellerName = message.m_c8aef3f062();
                                item.expiryInfo = message.m_c8aef3f062();
                                item.status = message.m_e28209e45c();
                            }
                            items.Add(item);
                        }
                        screenManager.panel.itemsShop.Add(v_f22c0c8454, items);
                    }
                    if (screenManager.panel.typeShop >= 2) {
                        screenManager.panel.pointShop = message.m_fb73652565();
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabShop.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case C_54767b3f5c.ADD_ITEM_MAP: {
                    C_0104442951 v_f5612785b0 = new C_0104442951();
                    v_f5612785b0.id = message.m_fb73652565();
                    v_f5612785b0.template = C_a7d679783a.instance.itemTemplates.Get(message.m_6d90971102());
                    v_f5612785b0.x = v_f5612785b0.xEnd = message.m_6d90971102();
                    v_f5612785b0.y = v_f5612785b0.yEnd = message.m_6d90971102();
                    v_f5612785b0.playerId = message.m_fb73652565();
                    v_f5612785b0.m_0cd6e7b880();
                    screenManager.gameScreen.itemMaps.Add(v_f5612785b0);
                    break;
                }
                case C_54767b3f5c.REMOVE_ITEM_MAP: {
                    int v_3ae57ced3d = message.m_fb73652565();
                    for (int i = 0; i < screenManager.gameScreen.itemMaps.Count(); i++) {
                        if (screenManager.gameScreen.itemMaps.Get(i).id == v_3ae57ced3d) {
                            screenManager.gameScreen.itemMaps.RemoveAt(i);
                            break;
                        }
                    }
                    break;
                }
                case -79: {
                    int v_3ae57ced3d = message.m_fb73652565();
                    int quantity = message.m_fb73652565();
                    C_22ff7b969a.me.itemFocus = null;
                    for (C_0104442951 v_f5612785b0 : screenManager.gameScreen.itemMaps) {
                        if (v_f5612785b0.id == v_3ae57ced3d) {
                            v_f5612785b0.m_a44374a9a2(C_22ff7b969a.me.x, C_22ff7b969a.me.y - (C_22ff7b969a.me.h / 2 - v_f5612785b0.h) / 2);
                            C_8a16424191.pickItem();
                            if (v_f5612785b0.template.type == C_02a89de396.TYPE_YEN) {
                                C_22ff7b969a.me.coin += quantity;
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_yellow,
                                        "+" + C_2851929e80.m_bd1197958c(quantity), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h - 20, 0,
                                        -2);
                            } else if (v_f5612785b0.template.type == C_02a89de396.TYPE_DIAMOND) {
                                C_22ff7b969a.me.diamond += quantity;
                                screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_blue,
                                        "+" + C_2851929e80.m_bd1197958c(quantity), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h - 20, 0,
                                        -2);
                            }
                            /*
                             * else
                             * {
                             * InfoMe.AddInfo("Bạn nhận được " + (quantity > 1 ? (quantity + " ") : "") +
                             * itemMap.part.name, 1);
                             * }
                             */
                            break;
                        }
                    }
                    break;
                }
                case -77: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        int v_3ae57ced3d = message.m_fb73652565();
                        for (C_0104442951 v_f5612785b0 : screenManager.gameScreen.itemMaps) {
                            if (v_f5612785b0.id == v_3ae57ced3d) {
                                v_f5612785b0.m_a44374a9a2(player.x, player.y - (player.h / 2 - v_f5612785b0.h) / 2);
                                break;
                            }
                        }
                    }
                    break;
                }
                case -73: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        isStopReadMessage = true;
                        screenManager.gameScreen.lockTick = 500;
                        C_df178e1a02 spaceship = new C_df178e1a02(C_22ff7b969a.me, 0);
                        screenManager.gameScreen.spaceships.Add(spaceship);
                    } else {
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            C_df178e1a02 spaceship = new C_df178e1a02(player, 0);
                            screenManager.gameScreen.spaceships.Add(spaceship);
                        }
                    }
                    break;
                }
                case -70: {
                    int v_8b7bca898b = message.m_e28209e45c();
                    if (v_8b7bca898b != -1) {
                        C_d91bd453f1 v_eabea795ba = screenManager.gameScreen.m_7bb03ee768(v_8b7bca898b);
                        if (v_eabea795ba == null) {
                            break;
                        }
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                        if (player != null) {
                            if (player.x < v_eabea795ba.x) {
                                player.dir = 1;
                            } else {
                                player.dir = -1;
                            }
                            player.m_37ccb03b26(message.m_6d90971102());
                            player.playerFocus = null;
                            player.monsterFocus = v_eabea795ba;
                        }
                    }
                    break;
                }
                case -69: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = C_22ff7b969a.me;
                    if (C_22ff7b969a.me.id != playerId) {
                        player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    }
                    if (player != null) {
                        long v_54edd2500c = message.m_181ad26332();
                        boolean v_f30dbdeeec = (v_54edd2500c > 0 ? message.m_b6616d8b37() : false);
                        player.m_0cacfc52df(v_54edd2500c, v_f30dbdeeec);
                    }
                    break;
                }
                case -68: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a v_a013c7d69b = C_22ff7b969a.me;
                    if (C_22ff7b969a.me.id != playerId) {
                        v_a013c7d69b = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    }
                    if (v_a013c7d69b == null) {
                        break;
                    }
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        if (player.x < v_a013c7d69b.x) {
                            player.dir = 1;
                        } else {
                            player.dir = -1;
                        }
                        player.m_37ccb03b26(message.m_6d90971102());
                        player.playerFocus = v_a013c7d69b;
                        player.monsterFocus = null;
                        long v_54edd2500c = message.m_181ad26332();
                        boolean v_f30dbdeeec = (v_54edd2500c > 0 ? message.m_b6616d8b37() : false);
                        v_a013c7d69b.m_0cacfc52df(v_54edd2500c, v_f30dbdeeec);
                    }
                    break;
                }
                case -67: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        player.isCharge = false;
                    }
                    break;
                }
                case -66: {
                    int v_2b1234bccd = message.m_fb73652565();
                    int v_715665d812 = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == v_2b1234bccd) {
                        C_22ff7b969a v_e0db90d153 = screenManager.gameScreen.m_149eb8d0f9(v_715665d812);
                        if (v_e0db90d153 != null) {
                            v_e0db90d153.typePk = 1;
                            C_22ff7b969a.me.m_4c8b04de07(v_e0db90d153);
                            C_22ff7b969a.me.typePk = 1;
                            C_22ff7b969a.me.killId = v_715665d812;
                            screenManager.gameScreen.cmdQues.isShow = false;
                        }
                    } else if (C_22ff7b969a.me.id == v_715665d812) {
                        C_22ff7b969a v_242af4089c = screenManager.gameScreen.m_149eb8d0f9(v_2b1234bccd);
                        if (v_242af4089c != null) {
                            v_242af4089c.typePk = 1;
                            C_22ff7b969a.me.m_4c8b04de07(v_242af4089c);
                            C_22ff7b969a.me.typePk = 1;
                            C_22ff7b969a.me.killId = v_2b1234bccd;
                            screenManager.gameScreen.cmdQues.isShow = false;
                        }
                    } else {
                        C_22ff7b969a v_242af4089c = screenManager.gameScreen.m_149eb8d0f9(v_2b1234bccd);
                        if (v_242af4089c != null) {
                            v_242af4089c.typePk = 1;
                        }
                        C_22ff7b969a v_e0db90d153 = screenManager.gameScreen.m_149eb8d0f9(v_715665d812);
                        if (v_e0db90d153 != null) {
                            v_e0db90d153.typePk = 1;
                        }
                    }
                    break;
                }
                case -65: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.typePk = message.m_e28209e45c();
                    } else {
                        for (C_df178e1a02 spaceship : screenManager.gameScreen.spaceships) {
                            if (spaceship.player.id == playerId) {
                                spaceship.player.typePk = message.m_e28209e45c();
                                break;
                            }
                        }
                    }
                    break;
                }
                case -64: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.typeFlag = message.m_e28209e45c();
                    } else {
                        for (C_df178e1a02 spaceship : screenManager.gameScreen.spaceships) {
                            if (spaceship.player.id == playerId) {
                                spaceship.player.typeFlag = message.m_e28209e45c();
                                break;
                            }
                        }
                    }
                    break;
                }
                case -63: {
                    if (C_22ff7b969a.me.clan == null) {
                        break;
                    }
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        screenManager.panel.cmdChatClans
                                .Add(new C_aff364bdb4(screenManager.panel, 52, C_22ff7b969a.me, message.m_c8aef3f062()));
                    } else {
                        String content = message.m_c8aef3f062();
                        C_22ff7b969a player = new C_22ff7b969a();
                        player.id = playerId;
                        player.name = message.m_c8aef3f062();
                        player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        screenManager.panel.cmdChatClans.Add(new C_aff364bdb4(screenManager.panel, 52, player, content));
                        screenManager.panel.isNewMessageClan = true;
                    }
                    if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabChatClan.type) {
                        screenManager.panel.m_7e288decaf();
                    }
                    break;
                }
                case -62: {
                    if (C_22ff7b969a.me.team == null) {
                        break;
                    }
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        screenManager.panel.cmdChatTeams
                                .Add(new C_aff364bdb4(screenManager.panel, 52, C_22ff7b969a.me, message.m_c8aef3f062()));
                    } else {
                        C_22ff7b969a player = null;
                        for (C_8e13f130e8 _cmd : C_22ff7b969a.me.team.members) {
                            if (_cmd.player.id == playerId) {
                                player = _cmd.player;
                                break;
                            }
                        }
                        if (player != null) {
                            String content = message.m_c8aef3f062();
                            player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                            screenManager.panel.cmdChatTeams
                                    .Add(new C_aff364bdb4(screenManager.panel, 52, player, content));
                            screenManager.panel.isNewMessageTeam = true;
                        }
                    }
                    if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabChatTeam.type) {
                        screenManager.panel.m_c239a3bb85();
                    }
                    break;
                }
                case -61: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = new C_22ff7b969a();
                    player.id = playerId;
                    player.name = message.m_c8aef3f062();
                    player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    screenManager.panel.m_540f94c8e3(playerId == C_22ff7b969a.me.id ? C_22ff7b969a.me : player, message.m_c8aef3f062());
                    break;
                }
                case -60: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        player.level = message.m_6d90971102();
                    }
                    break;
                }
                case -57: {
                    screenManager.panel.notifications.Clear();
                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        screenManager.panel.notifications.Add(message.m_c8aef3f062());
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabNotification.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case -55: {
                    int type = message.m_e28209e45c();
                    if (type == 1) {
                        int playerId = message.m_fb73652565();
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            C_22ff7b969a.me.m_4c8b04de07(player);
                            screenManager.panel.playerMenu = player;
                            screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabTrade.type);
                            screenManager.panel.m_30e852c0f7();
                        }
                    } else if (type == 2) {
                        screenManager.panel.Close();
                        C_b5511762f1.addInfo("Giao dịch bị hủy bỏ", 0);
                    } else if (type == 3) {
                        int index = message.m_e28209e45c();
                        if (C_22ff7b969a.me.itemsBag.Get(index) != null) {
                            C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(index).m_8c9765c718();
                            item.quantity = message.m_fb73652565();
                            screenManager.panel.itemsTrade.Add(item);
                        }
                    } else if (type == 4) {
                        int index = message.m_e28209e45c();
                        for (int i = 0; i < screenManager.panel.itemsTrade.Count(); i++) {
                            C_02a89de396 item = screenManager.panel.itemsTrade.Get(i);
                            if (item != null && item.indexUI == index) {
                                screenManager.panel.itemsTrade.Remove(item);
                            }
                        }
                    } else if (type == 5) {
                        screenManager.panel.coinTrade = message.m_181ad26332();
                    } else if (type == 6) {
                        screenManager.panel.isLock = true;
                    } else if (type == 7) {
                        screenManager.panel.itemsPlayerTrade.Clear();
                        int v_dad424bce5 = message.m_e28209e45c();
                        for (int i = 0; i < v_dad424bce5; i++) {
                            C_02a89de396 item = new C_02a89de396(message);
                            item.indexUI = i;
                            screenManager.panel.itemsPlayerTrade.Add(item);
                        }
                        screenManager.panel.coinPlayerTrade = message.m_181ad26332();
                        screenManager.panel.isPlayerLock = true;
                    } else if (type == 8) {
                        if (!screenManager.panel.isPlayerLock) {
                            C_b5511762f1.addInfo("Vui lòng chờ đối phương đồng ý", 1);
                        }
                    } else if (type == 9) {
                        screenManager.panel.Close();
                        C_b5511762f1.addInfo("Giao dịch thành công", 1);
                    }
                    break;
                }
                case -54: {
                    C_22ff7b969a player = new C_22ff7b969a();
                    player.id = message.m_fb73652565();
                    player.name = message.m_c8aef3f062();
                    player.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    player.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    player.m_66c9efde35();
                    player.x = message.m_6d90971102();
                    player.y = message.m_6d90971102();
                    player.xSd = player.x;
                    player.ySd = player.y;
                    player.maxHp = message.m_181ad26332();
                    player.hp = message.m_181ad26332();
                    player.typePk = message.m_e28209e45c();
                    player.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                    player.level = message.m_6d90971102();
                    int v_dac078ef52 = message.m_e28209e45c();
                    for (int i = 0; i < v_dac078ef52; i++) {
                        int id = message.m_6d90971102();
                        if (id != -1) {
                            player.effects.Add(new C_e27ef2caa5(player, id, message.m_181ad26332()));
                        }
                    }
                    if (screenManager.gameScreen.m_149eb8d0f9(player.id) == null) {
                        screenManager.gameScreen.players.Add(player);
                    }
                    break;
                }
                case -53: {
                    C_22ff7b969a player = new C_22ff7b969a();
                    player.name = "Thông báo Server";
                    C_aff364bdb4 v_921187636b = new C_aff364bdb4(screenManager.panel, 52, player, message.m_c8aef3f062());
                    screenManager.panel.cmdChatServers.Add(v_921187636b);
                    screenManager.gameScreen.m_33e4af58b9(v_921187636b.message);
                    if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabChatServer.type) {
                        screenManager.panel.m_6e6b462096();
                    }
                    break;
                }
                case -52: {
                    C_9ea9b939e7.m_3d629a3fde();
                    C_7b29a43588.instance.m_b0b504788a(message.reader().m_c8aef3f062(), message.reader().m_c8aef3f062(),
                            message.reader().m_c8aef3f062());
                    break;
                }
                case -51: {
                    screenManager.gameScreen.itemSpins.Clear();
                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        C_02a89de396 item = new C_02a89de396();
                        item.template = C_a7d679783a.instance.itemTemplates.Get(message.m_6d90971102());
                        item.quantity = message.m_fb73652565();
                        screenManager.gameScreen.itemSpins.Add(item);
                    }
                    screenManager.gameScreen.m_0ecaa94829();
                    break;
                }
                case -50: {
                    C_22ff7b969a[] players = new C_22ff7b969a[2];
                    players[0] = new C_22ff7b969a();
                    players[0].id = message.m_fb73652565();
                    players[0].name = message.m_c8aef3f062();
                    players[0].gender = message.m_e28209e45c();
                    players[0].power = message.m_181ad26332();
                    players[0].level = message.m_6d90971102();
                    players[0].head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    players[0].body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    players[0].m_66c9efde35();
                    players[0].maxHp = message.m_181ad26332();
                    players[0].maxMp = message.m_181ad26332();
                    players[0].hp = message.m_181ad26332();
                    players[0].mp = message.m_181ad26332();
                    players[0].speed = message.m_e28209e45c();
                    players[0].pointPk = message.m_e28209e45c();
                    players[0].pointActivity = message.m_6d90971102();
                    players[0].countBarrack = message.m_e28209e45c();
                    players[0].dodge = message.m_c8aef3f062();
                    players[0].critical = message.m_c8aef3f062();
                    players[0].reduceDamage = message.m_c8aef3f062();
                    players[0].bloodsucking = message.m_c8aef3f062();
                    players[0].manaSucking = message.m_c8aef3f062();
                    players[0].strikeBack = message.m_c8aef3f062();
                    players[0].maxDamage = message.m_181ad26332();
                    int v_6ba1ad36d5 = message.m_e28209e45c();
                    for (int i = 0; i < v_6ba1ad36d5; i++) {
                        int v_b8ccf9235a = message.m_6d90971102();
                        if (v_b8ccf9235a == -1) {
                            players[0].itemsBody.Add(null);
                        } else {
                            C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                            item.indexUI = i;
                            players[0].itemsBody.Add(item);
                        }
                    }
                    v_6ba1ad36d5 = message.m_e28209e45c();
                    for (int i = 0; i < v_6ba1ad36d5; i++) {
                        int v_b8ccf9235a = message.m_6d90971102();
                        if (v_b8ccf9235a == -1) {
                            players[0].itemsOther.Add(null);
                        } else {
                            C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                            item.indexUI = i;
                            players[0].itemsOther.Add(item);
                        }
                    }
                    players[0].clan = new C_647d249717();
                    players[0].clan.name = message.m_c8aef3f062();

                    int v_40ed64a9ed = message.m_fb73652565();
                    if (v_40ed64a9ed != 1) {
                        players[1] = new C_22ff7b969a();
                        players[1].id = v_40ed64a9ed;
                        players[1].name = message.m_c8aef3f062();
                        players[1].gender = message.m_e28209e45c();
                        players[1].power = message.m_181ad26332();
                        players[1].level = message.m_6d90971102();
                        players[1].head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        players[1].body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        players[1].m_66c9efde35();
                        players[1].maxHp = message.m_181ad26332();
                        players[1].maxMp = message.m_181ad26332();
                        players[1].hp = message.m_181ad26332();
                        players[1].mp = message.m_181ad26332();
                        players[1].speed = message.m_e28209e45c();
                        players[1].pointPk = message.m_e28209e45c();
                        players[1].pointActivity = message.m_6d90971102();
                        players[1].countBarrack = message.m_e28209e45c();
                        players[1].dodge = message.m_c8aef3f062();
                        players[1].critical = message.m_c8aef3f062();
                        players[1].reduceDamage = message.m_c8aef3f062();
                        players[1].bloodsucking = message.m_c8aef3f062();
                        players[1].manaSucking = message.m_c8aef3f062();
                        players[1].strikeBack = message.m_c8aef3f062();
                        players[1].maxDamage = message.m_181ad26332();
                        int v_bb64c35524 = message.m_e28209e45c();
                        for (int i = 0; i < v_bb64c35524; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                players[1].itemsBody.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                players[1].itemsBody.Add(item);
                            }
                        }
                        v_6ba1ad36d5 = message.m_e28209e45c();
                        for (int i = 0; i < v_6ba1ad36d5; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                players[1].itemsOther.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                players[1].itemsOther.Add(item);
                            }
                        }
                        players[1].clan = new C_647d249717();
                        players[1].clan.name = message.m_c8aef3f062();
                        screenManager.panel.viewers = players;
                    } else {
                        screenManager.panel.viewers = new C_22ff7b969a[] { players[0] };
                    }
                    int v_ed31f01a4d = message.m_6d90971102();
                    if (v_ed31f01a4d == -1) {
                        screenManager.panel.petMenu = null;
                    } else {
                        C_e0315be8d1 pet = new C_e0315be8d1(v_ed31f01a4d);
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_132fe1c121 v_2389f7a65f = new C_132fe1c121();
                            v_2389f7a65f.template = C_a7d679783a.instance.itemOptionTemplates.Get(message.m_6d90971102());
                            v_2389f7a65f.param = message.m_fb73652565();
                            pet.options.Add(v_2389f7a65f);
                        }
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                pet.itemsBody.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                pet.itemsBody.Add(item);
                            }
                        }
                        pet.maxStamina = message.m_6d90971102();
                        pet.stamina = message.m_6d90971102();
                        pet.maxHp = message.m_181ad26332();
                        pet.hp = message.m_181ad26332();
                        pet.damage = message.m_181ad26332();
                        pet.exp = message.m_fb73652565();
                        pet.maxExp = message.m_fb73652565();
                        screenManager.panel.petMenu = pet;
                    }
                    screenManager.panel.playerMenu = players[0];
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabViewPlayer.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case C_54767b3f5c.ADD_NPC: {
                    int npcId = message.m_e28209e45c();
                    C_13d6061729 v_1c0542e4da = screenManager.gameScreen.m_1a27d2bd2b(npcId);
                    if (v_1c0542e4da != null) {
                        screenManager.gameScreen.npcs.Remove(v_1c0542e4da);
                        screenManager.gameScreen.effects
                                .Add(new C_ae0c266a56(17, 1, v_1c0542e4da.x, v_1c0542e4da.y - 20, C_e21e0cb3e3.BOTTOM_HCENTER, 0));
                    }
                    v_1c0542e4da = new C_13d6061729();
                    v_1c0542e4da.template = C_0d3f940926.instance.npcTemplates.Get(npcId);
                    v_1c0542e4da.Init();
                    v_1c0542e4da.x = message.m_6d90971102();
                    v_1c0542e4da.y = message.m_6d90971102();
                    screenManager.gameScreen.npcs.Add(v_1c0542e4da);
                    break;
                }
                case C_54767b3f5c.REMOVE_NPC: {
                    int npcId = message.m_e28209e45c();
                    C_13d6061729 v_1c0542e4da = screenManager.gameScreen.m_1a27d2bd2b(npcId);
                    if (v_1c0542e4da != null) {
                        screenManager.gameScreen.npcs.Remove(v_1c0542e4da);
                        screenManager.gameScreen.effects
                                .Add(new C_ae0c266a56(17, 1, v_1c0542e4da.x, v_1c0542e4da.y - 20, C_e21e0cb3e3.BOTTOM_HCENTER, 0));
                    }
                    break;
                }
                case -46: {
                    C_9ea9b939e7.m_3d629a3fde();
                    String name = message.m_c8aef3f062();
                    C_2f74640b42<C_44fa36fcc2> v_ac8bec22f3 = new C_2f74640b42<>();
                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        C_44fa36fcc2 textField = new C_44fa36fcc2();
                        textField.name = message.m_c8aef3f062();
                        textField.type = message.m_e28209e45c();
                        textField.isFocus = false;
                        v_ac8bec22f3.Add(textField);
                    }
                    C_19d3544ad4.clientInput.m_30e852c0f7(name, v_ac8bec22f3);
                    break;
                }
                case -45: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player != null) {
                        player.m_5b60d303b9(message.m_6d90971102(), message.m_6d90971102());
                    }
                    break;
                }
                case -44: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_9ea9b939e7.m_3d629a3fde();
                        int v_8e067ae046 = message.m_fb73652565();
                        if (v_8e067ae046 == -1) {
                            C_22ff7b969a.me.clan = null;
                            break;
                        }
                        C_647d249717 clan = new C_647d249717();
                        clan.m_da9d00af1c(v_8e067ae046);
                        clan.m_3735585ae9(message.m_c8aef3f062());
                        clan.m_c290603c04(message.m_c8aef3f062());
                        clan.coin = message.m_181ad26332();
                        clan.m_5f2f36f2f1(message.m_c8aef3f062());
                        clan.m_4c027898c5(message.m_e28209e45c());
                        clan.m_e2bb92b362(message.m_181ad26332());
                        clan.m_fbf179e630(message.m_6d90971102());
                        clan.m_8d29a73b17(message.m_181ad26332());
                        clan.m_f6ebba6124(message.m_c8aef3f062());
                        clan.roleId = message.m_e28209e45c();
                        int v_96171c8ffe = message.m_e28209e45c();
                        for (int i = 0; i < v_96171c8ffe; i++) {
                            C_a0e57c1897 v_f0b724c465 = new C_a0e57c1897(screenManager.panel, 68, i);
                            v_f0b724c465.playerId = message.m_fb73652565();
                            v_f0b724c465.roleId = message.m_e28209e45c();
                            v_f0b724c465.name = message.m_c8aef3f062();
                            v_f0b724c465.gender = message.m_e28209e45c();
                            v_f0b724c465.power = message.m_181ad26332();
                            v_f0b724c465.point = message.m_fb73652565();
                            v_f0b724c465.pointDay = message.m_fb73652565();
                            v_f0b724c465.isOnline = message.m_b6616d8b37();
                            v_f0b724c465.joinTime = message.m_c8aef3f062();
                            clan.members.Add(v_f0b724c465);
                        }
                        C_22ff7b969a.me.clan = clan;
                        if (message.m_b6616d8b37()) {
                            screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabClanInfo.type);
                            screenManager.panel.m_30e852c0f7();
                        }
                    } else if (type == 1) {
                        if (C_22ff7b969a.me.clan != null) {
                            C_22ff7b969a.me.clan.coin = message.m_181ad26332();
                        }
                    } else if (type == 3) {
                        if (C_22ff7b969a.me.clan != null) {
                            C_22ff7b969a.me.clan.slogan = message.m_c8aef3f062();
                        }
                    } else if (type == 4) {
                        if (C_22ff7b969a.me.clan != null) {
                            C_22ff7b969a.me.clan.notification = message.m_c8aef3f062();
                        }
                    }
                    break;
                }
                case -43: {
                    int playerId = message.m_fb73652565();
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                    if (player == null) {
                        break;
                    }
                    int v_8e067ae046 = message.m_fb73652565();
                    if (v_8e067ae046 == -1) {
                        player.clan = null;
                    } else {
                        C_647d249717 clan = new C_647d249717();
                        clan.m_da9d00af1c(v_8e067ae046);
                        clan.m_3735585ae9(message.m_c8aef3f062());
                        player.clan = clan;
                    }
                    break;
                }
                case -42: {
                    C_9ea9b939e7.m_3d629a3fde();
                    C_d52334bc0e.instance.gameScreen.isLockAction = message.m_b6616d8b37();
                    break;
                }
                case -40: {
                    screenManager.gameScreen.timeSolo = message.m_fb73652565();
                    screenManager.gameScreen.timeEndSolo = System.currentTimeMillis()
                            + screenManager.gameScreen.timeSolo * 1000L;
                    break;
                }
                case -39: {
                    screenManager.gameScreen.TimeRemaining = message.m_181ad26332();
                    screenManager.gameScreen.TimeEndRemaining = System.currentTimeMillis()
                            + screenManager.gameScreen.TimeRemaining * 1000L;
                    break;
                }
                case -38: {
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.panel.tops.Clear();
                    int v_4d2f03fef7 = message.m_e28209e45c();
                    for (int i = 0; i < v_4d2f03fef7; i++) {
                        C_e50562982d v_a8c881818d = new C_e50562982d(screenManager.panel, 38, i);
                        v_a8c881818d.topId = i;
                        v_a8c881818d.player = new C_22ff7b969a();
                        v_a8c881818d.player.id = message.m_fb73652565();
                        v_a8c881818d.player.name = message.m_c8aef3f062();
                        v_a8c881818d.player.gender = message.m_e28209e45c();
                        v_a8c881818d.description = message.m_c8aef3f062();
                        v_a8c881818d.isOnline = message.m_b6616d8b37();
                        screenManager.panel.tops.Add(v_a8c881818d);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabTop.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                /*
                 * case -36:
                 * {
                 * int type = message.ReadByte();
                 * if (type == 0)
                 * {
                 * Monster monster = new Monster(message.ReadShort());
                 * monster.level = message.ReadShort();
                 * monster.id = message.ReadInt();
                 * monster.levelStatus = message.ReadByte();
                 * monster.xFirst = message.ReadShort();
                 * monster.yFirst = message.ReadShort();
                 * monster.maxHp = message.ReadLong();
                 * monster.hp = message.ReadLong();
                 * monster.SetStatusServer(message.ReadByte());
                 * monster.x = monster.xFirst;
                 * monster.y = monster.yFirst;
                 * monster.dir = (monster.id % 2 == 1 ? 1 : -1);
                 * monster.hpShow = monster.hp;
                 * screenManager.gameScreen.monsters.Add(monster);
                 * }
                 * else if (type == 1)
                 * {
                 * Monster monster =
                 * screenManager.gameScreen.FindMonsterInMap(message.ReadShort());
                 * if (monster != null)
                 * {
                 * screenManager.gameScreen.monsters.Remove(monster);
                 * screenManager.gameScreen.effects.Add(new EffectLoop(17, 1, monster.x,
                 * monster.y - monster.h / 2));
                 * }
                 * }
                 * break;
                 * }
                 */
                case -35: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_dce4d91bda monster = new C_dce4d91bda(message.m_6d90971102());
                        monster.id = message.m_fb73652565();
                        monster.level = message.m_6d90971102();
                        monster.levelStatus = message.m_e28209e45c();
                        monster.xFirst = message.m_6d90971102();
                        monster.yFirst = message.m_6d90971102();
                        monster.maxHp = message.m_181ad26332();
                        monster.hp = message.m_181ad26332();
                        monster.m_d2aae66d31(message.m_e28209e45c());
                        monster.x = monster.xFirst;
                        monster.y = monster.yFirst;
                        monster.dir = (monster.id % 2 == 1 ? 1 : -1);
                        monster.hpShow = monster.hp;
                        screenManager.gameScreen.monsters.Add(monster);
                    } else if (type == 1) {
                        C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                        if (monster != null) {
                            screenManager.gameScreen.monsters.Remove(monster);
                            screenManager.gameScreen.effects.Add(new C_ae0c266a56(17, 1, monster.x,
                                    monster.y - monster.h / 2, C_e21e0cb3e3.VCENTER_HCENTER, 0));
                        }
                    } else if (type == 2) {
                        C_0a98f7f7c1<C_22ff7b969a, Long> v_56a6cc40e9 = new C_0a98f7f7c1<>();
                        int size = message.m_e28209e45c();
                        for (int i = 0; i < size; i++) {
                            int playerId = message.m_fb73652565();
                            long damage = message.m_181ad26332();
                            if (C_22ff7b969a.me.id == playerId) {
                                v_56a6cc40e9.Add(C_22ff7b969a.me, damage);
                            } else {
                                C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                                if (player != null) {
                                    v_56a6cc40e9.Add(player, damage);
                                }
                            }
                        }
                        if (v_56a6cc40e9.Count() > 0) {
                            C_dce4d91bda v_cdc7aca0d2 = screenManager.gameScreen.m_3c91f5055f();
                            if (v_cdc7aca0d2 != null) {
                                v_cdc7aca0d2.m_9be481cf44(v_56a6cc40e9);
                            }
                        }
                    }
                    break;
                }
                case -34: {
                    /*
                     * int[][] iconId = new int[][]
                     * {
                     * new int[] { 870, 871, 872, 873, 874, 875, 876, 877, 878 },
                     * new int[] { 879, 880, 881, 882, 883, 884, 885, 886, 887 },
                     * new int[] { 888, 889, 890, 891, 892, 893, 894, 895, 896 },
                     * new int[] { 897, 898, 899, 900, 901, 902, 903, 904, 905 },
                     * new int[] { 906, 907, 908, 909, 910, 911, 912, 913, 914 },
                     * new int[] { 915, 916, 917, 918, 919, 920, 921, 922, 923, 924 },
                     * new int[] { 934, 935, 936, 937, 938, 939, 940, 941, 942, 943 },
                     * new int[] { 944, 945, 946, 947, 948, 949, 950, 951, 952, 953 },
                     * new int[] { 954, 955, 956, 957, 958, 959, 960, 961, 962, 963 },
                     * new int[] { 964, 965, 966, 967, 968, 969, 970, 971, 972, 973 }
                     * };
                     * int xStart = message.ReadShort();
                     * GameScr.isAddFirework = true;
                     * Thread thread = new Thread(() =>
                     * {
                     * int num = 0;
                     * while (GameScr.isAddFirework && num < 50)
                     * {
                     * num++;
                     * GameScr.effects.Add(new Effect(xStart + Utils.random(-300, 300),
                     * TileMap.getYSd(xStart) - Utils.random(300, 500), iconId[Utils.random(0,
                     * 9)]));
                     * Thread.Sleep(100);
                     * }
                     * });
                     * thread.IsBackground = true;
                     * thread.Start();
                     */
                    break;
                }
                case -33: {
                    C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(message.m_fb73652565());
                    if (player != null) {
                        player.name = message.m_c8aef3f062();
                    }
                    break;
                }
                case C_54767b3f5c.UPDATE_CLAN_PART: {
                    int playerId = message.m_fb73652565();
                    if (playerId == C_22ff7b969a.me.id) {
                        C_22ff7b969a.me.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                    } else {
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            player.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                        }
                    }
                    break;
                }
                case -31: {
                    // open url
                    C_d5b16f76be.m_f3801ffae6(message.m_c8aef3f062());
                    break;
                }
                case -30: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        screenManager.gameScreen.mapDragon = message.m_6d90971102();
                        screenManager.gameScreen.areaDragon = message.m_6d90971102();
                        int x = message.m_6d90971102();
                        int y = message.m_6d90971102();
                        screenManager.gameScreen.iconsDragon.Clear();
                        int size = message.m_e28209e45c();
                        for (int i = 0; i < size; i++) {
                            screenManager.gameScreen.iconsDragon.Add(message.m_6d90971102());
                        }
                        screenManager.gameScreen.dragonballs.Clear();
                        size = message.m_e28209e45c();
                        for (int i = 0; i < size; i++) {
                            screenManager.gameScreen.dragonballs.Add(message.m_6d90971102());
                        }
                        screenManager.gameScreen.m_8d704b14fe(x, y);
                    } else if (type == 1) {
                        screenManager.gameScreen.m_723969c20e();
                    }
                    break;
                }
                case -29: {
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.panel.cmdPlayerMiniGames.Clear();
                    int v_02e083a833 = message.m_6d90971102();
                    for (int i = 0; i < v_02e083a833; i++) {
                        int playerId = message.m_fb73652565();
                        C_ed61f32055 player = new C_ed61f32055(screenManager.panel, 75, playerId);
                        player.id = i;
                        player.player = new C_22ff7b969a();
                        player.player.id = playerId;
                        player.player.name = message.m_c8aef3f062();
                        player.player.gender = message.m_e28209e45c();
                        player.isOnline = message.m_b6616d8b37();
                        player.description = message.m_c8aef3f062();
                        screenManager.panel.cmdPlayerMiniGames.Add(player);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabMiniGame.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case C_54767b3f5c.SET_POSITION_PLAYER: {
                    int playerId = message.m_fb73652565();
                    if (C_22ff7b969a.me.id == playerId) {
                        C_22ff7b969a.me.x = message.m_6d90971102();
                        C_22ff7b969a.me.y = message.m_6d90971102();
                        C_22ff7b969a.isChangingMap = false;
                        C_22ff7b969a.isLockKey = false;
                        C_9ea9b939e7.m_3d629a3fde();
                    } else {
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            player.x = message.m_6d90971102();
                            player.y = message.m_6d90971102();
                        }
                    }
                    break;
                }
                case -27: {
                    int type = message.m_e28209e45c();
                    if (type == -1) {
                        screenManager.panel.Close();
                    } else {
                        try {
                            if (type == 2) {
                                C_6dfb2aae24.tabUpgrade.name = message.m_c8aef3f062();
                                screenManager.panel.cmdUpgrade.caption = message.m_c8aef3f062();
                                screenManager.panel.typeUpgrade = message.m_e28209e45c();
                                screenManager.panel.infosUpgrade.Clear();
                                int size = message.m_e28209e45c();
                                for (int i = 0; i < size; i++) {
                                    screenManager.panel.infosUpgrade.Add(message.m_c8aef3f062());
                                }
                            }
                        } catch (Exception ex) {
                            C_c1ab3d310e.m_0a0c2016d4(ex);
                        }
                        screenManager.panel.m_3c645f0aed(type);
                        screenManager.panel.m_30e852c0f7();
                    }
                    break;
                }
                case -26: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        boolean v_985f07a184 = message.m_b6616d8b37();
                        if (!v_985f07a184) {
                            C_22ff7b969a.disciple = null;
                            break;
                        }
                        C_22ff7b969a.disciple = new C_22ff7b969a();
                        C_22ff7b969a.disciple.id = message.m_fb73652565();
                        C_22ff7b969a.disciple.name = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.gender = message.m_e28209e45c();
                    } else if (type == 1) {
                        C_22ff7b969a.disciple.baseDamage = message.m_fb73652565();
                        C_22ff7b969a.disciple.baseHp = message.m_fb73652565();
                        C_22ff7b969a.disciple.baseMp = message.m_fb73652565();
                        C_22ff7b969a.disciple.baseConstitution = message.m_fb73652565();
                        C_22ff7b969a.disciple.potentialUpDamage = message.m_181ad26332();
                        C_22ff7b969a.disciple.potentialUpHp = message.m_181ad26332();
                        C_22ff7b969a.disciple.potentialUpMp = message.m_181ad26332();
                        C_22ff7b969a.disciple.potentialUpConstitution = message.m_181ad26332();
                    } else if (type == 2) {
                        C_22ff7b969a.disciple.skills = new C_2f74640b42<>();
                        int v_9b240dfab3 = message.m_e28209e45c();
                        for (int i = 0; i < v_9b240dfab3; i++) {
                            C_846732284d skill = new C_846732284d();
                            skill.template = new C_a4839aedbf();
                            skill.template.id = message.m_e28209e45c();
                            int num = message.m_e28209e45c();
                            for (int j = 0; j < num; j++) {
                                skill.template.name.Add(message.m_c8aef3f062());
                            }
                            num = message.m_e28209e45c();
                            for (int j = 0; j < num; j++) {
                                skill.template.description.Add(message.m_c8aef3f062());
                            }
                            skill.template.type = message.m_e28209e45c();
                            skill.template.isProactive = message.m_b6616d8b37();
                            skill.template.iconId = new int[message.m_e28209e45c()];
                            for (int j = 0; j < skill.template.iconId.length; j++) {
                                skill.template.iconId[j] = message.m_6d90971102();
                            }
                            skill.template.dx = new int[message.m_e28209e45c()][];
                            for (int j = 0; j < skill.template.dx.length; j++) {
                                skill.template.dx[j] = new int[message.m_e28209e45c()];
                                for (int k = 0; k < skill.template.dx[j].length; k++) {
                                    skill.template.dx[j][k] = message.m_6d90971102();
                                }
                            }
                            skill.template.dy = new int[message.m_e28209e45c()][];
                            for (int j = 0; j < skill.template.dy.length; j++) {
                                skill.template.dy[j] = new int[message.m_e28209e45c()];
                                for (int k = 0; k < skill.template.dy[j].length; k++) {
                                    skill.template.dy[j][k] = message.m_6d90971102();
                                }
                            }
                            skill.template.levelRequire = message.m_6d90971102();
                            skill.template.maxLevel = message.m_e28209e45c();
                            skill.template.maxUpgrade = message.m_e28209e45c();
                            skill.template.pointUpgrade = new int[message.m_e28209e45c()];
                            for (int j = 0; j < skill.template.pointUpgrade.length; j++) {
                                skill.template.pointUpgrade[j] = message.m_fb73652565();
                            }
                            skill.template.coolDown = new int[message.m_e28209e45c()][];
                            for (int j = 0; j < skill.template.coolDown.length; j++) {
                                skill.template.coolDown[j] = new int[message.m_e28209e45c()];
                                for (int k = 0; k < skill.template.coolDown[j].length; k++) {
                                    skill.template.coolDown[j][k] = message.m_fb73652565();
                                }
                            }
                            skill.template.typeMana = message.m_e28209e45c();
                            skill.template.manaUse = new int[message.m_e28209e45c()][];
                            for (int j = 0; j < skill.template.manaUse.length; j++) {
                                skill.template.manaUse[j] = new int[message.m_e28209e45c()];
                                for (int k = 0; k < skill.template.manaUse[j].length; k++) {
                                    skill.template.manaUse[j][k] = message.m_fb73652565();
                                }
                            }
                            num = message.m_e28209e45c();
                            long v_6181859ae6 = C_2851929e80.m_2f44611abc();
                            for (int j = 0; j < num; j++) {
                                C_8fbad7c943 v_2389f7a65f = new C_8fbad7c943();
                                v_2389f7a65f.template = new C_17f62f81cc();
                                v_2389f7a65f.template.id = message.m_e28209e45c();
                                v_2389f7a65f.template.name = message.m_c8aef3f062();
                                int v_678c38a87b = message.m_e28209e45c();
                                for (int k = 0; k < v_678c38a87b; k++) {
                                    v_2389f7a65f.paramNormal.Add(message.m_6d90971102());
                                }
                                v_678c38a87b = message.m_e28209e45c();
                                for (int k = 0; k < v_678c38a87b; k++) {
                                    v_2389f7a65f.paramUpgrade.Add(message.m_6d90971102());
                                }
                                skill.template.options.Add(v_2389f7a65f);
                            }
                            skill.level = message.m_e28209e45c();
                            skill.upgrade = message.m_e28209e45c();
                            skill.point = message.m_fb73652565();
                            skill.coolDownReduction = message.m_e28209e45c();
                            if (skill.level > 0 && skill.template.isProactive) {
                                skill.timeCanUse = message.m_181ad26332();
                            }
                            C_22ff7b969a.disciple.skills.Add(skill);
                        }
                    } else if (type == 3) {
                        C_22ff7b969a.disciple.power = message.m_181ad26332();
                        C_22ff7b969a.disciple.potential = message.m_181ad26332();
                        C_22ff7b969a.disciple.level = message.m_6d90971102();
                    } else if (type == 4) {
                        C_22ff7b969a.disciple.maxHp = message.m_181ad26332();
                        C_22ff7b969a.disciple.maxMp = message.m_181ad26332();
                        C_22ff7b969a.disciple.hp = message.m_181ad26332();
                        C_22ff7b969a.disciple.mp = message.m_181ad26332();
                        C_22ff7b969a.disciple.speed = message.m_e28209e45c();
                        C_22ff7b969a.disciple.dodge = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.critical = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.reduceDamage = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.bloodsucking = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.manaSucking = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.strikeBack = message.m_c8aef3f062();
                        C_22ff7b969a.disciple.maxDamage = message.m_181ad26332();
                    } else if (type == 5) {
                        C_22ff7b969a.disciple.itemsBody.Clear();
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.disciple.itemsBody.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.disciple.itemsBody.Add(item);
                            }
                        }
                    } else if (type == 6) {
                        C_22ff7b969a.disciple.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        C_22ff7b969a.disciple.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                        C_22ff7b969a.disciple.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                        C_22ff7b969a.disciple.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                        C_22ff7b969a.disciple.medal = message.m_6d90971102();
                        C_22ff7b969a.disciple.aura = message.m_6d90971102();
                    } else if (type == 7) {
                        C_22ff7b969a.disciple.statusDisciple = message.m_c8aef3f062();
                    } else if (type == 8) {
                        C_22ff7b969a.disciple.name = message.m_c8aef3f062();
                    } else if (type == 9) {
                        C_22ff7b969a.disciple.stamina = message.m_6d90971102();
                        C_22ff7b969a.disciple.maxStamina = message.m_6d90971102();
                    } else if (type == 10) {
                        C_22ff7b969a.disciple.itemsOther.Clear();
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.disciple.itemsOther.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.disciple.itemsOther.Add(item);
                            }
                        }
                    }
                    break;
                }
                case -25: {
                    int playerId = message.m_fb73652565();
                    int type = message.m_e28209e45c();
                    if (C_22ff7b969a.me.id == playerId) {
                        C_22ff7b969a.me.m_6f9cbc6729(type);
                    } else {
                        C_22ff7b969a player = screenManager.gameScreen.m_149eb8d0f9(playerId);
                        if (player != null) {
                            player.m_6f9cbc6729(type);
                        }
                    }
                    break;
                }
                case -24: {
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.panel.cmdRewards.Clear();
                    int size = message.m_6d90971102();
                    for (int i = 0; i < size; i++) {
                        C_b65988218d v_bada93354d = new C_b65988218d(screenManager.panel, 80, i);
                        v_bada93354d.index = i + 1;
                        v_bada93354d.name = message.m_c8aef3f062();
                        v_bada93354d.description = message.m_c8aef3f062();
                        int count = message.m_e28209e45c();
                        for (int j = 0; j < count; j++) {
                            v_bada93354d.gifts.Add(new C_02a89de396(message));
                            v_bada93354d.items.Add(new C_3d55315b4e(screenManager.panel, 81, new int[] { i, j }));
                        }
                        screenManager.panel.cmdRewards.Add(v_bada93354d);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabReward.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case -23: {
                    screenManager.panel.gifts.Clear();
                    screenManager.panel.giftType = message.m_e28209e45c();
                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        C_502580a7bb v_91b5375404 = new C_502580a7bb(screenManager.panel, 83, i);
                        v_91b5375404.index = i + 1;
                        v_91b5375404.name = message.m_c8aef3f062();
                        v_91b5375404.description = message.m_c8aef3f062();
                        v_91b5375404.type = message.m_e28209e45c();
                        int size = message.m_e28209e45c();
                        for (int j = 0; j < size; j++) {
                            C_02a89de396 item = new C_02a89de396(message);
                            v_91b5375404.gifts.Add(item);
                            v_91b5375404.items.Add(new C_3d55315b4e(screenManager.panel, 92, new int[] { i, j }));
                        }
                        screenManager.panel.gifts.Add(v_91b5375404);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabGift.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }

                case -22: {
                    //request icon
                    int iconId = message.m_6d90971102();
                    int length = message.m_fb73652565();
                    byte[] data = new byte[length];
                    message.reader().m_9174603709(data);

                    if (data != null && data.length > 0) {
                        C_c1ab3d310e.m_0a0c2016d4("img: " + iconId);

                        if (C_26cac87e5f.instance.datas.ContainsKey(iconId)) {
                            C_26cac87e5f.instance.datas.Remove(iconId);
                        }

                        C_26cac87e5f.instance.datas.Add(iconId, data);

                        C_e4b8f6ee35.m_0fe31a47dc("iconbin_" + C_26cac87e5f.instance.versionImage + "_" + iconId, data);
                    }
                    break;
                }
                case -21: {
                    // bật tắt show cải trang
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.gameScreen.isHideMark = message.m_b6616d8b37();
                    break;
                }

                case -20: {
                    C_9ea9b939e7.m_3d629a3fde();
                    screenManager.gameScreen.isSaveMapAutoPlay = message.m_b6616d8b37();
                    break;
                }

                case -18: {
                    screenManager.gameScreen.effects.Add(new C_064f9a4162(message.m_6d90971102(), message.m_6d90971102(),
                            message.m_6d90971102(), message.m_6d90971102(), message.m_6d90971102()));
                    break;
                }

                case -17: {
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null && monster instanceof C_e0315be8d1) {
                        C_e0315be8d1 pet = (C_e0315be8d1) monster;
                        pet.m_4865bf63a5(message.m_6d90971102(), message.m_6d90971102(), message.m_e28209e45c());
                    }
                    break;
                }

                case -16: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        if (!message.m_b6616d8b37()) {
                            C_22ff7b969a.pet = null;
                            break;
                        }
                        C_22ff7b969a.pet = new C_e0315be8d1(message.m_6d90971102());
                        C_22ff7b969a.pet.id = message.m_fb73652565();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_132fe1c121 v_2389f7a65f = new C_132fe1c121();
                            v_2389f7a65f.template = C_a7d679783a.instance.itemOptionTemplates.Get(message.m_6d90971102());
                            v_2389f7a65f.param = message.m_fb73652565();
                            C_22ff7b969a.pet.options.Add(v_2389f7a65f);
                        }
                    } else if (type == 1) {
                        C_22ff7b969a.pet.itemsBody.Clear();
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.pet.itemsBody.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.pet.itemsBody.Add(item);
                            }
                        }
                    } else if (type == 2) {
                        C_22ff7b969a.pet.maxStamina = message.m_6d90971102();
                        C_22ff7b969a.pet.stamina = message.m_6d90971102();
                    } else if (type == 3) {
                        C_22ff7b969a.pet.maxHp = message.m_181ad26332();
                        C_22ff7b969a.pet.hp = message.m_181ad26332();
                        C_22ff7b969a.pet.damage = message.m_181ad26332();
                    } else if (type == 4) {
                        C_22ff7b969a.pet.exp = message.m_fb73652565();
                        C_22ff7b969a.pet.maxExp = message.m_fb73652565();
                    }
                    break;
                }

                case -15: {
                    C_d91bd453f1 monster = screenManager.gameScreen.m_7bb03ee768(message.m_fb73652565());
                    if (monster != null) {
                        monster.maxHp = message.m_181ad26332();
                        monster.hp = message.m_181ad26332();
                        if (C_22ff7b969a.pet != null && C_22ff7b969a.pet.id == monster.id) {
                            C_22ff7b969a.pet.maxHp = monster.maxHp;
                            C_22ff7b969a.pet.hp = monster.hp;
                        }
                    }
                    break;
                }

                case -14: {
                    int id = message.m_6d90971102();
                    long time = message.m_181ad26332();
                    String text = "";
                    if (time != 0) {
                        text = message.m_c8aef3f062();
                    }
                    C_ad1b886588 v_c5e314e2b3 = C_cc9dce58d5.m_6280d033a6(id);
                    if (v_c5e314e2b3 != null) {
                        if (time > 0 || time == -1) {
                            v_c5e314e2b3.setInfo(text, time);
                        } else {
                            C_cc9dce58d5.messageTimes.Remove(v_c5e314e2b3);
                        }
                    } else {
                        v_c5e314e2b3 = new C_ad1b886588(id);
                        v_c5e314e2b3.setInfo(text, time);
                        C_cc9dce58d5.messageTimes.Add(v_c5e314e2b3);
                    }
                    return;
                }

                case -13: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        screenManager.panel.intrinsics.Clear();
                        int count = message.m_e28209e45c();
                        for (int i = 0; i < count; i++) {
                            C_d6bd892865 v_38d92fc434 = new C_d6bd892865(screenManager.panel, 91, i);
                            v_38d92fc434.templateId = message.m_e28209e45c();
                            v_38d92fc434.iconId = message.m_6d90971102();
                            v_38d92fc434.name = message.m_c8aef3f062();
                            v_38d92fc434.description = message.m_c8aef3f062();
                            v_38d92fc434.param = message.m_6d90971102();
                            v_38d92fc434._object = v_38d92fc434.templateId;
                            screenManager.panel.intrinsics.Add(v_38d92fc434);
                        }
                        if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabIntrinsic.type) {
                            screenManager.panel.m_308c750bba();
                        }
                    } else if (type == 1) {
                        int templateId = message.m_e28209e45c();
                        C_2f74640b42<C_d6bd892865> intrinsics = screenManager.panel.intrinsics;
                        for (int i = 0; i < intrinsics.Count(); i++) {
                            if (intrinsics.Get(i).templateId == templateId) {
                                intrinsics.Get(i).param = message.m_6d90971102();
                                break;
                            }
                        }
                    }
                    break;
                }

                case -12: {
                    C_8060f2da14 panel = screenManager.panel;
                    int pickMeID = message.m_fb73652565();
                    if (pickMeID == -1) {
                        panel.m_3c645f0aed(33);
                        panel.m_30e852c0f7();
                    } else {
                        long endTimePickMe = message.m_181ad26332();
                        int status = message.m_e28209e45c();
                        if (status == 0 || status == 1) {
                            panel.randomsPickMe.Clear();
                            panel.winnerNamePickMe = message.m_c8aef3f062();
                            panel.winnerCoinPickMe = message.m_c8aef3f062();
                            panel.winnerCoinJoinedPickMe = message.m_c8aef3f062();
                            panel.totalPickMe = message.m_181ad26332();
                            panel.countPlayerPickMe = message.m_6d90971102();
                            panel.coinJoinPickMe = message.m_181ad26332();
                            panel.cmyPickMe = 0;
                            panel.speedPickMe = 0;
                            panel.indexPickMe = 0;
                            panel.resultPickMe = "";
                            panel.statusPickMe = status;
                        } else if (status == 2) {
                            if (panel.pickMeID != pickMeID) {
                                panel.cmyPickMe = 0;
                                panel.speedPickMe = 12;
                                panel.indexPickMe = 0;
                                panel.resultPickMe = "";
                            }
                            int size = message.m_6d90971102();
                            C_2f74640b42<String> v_ac8bec22f3 = new C_2f74640b42<>();
                            for (int i = 0; i < size; i++) {
                                v_ac8bec22f3.Add(message.m_c8aef3f062());
                            }
                            while (v_ac8bec22f3.Count() < 30) {
                                v_ac8bec22f3.Add(v_ac8bec22f3.Get(C_2851929e80.r.m_b8937570f2(v_ac8bec22f3.Count())));
                            }
                            panel.randomsPickMe = v_ac8bec22f3;
                            panel.statusPickMe = status;
                        } else if (status == 3) {
                            panel.resultPickMe = message.m_c8aef3f062();
                            if (panel.pickMeID != pickMeID || panel.statusPickMe == 0 || panel.statusPickMe == 1) {
                                panel.statusPickMe = status;
                            }
                        }
                        panel.pickMeID = pickMeID;
                        panel.endTimePickMe = endTimePickMe;
                    }
                    break;
                }

                case -10: {
                    int action = message.m_e28209e45c();
                    if (action == 0) {
                        screenManager.panel.requireLucky = message.m_c8aef3f062();
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabLucky.type);
                        screenManager.panel.m_30e852c0f7();
                    } else if (action == 1) {
                        screenManager.panel.itemsLucky.Clear();
                        C_2f74640b42<C_02a89de396> items = new C_2f74640b42<>();
                        int size = message.m_e28209e45c();
                        for (int i = 0; i < size; i++) {
                            items.Add(new C_02a89de396(message));
                        }
                        if (screenManager.panel.indexLucky == -1) {
                            screenManager.panel.indexLucky = C_2851929e80.r.m_b8937570f2(9);
                        }
                        if (screenManager.panel.indexLucky != 0) {
                            C_02a89de396 item = items.Get(screenManager.panel.indexLucky);
                            items.Insert(screenManager.panel.indexLucky, items.Get(0));
                            items.Insert(0, item);
                        }
                        screenManager.panel.itemsLucky.AddRange(items);
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabLucky.type);
                        screenManager.panel.m_30e852c0f7();
                    }
                    break;
                }

                default:
                    C_c1ab3d310e.m_0a0c2016d4("Recived Msg: " + message.command);
                    break;
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public void m_72d183a05b(C_1ebf745150 message) {
        try {
            byte v_418c32a575 = message.m_e28209e45c();
            switch (v_418c32a575) {
                case 0: {
                    screenManager.gameScreen.TimeEndRemaining = C_2851929e80.m_2f44611abc();
                    screenManager.gameScreen.TimeRemaining = 0;
                    C_22ff7b969a.isLogin = true;
                    Map.mapTemplates.Clear();
                    C_22ff7b969a.me.id = message.m_fb73652565();
                    C_22ff7b969a.me.name = message.m_c8aef3f062();
                    C_22ff7b969a.me.gender = message.m_e28209e45c();
                    C_22ff7b969a.me.power = message.m_181ad26332();
                    C_22ff7b969a.me.potential = message.m_181ad26332();
                    C_22ff7b969a.me.level = message.m_6d90971102();
                    C_22ff7b969a.me.pointSkill = message.m_6d90971102();
                    C_22ff7b969a.me.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    C_22ff7b969a.me.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    C_22ff7b969a.me.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                    C_22ff7b969a.me.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                    C_22ff7b969a.me.medal = message.m_6d90971102();
                    if (serverVersion >= 91) {
                        C_22ff7b969a.me.aura = message.m_6d90971102();
                    }
                    // Player.getWidth(Player.me);
                    // Player.getHeight(Player.me);
                    C_22ff7b969a.me.baseDamage = message.m_fb73652565();
                    C_22ff7b969a.me.baseHp = message.m_fb73652565();
                    C_22ff7b969a.me.baseMp = message.m_fb73652565();
                    C_22ff7b969a.me.baseConstitution = message.m_fb73652565();
                    C_22ff7b969a.me.potentialUpDamage = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpHp = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpMp = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpConstitution = message.m_181ad26332();
                    C_22ff7b969a.me.maxHp = message.m_181ad26332();
                    C_22ff7b969a.me.maxMp = message.m_181ad26332();
                    screenManager.gameScreen.hp = C_22ff7b969a.me.hp = message.m_181ad26332();
                    screenManager.gameScreen.mp = C_22ff7b969a.me.mp = message.m_181ad26332();
                    C_22ff7b969a.me.speed = message.m_e28209e45c();
                    C_22ff7b969a.me.pointPk = message.m_e28209e45c();
                    C_22ff7b969a.me.pointActivity = message.m_6d90971102();
                    C_22ff7b969a.me.countBarrack = message.m_e28209e45c();
                    C_22ff7b969a.me.dodge = message.m_c8aef3f062();
                    C_22ff7b969a.me.critical = message.m_c8aef3f062();
                    C_22ff7b969a.me.reduceDamage = message.m_c8aef3f062();
                    C_22ff7b969a.me.bloodsucking = message.m_c8aef3f062();
                    C_22ff7b969a.me.manaSucking = message.m_c8aef3f062();
                    C_22ff7b969a.me.strikeBack = message.m_c8aef3f062();
                    C_22ff7b969a.me.maxDamage = message.m_181ad26332();
                    C_22ff7b969a.me.coin = message.m_181ad26332();
                    C_22ff7b969a.me.coinLock = message.m_181ad26332();
                    C_22ff7b969a.me.diamond = message.m_fb73652565();
                    C_22ff7b969a.me.ruby = message.m_fb73652565();
                    C_22ff7b969a.me.spaceship = message.m_e28209e45c();
                    C_22ff7b969a.me.skills = new C_2f74640b42<>();
                    int v_9b240dfab3 = message.m_e28209e45c();
                    for (int i = 0; i < v_9b240dfab3; i++) {
                        C_846732284d skill = new C_846732284d();
                        skill.template = new C_a4839aedbf();
                        skill.template.id = message.m_e28209e45c();
                        int num = message.m_e28209e45c();
                        for (int j = 0; j < num; j++) {
                            skill.template.name.Add(message.m_c8aef3f062());
                        }
                        num = message.m_e28209e45c();
                        for (int j = 0; j < num; j++) {
                            skill.template.description.Add(message.m_c8aef3f062());
                        }
                        skill.template.type = message.m_e28209e45c();
                        skill.template.isProactive = message.m_b6616d8b37();
                        skill.template.iconId = new int[message.m_e28209e45c()];
                        for (int j = 0; j < skill.template.iconId.length; j++) {
                            skill.template.iconId[j] = message.m_6d90971102();
                        }
                        skill.template.dx = new int[message.m_e28209e45c()][];
                        for (int j = 0; j < skill.template.dx.length; j++) {
                            skill.template.dx[j] = new int[message.m_e28209e45c()];
                            for (int k = 0; k < skill.template.dx[j].length; k++) {
                                skill.template.dx[j][k] = message.m_6d90971102();
                            }
                        }
                        skill.template.dy = new int[message.m_e28209e45c()][];
                        for (int j = 0; j < skill.template.dy.length; j++) {
                            skill.template.dy[j] = new int[message.m_e28209e45c()];
                            for (int k = 0; k < skill.template.dy[j].length; k++) {
                                skill.template.dy[j][k] = message.m_6d90971102();
                            }
                        }
                        skill.template.levelRequire = message.m_6d90971102();
                        skill.template.maxLevel = message.m_e28209e45c();
                        skill.template.maxUpgrade = message.m_e28209e45c();
                        skill.template.pointUpgrade = new int[message.m_e28209e45c()];
                        for (int j = 0; j < skill.template.pointUpgrade.length; j++) {
                            skill.template.pointUpgrade[j] = message.m_fb73652565();
                        }
                        skill.template.coolDown = new int[message.m_e28209e45c()][];
                        for (int j = 0; j < skill.template.coolDown.length; j++) {
                            skill.template.coolDown[j] = new int[message.m_e28209e45c()];
                            for (int k = 0; k < skill.template.coolDown[j].length; k++) {
                                skill.template.coolDown[j][k] = message.m_fb73652565();
                            }
                        }
                        skill.template.typeMana = message.m_e28209e45c();
                        skill.template.manaUse = new int[message.m_e28209e45c()][];
                        for (int j = 0; j < skill.template.manaUse.length; j++) {
                            skill.template.manaUse[j] = new int[message.m_e28209e45c()];
                            for (int k = 0; k < skill.template.manaUse[j].length; k++) {
                                skill.template.manaUse[j][k] = message.m_fb73652565();
                            }
                        }
                        num = message.m_e28209e45c();
                        long v_6181859ae6 = C_2851929e80.m_2f44611abc();
                        for (int j = 0; j < num; j++) {
                            C_8fbad7c943 v_2389f7a65f = new C_8fbad7c943();
                            v_2389f7a65f.template = new C_17f62f81cc();
                            v_2389f7a65f.template.id = message.m_e28209e45c();
                            v_2389f7a65f.template.name = message.m_c8aef3f062();
                            int v_678c38a87b = message.m_e28209e45c();
                            for (int k = 0; k < v_678c38a87b; k++) {
                                v_2389f7a65f.paramNormal.Add(message.m_6d90971102());
                            }
                            v_678c38a87b = message.m_e28209e45c();
                            for (int k = 0; k < v_678c38a87b; k++) {
                                v_2389f7a65f.paramUpgrade.Add(message.m_6d90971102());
                            }
                            skill.template.options.Add(v_2389f7a65f);
                        }
                        skill.level = message.m_e28209e45c();
                        skill.upgrade = message.m_e28209e45c();
                        skill.point = message.m_fb73652565();
                        skill.coolDownReduction = message.m_e28209e45c();
                        if (skill.level > 0 && skill.template.isProactive) {
                            skill.timeCanUse = message.m_181ad26332();
                        }
                        int v_d969e67f21 = message.m_e28209e45c();
                        double total = 0;
                        for (int j = 0; j < v_d969e67f21; j++) {
                            double v_4fe24a4341 = Double.parseDouble(message.m_c8aef3f062());
                            skill.paints.Add(v_4fe24a4341 - total, message.m_6d90971102());
                            total = v_4fe24a4341;
                        }
                        C_22ff7b969a.me.skills.Add(skill);
                    }

                    int v_1cada350f0 = message.m_e28209e45c();
                    for (int i = 0; i < v_1cada350f0; i++) {
                        int id = message.m_e28209e45c();
                        if (id != -1) {
                            screenManager.gameScreen.keySkills[i].skill = C_22ff7b969a.me.m_bb2b5283d8(id);
                        } else {
                            screenManager.gameScreen.keySkills[i].skill = null;
                        }
                    }
                    if (v_1cada350f0 < screenManager.gameScreen.keySkills.length) {
                        for (int i = v_1cada350f0; i < screenManager.gameScreen.keySkills.length; i++) {
                            screenManager.gameScreen.keySkills[i].skill = null;
                        }
                    }
                    C_22ff7b969a.me.mySkill = C_22ff7b969a.me.m_bb2b5283d8(message.m_e28209e45c());
                    screenManager.gameScreen.isCanAutoPlay = false;
                    int v_e453b42a1f = message.m_e28209e45c();
                    for (int i = 0; i < v_e453b42a1f; i++) {
                        C_e27ef2caa5 v_bc87dcedc7 = new C_e27ef2caa5(C_22ff7b969a.me, message.m_6d90971102(), message.m_181ad26332());
                        if (v_bc87dcedc7.template.id == 14) {
                            screenManager.gameScreen.isCanAutoPlay = true;
                        }
                        C_22ff7b969a.me.effects.Add(v_bc87dcedc7);
                    }
                    C_d52334bc0e.instance.gameScreen.isLockAction = false;
                    C_d52334bc0e.instance.gameScreen.isHideMark = false;
                    // SkillManager.instance.CreateImage();
                    C_22ff7b969a.isLogin = false;
                    break;
                }
                case 1: {
                    long v_ad09eecddf = message.m_181ad26332();
                    C_22ff7b969a.me.power += v_ad09eecddf;
                    C_22ff7b969a.me.potential += v_ad09eecddf;
                    screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_green, "+" + C_2851929e80.m_bd1197958c(v_ad09eecddf),
                            C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h, 0, -2);
                    break;
                }
                case 2: {
                    C_22ff7b969a.me.hp = message.m_181ad26332();
                    C_22ff7b969a.me.mp = message.m_181ad26332();
                    break;
                }
                case 3: {
                    C_22ff7b969a.me.isCharge = false;
                    break;
                }
                case 4: {
                    C_27c1b12de6 task = new C_27c1b12de6();
                    task.id = message.m_e28209e45c();
                    task.name = message.m_c8aef3f062();
                    task.index = message.m_e28209e45c();
                    task.param = message.m_fb73652565();

                    int v_6e1e4ea2e3 = message.m_e28209e45c();

                    for (int i = 0; i < v_6e1e4ea2e3; i++) {
                        C_777a6df75a v_db84bb8d46 = new C_777a6df75a();
                        v_db84bb8d46.name = message.m_c8aef3f062();
                        v_db84bb8d46.param = message.m_fb73652565();
                        v_db84bb8d46.mapId = message.m_6d90971102();
                        v_db84bb8d46.npcId = message.m_e28209e45c();
                        v_db84bb8d46.type = message.m_e28209e45c();
                        v_db84bb8d46.description = message.m_c8aef3f062();
                        task.subTasks.Add(v_db84bb8d46);
                    }

                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        task.items.Add(new C_02a89de396(message));
                    }
                    C_22ff7b969a.me.task = task;
                    screenManager.gameScreen.completeTask();
                    break;
                }
                case 5: {
                    C_22ff7b969a.me.task.param = 0;
                    C_22ff7b969a.me.task.index++;
                    screenManager.gameScreen.completeTask();
                    break;
                }
                case 6: {
                    C_22ff7b969a.me.task.param++;
                    break;
                }
                case 7:
                    C_22ff7b969a.me.potential = message.m_181ad26332();
                    int v_8b1288b7d6 = message.m_e28209e45c();
                    if (v_8b1288b7d6 == 0) {
                        C_22ff7b969a.me.baseDamage = message.m_fb73652565();
                        C_22ff7b969a.me.potentialUpDamage = message.m_181ad26332();
                    }
                    if (v_8b1288b7d6 == 1) {
                        C_22ff7b969a.me.baseHp = message.m_fb73652565();
                        C_22ff7b969a.me.potentialUpHp = message.m_181ad26332();
                    }
                    if (v_8b1288b7d6 == 2) {
                        C_22ff7b969a.me.baseMp = message.m_fb73652565();
                        C_22ff7b969a.me.potentialUpMp = message.m_181ad26332();
                    }
                    if (v_8b1288b7d6 == 3) {
                        C_22ff7b969a.me.baseConstitution = message.m_fb73652565();
                        C_22ff7b969a.me.potentialUpConstitution = message.m_181ad26332();
                    }
                    if (screenManager.panel.isShow && screenManager.panel.type == 1
                            && screenManager.panel.tabInfo.isShow) {
                        screenManager.panel.m_c64e84f2a6(C_22ff7b969a.me, v_8b1288b7d6);
                    }
                    break;
                case 8: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.pointSkill = message.m_6d90971102();
                        C_846732284d skill = C_22ff7b969a.me.m_bb2b5283d8(message.m_e28209e45c());
                        if (skill != null) {
                            skill.level = message.m_e28209e45c();
                            if (screenManager.panel.isShow && screenManager.panel.type == 1
                                    && screenManager.panel.tabInfo.isShow) {
                                screenManager.panel.m_82ed7e1636(skill);
                            }
                        }
                    } else if (type == 1) {
                        C_22ff7b969a.me.pointSkill = message.m_6d90971102();
                    } else if (type == 2) {
                        C_846732284d skill = C_22ff7b969a.me.m_bb2b5283d8(message.m_e28209e45c());
                        if (skill != null) {
                            skill.point = message.m_fb73652565();
                        }
                    } else if (type == 3) {
                        C_846732284d skill = C_22ff7b969a.me.m_bb2b5283d8(message.m_e28209e45c());
                        if (skill != null) {
                            skill.upgrade = message.m_e28209e45c();
                            skill.point = message.m_fb73652565();
                        }
                    }
                    break;
                }
                case 9:
                    C_22ff7b969a.me.level++;
                    C_22ff7b969a.me.pointSkill++;
                    screenManager.gameScreen.levelup();
                    break;
                case 10: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.itemsBody.Clear();
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.me.itemsBody.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.me.itemsBody.Add(item);
                            }
                        }
                    } else if (type == 1) {
                        int index = message.m_e28209e45c();
                        int v_b8ccf9235a = message.m_6d90971102();
                        if (v_b8ccf9235a == -1) {
                            C_22ff7b969a.me.itemsBody.Insert(index, null);
                        } else {
                            C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                            item.indexUI = index;
                            C_22ff7b969a.me.itemsBody.Insert(index, item);
                        }
                    }
                    break;
                }

                case 11: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.itemsBag.Clear();
                        int v_8fc4a97bc8 = message.m_e28209e45c();
                        for (int i = 0; i < v_8fc4a97bc8; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.me.itemsBag.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.me.itemsBag.Add(item);
                            }
                        }
                    } else if (type == 1) {
                        int index = message.m_e28209e45c();
                        int v_b8ccf9235a = message.m_6d90971102();
                        if (v_b8ccf9235a == -1) {
                            C_22ff7b969a.me.itemsBag.Insert(index, null);
                        } else {
                            C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                            item.indexUI = index;
                            C_22ff7b969a.me.itemsBag.Insert(index, item);
                        }
                    } else if (type == 2) {
                        int index = message.m_e28209e45c();
                        C_22ff7b969a.me.itemsBag.Get(index).quantity = message.m_fb73652565();
                    }
                    break;
                }

                case 12: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.itemsBox.Clear();
                        int v_0f5729d703 = message.m_e28209e45c();
                        for (int i = 0; i < v_0f5729d703; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.me.itemsBox.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.me.itemsBox.Add(item);
                            }
                        }
                    }
                    break;
                }

                case 13: {
                    int v_32b3941dfd = message.m_6d90971102();
                    for (int i = 0; i < C_22ff7b969a.me.effects.Count(); i++) {
                        C_92db69fc0e v_bc87dcedc7 = C_22ff7b969a.me.effects.Get(i);
                        if (v_bc87dcedc7 instanceof C_e27ef2caa5) {
                            C_e27ef2caa5 v_7c77e707b2 = (C_e27ef2caa5) v_bc87dcedc7;
                            if (v_7c77e707b2.template.id == v_32b3941dfd) {
                                C_22ff7b969a.me.effects.RemoveAt(i);
                                break;
                            }
                        }
                    }
                    break;
                }

                case 14: {
                    int v_d0a12cddc1 = message.m_e28209e45c();
                    screenManager.gameScreen.keySkills[message.m_e28209e45c()].skill = C_22ff7b969a.me
                            .m_bb2b5283d8(v_d0a12cddc1);
                    break;
                }
                case 15: {
                    C_22ff7b969a.me.head = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    C_22ff7b969a.me.body = C_9f822788a5.instance.m_d656b5e21b(message.m_6d90971102());
                    C_22ff7b969a.me.mount = C_9f822788a5.instance.m_12aada5a3c(message.m_6d90971102());
                    C_22ff7b969a.me.bag = C_9f822788a5.instance.m_73ba615b88(message.m_6d90971102());
                    C_22ff7b969a.me.medal = message.m_6d90971102();
                    C_22ff7b969a.me.aura = message.m_6d90971102();
                    C_22ff7b969a.me.m_66c9efde35();
                    break;
                }
                case 16: {
                    C_22ff7b969a.me.x = message.m_6d90971102();
                    C_22ff7b969a.me.y = message.m_6d90971102();
                    C_22ff7b969a.isChangingMap = false;
                    C_22ff7b969a.isLockKey = false;
                    C_9ea9b939e7.m_3d629a3fde();
                    break;
                }
                case 17: {
                    C_22ff7b969a.me.itemsBag.Get(message.m_e28209e45c()).quantity = message.m_fb73652565();
                    break;
                }
                case 18: {
                    int index = message.m_e28209e45c();
                    int v_b8ccf9235a = message.m_6d90971102();
                    if (v_b8ccf9235a == -1) {
                        C_22ff7b969a.me.itemsBag.Insert(index, null);
                    } else {
                        C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                        item.indexUI = index;
                        C_22ff7b969a.me.itemsBag.Insert(index, item);
                    }
                    break;
                }
                case 19: {
                    C_22ff7b969a.me.itemsBox.Get(message.m_e28209e45c()).quantity = message.m_fb73652565();
                    break;
                }
                case 20: {
                    int index = message.m_e28209e45c();
                    int v_b8ccf9235a = message.m_6d90971102();
                    if (v_b8ccf9235a == -1) {
                        C_22ff7b969a.me.itemsBox.Insert(index, null);
                    } else {
                        C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                        item.indexUI = index;
                        C_22ff7b969a.me.itemsBox.Insert(index, item);
                    }
                    break;
                }
                case 21: {
                    int index = message.m_e28209e45c();
                    int v_b8ccf9235a = message.m_6d90971102();
                    if (v_b8ccf9235a == -1) {
                        C_22ff7b969a.me.itemsBody.Insert(index, null);
                    } else {
                        C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                        item.indexUI = index;
                        C_22ff7b969a.me.itemsBody.Insert(index, item);
                    }
                    break;
                }
                case 22: {
                    C_22ff7b969a.me.maxHp = message.m_181ad26332();
                    C_22ff7b969a.me.maxMp = message.m_181ad26332();
                    C_22ff7b969a.me.hp = message.m_181ad26332();
                    C_22ff7b969a.me.mp = message.m_181ad26332();
                    C_22ff7b969a.me.speed = message.m_e28209e45c();
                    C_22ff7b969a.me.dodge = message.m_c8aef3f062();
                    C_22ff7b969a.me.critical = message.m_c8aef3f062();
                    C_22ff7b969a.me.reduceDamage = message.m_c8aef3f062();
                    C_22ff7b969a.me.bloodsucking = message.m_c8aef3f062();
                    C_22ff7b969a.me.manaSucking = message.m_c8aef3f062();
                    C_22ff7b969a.me.strikeBack = message.m_c8aef3f062();
                    C_22ff7b969a.me.maxDamage = message.m_181ad26332();
                    break;
                }
                case 23: {
                    C_22ff7b969a.me.maxDamage = message.m_181ad26332();
                    break;
                }
                case 24: {
                    C_22ff7b969a.me.coin = message.m_181ad26332();
                    break;
                }
                case 25: {
                    C_22ff7b969a.me.diamond = message.m_fb73652565();
                    break;
                }
                case 26: {
                    int v_8a44fbef0f = message.m_e28209e45c();
                    int v_6339789408 = message.m_e28209e45c();
                    C_22ff7b969a.me.itemsBag.Insert(v_6339789408, C_22ff7b969a.me.itemsBag.Get(v_8a44fbef0f).m_8c9765c718());
                    C_22ff7b969a.me.itemsBag.Insert(v_6339789408, null);
                    C_22ff7b969a.me.itemsBag.Get(v_6339789408).indexUI = v_6339789408;
                    break;
                }
                case 27: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        screenManager.panel.friends.Clear();
                        int v_67e3853d9d = message.m_e28209e45c();
                        for (int i = 0; i < v_67e3853d9d; i++) {
                            C_1bb6fca641 v_ad9ec90c3a = new C_1bb6fca641(screenManager.panel, 33, i);
                            v_ad9ec90c3a.player = new C_22ff7b969a();
                            v_ad9ec90c3a.player.id = message.m_fb73652565();
                            v_ad9ec90c3a.player.name = message.m_c8aef3f062();
                            v_ad9ec90c3a.player.gender = message.m_e28209e45c();
                            v_ad9ec90c3a.player.power = message.m_181ad26332();
                            v_ad9ec90c3a.isOnline = message.m_b6616d8b37();
                            screenManager.panel.friends.Add(v_ad9ec90c3a);
                        }
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabFriend.type);
                        screenManager.panel.m_30e852c0f7();
                    } else if (type == 2) {
                        int playerId = message.m_fb73652565();
                        for (int i = 0; i < screenManager.panel.friends.Count(); i++) {
                            if (screenManager.panel.friends.Get(i).player.id == playerId) {
                                screenManager.panel.friends.RemoveAt(i);
                                break;
                            }
                        }
                        for (int i = 0; i < screenManager.panel.friends.Count(); i++) {
                            screenManager.panel.friends.Get(i)._object = i;
                        }
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabFriend.type);
                        screenManager.panel.m_30e852c0f7();
                    }
                    break;
                }
                case 28: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        screenManager.panel.enemys.Clear();
                        int v_e8aabc260f = message.m_e28209e45c();
                        for (int i = 0; i < v_e8aabc260f; i++) {
                            C_1bb6fca641 v_349a8a5fa9 = new C_1bb6fca641(screenManager.panel, 34, i);
                            v_349a8a5fa9.player = new C_22ff7b969a();
                            v_349a8a5fa9.player.id = message.m_fb73652565();
                            v_349a8a5fa9.player.name = message.m_c8aef3f062();
                            v_349a8a5fa9.player.gender = message.m_e28209e45c();
                            v_349a8a5fa9.player.power = message.m_181ad26332();
                            v_349a8a5fa9.isOnline = message.m_b6616d8b37();
                            screenManager.panel.enemys.Add(v_349a8a5fa9);
                        }
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabEnemy.type);
                        screenManager.panel.m_30e852c0f7();
                    } else if (type == 2) {
                        int playerId = message.m_fb73652565();
                        for (int i = 0; i < screenManager.panel.enemys.Count(); i++) {
                            if (screenManager.panel.enemys.Get(i).player.id == playerId) {
                                screenManager.panel.enemys.RemoveAt(i);
                                break;
                            }
                        }
                        for (int i = 0; i < screenManager.panel.enemys.Count(); i++) {
                            screenManager.panel.enemys.Get(i)._object = i;
                        }
                        screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabEnemy.type);
                        screenManager.panel.m_30e852c0f7();
                    }
                    break;
                }
                case 29: {
                    C_22ff7b969a.me.effects.Add(new C_e27ef2caa5(C_22ff7b969a.me, message.m_6d90971102(), message.m_181ad26332()));
                    break;
                }
                case 30: {
                    C_22ff7b969a.me.m_f59e6c5f7d();
                    C_22ff7b969a.isLockKey = false;
                    C_22ff7b969a.me.isLockMove = false;
                    C_22ff7b969a.me.isDie = false;
                    C_22ff7b969a.me.diamond--;
                    break;
                }
                case 31: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.team = new C_cd30cff525();
                        C_22ff7b969a.me.team.status = message.m_e28209e45c();
                        int v_96171c8ffe = message.m_e28209e45c();
                        for (int i = 0; i < v_96171c8ffe; i++) {
                            C_8e13f130e8 v_f0b724c465 = new C_8e13f130e8(screenManager.panel, 45, i);
                            v_f0b724c465.player = new C_22ff7b969a();
                            v_f0b724c465.player.id = message.m_fb73652565();
                            v_f0b724c465.player.name = message.m_c8aef3f062();
                            v_f0b724c465.player.power = message.m_181ad26332();
                            v_f0b724c465.player.gender = message.m_e28209e45c();
                            v_f0b724c465.description = message.m_c8aef3f062();
                            C_22ff7b969a.me.team.members.Add(v_f0b724c465);
                        }
                    } else if (type == 1) {
                        if (C_22ff7b969a.me.team != null) {
                            C_8e13f130e8 v_f0b724c465 = new C_8e13f130e8(screenManager.panel, 45,
                                    C_22ff7b969a.me.team.members.Count());
                            v_f0b724c465.player = new C_22ff7b969a();
                            v_f0b724c465.player.id = message.m_fb73652565();
                            v_f0b724c465.player.name = message.m_c8aef3f062();
                            v_f0b724c465.player.power = message.m_181ad26332();
                            v_f0b724c465.player.gender = message.m_e28209e45c();
                            v_f0b724c465.description = message.m_c8aef3f062();
                            C_22ff7b969a.me.team.members.Add(v_f0b724c465);
                        }
                    } else if (type == 2) {
                        int playerId = message.m_fb73652565();
                        if (C_22ff7b969a.me.id == playerId) {
                            C_22ff7b969a.me.team = null;
                        } else if (C_22ff7b969a.me.team != null) {
                            for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
                                if (C_22ff7b969a.me.team.members.Get(i).player.id == playerId) {
                                    C_22ff7b969a.me.team.members.RemoveAt(i);
                                    break;
                                }
                            }
                        }
                    } else if (type == 3) {
                        if (C_22ff7b969a.me.team != null) {
                            C_22ff7b969a.me.team.status = message.m_e28209e45c();
                            C_b5511762f1.addInfo("Tổ đội đã được đổi sang trạng thái: " + C_22ff7b969a.me.team.m_60908d21fe(), 1);
                        }
                    } else if (type == 6) {
                        screenManager.panel.teams.Clear();
                        int v_f158e8df31 = message.m_e28209e45c();
                        for (int i = 0; i < v_f158e8df31; i++) {
                            C_84b510341e team = new C_84b510341e(screenManager.panel, 41, i);
                            team.teamId = message.m_fb73652565();
                            team.player = new C_22ff7b969a();
                            team.player.id = message.m_fb73652565();
                            team.player.name = message.m_c8aef3f062();
                            team.player.gender = message.m_e28209e45c();
                            team.player.power = message.m_181ad26332();
                            team.name = "Tổ đội " + team.player.name;
                            team.isOnline = message.m_b6616d8b37();
                            team.description = "Thành viên: " + message.m_e28209e45c() + "/6";
                            screenManager.panel.teams.Add(team);
                        }
                    }
                    if (screenManager.panel.isShow && screenManager.panel.type == C_6dfb2aae24.tabTeam.type) {
                        screenManager.panel.m_b81f7dcce1();
                    }
                    break;
                }
                case 32: {
                    C_22ff7b969a.me.typePk = message.m_e28209e45c();
                    break;
                }
                case 33: {
                    C_22ff7b969a.me.typeFlag = message.m_e28209e45c();
                    break;
                }
                case 34: {
                    C_22ff7b969a.me.pointPk = message.m_e28209e45c();
                    break;
                }
                case 35: {
                    screenManager.panel.mapsSpaceship.Clear();
                    int v_13c52ffbbe = message.m_e28209e45c();
                    for (int i = 0; i < v_13c52ffbbe; i++) {
                        C_9c70538480 v_9a3c764f02 = new C_9c70538480(screenManager.panel, 39, i);
                        v_9a3c764f02.index = i;
                        v_9a3c764f02.name = message.m_c8aef3f062();
                        v_9a3c764f02.info = message.m_c8aef3f062();
                        screenManager.panel.mapsSpaceship.Add(v_9a3c764f02);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabMapSpaceship.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case 36: {
                    screenManager.gameScreen.isCanAutoPlay = message.m_b6616d8b37();
                    C_b5511762f1.addInfo(
                            "Đã " + (screenManager.gameScreen.isCanAutoPlay ? "bật" : "tắt") + " Tự động luyện tập", 1);
                    break;
                }
                case 37: {
                    int type = message.m_e28209e45c();
                    if (type == -1) {
                        screenManager.panel.Close();
                    } else {
                        try {
                            if (type == 2) {
                                C_6dfb2aae24.tabUpgrade.name = message.m_c8aef3f062();
                                screenManager.panel.cmdUpgrade.caption = message.m_c8aef3f062();
                                screenManager.panel.typeUpgrade = message.m_e28209e45c();
                                screenManager.panel.infosUpgrade.Clear();
                                int size = message.m_e28209e45c();
                                for (int i = 0; i < size; i++) {
                                    screenManager.panel.infosUpgrade.Add(message.m_c8aef3f062());
                                }
                            }
                        } catch (Exception ex) {
                            C_c1ab3d310e.m_0a0c2016d4(ex);
                        }
                        screenManager.panel.m_3c645f0aed(type);
                        screenManager.panel.m_30e852c0f7();
                    }
                    break;
                }
                case 38: {
                    int v_8a44fbef0f = message.m_e28209e45c();
                    int v_6339789408 = message.m_e28209e45c();
                    C_22ff7b969a.me.itemsBox.Insert(v_6339789408, C_22ff7b969a.me.itemsBox.Get(v_8a44fbef0f).m_8c9765c718());
                    C_22ff7b969a.me.itemsBox.Insert(v_8a44fbef0f, null);
                    C_22ff7b969a.me.itemsBox.Get(v_6339789408).indexUI = v_6339789408;
                    break;
                }
                case 39: {
                    C_22ff7b969a.me.potential = message.m_181ad26332();
                    C_22ff7b969a.me.baseDamage = message.m_fb73652565();
                    C_22ff7b969a.me.baseHp = message.m_fb73652565();
                    C_22ff7b969a.me.baseMp = message.m_fb73652565();
                    C_22ff7b969a.me.baseConstitution = message.m_fb73652565();
                    C_22ff7b969a.me.potentialUpDamage = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpHp = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpMp = message.m_181ad26332();
                    C_22ff7b969a.me.potentialUpConstitution = message.m_181ad26332();
                    C_b5511762f1.addInfo("Điểm tiềm năng đã được đặt lại.", 1);
                    break;
                }

                case 40: {
                    C_22ff7b969a.me.pointSkill = message.m_6d90971102();
                    for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                        C_22ff7b969a.me.skills.Get(i).level = 0;
                    }
                    C_22ff7b969a.me.skills.Get(0).level = 1;
                    C_b5511762f1.addInfo("Điểm kỹ năng đã được đặt lại.", 1);
                    break;
                }
                case 41: {
                    long hp = message.m_181ad26332();
                    long mp = message.m_181ad26332();
                    int dy = -10;
                    if (hp > 0) {
                        dy -= 10;
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red, "+" + C_2851929e80.m_bd1197958c(hp),
                                C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h + dy, 0, -2);
                    }
                    if (mp > 0) {
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_blue, "+" + C_2851929e80.m_bd1197958c(mp),
                                C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h + dy, 0, -2);
                    }
                    break;
                }
                case 42: {
                    for (int i = 0; i < 8; i++) {
                        C_22ff7b969a.me.itemsBag.Add(null);
                    }
                    screenManager.panel.Close();
                    break;
                }
                case 43: {
                    for (int i = 0; i < 8; i++) {
                        C_22ff7b969a.me.itemsBox.Add(null);
                    }
                    screenManager.panel.Close();
                    break;
                }
                case 44: {
                    if (C_22ff7b969a.me.taskDaily != null) {
                        C_22ff7b969a.me.taskDaily.param = message.m_fb73652565();
                    }
                    break;
                }
                case 45: {
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.taskDaily = null;
                    } else {
                        C_22ff7b969a.me.taskDaily = new C_0e8d36bfee();
                        C_22ff7b969a.me.taskDaily.name = message.m_c8aef3f062();
                        C_22ff7b969a.me.taskDaily.description = message.m_c8aef3f062();
                        C_22ff7b969a.me.taskDaily.maxParam = message.m_fb73652565();
                        C_22ff7b969a.me.taskDaily.param = message.m_fb73652565();
                    }
                    break;
                }
                case 46: {
                    screenManager.panel.achievements.Clear();
                    int count = message.m_e28209e45c();
                    for (int i = 0; i < count; i++) {
                        C_ab6d298874 v_9709eef22f = new C_ab6d298874(screenManager.panel, 40, i);
                        v_9709eef22f.index = i + 1;
                        v_9709eef22f.name = message.m_c8aef3f062();
                        v_9709eef22f.description = message.m_c8aef3f062();
                        v_9709eef22f.ruby = message.m_fb73652565();
                        v_9709eef22f.maxParam = message.m_fb73652565();
                        v_9709eef22f.param = message.m_fb73652565();
                        v_9709eef22f.isReceive = message.m_b6616d8b37();
                        screenManager.panel.achievements.Add(v_9709eef22f);
                    }
                    screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabAchievement.type);
                    screenManager.panel.m_30e852c0f7();
                    break;
                }
                case 47: {
                    C_22ff7b969a.me.pointActivity = message.m_6d90971102();
                    break;
                }
                case 48: {
                    C_22ff7b969a.me.countBarrack = message.m_e28209e45c();
                    break;
                }
                case 49: {
                    screenManager.panel.pointShop = message.m_fb73652565();
                    break;
                }
                case 50: {
                    for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                        C_846732284d skill = C_22ff7b969a.me.skills.Get(i);
                        if (skill.level > 0) {
                            skill.timeCanUse = 0;
                        }
                    }
                    break;
                }
                case 51: {
                    long v_241b32bb0a = C_22ff7b969a.me.hp;
                    C_22ff7b969a.me.hp = message.m_181ad26332();
                    if (C_22ff7b969a.me.hp > v_241b32bb0a) {
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red,
                                "+" + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.hp - v_241b32bb0a), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h, 0,
                                -2);
                    } else if (C_22ff7b969a.me.hp < v_241b32bb0a) {
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red,
                                "-" + C_2851929e80.m_bd1197958c(v_241b32bb0a - C_22ff7b969a.me.hp), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h, 0,
                                -2);
                    }
                    break;
                }
                case 52: {
                    long v_3145c503f6 = C_22ff7b969a.me.mp;
                    C_22ff7b969a.me.mp = message.m_181ad26332();

                    if (C_22ff7b969a.me.mp > v_3145c503f6) {
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_blue,
                                "+" + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.mp - v_3145c503f6), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h, 0,
                                -2);
                    } else if (C_22ff7b969a.me.mp < v_3145c503f6) {
                        screenManager.gameScreen.m_e00d336030(C_7cc051e905.text_fly_blue,
                                "-" + C_2851929e80.m_bd1197958c(v_3145c503f6 - C_22ff7b969a.me.mp), C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h, 0,
                                -2);
                    }
                    break;
                }

                case 53: {
                    int v_32b3941dfd = message.m_6d90971102();
                    for (int i = 0; i < C_22ff7b969a.me.effects.Count(); i++) {
                        C_92db69fc0e v_bc87dcedc7 = C_22ff7b969a.me.effects.Get(i);
                        if (v_bc87dcedc7 instanceof C_e27ef2caa5) {
                            C_e27ef2caa5 v_7c77e707b2 = (C_e27ef2caa5) v_bc87dcedc7;
                            if (v_7c77e707b2.template.id == v_32b3941dfd) {
                                v_7c77e707b2.time = message.m_181ad26332();
                                v_7c77e707b2.endTime = C_2851929e80.m_2f44611abc() + v_7c77e707b2.time;
                                break;
                            }
                        }
                    }
                    break;
                }

                case 54: {
                    int size = message.m_e28209e45c();
                    screenManager.panel.isLightBag = new boolean[size];
                    for (int i = 0; i < size; i++) {
                        screenManager.panel.isLightBag[i] = message.m_b6616d8b37();
                    }
                    break;
                }

                case 55: {
                    if (C_22ff7b969a.me.skills != null) {
                        int coolDownReduction = message.m_e28209e45c();
                        for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                            C_22ff7b969a.me.skills.Get(i).coolDownReduction = coolDownReduction;
                        }
                    }
                    break;
                }

                case 56: {
                    int v_d0a12cddc1 = message.m_e28209e45c();
                    int coolDownReduction = message.m_e28209e45c();
                    for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                        if (C_22ff7b969a.me.skills.Get(i).template.id == v_d0a12cddc1) {
                            C_22ff7b969a.me.skills.Get(i).coolDownReduction = coolDownReduction;
                        }
                    }
                    break;
                }

                case 57: {
                    int v_d0a12cddc1 = message.m_e28209e45c();
                    long time = message.m_181ad26332();
                    for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                        if (C_22ff7b969a.me.skills.Get(i).template.id == v_d0a12cddc1) {
                            C_22ff7b969a.me.skills.Get(i).timeCanUse = time;
                        }
                    }
                    break;
                }

                case 58: {
                    int v_d0a12cddc1 = message.m_e28209e45c();
                    for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
                        if (C_22ff7b969a.me.skills.Get(i).template.id == v_d0a12cddc1) {
                            C_22ff7b969a.me.skills.Get(i).coolDownIntrinsic = message.m_6d90971102();
                            break;
                        }
                    }
                    break;
                }

                case 59: {
                    C_9ea9b939e7.m_3d629a3fde();
                    int type = message.m_e28209e45c();
                    if (type == 0) {
                        C_22ff7b969a.me.itemsOther.Clear();
                        int v_4269266f32 = message.m_e28209e45c();
                        for (int i = 0; i < v_4269266f32; i++) {
                            int v_b8ccf9235a = message.m_6d90971102();
                            if (v_b8ccf9235a == -1) {
                                C_22ff7b969a.me.itemsOther.Add(null);
                            } else {
                                C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                                item.indexUI = i;
                                C_22ff7b969a.me.itemsOther.Add(item);
                            }
                        }
                    } else if (type == 1) {
                        int index = message.m_e28209e45c();
                        int v_b8ccf9235a = message.m_6d90971102();
                        if (v_b8ccf9235a == -1) {
                            C_22ff7b969a.me.itemsOther.Insert(index, null);
                        } else {
                            C_02a89de396 item = new C_02a89de396(v_b8ccf9235a, message);
                            item.indexUI = index;
                            C_22ff7b969a.me.itemsOther.Insert(index, item);
                        }
                    }
                    break;
                }

                case 60:
                    C_22ff7b969a.me.coinLock = message.m_181ad26332();
                    break;

                case 61:
                    C_22ff7b969a.me.ruby = message.m_fb73652565();
                    break;
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public static void m_884a719ec3(C_1ebf745150 message) {
        try {
            byte v_418c32a575 = message.m_e28209e45c();
            switch (v_418c32a575) {
                case 0: {
                    /*
                     * InfoDlg.Hide();
                     * int clanId = message.ReadInt();
                     * if (clanId == -1)
                     * {
                     * Player.me.clan = null;
                     * InfoMe.AddInfo("Hiện tại bạn chưa có bang hội", 0);
                     * break;
                     * }
                     * Clan clan = new Clan();
                     * clan.SetId(clanId);
                     * clan.SetName(message.ReadUTF());
                     * clan.SetSlogan(message.ReadUTF());
                     * clan.SetNotification(message.ReadUTF());
                     * clan.SetImgId(message.ReadShort());
                     * clan.SetLevel(message.ReadByte());
                     * clan.SetExp(message.ReadLong());
                     * clan.SetCoin(message.ReadLong());
                     * clan.SetDiamond(message.ReadInt());
                     * clan.SetDiamondFees(message.ReadInt());
                     * clan.SetCoinUpgrade(message.ReadInt());
                     * clan.SetMaxMember(message.ReadShort());
                     * clan.SetMaxExp(message.ReadLong());
                     * clan.SetCreateTime(message.ReadUTF());
                     * clan.roleId = message.ReadByte();
                     * int count_member = message.ReadByte();
                     * for (int i = 0; i < count_member; i++)
                     * {
                     * CmdClanMember member = new CmdClanMember(screenManager.panel, 68, i);
                     * member.playerId = message.ReadInt();
                     * member.roleId = message.ReadByte();
                     * member.name = message.ReadUTF();
                     * member.gender = message.ReadByte();
                     * member.classId = message.ReadByte();
                     * member.sex = message.ReadByte();
                     * member.power = message.ReadLong();
                     * member.point = message.ReadInt();
                     * member.pointDay = message.ReadInt();
                     * member.isOnline = message.ReadBool();
                     * member.joinTime = message.ReadUTF();
                     * clan.members.Add(member);
                     * }
                     * int count_history = message.ReadByte();
                     * for (int i = 0; i < count_history; i++)
                     * {
                     * clan.histories.Add("- " + message.ReadUTF());
                     * }
                     * Player.me.clan = clan;
                     * screenManager.panel.SetType(TabPanel.tabClanInfo.type);
                     * screenManager.panel.Show();
                     */
                    break;
                }
                case 1: {
                    if (C_22ff7b969a.me.clan != null) {
                        // Player.me.clan.coin = message.ReadLong();
                    }
                    break;
                }
                case 2: {
                    if (C_22ff7b969a.me.clan != null) {
                        // Player.me.clan.diamond = message.ReadInt();
                    }
                    break;
                }
                case 3: {
                    if (C_22ff7b969a.me.clan != null) {
                        C_22ff7b969a.me.clan.slogan = message.m_c8aef3f062();
                    }
                    break;
                }
                case 4: {
                    if (C_22ff7b969a.me.clan != null) {
                        C_22ff7b969a.me.clan.notification = message.m_c8aef3f062();
                    }
                    break;
                }
                case 8: {
                    int v_8e067ae046 = message.m_fb73652565();
                    if (v_8e067ae046 == -1) {
                        C_22ff7b969a.me.clan = null;
                    } else {
                        C_647d249717 clan = new C_647d249717();
                        clan.m_da9d00af1c(v_8e067ae046);
                        clan.m_3735585ae9(message.m_c8aef3f062());
                        clan.m_949c01873d(message.m_e28209e45c());
                        C_22ff7b969a.me.clan = clan;
                    }
                    break;
                }
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }
}
