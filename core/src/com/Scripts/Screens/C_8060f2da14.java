package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Actions.C_fe57871858;
import com.Scripts.Commands.*;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.*;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Dialogs.C_b5511762f1;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Entites.Monsters.C_e0315be8d1;
import com.Scripts.Entites.Npcs.C_13d6061729;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.*;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.InputCustoms.C_1ea83e5603;
import com.Scripts.InputCustoms.C_261fd587a8;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Items.C_a7d679783a;
import com.Scripts.Items.C_132fe1c121;
import com.Scripts.Models.*;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Skills.C_846732284d;
import com.Scripts.Skills.C_8fbad7c943;
import com.Scripts.Sounds.C_8cd067c951;
import com.Scripts.Tasks.C_777a6df75a;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

public class C_8060f2da14 implements C_e925b2220a, C_fe57871858 {
    public C_d52334bc0e screenManager;
    public static C_05bd58bbbc imgBgrItem;
    private C_05bd58bbbc imgBgr;
    private C_05bd58bbbc imgBgrBig;
    private C_05bd58bbbc imgBgrSmall;
    private C_05bd58bbbc imgTitle;
    private C_05bd58bbbc imgTitleFocus;
    private C_05bd58bbbc imgTitleSelect;
    private C_05bd58bbbc imgTitleSelectFocus;
    private C_05bd58bbbc imgBorderCoin;
    private C_05bd58bbbc imgBorderDiamond;
    private C_05bd58bbbc imgCoin;
    public static C_05bd58bbbc imgDiamond;
    private C_05bd58bbbc imgWallBag;
    private C_05bd58bbbc imgBgrInfoPlayer;
    private C_05bd58bbbc imgBgrInfoUpgrade;
    private C_05bd58bbbc imgBgrInfoBag;
    private C_05bd58bbbc imgBgrInfoCsBag;
    private C_05bd58bbbc imgIconHp;
    private C_05bd58bbbc imgIconMp;
    private C_05bd58bbbc imgIconDmg;
//    private Image imgCoinLock;
//    public static Image imgRuby;
    public static C_05bd58bbbc[] effectItemUpgrades;
    public static C_05bd58bbbc[] effectRedItemUpgrades;
    public static C_05bd58bbbc[] effectYellowItemUpgrades;
    public static C_05bd58bbbc[] bgrItemUpgrades;
    public static C_05bd58bbbc imgSelectItem;
    private C_05bd58bbbc imgBgrSkill;
    public static C_05bd58bbbc imgBgrPotential;
    public static C_05bd58bbbc imgBgrPotentialFocus;
    public static C_05bd58bbbc imgItemShop;
    public static C_05bd58bbbc imgItemShopFocus;
    public static C_05bd58bbbc imgItemShopClick;
    public static C_05bd58bbbc imgItemTrade;
    public static C_05bd58bbbc imgItemTradeFocus;
    public static C_05bd58bbbc imgItemTradeClick;
    public static C_05bd58bbbc imgArea;
    public static C_05bd58bbbc imgBgrAchivement;
    public static C_05bd58bbbc imgBgrGift;
    public static C_05bd58bbbc imgBtnSmall;
    public static C_05bd58bbbc imgBtnSmallFocus;
    public static C_05bd58bbbc imgBtnSmallClick;
    public static C_05bd58bbbc imgBtnMini;
    public static C_05bd58bbbc imgBtnMiniFocus;
    public static C_05bd58bbbc imgBtnMiniClick;
    public static C_05bd58bbbc imgClanMember;
    public static C_05bd58bbbc imgClanMemberFocus;
    public static C_05bd58bbbc imgClanMemberClick;
    private C_05bd58bbbc imgHintWay;
    public static C_05bd58bbbc[] imgGender;
    private C_a99e28ac79 cmdClose;
    private C_d029cf9a9b cmdBag;
    private C_d029cf9a9b cmdBox;
    private C_d029cf9a9b cmdOutFit;
    private C_d029cf9a9b cmdOutFitOther;
    private C_d029cf9a9b cmdInfoPlayer;
    private C_3d55315b4e itemUpgrade;
    private C_3d55315b4e itemNextUpgrade;
    private C_2f74640b42<C_3d55315b4e> itemsUpgrade;
    private C_2f74640b42<C_3d55315b4e> items;
    private C_3d55315b4e[] itemsBody;
    private C_2f74640b42<C_e0060ff81a> skills;
    private C_2f74640b42<C_6dfb2aae24> tabs;
    public C_2f74640b42<C_5006adf33a> areas;
    public C_2f74640b42<C_1bb6fca641> friends;
    private C_2f74640b42<C_f454fbb472> cmdFriends;
    public C_2f74640b42<C_1bb6fca641> enemys;
    public C_2f74640b42<C_e50562982d> tops;
    public C_2f74640b42<C_9c70538480> mapsSpaceship;
    public C_2f74640b42<C_ab6d298874> achievements;
    public C_2f74640b42<C_502580a7bb> gifts;
    public C_2f74640b42<C_d6bd892865> intrinsics;
    public C_2f74640b42<C_84b510341e> teams;
    private C_2f74640b42<C_f454fbb472> cmdTeams;
    private C_2f74640b42<C_f454fbb472> cmdClans;
    public C_2f74640b42<C_aff364bdb4> cmdChatGlobals;
    public C_2f74640b42<C_aff364bdb4> cmdChatServers;
    public C_2f74640b42<C_aff364bdb4> cmdChatTeams;
    public C_2f74640b42<C_aff364bdb4> cmdChatClans;
    public C_2f74640b42<C_429b671d1b> cmdChatPlayers;
    private C_2f74640b42<C_6f03f50c3f> cmdSettings;
    public C_2f74640b42<C_ed61f32055> cmdPlayerMiniGames;
    public C_2f74640b42<C_4a34c9410d> cmdPlayerInMaps;
    public C_2f74640b42<C_23f2ed9546> cmdSettingFocus;
    private C_2f74640b42<C_f838347e1c> cmdFlags;
    private C_3a6b0180d2[] cmdPotentials;
    public C_5f32b80cc3 tabInfo;
    private C_1ea83e5603 chatTxtField;
    public C_f454fbb472 cmdUpgrade;
    public C_0a98f7f7c1<String, C_2f74640b42<C_02a89de396>> itemsShop;
    public C_2f74640b42<C_b65988218d> cmdRewards;
    private C_261fd587a8 clientInput;
    private C_a99e28ac79 cmdChat;
    private C_44fa36fcc2 textChat;
    public C_22ff7b969a playerMenu;
    public C_e0315be8d1 petMenu;
    public C_22ff7b969a[] viewers;
    public C_2f74640b42<C_02a89de396> itemsTrade;
    public C_2f74640b42<C_02a89de396> itemsPlayerTrade;
    public C_f454fbb472 cmdTrade;
    private C_a99e28ac79 cmdAddCoin;
    private boolean isShowBag;
    private int typeShowOutFit;
    public boolean isShow;
    private int x;
    private int y;
    private int w;
    private int h;
    private int tabIndex;
    public int indexSelect;
    private int xScroll;
    private int yScroll;
    private int wScroll;
    private int hScroll;
    private int cmy;
    private int cmyTo;
    private int cmyLim;
    private int cmx;
    private int cmxTo;
    private int cmxLim;
    private int xScrollInfo;
    private int yScrollInfo;
    private int wScrollInfo;
    private int hScrollInfo;
    private int cmyInfo;
    private int cmyInfoTo;
    private int cmyInfoLim;
    private int cmxInfo;
    private int cmxInfoTo;
    private int cmxInfoLim;
    public int type;
    private int xPlayerBag;
    private int yPlayerBag;
    private int xInfoPlayerBag;
    private int yInfoPlayerBag;
    public boolean isNewMessageClan;
    public boolean isNewMessageTeam;
    private static final int DRAG_THRESHOLD = 18;

    private boolean isPointerDownInScroll;
    private boolean isPointerDownInScrollInfo;
    private boolean isTouchDownInScroll;
    private boolean isTouchDownInScrollInfo;

    private int touchStartXScroll;
    private int touchStartYScroll;
    private int lastDragXScroll;
    private int lastDragYScroll;

    private int touchStartXInfo;
    private int touchStartYInfo;
    private int lastDragXInfo;
    private int lastDragYInfo;

    private int pointerX;
    private int pointerY;
    private String upPointPotentialInfo;
    public C_2f74640b42<String> infosUpgrade;
    public C_2f74640b42<String> notifications;
    public C_2f74640b42<Integer> indexsUpgrade;
    private int indexUpgrade = -1;
    public int typeUpgrade;
    public int typeShop;
    public int pointShop;
    public long coinTrade;
    public long coinPlayerTrade;
    public boolean isLock;
    public boolean isPlayerLock;
    public boolean isAccept;
    public boolean isPlayerAccept;
    private long[] STONE_UPGRADE = new long[]{10, 30, 120, 480, 768, 1152, 2304, 9216, 16384, 40960, 163840, 327680, 655360, 1310720, 2621440, 5242880, 14141867, 23723806, 41516660};
    private int[] XU_UPGRADE_STONE = new int[]{500, 1000, 2000, 4000, 10000, 40000, 100000, 250000, 600000, 1000000, 2000000};
    private long[] STONE = new long[]{1, 4, 16, 64, 256, 1024, 4096, 16384, 65536, 262144, 1048576, 3096576};
    private String[] strFlags;
    private String[] infoFlags;
    public int[] iconFlags;
    private C_47cd57904f autoChat;
    private int delayChat;
    private String contentChat;
    private String strChat;

    private static final int VIEW_ITEM_BAG = 0;
    private static final int VIEW_ITEM_BODY = 1;
    private static final int VIEW_ITEM_BOX = 2;
    private static final int VIEW_ITEM_UPGRADE_BAG = 3;
    private static final int VIEW_ITEM_UPGRADE_TAB = 4;
    private static final int VIEW_ITEM_UPGRADE_LIST = 5;
    private static final int VIEW_TIEM_SHOP = 6;
    private static final int VIEW_ITEM_SHOP_BAG = 7;
    private static final int VIEW_ITEM_TRADE_BAG = 8;
    private static final int VIEW_ITEM_TRADE = 9;
    private static final int VIEW_ITEM_TRADE_PLAYER = 10;
    private static final int VIEW_ITEM_VIEW_PLAYER = 11;
    private static final int VIEW_ITEM_DISCIPLE = 12;
    private static final int VIEW_TIEM_REWARD = 13;
    private static final int VIEW_ITEM_PET = 14;
    private static final int VIEW_ITEM_GIFT = 15;

    private int indexTabDisciple;
    private C_2f74640b42<C_d029cf9a9b> cmdTabDisciples;
    public int giftType;
    public boolean[] isLightBag;
    public C_47cd57904f autoItem;
    public int statusPickMe;
    public String winnerNamePickMe = "";
    public String winnerCoinPickMe;
    public String winnerCoinJoinedPickMe;
    public long totalPickMe;
    public int countPlayerPickMe;
    public long coinJoinPickMe;
    public long endTimePickMe;
    public C_2f74640b42<String> randomsPickMe = new C_2f74640b42<>();
    public String resultPickMe = "";
    public int cmyPickMe = 0;
    public int speedPickMe = 12;
    public int indexPickMe = 0;
    public int pickMeID = -1;
    public C_f454fbb472 cmdHuongDanPickMe;
    public C_f454fbb472 cmdJoinPickMe;
    public C_f454fbb472 cmdLucky;
    public C_2f74640b42<C_02a89de396> itemsLucky = new C_2f74640b42<C_02a89de396>();
    public int indexLucky = -1;
    public String requireLucky = "50 Kim cương";

