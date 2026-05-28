package com.Scripts.Games;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Actions.C_fe57871858;
import com.Scripts.Commands.C_24715ca426;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.*;
import com.Scripts.Dialogs.*;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Effects.C_3759554887;
import com.Scripts.Entites.Monsters.C_49b01cab97;
import com.Scripts.Entites.Npcs.C_0d3f940926;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Frames.C_9f822788a5;
import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_8c3e57f12e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.InputCustoms.C_261fd587a8;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Items.C_a7d679783a;
import com.Scripts.C_fa37b48a16;
import com.Scripts.Models.C_3617d00dfc;
import com.Scripts.Models.Map;
import com.Scripts.Models.C_a81bbd924a;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Screens.C_380b142a9c;
import com.Scripts.Screens.C_d52334bc0e;
import com.Scripts.Screens.C_0e7f3bc64d;
import com.Scripts.Skills.C_f1c5a455d1;
import com.Scripts.Sounds.C_8cd067c951;
import com.badlogic.gdx.Input;

import java.io.IOException;

public class C_19d3544ad4 implements C_e925b2220a, C_fe57871858 {
    public static long lastPointerReleased;

    public static long lastPointerClicked;

    public static boolean isLoading;

    public static int gameTick;

    public static int w;

    public static int h;

    public static C_261fd587a8 clientInput;

    public static C_5ccb5d9b47 menu;

    public static C_15bee84bc0 menuBar;

    public static C_05bd58bbbc imgLogoScr;

    public static C_19d3544ad4 instance;

    public static C_0a98f7f7c1<Integer, C_3617d00dfc> levels = new C_0a98f7f7c1<>("levels");

    public static int versionLevel;

    public static int PointerClickX;

    public static int PointerClickY;

    public static int PointerReleaseX;

    public static int PointerReleaseY;

    public static C_05bd58bbbc[] imgLoading;

    public static C_05bd58bbbc imgWait;

    public static C_05bd58bbbc[] imgPopups;

    public static C_05bd58bbbc imgDialogPanel;

    public static boolean IsDragCam;

    public C_19d3544ad4() {
        versionLevel = -1;
    }

    static {
        w = C_80f5da5e8b.getWidthUnscaled();
        h = C_80f5da5e8b.getHeightUnscaled();
        instance = new C_19d3544ad4();
        menu = new C_8838541d69();
        menuBar = new C_15bee84bc0();
        clientInput = new C_261fd587a8();
        imgPopups = new C_05bd58bbbc[9];
        for (int i = 0; i < imgPopups.length; i++) {
            imgPopups[i] = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Popups/" + i);
        }
        imgDialogPanel = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Popups/DialogPanel");
    }

    public static void m_7405d0b28a() {
        C_f1c5a455d1.instance.Init();
        C_86e622d440.instance.Init();
        C_49b01cab97.instance.Init();
        C_0d3f940926.instance.Init();
        C_a7d679783a.instance.Init();
        C_3759554887.instance.Init();
        C_9f822788a5.instance.Init();
        C_26cac87e5f.instance.Init();
        C_8cd067c951.instance.Init();
        m_e77f8015d4();
        Map.Init();
    }

