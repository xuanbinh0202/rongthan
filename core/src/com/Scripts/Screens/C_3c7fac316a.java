package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.Frames.C_9f822788a5;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.*;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Skills.C_f1c5a455d1;

public class C_3c7fac316a extends C_dba850d58b implements C_e925b2220a {
    public static C_05bd58bbbc imgBgCreate;
    public static C_05bd58bbbc imgPanelInfo;
    public static C_05bd58bbbc imgTitleBar;
    public static C_05bd58bbbc imgInfoHeader;
    public static C_05bd58bbbc imgSoil;

    public C_22ff7b969a player;
    public C_22ff7b969a focus;
    public int indexSelect;
    public int indexPointerMove = -1;
    public int xScroll;
    public int yScroll;
    public int wScroll;
    public int hScroll;
    public C_44fa36fcc2 textField;
    public C_a99e28ac79 cmdOk;
    public C_a99e28ac79 cmdCancel;
    public int sex = 1;
    public static C_05bd58bbbc imgMay;
    public static C_05bd58bbbc imgMay1;
    public static C_05bd58bbbc imgStar;
    public static C_05bd58bbbc imgStar1;
    public static C_05bd58bbbc[] imgClass;
    public static C_05bd58bbbc imgSelect;
    private int cmx;
    private C_a99e28ac79[] cmdNames;

    private final String[] names = new String[] { "GOKU", "PICOLO", "VEGETA" };
    private final String[] descriptions = new String[] {
            "Son Goku là chiến binh Saiyan lớn lên trên Trái Đất. Lối đánh cân bằng, dễ làm quen và có độ bộc phát tốt khi giao tranh kéo dài.",
            "Picolo là chiến binh Namek có lối đánh linh hoạt. Mạnh ở khả năng cấu rỉa, khống chế và giữ vị trí an toàn trong giao tranh.",
            "Vegeta là hoàng tử Saiyan mang phong cách tấn công quyết liệt. Sát thương dồn nhanh, mạnh ở những pha áp sát và kết liễu mục tiêu."
    };
    private final String[][] classInfo = new String[][] {
            { "Hành tinh: Saiyan", "Đặc biệt: Quả cầu Genki", "Khắc chế: Trái Đất" },
            { "Hành tinh: Namek", "Đặc biệt: Tia hủy diệt", "Khắc chế: Saiyan" },
            { "Hành tinh: Saiyan", "Đặc biệt: Tự phát nổ", "Khắc chế: Trái Đất" }
    };
    private final int[][] skillIconIds = new int[][] {
            { 2604, 2606, 2614, 2621, 2627 }, // Goku
            { 2602, 2608, 2613, 2619, 2625 }, // Picolo
            { 2599, 2610, 2612, 2620, 2626 }  // Vegeta
    };

    public static int[][] parts = new int[][] {
            { 5, 21 },
            { 3, 22 },
            { 4, 23 }
    };

    public static int[][] stars = new int[][] {
            { 5, 3 },
            { 4, 4 },
            { 3, 5 }
    };

    public long timeSkill;
    public int yPlayer;

    private int panelX;
    private int panelY;
    private int panelDrawW;
    private int panelDrawH;
    private int titleX;
    private int titleY;
    private int stageX;
    private int stageY;
    private int lastLayoutW = -1;
    private int lastLayoutH = -1;