    public C_8060f2da14(C_d52334bc0e screenManager) {
        try {
            this.screenManager = screenManager;
            imgBgrBig = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr");
            imgBgrSmall = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_small");
            cmdClose = new C_a99e28ac79("MainImages/Panels/btn_close", "MainImages/Panels/btn_close_focus", "MainImages/Panels/btn_close_click", this, 1, null);
            imgTitle = C_19d3544ad4.m_641c80751b("MainImages/Panels/Button2_70");
            imgTitleFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/Button1_711");
            imgTitleSelect = C_19d3544ad4.m_641c80751b("MainImages/Panels/Button1_71");
            imgTitleSelectFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/Button1_711");
            imgBgrItem = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_item");
            imgBorderCoin = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_border_coin");
            imgBorderDiamond = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_border_diamond");
            imgCoin = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_coin");
            imgDiamond = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_diamond");
//            imgCoinLock = GameCanvas.LoadImage("MainImages/Panels/img_coin_lock");
//            imgRuby = GameCanvas.LoadImage("MainImages/Panels/img_ruby");
            C_05bd58bbbc v_ed5984cedd = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_bag");
            C_05bd58bbbc v_be7b39afdf = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_bag_click");
            imgWallBag = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_wall_bag");
            imgBgrInfoPlayer = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_info_player");
            imgBgrInfoUpgrade = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_info_upgrade");
            imgBgrInfoBag = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_info_bag");
            imgBgrInfoCsBag = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_info_cs_bag");
            imgIconHp = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_icon_hp");
            imgIconMp = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_icon_mp");
            imgIconDmg = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_icon_dmg");
            imgSelectItem = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_click_item");
            imgBgrSkill = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_skill1");
            imgBgrPotential = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_potential");
            imgBgrPotentialFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_potential_focus");
            imgHintWay = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_hint_way");
            imgItemShop = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_shop");
            imgItemShopClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_shop_click");
            imgItemShopFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_shop_focus");
            imgItemTrade = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_trade");
            imgItemTradeClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_trade_click");
            imgItemTradeFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_item_trade_focus");
            imgArea = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_area");
            imgBgrAchivement = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_achivement");
            imgBgrGift = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_bgr_gift");
            imgBtnSmall = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_small");
            imgBtnSmallFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_small_focus");
            imgBtnSmallClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_small_click");
            imgBtnMini = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_cmd_mini");
            imgBtnMiniFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_cmd_mini_focus");
            imgBtnMiniClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_cmd_mini_click");
            imgClanMember = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_clan_member");
            imgClanMemberClick = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_clan_member_click");
            imgClanMemberFocus = C_19d3544ad4.m_641c80751b("MainImages/Panels/btn_clan_member_focus");
            effectItemUpgrades = new C_05bd58bbbc[4];
            for (int i = 0; i < effectItemUpgrades.length; i++) {
                effectItemUpgrades[i] = C_19d3544ad4.m_641c80751b("MainImages/Panels/EffectItemUpgrades/eff" + i);
            }
            effectRedItemUpgrades = new C_05bd58bbbc[4];
            for (int i = 0; i < effectRedItemUpgrades.length; i++) {
                effectRedItemUpgrades[i] = C_19d3544ad4.m_641c80751b("MainImages/Panels/EffectItemUpgrades/effr" + i);
            }
            effectYellowItemUpgrades = new C_05bd58bbbc[4];
            for (int i = 0; i < effectYellowItemUpgrades.length; i++) {
                effectYellowItemUpgrades[i] = C_19d3544ad4.m_641c80751b("MainImages/Panels/EffectItemUpgrades/effy" + i);
            }
            bgrItemUpgrades = new C_05bd58bbbc[5];
            for (int i = 0; i < bgrItemUpgrades.length; i++) {
                bgrItemUpgrades[i] = C_19d3544ad4.m_641c80751b("MainImages/Panels/EffectItemUpgrades/bg" + i);
            }
            imgGender = new C_05bd58bbbc[4];
            for (int i = 0; i < imgGender.length; i++) {
                imgGender[i] = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_gender_" + i);
            }
            cmdBag = new C_d029cf9a9b("Túi đồ", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 4, 0);
            cmdBox = new C_d029cf9a9b("Rương đồ", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 4, 1);
            cmdOutFit = new C_d029cf9a9b("T.bị chính", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 4, 2);
            cmdOutFitOther = new C_d029cf9a9b("T.bị phụ", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 4, 4);
            cmdInfoPlayer = new C_d029cf9a9b("Thông tin", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 4, 3);
            cmdTabDisciples = new C_2f74640b42<C_d029cf9a9b>();
            cmdTabDisciples.Add(new C_d029cf9a9b("Thông tin", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 77, 0));
            cmdTabDisciples.Add(new C_d029cf9a9b("Kĩ năng", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 77, 1));
            cmdTabDisciples.Add(new C_d029cf9a9b("Trạng thái", v_ed5984cedd, v_ed5984cedd, v_be7b39afdf, this, 77, 2));
            cmdChat = new C_a99e28ac79("MainImages/Panels/btn_small", "MainImages/Panels/btn_small_focus", "MainImages/Panels/btn_small_click", this, 51, null);
            cmdChat.caption = "Chat";


            textChat = new C_44fa36fcc2("MainImages/Panels/input_chat");
            textChat.command = cmdChat;
            textChat.name = "Nhập nội dung chat";
            textChat.maxTextLength = 200;
            itemUpgrade = new C_3d55315b4e(this, 19, null);
            itemNextUpgrade = new C_3d55315b4e(this, 20, null);
            cmdUpgrade = new C_f454fbb472("Cường hóa", this, 21, null);
            cmdTrade = new C_f454fbb472("Khóa", this, 59, null);
            cmdHuongDanPickMe = new C_f454fbb472("Hướng dẫn", this, 95, null);
            cmdJoinPickMe = new C_f454fbb472("Tham gia", this, 96, null);
            cmdLucky = new C_f454fbb472("Chọn", this, 97, null);
            cmdAddCoin = new C_a99e28ac79("MainImages/Panels/btn_add", "MainImages/Panels/btn_add_focus", "MainImages/Panels/btn_add_click", this, 60, null);
            cmdPotentials = new C_3a6b0180d2[4];
            for (int i = 0; i < cmdPotentials.length; i++) {
                cmdPotentials[i] = new C_3a6b0180d2(this, 16, i);
                cmdPotentials[i].icon = C_19d3544ad4.m_641c80751b("MainImages/Panels/img_potential_" + i);
            }
            upPointPotentialInfo = "# tiềm năng tăng 1đ";
            isShowBag = true;
            typeShowOutFit = 0;
            tabs = new C_2f74640b42<>();
            tabInfo = new C_5f32b80cc3();
            items = new C_2f74640b42<>();
            itemsUpgrade = new C_2f74640b42<>();
            areas = new C_2f74640b42<>();
            itemsBody = new C_3d55315b4e[20];
            skills = new C_2f74640b42<>();
            enemys = new C_2f74640b42<>();
            friends = new C_2f74640b42<>();
            cmdFriends = new C_2f74640b42<>();
            tops = new C_2f74640b42<>();
            mapsSpaceship = new C_2f74640b42<>();
            achievements = new C_2f74640b42<>();
            gifts = new C_2f74640b42<>();
            teams = new C_2f74640b42<>();
            cmdTeams = new C_2f74640b42<>();
            cmdClans = new C_2f74640b42<>();
            cmdChatGlobals = new C_2f74640b42<>();
            cmdChatServers = new C_2f74640b42<>();
            cmdChatClans = new C_2f74640b42<>();
            cmdChatTeams = new C_2f74640b42<>();
            cmdChatPlayers = new C_2f74640b42<>();
            infosUpgrade = new C_2f74640b42<>();
            notifications = new C_2f74640b42<>();
            indexsUpgrade = new C_2f74640b42<>();
            itemsShop = new C_0a98f7f7c1<>();
            itemsTrade = new C_2f74640b42<>();
            itemsPlayerTrade = new C_2f74640b42<>();
            cmdSettings = new C_2f74640b42<>();
            cmdFlags = new C_2f74640b42<>();
            cmdPlayerMiniGames = new C_2f74640b42<>();
            cmdPlayerInMaps = new C_2f74640b42<>();
            cmdSettingFocus = new C_2f74640b42<>();
            cmdRewards = new C_2f74640b42<>();
            intrinsics = new C_2f74640b42<>();
            infosUpgrade.Add("- Vào túi đồ chọn trang bị cần cường hóa");
            infosUpgrade.Add("- Sau đó chọn đá cường hóa");
            infosUpgrade.Add("- Có thể chọn thêm Bùa bảo vệ để chống giảm cấp khi cường hóa thất bại (chỉ có thể sử dụng đối với trang bị từ cấp 8 trở lên)");
            infosUpgrade.Add("- Cường hóa thất bại có thể bị giảm cấp nhưng không bị giảm chỉ số gốc");
            strFlags = new String[]{"Tắt", "Đồ sát", "Cờ đen", "Cờ Đỏ", "Cờ Xanh", "Cờ Vàng", "Cờ Lục", "Cờ Cam", "Cờ Tím", "Cờ Lam"};
            infoFlags = new String[]{"Tăng 0% exp, xu khi đánh quái", "Tăng 20% exp, xu khi đánh quái", "Tăng 15% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái", "Tăng 10% exp, xu khi đánh quái"};
            strChat = "Nhập nội dung chat";
            chatTxtField = new C_1ea83e5603();
            chatTxtField.parentScreen = this;
            clientInput = new C_261fd587a8();
            clientInput.chatable = this;
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public void Update() {
        try {
            C_02a89de396.Update();
            if (tabInfo.isShow) {
                tabInfo.Update();
                return;
            }
            if (chatTxtField.isShow) {
                chatTxtField.Update();
                return;
            }
            if (clientInput.isShow) {
                clientInput.Update();
                return;
            }
            if (isPointerDownInScroll) {
                int dy = pointerY - lastDragYScroll;
                if (dy != 0) {
                    cmyTo -= dy;
                    lastDragYScroll = pointerY;
                }

                int dx = pointerX - lastDragXScroll;
                if (dx != 0) {
                    cmxTo -= dx;
                    lastDragXScroll = pointerX;
                }
            }

            if (isPointerDownInScrollInfo) {
                int dy = pointerY - lastDragYInfo;
                if (dy != 0) {
                    cmyInfoTo -= dy;
                    lastDragYInfo = pointerY;
                }

                int dx = pointerX - lastDragXInfo;
                if (dx != 0) {
                    cmxInfoTo -= dx;
                    lastDragXInfo = pointerX;
                }
            }

            if (!isPointerDownInScroll) {
                if (cmyTo < 0) {
                    cmyTo = 0;
                }
                if (cmyTo > cmyLim) {
                    cmyTo = cmyLim;
                }
                if (cmxTo < 0) {
                    cmxTo = 0;
                }
                if (cmxTo > cmxLim) {
                    cmxTo = cmxLim;
                }
            }
            if (cmy < cmyTo) {
                int num = cmyTo - cmy >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmy += num;
            } else if (cmy > cmyTo) {
                int num = cmy - cmyTo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmy -= num;
            }
            if (cmx < cmxTo) {
                int num = cmxTo - cmx >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmx += num;
            } else if (cmx > cmxTo) {
                int num = cmx - cmxTo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmx -= num;
            }
            if (!isPointerDownInScrollInfo) {
                if (cmyInfoTo < 0) {
                    cmyInfoTo = 0;
                }
                if (cmyInfoTo > cmyInfoLim) {
                    cmyInfoTo = cmyInfoLim;
                }
                if (cmxInfoTo < 0) {
                    cmxInfoTo = 0;
                }
                if (cmxInfoTo > cmxInfoLim) {
                    cmxInfoTo = cmxInfoLim;
                }
            }
            if (cmyInfo < cmyInfoTo) {
                int num = cmyInfoTo - cmyInfo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmyInfo += num;
            } else if (cmyInfo > cmyInfoTo) {
                int num = cmyInfo - cmyInfoTo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmyInfo -= num;
            }
            if (cmxInfo < cmxInfoTo) {
                int num = cmxInfoTo - cmxInfo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmxInfo += num;
            } else if (cmxInfo > cmxInfoTo) {
                int num = cmxInfo - cmxInfoTo >> 1;
                if (num < 1) {
                    num = 1;
                }
                cmxInfo -= num;
            }
            textChat.Update();
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public void Paint(C_a97feab23d g) {
        try {
            g.m_6a84df0078();
            for (int i = 0; i < tabs.Count(); i++) {
                C_6dfb2aae24 v_fdc5ee2216 = tabs.Get(i);
                v_fdc5ee2216.Paint(g, tabIndex == i);
                if (((v_fdc5ee2216.type == C_6dfb2aae24.tabChatTeam.type && isNewMessageTeam)
                        || (v_fdc5ee2216.type == C_6dfb2aae24.tabChatClan.type && isNewMessageClan)
                        || (v_fdc5ee2216.type == C_6dfb2aae24.tabChatPlayer.type && m_408f588920())) && C_19d3544ad4.gameTick % 30 < 15) {
                    g.m_ce36af8041(C_cc9dce58d5.imgLight, v_fdc5ee2216.x + v_fdc5ee2216.w / 2, v_fdc5ee2216.y + v_fdc5ee2216.h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
                }
            }
            g.m_ce36af8041(imgBgr, x, y);
            cmdClose.Paint(g);

            switch (type) {
                case 0:
                    m_82b255a8cd(g);
                    break;
                case 1:
                    m_63b3c7c814(g);
                    break;
                case 2:
                    m_b8631f6502(g);
                    break;
                case 3:
                    m_cb991ba06e(g);
                    break;
                case 4:
                    m_d57269bb2f(g);
                    break;
                case 5:
                    m_0533ab4358(g);
                    break;
                case 6:
                    m_c8abd01737(g);
                    break;
                case 7:
                    m_4e93c853a1(g);
                    break;
                case 8:
                    m_9fedbbd842(g);
                    break;
                case 9:
                    m_d4462fcee1(g);
                    break;
                case 10:
                    m_b7a7015cd5(g);
                    break;
                case 11:
                    m_c57c62e188(g);
                    break;
                case 12:
                    m_919498ffc7(g);
                    break;
                case 13:
                    m_83291d3641(g);
                    break;
                case 14:
                    m_4dea335ba2(g);
                    break;
                case 15:
                    m_bab24637e1(g);
                    break;
                case 16:
                    m_0c0f8cdc0e(g);
                    break;
                case 17:
                    m_eea789093d(g);
                    break;
                case 18:
                    m_752f2249cb(g);
                    break;
                case 19:
                    m_ee21f5e4d9(g);
                    break;
                case 20:
                    m_6514e2c24d(g);
                    break;
                case 21:
                    m_405381bf82(g);
                    break;
                case 22:
                    m_0552d106ae(g);
                    break;
                case 23:
                    m_db90e6646b(g);
                    break;
                case 24:
                    m_e66212be59(g);
                    break;
                case 25:
                    m_ee49ed26b0(g);
                    break;
                case 26:
                    m_98e0e97023(g);
                    break;
                case 27:
                    m_2baff87747(g);
                    break;
                case 28:
                    m_18032eb322(g);
                    break;
                case 29:
                    m_e58ac87408(g);
                    break;
                case 30:
                    m_0d4ab53465(g);
                    break;
                case 31:
                    m_c9794f6305(g);
                    break;
                case 32:
                    m_a3e585dcf1(g);
                    break;
                case 33:
                    m_e402c5a566(g);
                    break;
                case 34:
                    m_477a6ec2e2(g);
                    break;
            }
            g.m_6a84df0078();
            if (tabInfo.isShow) {
                tabInfo.Paint(g);
            }
            if (chatTxtField.isShow) {
                chatTxtField.Paint(g);
            }
            if (clientInput.isShow) {
                clientInput.Paint(g);
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    public void m_30e852c0f7() {
        isShow = true;
    }

    public void Close() {
        isShow = false;
        if (!isAccept && tabs.Contains(C_6dfb2aae24.tabTrade)) {
            C_a7c56f31b9.m_0cb0e135b2(2, -1, -1, -1);
        }
        typeShop = 0;
    }

    public void m_3c645f0aed(int type) {
        try {
            this.type = type;
            tabIndex = 0;
            indexUpgrade = -1;
            itemsUpgrade.Clear();
            indexsUpgrade.Clear();
            tabs.Clear();
            teams.Clear();
            itemsTrade.Clear();
            itemsPlayerTrade.Clear();
            isAccept = false;
            isLock = false;
            isPlayerAccept = false;
            isPlayerLock = false;
            coinTrade = 0;
            coinPlayerTrade = 0;
            imgBgr = imgBgrBig;
            isShowBag = true;
            typeShowOutFit = 0;
            switch (type) {
                case 0:
                case 1:
                case 26:
                case 31:
                case 32:
                    tabs.Add(C_6dfb2aae24.tabInventory);
                    tabs.Add(C_6dfb2aae24.tabSkill);
                    tabs.Add(C_6dfb2aae24.tabIntrinsic);
                    if (C_22ff7b969a.disciple != null) {
                        indexTabDisciple = 0;
                        tabs.Add(C_6dfb2aae24.tabDisciple);
                    }
                    petMenu = C_22ff7b969a.pet;
                    tabs.Add(C_6dfb2aae24.tabPet);
                    break;
                case 2:
                    tabs.Add(C_6dfb2aae24.tabUpgrade);
                    tabs.Add(C_6dfb2aae24.tabInventory);
                    break;
                case 3:
                    for (int i = 0; i < itemsShop.Count(); i++) {
                        tabs.Add(new C_6dfb2aae24(itemsShop.KeyAt(i), 3));
                    }
                    tabs.Add(C_6dfb2aae24.tabInventory);
                    break;
                case 4:
                case 5:
                    tabs.Add(C_6dfb2aae24.tabTask);
                    tabs.Add(C_6dfb2aae24.tabTaskOrther);
                    break;
                case 6:
                    tabs.Add(C_6dfb2aae24.tabArea);
                    break;
                case 7:
                    tabs.Add(C_6dfb2aae24.tabFriend);
                    break;
                case 8:
                    tabs.Add(C_6dfb2aae24.tabEnemy);
                    break;
                case 9:
                    tabs.Add(C_6dfb2aae24.tabTop);
                    break;
                case 10:
                    tabs.Add(C_6dfb2aae24.tabMapSpaceship);
                    break;
                case 11:
                    tabs.Add(C_6dfb2aae24.tabAchievement);
                    break;
                case 12:
                    tabs.Add(C_6dfb2aae24.tabNotification);
                    break;
                case 13:
                    tabs.Add(C_6dfb2aae24.tabTeam);
                    tabs.Add(new C_6dfb2aae24("Tin nhắn", 16));
                    break;
                case 14:
                case 15:
                case 16:
                case 17:
                case 24:
                    tabs.Add(C_6dfb2aae24.tabChatGlobal);
                    tabs.Add(C_6dfb2aae24.tabChatTeam);
                    tabs.Add(C_6dfb2aae24.tabChatClan);
                    tabs.Add(C_6dfb2aae24.tabChatPlayer);
                    tabs.Add(C_6dfb2aae24.tabChatServer);
                    break;
                case 18:
                    tabs.Add(C_6dfb2aae24.tabTrade);
                    tabs.Add(C_6dfb2aae24.tabInventory);
                    break;
                case 19:
                case 20:
                    tabs.Add(C_6dfb2aae24.tabClanInfo);
                    tabs.Add(C_6dfb2aae24.tabClanMember);
                    tabs.Add(new C_6dfb2aae24("Tin nhắn", 15));
                    break;
                case 21:
                    tabs.Add(C_6dfb2aae24.tabViewPlayer);
                    if (viewers != null && viewers.length > 1) {
                        tabs.Add(new C_6dfb2aae24("Đệ tử", C_6dfb2aae24.tabViewPlayer.type));
                    }
                    tabs.Add(C_6dfb2aae24.tabPet);
                    break;
                case 22:
                    tabs.Add(C_6dfb2aae24.tabSetting);
                    break;
                case 23:
                    tabs.Add(C_6dfb2aae24.tabFlag);
                    break;
                case 25:
                    tabs.Add(C_6dfb2aae24.tabMiniGame);
                    break;
                case 27:
                    tabs.Add(C_6dfb2aae24.tabReward);
                    break;
                case 28:
                    tabs.Add(C_6dfb2aae24.tabGift);
                    break;
                case 29:
                    tabs.Add(C_6dfb2aae24.tabPlayerInMap);
                    tabs.Add(C_6dfb2aae24.tabSettingFocus);
                    break;
                case 33:
                    tabs.Add(C_6dfb2aae24.tabPickMe);
                    break;
                case 34:
                    tabs.Add(C_6dfb2aae24.tabLucky);
                    tabs.Add(C_6dfb2aae24.tabInventory);
                    break;
            }
            w = imgBgr.m_07a912561e();
            h = imgBgr.m_831f5eb1fe();
            x = (C_19d3544ad4.w - w) / 2;
            y = (C_19d3544ad4.h - h) / 2;
            cmdClose.x = x + w + 10;
            cmdClose.y = y + 10;
            m_791f83fc75(type);
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    private void setTabPosition() {
        for (int i = 0; i < tabs.Count(); i++) {
            C_6dfb2aae24 v_fdc5ee2216 = tabs.Get(i);
            v_fdc5ee2216.isShow = true;
            if (tabIndex == i) {
                v_fdc5ee2216.image = imgTitleSelect;
                v_fdc5ee2216.imageClick = imgTitleSelectFocus;
                v_fdc5ee2216.imageFocus = imgTitleSelectFocus;
            } else {
                v_fdc5ee2216.image = imgTitle;
                v_fdc5ee2216.imageClick = imgTitleFocus;
                v_fdc5ee2216.imageFocus = imgTitleFocus;
            }
            v_fdc5ee2216.w = v_fdc5ee2216.image.m_07a912561e();
            v_fdc5ee2216.h = v_fdc5ee2216.image.m_831f5eb1fe();
            v_fdc5ee2216.x = x + 20 + v_fdc5ee2216.w * i;
            v_fdc5ee2216.y = y - v_fdc5ee2216.h + 5;
            v_fdc5ee2216.caption = v_fdc5ee2216.name;
            v_fdc5ee2216.anchor = C_e21e0cb3e3.TOP_LEFT;
            v_fdc5ee2216.actionId = 2;
            v_fdc5ee2216._object = i;
            v_fdc5ee2216.actionListener = this;
        }
    }

    private void m_791f83fc75(int type) {
        this.type = type;
        C_a7c56f31b9.instance.m_791f83fc75(true, type);
        indexSelect = -1;
        setTabPosition();
        switch (type) {
            case 0:
                m_9762bd7053();
                break;
            case 1:
                m_5f7db879af();
                break;
            case 2:
                m_76c0f6109c();
                break;
            case 3:
                m_423d5502c5();
                break;
            case 4:
                m_690c20e215();
                break;
            case 5:
                m_b5693e180d();
                break;
            case 6:
                m_4b04301dc2();
                break;
            case 7:
                m_3e7a5c21c0();
                break;
            case 8:
                m_d37579e2f1();
                break;
            case 9:
                m_d328bbe940();
                break;
            case 10:
                m_4787b1ca06();
                break;
            case 11:
                m_8827e2ae67();
                break;
            case 12:
                m_c056ddf26c();
                break;
            case 13:
                m_b81f7dcce1();
                break;
            case 14:
                m_15c1c359d8();
                break;
            case 15:
                m_7e288decaf();
                break;
            case 16:
                m_c239a3bb85();
                break;
            case 17:
                m_8a1aeb21cc();
                break;
            case 18:
                m_41b483a237();
                break;
            case 19:
                m_81604f1777();
                break;
            case 20:
                m_de966aa6e8();
                break;
            case 21:
                m_47a79e2990();
                break;
            case 22:
                m_95ff0b943a();
                break;
            case 23:
                m_253c8b8c75();
                break;
            case 24:
                m_6e6b462096();
                break;
            case 25:
                m_291eca68cf();
                break;
            case 26:
                m_aefc8a723b();
                break;
            case 27:
                m_77bff78859();
                break;
            case 28:
                m_9ea104245b();
                break;
            case 29:
                m_2bc692c9a7();
                break;
            case 30:
                m_571930c4c7();
                break;
            case 31:
                m_845bebab22();
                break;
            case 32:
                m_308c750bba();
                break;
            case 33:
                m_5a91458bb1();
                break;
            case 34:
                m_c13b272940();
                break;
        }
    }

    public void KeyPress(int v_30389ed62e) {
        if (tabInfo.isShow) {
            tabInfo.KeyPress(v_30389ed62e);
            return;
        }
        if (chatTxtField.isShow) {
            chatTxtField.KeyPress(v_30389ed62e);
        }
        if (clientInput.isShow) {
            clientInput.KeyPress(v_30389ed62e);
            return;
        }
        if (type == 14 || type == 15 || type == 16 || type == 17) {
            textChat.KeyPress(v_30389ed62e);
        }
        if (type == 0 && v_30389ed62e == Input.Keys.F1 && indexSelect >= 0 && indexSelect <= items.Count() && isShowBag) {
            try {
                items.Get(indexSelect).PerformAction();
            } catch (Exception ex) {
                C_c1ab3d310e.m_0a0c2016d4(ex);
            }
        }
        if (type == 2 && v_30389ed62e == Input.Keys.ENTER) {
            cmdUpgrade.PerformAction();
        }
    }

    public void PointerMove(int x, int y) {
        if (tabInfo.isShow) {
            tabInfo.PointerMove(x, y);
            return;
        }
        if (chatTxtField.isShow) {
            chatTxtField.PointerMove(x, y);
            return;
        }
        if (clientInput.isShow) {
            clientInput.PointerMove(x, y);
            return;
        }

        pointerX = x;
        pointerY = y;

        if (isTouchDownInScroll && !isPointerDownInScroll) {
            if (Math.abs(x - touchStartXScroll) > DRAG_THRESHOLD
                    || Math.abs(y - touchStartYScroll) > DRAG_THRESHOLD) {
                isPointerDownInScroll = true;
                lastDragXScroll = x;
                lastDragYScroll = y;
                C_19d3544ad4.PointerClickX = -100000;
                C_19d3544ad4.PointerClickY = -100000;
                return;
            }
        }

        if (isTouchDownInScrollInfo && !isPointerDownInScrollInfo) {
            if (Math.abs(x - touchStartXInfo) > DRAG_THRESHOLD
                    || Math.abs(y - touchStartYInfo) > DRAG_THRESHOLD) {
                isPointerDownInScrollInfo = true;
                lastDragXInfo = x;
                lastDragYInfo = y;
                C_19d3544ad4.PointerClickX = -100000;
                C_19d3544ad4.PointerClickY = -100000;
                return;
            }
        }

        if (isPointerDownInScroll || isPointerDownInScrollInfo) {
            return;
        }

        if (cmdClose.PointerMove(x, y)) {
            return;
        }
        for (C_6dfb2aae24 v_9e03b759c2 : tabs) {
            if (v_9e03b759c2.PointerMove(x, y)) {
                return;
            }
        }

        switch (type) {
            case 0: {
                if (cmdBag.PointerMove(x, y)) {
                    break;
                }
                if (cmdBox.PointerMove(x, y)) {
                    break;
                }
                if (cmdOutFit.PointerMove(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerMove(x, y)) {
                    break;
                }
                if (cmdInfoPlayer.PointerMove(x, y)) {
                    break;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 1: {
                for (int i = 0; i < skills.Count(); i++) {
                    if (skills.Get(i).PointerMove(x + cmx, y)) {
                        return;
                    }
                }
                for (int i = 0; i < cmdPotentials.length; i++) {
                    if (cmdPotentials[i].PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 2: {
                if (itemUpgrade.PointerMove(x, y)) {
                    break;
                }
                if (itemNextUpgrade.PointerMove(x, y)) {
                    break;
                }
                if (cmdUpgrade.PointerMove(x, y)) {
                    break;
                }
                for (int i = 0; i < itemsUpgrade.Count(); i++) {
                    if (itemsUpgrade.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 3: {
                if (tabIndex >= 0 && tabIndex < itemsShop.Count()) {
                    C_2f74640b42<C_02a89de396> items = itemsShop.ElementAt(tabIndex).getValue();
                    for (int i = 0; i < items.Count(); i++) {
                        if (items.Get(i).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 4: {
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 6: {
                for (int i = 0; i < areas.Count(); i++) {
                    if (areas.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 7: {
                for (int i = 0; i < cmdFriends.Count(); i++) {
                    if (cmdFriends.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < friends.Count(); i++) {
                    if (friends.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 8: {
                for (int i = 0; i < enemys.Count(); i++) {
                    if (enemys.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 9: {
                for (int i = 0; i < tops.Count(); i++) {
                    if (tops.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 10: {
                for (int i = 0; i < mapsSpaceship.Count(); i++) {
                    if (mapsSpaceship.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 11: {
                for (int i = 0; i < achievements.Count(); i++) {
                    if (achievements.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 13: {
                for (int i = 0; i < cmdTeams.Count(); i++) {
                    if (cmdTeams.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < teams.Count(); i++) {
                    if (teams.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                if (C_22ff7b969a.me.team != null) {
                    for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
                        if (C_22ff7b969a.me.team.members.Get(i).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 14: {
                if (cmdChat.PointerMove(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatGlobals.Count(); i++) {
                    if (cmdChatGlobals.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 15: {
                if (cmdChat.PointerMove(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatClans.Count(); i++) {
                    if (cmdChatClans.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 16: {
                if (cmdChat.PointerMove(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatTeams.Count(); i++) {
                    if (cmdChatTeams.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 17: {
                if (cmdChat.PointerMove(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatPlayers.Count(); i++) {
                    if (cmdChatPlayers.Get(i).PointerMove(x + cmxInfo, y)) {
                        return;
                    }
                }
                if (indexSelect >= 0 && indexSelect < cmdChatPlayers.Count()) {
                    C_2f74640b42<C_aff364bdb4> messages = cmdChatPlayers.Get(indexSelect).messages;
                    for (int i = 0; i < messages.Count(); i++) {
                        if (messages.Get(i).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 18: {
                for (int i = 0; i < itemsTrade.Count(); i++) {
                    if (itemsTrade.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsPlayerTrade.Count(); i++) {
                    if (itemsPlayerTrade.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                if (cmdAddCoin.PointerMove(x, y)) {
                    return;
                }
                if (cmdTrade.PointerMove(x, y)) {
                    return;
                }
                break;
            }
            case 19: {
                for (int i = 0; i < cmdClans.Count(); i++) {
                    if (cmdClans.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 20: {
                C_647d249717 clan = C_22ff7b969a.me.clan;
                if (clan != null) {
                    for (int i = 0; i < clan.members.Count(); i++) {
                        if (clan.members.Get(i).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 21: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerMove(x, y)) {
                        return;
                    }
                }
                if (cmdOutFit.PointerMove(x, y)) {
                    return;
                }
                if (cmdOutFitOther.PointerMove(x, y)) {
                    return;
                }
                break;
            }
            case 22: {
                for (int i = 0; i < cmdSettings.Count(); i++) {
                    if (cmdSettings.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 23: {
                for (int i = 0; i < cmdFlags.Count(); i++) {
                    if (cmdFlags.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 25: {
                for (int i = 0; i < cmdPlayerMiniGames.Count(); i++) {
                    if (cmdPlayerMiniGames.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 26: {
                if (cmdOutFit.PointerMove(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerMove(x, y)) {
                    break;
                }
                for (int i = 0; i < cmdTabDisciples.Count(); i++) {
                    if (cmdTabDisciples.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                if (indexTabDisciple == 0) {
                    for (int i = 0; i < itemsBody.length; i++) {
                        if (itemsBody[i].PointerMove(x, y)) {
                            return;
                        }
                    }
                } else if (indexTabDisciple == 1) {
                    for (int i = 0; i < skills.Count(); i++) {
                        if (skills.Get(i).PointerMove(x + cmx, y)) {
                            return;
                        }
                    }
                    for (int i = 0; i < cmdPotentials.length; i++) {
                        if (cmdPotentials[i].PointerMove(x, y)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 27: {
                for (int i = 0; i < cmdRewards.Count(); i++) {
                    for (int j = 0; j < cmdRewards.Get(i).items.Count(); j++) {
                        if (cmdRewards.Get(i).items.Get(j).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                    if (cmdRewards.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 28: {
                for (int i = 0; i < gifts.Count(); i++) {
                    C_502580a7bb _cmd = gifts.Get(i);
                    for (int j = 0; j < _cmd.items.Count(); j++) {
                        if (_cmd.items.Get(j).PointerMove(x, y + cmy)) {
                            return;
                        }
                    }
                    if (_cmd.PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 29: {
                for (int i = 0; i < cmdPlayerInMaps.Count(); i++) {
                    if (cmdPlayerInMaps.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 30: {
                for (int i = 0; i < cmdSettingFocus.Count(); i++) {
                    if (cmdSettingFocus.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 31: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 32: {
                for (int i = 0; i < intrinsics.Count(); i++) {
                    if (intrinsics.Get(i).PointerMove(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 33: {
                if (statusPickMe == 0) {
                    if (cmdHuongDanPickMe.PointerMove(x, y)) {
                        return;
                    }
                    if (cmdJoinPickMe.PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 34: {
                if (cmdLucky.PointerMove(x, y)) {
                    return;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerMove(x, y)) {
                        return;
                    }
                }
                break;
            }
        }
    }

    public void PointerClicked(int x, int y) {
        if (tabInfo.isShow) {
            tabInfo.PointerClicked(x, y);
            return;
        }
        if (chatTxtField.isShow) {
            chatTxtField.PointerClicked(x, y);
            return;
        }
        if (clientInput.isShow) {
            clientInput.PointerClicked(x, y);
            return;
        }
        if (cmdClose.PointerClicked(x, y)) {
            return;
        }
        for (C_6dfb2aae24 v_9e03b759c2 : tabs) {
            if (v_9e03b759c2.PointerClicked(x, y)) {
                return;
            }
        }
        pointerX = x;
        pointerY = y;

        isPointerDownInScroll = false;
        isPointerDownInScrollInfo = false;

        isTouchDownInScroll = (x >= xScroll && x <= xScroll + wScroll
                && y >= yScroll && y <= yScroll + hScroll);

        isTouchDownInScrollInfo = (!isTouchDownInScroll
                && x >= xScrollInfo && x <= xScrollInfo + wScrollInfo
                && y >= yScrollInfo && y <= yScrollInfo + hScrollInfo);

        if (isTouchDownInScroll) {
            touchStartXScroll = x;
            touchStartYScroll = y;
            lastDragXScroll = x;
            lastDragYScroll = y;
        }

        if (isTouchDownInScrollInfo) {
            touchStartXInfo = x;
            touchStartYInfo = y;
            lastDragXInfo = x;
            lastDragYInfo = y;
        }
        if (x < this.x || x > this.x + this.w || y < this.y || y > this.y + this.h) {
            return;
        }
        switch (type) {
            case 0: {
                if (cmdBag.PointerClicked(x, y)) {
                    break;
                }
                if (cmdBox.PointerClicked(x, y)) {
                    break;
                }
                if (cmdOutFit.PointerClicked(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerClicked(x, y)) {
                    break;
                }
                if (cmdInfoPlayer.PointerClicked(x, y)) {
                    break;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 1: {
                for (int i = 0; i < skills.Count(); i++) {
                    if (skills.Get(i).PointerClicked(x + cmx, y)) {
                        return;
                    }
                }
                for (int i = 0; i < cmdPotentials.length; i++) {
                    if (cmdPotentials[i].PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 2: {
                if (itemUpgrade.PointerClicked(x, y)) {
                    break;
                }
                if (itemNextUpgrade.PointerClicked(x, y)) {
                    break;
                }
                if (cmdUpgrade.PointerClicked(x, y)) {
                    break;
                }
                for (int i = 0; i < itemsUpgrade.Count(); i++) {
                    if (itemsUpgrade.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 3: {
                if (tabIndex >= 0 && tabIndex < itemsShop.Count()) {
                    C_2f74640b42<C_02a89de396> items = itemsShop.ElementAt(tabIndex).getValue();
                    for (int i = 0; i < items.Count(); i++) {
                        if (items.Get(i).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 4: {
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 6: {
                for (int i = 0; i < areas.Count(); i++) {
                    if (areas.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 7: {
                for (int i = 0; i < cmdFriends.Count(); i++) {
                    if (cmdFriends.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < friends.Count(); i++) {
                    if (friends.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 8: {
                for (int i = 0; i < enemys.Count(); i++) {
                    if (enemys.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 9: {
                for (int i = 0; i < tops.Count(); i++) {
                    if (tops.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 10: {
                for (int i = 0; i < mapsSpaceship.Count(); i++) {
                    if (mapsSpaceship.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 11: {
                for (int i = 0; i < achievements.Count(); i++) {
                    if (achievements.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 13: {
                for (int i = 0; i < cmdTeams.Count(); i++) {
                    if (cmdTeams.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < teams.Count(); i++) {
                    if (teams.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                if (C_22ff7b969a.me.team != null) {
                    for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
                        if (C_22ff7b969a.me.team.members.Get(i).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 14: {
                if (cmdChat.PointerClicked(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatGlobals.Count(); i++) {
                    if (cmdChatGlobals.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                textChat.PointerClicked(x, y);
                break;
            }
            case 15: {
                if (cmdChat.PointerClicked(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatClans.Count(); i++) {
                    if (cmdChatClans.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                textChat.PointerClicked(x, y);
                break;
            }
            case 16: {
                if (cmdChat.PointerClicked(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatTeams.Count(); i++) {
                    if (cmdChatTeams.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                textChat.PointerClicked(x, y);
                break;
            }
            case 17: {
                if (cmdChat.PointerClicked(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatPlayers.Count(); i++) {
                    if (cmdChatPlayers.Get(i).PointerClicked(x + cmxInfo, y)) {
                        return;
                    }
                }
                if (indexSelect >= 0 && indexSelect < cmdChatPlayers.Count()) {
                    C_2f74640b42<C_aff364bdb4> messages = cmdChatPlayers.Get(indexSelect).messages;
                    for (int i = 0; i < messages.Count(); i++) {
                        if (messages.Get(i).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                }
                textChat.PointerClicked(x, y);
                break;
            }
            case 18: {
                for (int i = 0; i < itemsTrade.Count(); i++) {
                    if (itemsTrade.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsPlayerTrade.Count(); i++) {
                    if (itemsPlayerTrade.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                if (cmdAddCoin.PointerClicked(x, y)) {
                    return;
                }
                if (cmdTrade.PointerClicked(x, y)) {
                    return;
                }
                break;
            }
            case 19: {
                for (int i = 0; i < cmdClans.Count(); i++) {
                    if (cmdClans.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 20: {
                C_647d249717 clan = C_22ff7b969a.me.clan;
                if (clan != null) {
                    for (int i = 0; i < clan.members.Count(); i++) {
                        if (clan.members.Get(i).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 21: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerClicked(x, y)) {
                        return;
                    }
                }
                if (cmdOutFit.PointerClicked(x, y)) {
                    return;
                }
                if (cmdOutFitOther.PointerClicked(x, y)) {
                    return;
                }
                break;
            }
            case 22: {
                for (int i = 0; i < cmdSettings.Count(); i++) {
                    if (cmdSettings.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 23: {
                for (int i = 0; i < cmdFlags.Count(); i++) {
                    if (cmdFlags.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 25: {
                for (int i = 0; i < cmdPlayerMiniGames.Count(); i++) {
                    if (cmdPlayerMiniGames.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 26: {
                if (cmdOutFit.PointerClicked(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerClicked(x, y)) {
                    break;
                }
                for (int i = 0; i < cmdTabDisciples.Count(); i++) {
                    if (cmdTabDisciples.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                if (indexTabDisciple == 0) {
                    for (int i = 0; i < itemsBody.length; i++) {
                        if (itemsBody[i].PointerClicked(x, y)) {
                            return;
                        }
                    }
                } else if (indexTabDisciple == 1) {
                    for (int i = 0; i < skills.Count(); i++) {
                        if (skills.Get(i).PointerClicked(x + cmx, y)) {
                            return;
                        }
                    }
                    for (int i = 0; i < cmdPotentials.length; i++) {
                        if (cmdPotentials[i].PointerClicked(x, y)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 27: {
                for (int i = 0; i < cmdRewards.Count(); i++) {
                    for (int j = 0; j < cmdRewards.Get(i).items.Count(); j++) {
                        if (cmdRewards.Get(i).items.Get(j).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                    if (cmdRewards.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 28: {
                for (int i = 0; i < gifts.Count(); i++) {
                    C_502580a7bb _cmd = gifts.Get(i);
                    for (int j = 0; j < _cmd.items.Count(); j++) {
                        if (_cmd.items.Get(j).PointerClicked(x, y + cmy)) {
                            return;
                        }
                    }
                    if (_cmd.PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 29: {
                for (int i = 0; i < cmdPlayerInMaps.Count(); i++) {
                    if (cmdPlayerInMaps.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 30: {
                for (int i = 0; i < cmdSettingFocus.Count(); i++) {
                    if (cmdSettingFocus.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 31: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 32: {
                for (int i = 0; i < intrinsics.Count(); i++) {
                    if (intrinsics.Get(i).PointerClicked(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 33: {
                if (statusPickMe == 0) {
                    if (cmdHuongDanPickMe.PointerClicked(x, y)) {
                        return;
                    }
                    if (cmdJoinPickMe.PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 34: {
                if (cmdLucky.PointerClicked(x, y)) {
                    return;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerClicked(x, y)) {
                        return;
                    }
                }
                break;
            }
        }
    }

    public void PointerReleased(int x, int y) {
        isPointerDownInScroll = false;
        isPointerDownInScrollInfo = false;
        isTouchDownInScroll = false;
        isTouchDownInScrollInfo = false;
        if (tabInfo.isShow) {
            tabInfo.PointerReleased(x, y);
            return;
        }
        if (chatTxtField.isShow) {
            chatTxtField.PointerReleased(x, y);
            return;
        }
        if (clientInput.isShow) {
            clientInput.PointerReleased(x, y);
            return;
        }
        if (cmdClose.PointerReleased(x, y)) {
            return;
        }
        for (C_6dfb2aae24 v_9e03b759c2 : tabs) {
            if (v_9e03b759c2.PointerReleased(x, y)) {
                return;
            }
        }
        switch (type) {
            case 0: {
                if (cmdBag.PointerReleased(x, y)) {
                    break;
                }
                if (cmdBox.PointerReleased(x, y)) {
                    break;
                }
                if (cmdOutFit.PointerReleased(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerReleased(x, y)) {
                    break;
                }
                if (cmdInfoPlayer.PointerReleased(x, y)) {
                    break;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 1: {
                for (int i = 0; i < skills.Count(); i++) {
                    if (skills.Get(i).PointerReleased(x + cmx, y)) {
                        return;
                    }
                }
                for (int i = 0; i < cmdPotentials.length; i++) {
                    if (cmdPotentials[i].PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 2: {
                if (itemUpgrade.PointerReleased(x, y)) {
                    break;
                }
                if (itemNextUpgrade.PointerReleased(x, y)) {
                    break;
                }
                if (cmdUpgrade.PointerReleased(x, y)) {
                    break;
                }
                for (int i = 0; i < itemsUpgrade.Count(); i++) {
                    if (itemsUpgrade.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 3: {
                if (tabIndex >= 0 && tabIndex < itemsShop.Count()) {
                    C_2f74640b42<C_02a89de396> items = itemsShop.ElementAt(tabIndex).getValue();
                    for (int i = 0; i < items.Count(); i++) {
                        if (items.Get(i).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 4: {
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 6: {
                for (int i = 0; i < areas.Count(); i++) {
                    if (areas.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 7: {
                for (int i = 0; i < cmdFriends.Count(); i++) {
                    if (cmdFriends.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < friends.Count(); i++) {
                    if (friends.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 8: {
                for (int i = 0; i < enemys.Count(); i++) {
                    if (enemys.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 9: {
                for (int i = 0; i < tops.Count(); i++) {
                    if (tops.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 10: {
                for (int i = 0; i < mapsSpaceship.Count(); i++) {
                    if (mapsSpaceship.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 11: {
                for (int i = 0; i < achievements.Count(); i++) {
                    if (achievements.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 13: {
                for (int i = 0; i < cmdTeams.Count(); i++) {
                    if (cmdTeams.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                for (int i = 0; i < teams.Count(); i++) {
                    if (teams.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                if (C_22ff7b969a.me.team != null) {
                    for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
                        if (C_22ff7b969a.me.team.members.Get(i).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 14: {
                if (cmdChat.PointerReleased(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatGlobals.Count(); i++) {
                    if (cmdChatGlobals.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 15: {
                if (cmdChat.PointerReleased(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatClans.Count(); i++) {
                    if (cmdChatClans.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 16: {
                if (cmdChat.PointerReleased(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatTeams.Count(); i++) {
                    if (cmdChatTeams.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 17: {
                if (cmdChat.PointerReleased(x, y)) {
                    return;
                }
                for (int i = 0; i < cmdChatPlayers.Count(); i++) {
                    if (cmdChatPlayers.Get(i).PointerReleased(x + cmxInfo, y)) {
                        return;
                    }
                }
                if (indexSelect >= 0 && indexSelect < cmdChatPlayers.Count()) {
                    C_2f74640b42<C_aff364bdb4> messages = cmdChatPlayers.Get(indexSelect).messages;
                    for (int i = 0; i < messages.Count(); i++) {
                        if (messages.Get(i).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 18: {
                for (int i = 0; i < itemsTrade.Count(); i++) {
                    if (itemsTrade.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                for (int i = 0; i < itemsPlayerTrade.Count(); i++) {
                    if (itemsPlayerTrade.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                if (cmdAddCoin.PointerReleased(x, y)) {
                    return;
                }
                if (cmdTrade.PointerReleased(x, y)) {
                    return;
                }
                break;
            }
            case 19: {
                for (int i = 0; i < cmdClans.Count(); i++) {
                    if (cmdClans.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 20: {
                C_647d249717 clan = C_22ff7b969a.me.clan;
                if (clan != null) {
                    for (int i = 0; i < clan.members.Count(); i++) {
                        if (clan.members.Get(i).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 21: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerReleased(x, y)) {
                        return;
                    }
                }
                if (cmdOutFit.PointerReleased(x, y)) {
                    return;
                }
                if (cmdOutFitOther.PointerReleased(x, y)) {
                    return;
                }
                break;
            }
            case 22: {
                for (int i = 0; i < cmdSettings.Count(); i++) {
                    if (cmdSettings.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 23: {
                for (int i = 0; i < cmdFlags.Count(); i++) {
                    if (cmdFlags.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 25: {
                for (int i = 0; i < cmdPlayerMiniGames.Count(); i++) {
                    if (cmdPlayerMiniGames.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 26: {
                if (cmdOutFit.PointerReleased(x, y)) {
                    break;
                }
                if (cmdOutFitOther.PointerReleased(x, y)) {
                    break;
                }
                for (int i = 0; i < cmdTabDisciples.Count(); i++) {
                    if (cmdTabDisciples.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                if (indexTabDisciple == 0) {
                    for (int i = 0; i < itemsBody.length; i++) {
                        if (itemsBody[i].PointerReleased(x, y)) {
                            return;
                        }
                    }

                } else if (indexTabDisciple == 1) {
                    for (int i = 0; i < skills.Count(); i++) {
                        if (skills.Get(i).PointerReleased(x + cmx, y)) {
                            return;
                        }
                    }
                    for (int i = 0; i < cmdPotentials.length; i++) {
                        if (cmdPotentials[i].PointerReleased(x, y)) {
                            return;
                        }
                    }
                }
                break;
            }
            case 27: {
                for (int i = 0; i < cmdRewards.Count(); i++) {
                    for (int j = 0; j < cmdRewards.Get(i).items.Count(); j++) {
                        if (cmdRewards.Get(i).items.Get(j).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                    if (cmdRewards.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 28: {
                for (int i = 0; i < gifts.Count(); i++) {
                    C_502580a7bb _cmd = gifts.Get(i);
                    for (int j = 0; j < _cmd.items.Count(); j++) {
                        if (_cmd.items.Get(j).PointerReleased(x, y + cmy)) {
                            return;
                        }
                    }
                    if (_cmd.PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 29: {
                for (int i = 0; i < cmdPlayerInMaps.Count(); i++) {
                    if (cmdPlayerInMaps.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 30: {
                for (int i = 0; i < cmdSettingFocus.Count(); i++) {
                    if (cmdSettingFocus.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 31: {
                for (int i = 0; i < itemsBody.length; i++) {
                    if (itemsBody[i].PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 32: {
                for (int i = 0; i < intrinsics.Count(); i++) {
                    if (intrinsics.Get(i).PointerReleased(x, y + cmy)) {
                        return;
                    }
                }
                break;
            }
            case 33: {
                if (statusPickMe == 0) {
                    if (cmdHuongDanPickMe.PointerReleased(x, y)) {
                        return;
                    }
                    if (cmdJoinPickMe.PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
            case 34: {
                if (cmdLucky.PointerReleased(x, y)) {
                    return;
                }
                for (int i = 0; i < items.Count(); i++) {
                    if (items.Get(i).PointerReleased(x, y)) {
                        return;
                    }
                }
                break;
            }
        }
    }

    public void m_bca2e38cd9(int a) {
        if (tabInfo.isShow) {
            tabInfo.m_bca2e38cd9(a);
            return;
        }
        if (a == 0) {
            return;
        }
        if (cmyLim > 0) {
            cmyTo -= a * 20;
            if (cmyTo > cmyLim) {
                cmyTo = cmyLim;
            }
            if (cmyTo < 0) {
                cmyTo = 0;
            }
        }
        if (cmxLim > 0) {
            cmxTo -= a * 20;
            if (cmxTo > cmxLim) {
                cmxTo = cmxLim;
            }
            if (cmxTo < 0) {
                cmxTo = 0;
            }
        }
    }

    @Override
    public void m_27a685c3d8(String text) {
        if (chatTxtField.textField.m_76c80bba0e() == null || chatTxtField.textField.m_76c80bba0e().equals(C_2851929e80.Empty) || text.equals(C_2851929e80.Empty) || text == null) {
            chatTxtField.Close();
            return;
        }
        if (chatTxtField.name.equals(C_f59fe6739a.input_point_potential[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Điểm phải lớn hơn 0");
                } else {
                    if (type == C_6dfb2aae24.tabSkill.type) {
                        C_a7c56f31b9.m_b3e273b829(indexSelect, num);
                    } else {
                        C_a7c56f31b9.m_1bb05e95af(indexSelect, num);
                    }
                }
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Điểm không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_quantity_trade[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Số lượng phải lớn hơn 0");
                    return;
                }
                C_a7c56f31b9.m_0cb0e135b2(3, -1, indexSelect, num);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_coin_trade[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Xu phải lớn hơn 0");
                    return;
                }
                C_a7c56f31b9.m_0cb0e135b2(5, -1, -1, num);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Xu không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_diamond_clan[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Kim cương phải lớn hơn 0");
                    return;
                }
                C_a7c56f31b9.m_b51320a311(2, num, null);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Kim cương không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_xu_clan[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Xu phải lớn hơn 0");
                    return;
                }
                C_a7c56f31b9.m_b51320a311(1, num, null);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Xu không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_mua_nhieu[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
                    return;
                }
                C_a7c56f31b9.m_2db995ff50(tabIndex, ((C_02a89de396) chatTxtField.p).id, num);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_pick_me[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Xu không hợp lệ!");
                    return;
                }
                C_a7c56f31b9.instance.m_1aef1f6c1f(1, num);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
            }
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_slogan[0])) {
            C_a7c56f31b9.m_b51320a311(3, -1, text);
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_notification[0])) {
            C_a7c56f31b9.m_b51320a311(4, -1, text);
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_add_friend[0])) {
            C_a7c56f31b9.instance.m_08c6aa6e71(3, -1, text);
            chatTxtField.Close();
        } else if (chatTxtField.name.equals(C_f59fe6739a.input_quantity_use[0])) {
            try {
                int num = Integer.parseInt(text);
                if (num <= 0) {
                    C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
                    return;
                }
                if (autoItem != null) {
                    C_47cd57904f.remove(autoItem);
                }
                C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(indexSelect);
                if (item != null) {
                    if (num > item.quantity) {
                        C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
                        return;
                    }
                    if (item.quantity == 1) {
                        C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, indexSelect);
                    } else if (item.quantity > 1) {
                        final int index = indexSelect;
                        final int v_9402256901 = item.template.id;
                        Runnable _task = new Runnable() {
                            @Override
                            public void run() {
                                C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(index);
                                if (item != null && item.quantity > 0 && item.template.id == v_9402256901)
                                    C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, index);
                            }
                        };
                        autoItem = C_47cd57904f.repeat(_task, 50, 50, num);
                    }
                } else {
                    C_19d3544ad4.m_92defbae6f("Không tìm thấy vật phẩm");
                }
            } catch (Exception e) {
                C_19d3544ad4.m_92defbae6f("Số lượng không hợp lệ!");
            }
            chatTxtField.Close();
        }
    }

    public void m_27a685c3d8(String name, C_2f74640b42<C_44fa36fcc2> textFields) {
        if (name.equals(C_f59fe6739a.name_sell_market)) {
            try {
                int index = -1;
                int price = Integer.parseInt(textFields.Get(index += 1).m_76c80bba0e());
                if (price <= 0) {
                    C_19d3544ad4.m_92defbae6f("Giá xu phải lớn hơn 0");
                    return;
                }
                int quantity = 1;
                C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(indexSelect);
                if (item.quantity > 1) {
                    quantity = Integer.parseInt(textFields.Get(index += 1).m_76c80bba0e());
                }
                C_a7c56f31b9.instance.m_6efb022a33(0, item.indexUI, -1, price, quantity);
                return;
            } catch (Exception e) {
                C_19d3544ad4.m_92defbae6f("Giá trị nhập không hợp lệ!");
            }
        }
        if (name.equals(strChat)) {
            try {
                contentChat = textFields.Get(0).m_76c80bba0e();
                delayChat = Integer.parseInt(textFields.Get(1).m_76c80bba0e());
                if (delayChat < 5) {
                    delayChat = 5;
                }
                if (autoChat != null) {
                    C_47cd57904f.remove(autoChat);
                }
                Runnable _task = new Runnable() {
                    @Override
                    public void run() {
                        C_a7c56f31b9.m_20d1c3ca16(contentChat);
                    }
                };
                autoChat = C_47cd57904f.repeat(_task, delayChat * 1000L);
            } catch (Exception ex) {
                C_19d3544ad4.m_92defbae6f("Giá trị nhập không hợp lệ!");
            }
        }
    }

    @Override
    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1: {
                // Close panel
                Close();
                C_a7c56f31b9.instance.m_791f83fc75(false, -1);
                break;
            }
            case 2: {
                // select tab
                tabIndex = (int) p;
                m_791f83fc75(tabs.Get(tabIndex).type);
                break;
            }
            case 3: {
                // click item
                indexSelect = (int) p;
                if (items.Get(indexSelect).item != null) {
                    C_6dfb2aae24 v_9e03b759c2 = findTabPanel();
                    if (v_9e03b759c2 != null) {
                        m_fa941ac0ed(items.Get(indexSelect).item, VIEW_ITEM_SHOP_BAG);
                    } else if (tabs.Contains(C_6dfb2aae24.tabUpgrade)) {
                        m_fa941ac0ed(items.Get(indexSelect).item, VIEW_ITEM_UPGRADE_BAG);
                    } else if (tabs.Contains(C_6dfb2aae24.tabTrade)) {
                        m_fa941ac0ed(items.Get(indexSelect).item, VIEW_ITEM_TRADE_BAG);
                    } else if (tabs.Contains(C_6dfb2aae24.tabViewPlayer)) {
                        m_fa941ac0ed(items.Get(indexSelect).item, VIEW_ITEM_VIEW_PLAYER);
                    } else {
                        m_fa941ac0ed(items.Get(indexSelect).item, isShowBag ? VIEW_ITEM_BAG : VIEW_ITEM_BOX);
                    }
                }
                break;
            }
            case 4: {
                // click btn bag
                int v_4d7a52a23b = (int) p;
                boolean v_dc289e96a9 = false;
                if (v_4d7a52a23b == 0) {
                    if (!isShowBag) {
                        isShowBag = true;
                        v_dc289e96a9 = true;
                    }
                } else if (v_4d7a52a23b == 1) {
                    if (isShowBag) {
                        isShowBag = false;
                        v_dc289e96a9 = true;
                    }
                } else if (v_4d7a52a23b == 2) {
                    if (typeShowOutFit != 0) {
                        typeShowOutFit = 0;
                        v_dc289e96a9 = true;
                    }
                } else if (v_4d7a52a23b == 3) {
                    if (typeShowOutFit != 2) {
                        typeShowOutFit = 2;
                        v_dc289e96a9 = true;
                    }
                } else if (v_4d7a52a23b == 4) {
                    if (typeShowOutFit != 1) {
                        typeShowOutFit = 1;
                        v_dc289e96a9 = true;
                    }
                }
                if (v_dc289e96a9 && type != 21 && type != 26) {
                    m_791f83fc75(0);
                }
                break;
            }
            case 5: {
                //view item body
                int indexSelect = (int) p;
                if (itemsBody[indexSelect].item != null) {
                    if (tabs.Contains(C_6dfb2aae24.tabViewPlayer)) {
                        m_fa941ac0ed(itemsBody[indexSelect].item, VIEW_ITEM_VIEW_PLAYER);
                    } else if (type == C_6dfb2aae24.tabDisciple.type) {
                        m_fa941ac0ed(itemsBody[indexSelect].item, VIEW_ITEM_DISCIPLE);
                    } else if (type == C_6dfb2aae24.tabPet.type) {
                        m_fa941ac0ed(itemsBody[indexSelect].item, VIEW_ITEM_PET);
                    } else {
                        m_fa941ac0ed(itemsBody[indexSelect].item, VIEW_ITEM_BODY);
                    }
                }
                break;
            }
            case 6: {
                // sử dụng item
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, ((C_02a89de396) p).indexUI);
                tabInfo.Close();
                break;
            }
            case 7: {
                // bỏ item ra đất
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_THROW_ITEM, ((C_02a89de396) p).indexUI);
                tabInfo.Close();
                break;
            }
            case 8: {
                // tháo item ra
                if (typeShowOutFit == 0) {
                    C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_UNDRESS_ITEM, ((C_02a89de396) p).indexUI);
                } else {
                    C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_UNDRESS_ITEM_OTHER, ((C_02a89de396) p).indexUI);
                }
                tabInfo.Close();
                break;
            }
            case 9: {
                // cất item vào rương
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_PUT_IN_ITEM, ((C_02a89de396) p).indexUI);
                tabInfo.Close();
                break;
            }
            case 10: {
                // lấy item ra hành trang
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_TYPE_PUT_OUT_ITEM, ((C_02a89de396) p).indexUI);
                tabInfo.Close();
                break;
            }
            case 11: {
                // action click skill
                indexSelect = (int) p;
                if (skills.Get(indexSelect).skill != null) {
                    m_82ed7e1636(skills.Get(indexSelect).skill);
                }
                break;
            }
            case 12: {
                // cộng skill
                if (C_22ff7b969a.me.pointSkill >= 1) {
                    C_846732284d skill = (C_846732284d) p;
                    C_a7c56f31b9.upSkill(skill.template.id, 1);
                } else {
                    C_b5511762f1.addInfo("Bạn còn thiếu 1 điểm", 0);
                }
                break;
            }
            case 13: {
                // gán skill
                tabInfo.Close();
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<C_24715ca426>();
                for (int i = 0; i < C_d52334bc0e.instance.gameScreen.keySkills.length - 1; i++) {
                    v_b93d4daab0.Add(new C_24715ca426("Ô đánh " + (i + 1), this, 14, i + 1));
                }
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 14: {
                // confirm gán skill
                if (indexSelect < skills.Count() && indexSelect >= 0) {
                    C_846732284d skill = skills.Get(indexSelect).skill;
                    if (skill != null && skill.template.isProactive && skill.level > 0) {
                        C_a7c56f31b9.m_a6f9d039c9(skill.template.id, (int) p);
                    }
                }
                tabInfo.Close();
                break;
            }
            case 15: {
                // đóng tab expiryInfo
                tabInfo.Close();
                break;
            }
            case 16: {
                // click view tiềm năng
                indexSelect = (int) p;
                m_c64e84f2a6(type == C_6dfb2aae24.tabSkill.type ? C_22ff7b969a.me : C_22ff7b969a.disciple, indexSelect);
                break;
            }
            case 17: {
                // cộng điểm tiềm năng
                C_22ff7b969a player;
                if (type == C_6dfb2aae24.tabSkill.type) {
                    player = C_22ff7b969a.me;
                } else {
                    player = C_22ff7b969a.disciple;
                }
                int index = (int) p;
                if (index > 3) {
                    break;
                }
                long potential = 0L;
                if (index == 0) {
                    potential = player.potentialUpDamage;
                } else if (index == 1) {
                    potential = player.potentialUpHp;
                } else if (index == 2) {
                    potential = player.potentialUpMp;
                } else if (index == 3) {
                    potential = player.potentialUpConstitution;
                }
                if (player.potential >= potential) {
                    if (type == C_6dfb2aae24.tabSkill.type) {
                        C_a7c56f31b9.m_b3e273b829(index, 1);
                    } else {
                        C_a7c56f31b9.m_1bb05e95af(index, 1);
                    }
                } else {
                    C_b5511762f1.addInfo("Bạn còn thiếu " + C_2851929e80.m_bd1197958c(potential - player.potential) + " tiềm năng", 0);
                }
                break;
            }
            case 18: {
                // cộng nhiều điểm tiềm năng
                tabInfo.Close();
                chatTxtField.m_59e359fe6e(C_f59fe6739a.input_point_potential[0], C_f59fe6739a.input_point_potential[1], 4);
                break;
            }
            case 19: {
                // view item upgrade
                if (itemUpgrade.item != null) {
                    m_fa941ac0ed(itemUpgrade.item, VIEW_ITEM_UPGRADE_TAB);
                }
                break;
            }
            case 20: {
                // view item next upgrade
                if (itemNextUpgrade.item != null) {
                    m_fa941ac0ed(itemNextUpgrade.item, VIEW_ITEM_UPGRADE_TAB);
                }
                break;
            }
            case 21: {
                // cmd upgrade
                if (typeUpgrade == 0) {
                    if (itemUpgrade.item == null) {
                        C_b5511762f1.addInfo("Vui lòng chọn vật phẩm", 0);
                    } else if (itemsUpgrade.Count() == 0) {
                        C_b5511762f1.addInfo("Vui lòng chọn đá nâng cấp", 0);
                    } else {
                        try {
                            C_02a89de396 item = itemUpgrade.item;
                            if (item == null) {
                                C_b5511762f1.addInfo("Vui lòng chọn vật phẩm", 0);
                            } else if (item.template.type >= 8) {
                                C_b5511762f1.addInfo("Vui lòng chọn vật phẩm", 0);
                            } else {
                                C_9ea9b939e7.m_9e9ddb7e71();
                                C_a7c56f31b9.m_7075b8735d(item, indexsUpgrade);
                            }
                        } catch (Exception ex) {
                            C_c1ab3d310e.m_0a0c2016d4(ex);
                        }
                    }
                } else if (typeUpgrade == 1) {
                    if (indexsUpgrade.Count() == 0) {
                        C_b5511762f1.addInfo("Vui lòng chọn đá cường hóa", 0);
                    } else {
                        C_9ea9b939e7.m_9e9ddb7e71();
                        C_a7c56f31b9.m_a87e840c26(indexsUpgrade);
                    }
                } else if (typeUpgrade == 2) {
                    if (indexsUpgrade.Count() > 0) {
                        C_a7c56f31b9.m_7075b8735d(indexsUpgrade);
                        C_9ea9b939e7.m_9e9ddb7e71();
                    }
                }
                break;
            }
            case 22: {
                // tháo item upgrade
                tabInfo.Close();
                indexUpgrade = -1;
                break;
            }
            case 23: {
                // view item upgrade trong danh sách
                indexSelect = (int) p;
                if (itemsUpgrade.Get(indexSelect).item != null) {
                    m_fa941ac0ed(itemsUpgrade.Get(indexSelect).item, VIEW_ITEM_UPGRADE_LIST);
                }
                break;
            }
            case 24: {
                // tháo item upgrade trong danh sách
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                if (indexsUpgrade.Contains(item.indexUI)) {
                    indexsUpgrade.Remove(item.indexUI);
                }
                break;
            }
            case 25: {
                // them item vào trong danh sách upgrade
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                if (typeUpgrade == 0) {
                    if (item.template.type < 8) {
                        indexUpgrade = item.indexUI;
                    } else {
                        if (indexsUpgrade.Contains(item.indexUI)) {
                            C_b5511762f1.addInfo("Vật phẩm đã được chọn", 0);
                        } else if (indexsUpgrade.Count() >= 25) {
                            C_b5511762f1.addInfo("Chỉ được chọn tối đa 25 vật phẩm", 0);
                        } else {
                            indexsUpgrade.Add(item.indexUI);
                        }
                    }
                } else if (typeUpgrade == 1) {
                    if (item.template.type == 18) {
                        if (indexsUpgrade.Contains(item.indexUI)) {
                            C_b5511762f1.addInfo("Vật phẩm đã được chọn", 0);
                        } else if (indexsUpgrade.Count() >= 25) {
                            C_b5511762f1.addInfo("Chỉ được chọn tối đa 25 vật phẩm", 0);
                        } else {
                            indexsUpgrade.Add(item.indexUI);
                        }
                    } else {
                        C_b5511762f1.addInfo("Chỉ được chọn Đá cường hóa", 0);
                    }
                } else if (typeUpgrade == 2) {
                    if (indexsUpgrade.Contains(item.indexUI)) {
                        C_b5511762f1.addInfo("Vật phẩm đã được chọn", 0);
                    } else if (indexsUpgrade.Count() >= 36) {
                        C_b5511762f1.addInfo("Chỉ được chọn tối đa 36 vật phẩm", 0);
                    } else {
                        indexsUpgrade.Add(item.indexUI);
                    }
                }
                break;
            }
            case 26: {
                // view item shop
                m_fa941ac0ed(itemsShop.ElementAt(tabIndex).getValue().Get((int) p), VIEW_TIEM_SHOP);
                break;
            }
            case 27: {
                // mua item market shop
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.instance.m_6efb022a33(1, -1, item.id, -1, -1);
                break;
            }
            case 28: {
                // lay item market shop
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.instance.m_6efb022a33(2, -1, item.id, -1, -1);
                break;
            }
            case 29: {
                // mua item shop
                tabInfo.Close();
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_2db995ff50(tabIndex, ((C_02a89de396) p).id, 1);
                break;
            }
            case 30: {
                // sell item
                tabInfo.Close();
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_TYPE_SELL_ITEM, ((C_02a89de396) p).indexUI);
                break;
            }
            case 31: {
                // sell consignment
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                if (item.quantity > 1) {
                    C_2f74640b42<C_44fa36fcc2> textFields = new C_2f74640b42<C_44fa36fcc2>();
                    textFields.Add(new C_44fa36fcc2("Giá bán (xu)", C_44fa36fcc2.TYPE_NUMBER));
                    textFields.Add(new C_44fa36fcc2("Số lượng", C_44fa36fcc2.TYPE_NUMBER));
                    clientInput.m_30e852c0f7(C_f59fe6739a.name_sell_market, textFields);
                } else {
                    C_2f74640b42<C_44fa36fcc2> textFields = new C_2f74640b42<C_44fa36fcc2>();
                    textFields.Add(new C_44fa36fcc2("Giá bán (xu)", C_44fa36fcc2.TYPE_NUMBER));
                    clientInput.m_30e852c0f7(C_f59fe6739a.name_sell_market, textFields);
                }
                break;
            }
            case 32: {
                // change area
                C_a7c56f31b9.m_41c334c200((int) p);
                break;
            }
            case 33: {
                // cmd friend
                indexSelect = (int) p;
                C_1bb6fca641 v_59285bc747 = friends.Get(indexSelect);
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<C_24715ca426>();
                v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, v_59285bc747.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + v_59285bc747.player.name, this, 35, v_59285bc747.player));
                v_b93d4daab0.Add(new C_24715ca426("Dịch chuyển đến\n" + v_59285bc747.player.name, this, 87, v_59285bc747.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Xóa\n" + v_59285bc747.player.name, this, 36, v_59285bc747.player));
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 34: {
                // cmd enemy
                indexSelect = (int) p;
                C_1bb6fca641 v_5bf1808b67 = enemys.Get(indexSelect);
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<>();
                v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, v_5bf1808b67.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Trả thù", this, 82, v_5bf1808b67.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Xóa", this, 37, v_5bf1808b67.player));
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 35: {
                // chat player
                C_22ff7b969a player = (C_22ff7b969a) p;
                m_9bfb28f12d(player);
                break;
            }
            case 36: {
                // xoa friend
                C_9ea9b939e7.m_9e9ddb7e71();
                C_22ff7b969a player = (C_22ff7b969a) p;
                C_a7c56f31b9.instance.m_08c6aa6e71(2, player.id, null);
                break;
            }
            case 37: {
                // xoa enemy
                C_9ea9b939e7.m_9e9ddb7e71();
                C_22ff7b969a player = (C_22ff7b969a) p;
                C_a7c56f31b9.m_9e72bbf165(2, player.id);
                break;
            }
            case 38: {
                // view top
                indexSelect = (int) p;
                C_e50562982d v_f9a17357d6 = tops.Get(indexSelect);
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<>();
                v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, v_f9a17357d6.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + v_f9a17357d6.player.name, this, 35, v_f9a17357d6.player));
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 39: {
                // select map spaceship
                C_9ea9b939e7.m_9e9ddb7e71();
                indexSelect = (int) p;
                C_a7c56f31b9.m_facbd09199(indexSelect);
                Close();
                break;
            }
            case 40: {
                // receive achivement
                indexSelect = (int) p;
                C_ab6d298874 v_f9cf9a6245 = achievements.Get(indexSelect);
                if (!v_f9cf9a6245.isReceive && v_f9cf9a6245.param >= v_f9cf9a6245.maxParam) {
                    C_9ea9b939e7.m_9e9ddb7e71();
                    C_a7c56f31b9.m_96431f1314(indexSelect);
                    Close();
                }
                break;
            }
            case 41: {
                // click team
                indexSelect = (int) p;
                C_84b510341e team = teams.Get(indexSelect);
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<C_24715ca426>();
                v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, team.player.id));
                v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + team.player.name, this, 35, team.player));
                v_b93d4daab0.Add(new C_24715ca426("Xin vào\n" + team.player.name, this, 44, indexSelect));
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 42: {
                // find team
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(6, -1);
                break;
            }
            case 43: {
                // create team
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(0, -1);
                break;
            }
            case 44: {
                // xin vào team
                indexSelect = (int) p;
                C_84b510341e team = teams.Get(indexSelect);
                C_a7c56f31b9.m_7d907de799(7, team.teamId);
                break;
            }
            case 45: {
                // click member team
                indexSelect = (int) p;
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<>();
                if (C_22ff7b969a.me.id == C_22ff7b969a.me.team.members.Get(0).player.id) {
                    if (indexSelect != 0) {
                        C_8e13f130e8 _cmd = C_22ff7b969a.me.team.members.Get(indexSelect);
                        v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, _cmd.player.id));
                        v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + _cmd.player.name, this, 35, _cmd.player));
                        v_b93d4daab0.Add(new C_24715ca426("Nhường chức", this, 49, _cmd.player));
                        v_b93d4daab0.Add(new C_24715ca426("Khai trừ", this, 50, _cmd.player));
                    }
                } else if (C_22ff7b969a.me.id != indexSelect) {
                    C_8e13f130e8 _cmd = C_22ff7b969a.me.team.members.Get(indexSelect);
                    v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, _cmd.player.id));
                    v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + _cmd.player.name, this, 35, _cmd.player));
                }
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 46: {
                // out team
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(2, -1);
                break;
            }
            case 47: {
                // set team
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(3, -1);
                break;
            }
            case 48: {
                // refresh team
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(8, -1);
                break;
            }
            case 49: {
                // nhường chức đội trưởng
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(5, ((C_22ff7b969a) p).id);
                break;
            }
            case 50: {
                // Khai trừ khỏi nhóm
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_7d907de799(4, ((C_22ff7b969a) p).id);
                break;
            }
            case 51: {
                // cmd chat
                String content = textChat.m_76c80bba0e();
                if (content == null || content.length() == 0) {
                    break;
                }
                if (textChat.name.equals(C_f59fe6739a.input_chat_global)) {
                    if (C_22ff7b969a.me.diamond < 2) {
                        C_b5511762f1.addInfo("Cần ít nhất 2 kim cương để chat thế giới", 0);
                        textChat.m_85946c2c4b();
                        break;
                    }
                    C_a7c56f31b9.m_20d1c3ca16(content);
                } else if (textChat.name.equals(C_f59fe6739a.input_chat_clan)) {
                    if (C_22ff7b969a.me.clan != null) {
                        C_a7c56f31b9.m_a1c408e7ab(content);
                    }
                } else if (textChat.name.equals(C_f59fe6739a.input_chat_team)) {
                    if (C_22ff7b969a.me.team != null) {
                        C_a7c56f31b9.m_c601af9650(content);
                    }
                } else if (textChat.name.startsWith(C_f59fe6739a.input_chat_player)) {
                    cmdChatPlayers.Get(indexSelect).messages.Add(new C_aff364bdb4(this, 52, C_22ff7b969a.me, content));
                    C_a7c56f31b9.chatPlayer(content, cmdChatPlayers.Get(indexSelect).player.id);
                    m_8a1aeb21cc();
                }
                textChat.m_85946c2c4b();
                break;
            }
            case 52: {
                // cmd message
                C_22ff7b969a player = (C_22ff7b969a) p;
                if (player.id != C_22ff7b969a.me.id && player.name != "Thông báo Server") {
                    C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<C_24715ca426>();
                    v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, player.id));
                    v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + player.name, this, 35, player));
                    C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                }
                break;
            }
            case 53: {
                // select chat
                indexSelect = (int) p;
                m_8a1aeb21cc();
                break;
            }
            case 54: {
                // view item player trade
                int index = (int) p;
                m_fa941ac0ed(itemsPlayerTrade.Get(index), VIEW_ITEM_TRADE_PLAYER);
                break;
            }
            case 55: {
                // view item trade
                int index = (int) p;
                m_fa941ac0ed(itemsTrade.Get(index), VIEW_ITEM_TRADE);
                break;
            }
            case 56: {
                // add item trade
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                if (itemsTrade.Count() >= 12) {
                    C_b5511762f1.addInfo("Chỉ được giao dịch tối đa 12 vật phẩm", 0);
                    break;
                }
                boolean v_3bfb88e4cb = false;
                for (int i = 0; i < itemsTrade.Count(); i++) {
                    if (itemsTrade.Get(i).indexUI == item.indexUI) {
                        v_3bfb88e4cb = true;
                        break;
                    }
                }
                if (v_3bfb88e4cb) {
                    C_b5511762f1.addInfo("Vật phẩm đã được chọn", 0);
                } else {
                    indexSelect = item.indexUI;
                    if (item.quantity > 1) {
                        // nhập số lượng
                        chatTxtField.m_59e359fe6e(C_f59fe6739a.input_quantity_trade[0], C_f59fe6739a.input_quantity_trade[1], 9);
                    } else {
                        C_a7c56f31b9.m_0cb0e135b2(3, -1, item.indexUI, 1);
                    }
                }
                break;
            }
            case 57: {
                // remove item trade
                tabInfo.Close();
                C_02a89de396 item = (C_02a89de396) p;
                C_a7c56f31b9.m_0cb0e135b2(4, -1, item.indexUI, -1);
                break;
            }
            case 58: {
                // Close tab expiryInfo
                tabInfo.Close();
                break;
            }
            case 59: {
                //cmd item trade
                C_a7c56f31b9.m_0cb0e135b2(6, -1, -1, -1);
                if (isLock && isPlayerLock) {
                    isAccept = true;
                }
                break;
            }
            case 60: {
                //input coin trade
                chatTxtField.m_59e359fe6e(C_f59fe6739a.input_coin_trade[0], C_f59fe6739a.input_coin_trade[1], 10);
                break;
            }
            case 61: {
                // out clan
                C_7b29a43588.instance.dialog.m_f27374bb26("Bạn có chắc chắn muốn rời bang hội không?", new C_a99e28ac79("Có", this, 65, null), null, new C_a99e28ac79("Không", this, 0, null));
                break;
            }
            case 62: {
                // đóng góp
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<C_24715ca426>();
                v_b93d4daab0.Add(new C_24715ca426("Xu", this, 66, null));
                //menus.Add(new CmdMenu("Kim cương", this, 67, null));
                //menus.Add(new CmdMenu("Đóng", this, -1, null));
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 63: {
                // khẩu hiệu
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_slogan[0], C_f59fe6739a.input_slogan[1], 50);
                break;
            }
            case 64: {
                // thông báo clan
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_notification[0], C_f59fe6739a.input_notification[1], 200);
                break;
            }
            case 65: {
                // confirm out clan
                C_a7c56f31b9.m_b51320a311(8, -1, null);
                break;
            }
            case 66: {
                // cống hiến xu
                chatTxtField.m_59e359fe6e(C_f59fe6739a.input_xu_clan[0], C_f59fe6739a.input_xu_clan[1], 9);
                break;
            }
            case 67: {
                // cống hiến kim cuong
                chatTxtField.m_59e359fe6e(C_f59fe6739a.input_diamond_clan[0], C_f59fe6739a.input_diamond_clan[1], 9);
                break;
            }
            case 68: {
                // clan member
                indexSelect = (int) p;
                C_2f74640b42<C_24715ca426> v_b93d4daab0 = new C_2f74640b42<>();
                if (C_22ff7b969a.me.id == C_22ff7b969a.me.clan.members.Get(0).playerId) {
                    if (indexSelect != 0) {
                        C_a0e57c1897 _cmd = C_22ff7b969a.me.clan.members.Get(indexSelect);
                        v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, _cmd.playerId));
                        C_22ff7b969a player = new C_22ff7b969a();
                        player.id = _cmd.playerId;
                        player.name = _cmd.name;
                        player.gender = _cmd.gender;
                        v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + player.name, this, 35, player));

                        if (_cmd.roleId == 1) {
                            v_b93d4daab0.Add(new C_24715ca426("Bãi nhiệm", this, 71, _cmd.playerId));
                        } else if (_cmd.roleId == 2) {
                            v_b93d4daab0.Add(new C_24715ca426("Phong phó bang", this, 70, _cmd.playerId));
                        }
                        v_b93d4daab0.Add(new C_24715ca426("Nhường chức", this, 76, _cmd.playerId));
                        v_b93d4daab0.Add(new C_24715ca426("Khai trừ", this, 69, _cmd.playerId));
                    }
                } else if (C_22ff7b969a.me.id == C_22ff7b969a.me.clan.members.Get(1).playerId) {
                    if (indexSelect != 1) {
                        C_a0e57c1897 _cmd = C_22ff7b969a.me.clan.members.Get(indexSelect);
                        v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, _cmd.playerId));
                        C_22ff7b969a player = new C_22ff7b969a();
                        player.id = _cmd.playerId;
                        player.name = _cmd.name;
                        player.gender = _cmd.gender;
                        v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + player.name, this, 35, player));
                        v_b93d4daab0.Add(new C_24715ca426("Khai trừ", this, 69, _cmd.playerId));
                    }
                } else {
                    C_a0e57c1897 _cmd = C_22ff7b969a.me.clan.members.Get(indexSelect);
                    v_b93d4daab0.Add(new C_24715ca426("Xem thông tin", this, 72, _cmd.playerId));
                    C_22ff7b969a player = new C_22ff7b969a();
                    player.id = _cmd.playerId;
                    player.name = _cmd.name;
                    player.gender = _cmd.gender;
                    v_b93d4daab0.Add(new C_24715ca426("Nhắn tin\n" + player.name, this, 35, player));
                }
                C_19d3544ad4.m_4ac98cbd3d(v_b93d4daab0);
                break;
            }
            case 69: {
                // kick out clan
                Close();
                C_a7c56f31b9.m_b51320a311(7, (int) p, null);
                break;
            }
            case 70: {
                // phong phó bang
                Close();
                C_a7c56f31b9.m_b51320a311(5, (int) p, null);
                break;
            }
            case 71: {
                // bãi nhiệm
                Close();
                C_a7c56f31b9.m_b51320a311(6, (int) p, null);
                break;
            }
            case 72: {
                // xem thong tin
                C_a7c56f31b9.m_1ff0538198((int) p);
                break;
            }
            case 73: {
                // cmd setting
                int index = (int) p;
                switch (index) {
                    case 0:
                        C_8cd067c951.instance.isPlay = !C_8cd067c951.instance.isPlay;
                        C_8a16424191.isPlay = C_8cd067c951.instance.isPlay;

                        C_e4b8f6ee35.m_ce4ce3bde7("isPlaySound", C_8cd067c951.instance.isPlay ? 1 : 0);

                        if (!C_8cd067c951.instance.isPlay) {
                            C_8a16424191.stopAll();
                        }
                        break;
                    case 1:
                        C_26cac87e5f.instance.isLowGraphic = !C_26cac87e5f.instance.isLowGraphic;
                        C_e4b8f6ee35.m_ce4ce3bde7("isLowGraphic", C_26cac87e5f.instance.isLowGraphic ? 1 : 0);
                        break;
                    case 2:
                        screenManager.gameScreen.isShowSpin = !screenManager.gameScreen.isShowSpin;
                        break;
                    case 3:
                        C_9ea9b939e7.m_9e9ddb7e71();
                        C_a7c56f31b9.instance.m_00994d4112();
                        break;
                    case 4:
                        screenManager.gameScreen.isShowEffectPower = !screenManager.gameScreen.isShowEffectPower;
                        C_e4b8f6ee35.m_ce4ce3bde7("isShowEffectPower", screenManager.gameScreen.isShowEffectPower ? 1 : 0);
                        break;
                    case 5:
                        C_22ff7b969a.isPaintMedal = !C_22ff7b969a.isPaintMedal;
                        C_e4b8f6ee35.m_ce4ce3bde7("isPaintMedal", C_22ff7b969a.isPaintMedal ? 1 : 0);
                        break;
                    case 6:
                        C_9ea9b939e7.m_9e9ddb7e71();
                        C_a7c56f31b9.instance.m_4f8f16c1b0();
                        break;
                    case 7:
                        screenManager.gameScreen.isAutoFindMob = !screenManager.gameScreen.isAutoFindMob;
                        break;
                    case 8:
                        C_9ea9b939e7.m_9e9ddb7e71();
                        C_a7c56f31b9.instance.m_d555a49b5a();
                        break;
                    case 9:
                        screenManager.gameScreen.isAutoPick = !screenManager.gameScreen.isAutoPick;
                        break;
                    case 10:
                        screenManager.gameScreen.isAttackTinhAnh = !screenManager.gameScreen.isAttackTinhAnh;
                        break;
                    case 11:
                        screenManager.gameScreen.isAttackThuLinh = !screenManager.gameScreen.isAttackThuLinh;
                        break;
                    case 12:
                        screenManager.gameScreen.isAutoLogin = !screenManager.gameScreen.isAutoLogin;
                        break;
                }
                break;
            }
            case 74: {
                // change isOn
                indexSelect = (int) p;
                if (indexSelect < 2) {
                    C_a7c56f31b9.changePk(0, indexSelect - 1);
                } else {
                    C_a7c56f31b9.changePk(1, indexSelect - 1);
                }
                Close();
                break;
            }
            case 75: {
                // cmd player mini game
                C_a7c56f31b9.m_1e95e9d357(1, (int) p);
                break;
            }
            case 76: {
                // nhường chức
                Close();
                C_a7c56f31b9.m_b51320a311(9, (int) p, null);
                break;
            }
            case 77: {
                // đổi tab đệ
                int index = (int) p;
                if (index == 2) {
                    C_9ea9b939e7.m_9e9ddb7e71();
                    C_a7c56f31b9.m_82dbdf42ab();
                } else {
                    indexTabDisciple = index;
                    m_791f83fc75(C_6dfb2aae24.tabDisciple.type);
                }
                break;
            }
            case 78: {
                // tháo đồ đệ tử ra
                tabInfo.Close();
                C_a7c56f31b9.m_6d0657c65c(typeShowOutFit == 0 ? C_a7c56f31b9.ACTION_TYPE_DISCIPLE_UNDRESS : C_a7c56f31b9.ACTION_TYPE_DISCIPLE_UNDRESS_OTHER, ((C_02a89de396) p).indexUI);
                break;
            }
            case 79: {
                // mặc đồ cho đệ tử
                tabInfo.Close();
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_TYPE_DISCIPLE_WEAR, ((C_02a89de396) p).indexUI);
                break;
            }
            case 80: {
                // nhan thuong reward
                tabInfo.Close();
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_abda8320e6((int) p);
                break;
            }
            case 81: {
                int[] indexes = (int[]) p;
                C_02a89de396 item = cmdRewards.getItem(indexes[0]).gifts.Get(indexes[1]);
                m_fa941ac0ed(item, VIEW_ITEM_GIFT);
                break;
            }
            case 82: {
                // trả thù
                C_a7c56f31b9.m_9e72bbf165(3, (int) p);
                break;
            }
            case 83: {
                // action gift
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_58ff7e1bee(giftType, (int) p);
                break;
            }
            case 84: {
                // nhập tên them bạn
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_add_friend[0], C_f59fe6739a.input_add_friend[1], 10);
                break;
            }
            case 85: {
                // player in map
                int playerId = (int) p;
                C_22ff7b969a player = C_d52334bc0e.instance.gameScreen.m_149eb8d0f9(playerId);
                if (player != null) {
                    Close();
                    C_22ff7b969a.me.m_4c8b04de07(player);
                    C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(player.x, player.y);
                }
                break;
            }
            case 86: {
                // setting focus
                int index = (int) p;
                switch (index) {
                    case 0:
                        C_22ff7b969a.isSelectItemMap = !C_22ff7b969a.isSelectItemMap;
                        break;
                    case 1:
                        C_22ff7b969a.isSelectNpc = !C_22ff7b969a.isSelectNpc;
                        break;
                    case 2:
                        C_22ff7b969a.isSelectMonster = !C_22ff7b969a.isSelectMonster;
                        break;
                    case 3:
                        C_22ff7b969a.isSelectPlayer = !C_22ff7b969a.isSelectPlayer;
                        break;
                    case 4:
                        C_22ff7b969a.isSelectEnemy = !C_22ff7b969a.isSelectEnemy;
                        break;
                }
                break;
            }
            case 87: {
                int playerId = (int) p;
                C_a7c56f31b9.instance.m_a0f40e93bf(playerId);
                break;
            }
            case 88: {
                // mặc đồ cho pet
                tabInfo.Close();
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_TYPE_PET_WEAR, ((C_02a89de396) p).indexUI);
                break;

            }
            case 89: {
                // tháo đồ pet ra
                tabInfo.Close();
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_TYPE_PET_UNDRESS, ((C_02a89de396) p).indexUI);
                break;
            }
            case 90: {
                // nhập số lượng sử dụng nhiều
                tabInfo.Close();
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_quantity_use[0], C_f59fe6739a.input_quantity_use[1], 10);
                break;
            }
            case 91: {
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.instance.m_75d60be214((int) p);
                break;
            }
            case 92: {
                int[] indexes = (int[]) p;
                C_02a89de396 item = gifts.Get(indexes[0]).gifts.Get(indexes[1]);
                m_fa941ac0ed(item, VIEW_ITEM_GIFT);
                break;
            }
            case 93: {
                tabInfo.Close();
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_mua_nhieu[0], C_f59fe6739a.input_mua_nhieu[1], 3);
                chatTxtField.p = p;
                break;
            }
            case 94: {
                if (p != null) {
                    m_fa941ac0ed((C_02a89de396) p, VIEW_ITEM_GIFT);
                }
                break;
            }
            case 95: {
                C_a7c56f31b9.instance.m_1aef1f6c1f(0, -1);
                break;
            }
            case 96: {
                chatTxtField.m_9f2738d680(C_f59fe6739a.input_pick_me[0], C_f59fe6739a.input_pick_me[1], 9);
                break;
            }
            case 97: {
                if (itemsLucky.Count() == 0) {
                    if (indexLucky == -1) {
                        C_b5511762f1.addInfo("Bạn chưa chọn ô nào", 1);
                        return;
                    }
                    C_a7c56f31b9.instance.m_dca729a989(indexLucky);
                } else {
                    itemsLucky.Clear();
                }
                break;
            }
            case 98: {
                if (itemsLucky.Count() == 0) {
                    indexLucky = (int) p;
                } else {
                    m_fa941ac0ed(itemsLucky.Get((int) p), VIEW_ITEM_GIFT);
                }
                break;
            }
            case 99999: {
                tabInfo.Close();
                break;
            }
        }
    }

    public static void m_d0d8717b3f(C_a97feab23d g, int x, int y, int w, int h, int v_1789895f82, int hScroll, int cm) {
        g.m_6a84df0078();

        g.m_d217a1c998(C_80f5da5e8b.fromColor32(180, 170, 145, 180));
        g.m_6391a24dcf(x, y, w, h, 2);

        int hh = hScroll * h / v_1789895f82;
        int yy = cm * h / v_1789895f82;

        if (yy < 0) {
            yy = 0;
        }

        if (yy + hh > h) {
            yy = h - hh;
        }

        g.m_d217a1c998(C_80f5da5e8b.fromColor32(160, 95, 25, 255));
        g.m_6391a24dcf(x - 1, y + yy, w + 2, hh, 2);
    }

    private void m_fa941ac0ed(C_02a89de396 item, int action) {
        String info = "";
        int upgrade = item.m_2333ca3f35();
        int star = item.m_1df0f1adac(67);
        int star_use = item.m_1df0f1adac(68);
        if (action == VIEW_TIEM_SHOP) {
            if (tabIndex == tabs.Count() - 2 && item.sellerName != null && item.sellerName != "") {
                if (item.status == 0) {
                    info += "|n0Đang bán";
                } else if (item.status == 1) {
                    info += "|n0Đã bán";
                }
            }
            String v_d3c8efd05a = " xu";
            if (item.typePrice == 1) {
                v_d3c8efd05a = " Kim cương";
//            } else if (item.typePrice == 2) {
//                namePrice = " Xu khóa";
//            } else if (item.typePrice == 3) {
//                namePrice = " Ruby";
            } else if (item.typePrice > 3) {
                v_d3c8efd05a = " Điểm";
            }
            info += "|n0Giá: " + C_2851929e80.m_bd1197958c(item.price) + v_d3c8efd05a;
//            if (item.typePrice == 2) {
//                info += "|n0(Nếu không đủ Xu khóa sẽ trừ Xu)";
//            } else if (item.typePrice == 3) {
//                info += "|n0(Nếu không đủ Ruby khóa sẽ trừ Kim cương)";
//            }
        }
        if (item.template.description != "" && item.template.description != "Chưa có") {
            info += "|n0" + item.template.description;
        }
        if (item.isLock) {
            info += "|n0Đã khóa";
        }
        if (item.template.levelRequire > 1) {
            if (C_22ff7b969a.me.level < item.template.levelRequire) {
                info += "|n3Cấp độ yêu cầu: " + item.template.levelRequire;
            } else {
                info += "|n0Cấp độ yêu cầu: " + item.template.levelRequire;
            }
        }

        if (item.template.gender != -1) {
            String v_05aaba77ea = "Tộc: Trái đất";
            if (item.template.gender == 1) {
                v_05aaba77ea = "Tộc: Namek";
            } else if (item.template.gender == 2) {
                v_05aaba77ea = "Tộc: Saiyan";
            }
            if (C_22ff7b969a.me.gender == item.template.gender) {
                //expiryInfo += "|n0" + planet;
            } else {
                info += "|n3" + v_05aaba77ea;
            }
        }
        if (item.quantity > 1) {
            info += "|n0Số lượng: " + C_2851929e80.m_bd1197958c(item.quantity);
        }
        if (item.template.type < 8) {
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.id == 36) {
                    info += "|n0" + v_6ac6552c65.template.name;
                    break;
                }
            }
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.type == 0) {
                    info += "|n0" + v_6ac6552c65.m_022228cef0();
                }
            }
            info += "|n7Kích ẩn (8 món)";
            boolean v_3bfb88e4cb = false;
            if (typeShowOutFit == 1) {
                for (int i = 0; i < 8; i++) {
                    if (C_22ff7b969a.me.itemsOther.Get(i) == null) {
                        v_3bfb88e4cb = true;
                        break;
                    }
                }
            } else {
                for (int i = 0; i < 8; i++) {
                    if (C_22ff7b969a.me.itemsBody.Get(i) == null) {
                        v_3bfb88e4cb = true;
                        break;
                    }
                }
            }
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.type == 2 || v_6ac6552c65.template.type == 7) {
                    info += (v_3bfb88e4cb ? "|n5" : "|n0") + v_6ac6552c65.m_022228cef0();
                }
            }
            info += "|n7Kích cấp độ";
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.type == 1) {
                    String v_e065a40768 = v_6ac6552c65.m_022228cef0();
                    if (upgrade >= 16) {
                        info += "|n0" + v_e065a40768;
                    } else if (upgrade >= 14) {
                        info += ((v_e065a40768.contains("(+4)") || v_e065a40768.contains("(+8)") || v_e065a40768.contains("(+12)") || v_e065a40768.contains("(+14)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (upgrade >= 12) {
                        info += ((v_e065a40768.contains("(+4)") || v_e065a40768.contains("(+8)") || v_e065a40768.contains("(+12)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (upgrade >= 8) {
                        info += ((v_e065a40768.contains("(+4)") || v_e065a40768.contains("(+8)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (upgrade >= 4) {
                        info += (v_e065a40768.contains("(+4)") ? "|n0" : "|n5") + v_e065a40768;
                    } else {
                        info += "|m5" + v_e065a40768;
                    }
                }
            }
            info += "|n7Kích cấp độ (8 món)";
            int v_82de0056c8 = 16;
            for (int i = 0; i < 8; i++) {
                if (C_22ff7b969a.me.itemsBody.Get(i) != null) {
                    int v_9b887d6935 = C_22ff7b969a.me.itemsBody.Get(i).m_2333ca3f35();
                    if (v_82de0056c8 > v_9b887d6935) {
                        v_82de0056c8 = v_9b887d6935;
                    }
                } else {
                    v_82de0056c8 = 0;
                    break;
                }
            }
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.type == 5) {
                    String v_e065a40768 = v_6ac6552c65.m_022228cef0();
                    if (v_82de0056c8 >= 16) {
                        info += "|n0" + v_e065a40768;
                    } else if (v_82de0056c8 >= 14) {
                        info += ((v_e065a40768.contains("(8 món +4)") || v_e065a40768.contains("(8 món +8)") || v_e065a40768.contains("(8 món +12)") || v_e065a40768.contains("(8 món +14)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (v_82de0056c8 >= 12) {
                        info += ((v_e065a40768.contains("(8 món +4)") || v_e065a40768.contains("(8 món +8)") || v_e065a40768.contains("(8 món +12)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (v_82de0056c8 >= 8) {
                        info += ((v_e065a40768.contains("(8 món +4)") || v_e065a40768.contains("(8 món +8)")) ? "|n0" : "|n5") + v_e065a40768;
                    } else if (v_82de0056c8 >= 4) {
                        info += (v_e065a40768.contains("(8 món +4)") ? "|n0" : "|n5") + v_e065a40768;
                    } else {
                        info += "|m5" + v_e065a40768;
                    }
                }
            }

        } else {
            for (C_132fe1c121 v_6ac6552c65 : item.options) {
                if (v_6ac6552c65.template.id != 19 && v_6ac6552c65.template.id != 67 && v_6ac6552c65.template.id != 68 && v_6ac6552c65.template.type != 4) {
                    info += "|n0" + v_6ac6552c65.m_022228cef0();
                }
            }
        }
        if (star_use > 0) {
            info += "|n7Pha lê hóa";
        }
        for (C_132fe1c121 v_6ac6552c65 : item.options) {
            if (v_6ac6552c65.template.type == 4) {
                info += "|n0" + v_6ac6552c65.m_022228cef0();
            }
        }
        if (item.sellerName != null && item.sellerName != "") {
            info += "|n7Người bán: " + item.sellerName;
            info += "|n7Còn: " + item.expiryInfo;
        }
        if (item.strFrom != null && item.strFrom != "") {
            info += "|n0Người gửi: " + item.strFrom;
            info += "|n0Ghi chú: " + item.strInfo;
            info += "|n0Hạn nhận: " + item.strExpiry;
        }
        String v_c5a5399880 = upgrade > 0 ? (" [+" + upgrade + "]") : "";
        if (item.template.type >= 8) {
            v_c5a5399880 = "";
        }
        if (info.startsWith("|")) {
            info = info.substring(1);
        }
        tabInfo.m_41bb5cd557(item.template.name + v_c5a5399880, info, item.template.iconId, star, star_use, m_796b4dd93e(item, action));
    }

    private C_2f74640b42<C_a99e28ac79> m_796b4dd93e(C_02a89de396 item, int action) {
        C_2f74640b42<C_a99e28ac79> commands = new C_2f74640b42<C_a99e28ac79>();
        if (action == VIEW_ITEM_BAG) {
            if (item.template.isMaster) {
                commands.Add(new C_f454fbb472("Sử dụng", this, 6, item));
                if (item.quantity > 1) {
                    commands.Add(new C_f454fbb472("SD nhiều", this, 90, item));
                }
            }
            if (item.template.isDisciple) {
                commands.Add(new C_f454fbb472("SD cho đệ", this, 79, item));
            }
            if (item.template.isPet) {
                commands.Add(new C_f454fbb472("SD cho pet", this, 88, item));
            }
            commands.Add(new C_f454fbb472("Cất rương", this, 9, item));
            //commands.Add(new CmdMini("Bỏ ra", this, 7, item));
        }
        if (action == VIEW_ITEM_BOX) {
            commands.Add(new C_f454fbb472("Lấy ra", this, 10, item));
        }
        if (action == VIEW_ITEM_BODY) {
            commands.Add(new C_f454fbb472("Tháo ra", this, 8, item));
        }
        if (action == VIEW_ITEM_UPGRADE_TAB) {
            commands.Add(new C_f454fbb472("Lấy ra", this, 22, item));
        }
        if (action == VIEW_ITEM_UPGRADE_LIST) {
            commands.Add(new C_f454fbb472("Lấy ra", this, 24, item));
        }
        if (action == VIEW_ITEM_UPGRADE_BAG) {
            commands.Add(new C_f454fbb472("Chọn", this, 25, item));
        }
        if (action == VIEW_ITEM_TRADE_BAG) {
            commands.Add(new C_f454fbb472("Chọn", this, 56, item));
        }
        if (action == VIEW_ITEM_TRADE) {
            commands.Add(new C_f454fbb472("Lấy ra", this, 57, item));
        }
        if (action == VIEW_ITEM_TRADE_PLAYER) {
            commands.Add(new C_f454fbb472("Đóng", this, 58, item));
        }
        if (action == VIEW_ITEM_VIEW_PLAYER) {
            commands.Add(new C_f454fbb472("Đóng", this, 58, item));
        }
        if (action == VIEW_TIEM_SHOP) {
            if (typeShop == 0 || typeShop > 1) {
                commands.Add(new C_f454fbb472("Mua", this, 29, item));
                if (item.template.isUp) {
                    commands.Add(new C_f454fbb472("Mua nhiều", this, 93, item));
                }
            } else {
                if (tabIndex != tabs.Count() - 2) {
                    commands.Add(new C_f454fbb472("Mua", this, 27, item));
                } else {
                    commands.Add(new C_f454fbb472(item.status == 0 ? "Lấy về" : "Nhận xu", this, 28, item));
                }
            }
        }
        if (action == VIEW_ITEM_SHOP_BAG) {
            if (isShowBag) {
                if (typeShop == 0 || typeShop > 1) {
                    commands.Add(new C_f454fbb472("Bán", this, 30, item));
                } else {
                    commands.Add(new C_f454fbb472("Bán", this, 31, item));
                }
            } else {
                commands.Add(new C_f454fbb472("Lấy ra", this, 10, item));
            }
        }
        if (action == VIEW_ITEM_DISCIPLE) {
            commands.Add(new C_f454fbb472("Tháo ra", this, 78, item));
        }
        if (action == VIEW_ITEM_PET) {
            commands.Add(new C_f454fbb472("Tháo ra", this, 89, item));
        }
        if (action == VIEW_TIEM_REWARD) {
            commands.Add(new C_f454fbb472("Nhận", this, 80, item));
        }
        if (action == VIEW_ITEM_GIFT) {
            commands.Add(new C_f454fbb472("Đóng", this, 99999, item));
        }
        commands.Reverse();
        return commands;
    }

    public void m_82ed7e1636(C_846732284d skill) {
        String info = "n0" + skill.m_37ea2ef000();

        if (skill.level > 0) {
            if (skill.level == skill.template.maxLevel) {
                info += "|n7Đã đạt cấp tối đa";
            } else {
                info += "|n7Cấp hiện tại: " + skill.level;
            }
            info += "|n0Cấp độ yêu cầu: " + skill.template.levelRequire;
            for (C_8fbad7c943 v_d36bb32198 : skill.template.options) {
                int param = v_d36bb32198.m_1df0f1adac(skill.level, skill.upgrade);
                if (param <= 0) {
                    continue;
                }
                info += "|n0" + v_d36bb32198.m_bc7f09dc08(skill.level, skill.upgrade);
            }
            if (skill.template.isProactive) {
                info += "|n0KI tiêu hao: " + C_2851929e80.m_bd1197958c(skill.m_085fd7e198()) + (skill.template.typeMana == 0 ? "" : "%");
                info += "|n0Thời gian hồi chiêu: " + C_2851929e80.m_bd1197958c(skill.m_0ee4a33051()) + " mili giây";
            }
            if (skill.level == skill.template.maxLevel && skill.upgrade > 0) {
                if (skill.upgrade >= skill.template.maxUpgrade) {
                    info += "|n7Đã cường hóa tối đa";
                } else {
                    info += "|n7Cường hóa: " + skill.upgrade;
                    info += "|n7Điểm thành thạo: " + C_2851929e80.m_bd1197958c(skill.point) + "/" + C_2851929e80.m_bd1197958c(skill.template.pointUpgrade[skill.upgrade]);
                }
            }
        }
        if (skill.level < skill.template.maxLevel) {
            info += "|n7Cấp tiếp theo: " + (skill.level + 1);
            for (C_8fbad7c943 v_d36bb32198 : skill.template.options) {
                int param = v_d36bb32198.m_1df0f1adac(skill.level + 1, 0);
                if (param <= 0) {
                    continue;
                }
                info += "|n0" + v_d36bb32198.m_bc7f09dc08(skill.level + 1, 0);
            }
            if (skill.template.isProactive) {
                info += "|n0KI tiêu hao: " + C_2851929e80.m_bd1197958c(skill.m_085fd7e198(skill.level + 1)) + (skill.template.typeMana == 0 ? "" : "%");
                info += "|n0Thời gian hồi chiêu: " + C_2851929e80.m_bd1197958c(skill.m_0ee4a33051(skill.level + 1)) + " mili giây";
            }
        }
        tabInfo.m_41bb5cd557(skill.m_ec58aef3ed(), info, -1, 0, 0, m_2e97d6e7b5(skill));
    }

    private C_2f74640b42<C_a99e28ac79> m_2e97d6e7b5(C_846732284d skill) {
        C_2f74640b42<C_a99e28ac79> commands = new C_2f74640b42<C_a99e28ac79>();
        if (type != C_6dfb2aae24.tabDisciple.type) {
            if (skill.level < skill.template.maxLevel) {
                commands.Add(new C_f454fbb472("Cộng", this, 12, skill));
            }
            if (skill.template.isProactive) {
                commands.Add(new C_f454fbb472("Gán", this, 13, skill));
            }
        }
        if (commands.Count() == 0) {
            commands.Add(new C_f454fbb472("OK", this, 15, null));
        }
        return commands;
    }

    public void m_c64e84f2a6(C_22ff7b969a player, int index) {
        if (index > 3) {
            return;
        }
        String name = "";
        String info = "";
        long potential = 0L;
        int point = 0;
        if (index == 0) {
            name = "Sức mạnh";
            info = "n0Tăng sức đánh khi tấn công";
            info += "|n0(1 điểm = 1 sức đánh)";
            //info += "|n0(từ cấp 30 trở lên tăng thêm 0.5 sức đánh với mỗi 10 cấp)";
            point = player.baseDamage;
            potential = player.potentialUpDamage;
        } else if (index == 1) {
            name = "Thể lực";
            info = "n0Tăng HP";
            long v_b767164113 = 20L + (player.level - 20) / 10 * 10;
            if (v_b767164113 < 20L) {
                v_b767164113 = 20L;
            }
            v_b767164113 = 20L;
            info += "|n0(1 điểm = " + v_b767164113 + "HP)";
            //info += "|n0(Sẽ tăng thêm tại các mốc cấp 30, 40, 50,...)";
            point = player.baseHp;
            potential = player.potentialUpHp;
        } else if (index == 2) {
            name = "Trí lực";
            info = "n0Tăng KI";
            long v_b767164113 = 20L + (player.level - 20) / 10 * 10;
            if (v_b767164113 < 20L) {
                v_b767164113 = 20L;
            }
            v_b767164113 = 20L;
            info += "|n0(1 điểm = " + v_b767164113 + "KI)";
            //info += "|n0(Sẽ tăng thêm tại các mốc cấp 30, 40, 50,...)";
            point = player.baseMp;
            potential = player.potentialUpMp;
        } else if (index == 3) {
            name = "Thân pháp";
            info = "n0Tăng né đòn, chí mạng";
            info += "|n0(1 điểm = 10 né đòn, 10 chí mạng)";
            point = player.baseConstitution;
            potential = player.potentialUpConstitution;
        }
        info += "|n0Điểm hiện tại: " + C_2851929e80.m_bd1197958c(point);
        int v_c585f64627;
        String v_c9bbf57bb5 = C_2851929e80.Empty;
        if (index == 0) {
            v_c585f64627 = player.baseDamage + 2000;
            if (v_c585f64627 > player.baseHp + 1000) {
                v_c585f64627 = player.baseHp + 1000;
            }
            if (v_c585f64627 > player.baseMp + 1000) {
                v_c585f64627 = player.baseMp + 1000;
            }
            v_c9bbf57bb5 = "(!) Để tăng giới hạn Sức mạnh hãy nâng điểm Thể lực và Trí lực";
            v_c9bbf57bb5 += "|n0(!) Điểm Sức mạnh không thể chênh lệch quá 1000 điểm so với điểm Thể lực và Trí lực";
        } else if (index == 1) {
            v_c585f64627 = player.baseHp + 2000;
            if (v_c585f64627 > player.baseDamage + 1000) {
                v_c585f64627 = player.baseDamage + 1000;
            }
            if (v_c585f64627 > player.baseMp + 1000) {
                v_c585f64627 = player.baseMp + 1000;
            }
            v_c9bbf57bb5 = "(!) Để tăng giới hạn Thể lực hãy nâng điểm Sức mạnh và Trí lực";
            v_c9bbf57bb5 += "|n0(!) Điểm Thể lực không thể chênh lệch quá 1000 điểm so với điểm Sức mạnh và Trí lực";
        } else if (index == 2) {
            v_c585f64627 = player.baseMp + 2000;
            if (v_c585f64627 > player.baseHp + 1000) {
                v_c585f64627 = player.baseHp + 1000;
            }
            if (v_c585f64627 > player.baseDamage + 1000) {
                v_c585f64627 = player.baseDamage + 1000;
            }
            v_c9bbf57bb5 = "(!) Để tăng giới hạn Trí lực hãy nâng điểm Sức mạnh và Thể lực";
            v_c9bbf57bb5 += "|n0(!) Điểm Trí lực không thể chênh lệch quá 1000 điểm so với điểm Sức mạnh và Thể lực";
        } else {
            v_c585f64627 = 300;
        }
        info += "|n0Chỉ có thể nâng tối đa lên " + C_2851929e80.m_bd1197958c(v_c585f64627) + " điểm";
        if (v_c9bbf57bb5 != "") {
            info += "|n0" + v_c9bbf57bb5;
        }

        if (player.potential > potential) {
            info += "|n0Cần " + upPointPotentialInfo.replace("#", C_2851929e80.m_bd1197958c(potential));
        } else {
            info += "|n3Cần " + upPointPotentialInfo.replace("#", C_2851929e80.m_bd1197958c(potential));
        }
        info += "|n7Điểm tiềm năng còn lại: " + C_2851929e80.m_bd1197958c(player.potential);
        tabInfo.m_41bb5cd557(name, info, -1, 0, 0, m_761985b937(index));
    }

    private C_2f74640b42<C_a99e28ac79> m_761985b937(int index) {
        C_2f74640b42<C_a99e28ac79> commands = new C_2f74640b42<C_a99e28ac79>();
        commands.Add(new C_f454fbb472("Cộng", this, 17, index));
        commands.Add(new C_f454fbb472("Cộng nhiều", this, 18, index));
        return commands;
    }

    private long m_fc6bb3327b() {
        long v_c3dcdc8a48 = 0;
        C_02a89de396 item = itemNextUpgrade.item;
        if (item != null) {
            int upgrade = item.m_2333ca3f35();
            if (upgrade > STONE_UPGRADE.length) {
                return 0;
            }
            for (int index : indexsUpgrade) {
                C_02a89de396 i = C_22ff7b969a.me.itemsBag.Get(index);
                if (i != null && i.template.type == 18) {
                    if (i.template.id <= 57) {
                        v_c3dcdc8a48 += STONE[i.template.id - 50] * (long) i.quantity;
                    } else {
                        v_c3dcdc8a48 += STONE[i.template.id - 150] * (long) i.quantity;
                    }
                }
            }
        }
        return v_c3dcdc8a48;
    }

    private int m_46023108c3() {
        if (indexsUpgrade.Count() == 0) {
            return 50;
        }
        if (itemsUpgrade.Count() == 0 || itemsUpgrade.Get(0).item.template.id == 161) {
            return 50;
        }
        if (itemsUpgrade.Get(0).item.template.id == 57) {
            return 158;
        }
        return itemsUpgrade.Get(0).item.template.id + 1;
    }

    private C_02a89de396 m_cf4e64267a() {
        int id = m_46023108c3();
        if (id == 50) {
            return null;
        }
        C_02a89de396 item = new C_02a89de396();
        item.template = C_a7d679783a.instance.itemTemplates.Get(id);
        item.quantity = 1;
        return item;
    }

    private int m_db07a1acf6() {
        int id = m_46023108c3();
        if (id == 50) {
            return 0;
        }
        if (id <= 57) {
            return XU_UPGRADE_STONE[id - 51];
        }
        return XU_UPGRADE_STONE[id - 151];
    }

    private void m_9475604240() {
        cmdTeams.Clear();
        if (C_22ff7b969a.me.team == null) {
            cmdTeams.Add(new C_f454fbb472("Tìm", this, 42, null));
            cmdTeams.Add(new C_f454fbb472("Tạo", this, 43, null));
            return;
        }
        cmdTeams.Add(new C_f454fbb472("Rời", this, 46, null));
        if (C_22ff7b969a.me.id == C_22ff7b969a.me.team.members.Get(0).player.id) {
            cmdTeams.Add(new C_f454fbb472("Đổi trạng thái", this, 47, null));
        }
        cmdTeams.Add(new C_f454fbb472("Làm mới", this, 48, null));
    }

    public void m_5f755c9cf7() {
        cmdClans.Clear();
        if (C_22ff7b969a.me.clan != null) {
            if (C_22ff7b969a.me.clan.roleId > 0) {
                cmdClans.Add(new C_f454fbb472("Rời bang", this, 61, null));
            }
            cmdClans.Add(new C_f454fbb472("Đóng góp", this, 62, null));
            if (C_22ff7b969a.me.clan.roleId == 0) {
                cmdClans.Add(new C_f454fbb472("Khẩu hiệu", this, 63, null));
            }
            if (C_22ff7b969a.me.clan.roleId < 2) {
                cmdClans.Add(new C_f454fbb472("Thông báo", this, 64, null));
            }
        }
    }

    public void m_200742ae8f() {
        cmdFlags.Clear();
        for (int i = 0; i < strFlags.length; i++) {
            C_f838347e1c v_2b41792208 = new C_f838347e1c(this, 74, i);
            v_2b41792208.name = strFlags[i];
            v_2b41792208.description = infoFlags[i];
            cmdFlags.Add(v_2b41792208);
        }
    }

    private void m_dfe22d3dbf() {
        cmdSettings.Clear();
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 0, "Âm thanh"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 1, "Giảm đồ họa"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 2, "Hiệu ứng vòng quay"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 3, "Ẩn Avatar/Cải trang"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 4, "Hào quang nhân vật"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 5, "Huy hiệu nhân vật"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 6, "Chặn người lạ"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 7, "Tự đánh"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 8, "Lưu khu vực"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 9, "Tự nhặt"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 10, "Tránh Tinh anh"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 11, "Tránh Thủ lĩnh"));
        cmdSettings.Add(new C_6f03f50c3f(this, 73, 12, "Tự động đăng nhập lại"));
    }

    private void m_b19eda09f1() {
        cmdSettingFocus.Clear();
        cmdSettingFocus.Add(new C_23f2ed9546(this, 86, 0, "Chọn Vật phẩm"));
        cmdSettingFocus.Add(new C_23f2ed9546(this, 86, 1, "Chọn NPC"));
        cmdSettingFocus.Add(new C_23f2ed9546(this, 86, 2, "Chọn Quái"));
        cmdSettingFocus.Add(new C_23f2ed9546(this, 86, 3, "Chọn Người"));
        cmdSettingFocus.Add(new C_23f2ed9546(this, 86, 4, "Chọn Đối thủ"));
    }

    private void m_6bf4b5bd88() {
        cmdFriends.Clear();
        cmdFriends.Add(new C_f454fbb472("Thêm bạn", this, 84, null));
    }

    public void m_9bfb28f12d(C_22ff7b969a player) {
        C_429b671d1b chat = findCmdPMsg(player.id);
        if (chat == null) {
            cmdChatPlayers.Add(new C_429b671d1b(this, 53, player));
        }
        int index = 0;
        for (int i = 0; i < cmdChatPlayers.Count(); i++) {
            if (cmdChatPlayers.Get(i).player.id == player.id) {
                index = i;
                break;
            }
        }
        m_3c645f0aed(C_6dfb2aae24.tabChatPlayer.type);
        indexSelect = index;
        m_8a1aeb21cc();
        m_30e852c0f7();
    }

    public void m_540f94c8e3(C_22ff7b969a player, String message) {
        C_429b671d1b chat = findCmdPMsg(player.id);
        if (chat == null) {
            chat = new C_429b671d1b(this, 53, player);
            cmdChatPlayers.Add(chat);
        }
        chat.isNew = true;
        chat.messages.Add(new C_aff364bdb4(this, 52, player, message));
    }

    public boolean m_408f588920() {
        for (int i = 0; i < cmdChatPlayers.Count(); i++) {
            if (cmdChatPlayers.Get(i).isNew) {
                return true;
            }
        }
        return false;
    }

    public boolean m_d51a72866e() {
        return isNewMessageClan || isNewMessageTeam || m_408f588920();
    }

    private void m_9762bd7053() {
        items.Clear();
        if (isShowBag) {
            for (int i = 0; i < C_22ff7b969a.me.itemsBag.Count(); i++) {
                items.Add(new C_3d55315b4e(this, 3, i));
            }
        } else {
            for (int i = 0; i < C_22ff7b969a.me.itemsBox.Count(); i++) {
                items.Add(new C_3d55315b4e(this, 3, i));
            }
        }
        int v_744b9a365d = 6;
        int v_c82d9877d2 = 6;
        int v_d6a89aca5c = imgBgrItem.m_07a912561e();
        int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
        int v_482d6422e3 = 7;
        wScroll = v_482d6422e3 * (v_744b9a365d + 1) + v_d6a89aca5c * v_744b9a365d;
        hScroll = v_482d6422e3 * (v_c82d9877d2 + 1) + v_5e5902f81e * v_c82d9877d2;
        xScroll = x + 35;
        yScroll = y + h - hScroll - imgBorderCoin.m_831f5eb1fe() - 43;
        for (int i = 0; i < items.Count(); i++) {
            C_3d55315b4e it = items.Get(i);
            it.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            it.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        cmdBag.x = xScroll + v_482d6422e3;
        cmdBag.y = yScroll - v_482d6422e3 - cmdBag.h;
        cmdBox.x = cmdBag.x + cmdBag.w + v_482d6422e3;
        cmdBox.y = cmdBag.y;
        cmdInfoPlayer.x = x + w - 35 - cmdInfoPlayer.w - v_482d6422e3;
        cmdInfoPlayer.y = cmdBag.y;
        cmdOutFitOther.x = cmdInfoPlayer.x - v_482d6422e3 - cmdInfoPlayer.w;
        cmdOutFitOther.y = cmdBag.y;
        cmdOutFit.x = cmdOutFitOther.x - v_482d6422e3 - cmdOutFitOther.w;
        cmdOutFit.y = cmdBag.y;

        int v_c6af7e0813 = items.Count() / v_744b9a365d + (items.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;

        v_744b9a365d = 6;
        v_c82d9877d2 = 6;
        int v_68b2a79ef1 = x + w - 35 - v_482d6422e3 * v_744b9a365d - v_d6a89aca5c * v_744b9a365d;
        for (int i = 0; i < itemsBody.length; i++) {
            itemsBody[i] = new C_3d55315b4e(this, 5, i);
            if (i < 4) {
                itemsBody[i].x = v_68b2a79ef1;
                itemsBody[i].y = yScroll + v_482d6422e3 + i * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 8) {
                itemsBody[i].x = v_68b2a79ef1 + (v_744b9a365d - 1) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (i - 4) * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 14) {
                itemsBody[i].x = v_68b2a79ef1 + (i - 8) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3);
            } else {
                itemsBody[i].x = v_68b2a79ef1 + (i - 14) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (v_c82d9877d2 - 1) * (v_d6a89aca5c + v_482d6422e3);
            }
        }
        xPlayerBag = v_68b2a79ef1 + (v_482d6422e3 * v_744b9a365d + v_d6a89aca5c * v_744b9a365d) / 2;
        yPlayerBag = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3) - 10;
        xInfoPlayerBag = v_68b2a79ef1;
        yInfoPlayerBag = yScroll + v_482d6422e3;
        xScrollInfo = xInfoPlayerBag;
        yScrollInfo = yInfoPlayerBag;
        wScrollInfo = imgBgrInfoPlayer.m_07a912561e();
        hScrollInfo = imgBgrInfoPlayer.m_831f5eb1fe();
        cmyInfoLim = 0;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        cmyInfo = cmyInfoTo = 0;
    }

    private void m_82b255a8cd(C_a97feab23d g) {
        // Paint bag or box
        cmdBag.Paint(g, isShowBag);
        cmdBox.Paint(g, !isShowBag);
        cmdInfoPlayer.Paint(g, typeShowOutFit == 2);
        cmdOutFit.Paint(g, typeShowOutFit == 0);
        cmdOutFitOther.Paint(g, typeShowOutFit == 1);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (isShowBag) {
            boolean v_94e72063f0 = false;
            for (C_6dfb2aae24 v_9e03b759c2 : tabs) {
                if ((v_9e03b759c2.type == C_6dfb2aae24.tabShop.type && typeShop == 1) || v_9e03b759c2.type == C_6dfb2aae24.tabUpgrade.type) {
                    v_94e72063f0 = true;
                    break;
                }
            }
            for (int i = 0; i < items.Count(); i++) {
                items.Get(i).item = C_22ff7b969a.me.itemsBag.Get(i);
                items.Get(i).Paint(g);
                if (indexSelect == i) {
                    g.m_ce36af8041(C_8060f2da14.imgSelectItem, items.Get(i).x - 5, items.Get(i).y - 5);
                }
                if (v_94e72063f0 && C_22ff7b969a.me.itemsBag.Get(i) != null && !isLightBag[i]) {
                    g.m_d217a1c998(Color.BLACK, 0.9f);
                    g.m_6391a24dcf(items.Get(i).x - 4, items.Get(i).y - 4, items.Get(i).w + 8, items.Get(i).h + 8, 8);
                }
            }
        } else {
            for (int i = 0; i < items.Count(); i++) {
                items.Get(i).item = C_22ff7b969a.me.itemsBox.Get(i);
                items.Get(i).Paint(g);
            }
        }
        g.m_6a84df0078();

        g.m_ce36af8041(imgBorderCoin, xScroll + 7, yScroll + hScroll + 7);
        g.m_ce36af8041(imgCoin, xScroll + 14, yScroll + hScroll + 7 + (imgBorderCoin.h - imgCoin.h) / 2);

        // ===== Xu =====
        String coin = C_2851929e80.m_bd1197958c(C_22ff7b969a.me.coin);
        if (C_22ff7b969a.me.coin >= 1_000_000_000_000L) {
            coin = C_2851929e80.m_61731449d4(C_22ff7b969a.me.coin);
        }
        C_7cc051e905.text_mini_white.m_c444e8768f(g, coin,
                xScroll + imgBorderCoin.m_07a912561e(),
                yScroll + hScroll + 7 + (imgBorderCoin.h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 1);

        int v_55e9f11cf0 = imgBorderCoin.m_07a912561e() + 5;

        // ===== Xu khóa =====
//        g.DrawImage(imgBorderCoin, coinLockX, currencyY);
//        g.DrawImage(imgCoinLock, coinLockX + 7, currencyY + (currencyBoxH - imgCoinLock.h) / 2);
//
//        coin = Utils.GetMoneys(Player.me.coinLock);
//        if (Player.me.coinLock >= 1_000_000_000_000L) {
//            coin = Utils.FormatNumber(Player.me.coinLock);
//        }
//        MyFont.text_mini_white.DrawString(g, coin,
//                coinLockX + currencyBoxW - 7,
//                currencyY + (currencyBoxH - MyFont.text_mini_white.GetHeight()) / 2, 1);

        // ===== Kim cương =====
        g.m_ce36af8041(imgBorderCoin, xScroll + 7 + v_55e9f11cf0, yScroll + hScroll + 7);
        g.m_ce36af8041(imgDiamond, xScroll + 14 + v_55e9f11cf0, yScroll + hScroll + 7 + (imgBorderCoin.h - imgDiamond.h) / 2);
        C_7cc051e905.text_mini_white.m_c444e8768f(g, C_2851929e80.m_bd1197958c(C_22ff7b969a.me.diamond),
                xScroll + imgBorderCoin.m_07a912561e() + v_55e9f11cf0,
                yScroll + hScroll + 7 + (imgBorderCoin.h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 1);

        // ===== Ruby =====
//        g.DrawImage(imgBorderCoin, rubyX, currencyY);
//        g.DrawImage(imgRuby, rubyX + 7, currencyY + (currencyBoxH - imgRuby.h) / 2);
//
//        String ruby = Utils.GetMoneys(Player.me.ruby);
//        if (Player.me.ruby >= 1_000_000_000_000L) {
//            ruby = Utils.FormatNumber(Player.me.ruby);
//        }
//        MyFont.text_mini_white.DrawString(g, ruby,
//                rubyX + currencyBoxW - 7,
//                currencyY + (currencyBoxH - MyFont.text_mini_white.GetHeight()) / 2, 1);
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
        // Paint body
        g.m_6a84df0078();
        if (typeShowOutFit == 0 || typeShowOutFit == 1) {
            C_2f74640b42<C_02a89de396> items = typeShowOutFit == 0 ? C_22ff7b969a.me.itemsBody : C_22ff7b969a.me.itemsOther;
            for (int i = 0; i < itemsBody.length; i++) {
                switch (i) {
                    case 0: {
                        itemsBody[i].item = items.Get(6);
                        itemsBody[i].Paint(g, "Áo");
                        break;
                    }
                    case 1: {
                        itemsBody[i].item = items.Get(0);
                        itemsBody[i].Paint(g, "Găng tay");
                        break;
                    }
                    case 2: {
                        itemsBody[i].item = items.Get(4);
                        itemsBody[i].Paint(g, "Quần");
                        break;
                    }
                    case 3: {
                        itemsBody[i].item = items.Get(2);
                        itemsBody[i].Paint(g, "Giày");
                        break;
                    }
                    case 4: {
                        itemsBody[i].item = items.Get(7);
                        itemsBody[i].Paint(g, "Radar");
                        break;
                    }
                    case 5: {
                        itemsBody[i].item = items.Get(5);
                        itemsBody[i].Paint(g, "Dây chuyền");
                        break;
                    }
                    case 6: {
                        itemsBody[i].item = items.Get(3);
                        itemsBody[i].Paint(g, "Nhẫn");
                        break;
                    }
                    case 7: {
                        itemsBody[i].item = items.Get(1);
                        itemsBody[i].Paint(g, "Ngọc bội");
                        break;
                    }
                    case 8: {
                        itemsBody[i].item = items.Get(8);
                        itemsBody[i].Paint(g, "Cải trang");
                        break;
                    }
                    case 9: {
                        itemsBody[i].item = items.Get(10);
                        itemsBody[i].Paint(g, "Thú cưỡi");
                        break;
                    }
                    case 10: {
                        itemsBody[i].item = items.Get(9);
                        itemsBody[i].Paint(g, "Bông tai");
                        break;
                    }
                    case 11: {
                        itemsBody[i].item = items.Get(11);
                        itemsBody[i].Paint(g, "Bang hội");
                        break;
                    }
                    case 12: {
                        itemsBody[i].item = items.Get(12);
                        itemsBody[i].Paint(g, "Vòng kim hãm");
                        break;
                    }
                    case 13: {
                        itemsBody[i].item = items.Get(13);
                        itemsBody[i].Paint(g, "Chưa mở 1");
                        break;
                    }
                    case 14: {
                        itemsBody[i].item = items.Get(14);
                        itemsBody[i].Paint(g, "Chưa mở 2");
                        break;
                    }
                    case 15: {
                        itemsBody[i].item = items.Get(15);
                        itemsBody[i].Paint(g, "Chưa mở 3");
                        break;
                    }
                    case 16: {
                        itemsBody[i].item = items.Get(16);
                        itemsBody[i].Paint(g, "Chưa mở 4");
                        break;
                    }
                    case 17: {
                        itemsBody[i].item = items.Get(17);
                        itemsBody[i].Paint(g, "Chưa mở 5");
                        break;
                    }
                    case 18: {
                        itemsBody[i].item = items.Get(18);
                        itemsBody[i].Paint(g, "Chưa mở 6");
                        break;
                    }
                    case 19: {
                        itemsBody[i].item = items.Get(19);
                        itemsBody[i].Paint(g, "Chưa mở 7");
                        break;
                    }
                }

            }
            g.m_ce36af8041(imgWallBag, xPlayerBag, yPlayerBag, C_e21e0cb3e3.BOTTOM_HCENTER);
            int frame = (C_22ff7b969a.me.frameTick % 15 >= 5) ? 1 : 0;
            if (C_22ff7b969a.me.body != null) {
                int icon = C_22ff7b969a.me.body.template.stand.Get(frame);
                if (icon != -1) {
                    C_26cac87e5f.instance.m_e54fff262e(g, icon, xPlayerBag + C_22ff7b969a.me.body.template.dx, yPlayerBag - 25 - C_22ff7b969a.me.body.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
                }
            }
            if (C_22ff7b969a.me.head != null) {
                int icon = C_22ff7b969a.me.head.template.stand.Get(frame);
                if (icon != -1) {
                    C_26cac87e5f.instance.m_e54fff262e(g, icon, xPlayerBag + C_22ff7b969a.me.head.template.dx, yPlayerBag - 25 - C_22ff7b969a.me.head.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
                }
            }
        } else {
            g.m_ce36af8041(imgBgrInfoPlayer, xInfoPlayerBag, yInfoPlayerBag);
            g.m_6b5041ff9a(xScrollInfo, yScrollInfo + 5, wScrollInfo, hScrollInfo - 10);
            g.m_f6cf0ddff8(0, -cmyInfo);
            int dis = C_7cc051e905.text_mini_brown.m_831f5eb1fe() + 2;
            int num = -dis + 10;
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Nhân vật: " + C_22ff7b969a.me.name, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Bang hội: " + (C_22ff7b969a.me.clan != null ? C_22ff7b969a.me.clan.name : "Chưa có"), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            if (C_22ff7b969a.me.gender == 0) {
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Earth", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            } else if (C_22ff7b969a.me.gender == 1) {
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Namek", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            } else {
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Saiyan", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            }
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, C_19d3544ad4.levels.get(C_22ff7b969a.me.level).name.replace("#", C_22ff7b969a.me.gender == 0 ? "Nhân" : (C_22ff7b969a.me.gender == 1 ? "Namek" : "Sayain")) + ": " + C_2851929e80.m_61731449d4(C_22ff7b969a.me.power) + " sức mạnh", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Cấp: " + C_22ff7b969a.me.level + " + " + C_22ff7b969a.me.m_a00f6ec068() , xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "HP: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.hp) + "/" + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.maxHp), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "KI: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.mp) + "/" + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.maxMp), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Sức đánh: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.maxDamage), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Chí mạng: " + C_22ff7b969a.me.critical, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Giảm sát thương: " + C_22ff7b969a.me.reduceDamage, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Phản sát thương: " + C_22ff7b969a.me.strikeBack, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Né đòn: " + C_22ff7b969a.me.dodge, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút HP: " + C_22ff7b969a.me.bloodsucking, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút KI: " + C_22ff7b969a.me.manaSucking, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Số lần đi bản doanh: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.countBarrack), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Điểm năng động: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.pointActivity), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hiếu chiến: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.pointPk), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
            cmyInfoLim = num - hScrollInfo + dis;
            if (cmyInfoLim < 0) {
                cmyInfoLim = 0;
            }
            g.m_6a84df0078();
            if (cmyInfoLim > 0) {
                m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 20, 1, hScrollInfo - 40, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
            }
        }
    }

    private void m_5f7db879af() {
        skills.Clear();
        for (int i = 0; i < C_22ff7b969a.me.skills.Count(); i++) {
            C_e0060ff81a v_2b41792208 = new C_e0060ff81a();
            v_2b41792208.actionListener = this;
            v_2b41792208.actionId = 11;
            v_2b41792208._object = i;
            v_2b41792208.skill = C_22ff7b969a.me.skills.Get(i);
            skills.Add(v_2b41792208);
        }
        int v_f85c61b277 = C_e0060ff81a.imgBgr.m_07a912561e();
        xScroll = x + 40;
        yScroll = y + 80;
        wScroll = w - 80;
        hScroll = v_f85c61b277 + 40;
        int dis = 10;
        int v_57578e4977 = v_f85c61b277 * skills.Count() + dis * (skills.Count() - 1) + 40;
        int v_779a443993 = xScroll + 20;
        if (v_57578e4977 < wScroll) {
            v_779a443993 = xScroll + (wScroll - v_57578e4977) / 2;
        }
        int v_fb1f7b76dc = yScroll + hScroll / 2 + 10;
        for (int i = 0; i < skills.Count(); i++) {
            C_e0060ff81a skill = skills.Get(i);
            skill.x = v_779a443993 + skill.w / 2 + (v_f85c61b277 + dis) * i;
            skill.y = v_fb1f7b76dc;
        }
        cmxLim = v_57578e4977 - wScroll;
        if (cmxLim < 0) {
            cmxLim = 0;
        }
        cmx = cmxTo = 0;
        int v_d23fcd64dc = yScroll + hScroll + 100;
        cmdPotentials[0].x = xScroll;
        cmdPotentials[0].y = v_d23fcd64dc;
        cmdPotentials[1].x = xScroll + wScroll - cmdPotentials[1].w;
        cmdPotentials[1].y = cmdPotentials[0].y;
        cmdPotentials[2].x = xScroll;
        cmdPotentials[2].y = v_d23fcd64dc + cmdPotentials[0].h + 10;
        cmdPotentials[3].x = xScroll + wScroll - cmdPotentials[1].w;
        cmdPotentials[3].y = cmdPotentials[2].y;
    }

    private void m_63b3c7c814(C_a97feab23d g) {
        // Paint skill
        C_7cc051e905.text_orange.m_c444e8768f(g, "Điểm kĩ năng: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.pointSkill), xScroll + 20, yScroll - 40, 0);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(-cmx, 0);
        for (int i = 0; i < skills.Count(); i++) {
            skills.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        g.m_ce36af8041(imgBgrSkill, xScroll, yScroll);
        C_7cc051e905.text_orange.m_c444e8768f(g, "Điểm tiềm năng: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.potential), xScroll + 20, cmdPotentials[0].y - 40, 0);
        for (int i = 0; i < cmdPotentials.length; i++) {
            if (i == 0) {
                cmdPotentials[i].caption = "Sức mạnh: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.baseDamage);
                cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.me.potentialUpDamage));
            } else if (i == 1) {
                cmdPotentials[i].caption = "Thể lực: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.baseHp);
                cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.me.potentialUpHp));
            } else if (i == 2) {
                cmdPotentials[i].caption = "Trí lực: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.baseMp);
                cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.me.potentialUpMp));
            } else if (i == 3) {
                cmdPotentials[i].caption = "Thân pháp: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.me.baseConstitution);
                cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.me.potentialUpConstitution));
            }
            cmdPotentials[i].Paint(g);
        }
    }

    private void m_76c0f6109c() {
        // khu vuc huong dan
        wScrollInfo = imgBgrInfoUpgrade.m_07a912561e();
        hScrollInfo = imgBgrInfoUpgrade.m_831f5eb1fe();
        xScrollInfo = x + 35;
        yScrollInfo = y + h - hScrollInfo - 35;
        cmyInfoLim = 0;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        cmyInfo = cmyInfoTo = 0;
        // khu vuc nang cap
        cmdUpgrade.y = yScrollInfo + hScrollInfo - cmdUpgrade.h;
        itemsUpgrade.Clear();
        if (typeUpgrade == 0) {
            itemUpgrade.x = x + w / 2 + (w / 2 - itemUpgrade.w * 3) / 2 - itemUpgrade.w / 2;
            itemUpgrade.y = y + 50;
            itemNextUpgrade.x = itemUpgrade.x + itemUpgrade.w * 2;
            itemNextUpgrade.y = itemUpgrade.y;
            for (int i = 0; i < 24; i++) {
                itemsUpgrade.Add(new C_3d55315b4e(this, 23, i));
            }
            int v_744b9a365d = 6;
            int v_c82d9877d2 = 4;
            int v_d6a89aca5c = imgBgrItem.m_07a912561e();
            int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
            int v_482d6422e3 = 7;
            wScroll = v_482d6422e3 * (v_744b9a365d + 1) + v_d6a89aca5c * v_744b9a365d;
            hScroll = v_482d6422e3 * (v_c82d9877d2 + 1) + v_5e5902f81e * v_c82d9877d2;
            xScroll = x + w - wScroll - 35;
            yScroll = cmdUpgrade.y - 20 - hScroll;
            for (int i = 0; i < itemsUpgrade.Count(); i++) {
                C_3d55315b4e item = itemsUpgrade.Get(i);
                item.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                item.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
            }
        } else if (typeUpgrade == 1) {
            for (int i = 0; i < 24; i++) {
                itemsUpgrade.Add(new C_3d55315b4e(this, 23, i));
            }
            int v_744b9a365d = 6;
            int v_c82d9877d2 = 4;
            int v_d6a89aca5c = imgBgrItem.m_07a912561e();
            int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
            int v_482d6422e3 = 7;
            wScroll = v_482d6422e3 * (v_744b9a365d + 1) + v_d6a89aca5c * v_744b9a365d;
            hScroll = v_482d6422e3 * (v_c82d9877d2 + 1) + v_5e5902f81e * v_c82d9877d2;
            xScroll = x + w - wScroll - 35;
            yScroll = cmdUpgrade.y - 20 - hScroll;
            for (int i = 0; i < itemsUpgrade.Count(); i++) {
                C_3d55315b4e item = itemsUpgrade.Get(i);
                item.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                item.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
            }
            itemUpgrade.x = xScroll + (wScroll - itemUpgrade.w) / 2;
            itemUpgrade.y = y + 50;
        } else if (typeUpgrade == 2) {
            for (int i = 0; i < 36; i++) {
                itemsUpgrade.Add(new C_3d55315b4e(this, 23, i));
            }
            int v_744b9a365d = 6;
            int v_c82d9877d2 = 6;
            int v_d6a89aca5c = imgBgrItem.m_07a912561e();
            int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
            int v_482d6422e3 = 7;
            wScroll = v_482d6422e3 * (v_744b9a365d + 1) + v_d6a89aca5c * v_744b9a365d;
            hScroll = v_482d6422e3 * (v_c82d9877d2 + 1) + v_5e5902f81e * v_c82d9877d2;
            xScroll = x + w - wScroll - 35;
            yScroll = cmdUpgrade.y - 20 - hScroll;
            for (int i = 0; i < itemsUpgrade.Count(); i++) {
                C_3d55315b4e item = itemsUpgrade.Get(i);
                item.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                item.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
            }
            itemUpgrade.x = xScroll + (wScroll - itemUpgrade.w) / 2;
            itemUpgrade.y = y + 50;
        }
        cmdUpgrade.x = xScroll + (wScroll - cmdUpgrade.w) / 2;
        cmyLim = 0;
        cmy = cmyTo = 0;
    }

    private void m_b8631f6502(C_a97feab23d g) {
        C_7cc051e905.text_brown.m_c444e8768f(g, "Hướng dẫn", xScrollInfo + wScrollInfo / 2, yScrollInfo - 35, 2);
        g.m_ce36af8041(imgBgrInfoUpgrade, xScrollInfo, yScrollInfo);
        g.m_6b5041ff9a(xScrollInfo, yScrollInfo + 5, wScrollInfo, hScrollInfo - 10);
        g.m_f6cf0ddff8(0, -cmyInfo);
        int dis = C_7cc051e905.text_mini_brown.m_831f5eb1fe() + 2;
        int num = -dis + 10;
        for (String info : infosUpgrade) {
            String[] vs = C_7cc051e905.text_mini_brown.m_4ac840b2ce(info, wScrollInfo - 30);
            for (String text : vs) {
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, text, xScrollInfo + 15, yScrollInfo + 5 + (num += dis), 0);
            }
        }
        cmyInfoLim = num - hScrollInfo;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        g.m_6a84df0078();
        if (cmyInfoLim > 0) {
            m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 20, 1, hScrollInfo - 40, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
        }
        g.m_6a84df0078();
        cmdUpgrade.Paint(g);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        for (int i = 0; i < itemsUpgrade.Count(); i++) {
            if (i < indexsUpgrade.Count()) {

                C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(indexsUpgrade.Get(i));
                if (item == null) {
                    indexsUpgrade.RemoveAt(i);
                }
                itemsUpgrade.Get(i).item = item;
            } else {
                itemsUpgrade.Get(i).item = null;
            }
            itemsUpgrade.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (typeUpgrade == 0) {
            if (indexUpgrade < 0 || indexUpgrade >= C_22ff7b969a.me.itemsBag.Count()) {
                itemUpgrade.item = null;
                itemNextUpgrade.item = null;
            } else {
                C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(indexUpgrade);
                if (item == null
                        || (item.template.type >= 8 && typeUpgrade == 0)
                        || (item.template.type != 18 && typeUpgrade == 1)) {
                    itemUpgrade.item = null;
                    itemNextUpgrade.item = null;
                } else {
                    itemUpgrade.item = item;
                    itemNextUpgrade.item = itemUpgrade.item.m_dafd2c8afb();
                }
            }
            itemUpgrade.Paint(g);
            itemNextUpgrade.Paint(g);
            g.m_ce36af8041(imgHintWay, itemUpgrade.x + itemUpgrade.w + itemUpgrade.w / 2 + (C_19d3544ad4.gameTick % 30 < 15 ? -3 : 3), itemUpgrade.y + itemUpgrade.h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
            long v_11829e38c8 = 0;
            if (itemUpgrade.item != null) {
                int upgrade = itemUpgrade.item.m_2333ca3f35();
                if (upgrade < STONE_UPGRADE.length) {
                    v_11829e38c8 = STONE_UPGRADE[upgrade];
                }
            }
            long v_6b3b92d049 = m_fc6bb3327b();
            if (v_6b3b92d049 > v_11829e38c8) {
                v_6b3b92d049 = v_11829e38c8;
            }
            int v_a55d47e1b5 = wScroll - 20;
            int v_76fad169b8 = xScroll + 10;
            int v_74c5f5b4c3 = itemUpgrade.y + itemUpgrade.h + 30;
            g.m_d217a1c998(Color.BLACK, 0.8f);
            g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_a55d47e1b5, 40, 8);
            int v_d434c3e49a = 0;
            if (v_11829e38c8 > 0) {
                v_d434c3e49a = (int) (v_6b3b92d049 * v_a55d47e1b5 / v_11829e38c8);
            }
            g.m_d217a1c998(65280, 0.8f);
            g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_d434c3e49a, 40, 8);
            C_7cc051e905.text_white.m_c444e8768f(g, C_2851929e80.m_bd1197958c(v_6b3b92d049) + "/" + C_2851929e80.m_bd1197958c(v_11829e38c8), v_76fad169b8 + v_a55d47e1b5 / 2, v_74c5f5b4c3 + 7, 2);
        } else if (typeUpgrade == 1) {
            itemUpgrade.item = m_cf4e64267a();
            itemUpgrade.Paint(g);

            C_7cc051e905.text_brown.m_c444e8768f(g, "Tiêu hao: " + C_2851929e80.m_bd1197958c(m_db07a1acf6()) + " xu", xScroll + 20, yScroll - 55, 0);
        }
    }

    private void m_423d5502c5() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        if (typeShop > 1) {
            hScroll -= 30;
        }
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        C_2f74640b42<C_02a89de396> items = itemsShop.ElementAt(tabIndex).getValue();
        for (int i = 0; i < items.Count(); i++) {
            C_02a89de396 _it = items.Get(i);
            _it.w = v_d6a89aca5c;
            _it.h = v_5e5902f81e;
            _it.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            _it.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
            _it.actionId = 26;
            _it.actionListener = this;
            _it._object = i;
            _it.isShow = true;
            _it.anchor = C_e21e0cb3e3.TOP_LEFT;
        }
        int v_c6af7e0813 = items.Count() / v_744b9a365d + (items.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_cb991ba06e(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        C_2f74640b42<C_02a89de396> items = itemsShop.ElementAt(tabIndex).getValue();
        if (items.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Gian hàng trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < items.Count(); i++) {
            items.Get(i).m_cb991ba06e(g);
        }
        g.m_6a84df0078();
        if (typeShop > 1) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Điểm còn lại: " + C_2851929e80.m_bd1197958c(pointShop), xScroll + 20, yScroll + hScroll + 10, 0);
        }
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_690c20e215() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        items.Clear();
        if (C_22ff7b969a.me.task != null) {
            for (int i = 0; i < C_22ff7b969a.me.task.items.Count(); i++) {
                items.Add(new C_3d55315b4e(this, 94, C_22ff7b969a.me.task.items.Get(i)));
            }
            while (items.Count() < 5) {
                items.Add(new C_3d55315b4e(this, 94, null));
            }
            if (cmyLim < 0) {
                cmyLim = 0;
            }
        } else {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_d57269bb2f(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        int v_6749fd0380 = C_7cc051e905.text_brown.m_831f5eb1fe();
        int num = -v_6749fd0380 + 10;
        if (C_22ff7b969a.me.task == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại không có nhiệm vụ nào", xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            g.m_6a84df0078();
            return;
        }
        C_7cc051e905.text_brown.m_c444e8768f(g, C_22ff7b969a.me.task.name, xScroll + wScroll / 2, yScroll + (num += v_6749fd0380), 2);
        num += 5;
        for (int i = 0; i < C_22ff7b969a.me.task.subTasks.Count(); i++) {
                /*if (i > Player.me.task.index)
                {
                    break;
                }*/
            C_777a6df75a v_4965f7f6eb = C_22ff7b969a.me.task.subTasks.Get(i);
            String text = "";
            if (v_4965f7f6eb.param > 1) {
                text = " [" + (i < C_22ff7b969a.me.task.index ? v_4965f7f6eb.param : C_22ff7b969a.me.task.param) + "/" + v_4965f7f6eb.param + "]";
            }
            if (i < C_22ff7b969a.me.task.index) {
                C_7cc051e905.text_brown.m_c444e8768f(g, "- " + v_4965f7f6eb.name + text, xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            } else if (i == C_22ff7b969a.me.task.index) {
                C_7cc051e905.text_brown.m_c444e8768f(g, "- " + v_4965f7f6eb.name + text, xScroll + 20 + (C_19d3544ad4.gameTick % 30 > 15 ? 0 : 3), yScroll + (num += v_6749fd0380), 0);
            } else {
                C_7cc051e905.text_brown.m_c444e8768f(g, "- ...", xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            }
        }
        if (C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index).description != "") {
            num += 5;
            C_2f74640b42<String> v_7cddeb65fb = C_7cc051e905.text_brown.splitFontVector("Ghi chú: " + C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index).description, wScroll - 40);
            for (int i = 0; i < v_7cddeb65fb.Count(); i++) {
                C_7cc051e905.text_brown.m_c444e8768f(g, v_7cddeb65fb.Get(i), xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            }
        }
        if (C_22ff7b969a.me.task.items.Count() > 0) {
            num += 5;
            C_7cc051e905.text_brown.m_c444e8768f(g, "Phần thưởng nhiệm vụ:", xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            int v_68e0d96265 = yScroll + num + v_6749fd0380 + 5;
            for (int i = 0; i < items.Count(); i++) {
                C_3d55315b4e _it = items.Get(i);
                if (i < C_22ff7b969a.me.task.items.Count()) {
                    _it.item = C_22ff7b969a.me.task.items.Get(i);
                }
                _it.y = v_68e0d96265;
                _it.x = xScroll + 20 + (_it.w + 6) * i;
                _it.Paint(g);
            }
        }
        cmyLim = num - hScroll + v_6749fd0380 + 8;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_b5693e180d() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        cmyLim = 0;
        cmy = cmyTo = 0;
    }

    private void m_0533ab4358(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        int v_6749fd0380 = C_7cc051e905.text_brown.m_831f5eb1fe();
        int num = -v_6749fd0380 + 10;
        if (C_22ff7b969a.me.taskDaily == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại chưa có nhiệm vụ nào", xScroll + 20, yScroll + (num += v_6749fd0380), 0);
            g.m_6a84df0078();
            return;
        }
        C_7cc051e905.text_brown.m_c444e8768f(g, "Nhiệm vụ hàng ngày", xScroll + wScroll / 2, yScroll + (num += v_6749fd0380), 2);
        num += 5;
        C_7cc051e905.text_brown.m_c444e8768f(g, "- " + String.valueOf(C_22ff7b969a.me.taskDaily), xScroll + 20 + (C_19d3544ad4.gameTick % 30 > 15 ? 0 : 3), yScroll + (num += v_6749fd0380), 0);
        num += 5;
        C_2f74640b42<String> v_7cddeb65fb = C_7cc051e905.text_brown.splitFontVector("Ghi chú: " + C_22ff7b969a.me.taskDaily.description, wScroll - 40);
        for (int i = 0; i < v_7cddeb65fb.Count(); i++) {
            C_7cc051e905.text_brown.m_c444e8768f(g, v_7cddeb65fb.Get(i), xScroll + 20, yScroll + (num += v_6749fd0380), 0);
        }

        cmyLim = num - hScroll + v_6749fd0380 + 8;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_4b04301dc2() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 115;
        hScroll = h - 140;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < areas.Count(); i++) {
            C_5006adf33a v_bbd8d5c145 = areas.Get(i);
            v_bbd8d5c145.w = v_d6a89aca5c;
            v_bbd8d5c145.h = v_5e5902f81e;
            v_bbd8d5c145.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            v_bbd8d5c145.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = areas.Count() / v_744b9a365d + (areas.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_c8abd01737(C_a97feab23d g) {
        g.m_ce36af8041(imgArea, x + 30, y + 20);
        C_7cc051e905.text_menu_main.m_c444e8768f(g, String.valueOf(Map.areaId), xScroll + 38, y + 36, 2);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Khu vực: " + Map.areaId, xScroll + 100, y + 40, 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, Map.name, xScroll + 100, y + 70, 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Dân số: " + areas.Get(Map.areaId).numPlayer + "/" + areas.Get(Map.areaId).maxPlayer, xScroll + wScroll, y + 40, 1);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Tổ đội: " + areas.Get(Map.areaId).numTeam, xScroll + wScroll, y + 70, 1);

        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (areas.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có khu vực nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < areas.Count(); i++) {
            areas.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_3e7a5c21c0() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        m_6bf4b5bd88();
        if (cmdFriends.Count() > 0) {
            hScroll -= cmdFriends.Get(0).h + 10;
        }
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < friends.Count(); i++) {
            C_1bb6fca641 v_2b41792208 = friends.Get(i);
            v_2b41792208.w = v_d6a89aca5c;
            v_2b41792208.h = v_5e5902f81e;
            v_2b41792208.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            v_2b41792208.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = friends.Count() / v_744b9a365d + (friends.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_4e93c853a1(C_a97feab23d g) {
        if (cmdFriends.Count() > 0) {
            for (int i = 0; i < cmdFriends.Count(); i++) {
                cmdFriends.Get(i).x = xScroll + wScroll - cmdFriends.Get(i).w - (cmdFriends.Get(i).w + 10) * i;
                cmdFriends.Get(i).y = yScroll + hScroll + 10;
                cmdFriends.Get(i).Paint(g);
            }
        }
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (friends.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có bạn bè nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < friends.Count(); i++) {
            friends.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_d37579e2f1() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < enemys.Count(); i++) {
            enemys.Get(i).w = v_d6a89aca5c;
            enemys.Get(i).h = v_5e5902f81e;
            enemys.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            enemys.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = enemys.Count() / v_744b9a365d + (enemys.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_9fedbbd842(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (enemys.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có kẻ thù nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < enemys.Count(); i++) {
            enemys.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_d328bbe940() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < tops.Count(); i++) {
            tops.Get(i).w = v_d6a89aca5c;
            tops.Get(i).h = v_5e5902f81e;
            tops.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            tops.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = tops.Count() / v_744b9a365d + (tops.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_d4462fcee1(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (tops.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < tops.Count(); i++) {
            tops.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_4787b1ca06() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < mapsSpaceship.Count(); i++) {
            mapsSpaceship.Get(i).w = v_d6a89aca5c;
            mapsSpaceship.Get(i).h = v_5e5902f81e;
            mapsSpaceship.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            mapsSpaceship.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = mapsSpaceship.Count() / v_744b9a365d + (mapsSpaceship.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_b7a7015cd5(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (mapsSpaceship.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < mapsSpaceship.Count(); i++) {
            mapsSpaceship.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_8827e2ae67() {
        int v_744b9a365d = 1;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgBgrAchivement.m_07a912561e();
        int v_5e5902f81e = imgBgrAchivement.m_831f5eb1fe();
        for (int i = 0; i < achievements.Count(); i++) {
            achievements.Get(i).w = v_d6a89aca5c;
            achievements.Get(i).h = v_5e5902f81e;
            achievements.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            achievements.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = achievements.Count() / v_744b9a365d + (achievements.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_c57c62e188(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (achievements.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < achievements.Count(); i++) {
            achievements.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_c056ddf26c() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        cmyLim = 0;
        cmy = cmyTo = 0;
    }

    private void m_919498ffc7(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        int v_6749fd0380 = C_7cc051e905.text_brown.m_831f5eb1fe();
        int num = -v_6749fd0380 + 10;
        for (int i = 0; i < notifications.Count(); i++) {
            String[] vs = C_7cc051e905.text_brown.m_4ac840b2ce(notifications.Get(i), wScroll - 20);
            for (int j = 0; j < vs.length; j++) {
                C_7cc051e905.text_brown.m_c444e8768f(g, vs[j], xScroll + 10, yScroll + (num += v_6749fd0380), 0);
            }
        }
        cmyLim = num - hScroll + v_6749fd0380 + 8;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_b81f7dcce1() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        cmyLim = 0;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
        m_9475604240();
        if (cmdTeams.Count() > 0) {
            hScroll -= cmdTeams.Get(0).h + 10;
        }
    }

    private void m_83291d3641(C_a97feab23d g) {
        if (cmdTeams.Count() > 0) {
            for (int i = 0; i < cmdTeams.Count(); i++) {
                cmdTeams.Get(i).x = xScroll + wScroll - cmdTeams.Get(i).w - (cmdTeams.Get(i).w + 10) * i;
                cmdTeams.Get(i).y = yScroll + hScroll + 10;
                cmdTeams.Get(i).Paint(g);
            }
        }
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (C_22ff7b969a.me.team == null) {
            if (teams.Count() == 0) {
                C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại bạn chưa có tổ đội", xScroll + 20, yScroll + 20, 0);
            } else {
                int v_744b9a365d = 2;
                int v_482d6422e3 = 7;
                int v_d6a89aca5c = imgItemShop.m_07a912561e();
                int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
                for (int i = 0; i < teams.Count(); i++) {
                    teams.Get(i).w = v_d6a89aca5c;
                    teams.Get(i).h = v_5e5902f81e;
                    teams.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                    teams.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
                    teams.Get(i).Paint(g);
                }
                int v_c6af7e0813 = teams.Count() / v_744b9a365d + (teams.Count() % v_744b9a365d == 0 ? 0 : 1);
                cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
                if (cmyLim < 0) {
                    cmyLim = 0;
                }
            }
        } else {
            int v_744b9a365d = 2;
            int v_482d6422e3 = 7;
            int v_d6a89aca5c = imgItemShop.m_07a912561e();
            int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
            for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
                C_22ff7b969a.me.team.members.Get(i)._object = i;
                C_22ff7b969a.me.team.members.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                C_22ff7b969a.me.team.members.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
                C_22ff7b969a.me.team.members.Get(i).Paint(g);
            }
            int v_c6af7e0813 = teams.Count() / v_744b9a365d + (teams.Count() % v_744b9a365d == 0 ? 0 : 1);
            cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
            if (cmyLim < 0) {
                cmyLim = 0;
            }
            g.m_6a84df0078();
            C_7cc051e905.text_white.m_c444e8768f(g, "Trạng thái: " + C_22ff7b969a.me.team.m_60908d21fe(), xScroll + 20, yScroll + hScroll - 2 - C_7cc051e905.text_white.m_831f5eb1fe(), 0);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_15c1c359d8() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70 - cmdChat.h - 10;
        cmdChat.x = xScroll + wScroll - cmdChat.w;
        cmdChat.y = yScroll + hScroll + 10;
        textChat.x = xScroll;
        textChat.y = cmdChat.y;
        textChat.name = C_f59fe6739a.input_chat_global;
        textChat.isFocus = true;
        int num = 7;
        while (cmdChatGlobals.Count() > 50) {
            cmdChatGlobals.RemoveAt(0);
        }
        for (int i = 0; i < cmdChatGlobals.Count(); i++) {
            num += cmdChatGlobals.Get(i).h + 20;
        }
        int v_5920646abb = cmyLim;
        cmyLim = num - 20 + 7 - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        if (cmyTo == v_5920646abb) {
            cmyTo = cmyLim;
            cmy = 0;
        }
    }

    private void m_4dea335ba2(C_a97feab23d g) {
        textChat.Paint(g);
        cmdChat.Paint(g);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdChatGlobals.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có tin nhắn nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        int num = 7;
        if (cmyLim > 0) {
            for (int i = 0; i < cmdChatGlobals.Count(); i++) {
                if (C_22ff7b969a.me.id == cmdChatGlobals.Get(i).player.id && !cmdChatGlobals.Get(i).isServer) {
                    cmdChatGlobals.Get(i).x = xScroll + wScroll - 7 - cmdChatGlobals.Get(i).w;
                } else {
                    cmdChatGlobals.Get(i).x = xScroll + 7;
                }
                cmdChatGlobals.Get(i).y = yScroll + num;
                num += cmdChatGlobals.Get(i).h + 20;
                cmdChatGlobals.Get(i).Paint(g);
            }
        } else {
            for (int i = cmdChatGlobals.Count() - 1; i >= 0; i--) {
                num += cmdChatGlobals.Get(i).h;
                if (C_22ff7b969a.me.id == cmdChatGlobals.Get(i).player.id && !cmdChatGlobals.Get(i).isServer) {
                    cmdChatGlobals.Get(i).x = xScroll + wScroll - 7 - cmdChatGlobals.Get(i).w;
                } else {
                    cmdChatGlobals.Get(i).x = xScroll + 7;
                }
                cmdChatGlobals.Get(i).y = yScroll + hScroll - 7 - num;
                num += 20;
                cmdChatGlobals.Get(i).Paint(g);
            }
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_c239a3bb85() {
        isNewMessageTeam = false;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70 - cmdChat.h - 10;
        cmdChat.x = xScroll + wScroll - cmdChat.w;
        cmdChat.y = yScroll + hScroll + 10;
        textChat.x = xScroll;
        textChat.y = cmdChat.y;
        textChat.name = C_f59fe6739a.input_chat_team;
        textChat.isFocus = true;
        int num = 7;
        if (cmdChatTeams.Count() > 100) {
            cmdChatTeams.RemoveAt(0);
        }
        for (int i = 0; i < cmdChatTeams.Count(); i++) {
            num += cmdChatTeams.Get(i).h + 20;
        }
        int v_5920646abb = cmyLim;
        cmyLim = num - 20 + 7 - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        if (cmyTo == v_5920646abb) {
            cmyTo = cmyLim;
            cmy = 0;
        }
    }

    private void m_0c0f8cdc0e(C_a97feab23d g) {
        textChat.Paint(g);
        cmdChat.Paint(g);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (C_22ff7b969a.me.team == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại bạn chưa có tổ đội", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        if (cmdChatTeams.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có tin nhắn nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        int num = 7;
        if (cmyLim > 0) {
            for (int i = 0; i < cmdChatTeams.Count(); i++) {
                if (C_22ff7b969a.me.id == cmdChatTeams.Get(i).player.id && !cmdChatTeams.Get(i).isServer) {
                    cmdChatTeams.Get(i).x = xScroll + wScroll - 7 - cmdChatTeams.Get(i).w;
                } else {
                    cmdChatTeams.Get(i).x = xScroll + 7;
                }
                cmdChatTeams.Get(i).y = yScroll + num;
                num += cmdChatTeams.Get(i).h + 20;
                cmdChatTeams.Get(i).Paint(g);
            }
        } else {
            for (int i = cmdChatTeams.Count() - 1; i >= 0; i--) {
                num += cmdChatTeams.Get(i).h;
                if (C_22ff7b969a.me.id == cmdChatTeams.Get(i).player.id && !cmdChatTeams.Get(i).isServer) {
                    cmdChatTeams.Get(i).x = xScroll + wScroll - 7 - cmdChatTeams.Get(i).w;
                } else {
                    cmdChatTeams.Get(i).x = xScroll + 7;
                }
                cmdChatTeams.Get(i).y = yScroll + hScroll - 7 - num;
                num += 20;
                cmdChatTeams.Get(i).Paint(g);
            }
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_7e288decaf() {
        isNewMessageClan = false;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70 - cmdChat.h - 10;
        cmdChat.x = xScroll + wScroll - cmdChat.w;
        cmdChat.y = yScroll + hScroll + 10;
        textChat.x = xScroll;
        textChat.y = cmdChat.y;
        textChat.name = C_f59fe6739a.input_chat_clan;
        textChat.isFocus = true;
        int num = 7;
        if (cmdChatClans.Count() > 100) {
            cmdChatClans.RemoveAt(0);
        }
        for (int i = 0; i < cmdChatClans.Count(); i++) {
            num += cmdChatClans.Get(i).h + 20;
        }
        int v_5920646abb = cmyLim;
        cmyLim = num - 20 + 7 - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        if (cmyTo == v_5920646abb) {
            cmyTo = cmyLim;
            cmy = 0;
        }
    }

    private void m_bab24637e1(C_a97feab23d g) {
        textChat.Paint(g);
        cmdChat.Paint(g);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (C_22ff7b969a.me.clan == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại bạn chưa có bang hội", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        if (cmdChatClans.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có tin nhắn nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        int num = 7;
        if (cmyLim > 0) {
            for (int i = 0; i < cmdChatClans.Count(); i++) {
                if (C_22ff7b969a.me.id == cmdChatClans.Get(i).player.id && !cmdChatClans.Get(i).isServer) {
                    cmdChatClans.Get(i).x = xScroll + wScroll - 7 - cmdChatClans.Get(i).w;
                } else {
                    cmdChatClans.Get(i).x = xScroll + 7;
                }
                cmdChatClans.Get(i).y = yScroll + num;
                num += cmdChatClans.Get(i).h + 20;
                cmdChatClans.Get(i).Paint(g);
            }
        } else {
            for (int i = cmdChatClans.Count() - 1; i >= 0; i--) {
                num += cmdChatClans.Get(i).h;
                if (C_22ff7b969a.me.id == cmdChatClans.Get(i).player.id && !cmdChatClans.Get(i).isServer) {
                    cmdChatClans.Get(i).x = xScroll + wScroll - 7 - cmdChatClans.Get(i).w;
                } else {
                    cmdChatClans.Get(i).x = xScroll + 7;
                }
                cmdChatClans.Get(i).y = yScroll + hScroll - 7 - num;
                num += 20;
                cmdChatClans.Get(i).Paint(g);
            }
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_8a1aeb21cc() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70 - cmdChat.h - 10;
        cmdChat.x = xScroll + wScroll - cmdChat.w;
        cmdChat.y = yScroll + hScroll + 10;
        textChat.x = xScroll;
        textChat.y = cmdChat.y;
        textChat.name = C_f59fe6739a.input_chat_player;
        textChat.isFocus = true;
        hScrollInfo = 0;
        if (cmdChatPlayers.Count() > 0) {
            if (cmdChatPlayers.Count() > 20) {
                cmdChatPlayers.RemoveAt(0);
            }
            xScrollInfo = xScroll;
            yScrollInfo = yScroll;
            wScrollInfo = wScroll;
            hScrollInfo = imgBtnMini.m_831f5eb1fe();
            yScroll += hScrollInfo + 10;
            hScroll -= hScrollInfo + 10;
            for (int i = 0; i < cmdChatPlayers.Count(); i++) {
                cmdChatPlayers.Get(i)._object = i;
                cmdChatPlayers.Get(i).x = xScrollInfo + (10 + cmdChatPlayers.Get(i).w) * i;
                cmdChatPlayers.Get(i).y = yScrollInfo;
            }
            cmxInfo = 0;
            cmxInfoTo = 0;
            cmxInfoLim = cmdChatPlayers.Count() * cmdChatPlayers.Get(0).w + (cmdChatPlayers.Count() - 1) * 10 - wScrollInfo;
            if (cmxInfoLim < 0) {
                cmxInfoLim = 0;
            }
        }
        int v_5920646abb = cmyLim;
        if (indexSelect >= 0 && indexSelect < cmdChatPlayers.Count()) {
            int num = 7;
            C_2f74640b42<C_aff364bdb4> messages = cmdChatPlayers.Get(indexSelect).messages;
            for (int i = 0; i < messages.Count(); i++) {
                num += messages.Get(i).h + 20;
            }
            cmyLim = num - 20 + 7 - hScroll;
            if (cmyLim < 0) {
                cmyLim = 0;
            }
            textChat.name = C_f59fe6739a.input_chat_player + " " + cmdChatPlayers.Get(indexSelect).player.name;
        } else {
            cmyLim = 0;
        }
        if (cmyTo == v_5920646abb) {
            cmyTo = cmyLim;
            cmy = 0;
        }
    }

    private void m_eea789093d(C_a97feab23d g) {
        textChat.Paint(g);
        cmdChat.Paint(g);
        if (hScrollInfo > 0) {
            g.m_6b5041ff9a(xScrollInfo, yScrollInfo, wScrollInfo, hScrollInfo);
            g.m_f6cf0ddff8(-cmxInfo, 0);
            for (int i = 0; i < cmdChatPlayers.Count(); i++) {
                cmdChatPlayers.Get(i).Paint(g);
            }
            g.m_6a84df0078();
        }
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdChatPlayers.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có tin nhắn nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        if (indexSelect < 0 || indexSelect >= cmdChatPlayers.Count()) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Chọn để xem tin nhắn", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        C_2f74640b42<C_aff364bdb4> messages = cmdChatPlayers.Get(indexSelect).messages;
        cmdChatPlayers.Get(indexSelect).isNew = false;
        int num = 7;
        if (cmyLim > 0) {
            for (int i = 0; i < messages.Count(); i++) {
                C_aff364bdb4 v_160ab67952 = messages.Get(i);
                if (C_22ff7b969a.me.id == v_160ab67952.player.id) {
                    v_160ab67952.x = xScroll + wScroll - 7 - v_160ab67952.w;
                } else {
                    v_160ab67952.x = xScroll + 7;
                }
                v_160ab67952.y = yScroll + num;
                num += v_160ab67952.h + 20;
                v_160ab67952.Paint(g);
            }
        } else {
            for (int i = messages.Count() - 1; i >= 0; i--) {
                C_aff364bdb4 v_160ab67952 = messages.Get(i);
                num += v_160ab67952.h;
                if (C_22ff7b969a.me.id == v_160ab67952.player.id) {
                    v_160ab67952.x = xScroll + wScroll - 7 - v_160ab67952.w;
                } else {
                    v_160ab67952.x = xScroll + 7;
                }
                v_160ab67952.y = yScroll + hScroll - 7 - num;
                num += 20;
                v_160ab67952.Paint(g);
            }
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_41b483a237() {
        xScroll = x + 35;
        wScroll = w / 2 - 70;
        yScroll = y + 90;
        hScroll = h - 170;
        wScrollInfo = wScroll;
        xScrollInfo = x + w - 35 - wScrollInfo;
        yScrollInfo = yScroll;
        hScrollInfo = hScroll;
        cmyLim = 0;
        cmyInfoLim = 0;
        cmy = cmyTo = 0;
        cmyInfo = cmyInfoTo = 0;
        cmdTrade.x = x + (w - cmdTrade.w) / 2;
        cmdTrade.y = yScroll + hScroll + 20;
    }

    private void m_752f2249cb(C_a97feab23d g) {
        g.m_ce36af8041(imgGender[C_22ff7b969a.me.gender], xScroll, yScroll - imgGender[C_22ff7b969a.me.gender].m_831f5eb1fe() - 10);
        C_7cc051e905.text_white.m_c444e8768f(g, C_22ff7b969a.me.name, xScroll + imgGender[C_22ff7b969a.me.gender].m_07a912561e() + 10, yScroll - 40, 0);
        g.m_d217a1c998(Color.BLACK, 0.5f);
        g.m_6391a24dcf(xScroll, yScroll, wScroll, hScroll, 8);
        g.m_ce36af8041(imgBorderCoin, xScroll, yScroll + hScroll + 7);
        g.m_ce36af8041(imgCoin, xScroll + 7, yScroll + hScroll + 7 + (imgBorderCoin.m_831f5eb1fe() - imgCoin.m_831f5eb1fe()) / 2);
        String coin = C_2851929e80.m_bd1197958c(coinTrade);
        if (coinTrade >= 1_000_000_000_000L) {
            coin = C_2851929e80.m_61731449d4(coinTrade);
        }
        C_7cc051e905.text_mini_white.m_c444e8768f(g, coin, xScroll + imgBorderCoin.m_07a912561e() - 7, yScroll + hScroll + 7 + (imgBorderCoin.m_831f5eb1fe() - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 1);
        if (!isLock) {
            cmdAddCoin.x = xScroll + imgBorderCoin.m_07a912561e() + 7;
            cmdAddCoin.y = yScroll + hScroll + 7;
            cmdAddCoin.Paint(g);
        }
        g.m_ce36af8041(xScrollInfo + wScrollInfo, yScrollInfo - imgGender[playerMenu.gender].m_831f5eb1fe() - 10, imgGender[playerMenu.gender], 2, C_e21e0cb3e3.TOP_RIGHT);
        C_7cc051e905.text_white.m_c444e8768f(g, playerMenu.name, xScrollInfo + wScrollInfo - imgGender[playerMenu.gender].m_07a912561e() - 10, yScrollInfo - 40, 1);
        g.m_d217a1c998(Color.BLACK, 0.5f);
        g.m_6391a24dcf(xScrollInfo, yScrollInfo, wScrollInfo, hScrollInfo, 8);
        g.m_ce36af8041(imgBorderCoin, xScrollInfo + wScrollInfo, yScrollInfo + hScrollInfo + 7, C_e21e0cb3e3.TOP_RIGHT);
        g.m_ce36af8041(imgCoin, xScrollInfo + wScrollInfo - imgBorderCoin.m_07a912561e() + 7, yScrollInfo + hScrollInfo + 7 + (imgBorderCoin.m_831f5eb1fe() - imgCoin.m_831f5eb1fe()) / 2);
        coin = C_2851929e80.m_bd1197958c(coinPlayerTrade);
        if (coinPlayerTrade >= 1_000_000_000_000L) {
            coin = C_2851929e80.m_61731449d4(coinPlayerTrade);
        }
        C_7cc051e905.text_mini_white.m_c444e8768f(g, coin, xScrollInfo + wScrollInfo - 7, yScroll + hScroll + 7 + (imgBorderCoin.m_831f5eb1fe() - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2, 1);
        g.m_ce36af8041(imgHintWay, x + w / 2 + 15 + (C_19d3544ad4.gameTick % 30 < 15 ? -2 : 2), y + h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
        g.m_ce36af8041(x + w / 2 - 15 + (C_19d3544ad4.gameTick % 30 < 15 ? 2 : -2), y + h / 2, imgHintWay, 2, C_e21e0cb3e3.VCENTER_HCENTER);
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (itemsTrade.Count() > 0) {
            int v_744b9a365d = 1;
            int v_482d6422e3 = 7;
            int v_d6a89aca5c = imgItemTrade.m_07a912561e();
            int v_5e5902f81e = imgItemTrade.m_831f5eb1fe();
            C_2f74640b42<C_02a89de396> items = itemsTrade;
            for (int i = 0; i < items.Count(); i++) {
                items.Get(i).w = v_d6a89aca5c;
                items.Get(i).h = v_5e5902f81e;
                items.Get(i).x = xScroll + (i - i / v_744b9a365d * v_744b9a365d) * v_d6a89aca5c;
                items.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
                items.Get(i).actionId = 55;
                items.Get(i).actionListener = this;
                items.Get(i)._object = i;
                items.Get(i).isShow = true;
                items.Get(i).anchor = C_e21e0cb3e3.TOP_LEFT;
                items.Get(i).m_752f2249cb(g);
            }
            int v_c6af7e0813 = items.Count() / v_744b9a365d + (items.Count() % v_744b9a365d == 0 ? 0 : 1);
            cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
            if (cmyLim < 0) {
                cmyLim = 0;
            }
        } else if (!isLock) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, "Bạn chưa chọn vật phẩm nào", xScroll + 15, yScroll + 15, 0);
        } else {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
        //Paint item player trade
        g.m_6b5041ff9a(xScrollInfo, yScrollInfo, wScrollInfo, hScrollInfo);
        g.m_f6cf0ddff8(0, -cmyInfo);
        if (!isPlayerLock) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, "Đối phương chưa khóa giao dịch", xScrollInfo + 15, yScrollInfo + 15, 0);
        } else {
            int v_744b9a365d = 1;
            int v_482d6422e3 = 0;
            int v_d6a89aca5c = imgItemTrade.m_07a912561e();
            int v_5e5902f81e = imgItemTrade.m_831f5eb1fe();
            C_2f74640b42<C_02a89de396> items = itemsPlayerTrade;
            for (int i = 0; i < items.Count(); i++) {
                items.Get(i).w = v_d6a89aca5c;
                items.Get(i).h = v_5e5902f81e;
                items.Get(i).x = xScrollInfo + (i - i / v_744b9a365d * v_744b9a365d) * v_d6a89aca5c;
                items.Get(i).y = yScrollInfo + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
                items.Get(i).actionId = 54;
                items.Get(i).actionListener = this;
                items.Get(i)._object = i;
                items.Get(i).isShow = true;
                items.Get(i).anchor = C_e21e0cb3e3.TOP_LEFT;
                items.Get(i).m_752f2249cb(g);
            }
            int v_c6af7e0813 = items.Count() / v_744b9a365d + (items.Count() % v_744b9a365d == 0 ? 0 : 1);
            cmyInfoLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScrollInfo;
            if (cmyInfoLim < 0) {
                cmyInfoLim = 0;
            }
        }
        g.m_6a84df0078();
        if (cmyInfoLim > 0) {
            m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 10, 1, hScrollInfo - 20, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
        }
        if (!isLock) {
            cmdTrade.isShow = true;
            cmdTrade.caption = "Khóa";
        } else {
            if (!isPlayerLock) {
                cmdTrade.isShow = false;
            } else if (!isAccept) {
                cmdTrade.isShow = true;
                cmdTrade.caption = "Đồng ý";
            } else {
                cmdTrade.isShow = false;
            }
        }
        if (cmdTrade.isShow) {
            cmdTrade.Paint(g);
        }
    }

    private void m_81604f1777() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        cmyLim = 0;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
        m_5f755c9cf7();
        if (cmdClans.Count() > 0) {
            hScroll -= cmdClans.Get(0).h + 10;
        }
    }

    private void m_ee21f5e4d9(C_a97feab23d g) {
        if (cmdClans.Count() > 0) {
            for (int i = 0; i < cmdClans.Count(); i++) {
                C_f454fbb472 v_48d5bb33c0 = cmdClans.Get(i);
                v_48d5bb33c0.x = xScroll + wScroll - v_48d5bb33c0.w - (v_48d5bb33c0.w + 10) * i;
                v_48d5bb33c0.y = yScroll + hScroll + 10;
                v_48d5bb33c0.Paint(g);
            }
        }
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);

        if (C_22ff7b969a.me.clan == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại bạn chưa có bang hội", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        int dis = C_7cc051e905.text_brown.m_831f5eb1fe();
        int num = -dis + 10;
        C_647d249717 clan = C_22ff7b969a.me.clan;
        C_7cc051e905.text_brown.m_c444e8768f(g, "Bang hội: " + clan.m_ec58aef3ed(), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Bang chủ: " + clan.members.Get(0).name, xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Khẩu hiệu: " + clan.m_f5848ae71a(), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Top: 0", xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Cấp: " + clan.m_2a096dbe70(), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Ngân sách: " + C_2851929e80.m_bd1197958c(clan.coin) + " xu", xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Kinh nghiệm: " + C_2851929e80.m_bd1197958c(clan.m_cfb40e37ff()) + "/" + C_2851929e80.m_bd1197958c(clan.m_223df53cab()), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Thành viên: " + clan.m_c3fd8ed08f().Count() + "/" + clan.m_8894219f74(), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Bang chiến: 0/0", xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Huyết chiến: 0", xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Thành lập: " + clan.m_8dc4fc1825(), xScroll + 20, yScroll + (num += dis), 0);
        C_7cc051e905.text_brown.m_c444e8768f(g, "Ghi chú: " + clan.m_9492811bef(), xScroll + 20, yScroll + (num += dis), 0);
        if (num > hScroll - dis - 8) {
            cmyLim = num - hScroll + dis + 8;
        } else {
            cmyLim = 0;
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_de966aa6e8() {
        int v_744b9a365d = 1;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        if (C_22ff7b969a.me.clan != null) {
            int v_d6a89aca5c = imgClanMember.m_07a912561e();
            int v_5e5902f81e = imgClanMember.m_831f5eb1fe();
            for (int i = 0; i < C_22ff7b969a.me.clan.members.Count(); i++) {
                C_a0e57c1897 _cmd = C_22ff7b969a.me.clan.members.Get(i);
                _cmd.w = v_d6a89aca5c;
                _cmd.h = v_5e5902f81e;
                _cmd.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
                _cmd.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
            }
            int v_c6af7e0813 = C_22ff7b969a.me.clan.members.Count() / v_744b9a365d + (C_22ff7b969a.me.clan.members.Count() % v_744b9a365d == 0 ? 0 : 1);
            cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
            if (cmyLim < 0) {
                cmyLim = 0;
            }
        } else {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_6514e2c24d(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (C_22ff7b969a.me.clan == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại bạn chưa có bang hội", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < C_22ff7b969a.me.clan.members.Count(); i++) {
            C_a0e57c1897 _cmd = C_22ff7b969a.me.clan.members.Get(i);
            _cmd._object = i;
            _cmd.Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_47a79e2990() {
        if (tabIndex == 0) {
            playerMenu = viewers[0];
        } else {
            playerMenu = viewers[1];
        }
        wScrollInfo = imgBgrInfoPlayer.m_07a912561e();
        hScrollInfo = imgBgrInfoPlayer.m_831f5eb1fe();
        xScrollInfo = x + w - wScrollInfo - 35;
        yScrollInfo = y + (h - hScrollInfo) / 2;
        xInfoPlayerBag = xScrollInfo;
        yInfoPlayerBag = yScrollInfo;
        int v_744b9a365d = 6;
        int v_c82d9877d2 = 6;
        int v_d6a89aca5c = imgBgrItem.m_07a912561e();
        int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
        int v_482d6422e3 = 7;
        int v_68b2a79ef1 = x + 35 + v_482d6422e3;
        yScroll = yScrollInfo + 17;
        for (int i = 0; i < itemsBody.length; i++) {
            itemsBody[i] = new C_3d55315b4e(this, 5, i);
            if (i < 4) {
                itemsBody[i].x = v_68b2a79ef1;
                itemsBody[i].y = yScroll + v_482d6422e3 + i * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 8) {
                itemsBody[i].x = v_68b2a79ef1 + (v_744b9a365d - 1) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (i - 4) * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 14) {
                itemsBody[i].x = v_68b2a79ef1 + (i - 8) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3);
            } else {
                itemsBody[i].x = v_68b2a79ef1 + (i - 14) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + v_482d6422e3 + (v_c82d9877d2 - 1) * (v_d6a89aca5c + v_482d6422e3);
            }
        }
        xPlayerBag = v_68b2a79ef1 + (v_482d6422e3 * v_744b9a365d + v_d6a89aca5c * v_744b9a365d) / 2;
        yPlayerBag = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3) - 10;

        cmdOutFitOther.x = xPlayerBag + 5;
        cmdOutFitOther.y = yScroll - cmdOutFitOther.h;
        cmdOutFit.x = xPlayerBag - cmdOutFit.w - 5;
        cmdOutFit.y = yScroll - cmdOutFit.h;

        cmyInfoLim = 0;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        cmyInfo = cmyInfoTo = 0;
    }

    private void m_405381bf82(C_a97feab23d g) {
        g.m_ce36af8041(imgBgrInfoPlayer, xInfoPlayerBag, yInfoPlayerBag);
        g.m_6b5041ff9a(xScrollInfo, yScrollInfo + 5, wScrollInfo, hScrollInfo - 10);
        g.m_f6cf0ddff8(0, -cmyInfo);
        int dis = C_7cc051e905.text_mini_brown.m_831f5eb1fe() + 2;
        int num = -dis + 10;
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Nhân vật: " + playerMenu.name, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Bang hội: " + (playerMenu.clan != null ? playerMenu.clan.name : "Chưa có"), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        if (playerMenu.gender == 0) {
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Earth", xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        } else if (playerMenu.gender == 1) {
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Namek", xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        } else {
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Saiyan", xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        }
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, C_19d3544ad4.levels.Get(playerMenu.level).name.replace("#", playerMenu.gender == 0 ? "Nhân" : (playerMenu.gender == 1 ? "Namek" : "Sayain")) + ": " + C_2851929e80.m_61731449d4(playerMenu.power) + " sức mạnh", xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Cấp: " + playerMenu.level + " + " + playerMenu.m_a00f6ec068() + "%", xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "HP: " + C_2851929e80.m_bd1197958c(playerMenu.hp) + "/" + C_2851929e80.m_bd1197958c(playerMenu.maxHp), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "KI: " + C_2851929e80.m_bd1197958c(playerMenu.mp) + "/" + C_2851929e80.m_bd1197958c(playerMenu.maxMp), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Sức đánh: " + C_2851929e80.m_bd1197958c(playerMenu.maxDamage), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Chí mạng: " + playerMenu.critical, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Giảm sát thương: " + playerMenu.reduceDamage, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Phản sát thương: " + playerMenu.strikeBack, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Né đòn: " + playerMenu.dodge, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút HP: " + playerMenu.bloodsucking, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút KI: " + playerMenu.manaSucking, xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Số lần đi bản doanh: " + C_2851929e80.m_bd1197958c(playerMenu.countBarrack), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Điểm năng động: " + C_2851929e80.m_bd1197958c(playerMenu.pointActivity), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hiếu chiến: " + C_2851929e80.m_bd1197958c(playerMenu.pointPk), xInfoPlayerBag + 20, yScrollInfo + (num += dis), 0);
        cmyInfoLim = num - hScrollInfo + dis;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        g.m_6a84df0078();
        if (cmyInfoLim > 0) {
            m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 20, 1, hScrollInfo - 40, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
        }
        g.m_6a84df0078();
        cmdOutFit.Paint(g, typeShowOutFit == 0);
        cmdOutFitOther.Paint(g, typeShowOutFit == 1);
        if (typeShowOutFit == 0 || typeShowOutFit == 1) {
            C_2f74640b42<C_02a89de396> items = typeShowOutFit == 0 ? playerMenu.itemsBody : playerMenu.itemsOther;
            for (int i = 0; i < itemsBody.length; i++) {
                switch (i) {
                    case 0: {
                        itemsBody[i].item = items.Get(6);
                        itemsBody[i].Paint(g, "Áo");
                        break;
                    }
                    case 1: {
                        itemsBody[i].item = items.Get(0);
                        itemsBody[i].Paint(g, "Găng tay");
                        break;
                    }
                    case 2: {
                        itemsBody[i].item = items.Get(4);
                        itemsBody[i].Paint(g, "Quần");
                        break;
                    }
                    case 3: {
                        itemsBody[i].item = items.Get(2);
                        itemsBody[i].Paint(g, "Giày");
                        break;
                    }
                    case 4: {
                        itemsBody[i].item = items.Get(7);
                        itemsBody[i].Paint(g, "Radar");
                        break;
                    }
                    case 5: {
                        itemsBody[i].item = items.Get(5);
                        itemsBody[i].Paint(g, "Dây chuyền");
                        break;
                    }
                    case 6: {
                        itemsBody[i].item = items.Get(3);
                        itemsBody[i].Paint(g, "Nhẫn");
                        break;
                    }
                    case 7: {
                        itemsBody[i].item = items.Get(1);
                        itemsBody[i].Paint(g, "Ngọc bội");
                        break;
                    }
                    case 8: {
                        itemsBody[i].item = items.Get(8);
                        itemsBody[i].Paint(g, "Cải trang");
                        break;
                    }
                    case 9: {
                        itemsBody[i].item = items.Get(10);
                        itemsBody[i].Paint(g, "Thú cưỡi");
                        break;
                    }
                    case 10: {
                        itemsBody[i].item = items.Get(9);
                        itemsBody[i].Paint(g, "Bông tai");
                        break;
                    }
                    case 11: {
                        itemsBody[i].item = items.Get(11);
                        itemsBody[i].Paint(g, "Bang hội");
                        break;
                    }
                    case 12: {
                        itemsBody[i].item = items.Get(12);
                        itemsBody[i].Paint(g, "Vòng kim hãm");
                        break;
                    }
                    case 13: {
                        itemsBody[i].item = items.Get(13);
                        itemsBody[i].Paint(g, "Chưa mở 1");
                        break;
                    }
                    case 14: {
                        itemsBody[i].item = items.Get(14);
                        itemsBody[i].Paint(g, "Chưa mở 2");
                        break;
                    }
                    case 15: {
                        itemsBody[i].item = items.Get(15);
                        itemsBody[i].Paint(g, "Chưa mở 3");
                        break;
                    }
                    case 16: {
                        itemsBody[i].item = items.Get(16);
                        itemsBody[i].Paint(g, "Chưa mở 4");
                        break;
                    }
                    case 17: {
                        itemsBody[i].item = items.Get(17);
                        itemsBody[i].Paint(g, "Chưa mở 5");
                        break;
                    }
                    case 18: {
                        itemsBody[i].item = items.Get(18);
                        itemsBody[i].Paint(g, "Chưa mở 6");
                        break;
                    }
                    case 19: {
                        itemsBody[i].item = items.Get(19);
                        itemsBody[i].Paint(g, "Chưa mở 7");
                        break;
                    }
                }

            }
        }
        g.m_ce36af8041(imgWallBag, xPlayerBag, yPlayerBag, C_e21e0cb3e3.BOTTOM_HCENTER);
        int frame = (playerMenu.frameTick % 15 >= 5) ? 1 : 0;
        if (playerMenu.body != null) {
            int icon = playerMenu.body.template.stand.Get(frame);
            if (icon != -1) {
                C_26cac87e5f.instance.m_e54fff262e(g, icon, xPlayerBag + playerMenu.body.template.dx, yPlayerBag - 25 - playerMenu.body.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
            }
        }
        if (playerMenu.head != null) {
            int icon = playerMenu.head.template.stand.Get(frame);
            if (icon != -1) {
                C_26cac87e5f.instance.m_e54fff262e(g, icon, xPlayerBag + playerMenu.head.template.dx, yPlayerBag - 25 - playerMenu.head.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
            }
        }
    }

    private void m_95ff0b943a() {
        m_dfe22d3dbf();
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < cmdSettings.Count(); i++) {
            C_6f03f50c3f _cmd = cmdSettings.Get(i);
            _cmd.w = v_d6a89aca5c;
            _cmd.h = v_5e5902f81e;
            _cmd.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            _cmd.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = cmdSettings.Count() / v_744b9a365d + (cmdSettings.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_0552d106ae(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        for (int i = 0; i < cmdSettings.Count(); i++) {
            boolean v_c424f262c4 = false;
            switch (i) {
                case 0:
                    v_c424f262c4 = C_8cd067c951.instance.isPlay;
                    break;
                case 1:
                    v_c424f262c4 = C_26cac87e5f.instance.isLowGraphic;
                    break;
                case 2:
                    v_c424f262c4 = screenManager.gameScreen.isShowSpin;
                    break;
                case 3:
                    v_c424f262c4 = screenManager.gameScreen.isHideMark;
                    break;
                case 4:
                    v_c424f262c4 = screenManager.gameScreen.isShowEffectPower;
                    break;
                case 5:
                    v_c424f262c4 = C_22ff7b969a.isPaintMedal;
                    break;
                case 6:
                    v_c424f262c4 = screenManager.gameScreen.isLockAction;
                    break;
                case 7:
                    v_c424f262c4 = screenManager.gameScreen.isAutoFindMob;
                    break;
                case 8:
                    v_c424f262c4 = screenManager.gameScreen.isSaveMapAutoPlay;
                    break;
                case 9:
                    v_c424f262c4 = screenManager.gameScreen.isAutoPick;
                    break;
                case 10:
                    v_c424f262c4 = !screenManager.gameScreen.isAttackTinhAnh;
                    break;
                case 11:
                    v_c424f262c4 = !screenManager.gameScreen.isAttackThuLinh;
                    break;
                case 12:
                    v_c424f262c4 = screenManager.gameScreen.isAutoLogin;
                    break;
            }
            cmdSettings.Get(i).Paint(g, v_c424f262c4);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_253c8b8c75() {
        m_200742ae8f();
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < cmdFlags.Count(); i++) {
            cmdFlags.Get(i).w = v_d6a89aca5c;
            cmdFlags.Get(i).h = v_5e5902f81e;
            cmdFlags.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            cmdFlags.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = cmdFlags.Count() / v_744b9a365d + (cmdFlags.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_db90e6646b(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        for (int i = 0; i < cmdFlags.Count(); i++) {
            cmdFlags.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_6e6b462096() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int num = 7;
        while (cmdChatServers.Count() > 100) {
            cmdChatServers.RemoveAt(0);
        }
        for (int i = 0; i < cmdChatServers.Count(); i++) {
            num += cmdChatServers.Get(i).h + 20;
        }
        int v_5920646abb = cmyLim;
        cmyLim = num - 20 + 7 - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        if (cmyTo == v_5920646abb) {
            cmyTo = cmyLim;
            cmy = 0;
        }
    }

    private void m_e66212be59(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdChatServers.Count() == 0) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện không có thông báo nào", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        int num = 7;
        if (cmyLim > 0) {
            for (int i = 0; i < cmdChatServers.Count(); i++) {
                C_aff364bdb4 _cmd = cmdChatServers.Get(i);
                if (C_22ff7b969a.me.id == _cmd.player.id && !_cmd.isServer) {
                    _cmd.x = xScroll + wScroll - 7 - _cmd.w;
                } else {
                    _cmd.x = xScroll + 7;
                }
                _cmd.y = yScroll + num;
                num += _cmd.h + 20;
                _cmd.Paint(g);
            }
        } else {
            for (int i = cmdChatServers.Count() - 1; i >= 0; i--) {
                C_aff364bdb4 _cmd = cmdChatServers.Get(i);
                num += _cmd.h;
                if (C_22ff7b969a.me.id == _cmd.player.id && !_cmd.isServer) {
                    _cmd.x = xScroll + wScroll - 7 - _cmd.w;
                } else {
                    _cmd.x = xScroll + 7;
                }
                _cmd.y = yScroll + hScroll - 7 - num;
                num += 20;
                _cmd.Paint(g);
            }
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 10, yScroll + 10, 1, hScroll - 20, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_291eca68cf() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < cmdPlayerMiniGames.Count(); i++) {
            C_ed61f32055 _cmd = cmdPlayerMiniGames.Get(i);
            _cmd.w = v_d6a89aca5c;
            _cmd.h = v_5e5902f81e;
            _cmd.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            _cmd.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = cmdPlayerMiniGames.Count() / v_744b9a365d + (cmdPlayerMiniGames.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_ee49ed26b0(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdPlayerMiniGames.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < cmdPlayerMiniGames.Count(); i++) {
            cmdPlayerMiniGames.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_aefc8a723b() {
        try {
            if (indexTabDisciple == 0) {
                items.Clear();
                int v_482d6422e3 = 7;
                wScrollInfo = imgBgrInfoPlayer.m_07a912561e();
                hScrollInfo = imgBgrInfoPlayer.m_831f5eb1fe();
                xScrollInfo = x + 35;

                for (int i = 0; i < cmdTabDisciples.Count(); i++) {
                    C_d029cf9a9b _cmd = cmdTabDisciples.Get(i);
                    _cmd.x = xScrollInfo + v_482d6422e3 + (_cmd.w + v_482d6422e3) * i;
                    _cmd.y = y + 38;
                }
                C_d029cf9a9b _cmdOne = cmdTabDisciples.Get(0);
                yScrollInfo = _cmdOne.y + _cmdOne.h + v_482d6422e3 + 10;
                xInfoPlayerBag = xScrollInfo;
                yInfoPlayerBag = yScrollInfo;
                int v_744b9a365d = 6;
                int v_c82d9877d2 = 6;
                int v_d6a89aca5c = imgBgrItem.m_07a912561e();
                int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
                wScroll = v_d6a89aca5c * v_744b9a365d + (v_482d6422e3 + 1) * v_744b9a365d;
                hScroll = v_5e5902f81e * v_c82d9877d2 + (v_482d6422e3 + 1) * v_c82d9877d2;
                int v_68b2a79ef1 = x + w - wScroll - 30;
                yScroll = yScrollInfo;
                xScroll = v_68b2a79ef1;

                for (int i = 0; i < itemsBody.length; i++) {
                    itemsBody[i] = new C_3d55315b4e(this, 5, i);
                    if (i < 4) {
                        itemsBody[i].x = v_68b2a79ef1;
                        itemsBody[i].y = yScroll + i * (v_d6a89aca5c + v_482d6422e3);
                    } else if (i < 8) {
                        itemsBody[i].x = v_68b2a79ef1 + (v_744b9a365d - 1) * (v_d6a89aca5c + v_482d6422e3);
                        itemsBody[i].y = yScroll + (i - 4) * (v_d6a89aca5c + v_482d6422e3);
                    } else if (i < 14) {
                        itemsBody[i].x = v_68b2a79ef1 + (i - 8) * (v_d6a89aca5c + v_482d6422e3);
                        itemsBody[i].y = yScroll + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3);
                    } else {
                        itemsBody[i].x = v_68b2a79ef1 + (i - 14) * (v_d6a89aca5c + v_482d6422e3);
                        itemsBody[i].y = yScroll + (v_c82d9877d2 - 1) * (v_d6a89aca5c + v_482d6422e3);
                    }
                }
                xPlayerBag = v_68b2a79ef1 + (v_482d6422e3 * v_744b9a365d + v_d6a89aca5c * v_744b9a365d) / 2;
                yPlayerBag = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3) - 10;
                cmdOutFitOther.x = xPlayerBag + 5;
                cmdOutFitOther.y = _cmdOne.y;
                cmdOutFit.x = xPlayerBag - cmdOutFit.w - 5;
                cmdOutFit.y = _cmdOne.y;
                cmyInfoLim = 0;
                if (cmyInfoLim < 0) {
                    cmyInfoLim = 0;
                }
                cmyInfo = cmyInfoTo = 0;
                return;
            } else if (indexTabDisciple == 1) {
                skills.Clear();
                for (int i = 0; i < C_22ff7b969a.disciple.skills.Count(); i++) {
                    C_e0060ff81a v_2b41792208 = new C_e0060ff81a();
                    v_2b41792208.actionListener = this;
                    v_2b41792208.actionId = 11;
                    v_2b41792208._object = i;
                    v_2b41792208.skill = C_22ff7b969a.disciple.skills.Get(i);
                    skills.Add(v_2b41792208);
                }
                int v_f85c61b277 = C_e0060ff81a.imgBgr.m_07a912561e();
                xScroll = x + 40;
                yScroll = y + 90;
                wScroll = w - 80;
                hScroll = v_f85c61b277 + 40;
                int dis = 10;
                int v_57578e4977 = v_f85c61b277 * skills.Count() + dis * (skills.Count() - 1) + 40;
                int v_779a443993 = xScroll + 20;
                if (v_57578e4977 < wScroll) {
                    v_779a443993 = xScroll + (wScroll - v_57578e4977) / 2;
                }
                int v_fb1f7b76dc = yScroll + hScroll / 2 + 10;
                for (int i = 0; i < skills.Count(); i++) {
                    skills.Get(i).x = v_779a443993 + skills.Get(i).w / 2 + (v_f85c61b277 + dis) * i;
                    skills.Get(i).y = v_fb1f7b76dc;
                }
                cmxLim = v_57578e4977 - wScroll;
                if (cmxLim < 0) {
                    cmxLim = 0;
                }
                cmx = cmxTo = 0;
                int v_d23fcd64dc = yScroll + hScroll + 100;
                cmdPotentials[0].x = xScroll;
                cmdPotentials[0].y = v_d23fcd64dc;
                cmdPotentials[1].x = xScroll + wScroll - cmdPotentials[1].w;
                cmdPotentials[1].y = cmdPotentials[0].y;
                cmdPotentials[2].x = xScroll;
                cmdPotentials[2].y = v_d23fcd64dc + cmdPotentials[0].h + 10;
                cmdPotentials[3].x = xScroll + wScroll - cmdPotentials[1].w;
                cmdPotentials[3].y = cmdPotentials[2].y;
                return;
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    private void m_98e0e97023(C_a97feab23d g) {
        try {
            if (C_22ff7b969a.disciple == null) {
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hiện tại chưa có đệ tử", xScroll + 15, yScroll + 15, 0);
                g.m_6a84df0078();
                return;
            }
            for (int i = 0; i < cmdTabDisciples.Count(); i++) {
                cmdTabDisciples.Get(i).Paint(g, indexTabDisciple == i);
            }
            if (indexTabDisciple == 0) {
                g.m_ce36af8041(imgBgrInfoPlayer, xInfoPlayerBag, yInfoPlayerBag);
                g.m_6b5041ff9a(xScrollInfo, yScrollInfo + 5, wScrollInfo, hScrollInfo - 10);
                g.m_f6cf0ddff8(0, -cmyInfo);
                int dis = C_7cc051e905.text_mini_brown.m_831f5eb1fe() + 2;
                int num = -dis + 10;
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Nhân vật: " + C_22ff7b969a.disciple.name, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                if (C_22ff7b969a.disciple.gender == 0) {
                    C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Earth", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                } else if (C_22ff7b969a.disciple.gender == 1) {
                    C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Namek", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                } else {
                    C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tộc: Saiyan", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                }
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, C_19d3544ad4.levels.get(C_22ff7b969a.disciple.level).name.replace("#", C_22ff7b969a.disciple.gender == 0 ? "Nhân" : (C_22ff7b969a.disciple.gender == 1 ? "Namek" : "Sayain")) + ": " + C_2851929e80.m_61731449d4(C_22ff7b969a.disciple.power) + " sức mạnh", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Cấp: " + C_22ff7b969a.disciple.level + " + " + C_22ff7b969a.disciple.m_a00f6ec068() + "%", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "HP: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.hp) + "/" + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.maxHp), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "KI: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.mp) + "/" + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.maxMp), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Sức đánh: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.maxDamage), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Chí mạng: " + C_22ff7b969a.disciple.critical, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Giảm sát thương: " + C_22ff7b969a.disciple.reduceDamage, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Phản sát thương: " + C_22ff7b969a.disciple.strikeBack, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Né đòn: " + C_22ff7b969a.disciple.dodge, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút HP: " + C_22ff7b969a.disciple.bloodsucking, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Hút KI: " + C_22ff7b969a.disciple.manaSucking, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
                cmyInfoLim = num - hScrollInfo + dis;
                if (cmyInfoLim < 0) {
                    cmyInfoLim = 0;
                }
                g.m_6a84df0078();
                if (cmyInfoLim > 0) {
                    m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 20, 1, hScrollInfo - 40, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
                }
                g.m_6a84df0078();
                g.m_d217a1c998(Color.BLACK, 0.8f);
                int v_a55d47e1b5 = wScroll - C_7cc051e905.text_brown.m_07a912561e("Thể lực:") - 10;
                int v_76fad169b8 = xScroll + wScroll - v_a55d47e1b5;
                int v_74c5f5b4c3 = yScrollInfo + hScrollInfo - C_7cc051e905.text_brown.m_831f5eb1fe() - 1;
                C_7cc051e905.text_brown.m_c444e8768f(g, "Thể lực:", xScroll, v_74c5f5b4c3, 0);
                g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_a55d47e1b5, 32, 8);
                int v_d434c3e49a = 0;
                if (C_22ff7b969a.disciple.maxStamina <= 0) {
                    C_22ff7b969a.disciple.maxStamina = 1;
                }
                if (C_22ff7b969a.disciple.stamina > 0) {
                    v_d434c3e49a = (int) (C_22ff7b969a.disciple.stamina * v_a55d47e1b5 / C_22ff7b969a.disciple.maxStamina);
                }
                g.m_d217a1c998(65280, 0.8f);
                g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_d434c3e49a, 32, 8);
                C_7cc051e905.text_white.m_c444e8768f(g, C_22ff7b969a.disciple.stamina * 100 / C_22ff7b969a.disciple.maxStamina + "%", v_76fad169b8 + v_a55d47e1b5 / 2, v_74c5f5b4c3 + 3, 2);
                g.m_6a84df0078();
                cmdOutFit.Paint(g, typeShowOutFit == 0);
                cmdOutFitOther.Paint(g, typeShowOutFit == 1);
                C_2f74640b42<C_02a89de396> items = typeShowOutFit == 0 ? C_22ff7b969a.disciple.itemsBody : C_22ff7b969a.disciple.itemsOther;
                for (int i = 0; i < itemsBody.length; i++) {
                    switch (i) {
                        case 0: {
                            itemsBody[i].item = items.Get(6);
                            itemsBody[i].Paint(g, "Áo");
                            break;
                        }
                        case 1: {
                            itemsBody[i].item = items.Get(0);
                            itemsBody[i].Paint(g, "Găng tay");
                            break;
                        }
                        case 2: {
                            itemsBody[i].item = items.Get(4);
                            itemsBody[i].Paint(g, "Quần");
                            break;
                        }
                        case 3: {
                            itemsBody[i].item = items.Get(2);
                            itemsBody[i].Paint(g, "Giày");
                            break;
                        }
                        case 4: {
                            itemsBody[i].item = items.Get(7);
                            itemsBody[i].Paint(g, "Radar");
                            break;
                        }
                        case 5: {
                            itemsBody[i].item = items.Get(5);
                            itemsBody[i].Paint(g, "Dây chuyền");
                            break;
                        }
                        case 6: {
                            itemsBody[i].item = items.Get(3);
                            itemsBody[i].Paint(g, "Nhẫn");
                            break;
                        }
                        case 7: {
                            itemsBody[i].item = items.Get(1);
                            itemsBody[i].Paint(g, "Ngọc bội");
                            break;
                        }
                        case 8: {
                            itemsBody[i].item = items.Get(8);
                            itemsBody[i].Paint(g, "Cải trang");
                            break;
                        }
                        case 9: {
                            itemsBody[i].item = items.Get(10);
                            itemsBody[i].Paint(g, "Thú cưỡi");
                            break;
                        }
                        case 10: {
                            itemsBody[i].item = items.Get(9);
                            itemsBody[i].Paint(g, "Bông tai");
                            break;
                        }
                        case 11: {
                            itemsBody[i].item = items.Get(11);
                            itemsBody[i].Paint(g, "Bang hội");
                            break;
                        }
                        case 12: {
                            itemsBody[i].item = items.Get(12);
                            itemsBody[i].Paint(g, "Vòng kìm hãm");
                            break;
                        }
                        case 13: {
                            itemsBody[i].item = items.Get(13);
                            itemsBody[i].Paint(g, "Chưa mở 1");
                            break;
                        }
                        case 14: {
                            itemsBody[i].item = items.Get(14);
                            itemsBody[i].Paint(g, "Chưa mở 2");
                            break;
                        }
                        case 15: {
                            itemsBody[i].item = items.Get(15);
                            itemsBody[i].Paint(g, "Chưa mở 3");
                            break;
                        }
                        case 16: {
                            itemsBody[i].item = items.Get(16);
                            itemsBody[i].Paint(g, "Chưa mở 4");
                            break;
                        }
                        case 17: {
                            itemsBody[i].item = items.Get(17);
                            itemsBody[i].Paint(g, "Chưa mở 5");
                            break;
                        }
                        case 18: {
                            itemsBody[i].item = items.Get(18);
                            itemsBody[i].Paint(g, "Chưa mở 6");
                            break;
                        }
                        case 19: {
                            itemsBody[i].item = items.Get(19);
                            itemsBody[i].Paint(g, "Chưa mở 7");
                            break;
                        }
                    }

                }
                g.m_ce36af8041(imgWallBag, xPlayerBag, yPlayerBag, C_e21e0cb3e3.BOTTOM_HCENTER);
                int frame = (C_19d3544ad4.gameTick % 15 >= 5) ? 1 : 0;
                if (C_22ff7b969a.disciple.body != null) {
                    int icon = C_22ff7b969a.disciple.body.template.stand.Get(frame);
                    if (icon != -1) {
                        C_26cac87e5f.instance.m_257a3bb7d8(g, icon, xPlayerBag + C_22ff7b969a.disciple.body.template.dx, yPlayerBag - 25 - C_22ff7b969a.disciple.body.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
                    }
                }
                if (C_22ff7b969a.disciple.head != null) {
                    int icon = C_22ff7b969a.disciple.head.template.stand.Get(frame);
                    if (icon != -1) {
                        C_26cac87e5f.instance.m_257a3bb7d8(g, icon, xPlayerBag + C_22ff7b969a.disciple.head.template.dx, yPlayerBag - 25 - C_22ff7b969a.disciple.head.template.dy, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
                    }
                }

                return;
            } else if (indexTabDisciple == 1) {
                g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
                g.m_f6cf0ddff8(-cmx, 0);
                for (int i = 0; i < skills.Count(); i++) {
                    skills.Get(i).Paint(g);
                }
                g.m_6a84df0078();
                g.m_ce36af8041(imgBgrSkill, xScroll, yScroll);
                C_7cc051e905.text_blue.m_c444e8768f(g, "Điểm tiềm năng: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.potential), xScroll + 20, cmdPotentials[0].y - 40, 0);
                C_7cc051e905.text_blue.m_c444e8768f(g, "Trạng thái: " + C_22ff7b969a.disciple.statusDisciple, xScroll + wScroll - 20, cmdPotentials[0].y - 40, 1);
                for (int i = 0; i < cmdPotentials.length; i++) {
                    if (i == 0) {
                        cmdPotentials[i].caption = "Sức mạnh: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.baseDamage);
                        cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.disciple.potentialUpDamage));
                    } else if (i == 1) {
                        cmdPotentials[i].caption = "Thể lực: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.baseHp);
                        cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.disciple.potentialUpHp));
                    } else if (i == 2) {
                        cmdPotentials[i].caption = "Trí lực: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.baseMp);
                        cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.disciple.potentialUpMp));
                    } else if (i == 3) {
                        cmdPotentials[i].caption = "Thân pháp: " + C_2851929e80.m_bd1197958c(C_22ff7b969a.disciple.baseConstitution);
                        cmdPotentials[i].description = upPointPotentialInfo.replace("#", C_2851929e80.m_61731449d4(C_22ff7b969a.disciple.potentialUpConstitution));
                    }
                    cmdPotentials[i].Paint(g);
                }
                return;
            }
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    private void m_77bff78859() {
        int v_744b9a365d = 1;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgBgrGift.m_07a912561e();
        int v_5e5902f81e = imgBgrGift.m_831f5eb1fe();
        for (int i = 0; i < cmdRewards.Count(); i++) {
            cmdRewards.Get(i).w = v_d6a89aca5c;
            cmdRewards.Get(i).h = v_5e5902f81e;
            cmdRewards.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            cmdRewards.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = cmdRewards.Count() / v_744b9a365d + (cmdRewards.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_2baff87747(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdRewards.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < cmdRewards.Count(); i++) {
            cmdRewards.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_9ea104245b() {
        int v_744b9a365d = 1;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgBgrGift.m_07a912561e();
        int v_5e5902f81e = imgBgrGift.m_831f5eb1fe();
        for (int i = 0; i < gifts.Count(); i++) {
            C_502580a7bb _cmd = gifts.Get(i);
            _cmd.w = v_d6a89aca5c;
            _cmd.h = v_5e5902f81e;
            _cmd.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            _cmd.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = gifts.Count() / v_744b9a365d + (gifts.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_18032eb322(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (gifts.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < gifts.Count(); i++) {
            gifts.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_2bc692c9a7() {
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        cmdPlayerInMaps.Clear();
        C_2f74640b42<C_22ff7b969a> players = C_d52334bc0e.instance.gameScreen.players;
        for (int i = 0; i < players.Count(); i++) {
            cmdPlayerInMaps.Add(new C_4a34c9410d(players.Get(i), i, this, 85, players.Get(i).id));
        }
        for (int i = 0; i < cmdPlayerInMaps.Count(); i++) {
            cmdPlayerInMaps.Get(i).w = v_d6a89aca5c;
            cmdPlayerInMaps.Get(i).h = v_5e5902f81e;
            cmdPlayerInMaps.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            cmdPlayerInMaps.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = cmdPlayerInMaps.Count() / v_744b9a365d + (cmdPlayerInMaps.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_e58ac87408(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (cmdPlayerInMaps.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Hiện không có người chơi khác", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < cmdPlayerInMaps.Count(); i++) {
            cmdPlayerInMaps.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_571930c4c7() {
        m_b19eda09f1();
        int v_744b9a365d = 2;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgItemShop.m_07a912561e();
        int v_5e5902f81e = imgItemShop.m_831f5eb1fe();
        for (int i = 0; i < cmdSettingFocus.Count(); i++) {
            C_23f2ed9546 _cmd = cmdSettingFocus.Get(i);
            _cmd.w = v_d6a89aca5c;
            _cmd.h = v_5e5902f81e;
            _cmd.x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            _cmd.y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = friends.Count() / v_744b9a365d + (friends.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_0d4ab53465(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        for (int i = 0; i < cmdSettingFocus.Count(); i++) {
            boolean v_c424f262c4 = false;
            switch (i) {
                case 0:
                    v_c424f262c4 = C_22ff7b969a.isSelectItemMap;
                    break;
                case 1:
                    v_c424f262c4 = C_22ff7b969a.isSelectNpc;
                    break;
                case 2:
                    v_c424f262c4 = C_22ff7b969a.isSelectMonster;
                    break;
                case 3:
                    v_c424f262c4 = C_22ff7b969a.isSelectPlayer;
                    break;
                case 4:
                    v_c424f262c4 = C_22ff7b969a.isSelectEnemy;
                    break;
            }
            cmdSettingFocus.Get(i).Paint(g, v_c424f262c4);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private void m_845bebab22() {
        items.Clear();
        int v_482d6422e3 = 7;
        wScrollInfo = imgBgrInfoPlayer.m_07a912561e();
        hScrollInfo = imgBgrInfoPlayer.m_831f5eb1fe();
        xScrollInfo = x + 35;
        yScrollInfo = y + (h - hScrollInfo) / 2;
        xInfoPlayerBag = xScrollInfo;
        yInfoPlayerBag = yScrollInfo;
        int v_744b9a365d = 6;
        int v_c82d9877d2 = 6;
        int v_d6a89aca5c = imgBgrItem.m_07a912561e();
        int v_5e5902f81e = imgBgrItem.m_831f5eb1fe();
        wScroll = v_d6a89aca5c * v_744b9a365d + (v_482d6422e3 + 1) * v_744b9a365d;
        hScroll = v_5e5902f81e * v_c82d9877d2 + (v_482d6422e3 + 1) * v_c82d9877d2;
        int v_68b2a79ef1 = x + w - wScroll - 30;
        yScroll = yScrollInfo;
        xScroll = v_68b2a79ef1;
        for (int i = 0; i < itemsBody.length; i++) {
            itemsBody[i] = new C_3d55315b4e(this, 5, i);
            if (i < 4) {
                itemsBody[i].x = v_68b2a79ef1;
                itemsBody[i].y = yScroll + i * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 8) {
                itemsBody[i].x = v_68b2a79ef1 + (v_744b9a365d - 1) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + (i - 4) * (v_d6a89aca5c + v_482d6422e3);
            } else if (i < 14) {
                itemsBody[i].x = v_68b2a79ef1 + (i - 8) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3);
            } else {
                itemsBody[i].x = v_68b2a79ef1 + (i - 14) * (v_d6a89aca5c + v_482d6422e3);
                itemsBody[i].y = yScroll + (v_c82d9877d2 - 1) * (v_d6a89aca5c + v_482d6422e3);
            }
        }
        xPlayerBag = v_68b2a79ef1 + (v_482d6422e3 * v_744b9a365d + v_d6a89aca5c * v_744b9a365d) / 2;
        yPlayerBag = yScroll + v_482d6422e3 + (v_c82d9877d2 - 2) * (v_d6a89aca5c + v_482d6422e3) - 10;
        cmyInfoLim = 0;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
    }

    private void m_c9794f6305(C_a97feab23d g) {
        if (petMenu == null) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "Hiện tại chưa có thú nuôi", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        g.m_ce36af8041(imgBgrInfoPlayer, xInfoPlayerBag, yInfoPlayerBag);
        g.m_6b5041ff9a(xScrollInfo, yScrollInfo + 5, wScrollInfo, hScrollInfo - 10);
        g.m_f6cf0ddff8(0, -cmyInfo);
        int dis = C_7cc051e905.text_mini_brown.m_831f5eb1fe() + 2;
        int num = -dis + 10;
        C_7cc051e905.text_menu_main.m_c444e8768f(g, petMenu.template.name, xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
        int star = 1;
        int upgrade = 0;
        for (int i = 0; i < petMenu.options.Count(); i++) {
            C_132fe1c121 v_6ac6552c65 = petMenu.options.Get(i);
            if (v_6ac6552c65.template.id == 19) {
                upgrade = v_6ac6552c65.param;
            }
            if (v_6ac6552c65.template.id == 67 || v_6ac6552c65.template.id == 68) {
                star = v_6ac6552c65.param;
            }
        }
        num += dis;
        int v_b8ea583c5d = C_5f32b80cc3.imgStarUse.m_07a912561e();
        for (int i = 0; i < star; i++) {
            g.m_ce36af8041(C_5f32b80cc3.imgStarUse, xInfoPlayerBag + 20 + (v_b8ea583c5d + 10) * i, yInfoPlayerBag + num + 10);
        }
        num += dis;
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Cấp: " + upgrade + " (" + petMenu.exp + "/" + petMenu.maxExp + ")", xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "HP: " + C_2851929e80.m_bd1197958c(petMenu.hp) + "/" + C_2851929e80.m_bd1197958c(petMenu.maxHp), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
        C_7cc051e905.text_mini_brown.m_c444e8768f(g, "Tấn công: " + C_2851929e80.m_bd1197958c(petMenu.damage), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
        for (int i = 0; i < petMenu.options.Count(); i++) {
            C_132fe1c121 v_6ac6552c65 = petMenu.options.Get(i);
            if (v_6ac6552c65.template.id == 19 || v_6ac6552c65.template.id == 67 || v_6ac6552c65.template.id == 68 || v_6ac6552c65.template.type == 6) {
                continue;
            }
            C_7cc051e905.text_mini_brown.m_c444e8768f(g, v_6ac6552c65.m_022228cef0(), xInfoPlayerBag + 20, yInfoPlayerBag + (num += dis), 0);
        }
        cmyInfoLim = num - hScrollInfo + dis;
        if (cmyInfoLim < 0) {
            cmyInfoLim = 0;
        }
        g.m_6a84df0078();
        if (cmyInfoLim > 0) {
            m_d0d8717b3f(g, xScrollInfo + wScrollInfo + 5, yScrollInfo + 20, 1, hScrollInfo - 40, cmyInfoLim + hScrollInfo, hScrollInfo, cmyInfo);
        }
        g.m_6a84df0078();
        g.m_d217a1c998(Color.BLACK, 0.8f);
        int v_a55d47e1b5 = wScroll - C_7cc051e905.text_white.m_07a912561e("Sinh lực:") - 10;
        int v_76fad169b8 = xScroll + wScroll - v_a55d47e1b5;
        int v_74c5f5b4c3 = yScrollInfo + hScrollInfo - C_7cc051e905.text_white.m_831f5eb1fe() - 1;
        C_7cc051e905.text_brown.m_c444e8768f(g, "Sinh lực:", xScroll, v_74c5f5b4c3, 0);
        g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_a55d47e1b5, 32, 8);
        int v_d434c3e49a = 0;
        if (petMenu.maxStamina <= 0) {
            petMenu.maxStamina = 1;
        }
        if (petMenu.stamina > 0) {
            v_d434c3e49a = (int) (petMenu.stamina * v_a55d47e1b5 / petMenu.maxStamina);
        }
        g.m_d217a1c998(65280, 0.8f);
        g.m_6391a24dcf(v_76fad169b8, v_74c5f5b4c3, v_d434c3e49a, 32, 8);
        C_7cc051e905.text_white.m_c444e8768f(g, petMenu.stamina * 100 / petMenu.maxStamina + "%", v_76fad169b8 + v_a55d47e1b5 / 2, v_74c5f5b4c3 + 3, 2);
        g.m_6a84df0078();
        for (int i = 0; i < itemsBody.length; i++) {
            switch (i) {
                case 0: {
                    itemsBody[i].item = petMenu.itemsBody.Get(6);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 1: {
                    itemsBody[i].item = petMenu.itemsBody.Get(0);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 2: {
                    itemsBody[i].item = petMenu.itemsBody.Get(4);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 3: {
                    itemsBody[i].item = petMenu.itemsBody.Get(2);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 4: {
                    itemsBody[i].item = petMenu.itemsBody.Get(7);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 5: {
                    itemsBody[i].item = petMenu.itemsBody.Get(5);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 6: {
                    itemsBody[i].item = petMenu.itemsBody.Get(3);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 7: {
                    itemsBody[i].item = petMenu.itemsBody.Get(1);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 8: {
                    itemsBody[i].item = petMenu.itemsBody.Get(8);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 9: {
                    itemsBody[i].item = petMenu.itemsBody.Get(10);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 10: {
                    itemsBody[i].item = petMenu.itemsBody.Get(9);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 11: {
                    itemsBody[i].item = petMenu.itemsBody.Get(11);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 12: {
                    itemsBody[i].item = petMenu.itemsBody.Get(12);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 13: {
                    itemsBody[i].item = petMenu.itemsBody.Get(13);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 14: {
                    itemsBody[i].item = petMenu.itemsBody.Get(14);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 15: {
                    itemsBody[i].item = petMenu.itemsBody.Get(15);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 16: {
                    itemsBody[i].item = petMenu.itemsBody.Get(16);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 17: {
                    itemsBody[i].item = petMenu.itemsBody.Get(17);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 18: {
                    itemsBody[i].item = petMenu.itemsBody.Get(18);
                    itemsBody[i].Paint(g, "");
                    break;
                }
                case 19: {
                    itemsBody[i].item = petMenu.itemsBody.Get(19);
                    itemsBody[i].Paint(g, "");
                    break;
                }
            }

        }
        g.m_6a84df0078();
        g.m_ce36af8041(imgWallBag, xPlayerBag, yPlayerBag, C_e21e0cb3e3.BOTTOM_HCENTER);
        petMenu.Update();
        C_26cac87e5f.instance.m_e54fff262e(g, petMenu.iconPaint, xPlayerBag + petMenu.template.dx, yPlayerBag + petMenu.template.dx - 25, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

    public void m_308c750bba() {
        int v_744b9a365d = 1;
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        int v_d6a89aca5c = imgBgrAchivement.m_07a912561e();
        int v_5e5902f81e = imgBgrAchivement.m_831f5eb1fe();
        for (int i = 0; i < intrinsics.Count(); i++) {
            intrinsics.Get(i).w = v_d6a89aca5c;
            intrinsics.Get(i).h = v_5e5902f81e;
            intrinsics.Get(i).x = xScroll + v_482d6422e3 + (i - i / v_744b9a365d * v_744b9a365d) * (v_d6a89aca5c + v_482d6422e3);
            intrinsics.Get(i).y = yScroll + v_482d6422e3 + i / v_744b9a365d * (v_5e5902f81e + v_482d6422e3);
        }
        int v_c6af7e0813 = intrinsics.Count() / v_744b9a365d + (intrinsics.Count() % v_744b9a365d == 0 ? 0 : 1);
        cmyLim = v_c6af7e0813 * v_5e5902f81e + v_482d6422e3 * (v_c6af7e0813 + 1) - hScroll;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_a3e585dcf1(C_a97feab23d g) {
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);
        if (intrinsics.Count() == 0) {
            C_7cc051e905.text_white.m_c444e8768f(g, "Danh sách trống", xScroll + 15, yScroll + 15, 0);
            g.m_6a84df0078();
            return;
        }
        for (int i = 0; i < intrinsics.Count(); i++) {
            intrinsics.Get(i).Paint(g);
        }
        g.m_6a84df0078();
        if (cmyLim > 0) {
            m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    public void m_5a91458bb1() {
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        cmyLim = 0;
        cmy = cmyTo = 0;
        cmdJoinPickMe.x = xScroll + wScroll / 2 - 10 - cmdJoinPickMe.w;
        cmdHuongDanPickMe.x = xScroll + wScroll / 2 + 10;
        cmdJoinPickMe.y = cmdHuongDanPickMe.y = yScroll + hScroll - cmdJoinPickMe.h;
    }

    private void m_e402c5a566(C_a97feab23d g) {
        g.m_6a84df0078();
        int x = xScroll + wScroll / 2;
        if (statusPickMe == 0 || statusPickMe == 1) {
            cmdHuongDanPickMe.Paint(g);
            cmdJoinPickMe.Paint(g);
            int num = yScroll - 20;
            int dis = 40;
            C_7cc051e905.text_brown.m_c444e8768f(g, "-------> Giải gần nhất <-------", x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Người chiến thắng: " + winnerNamePickMe, x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Số xu chiến thắng: " + winnerCoinPickMe, x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Số xu tham gia: " + winnerCoinJoinedPickMe, x, num += dis, 2);
            num += 5;
            C_7cc051e905.text_brown.m_c444e8768f(g, "-------> Giải hiện tại <-------", x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Tổng giải thưởng: " + C_2851929e80.m_bd1197958c(totalPickMe) + " xu", x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Số người tham gia: " + countPlayerPickMe, x, num += dis, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Bạn đã tham gia: " + C_2851929e80.m_bd1197958c(coinJoinPickMe) + " xu", x, num += dis, 2);
            if (totalPickMe == 0 || coinJoinPickMe == 0) {
                C_7cc051e905.text_brown.m_c444e8768f(g, "Tỉ lệ thắng: 0%", x, num += dis, 2);
            } else {
                C_7cc051e905.text_brown.m_c444e8768f(g, "Tỉ lệ thắng: " + ((double) coinJoinPickMe * 100 / (double) totalPickMe) + "%", x, num += dis, 2);
            }
            if (statusPickMe == 0) {
                long time = endTimePickMe - C_2851929e80.m_2f44611abc();
                if (time > 0) {
                    C_7cc051e905.text_brown.m_c444e8768f(g, "Thời gian: " + Math.max(time / 1000, 0) + " giây", x, num += dis, 2);
                } else if (C_19d3544ad4.gameTick % 14 > 7) {
                    C_7cc051e905.text_yellow.m_c444e8768f(g, "Đang chuẩn bị quay thưởng, vui lòng chờ trong giây lát", x, num += dis, 2);
                }
            } else if (C_19d3544ad4.gameTick % 14 > 7) {
                C_7cc051e905.text_yellow.m_c444e8768f(g, "Đang chuẩn bị quay thưởng, vui lòng chờ trong giây lát", x, num += dis, 2);
            }
        } else if (statusPickMe == 2) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "-------> Quay thưởng <-------", x, yScroll + 20, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Kết quả:", xScroll + wScroll / 2 - 200, yScroll + hScroll / 2, 1);
            g.m_d217a1c998(0, 0.4f);
            g.m_6391a24dcf(xScroll + wScroll / 2 - 180, yScroll + hScroll / 2 - 10, 360, 40);
            g.m_6b5041ff9a(xScroll + wScroll / 2 - 180, yScroll + hScroll / 2 - 100, 360, 200);
            for (int i = 0; i < 10; i++) {
                int num = indexPickMe + i;
                int v_d93f5453cc = yScroll + hScroll / 2 + 100 + 40 * num + cmyPickMe;
                if (v_d93f5453cc < yScroll + hScroll / 2 - 140 && i == 0) {
                    indexPickMe++;
                }
                num %= randomsPickMe.Count();
                String text = randomsPickMe.Get(num);
                if (text.startsWith("kq:")) {
                    C_7cc051e905.text_brown.m_c444e8768f(g, text.replace("kq:", ""), x, v_d93f5453cc, 2);
                    if (Math.abs(v_d93f5453cc - (yScroll + hScroll / 2)) <= speedPickMe + 5) {
                        statusPickMe = 3;
                    }
                } else {
                    C_7cc051e905.text_brown.m_c444e8768f(g, text, x, v_d93f5453cc, 2);
                }
            }
            speedPickMe = m_cdf1a92741(endTimePickMe);
            cmyPickMe -= speedPickMe;
            if (resultPickMe != "") {
                boolean v_3bfb88e4cb = false;
                for (String text : randomsPickMe) {
                    if (text.startsWith("kq:")) {
                        v_3bfb88e4cb = true;
                        break;
                    }
                }
                if (!v_3bfb88e4cb) {
                    randomsPickMe.Insert(((indexPickMe + 1) % randomsPickMe.Count() + 1) % randomsPickMe.Count(), "kq:" + resultPickMe);
                }
            }
        } else if (statusPickMe == 3) {
            C_7cc051e905.text_brown.m_c444e8768f(g, "-------> Quay thưởng <-------", x, yScroll + 20, 2);
            C_7cc051e905.text_brown.m_c444e8768f(g, "Kết quả:", xScroll + wScroll / 2 - 200, yScroll + hScroll / 2, 1);
            g.m_d217a1c998(0, 0.4f);
            g.m_6391a24dcf(xScroll + wScroll / 2 - 180, yScroll + hScroll / 2 - 10, 360, 40);
            g.m_6b5041ff9a(xScroll + wScroll / 2 - 180, yScroll + hScroll / 2 - 100, 360, 200);
            if (C_19d3544ad4.gameTick % 14 > 7) {
                C_7cc051e905.text_yellow.m_c444e8768f(g, resultPickMe, xScroll + wScroll / 2, yScroll + hScroll / 2, 2);
            }
        }

        g.m_6a84df0078();
    }

    public int m_cdf1a92741(long endTime) {
        if (resultPickMe != "") {
            return 3;
        }
        long v_4a5210229e = C_2851929e80.m_2f44611abc();
        long time = endTime - v_4a5210229e;
        if (time <= 2000) {
            return 3;
        }
        return (int) Math.min((Math.abs(time) - 1500) / 500, 36);
    }

    public void m_c13b272940() {
        int v_482d6422e3 = 7;
        xScroll = x + 35;
        wScroll = w - 70;
        yScroll = y + 35;
        hScroll = h - 70;
        items.Clear();
        for (int i = 0; i < 9; i++) {
            items.Add(new C_3d55315b4e(this, 98, i));
        }
        int v_dced60b34d = xScroll + (wScroll - 3 * items.Get(0).w - 2 * v_482d6422e3) / 2;
        int v_68e0d96265 = yScroll + 70;
        for (int i = 0; i < items.Count(); i++) {
            items.Get(i).x = v_dced60b34d + (i % 3) * (items.Get(0).w + v_482d6422e3);
            items.Get(i).y = v_68e0d96265 + (i / 3) * (items.Get(0).h + v_482d6422e3);
        }
        cmdLucky.x = xScroll + wScroll / 2 - cmdLucky.w / 2;
        cmdLucky.y = yScroll + hScroll - 20 - cmdLucky.h;
        cmyLim = 0;
        if (cmyLim < 0) {
            cmyLim = 0;
        }
        cmy = cmyTo = 0;
    }

    private void m_477a6ec2e2(C_a97feab23d g) {
        g.m_6a84df0078();
        for (int i = 0; i < items.Count(); i++) {
            if (i < itemsLucky.Count()) {
                items.Get(i).item = itemsLucky.Get(i);
            } else {
                items.Get(i).item = null;
            }
            items.Get(i).Paint(g);
            if (i >= itemsLucky.Count()) {
                g.m_ce36af8041(C_13d6061729.imgQuesion, items.Get(i).x + items.Get(i).w / 2, items.Get(i).y + items.Get(i).h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
            }
            if (indexLucky == i) {
                g.m_d217a1c998(Color.WHITE);
                g.m_a4c9c8359f(items.Get(i).x - 1, items.Get(i).y - 1, items.Get(i).w + 2, items.Get(i).h + 2);
            }
        }
        C_7cc051e905.text_brown.m_c444e8768f(g, "Phí mỗi lượt: " + requireLucky, xScroll + 150, cmdLucky.y - 80, 0);
        cmdLucky.caption = itemsLucky.Count() == 0 ? "Chọn" : "Đặt lại";
        cmdLucky.Paint(g);
        g.m_6a84df0078();
    }

    private C_6dfb2aae24 findTabPanel() {
        C_6dfb2aae24 v_9e03b759c2 = null;
        for (C_6dfb2aae24 item : tabs) {
            if (item != null && item.type == 3) {
                v_9e03b759c2 = item;
                break;
            }
        }
        return v_9e03b759c2;
    }

    public C_429b671d1b findCmdPMsg(int id) {
        C_429b671d1b v_ad30f2fa15 = null;
        for (C_429b671d1b item : cmdChatPlayers) {
            if (item != null && item.player.id == id) {
                v_ad30f2fa15 = item;
                break;
            }
        }
        return v_ad30f2fa15;
    }
}