    private static void m_e77f8015d4() {
        try {
            byte[] data = C_e4b8f6ee35.m_79b17d4e1c("level");
            if (data == null) {
                versionLevel = -1;
                levels.Clear();
                return;
            }
            C_f4e34ae757 reader = new C_f4e34ae757(data);
            versionLevel = reader.m_e28209e45c();
            int count = reader.m_6d90971102();
            for (int i = 0; i < count; i++) {
                C_3617d00dfc level = new C_3617d00dfc();
                level.id = reader.m_6d90971102();
                level.name = reader.m_c8aef3f062();
                level.power = reader.m_181ad26332();
                levels.Add(level.id, level);
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
            versionLevel = -1;
            levels.Clear();
        }
    }

    public static void m_cee4c3ca69() throws IOException {
        C_8c3e57f12e writer = new C_8c3e57f12e();
        writer.m_cd6c81cd6c(versionLevel);
        writer.m_9349723376(levels.Count());
        for (int i = 0; i < levels.Count(); i++) {
            C_3617d00dfc level = levels.ElementAt(i).getValue();
            writer.m_9349723376(level.id);
            writer.m_c30ed01d39(level.name);
            writer.m_e8ba6820e9(level.power);
        }
        C_e4b8f6ee35.m_0fe31a47dc("level", writer.m_79da3fda32());
    }

    public static void Update() {
        gameTick++;
        if (gameTick > 10000) {
            gameTick = 0;
        }
        try {
            C_47cd57904f.Update();
            if (C_d52334bc0e.instance.currentScreen != null) {
                if (C_7b29a43588.instance.dialog.isShow) {
                    C_7b29a43588.instance.dialog.Update();
                }
                if (menu.isShow) {
                    menu.Update();
                }
                if (menuBar.isShow) {
                    menuBar.Update();
                }
                if (clientInput.isShow) {
                    clientInput.Update();
                }
                if (C_d52334bc0e.instance.panel.isShow) {
                    C_d52334bc0e.instance.panel.Update();
                }
                C_d52334bc0e.instance.currentScreen.Update();
            }
            C_9ea9b939e7.Update();
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void Paint(C_a97feab23d g) {
        try {
            if (C_d52334bc0e.instance.currentScreen != null) {
                C_d52334bc0e.instance.currentScreen.Paint(g);
            }
            g.m_f6cf0ddff8(-g.m_565f3ee32c(), -g.m_7b076e210a());
            g.m_6b5041ff9a(0, 0, (int) (w * 0.25), (int) (h * 0.25));
            if (C_d52334bc0e.instance.panel.isShow) {
                C_d52334bc0e.instance.panel.Paint(g);
            }
            g.m_f6cf0ddff8(-g.m_565f3ee32c(), -g.m_7b076e210a());
            g.m_6b5041ff9a(0, 0, w, h);
            C_9ea9b939e7.Paint(g);
            if (C_7b29a43588.instance.dialog.isShow) {
                C_7b29a43588.instance.dialog.Paint(g);
            } else if (menu.isShow) {
                menu.Paint(g);
            } else if (menuBar.isShow) {
                menuBar.Paint(g);
            } else if (clientInput.isShow) {
                clientInput.Paint(g);
            }
            C_b5511762f1.Paint(g);
            if (C_22ff7b969a.isLoadingMap || C_22ff7b969a.isLogin) {
                m_e909cf2790(g);
            }
            m_d7c915660f(g);
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_e909cf2790(C_a97feab23d g) {
        g.m_6a84df0078();
        g.m_d217a1c998(0);
        g.m_6391a24dcf(0, 0, w, h);
        C_d52334bc0e.instance.m_3883f4f4a7(g);
    }

    public static boolean m_f7cb118140(int x, int y) {
        if (y < C_d52334bc0e.instance.gameScreen.cmy - 100) {
            return false;
        }
        if (y > C_d52334bc0e.instance.gameScreen.cmy + C_19d3544ad4.h + 100) {
            return false;
        }
        if (x < C_d52334bc0e.instance.gameScreen.cmx - 100) {
            return false;
        }
        if (x > C_d52334bc0e.instance.gameScreen.cmx + C_19d3544ad4.w + 100) {
            return false;
        }
        return true;
    }

    public static void m_b160ad0253(C_a97feab23d g, int x, int y, int w, int h) {
        int size = imgPopups[0].m_07a912561e();
        int row = h / size;
        int v_d28d5ab695 = w / size;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < v_d28d5ab695; j++) {
                C_05bd58bbbc image;
                if (i == 0) {
                    if (j == 0) {
                        image = imgPopups[1];
                    } else if (j == v_d28d5ab695 - 1) {
                        image = imgPopups[3];
                    } else {
                        image = imgPopups[2];
                    }
                } else if (i == row - 1) {
                    if (j == 0) {
                        image = imgPopups[6];
                    } else if (j == v_d28d5ab695 - 1) {
                        image = imgPopups[8];
                    } else {
                        image = imgPopups[7];
                    }
                } else {
                    if (j == 0) {
                        image = imgPopups[5];
                    } else if (j == v_d28d5ab695 - 1) {
                        image = imgPopups[4];
                    } else {
                        image = imgPopups[0];
                    }
                }
                g.m_ce36af8041(image, x + size * j, y + size * i);
            }
        }
    }
    public static int m_2dce54f5cd() {
        if (imgDialogPanel != null) {
            return imgDialogPanel.m_07a912561e();
        }
        return 400;
    }

    public static int m_f888f3de4c() {
        if (imgDialogPanel != null) {
            return imgDialogPanel.m_831f5eb1fe();
        }
        return 140;
    }

    public static void m_bacc16ca77(C_a97feab23d g, int x, int y) {
        m_bacc16ca77(g, x, y, m_2dce54f5cd(), m_f888f3de4c());
    }

    public static void m_bacc16ca77(C_a97feab23d g, int x, int y, int w, int h) {
        if (imgDialogPanel != null) {
            g.m_78dba77061(imgDialogPanel, x, y, w, h);
            return;
        }

        // fallback nếu thiếu ảnh DialogPanel
        m_b160ad0253(g, x, y, w, h);
    }

    public static void m_d7c915660f(C_a97feab23d g) {
        g.m_f6cf0ddff8(-g.m_565f3ee32c(), -g.m_7b076e210a());
        g.m_6b5041ff9a(0, 0, w, h);
    }

    public static void m_42443574b2(C_a97feab23d g) {
        if (C_22ff7b969a.isLoadingMap) {
            return;
        }
        g.m_6a84df0078();
        g.m_d217a1c998(999999999);
        g.m_6391a24dcf(0, 0, w, h);
    }

    public static C_05bd58bbbc m_641c80751b(String path) {
        path = cutPng(path);
        C_05bd58bbbc result = null;
        try {
            result = C_05bd58bbbc.createImage(path);
            return result;
        } catch (Exception e) {
            return result;
        }
    }

    public static String cutPng(String str) {
        String result = str;
        if (str.contains(".png")) {
            result = str.replace(".png", C_2851929e80.Empty);
        }
        return result;
    }

    public static void KeyPress(int v_727562c0f0) {
        if (C_9ea9b939e7.m_ee54cb56b8()) {
            return;
        }
        if (C_7b29a43588.instance.dialog.isShow) {
            C_7b29a43588.instance.dialog.KeyPress(v_727562c0f0);
            return;
        }
        if (clientInput.isShow) {
            clientInput.KeyPress(v_727562c0f0);
            return;
        }
        if (menu.isShow) {
            menu.KeyPress(v_727562c0f0);
            return;
        }
        if (C_d52334bc0e.instance.panel.isShow) {
            if (v_727562c0f0 == Input.Keys.ESCAPE) {
                C_d52334bc0e.instance.panel.Close();
                return;
            }

            C_d52334bc0e.instance.panel.KeyPress(v_727562c0f0);
            return;
        }
        if (C_d52334bc0e.instance.currentScreen != null) {
            C_d52334bc0e.instance.currentScreen.KeyPress(v_727562c0f0);
        }
    }

    public static void PointerReleased(int x, int y) {
        if (C_7b29a43588.instance.dialog.isShow) {
            C_7b29a43588.instance.dialog.PointerReleased(x, y);
            return;
        }
        if (C_9ea9b939e7.m_ee54cb56b8()) {
            return;
        }
        if (C_2851929e80.m_2f44611abc() - lastPointerReleased < 50) {
            return;
        }
        lastPointerReleased = C_2851929e80.m_2f44611abc();
        PointerReleaseX = x;
        PointerReleaseY = y;
        if (clientInput.isShow) {
            clientInput.PointerReleased(x, y);
            return;
        }
        if (menu.isShow) {
            menu.PointerReleased(x, y);
            return;
        }
        if (menuBar.isShow) {
            menuBar.PointerReleased(x, y);
            return;
        }
        if (C_d52334bc0e.instance.panel.isShow) {
            C_d52334bc0e.instance.panel.PointerReleased(x, y);
            return;
        }
        if (C_d52334bc0e.instance.currentScreen != null) {
            if (C_d52334bc0e.instance.currentScreen == C_d52334bc0e.instance.gameScreen)
                IsDragCam = false;

            if (C_d52334bc0e.instance.currentScreen == C_d52334bc0e.instance.gameScreen && C_d52334bc0e.instance.gameScreen.gamePad != null) {
                C_d52334bc0e.instance.gameScreen.gamePad.x = 125 + C_d52334bc0e.instance.gameScreen.gamePad.width / 2;
                C_d52334bc0e.instance.gameScreen.gamePad.y = C_19d3544ad4.h - 100 - C_d52334bc0e.instance.gameScreen.gamePad.height / 2;
                C_d52334bc0e.instance.gameScreen.gamePad.PointerReleased(x, y);
            }
            C_d52334bc0e.instance.currentScreen.PointerReleased(x, y);
        }
    }

    public static void PointerClicked(int x, int y) {

        if (C_7b29a43588.instance.dialog.isShow) {
            C_7b29a43588.instance.dialog.PointerClicked(x, y);
            return;
        }
        if (C_9ea9b939e7.m_ee54cb56b8()) {
            return;
        }
        if (C_2851929e80.m_2f44611abc() - lastPointerClicked < 50) {
            return;
        }
        lastPointerClicked = C_2851929e80.m_2f44611abc();
        PointerClickX = x;
        PointerClickY = y;
        if (clientInput.isShow) {
            clientInput.PointerClicked(x, y);
            return;
        }
        if (menu.isShow) {
            menu.PointerClicked(x, y);
            return;
        }
        if (menuBar.isShow) {
            menuBar.PointerClicked(x, y);
            return;
        }
        if (C_d52334bc0e.instance.panel.isShow) {
            C_d52334bc0e.instance.panel.PointerClicked(x, y);
            return;
        }
        if (C_d52334bc0e.instance.currentScreen != null) {
            //PointerClickMove(PointerClickX, PointerClickY);
            if (C_d52334bc0e.instance.currentScreen == C_d52334bc0e.instance.gameScreen) {
                boolean v_e907fc42d5 = false;
                if (C_d52334bc0e.instance.gameScreen.gamePad != null) {
                    if ((x < 300 + C_d52334bc0e.instance.gameScreen.gamePad.width / 2) && (y > C_19d3544ad4.h - 275 - C_d52334bc0e.instance.gameScreen.gamePad.height / 2)) {
                        C_d52334bc0e.instance.gameScreen.gamePad.x = x;
                        C_d52334bc0e.instance.gameScreen.gamePad.y = y;
                        v_e907fc42d5 = true;
                    }
                    C_d52334bc0e.instance.gameScreen.gamePad.PointerClicked(x, y);
                }
                IsDragCam = !v_e907fc42d5;
            }
            C_d52334bc0e.instance.currentScreen.PointerClicked(x, y);

            /*
            if (ScreenManager.instance.currentScreen == ScreenManager.instance.gameScreen && ScreenManager.instance.gameScreen.gamePad != null)
            {
                if ((x < 300 + ScreenManager.instance.gameScreen.gamePad.width / 2) && (y > GameCanvas.h - 275 - ScreenManager.instance.gameScreen.gamePad.height / 2))
                {
                    ScreenManager.instance.gameScreen.gamePad.x = x;
                    ScreenManager.instance.gameScreen.gamePad.y = y;
                }
                ScreenManager.instance.gameScreen.gamePad.PointerClicked(x, y);
            }
            ScreenManager.instance.currentScreen.PointerClicked(x, y);
            */
        }
    }

    public static void PointerMove(int x, int y) {
        if (C_7b29a43588.instance.dialog.isShow) {
            C_7b29a43588.instance.dialog.PointerMove(x, y);
            return;
        }
        if (C_9ea9b939e7.m_ee54cb56b8()) {
            return;
        }
        if (clientInput.isShow) {
            clientInput.PointerMove(x, y);
            return;
        }
        if (menu.isShow) {
            menu.PointerMove(x, y);
            return;
        }
        if (menuBar.isShow) {
            menuBar.PointerMove(x, y);
            return;
        }
        if (C_d52334bc0e.instance.panel.isShow) {
            C_d52334bc0e.instance.panel.PointerMove(x, y);
            return;
        }
        if (C_d52334bc0e.instance.currentScreen != null) {
            if (C_d52334bc0e.instance.currentScreen == C_d52334bc0e.instance.gameScreen) {
                //ScreenManager.instance.gameScreen.cameraPreview.Move(x);
                if (IsDragCam && !C_d52334bc0e.instance.gameScreen.gamePad.isPointerClicked) {
                    C_d52334bc0e.instance.gameScreen.onDragCame(x, y);
                    return;

                }
            }
            if (C_d52334bc0e.instance.currentScreen == C_d52334bc0e.instance.gameScreen && C_d52334bc0e.instance.gameScreen.gamePad != null) {
                C_d52334bc0e.instance.gameScreen.gamePad.PointerMove(x, y);
            }
            C_d52334bc0e.instance.currentScreen.PointerMove(x, y);
        }
    }

    public static void m_f7b90743a8(int x, int y) {
        int dx = x + C_d52334bc0e.instance.gameScreen.cmx;
        int dy = y + C_d52334bc0e.instance.gameScreen.cmy;

        C_d52334bc0e.instance.gameScreen.auto = 0;
        C_d52334bc0e.instance.gameScreen.isAutoPlay = false;
        C_22ff7b969a.isMoveUp = false;
        C_22ff7b969a.isMoveDown = false;
        C_22ff7b969a.isMoveLeft = false;
        C_22ff7b969a.isMoveRight = false;

        if (C_22ff7b969a.me != null && C_22ff7b969a.me.currentMovePoint == null)
            C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(dx, dy);
    }

    public static void m_bca2e38cd9(int a) {
        if (C_9ea9b939e7.m_ee54cb56b8()) {
            return;
        }
        if (C_d52334bc0e.instance.panel != null && C_d52334bc0e.instance.panel.isShow) {
            C_d52334bc0e.instance.panel.m_bca2e38cd9(a);
        }
    }

    public void m_be24e1749d(int v_341b5bf75a, Object p) {
        switch (v_341b5bf75a) {
            case 1:
                // startOKDlg
                C_7b29a43588.instance.dialog.isShow = false;
                C_7b29a43588.instance.dialog.Close();
                break;
            case 2:
                // startOKDlgOpenUrl
                C_7b29a43588.instance.dialog.isShow = false;
                C_7b29a43588.instance.dialog.Close();
                C_d5b16f76be.m_f3801ffae6(C_86e622d440.LINKWEB);
                C_fa37b48a16.main.Exit();
                break;
            case 3:
                // ok yes no
                C_7b29a43588.instance.dialog.isShow = false;
                C_7b29a43588.instance.dialog.Close();
                C_a7c56f31b9.instance.m_938b5423ed(9, 0);
                break;
            case 4:
                // ok yes no
                C_7b29a43588.instance.dialog.isShow = false;
                C_7b29a43588.instance.dialog.Close();
                //Rms.SaveInt("index_server", LoginScr.indexServer == 0 ? 1 : 0);
                C_d5b16f76be.m_f8940b18ff();
                break;
            default:
                break;
        }
    }

    public static void m_92defbae6f(String info) {
        C_7b29a43588.instance.dialog.m_f27374bb26(info, null, new C_a99e28ac79(C_f59fe6739a.OK, C_19d3544ad4.instance, 1, null), null);
    }

    public static void m_92defbae6f(String info, C_a99e28ac79 command) {
        C_7b29a43588.instance.dialog.m_f27374bb26(info, null, command, null);
    }

    public static void m_a486ea16eb(String info) {
        C_7b29a43588.instance.dialog.m_f27374bb26(info, null, new C_a99e28ac79(C_f59fe6739a.OK, C_19d3544ad4.instance, 2, null), null);
    }

    public static void startWaitDlg() {
        C_22ff7b969a.isLoadingMap = true;
    }

    public static void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands) {
        if (commands.Count() <= 6) {
            if (!(menu instanceof C_8838541d69)) {
                menu = new C_8838541d69();
            }
        } else {
            if (!(menu instanceof C_6ef36aca5a)) {
                menu = new C_6ef36aca5a();
            }
        }
        menu.m_4ac98cbd3d(commands);
    }

    public static void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands, String title, int iconId) {
        if (commands.Count() <= 6) {
            if (menu == null || !(menu instanceof C_8838541d69)) {
                menu = new C_8838541d69();
            }
        } else {
            if (menu == null || !(menu instanceof C_6ef36aca5a)) {
                menu = new C_6ef36aca5a();
            }
        }
        menu.m_4ac98cbd3d(commands, title, iconId);
    }

    public void m_27a685c3d8(String text) {

    }

    public void m_27a685c3d8(String name, C_2f74640b42<C_44fa36fcc2> textFields) {

    }


}