    static {
        imgClass = new C_05bd58bbbc[3];
        for (int i = 0; i < imgClass.length; i++) {
            imgClass[i] = C_19d3544ad4.m_641c80751b("imgClassReg" + i);
        }
        imgSoil = C_19d3544ad4.m_641c80751b("MainImages/CreatePlayers/img_soil");
        imgMay = C_19d3544ad4.m_641c80751b("imgMay.png");
        imgMay1 = C_19d3544ad4.m_641c80751b("imgMay1.png");
        imgStar = C_19d3544ad4.m_641c80751b("imgStar.png");
        imgStar1 = C_19d3544ad4.m_641c80751b("imgStar1.png");
        imgSelect = C_19d3544ad4.m_641c80751b("imgSelectReg.png");
        imgBgCreate = C_19d3544ad4.m_641c80751b("MainImages/CreatePlayers/img_bgr_create");
        imgPanelInfo = C_19d3544ad4.m_641c80751b("MainImages/CreatePlayers/panel_info");
        imgTitleBar = C_19d3544ad4.m_641c80751b("MainImages/CreatePlayers/title_bar");
        imgInfoHeader = C_19d3544ad4.m_641c80751b("MainImages/CreatePlayers/KhungTieuDe");
    }
    public C_3c7fac316a(C_d52334bc0e screenManager) {
        super(screenManager);
        indexSelect = C_2851929e80.random(0, 2);

        player = new C_22ff7b969a();
        player.head = C_9f822788a5.instance.m_d656b5e21b(parts[indexSelect][0]);
        player.body = C_9f822788a5.instance.m_d656b5e21b(parts[indexSelect][1]);
        player.level = 69;
        player.hp = 100000;
        player.medal = 1;

        focus = new C_22ff7b969a();

        wScroll = 340;
        hScroll = 360;
        xScroll = C_19d3544ad4.w / 2 - 280 - wScroll;
        yScroll = C_19d3544ad4.h / 2 - hScroll / 2;

        textField = new C_44fa36fcc2("MainImages/CreatePlayers/input_name_player");
        textField.name = "Tên nhân vật";
        textField.maxTextLength = 10;

        cmdOk = new C_a99e28ac79(
                "MainImages/CreatePlayers/btn_confirm_name",
                "MainImages/CreatePlayers/btn_confirm_name_focus",
                "MainImages/CreatePlayers/btn_confirm_name_click",
                "Bắt đầu", this, 1, null);
        textField.command = cmdOk;

        cmdNames = new C_a99e28ac79[3];
        for (int i = 0; i < cmdNames.length; i++) {
            cmdNames[i] = new C_a99e28ac79(
                    "MainImages/CreatePlayers/btn_select_player1",
                    "MainImages/CreatePlayers/btn_select_player_focus1",
                    "MainImages/CreatePlayers/btn_select_player_click1",
                    this, 2, i);
            cmdNames[i].caption = names[i];
            cmdNames[i].isZoomText = false;
            if (imgClass[i] != null) {
                cmdNames[i].w = imgClass[i].m_07a912561e();
                cmdNames[i].h = imgClass[i].m_831f5eb1fe();
            }
        }

        cmdCancel = new C_a99e28ac79(
                "MainImages/CreatePlayers/btn_return",
                "MainImages/CreatePlayers/btn_return_focus",
                "MainImages/CreatePlayers/btn_return_click",
                this, 3, null);
        preloadSkillIcons();
        updateLayout(true);
        playPreviewSkill();
    }
    private void preloadSkillIcons() {
        for (int i = 0; i < skillIconIds.length; i++) {
            for (int j = 0; j < skillIconIds[i].length; j++) {
                if (skillIconIds[i][j] != -1) {
                    C_26cac87e5f.instance.m_394630e8d7(skillIconIds[i][j]);
                }
            }
        }
    }

    private void preloadSkillIcons(int v_fcfb67a2fa) {
        if (v_fcfb67a2fa < 0 || v_fcfb67a2fa >= skillIconIds.length) {
            return;
        }
        for (int i = 0; i < skillIconIds[v_fcfb67a2fa].length; i++) {
            if (skillIconIds[v_fcfb67a2fa][i] != -1) {
                C_26cac87e5f.instance.m_394630e8d7(skillIconIds[v_fcfb67a2fa][i]);
            }
        }
    }
    private int getPreviewPaintId() {
        if (indexSelect == 1) {
            return 41; // Picolo
        }
        if (indexSelect == 2) {
            return 40; // Vegeta
        }
        return 35; // Goku
    }

    private void playPreviewSkill() {
        if (player == null) {
            return;
        }

        if (player.dart != null) {
            player.dart.m_d13e04f132();
        }

        player.skillPaint = null;
        player.playerFocus = focus;

        int v_b0ac37406d = getPreviewPaintId();
        if (C_f1c5a455d1.instance.paints.ContainsKey(v_b0ac37406d)) {
            player.m_37ccb03b26(C_f1c5a455d1.instance.paints.Get(v_b0ac37406d));
            if (player.skillPaint != null) {
                player.skillPaint.isFly = false;
            }
        }

        timeSkill = C_2851929e80.m_2f44611abc();
    }
    private void updateLayout(boolean v_078fbd17d4) {
        if (!v_078fbd17d4 && lastLayoutW == C_19d3544ad4.w && lastLayoutH == C_19d3544ad4.h) {
            return;
        }
        lastLayoutW = C_19d3544ad4.w;
        lastLayoutH = C_19d3544ad4.h;

        int W = C_19d3544ad4.w;
        int H = C_19d3544ad4.h;

        // === Character selector icons (LEFT side, vertical) ===
        int v_6228565384 = imgClass[0] != null ? imgClass[0].m_07a912561e() : 100;
        int v_20686b8e33 = 15;
        int v_355548e769 = v_6228565384 + 12;
        int v_2a8ee0a285 = 3 * v_6228565384 + 2 * 12;
        int v_27c4ac6fda = H / 2 - v_2a8ee0a285 / 2 - 20;
        for (int i = 0; i < cmdNames.length; i++) {
            cmdNames[i].x = v_20686b8e33;
            cmdNames[i].y = v_27c4ac6fda + i * v_355548e769;
        }

        // === Info panel (RIGHT side, scaled to fit) ===
        // Scale panel to ~45% of screen width
        panelDrawW = (int) (W * 0.45f);
        int v_95ba5b57d6 = imgPanelInfo != null ? imgPanelInfo.m_07a912561e() : 636;
        int v_e63cd74676 = imgPanelInfo != null ? imgPanelInfo.m_831f5eb1fe() : 550;
        float v_f3a5791aec = (float) panelDrawW / v_95ba5b57d6;
        panelDrawH = (int) (v_e63cd74676 * v_f3a5791aec);
        panelX = W - panelDrawW - 12;
        panelY = 80;

        // === Character stage (CENTER, between icons and panel) ===
        int v_44367ecdbc = v_20686b8e33 + v_6228565384;
        stageX = (v_44367ecdbc + panelX) / 2;
        stageY = H / 2 + 10;
        yPlayer = stageY + 16;

        // === Title bar (top center, above stage) ===
        titleX = (v_44367ecdbc + panelX) / 2 + 10;
        titleY = 50;

        player.x = stageX;
        player.y = yPlayer;
        focus.x = stageX + 80;
        focus.y = yPlayer - 8;

        // === Input field + button (bottom center, below character) ===
        int v_7ee2afc4da = (v_44367ecdbc + panelX) / 2;
        int v_96d00af878 = 70; // tăng số này thì cả ô tên + nút bắt đầu sẽ đi lên

        textField.x = v_7ee2afc4da - textField.w / 2;
        textField.y = H - 100 - v_96d00af878;

        cmdOk.x = v_7ee2afc4da - cmdOk.w / 2;
        cmdOk.y = textField.y + textField.h + 6;

        // === Back button (bottom-left) ===
        cmdCancel.x = 15;
        cmdCancel.y = H - cmdCancel.h - 15;
    }

    private void paintInfoPanel(C_a97feab23d g) {
        // Draw panel scaled to fit
        if (imgPanelInfo != null) {
            C_80f5da5e8b.spriteBatch.draw(
                    imgPanelInfo.getTexture(),
                    panelX, C_80f5da5e8b.worldH - panelY - panelDrawH,
                    panelDrawW, panelDrawH);
        }

        // "THÔNG TIN" header on top of panel
        int v_3f91cff32d = panelX + panelDrawW / 2;
        if (imgInfoHeader != null) {
            int v_1d1e77a9c3 = (int) (imgInfoHeader.m_07a912561e() * 0.65f);
            int v_a57944c7a1 = (int) (imgInfoHeader.m_831f5eb1fe() * 0.65f);
            C_80f5da5e8b.spriteBatch.draw(
                    imgInfoHeader.getTexture(),
                    v_3f91cff32d - v_1d1e77a9c3 / 2, C_80f5da5e8b.worldH - (panelY - 8) - v_a57944c7a1,
                    v_1d1e77a9c3, v_a57944c7a1);
            C_7cc051e905.text_yellow.m_c444e8768f(g, "THÔNG TIN", v_3f91cff32d, panelY + 6, 2);
        } else {
            C_7cc051e905.text_yellow.m_c444e8768f(g, "THÔNG TIN", v_3f91cff32d, panelY + 8, 2);
        }

        // Content area inside panel
        int v_43d55da945 = 50;
        int v_3fe434e769 = 50;
        int v_3610045822 = panelX + v_43d55da945;
        int v_1038daa693 = panelDrawW - v_43d55da945 - v_3fe434e769;

        // Description text
        int y = panelY + 55;
        String[] v_388b4a4a63 = C_7cc051e905.text_mini_black.m_4ac840b2ce(descriptions[indexSelect], v_1038daa693);
        for (String v_52672a11dc : v_388b4a4a63) {
            C_7cc051e905.text_mini_black.m_c444e8768f(g, v_52672a11dc, v_3610045822, y, 0);
            y += C_7cc051e905.text_mini_black.m_831f5eb1fe() + 4;
        }

        // Class info lines
        y += 10;
        for (String v_52672a11dc : classInfo[indexSelect]) {
            C_7cc051e905.text_mini_yellow.m_c444e8768f(g, v_52672a11dc, v_3610045822, y, 0);
            y += C_7cc051e905.text_mini_yellow.m_831f5eb1fe() + 4;
        }

        // Skill section header
        y += 10;
        g.m_d217a1c998(146, 26, 26);
        g.m_6391a24dcf(v_3610045822, y, 80, 30, 4);
        C_7cc051e905.text_mini_white.m_c444e8768f(g, "Kĩ năng", v_3610045822 + 40, y + 2, 2);

        // xích cả cụm icon xuống thêm
        y += 70;

        drawSkillIcons(g, v_3610045822, y, v_1038daa693, skillIconIds[indexSelect]);
    }

    private void drawSkillIcons(C_a97feab23d g, int x, int y, int v_571bc0281e, int[] v_ba2db656d8) {
        int v_fbe6fc3409 = 40;
        int v_74cf1145da = 50;

        int count = 0;
        for (int id : v_ba2db656d8) {
            if (id != -1) {
                count++;
            }
        }
        if (count == 0) {
            return;
        }

        int v_5c4f09bc1c = count * v_fbe6fc3409 + (count - 1) * v_74cf1145da;
        int v_fca6bf6561 = x + Math.max(0, (v_571bc0281e - v_5c4f09bc1c) / 2);
        int v_84a96028ca = v_fca6bf6561;

        for (int id : v_ba2db656d8) {
            if (id == -1) {
                continue;
            }

            C_26cac87e5f.instance.m_e54fff262e(
                    g,
                    id,
                    v_84a96028ca + v_fbe6fc3409 / 2,
                    y + v_fbe6fc3409 / 2,
                    0,
                    C_e21e0cb3e3.VCENTER_HCENTER
            );

            v_84a96028ca += v_fbe6fc3409 + v_74cf1145da;
        }
    }

    public void Paint(C_a97feab23d g) {
        updateLayout(false);
        g.m_6a84df0078();

        int W = C_19d3544ad4.w;
        int H = C_19d3544ad4.h;

        // 1. Background (full screen)
        if (imgBgCreate != null) {
            C_80f5da5e8b.spriteBatch.draw(imgBgCreate.getTexture(), 0, 0, W, H);
        }

        // 2. Title bar (top center, between icons and panel)
        if (imgTitleBar != null) {
            int v_1faa6c07cd = (int) (imgTitleBar.m_07a912561e() * 0.5f);
            int v_e7cd3836bc = (int) (imgTitleBar.m_831f5eb1fe() * 0.5f);
            C_80f5da5e8b.spriteBatch.draw(
                    imgTitleBar.getTexture(),
                    titleX - v_1faa6c07cd / 2, C_80f5da5e8b.worldH - titleY - v_e7cd3836bc,
                    v_1faa6c07cd, v_e7cd3836bc);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, names[indexSelect], titleX + 22, titleY + 6, 0);

        // 3. Character selector icons (left side, vertical)
        for (int i = 0; i < cmdNames.length; i++) {
            // Draw selection highlight first if selected
            if (i == indexSelect && imgSelect != null) {
                g.m_ce36af8041(imgSelect, cmdNames[i].x - 5, cmdNames[i].y - 5, C_e21e0cb3e3.TOP_LEFT);
            }
            if (imgClass[i] != null) {
                g.m_ce36af8041(imgClass[i], cmdNames[i].x, cmdNames[i].y, C_e21e0cb3e3.TOP_LEFT);
            }
        }

        // 4. Platform + character (center area)
        if (imgSoil != null) {
            g.m_ce36af8041(imgSoil, stageX, yPlayer - 28, C_e21e0cb3e3.TOP_CENTER);
        }
        try {
            player.Paint(g);
            if (player.dart != null) {
                player.dart.Paint(g);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }

        // 5. Info panel (right side)
        paintInfoPanel(g);

        // 6. Input field + Start button (bottom center)
        textField.Paint(g);
        cmdOk.Paint(g);

        // 7. Back button (bottom-left)
        cmdCancel.Paint(g);

        g.m_6a84df0078();
    }

    public void Update() {
        updateLayout(false);
        textField.Update();
        player.frameTick++;
        if (player.frameTick > 30) {
            player.frameTick = 0;
        }
        if (player.frameTick % 15 < 5) {
            player.frame = 0;
        } else {
            player.frame = 1;
        }
        try {
            player.Update();
            if (player.status != C_36d1d728bc.ACTION) {
                player.status = C_36d1d728bc.STAND;
            }
            player.x = stageX;
            player.y = yPlayer;
            focus.x = panelX + 72;
            focus.y = yPlayer - 8;
            long v_a7eceb8224 = C_2851929e80.m_2f44611abc();
            if (player.skillPaint == null) {
                if (v_a7eceb8224 - timeSkill > 2000) {
                    playPreviewSkill();
                }
            } else {
                timeSkill = v_a7eceb8224;
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void PointerMove(int x, int y) {
        cmdOk.PointerMove(x, y);
        for (int i = 0; i < cmdNames.length; i++) {
            cmdNames[i].PointerMove(x, y);
        }
        cmdCancel.PointerMove(x, y);
    }

    public void PointerReleased(int x, int y) {
        for (int i = 0; i < cmdNames.length; i++) {
            cmdNames[i].PointerReleased(x, y);
        }
        cmdOk.PointerReleased(x, y);
        cmdCancel.PointerReleased(x, y);
    }

    public void PointerClicked(int x, int y) {
        textField.PointerClicked(x, y);
        for (int i = 0; i < cmdNames.length; i++) {
            cmdNames[i].PointerClicked(x, y);
        }
        cmdOk.PointerClicked(x, y);
        cmdCancel.PointerClicked(x, y);
    }

    public void KeyPress(int v_29d3a9cbbb) {
        textField.KeyPress(v_29d3a9cbbb);
    }

    public void m_be24e1749d(int v_dfbdbe2794, Object p) {
        switch (v_dfbdbe2794) {
            case 1: {
                if (textField.m_76c80bba0e().equals("")) {
                    C_19d3544ad4.m_92defbae6f(C_f59fe6739a.char_name_blank);
                    break;
                }
                if (textField.m_76c80bba0e().length() < 5) {
                    C_19d3544ad4.m_92defbae6f(C_f59fe6739a.char_name_short);
                    break;
                }
                if (textField.m_76c80bba0e().length() > 10) {
                    C_19d3544ad4.m_92defbae6f(C_f59fe6739a.char_name_long);
                    break;
                }
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_097e178366(textField.m_76c80bba0e(), indexSelect);
                break;
            }
            case 2: {
                indexSelect = (int) p;

                player.head = C_9f822788a5.instance.m_d656b5e21b(parts[indexSelect][0]);
                player.body = C_9f822788a5.instance.m_d656b5e21b(parts[indexSelect][1]);

                preloadSkillIcons(indexSelect);
                playPreviewSkill();

                C_8a16424191.buttonClick();
                break;
            }
            case 3: {
                C_86e622d440.instance.session.Close();
                C_d52334bc0e.instance.loginScreen.m_a0e0abbc0c();
                break;
            }
        }
    }
}
