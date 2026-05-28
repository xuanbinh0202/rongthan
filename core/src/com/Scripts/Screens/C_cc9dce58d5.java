package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Actions.C_fe57871858;
import com.Scripts.Commands.*;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Dialogs.C_b5511762f1;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Effects.C_e27ef2caa5;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.ItemMaps.C_0104442951;
import com.Scripts.Entites.Monsters.*;
import com.Scripts.Entites.Npcs.C_13d6061729;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.Frames.C_9f822788a5;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.Games.C_048c0862f0;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.InputCustoms.C_1ea83e5603;
import com.Scripts.InputCustoms.C_261fd587a8;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Models.*;
import com.Scripts.Networks.C_a540a610b4;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Networks.C_b83c948979;
import com.Scripts.Skills.C_846732284d;
import com.Scripts.Skills.C_01cc0c9484;
import com.Scripts.Tasks.C_777a6df75a;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;

public class C_cc9dce58d5 extends C_dba850d58b implements C_fe57871858, C_e925b2220a
{
    public boolean isShowEffectPower = true;

    public boolean isSaveMapAutoPlay;

    public int cmx; // start X pixel

    public int cmy; // start Y pixel

    public int cmxTo; // start X pixel

    public int cmyTo; // start Y pixel

    public int cmdx;

    public int cmdy;

    public int cmvx;

    public int cmvy;

    public C_2f74640b42<C_d91bd453f1> monsters;

    public C_2f74640b42<C_22ff7b969a> players;

    public C_2f74640b42<C_13d6061729> npcs;

    public C_2f74640b42<C_0104442951> itemMaps;

    public C_2f74640b42<C_f5ff327e35> flyTexts;

    public C_2f74640b42<C_df178e1a02> spaceships;

    public C_2f74640b42<C_92db69fc0e> effects = new C_2f74640b42<>();

    public C_1ea83e5603 chatTxtField;

    public C_261fd587a8 C_261fd587a8;

    public static C_05bd58bbbc imgSelect;

    public C_a99e28ac79 cmdDie;

    public boolean isPaintSkill;

    private C_05bd58bbbc imgBar;

    private C_05bd58bbbc imgBarHp;
    private C_05bd58bbbc imgBarFocus;
    private C_05bd58bbbc imgBarFocusName;

    private C_05bd58bbbc imgBarMp;

    public int tMenuDelay;

    public C_a99e28ac79 cmdChat;

    public C_a99e28ac79 cmdMenu;

    // public Command cmdGift;

    public C_40a8b50606 cmdAuto;

    public C_a99e28ac79 cmdChangeFocus;

    public C_a99e28ac79 cmdChangeSkill;

    public C_a648415c34 cmdBean;

    public C_a99e28ac79 cmdAttack;

    public C_a99e28ac79 cmdSpecialSkill;

    public C_a99e28ac79 cmdQues;

    public C_a99e28ac79 cmdArea;

    public C_a99e28ac79 cmdCapsule;

    public C_a99e28ac79 cmdBag;

    // public Command cmdClan;

    public C_a99e28ac79 cmdMess;

    // public Command cmdOption;

    public C_a99e28ac79 cmdLogout;

    // public Command cmdTask;

    public C_048c0862f0 gamePad;

    // public Command cmdMarket;

    // public Command cmdTop;

    // public Command cmdLucky;

    public static C_05bd58bbbc[] imgGender;

    public static C_05bd58bbbc[] imgClassMini;

    public int lockTick;

    public static String[] strFlags = new String[] { "Tắt", "Đồ sát", "Cờ Đỏ", "Cờ Xanh", "Cờ Vàng", "Cờ Lục" };

    public static int hpPoint;

    public static long lastTimeUsePean;

    public int auto;

    public boolean isAutoPlay;

    public boolean isCanAutoPlay;

    public long lastTimeFire;

    public C_7b6e259ead textGlobal;

    public boolean isUseFreez;

    public int dem;

    public long hp;

    public long mp;

    public C_2f74640b42<C_02a89de396> itemSpins = new C_2f74640b42<>();

    public boolean isPaintItemSpin;

    public int xPaintItemSpin;

    public int yPaintItemSpin;

    public int wPaintItemSpin;

    public int hPaintItemSpin;

    public int cmxPaintItemSpin;

    public int cmxToPaintItemSpin;

    public long lastTimeDelaySpin;

    public boolean isAutoFindMob;

    public boolean isLockAction;

    public boolean isHideMark;

    public long timeSolo;

    public long timeEndSolo;

    public long TimeRemaining;

    public long TimeEndRemaining;

    public boolean isAutoPick;

    public C_e0060ff81a[] keySkills;

    public static C_05bd58bbbc imgLineSkill;

    private C_05bd58bbbc imgTeamBoder;

    private int xTeam;

    private int yTeam;

    private C_05bd58bbbc imgBgrTask;

    private C_05bd58bbbc imgDoubleArrow;

    private C_05bd58bbbc imgDoubleArrowMini;

    private C_05bd58bbbc imgHeadMonster;

    private C_05bd58bbbc[] imgGenderTeam;

    private C_05bd58bbbc imgHpParty;

    private C_05bd58bbbc imgHpPartyBgr;

    public static C_05bd58bbbc imgLight;

    public int lastPointerReleasedX;

    public int lastPointerReleasedY;

    public long lastTimePointerReleased;

    public static String[] flyTextString;

    public static int[] flyTextX;

    public static int[] flyTextY;

    public static int[] flyTextYTo;

    public static int[] flyTextDx;

    public static int[] flyTextDy;

    public static int[] flyTextState;

    public static C_7cc051e905[] flyTextColor;

    public static int[] flyTime;

    private boolean isShowTaskOrther;
    private boolean isAutoTaskRoute;
    private boolean isAutoTaskMoveToNpc;
    private int autoTaskNextMapId = -1;
    private int autoTaskTargetMapId = -1;
    private int autoTaskNpcId = -1;
    private long lastTimeAutoTaskRequest;
    private long blockAutoChangeMap;
    public boolean isAttackTinhAnh;

    public boolean isAttackThuLinh;

    public boolean isShowSpin = true;

    public static boolean isShowPaintTeam;

    public static int xTeamPaint;

    public static int yTeamPaint;

    public static int xTeamPaintShow;

    public static int yTeamPaintShow;

    public static int xMinTeamPaint;

    public static int yMinTeamPaint;

    public static int xMaxTeamPaint;

    public static int yMaxTeamPaint;

    public static int dirTeamPaint;

    public static C_2f74640b42<C_6e4d9eb1a4> ballDragons;

    public byte combineSuccess = -1;

    public int idNPC;

    public int xS;

    public int yS;

    private int rS;

    private int angleS;

    private int angleO;

    private int iAngleS;

    private int iDotS;

    private int speed;

    private int[] xArgS;

    private int[] yArgS;

    private int[] xDotS;

    private int[] yDotS;

    private int time;

    private int typeCombine;

    private int countUpdate;

    private int countR;

    private int countWait;

    private boolean isSpeedCombine;

    private boolean isCompleteEffCombine = true;

    public boolean isPaintCombine;

    public boolean isDoneCombine = true;

    public boolean isShowDragon;

    public int indexShowDragon;

    public long lastTimeIndexShowDragon;

    public C_2f74640b42<Integer> iconsDragon = new C_2f74640b42<>();

    public C_2f74640b42<Integer> dragonballs = new C_2f74640b42<>();

    public int mapDragon = -1;

    public int areaDragon = -1;

    private int xChatVip;

    private boolean startChat;

    private int currChatWidth;

    public static C_2f74640b42<String> chatvips = new C_2f74640b42<>();

    public boolean isAutoLogin;

    public static C_2f74640b42<C_ad1b886588> messageTimes = new C_2f74640b42<C_ad1b886588>();

    private boolean isMenuOpen = false;
    private int menuAnim = 0;
    private int menuSpeed = 30;
    private int indexChangeSkill = 0;

    private void m_ab259b8294()
    {
        if (C_22ff7b969a.me.task == null || isShowTaskOrther)
        {
            return;
        }

        C_2f74640b42<C_24715ca426> v_12b407495e = new C_2f74640b42<>();
        v_12b407495e.Add(new C_24715ca426("Xem chi tiết", this, 55, null));
        v_12b407495e.Add(new C_24715ca426("Đi tới", this, 56, null));
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e, "NHIỆM VỤ CHÍNH", 0);
    }

    private int m_baca63229b(int v_109bda8646)
    {
        try
        {
            if (C_22ff7b969a.me == null || C_22ff7b969a.me.task == null)
            {
                return -1;
            }

            C_777a6df75a v_36402be50b = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index);
            if (v_36402be50b == null || v_36402be50b.mapId != v_109bda8646)
            {
                return -1;
            }
            return v_36402be50b.npcId;
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            return -1;
        }
    }
    private boolean m_7b0605c800()
    {
        try
        {
            if (C_22ff7b969a.me == null || C_22ff7b969a.me.task == null)
            {
                return false;
            }

            C_777a6df75a v_36402be50b = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index);
            if (v_36402be50b == null)
            {
                return false;
            }

            return v_36402be50b.type == C_777a6df75a.TYPE_OPEN_NPC;
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
            return false;
        }
    }
    private void m_2641a89078()
    {
        isAutoTaskRoute = false;
        isAutoTaskMoveToNpc = false;
        autoTaskNextMapId = -1;
        autoTaskTargetMapId = -1;
        autoTaskNpcId = -1;
    }
    private void m_a54ca46f53()
    {
        if (C_22ff7b969a.me == null)
        {
            return;
        }

        C_22ff7b969a.me.currentMovePoint = null;
        C_22ff7b969a.me.vx = 0;
        C_22ff7b969a.me.vy = 0;

        C_22ff7b969a.isMoveLeft = false;
        C_22ff7b969a.isMoveRight = false;
        C_22ff7b969a.isMoveUp = false;
        C_22ff7b969a.isMoveDown = false;

        if (C_22ff7b969a.me.m_4b0f954f58())
        {
            C_22ff7b969a.me.m_477a571782(C_36d1d728bc.STAND);
        }
        else
        {
            C_22ff7b969a.me.m_477a571782(C_36d1d728bc.FALL);
        }

        blockAutoChangeMap = C_2851929e80.m_2f44611abc() + 1200L;
        C_a7c56f31b9.instance.m_c52e6e996a();
    }

    public boolean m_70517c9a7f()
    {
        return C_2851929e80.m_2f44611abc() < blockAutoChangeMap;
    }
    public void m_88b9d62ff2(int v_5f276ee1be, int v_109bda8646)
    {
        isAutoTaskRoute = true;
        isAutoTaskMoveToNpc = false;
        autoTaskNextMapId = v_5f276ee1be;
        autoTaskTargetMapId = v_109bda8646;
        autoTaskNpcId = m_baca63229b(v_109bda8646);
        lastTimeAutoTaskRequest = C_2851929e80.m_2f44611abc();
        C_b5511762f1.addInfo("Đang tự di chuyển đến map nhiệm vụ...", C_b5511762f1.TYPE_TASK);
    }

    public void m_a8f1028eaf()
    {
        isAutoTaskRoute = false;
        autoTaskNextMapId = -1;
    }

    private boolean m_4f2acae599()
    {
        if (C_22ff7b969a.me == null || autoTaskTargetMapId == -1 || autoTaskNpcId == -1 || Map.mapId != autoTaskTargetMapId)
        {
            return false;
        }

        C_13d6061729 v_c233a787a9 = m_1a27d2bd2b(autoTaskNpcId);
        if (v_c233a787a9 == null)
        {
            return false;
        }

        isAutoTaskMoveToNpc = true;
        C_22ff7b969a.me.npcFocus = null;
        C_22ff7b969a.me.monsterFocus = null;
        C_22ff7b969a.me.playerFocus = null;
        C_22ff7b969a.me.itemFocus = null;
        C_b5511762f1.addInfo("Đang chạy tới NPC nhiệm vụ...", C_b5511762f1.TYPE_TASK);
        return true;
    }

    public void m_279eeb6529(int v_109bda8646)
    {
        autoTaskTargetMapId = v_109bda8646;
        if (autoTaskNpcId == -1)
        {
            autoTaskNpcId = m_baca63229b(v_109bda8646);
        }
        m_ca3ce287f8();
    }

    public void m_ca3ce287f8()
    {
        if (autoTaskTargetMapId == -1)
        {
            return;
        }

        if (Map.mapId == autoTaskTargetMapId)
        {
            m_a8f1028eaf();
            m_a54ca46f53();

            if (m_7b0605c800())
            {
                if (!m_4f2acae599())
                {
                    m_2641a89078();
                    C_b5511762f1.addInfo("Đã đến map nhiệm vụ", C_b5511762f1.TYPE_TASK);
                }
            }
            else
            {
                m_2641a89078();
                C_b5511762f1.addInfo("Đã đến map nhiệm vụ", C_b5511762f1.TYPE_TASK);
            }
            return;
        }

        if (!isAutoTaskRoute)
        {
            return;
        }

        if (C_2851929e80.m_2f44611abc() - lastTimeAutoTaskRequest < 500)
        {
            return;
        }

        lastTimeAutoTaskRequest = C_2851929e80.m_2f44611abc();
        C_a7c56f31b9.instance.m_700ef48d4f();
    }

    private void m_5f531a211c()
    {
        if (!isAutoTaskMoveToNpc || C_22ff7b969a.me == null)
        {
            return;
        }

        if (C_22ff7b969a.isLoadingMap || C_22ff7b969a.isChangingMap || C_22ff7b969a.isLockKey)
        {
            return;
        }

        if (Map.mapId != autoTaskTargetMapId)
        {
            isAutoTaskMoveToNpc = false;
            return;
        }

        C_13d6061729 v_c233a787a9 = m_1a27d2bd2b(autoTaskNpcId);
        if (v_c233a787a9 == null)
        {
            m_2641a89078();
            C_b5511762f1.addInfo("Không tìm thấy NPC nhiệm vụ", 0);
            return;
        }

        C_22ff7b969a.me.npcFocus = null;
        C_22ff7b969a.me.monsterFocus = null;
        C_22ff7b969a.me.playerFocus = null;
        C_22ff7b969a.me.itemFocus = null;

        int v_ebd4ee72ee = v_c233a787a9.x + (C_22ff7b969a.me.x <= v_c233a787a9.x ? -60 : 60);

        if (v_ebd4ee72ee < 20)
        {
            v_ebd4ee72ee = 20;
        }
        else if (v_ebd4ee72ee > Map.width - 20)
        {
            v_ebd4ee72ee = Map.width - 20;
        }

        int v_9c602c27e6 = v_ebd4ee72ee;
        int dx = v_ebd4ee72ee - C_22ff7b969a.me.x;
        if (Math.abs(dx) > 120)
        {
            v_9c602c27e6 = C_22ff7b969a.me.x + (dx > 0 ? 120 : -120);
        }

        if (v_9c602c27e6 < 20)
        {
            v_9c602c27e6 = 20;
        }
        else if (v_9c602c27e6 > Map.width - 20)
        {
            v_9c602c27e6 = Map.width - 20;
        }

        int v_d28447da29 = Map.m_aed33b1e46(v_9c602c27e6);
        C_22ff7b969a.me.m_266d74f177(v_9c602c27e6, v_d28447da29);

        if (Math.abs(C_22ff7b969a.me.x - v_c233a787a9.x) <= 80)
        {
            isAutoTaskMoveToNpc = false;
            autoTaskTargetMapId = -1;
            autoTaskNpcId = -1;
            C_22ff7b969a.me.currentMovePoint = null;
            C_b5511762f1.addInfo("Đã tới chỗ NPC nhiệm vụ", C_b5511762f1.TYPE_TASK);
        }
    }

    private void m_85f148123d()
    {
        m_5f531a211c();
        if (isAutoTaskMoveToNpc)
        {
            return;
        }

        if (!isAutoTaskRoute)
        {
            return;
        }

        if (C_22ff7b969a.isLoadingMap || C_22ff7b969a.isChangingMap || C_22ff7b969a.isLockKey || C_22ff7b969a.me == null)
        {
            return;
        }

        if (Map.mapId == autoTaskTargetMapId)
        {
            m_a8f1028eaf();
            m_a54ca46f53();

            if (m_7b0605c800())
            {
                if (!m_4f2acae599())
                {
                    m_2641a89078();
                    C_b5511762f1.addInfo("Đã đến map nhiệm vụ", C_b5511762f1.TYPE_TASK);
                }
            }
            else
            {
                m_2641a89078();
                C_b5511762f1.addInfo("Đã đến map nhiệm vụ", C_b5511762f1.TYPE_TASK);
            }
            return;
        }

        C_fe7687c151 v_6bbc2f86c8 = null;
        for (int i = 0; i < Map.waypoints.Count(); i++)
        {
            C_fe7687c151 wp = Map.waypoints.Get(i);
            if (wp.goMap == autoTaskNextMapId)
            {
                v_6bbc2f86c8 = wp;
                break;
            }
        }

        if (v_6bbc2f86c8 == null)
        {
            if (C_2851929e80.m_2f44611abc() - lastTimeAutoTaskRequest > 1000)
            {
                lastTimeAutoTaskRequest = C_2851929e80.m_2f44611abc();
                C_a7c56f31b9.instance.m_700ef48d4f();
            }
            return;
        }

        C_fe7687c151 v_bd410cd760 = C_22ff7b969a.me.m_94bd7a0998();
        if (v_bd410cd760 != null && v_bd410cd760.goMap == autoTaskNextMapId)
        {
            C_a7c56f31b9.instance.m_c52e6e996a();
            C_a7c56f31b9.instance.m_b29fef798d();
            C_22ff7b969a.isLockKey = true;
            C_22ff7b969a.isChangingMap = true;
            C_9ea9b939e7.m_9e9ddb7e71();
            return;
        }

        int v_b9102b6421 = (v_6bbc2f86c8.minX + v_6bbc2f86c8.maxX) / 2;
        int v_4c1d1e5591 = v_b9102b6421;

        int dx = v_4c1d1e5591 - C_22ff7b969a.me.x;
        if (Math.abs(dx) > 120)
        {
            v_4c1d1e5591 = C_22ff7b969a.me.x + (dx > 0 ? 120 : -120);
        }

        if (v_6bbc2f86c8.type == 0 || v_6bbc2f86c8.type == 1)
        {
            v_4c1d1e5591 = Math.max(5, Math.min(Map.width - 5, v_4c1d1e5591));
        }
        else
        {
            v_4c1d1e5591 = Math.max(50, Math.min(Map.width - 50, v_4c1d1e5591));
        }

        int v_ca5afa7741 = Map.m_aed33b1e46(v_4c1d1e5591);
        C_22ff7b969a.me.m_266d74f177(v_4c1d1e5591, v_ca5afa7741);

        if (v_6bbc2f86c8.type != 2)
        {
            int v_e73d125f09 = Map.m_aed33b1e46(v_b9102b6421);
            if (Math.abs(C_22ff7b969a.me.x - v_b9102b6421) <= 18 && Math.abs(C_22ff7b969a.me.y - v_e73d125f09) <= 40)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
                C_a7c56f31b9.instance.m_b29fef798d();
                C_22ff7b969a.isLockKey = true;
                C_22ff7b969a.isChangingMap = true;
                C_9ea9b939e7.m_9e9ddb7e71();
                return;
            }
        }
        else
        {
            if (Math.abs(C_22ff7b969a.me.x - v_b9102b6421) < 20 && Math.abs(C_22ff7b969a.me.y - Map.m_aed33b1e46(v_b9102b6421)) < 30)
            {
                C_a7c56f31b9.instance.m_b29fef798d();
                C_22ff7b969a.isLockKey = true;
                C_22ff7b969a.isChangingMap = true;
                C_9ea9b939e7.m_9e9ddb7e71();
            }
        }
    }
        public C_cc9dce58d5(C_d52334bc0e screenManager)
    {
        super(screenManager);
        cmdDie = new C_a99e28ac79(C_f59fe6739a.DIES[0], this, 1, null);
        cmdDie.isShow = false;
        cmdDie.y = C_19d3544ad4.h - cmdDie.h - 10;
        cmdDie.x = C_19d3544ad4.w / 2 - cmdDie.w / 2;
        cmdChat = new C_a99e28ac79("MainImages/GameScrs/img_chat", "MainImages/GameScrs/img_chat_focus", "MainImages/GameScrs/img_chat_click", this, 18, null);
        cmdMenu = new C_a99e28ac79("MainImages/GameScrs/img_menu", "MainImages/GameScrs/img_menu_focus", "MainImages/GameScrs/img_menu_click", this, 19, null);
        cmdArea = new C_a99e28ac79("MainImages/GameScrs/img_area", "MainImages/GameScrs/img_area_focus", "MainImages/GameScrs/img_area_click", this, 38, null);
        // cmdGift = new Command("MainImages/GameScrs/img_gift", "MainImages/GameScrs/img_gift_focus", "MainImages/GameScrs/img_gift_click", this, 39, null);
        cmdAuto = new C_40a8b50606(this, 42, null);
        cmdCapsule = new C_a99e28ac79("MainImages/GameScrs/img_capsule", "MainImages/GameScrs/img_capsule_focus", "MainImages/GameScrs/img_capsule_click", this, 41, null);
        cmdBag = new C_a99e28ac79("MainImages/GameScrs/img_bag", "MainImages/GameScrs/img_bag_focus", "MainImages/GameScrs/img_bag_click", this, 44, null);
        // cmdClan = new Command("MainImages/GameScrs/img_clan", "MainImages/GameScrs/img_clan_focus", "MainImages/GameScrs/img_clan_click", this, 45, null);
        cmdMess = new C_a99e28ac79("MainImages/GameScrs/img_mess", "MainImages/GameScrs/img_mess_focus", "MainImages/GameScrs/img_mess_click", this, 46, null);
        // cmdOption = new CmdChangeFocus("MainImages/GameScrs/img_option", "MainImages/GameScrs/img_option_focus", "MainImages/GameScrs/img_option_click", this, 47, null);
        cmdLogout = new C_bfd9e2171f("MainImages/GameScrs/img_logout", "MainImages/GameScrs/img_logout_focus", "MainImages/GameScrs/img_logout_click", this, 48, -1);
        // cmdTask = new CmdChangeFocus("MainImages/GameScrs/img_task", "MainImages/GameScrs/img_task_focus", "MainImages/GameScrs/img_task_click", this, 49, -1);
        cmdChangeFocus = new C_bfd9e2171f("MainImages/GameScrs/3NutGocAuto2", "MainImages/GameScrs/3NutGocAuto2", "MainImages/GameScrs/3NutGocAuto2", this, 20, null);
        cmdBean = new C_a648415c34(this, 21, null);
        cmdChangeSkill = new C_a99e28ac79("MainImages/GameScrs/3NutGocAuto3", "MainImages/GameScrs/3NutGocAuto3", "MainImages/GameScrs/3NutGocAuto3", this, 54, null);
        cmdAttack = new C_a99e28ac79("MainImages/GameScrs/1_1", "MainImages/GameScrs/2_1", "MainImages/GameScrs/2_1_Off", this, 23, null);
        // cmdLucky = new Command("MainImages/GameScrs/img_lucky", "MainImages/GameScrs/img_lucky_focus", "MainImages/GameScrs/img_lucky_click", this, 51, null);
        // cmdMarket = new Command("MainImages/GameScrs/img_market", "MainImages/GameScrs/img_market_focus", "MainImages/GameScrs/img_market_click", this, 52, null);
        // cmdTop = new Command("MainImages/GameScrs/img_top", "MainImages/GameScrs/img_top_focus", "MainImages/GameScrs/img_top_click", this, 53, null);
        cmdQues = new C_a99e28ac79("MainImages/GameScrs/img_menu_player", "MainImages/GameScrs/img_menu_player_focus", "MainImages/GameScrs/img_menu_player_click", this, 24, null);
        cmdQues.isShow = false;
        cmdQues.anchor = C_e21e0cb3e3.VCENTER_HCENTER;
        cmdQues.isFollowWithCamera = true;
        imgTeamBoder = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_team_boder");
        imgBgrTask = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_bgr_task");
        imgDoubleArrow = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_double_arrow");
        imgDoubleArrowMini = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_double_arrow_mini");
        imgHeadMonster = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_head_monster");
        imgHpParty = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_hp_party");
        imgHpPartyBgr = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_hp_party_bgr");
        imgLight = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_light");
        imgBarFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/KhungHpTarget");
        imgBarFocusName = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/FillHpTarget");
        gamePad = new C_048c0862f0();
        textGlobal = new C_7b6e259ead();
        keySkills = new C_e0060ff81a[11];
        for (int i = 0; i < keySkills.length; i++)
        {
            keySkills[i] = new C_e0060ff81a();
            keySkills[i].actionListener = this;
            keySkills[i].actionId = 37;
            keySkills[i]._object = i;
            //keySkills[i]
        }
        imgGenderTeam = new C_05bd58bbbc[4];
        for (int i = 0; i < imgGenderTeam.length; i++)
        {
            imgGenderTeam[i] = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_gender_" + i);
        }
        imgBar = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/KhungMyInfo");
        imgBarHp = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/HpBar");
        imgBarMp = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/ManaBar");
        flyTextX = new int[10];
        flyTextY = new int[10];
        flyTextDx = new int[10];
        flyTextDy = new int[10];
        flyTextState = new int[10];
        flyTextString = new String[10];
        flyTextYTo = new int[10];
        flyTime = new int[10];
        flyTextColor = new C_7cc051e905[10];
        for (int i = 0; i < flyTextState.length; i++)
        {
            flyTextState[i] = -1;
        }
        m_93dc64ef00();
        xTeamPaintShow = xTeamPaint = xMaxTeamPaint;
        yTeamPaintShow = yTeamPaint = yMaxTeamPaint;
        monsters = new C_2f74640b42<C_d91bd453f1>();
        players = new C_2f74640b42<C_22ff7b969a>();
        npcs = new C_2f74640b42<C_13d6061729>();
        itemMaps = new C_2f74640b42<C_0104442951>();
        spaceships = new C_2f74640b42<C_df178e1a02>();
        chatTxtField = new C_1ea83e5603();
        chatTxtField.name = "Chat";
        chatTxtField.parentScreen = this;
        chatTxtField.textField.name = "nhập nội dung chat";
        imgLineSkill = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_line_skill");
        flyTexts = new C_2f74640b42<C_f5ff327e35>();
        isPaintSkill = true;
        isShowEffectPower = !(C_e4b8f6ee35.m_242dfece3e("isShowEffectPower") == 0);
    }

        static 
    {
        imgGender = new C_05bd58bbbc[4];
        for (int i = 0; i < imgGender.length; i++)
        {
            imgGender[i] = C_19d3544ad4.m_641c80751b("img_gender_" + i);
        }
        imgSelect = C_19d3544ad4.m_641c80751b("imgFocus.png");
    }

    public void m_93dc64ef00()
    {
        cmdAttack.x = C_19d3544ad4.w - cmdAttack.w - 50;
        cmdAttack.y = C_19d3544ad4.h - cmdAttack.h - 50;
            /*cmdChat.x = GameCanvas.w - cmdChat.w - 20;
            cmdChat.y = 20;
            cmdArea.x = cmdChat.x - cmdArea.w - 10;
            cmdArea.y = cmdChat.y;
            *//* cmdMenu.x = cmdArea.x - cmdMenu.w - 10;
             cmdMenu.y = cmdChat.y;*//*
            cmdGift.x = cmdArea.x - cmdGift.w - 10;
            cmdGift.y = cmdChat.y;
            cmdClan.x = cmdGift.x - cmdClan.w - 10;
            cmdClan.y = cmdChat.y;
            cmdAuto.x = cmdBean.x - 5 - cmdAuto.w;
            cmdAuto.y = cmdBean.y + cmdBean.h - cmdAuto.h;
            cmdBag.x = cmdOption.x - cmdBag.w - 10;
            cmdBag.y = cmdLogout.y;*/

        // cmdGift.x = GameCanvas.w - cmdChat.w - 20;
        // cmdGift.y = 20;
        cmdArea.x = C_19d3544ad4.w - cmdChat.w - 20;
        cmdArea.y = 20;
        // cmdClan.x = cmdArea.x - cmdClan.w - 10;
        // cmdClan.y = cmdArea.y;
        // cmdTask.x = cmdClan.x - cmdTask.w - 10;
        // cmdTask.y = cmdArea.y;
        // cmdMarket.x = cmdTask.x - cmdBag.w - 10;
        // cmdMarket.y = cmdArea.y;
        cmdBag.x = cmdArea.x - cmdBag.w - 10;
        cmdBag.y = cmdArea.y;
        cmdLogout.x = cmdArea.x;
        cmdLogout.y = cmdArea.y + cmdArea.h + 10;

        // cmdOption.x = cmdLogout.x - cmdOption.w - 10;
        // cmdOption.y = cmdLogout.y;

        // cmdLucky.x = cmdLogout.x - cmdLucky.w - 10;
        // cmdLucky.y = cmdLogout.y;

        cmdMess.x = cmdLogout.x - cmdMess.w - 10;
        cmdMess.y = cmdLogout.y;
        cmdChat.x = cmdMess.x - cmdChat.w - 10;
        cmdChat.y = cmdLogout.y;
        cmdAuto.x = C_19d3544ad4.w - cmdAuto.w;
        cmdAuto.y = C_19d3544ad4.h - cmdAuto.h;
        // cmdTop.x = cmdChat.x - cmdTop.w - 10;
        // cmdTop.y = cmdLucky.y;

        cmdMenu.x = cmdBag.x - cmdMenu.w - 10;
        cmdMenu.y = cmdArea.y;


        int dis = 10;
        int v_073a44e733 = C_e0060ff81a.imgBgr.w;

            /*  keySkills[1].x = cmdAttack.x - dis - wSkill;
              keySkills[1].y = GameCanvas.h - wSkill - dis;

              keySkills[2].x = keySkills[1].x - 10;
              keySkills[2].y = keySkills[1].y - wSkill - dis + 5;

              keySkills[3].x = keySkills[2].x + dis + 18;
              keySkills[3].y = keySkills[2].y - wSkill - dis + 7;

              keySkills[4].x = keySkills[5].x - wSkill - dis - 1;
              keySkills[4].y = keySkills[5].y - 2;

              keySkills[5].x = GameCanvas.w - wSkill - dis - 4;
              keySkills[5].y = cmdAttack.y - dis - wSkill - 3;*/

            /*for (int i = 1; i < keySkills.Length; i++)
            {
                double goc = (15.0 + 15.0 * (i - 1)) * Math.PI / 180.0;
                keySkills[i].x = (int)((double)Screen.width - 300.0 * Math.cos(goc));
                keySkills[i].y = (int)((double)Screen.height - 300.0 * Math.sin(goc));
                Debug.Log(i + " " + keySkills[i].x + " " + keySkills[i].y);
            }*/
        int v_d4aba4ae3f = C_19d3544ad4.w - 90 - 20;
        int v_8da1ce4163 = C_19d3544ad4.h - 90 - 20;
        int v_964ce1acff = 138;
        double v_cef14e36b9 = 35.0;
        keySkills[1].y = C_19d3544ad4.h - 78;
        keySkills[1].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 - 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[1].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 - 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[2].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 - v_cef14e36b9) * Math.PI / 180.0));
        keySkills[2].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 - v_cef14e36b9) * Math.PI / 180.0));
        keySkills[3].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos(45.0 * Math.PI / 180.0));
        keySkills[3].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin(45.0 * Math.PI / 180.0));
        keySkills[4].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 + v_cef14e36b9) * Math.PI / 180.0));
        keySkills[4].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 + v_cef14e36b9) * Math.PI / 180.0));
        keySkills[5].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 + 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[5].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 + 2 * v_cef14e36b9) * Math.PI / 180.0));

        // distance += 100;
        // goc = 20;
        keySkills[6].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 - 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[6].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 - 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[7].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 - v_cef14e36b9) * Math.PI / 180.0));
        keySkills[7].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 - v_cef14e36b9) * Math.PI / 180.0));
        keySkills[8].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos(45.0 * Math.PI / 180.0));
        keySkills[8].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin(45.0 * Math.PI / 180.0));
        keySkills[9].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 + v_cef14e36b9) * Math.PI / 180.0));
        keySkills[9].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 + v_cef14e36b9) * Math.PI / 180.0));
        keySkills[10].x = v_d4aba4ae3f - (int)(v_964ce1acff * Math.cos((45.0 + 2 * v_cef14e36b9) * Math.PI / 180.0));
        keySkills[10].y = v_8da1ce4163 - (int)(v_964ce1acff * Math.sin((45.0 + 2 * v_cef14e36b9) * Math.PI / 180.0));

        cmdCapsule.x = C_19d3544ad4.w - dis - cmdCapsule.w;
        cmdCapsule.y = keySkills[5].y - keySkills[5].h / 2 - 15 - cmdCapsule.h + 5;

        cmdChangeFocus.x = cmdAuto.x - cmdChangeFocus.w + 25;
        cmdChangeFocus.y = C_19d3544ad4.h - cmdChangeFocus.h;

        cmdChangeSkill.x = C_19d3544ad4.w - cmdChangeSkill.w;
        cmdChangeSkill.y = cmdAuto.y - cmdChangeSkill.h + 12;

        int v_63d1b62ee4 = 32;
        int v_c5d01ef18d = 180;
        int v_56d6c607dc = 8;
        int v_a4b2eb8908 = 20;

        xTeam = v_63d1b62ee4;
        yTeam = v_c5d01ef18d + imgBgrTask.m_831f5eb1fe() + v_56d6c607dc;

        cmdBean.x = keySkills[1].x - keySkills[1].w / 2 - cmdBean.w - 7;
        cmdBean.y = keySkills[1].y + keySkills[1].h / 2 - cmdBean.h;

        xMaxTeamPaint = xTeam;
        yMaxTeamPaint = yTeam;

        xMinTeamPaint = v_a4b2eb8908 - imgTeamBoder.m_07a912561e();
        yMinTeamPaint = yTeam;
    }

    void updateMenuAnim()
    {
        if (isMenuOpen && menuAnim < 100)
        {

        }
        if (!isMenuOpen && menuAnim > 0)
        {
            menuAnim -= menuSpeed;
            if (menuAnim < 0) menuAnim = 0;
        }

        int v_3a443e1980 = menuAnim * 20 / 100;

        cmdArea.x = C_19d3544ad4.w - cmdChat.w - (menuAnim * 20 / 100);
        cmdArea.isShow = isMenuOpen;
        // cmdArea.x = cmdGift.x - cmdArea.w  - (menuAnim * 10 / 100);
        // cmdArea.isShow = isMenuOpen;
        // cmdClan.x = cmdArea.x - cmdClan.w  - (menuAnim * 10 / 100);
        // cmdClan.isShow = isMenuOpen;
        // cmdTask.x = cmdClan.x - cmdTask.w  - (menuAnim * 10 / 100);
        // cmdTask.isShow = isMenuOpen;
        // cmdMarket.x = cmdTask.x - cmdBag.w  - (menuAnim * 10 / 100);
        // cmdMarket.isShow = isMenuOpen;
        cmdBag.x = cmdArea.x - cmdBag.w - (menuAnim * 10 / 100);
        cmdBag.isShow = isMenuOpen;
        cmdLogout.x = cmdArea.x;
        cmdLogout.isShow = isMenuOpen;
        // cmdOption.x = cmdLogout.x - cmdOption.w  - (menuAnim * 10 / 100);
        // cmdOption.isShow = isMenuOpen;
        // cmdLucky.x = cmdLogout.x - cmdLucky.w  - (menuAnim * 10 / 100);
        // cmdLucky.isShow = isMenuOpen;
        cmdMess.x = cmdLogout.x - cmdMess.w - (menuAnim * 10 / 100);
        cmdMess.isShow = isMenuOpen;
        cmdChat.x = cmdMess.x - cmdChat.w - (menuAnim * 10 / 100);
        cmdChat.isShow = isMenuOpen;
        // cmdTop.x = cmdChat.x - cmdTop.w  - (menuAnim * 10 / 100);
        // cmdTop.isShow = isMenuOpen;
        if (isMenuOpen)
        {
            cmdMenu.x = cmdBag.x - cmdMenu.w - (menuAnim * 10 / 100);
        }
        else
        {
            cmdMenu.x = C_19d3544ad4.w - cmdChat.w - (menuAnim == 0 ? 20 : (menuAnim * 20 / 100));
        }
    }

    @Override
    public void Paint(C_a97feab23d g)
    {
        try {
             C_19d3544ad4.m_42443574b2(g);
        if (C_22ff7b969a.me.isBlind || isUseFreez)
        {
            dem++;
            if ((dem < 30 && dem >= 0 && C_19d3544ad4.gameTick % 4 == 0) || (dem >= 30 && dem <= 50 && C_19d3544ad4.gameTick % 3 == 0) || dem > 50)
            {
                g.m_d217a1c998(16777215);
                g.m_6391a24dcf(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
                if (dem <= 50)
                {
                    return;
                }
                if (isUseFreez)
                {
                    isUseFreez = false;
                    dem = 0;
                }
                g.m_f6cf0ddff8(-cmx, -cmy);
                C_22ff7b969a.me.Paint(g);
                for (C_f5ff327e35 v_1cc4a5433e : flyTexts)
                {
                    v_1cc4a5433e.Paint(g);
                }
                g.m_6a84df0078();

                m_a9908c86cd(g);
                m_87a6af7d62(g);
                m_83291d3641(g);
                paintHintWay(g);
                textGlobal.Paint(g);
                return;
            }
        }

        Map.paint(g);
        // Paint shadow


        g.m_f6cf0ddff8(-cmx, -cmy);
        for (C_fe7687c151 v_6bbc2f86c8 : Map.waypoints)
        {
            v_6bbc2f86c8.paint(g);
        }
        for (int i = 0; i < monsters.Count(); i++)
        {
            monsters.Get(i).m_68c5357817(g);
        }
        for (C_13d6061729 v_c233a787a9 : npcs)
        {
            if (v_c233a787a9.m_f7cb118140())
            {
                g.m_ce36af8041(Map.bong, v_c233a787a9.x, v_c233a787a9.y - 3, 3);
            }
        }
        C_224785491b.paintBackAll(g);
        for (C_22ff7b969a player : players)
        {
            player.m_68c5357817(g);
        }
        C_22ff7b969a.me.m_68c5357817(g);
        for (C_df178e1a02 spaceship : spaceships)
        {
            spaceship.m_7b550ffacc(g);
        }
        for (C_13d6061729 v_c233a787a9 : npcs)
        {
            v_c233a787a9.Paint(g);
        }
        for (C_d91bd453f1 v_cbe4580185 : monsters)
        {
            if (v_cbe4580185 instanceof C_e0315be8d1)
            {
                continue;
            }
            if (v_cbe4580185.status == C_e7c316101f.MOVE)
            {
                v_cbe4580185.Paint(g);
            }
        }
        if (isShowDragon && Map.mapId == mapDragon && Map.areaId == areaDragon)
        {
            long v_eea32ca69b = C_2851929e80.m_2f44611abc();
            if (v_eea32ca69b - lastTimeIndexShowDragon > 100)
            {
                lastTimeIndexShowDragon = v_eea32ca69b;
                indexShowDragon++;
                if (indexShowDragon >= iconsDragon.Count())
                {
                    indexShowDragon = 0;
                }
            }
            C_26cac87e5f.instance.m_e54fff262e(g, iconsDragon.Get(indexShowDragon), xS, Map.m_aed33b1e46(xS) + 50, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
        }
        for (C_df178e1a02 spaceship : spaceships)
        {
            spaceship.Paint(g);
        }
        for (C_22ff7b969a player : players)
        {
            if (player.status != C_36d1d728bc.ACTION)
            {
                player.Paint(g);
            }
        }
        if (C_22ff7b969a.me.status != C_36d1d728bc.ACTION)
        {
            C_22ff7b969a.me.Paint(g);
        }
        for (C_d91bd453f1 v_cbe4580185 : monsters)
        {
            if (v_cbe4580185 instanceof C_e0315be8d1 && v_cbe4580185.status == C_e7c316101f.MOVE)
            {
                v_cbe4580185.Paint(g);
            }
        }
        for (C_22ff7b969a player : players)
        {
            player.chatInfo.Paint(g, player.x, player.y - player.h - 40, player.dir);
        }
        C_22ff7b969a.me.chatInfo.Paint(g, C_22ff7b969a.me.x, C_22ff7b969a.me.y - C_22ff7b969a.me.h - 40, C_22ff7b969a.me.dir);

        // end Paint object body

        // Paint attack
        for (C_d91bd453f1 v_cbe4580185 : monsters)
        {
            if (v_cbe4580185.status != C_e7c316101f.MOVE)
            {
                v_cbe4580185.Paint(g);
            }
        }
        for (C_22ff7b969a player : players)
        {
            if (player.status == C_36d1d728bc.ACTION)
            {
                player.Paint(g);
            }
        }
        if (C_22ff7b969a.me.status == C_36d1d728bc.ACTION)
        {
            C_22ff7b969a.me.Paint(g);
        }
        for (C_0104442951 v_4107b75d84 : itemMaps)
        {
            v_4107b75d84.Paint(g);
        }

        // end Paint attack

        // Paint dart
        for (int i = 0; i < C_49b01cab97.instance.darts.Count(); i++)
        {
            C_49b01cab97.instance.darts.Get(i).Paint(g);
        }
        for (C_22ff7b969a player : players)
        {
            if (player.dart != null)
            {
                player.dart.Paint(g);
            }
        }
        if (C_22ff7b969a.me.dart != null)
        {
            C_22ff7b969a.me.dart.Paint(g);
        }
        // end Paint dart
        C_224785491b.paintFrontAll(g);
        for (C_f5ff327e35 v_1cc4a5433e : flyTexts)
        {
            v_1cc4a5433e.Paint(g);
        }
        paintFlyText(g);
        g.m_6a84df0078();
        // MyFont.text_white.DrawString(g, Player.me.x + " - " + Player.me.y, GameCanvas.w / 2, 30, 2);
        if (C_22ff7b969a.me.isFusion)
        {
            C_22ff7b969a.me.tFusion++;
            if (C_19d3544ad4.gameTick % 3 == 0)
            {
                g.m_d217a1c998(16777215);
                g.m_6391a24dcf(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
            }
            if (C_22ff7b969a.me.tFusion >= 50)
            {
                C_22ff7b969a.me.m_ece65cf6f2();
            }
        }
        for (C_22ff7b969a player : players)
        {
            if (player.isFusion && player.m_f7cb118140())
            {
                player.tFusion++;
                if (C_19d3544ad4.gameTick % 3 == 0)
                {
                    g.m_d217a1c998(16777215);
                    g.m_6391a24dcf(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
                }
                if (player.tFusion >= 50)
                {
                    player.m_ece65cf6f2();
                }
            }
        }
        m_a9908c86cd(g);
        if (isPaintSkill)
        {
            gamePad.paint(g);
        }
        m_87a6af7d62(g);
        m_d53785aef0(g);
        if (chatTxtField.isShow)
        {
            chatTxtField.Paint(g);
        }
        if (cmdDie.isShow)
        {
            cmdDie.Paint(g);
        }
        m_d57269bb2f(g);
        int v_72992f8454 = 180;
        if (timeSolo > 0)
        {
            timeSolo =timeEndSolo - C_2851929e80.m_2f44611abc();
            C_7cc051e905.text_yellow.m_c444e8768f(g, "Thời gian thi đấu: " + m_cd8eda0c87(timeSolo), 32, v_72992f8454 -= 30, 0, C_7cc051e905.text_grey);
        }
        if (TimeRemaining > 0)
        {
            TimeRemaining = TimeEndRemaining - C_2851929e80.m_2f44611abc();
            C_7cc051e905.text_yellow.m_c444e8768f(g, "Thời gian còn lại: " + m_cd8eda0c87(TimeRemaining), 32, v_72992f8454 -= 30, 0, C_7cc051e905.text_grey);
        }
        m_83291d3641(g);
        paintHintWay(g);
        textGlobal.Paint(g);
        m_0e1b6c367b(g);
        m_48c09d8711(g);
        m_8c246e78d2(g);
        } catch (Exception e) {
            C_c1ab3d310e.m_0a0c2016d4(e);
        }
    }

    private void m_d53785aef0(C_a97feab23d g)
    {
        int num = 0;
        int h = cmdBean.y + cmdBean.h;
        for (C_92db69fc0e v_09642ed4da : C_22ff7b969a.me.effects)
        {
            if (v_09642ed4da instanceof C_e27ef2caa5)
            {
                C_e27ef2caa5 v_cb178e83e3 = (C_e27ef2caa5)v_09642ed4da;
                if (v_cb178e83e3.template.iconId != -1)
                {
                    int v_cbad8a254f = num / 7;
                    v_cb178e83e3.m_5d7b90f479(g, cmdBean.x - 7 - (v_cb178e83e3.w + 7) * num + v_cbad8a254f * (v_cb178e83e3.w + 7) * 7, h - (v_cb178e83e3.h + 7) * v_cbad8a254f);
                    num++;
                }
            }
        }
    }

    private void m_d57269bb2f(C_a97feab23d g) {
        if (C_22ff7b969a.me.task == null) {
            return;
        }
        g.m_ce36af8041(imgBgrTask, 32, 180);
        g.m_ce36af8041(imgDoubleArrow, 60, 190);
        if (isShowTaskOrther) {
            if (C_22ff7b969a.me.taskDaily == null) {
                isShowTaskOrther = false;
                return;
            }
            C_7cc051e905.text_yellow.m_c444e8768f(g, "NHIỆM VỤ HÀNG NGÀY:", 115, 185, 0, C_7cc051e905.text_grey);
            String[] v_e1314fead7 = C_7cc051e905.text_mini_white.m_4ac840b2ce(C_22ff7b969a.me.taskDaily.m_bc7f09dc08(), imgBgrTask.m_07a912561e() - 90);
            for (int i = 0; i < v_e1314fead7.length; i++) {
                C_7cc051e905.text_mini_white.m_c444e8768f(g, v_e1314fead7[i].trim(), 115, 210 + 18 * i, 0, C_7cc051e905.text_mini_grey);
            }
            return;
        }
        C_7cc051e905.text_yellow.m_c444e8768f(g, "NHIỆM VỤ CHÍNH:", 115, 185, 0, C_7cc051e905.text_grey);
        String text = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index).name;
        if (C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index).param > 0) {
            text += " [" + C_22ff7b969a.me.task.param + "/" + C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index).param + "]";
        }
        String[] vs = C_7cc051e905.text_mini_white.m_4ac840b2ce(text, imgBgrTask.m_07a912561e() - 90);
        for (int i = 0; i < vs.length; i++) {
            C_7cc051e905.text_mini_white.m_c444e8768f(g, vs[i].trim(), 115, 210 + 18 * i, 0, C_7cc051e905.text_mini_grey);
        }
    }

    public String m_cd8eda0c87(long v_0701cc841c)
    {
        if (v_0701cc841c > 3600)
        {
            return (v_0701cc841c / 3600) + " giờ";
        }
        else if (v_0701cc841c > 60)
        {
            return (v_0701cc841c / 60) + " phút";
        }
        return v_0701cc841c + " giây";
    }

    private void m_83291d3641(C_a97feab23d g)
    {
        if (C_22ff7b969a.me == null || C_22ff7b969a.me.team == null) {
            return;
        }

        g.m_ce36af8041(imgTeamBoder, xTeamPaintShow, yTeamPaintShow);

        if (xTeamPaintShow == xMinTeamPaint && dirTeamPaint == 0) {
            dirTeamPaint = 2;
        }
        if (xTeamPaintShow == xMaxTeamPaint && dirTeamPaint == 2) {
            dirTeamPaint = 0;
        }

        int v_7f58afdc68 = xTeamPaintShow + imgTeamBoder.m_07a912561e() - imgDoubleArrowMini.m_07a912561e() - 4;
        int v_e6a6933f1c = yTeamPaintShow + (imgTeamBoder.m_831f5eb1fe() - imgDoubleArrowMini.m_831f5eb1fe()) / 2;

        if (dirTeamPaint == 0) {
            g.m_ce36af8041(v_7f58afdc68, v_e6a6933f1c, imgDoubleArrowMini, 2, 0);
        } else {
            g.m_ce36af8041(imgDoubleArrowMini, v_7f58afdc68, v_e6a6933f1c);
        }

        int x = xTeamPaintShow;
        int y = yTeamPaintShow;
        int w = imgTeamBoder.m_07a912561e();
        int v_51309fbac7 = imgHpPartyBgr.m_07a912561e();
        int v_15220f3b06 = imgHpPartyBgr.m_831f5eb1fe();

        for (int i = 0; i < C_22ff7b969a.me.team.members.Count(); i++) {
            int v_6d032c1b11 = y + 20 + 30 * i;
            C_8e13f130e8 v_6a05b04f94 = C_22ff7b969a.me.team.members.Get(i);

            g.m_ce36af8041(imgGenderTeam[v_6a05b04f94.player.gender], x + 15, v_6d032c1b11, 0);
            g.m_ce36af8041(imgHpPartyBgr, x + w - v_51309fbac7 - 15, v_6d032c1b11 + 1);

            C_22ff7b969a p = m_149eb8d0f9(v_6a05b04f94.player.id);
            C_7cc051e905 font = C_7cc051e905.text_mini_yellow;

            if (p == null && v_6a05b04f94.player.id == C_22ff7b969a.me.id) {
                p = C_22ff7b969a.me;
            }

            if (p != null) {
                try {
                    int v_f2956cf840 = (int) (p.hpShow * v_51309fbac7 / Math.max(1, p.maxHp));
                    if (v_f2956cf840 < 0) v_f2956cf840 = 0;
                    if (v_f2956cf840 > v_51309fbac7) v_f2956cf840 = v_51309fbac7;
                    g.drawRegion(imgHpParty, 0, 0, v_f2956cf840, v_15220f3b06, 0,
                            x + w - v_51309fbac7 - 15, v_6d032c1b11 + 1, 0);
                } catch (Exception e) {
                }
            } else {
                font = C_7cc051e905.text_mini_grey;
                g.m_ce36af8041(imgHpParty, x + w - v_51309fbac7 - 15, v_6d032c1b11 + 1);
            }

            C_7cc051e905.text_yellow.m_c444e8768f(g, "lv" + C_22ff7b969a.m_2a096dbe70(v_6a05b04f94.player.power), x + 50, v_6d032c1b11, 0);
            font.m_c444e8768f(g, v_6a05b04f94.player.name, x + w - v_51309fbac7 + 5, v_6d032c1b11 + 1, 0);
        }
    }

    public void paintHintWay(C_a97feab23d g)
    {
        if (C_22ff7b969a.me.task == null)
        {
            return;
        }
        try
        {
            C_777a6df75a v_36402be50b = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index);
            if (v_36402be50b.npcId != -1)
            {
                C_13d6061729 v_c233a787a9 = m_1a27d2bd2b(v_36402be50b.npcId);
                if (v_c233a787a9 != null && !v_c233a787a9.m_f7cb118140())
                {
                    if (v_c233a787a9.x < C_22ff7b969a.me.x)
                    {
                        C_26cac87e5f.instance.m_e54fff262e(g, 283, C_19d3544ad4.gameTick % 30 < 15 ? 5 : 8, C_19d3544ad4.h / 2, 2, C_e21e0cb3e3.BOTTOM_LEFT);
                    }
                    else if (v_c233a787a9.x > C_22ff7b969a.me.x)
                    {
                        C_26cac87e5f.instance.m_e54fff262e(g, 283, C_19d3544ad4.w - (C_19d3544ad4.gameTick % 30 < 15 ? 5 : 8), C_19d3544ad4.h / 2, 0, C_e21e0cb3e3.BOTTOM_RIGHT);
                    }
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_da61d1b646(C_a97feab23d g)
    {
        if (startChat)
        {
            return;
        }
        int v_cbad8a254f = (int)((C_22ff7b969a.me.power - C_19d3544ad4.levels.Get(C_22ff7b969a.me.level).power) * C_19d3544ad4.w / (C_19d3544ad4.levels.Get(C_22ff7b969a.me.level + 1).power - C_19d3544ad4.levels.Get(C_22ff7b969a.me.level).power));
        g.m_d217a1c998(6191872);
        g.m_6391a24dcf(0, C_19d3544ad4.h - 7, C_19d3544ad4.w, 7);
        g.m_d217a1c998(6350080);
        g.m_6391a24dcf(0, C_19d3544ad4.h - 5, v_cbad8a254f, 5);
        g.m_d217a1c998(7020544);
        g.m_6391a24dcf(0, C_19d3544ad4.h - 7, C_19d3544ad4.w, 1);
        g.m_6391a24dcf(0, C_19d3544ad4.h - 1, C_19d3544ad4.w, 1);
        for (int i = 0; i < 10; i++)
        {
            g.m_6391a24dcf(i * C_19d3544ad4.w / 10 - 1, C_19d3544ad4.h - 7, 1, 7);
        }
    }

    private void m_87a6af7d62(C_a97feab23d g)
    {
        g.m_ce36af8041(imgBar, -10, -50);
        if (C_22ff7b969a.me.level > 0)
        {
            C_7cc051e905.text_green_2.m_c444e8768f(g, "Level: " + C_22ff7b969a.me.level + " + " + C_22ff7b969a.me.m_a00f6ec068(), 130, 0, 0);
        }
        if (C_22ff7b969a.me.head != null && C_22ff7b969a.me.head.template.hpBar != -1)
        {
            C_26cac87e5f.instance.m_e54fff262e(g, C_22ff7b969a.me.head.template.hpBar, 73, 80);
        }
        try
        {
            if (hp > 0 && C_22ff7b969a.me.maxHp > 0)
            {
                int v_4b0795b6a2 = (int)(hp * imgBarHp.m_07a912561e() / C_22ff7b969a.me.maxHp);
                g.drawRegion(imgBarHp, 0, 0, v_4b0795b6a2, imgBarHp.m_831f5eb1fe(), 0, 122, 30, C_e21e0cb3e3.TOP_LEFT);
            }
        }
        catch(Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, C_2851929e80.m_bd1197958c(C_22ff7b969a.me.hp), 170, 37, 0, C_7cc051e905.text_grey);
        //g.DrawImage(imgHp, 157, 27, StaticObj.TOP_LEFT);
        try
        {
            if (mp > 0 && C_22ff7b969a.me.maxMp > 0)
            {
                int v_2574b80e7e = (int)(mp * imgBarMp.m_07a912561e() / C_22ff7b969a.me.maxMp);
                g.drawRegion(imgBarMp, 0, 0, v_2574b80e7e, imgBarMp.m_831f5eb1fe(), 0, 122, 85, C_e21e0cb3e3.TOP_LEFT);
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, C_2851929e80.m_bd1197958c(C_22ff7b969a.me.mp), 170, 92, 0, C_7cc051e905.text_grey);
        //g.DrawImage(imgMp, 120, 65, StaticObj.TOP_LEFT);
        if (C_22ff7b969a.me.monsterFocus != null)
        {
            m_5e3fa608d9(g, C_22ff7b969a.me.monsterFocus, 500, 0);
        }
        else if (C_22ff7b969a.me.playerFocus != null)
        {
            m_5e3fa608d9(g, C_22ff7b969a.me.playerFocus, 500, 0);
        }
        int num = 260;
        for (int i = 0; i < messageTimes.Count(); i++)
        {
            messageTimes.Get(i).Paint(g, 32, num);
            num += 30;
        }
    }

    private void m_5e3fa608d9(C_a97feab23d g, C_aa912bb9b3 entity, int x, int y)
    {
        g.m_ce36af8041(imgBarFocus, x, y);
        if (entity instanceof C_d91bd453f1)
        {
            g.m_ce36af8041(imgHeadMonster, x + 37, y + 35);
        }
            else if (entity instanceof C_22ff7b969a)
        {
            C_22ff7b969a player = (C_22ff7b969a)entity;
            if (player.head != null && player.head.template.hpBar != -1)
            {
                C_26cac87e5f.instance.m_e54fff262e(g, player.head.template.hpBar, x + 80, y + 80);
            }
        }
        try
        {
            int v_70cfb01767 = (int)(entity.hpShow * imgBarFocusName.m_07a912561e() / entity.maxHp);
            if (v_70cfb01767 > 0)
            {
                g.drawRegion(imgBarFocusName, 0, 0, v_70cfb01767, imgBarFocusName.m_831f5eb1fe(), 0, x + 127, y + 83, C_e21e0cb3e3.TOP_LEFT);
            }
        }
        catch(Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        C_7cc051e905.text_white.m_c444e8768f(g, C_2851929e80.m_bd1197958c(entity.hp), x + 170, y + 90, 0, C_7cc051e905.text_grey);
        String name = C_2851929e80.Empty;
        if (entity instanceof C_d91bd453f1)
        {
            C_d91bd453f1 monster = (C_d91bd453f1)entity;
            name = monster.template.name + (monster.level > 0 ? (" (lv" + monster.level + ")") : "");
        }
            else if (entity instanceof C_22ff7b969a)
        {

            C_22ff7b969a player = (C_22ff7b969a)entity;
            name = player.name + " (lv" + player.level + ")";
        }
        if (!name.isEmpty())
        {
            // g.DrawImage(imgBarFocusName, x + 99, y + 73, StaticObj.TOP_LEFT);
            C_7cc051e905.text_white.m_c444e8768f(g, name, x + 170, y + 37, 0, C_7cc051e905.text_fly_white);
        }
    }

    public void m_a9908c86cd(C_a97feab23d g)
    {
        if (chatTxtField.isShow || C_19d3544ad4.menu.isShow || C_19d3544ad4.clientInput.isShow || C_19d3544ad4.menuBar.isShow || screenManager.panel.isShow)
        {
            return;
        }
        g.m_f6cf0ddff8(-cmx, -cmy);
        if (cmdQues.isShow)
        {
            cmdQues.Paint(g);
        }
        g.m_6a84df0078();
        if (cmdBean.isShow)
        {
            cmdBean.Paint(g);
        }
        if (cmdChat.isShow)
        {
            cmdChat.Paint(g);
        }
        // if (cmdMarket.isShow)
        // {
        //     cmdMarket.Paint(g);
        // }
        // if (cmdTop.isShow)
        // {
        //     cmdTop.Paint(g);
        // }
        if (cmdArea.isShow)
        {
            cmdArea.Paint(g);
            C_7cc051e905.text_mini_white.m_c444e8768f(g, String.valueOf(Map.areaId), cmdArea.x + cmdArea.w / 2 + 3, cmdArea.y + 20, 2);
        }
        if (cmdMenu.isShow)
        {
            cmdMenu.Paint(g);
            //  if (screenManager.panel.IsNewMessage() && !isMenuOpen && GameCanvas.gameTick % 30 < 15)
            //  {
            //      g.DrawImage(imgLight, cmdMenu.x + cmdMenu.w / 2, cmdMenu.y + cmdMenu.h / 2, StaticObj.VCENTER_HCENTER);
            //  }
        }
        // if (cmdGift.isShow)
        // {
        //     cmdGift.Paint(g);
        // }
        if (cmdBag.isShow)
        {
            cmdBag.Paint(g);
        }
        // if (cmdClan.isShow)
        // {
        //     cmdClan.Paint(g);
        // }
        // if (cmdOption.isShow)
        // {
        //     cmdOption.Paint(g);
        // }
        if (cmdMess.isShow)
        {
            cmdMess.Paint(g);
            if (screenManager.panel.m_d51a72866e() && C_19d3544ad4.gameTick % 30 < 15)
            {
                g.m_ce36af8041(imgLight, cmdMess.x + cmdMess.w / 2, cmdMess.y + cmdMess.h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
            }
        }
        // if (cmdLucky.isShow)
        // {
        //     cmdLucky.Paint(g);
        // }
        if (cmdLogout.isShow)
        {
            cmdLogout.Paint(g);
        }
        // if (cmdTask.isShow)
        // {
        //     cmdTask.Paint(g);
        // }
        if (!isPaintSkill)
        {
            return;
        }
        if (cmdAttack.isShow)
        {
            // g.DrawImage(imgLineSkill, cmdAttack.x - 80, cmdAttack.y - 80);
            cmdAttack.Paint(g);
        }
            /* if (cmdSpecialSkill.isShow)
             {
                 cmdSpecialSkill.Paint(g);
             }*/
        if (cmdChangeFocus.isShow)
        {
            cmdChangeFocus.Paint(g);
        }
        if (cmdChangeSkill.isShow)
        {
            cmdChangeSkill.Paint(g);
        }
        if (cmdCapsule.isShow)
        {
            cmdCapsule.Paint(g);
        }
        if (cmdAuto.isShow)
        {
            cmdAuto.Paint(g, isAutoFindMob);
                /*
                 if (isAutoFindMob)
                 {
                     g.DrawImage(imgSelect, cmdAuto.x + cmdAuto.w / 2, cmdAuto.y - 5, MyGraphics.HCENTER | MyGraphics.BOTTOM);
                 }
                */
        }
        for (int i = 1; i < keySkills.length; i++)
        {
            keySkills[i].isShow = false;
        }
        int v_eaafbb9908 = 5;
        int start = indexChangeSkill * v_eaafbb9908 + 1;
        int v_2264046dba = start + v_eaafbb9908 - 1;
        for (int i = start; i <= v_2264046dba && i < keySkills.length; i++)
        {
            keySkills[i].isShow = true;
            keySkills[i].Paint(g);
        }
        m_da61d1b646(g);
    }

    public void m_8d704b14fe(int x, int y)
    {
        combineSuccess = 0;
        xS = x;
        yS = y - 200;
        rS = 120;
        iDotS = 7;
        angleS = (angleO = 90);
        time = 1;
        speed = 1;
        isSpeedCombine = true;
        isDoneCombine = false;
        isCompleteEffCombine = false;
        iAngleS = 360 / iDotS;
        xArgS = new int[iDotS];
        yArgS = new int[iDotS];
        xDotS = new int[iDotS];
        yDotS = new int[iDotS];
        m_7c8593fde4();
        isPaintCombine = true;
        countUpdate = 10;
        countR = 30;
        countWait = 10;
    }

    public void m_723969c20e()
    {
        isShowDragon = false;
        isPaintCombine = false;
        mapDragon = -1;
        areaDragon = -1;
    }

    public void m_48c09d8711(C_a97feab23d g)
    {
        if (Map.mapId != mapDragon || Map.areaId != areaDragon)
        {
            return;
        }
        if (isPaintCombine)
        {
            if (rS <= 0)
            {
                C_26cac87e5f.instance.m_e54fff262e(g, 1201, xS, yS, 0, C_a97feab23d.VCENTER | C_a97feab23d.HCENTER);
            }
            for (int i = 0; i < yArgS.length; i++)
            {
                C_26cac87e5f.instance.m_e54fff262e(g, dragonballs.Get(i), xDotS[i] - cmx, yDotS[i] - cmy, 0, C_a97feab23d.VCENTER | C_a97feab23d.HCENTER);
            }
        }
    }

    private void m_fc4d25c685()
    {
        countUpdate--;
        if (countUpdate < 0)
        {
            countUpdate = 0;
        }
        countR--;
        if (countR < 0)
        {
            countR = 0;
        }
        if (countUpdate != 0)
        {
            return;
        }
        if (!isCompleteEffCombine)
        {
            if (time > 0)
            {
                if (combineSuccess != -1)
                {
                    if (typeCombine == 3)
                    {
                        if (C_19d3544ad4.gameTick % 10 == 0)
                        {
                            time--;
                        }
                    }
                    else
                    {
                        if (C_19d3544ad4.gameTick % 2 == 0)
                        {
                            if (isSpeedCombine)
                            {
                                if (speed < 40)
                                {
                                    speed += 2;
                                }
                            }
                            else if (speed > 10)
                            {
                                speed -= 2;
                            }
                        }
                        if (countR == 0)
                        {
                            if (isSpeedCombine)
                            {
                                if (rS > 0)
                                {
                                    rS -= 5;
                                    if (rS < 120 && rS >= 115)
                                    {
                                        C_92db69fc0e v_09642ed4da = new C_ae0c266a56(12, 1, xS + cmx, yS + cmy, C_e21e0cb3e3.VCENTER_HCENTER, 0);
                                        effects.Add(v_09642ed4da);
                                    }
                                }
                                else if (C_19d3544ad4.gameTick % 10 == 0)
                                {
                                    isSpeedCombine = false;
                                    time--;
                                    countR = 5;
                                    countWait = 10;
                                }
                            }
                            else if (rS < 90)
                            {
                                rS += 5;
                            }
                            else if (C_19d3544ad4.gameTick % 10 == 0)
                            {
                                isSpeedCombine = true;
                                countR = 10;
                            }
                        }
                        angleS = angleO;
                        angleS -= speed;
                        if (angleS >= 360)
                        {
                            angleS -= 360;
                        }
                        if (angleS < 0)
                        {
                            angleS = 360 + angleS;
                        }
                        angleO = angleS;
                        m_7c8593fde4();
                    }
                }
            }
            else if (C_19d3544ad4.gameTick % 20 == 0)
            {
                isCompleteEffCombine = true;
            }
        }
        else
        {
            if (!isCompleteEffCombine)
            {
                return;
            }
            if (combineSuccess == 1)
            {
                countWait--;
                if (countWait < 0)
                {
                    countWait = 0;
                }
                if (rS < 300)
                {
                    rS = Math.abs(rS + 10);
                    if (rS == 20)
                    {
                        dem = 0;
                        isUseFreez = true;
                    }
                }
                else if (C_19d3544ad4.gameTick % 20 == 0)
                {
                    combineSuccess = -1;
                    isDoneCombine = true;
                }
                m_7c8593fde4();
            }
            else
            {
                if (combineSuccess != 0)
                {
                    return;
                }
                if (countWait == 10)
                {
                    isPaintCombine = false;
                    dem = 0;
                    isUseFreez = true;
                }
                if (isPaintCombine)
                {
                    return;
                }
                countWait--;
                if (!isShowDragon && countWait <= 0)
                {
                    isShowDragon = true;
                }
                if (countWait < -50)
                {
                    combineSuccess = -1;
                    isDoneCombine = true;
                }
            }
        }
    }

    private void m_7c8593fde4()
    {
        for (int i = 0; i < yArgS.length; i++)
        {
            if (angleS >= 360)
            {
                angleS -= 360;
            }
            if (angleS < 0)
            {
                angleS = 360 + angleS;
            }
            yArgS[i] = Math.abs(rS * C_2851929e80.sin(angleS) / 1024);
            xArgS[i] = Math.abs(rS * C_2851929e80.cos(angleS) / 1024);
            if (angleS < 90)
            {
                xDotS[i] = xS + xArgS[i];
                yDotS[i] = yS - yArgS[i];
            }
            else if (angleS >= 90 && angleS < 180)
            {
                xDotS[i] = xS - xArgS[i];
                yDotS[i] = yS - yArgS[i];
            }
            else if (angleS >= 180 && angleS < 270)
            {
                xDotS[i] = xS - xArgS[i];
                yDotS[i] = yS + yArgS[i];
            }
            else
            {
                xDotS[i] = xS + xArgS[i];
                yDotS[i] = yS + yArgS[i];
            }
            angleS -= iAngleS;
        }
    }

    public void m_0ecaa94829()
    {
        if (!isShowSpin)
        {
            try
            {
                if (itemSpins.Get(6).template.type == C_02a89de396.TYPE_YEN)
                {
                    C_b5511762f1.addInfo("Bạn nhận được " + itemSpins.Get(6).quantity + " xu", 1);
                }
                else if (itemSpins.Get(6).template.type == C_02a89de396.TYPE_DIAMOND)
                {
                    C_b5511762f1.addInfo("Bạn nhận được " + itemSpins.Get(6).quantity + " kim cương", 1);
                }
                else
                {
                    C_b5511762f1.addInfo("Bạn nhận được " + (itemSpins.Get(6).quantity > 1 ? (itemSpins.Get(6).quantity + " ") : "") + itemSpins.Get(6).template.name, 1);
                }
            }
            catch (Exception ex)
            {
                C_c1ab3d310e.m_0a0c2016d4(ex);
            }
            return;
        }
        screenManager.panel.Close();
        wPaintItemSpin = 75 * 5;
        hPaintItemSpin = 75;
        xPaintItemSpin = (C_19d3544ad4.w - wPaintItemSpin) / 2;
        yPaintItemSpin = C_19d3544ad4.h / 2 - hPaintItemSpin * 2;

        C_2f74640b42<C_02a89de396> v_c7c05a7936 = new C_2f74640b42<>();
        v_c7c05a7936.AddRange(itemSpins);

        int num = 0;
        while (num < 2)
        {
            for (int i = 0; i < v_c7c05a7936.Count(); i++)
            {
                itemSpins.Add(v_c7c05a7936.Get(i));
            }
            num++;
        }
        cmxPaintItemSpin = xPaintItemSpin + 37;
        cmxToPaintItemSpin = xPaintItemSpin - 75 * (v_c7c05a7936.Count() * 2 + 4) + 37;
        lastTimeDelaySpin = C_2851929e80.m_2f44611abc();
        isPaintItemSpin = true;
    }

    public void m_0e1b6c367b(C_a97feab23d g)
    {
        if (!isPaintItemSpin)
        {
            return;
        }
        g.m_6a84df0078();

        g.m_d217a1c998(0, 0.5f);
        g.m_6391a24dcf(xPaintItemSpin, yPaintItemSpin, wPaintItemSpin, hPaintItemSpin, 10);

        g.m_6b5041ff9a(xPaintItemSpin, yPaintItemSpin, wPaintItemSpin, hPaintItemSpin);

        for (int i = 0; i < itemSpins.Count(); i++)
        {
            C_26cac87e5f.instance.m_e54fff262e(g, itemSpins.Get(i).template.iconId, cmxPaintItemSpin + i * 75, yPaintItemSpin + 37, 0, C_e21e0cb3e3.VCENTER_HCENTER);
        }
        g.m_d217a1c998(Color.WHITE);
        g.m_6391a24dcf(xPaintItemSpin + wPaintItemSpin / 2, yPaintItemSpin, 1, hPaintItemSpin);
    }

    public void m_c058384eb7()
    {
        if (cmxPaintItemSpin < cmxToPaintItemSpin)
        {
            lastTimeDelaySpin = C_2851929e80.m_2f44611abc();
            int num = cmxToPaintItemSpin - cmxPaintItemSpin >> 4;
            if (num < 1)
            {
                num = 1;
            }
            cmxPaintItemSpin += num;
        }
        else if (cmxPaintItemSpin > cmxToPaintItemSpin)
        {
            lastTimeDelaySpin = C_2851929e80.m_2f44611abc();
            int num = cmxPaintItemSpin - cmxToPaintItemSpin >> 4;
            if (num < 1)
            {
                num = 1;
            }
            cmxPaintItemSpin -= num;
        }
        else if (C_2851929e80.m_2f44611abc() - lastTimeDelaySpin > 1000)
        {
            lastTimeDelaySpin = C_2851929e80.m_2f44611abc();

            if (itemSpins.Get(6).template.type == C_02a89de396.TYPE_YEN)
            {
                C_b5511762f1.addInfo("Bạn nhận được " + itemSpins.Get(6).quantity + " xu", 1);
            }
            else if (itemSpins.Get(6).template.type == C_02a89de396.TYPE_DIAMOND)
            {
                C_b5511762f1.addInfo("Bạn nhận được " + itemSpins.Get(6).quantity + " kim cương", 1);
            }
            else
            {
                C_b5511762f1.addInfo("Bạn nhận được " + (itemSpins.Get(6).quantity > 1 ? (itemSpins.Get(6).quantity + " ") : "") + itemSpins.Get(6).template.name, 1);
            }
            isPaintItemSpin = false;
        }
    }

    public static void paintFlyText(C_a97feab23d g)
    {
        for (int i = 0; i < flyTextState.length; i++)
        {
            if (flyTextState[i] != -1 && C_19d3544ad4.m_f7cb118140(flyTextX[i], flyTextY[i]))
            {
                flyTextColor[i].m_2e9920980b(g, flyTextString[i], flyTextX[i], flyTextY[i], 2);
            }
        }
    }

    public void m_0dafba9cdc()
    {
        for (int i = 0; i < flyTextState.length; i++)
        {
            if (flyTextState[i] == -1)
            {
                continue;
            }
            if (flyTextState[i] > flyTextYTo[i])
            {
                flyTime[i]++;
                if (flyTime[i] == 25)
                {
                    flyTime[i] = 0;
                    flyTextState[i] = -1;
                    flyTextYTo[i] = 0;
                    flyTextDx[i] = 0;
                    flyTextX[i] = 0;
                }
            }
            else
            {
                flyTextState[i] += Math.abs(flyTextDy[i]);
                flyTextX[i] += flyTextDx[i];
                flyTextY[i] += flyTextDy[i];
            }
        }
        for (int i = 0; i < flyTexts.Count(); i++)
        {
            C_f5ff327e35 v_1cc4a5433e = flyTexts.Get(i);
            v_1cc4a5433e.updateFirework();
            v_1cc4a5433e.x += v_1cc4a5433e.dx;
            v_1cc4a5433e.y += v_1cc4a5433e.dy;
            v_1cc4a5433e.tick++;
            if (v_1cc4a5433e.tick >= v_1cc4a5433e.limitTime)
            {
                flyTexts.Remove(v_1cc4a5433e);
            }
        }
    }

    public void m_33e4af58b9(String v_f85a68c3d7)
    {
        if (!startChat)
        {
            currChatWidth = C_7cc051e905.text_yellow.m_07a912561e(v_f85a68c3d7);
            xChatVip = C_19d3544ad4.w;
            startChat = true;
        }
        chatvips.Add(v_f85a68c3d7);
    }

    public void m_8c246e78d2(C_a97feab23d g)
    {
        if (chatvips.Count() != 0)
        {
            xChatVip -= 5;
            g.m_6b5041ff9a(0, C_19d3544ad4.h - 26, C_19d3544ad4.w, 26);
            g.m_d217a1c998(0, 0.4f);
            g.m_6391a24dcf(0, C_19d3544ad4.h - 26, C_19d3544ad4.w, 26);
            C_7cc051e905.text_yellow.m_c444e8768f(g, chatvips.Get(0), xChatVip, C_19d3544ad4.h - 26, 0, C_7cc051e905.text_grey);
        }
    }

    public void updateChatVip()
    {
        if (!startChat)
        {
            return;
        }
        //xChatVip -= 5;
        if (xChatVip < -currChatWidth)
        {
            xChatVip = C_19d3544ad4.w;
            chatvips.RemoveAt(0);
            if (chatvips.Count() == 0)
            {
                startChat = false;
            }
            else
            {
                currChatWidth = C_7cc051e905.text_yellow.m_07a912561e(chatvips.Get(0));
            }
        }
    }

    public static int m_5f96971b98()
    {
        int num = 0;
        try
        {
            for (int i = 0; i < C_22ff7b969a.me.itemsBag.Count(); i++)
            {
                if (C_22ff7b969a.me.itemsBag.Get(i) != null && C_22ff7b969a.me.itemsBag.Get(i).template.type == 19)
                {
                    num += C_22ff7b969a.me.itemsBag.Get(i).quantity;
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return num;
    }

    public void m_e7f4d78e8a()
    {
        if (C_22ff7b969a.me.itemFocus != null)
        {
            return;
        }
        int min = 99999;
        C_0104442951 v_4107b75d84 = null;
        for (int i = 0; i < itemMaps.Count(); i++)
        {
            C_0104442951 _it = itemMaps.Get(i);
            if (_it.playerId == -1 || _it.playerId == C_22ff7b969a.me.id)
            {
                int dis = Math.abs(_it.x - C_22ff7b969a.me.x);
                if (dis < min && dis < 500)
                {
                    min = dis;
                    v_4107b75d84 = _it;
                }
            }
        }
        if (v_4107b75d84 != null)
        {
            C_22ff7b969a.me.m_4c8b04de07(v_4107b75d84);
        }
    }

    private int m_aed33b1e46(int xSd)
    {
        return Map.m_aed33b1e46(xSd);
    }

    private C_d91bd453f1 m_cddfe6d061()
    {
        if (isCanAutoPlay)
        {
            if (isAttackThuLinh)
            {
                for (int i = 0; i < monsters.Count(); i++)
                {
                    C_d91bd453f1 monster = monsters.Get(i);
                    if (monster instanceof C_e0315be8d1)
                    {
                        continue;
                    }
                    if (!monster.m_848e599ccb() && monster.hp > 0 && monster.levelStatus == 2)
                    {
                        return monster;
                    }
                }
            }
            if (isAttackTinhAnh)
            {
                for (int i = 0; i < monsters.Count(); i++)
                {
                    C_d91bd453f1 monster = monsters.Get(i);
                    if (monster instanceof C_e0315be8d1)
                    {
                        continue;
                    }
                    if (!monster.m_848e599ccb() && monster.hp > 0 && monster.levelStatus == 1)
                    {
                        return monster;
                    }
                }
            }
        }
        C_d91bd453f1 rs = null;
        int dis = 9999;
        for (int i = 0; i < monsters.Count(); i++)
        {
            C_d91bd453f1 monster = monsters.Get(i);
            if (monster instanceof C_e0315be8d1)
            {
                continue;
            }
            if (!monster.m_848e599ccb() && monster.hp > 0 && (monster.levelStatus == 0 || (monster.levelStatus == 1 && isAttackTinhAnh) || (monster.levelStatus == 2 && isAttackThuLinh)))
            {
                int num = Math.abs(C_22ff7b969a.me.x - monster.x);
                if (dis > num)
                {
                    rs = monster;
                    dis = num;
                }
            }
        }
        return rs;
    }

    private void m_0377fa6025()
    {
        if ((!isCanAutoPlay && !isAutoFindMob) || C_22ff7b969a.me.m_848e599ccb())
        {
            return;
        }
        boolean v_d7fb8b2240 = false;
        for (int i = 0; i < monsters.Count(); i++)
        {
            if (!monsters.Get(i).m_848e599ccb())
            {
                v_d7fb8b2240 = true;
                break;
            }
        }
        if (!v_d7fb8b2240)
        {
            return;
        }
        if ((C_22ff7b969a.me.hp <= C_22ff7b969a.me.maxHp / 5 || C_22ff7b969a.me.mp <= C_22ff7b969a.me.maxMp / 5) && C_cc9dce58d5.hpPoint > 0 && C_19d3544ad4.gameTick % 20 == 0)
        {
            m_65a3b3c53c();
        }
        C_22ff7b969a.me.playerFocus = null;
        C_22ff7b969a.me.npcFocus = null;
        if (C_22ff7b969a.me.monsterFocus == null)
        {
            if (!isCanAutoPlay && isAutoPick)
            {
                m_e7f4d78e8a();
                if (C_22ff7b969a.me.itemFocus != null)
                {
                    m_050b35a96c();
                    m_e7f4d78e8a();
                }
            }
            else
            {
                C_22ff7b969a.me.itemFocus = null;
            }
            if (C_22ff7b969a.me.itemFocus == null)
            {
                C_d91bd453f1 monster = m_cddfe6d061();
                if (monster != null)
                {
                    C_22ff7b969a.me.m_4c8b04de07(monster);
                    if (isCanAutoPlay)
                    {
                        C_22ff7b969a.me.x = monster.x;
                        C_22ff7b969a.me.y = monster.y;
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                }
            }
        }
        else if (C_22ff7b969a.me.monsterFocus.m_848e599ccb())
        {
            C_22ff7b969a.me.monsterFocus = null;
        }
        if (C_22ff7b969a.me.monsterFocus != null && C_22ff7b969a.me.itemFocus == null && (Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.monsterFocus.x) > 100 || Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.monsterFocus.y) > 100))
        {
            C_d91bd453f1 v_4881a13fb3 = m_cddfe6d061();
            if (v_4881a13fb3.id != C_22ff7b969a.me.monsterFocus.id && Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.monsterFocus.x) > Math.abs(C_22ff7b969a.me.x - v_4881a13fb3.x))
            {
                C_22ff7b969a.me.m_4c8b04de07(v_4881a13fb3);
            }
            C_d91bd453f1 monster = C_22ff7b969a.me.monsterFocus;
            if (isCanAutoPlay)
            {
                C_22ff7b969a.me.x = monster.x;
                C_22ff7b969a.me.y = monster.y;
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            else if (monster.x > C_22ff7b969a.me.x && C_22ff7b969a.me.dir == 1 && Map.m_e83343874a(C_22ff7b969a.me.x + C_22ff7b969a.me.w, C_22ff7b969a.me.y - 1))
            {
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.x + C_22ff7b969a.me.w + 20, m_aed33b1e46(C_22ff7b969a.me.x + C_22ff7b969a.me.w + 20));
                return;
            }
            else if (monster.x < C_22ff7b969a.me.x && C_22ff7b969a.me.dir == -1 && Map.m_e83343874a(C_22ff7b969a.me.x - C_22ff7b969a.me.w, C_22ff7b969a.me.y - 1))
            {
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.x - C_22ff7b969a.me.w - 20, m_aed33b1e46(C_22ff7b969a.me.x - C_22ff7b969a.me.w - 20));
                return;
            }
            else
            {
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(monster.x, monster.y);
                return;
            }
        }
        if (C_22ff7b969a.me.monsterFocus == null || C_22ff7b969a.me.skillPaint != null || C_22ff7b969a.me.dart != null)
        {
            return;
        }
        C_846732284d skill = null;
        for (int m = 0; m < keySkills.length; m++)
        {
            if (keySkills[m].skill == null || keySkills[m].skill.isPaintCanNotUse || !keySkills[m].skill.template.isProactive || keySkills[m].skill.template.id == 10 || keySkills[m].skill.template.id == 14)
            {
                continue;
            }
            long v_8ef6fe9e55 = (long)(keySkills[m].skill.template.typeMana == 0 ? keySkills[m].skill.m_085fd7e198() : (keySkills[m].skill.m_085fd7e198() * C_22ff7b969a.me.maxMp / 100));
            if (C_22ff7b969a.me.mp >= v_8ef6fe9e55)
            {
                if (skill == null)
                {
                    skill = keySkills[m].skill;
                }
                else if (skill.m_0ee4a33051() < keySkills[m].skill.m_0ee4a33051())
                {
                    skill = keySkills[m].skill;
                }
            }
        }
        if (skill != null)
        {
            m_9a11fee44a(skill);
            m_65821b8b94();
        }
    }

    public void m_91687bde87()
    {
        try
        {
            C_7b29a43588.instance.dialog.Close();
            C_86e622d440.instance.session.Close();
            C_d52334bc0e.instance.loginScreen.m_a0e0abbc0c();
            if (C_19d3544ad4.menu.isShow)
            {
                C_19d3544ad4.menu.isShow = false;
            }
            if (C_19d3544ad4.menuBar.isShow)
            {
                C_19d3544ad4.menuBar.isShow = false;
            }
            if (C_d52334bc0e.instance.panel.isShow)
            {
                C_d52334bc0e.instance.panel.isShow = false;
            }
            C_b5511762f1.infoWait.Clear();
            chatvips.Clear();
            messageTimes.Clear();
        }
        catch(Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public boolean m_c5a361c884()
    {
        return !C_86e622d440.instance.session.m_24016c492c();
    }

    @Override
    public void Update()
    {
        if (C_22ff7b969a.isLoadingMap)
        {
            return;
        }
        m_85f148123d();
        if (isAutoFindMob)
        {
            auto = 10;
            isAutoPlay = true;
        }
        try
        {
            if (m_c5a361c884())
            {
                m_91687bde87();
                if (!C_7b29a43588.instance.dialog.isShow)
                {
                    C_19d3544ad4.m_92defbae6f(C_f59fe6739a.maychutathoacmatsong);
                }
                return;
            }
        }
        catch (Exception ex)
        {
        }
        try
        {
            if (hp > C_22ff7b969a.me.maxHp)
            {
                hp = C_22ff7b969a.me.maxHp;
            }
            if (mp > C_22ff7b969a.me.maxMp)
            {
                mp = C_22ff7b969a.me.maxMp;
            }
            if (hp < C_22ff7b969a.me.hp)
            {
                long num = (C_22ff7b969a.me.hp - hp) / 2;
                if (num < 1)
                {
                    num = 1;
                }
                hp += num;
            }
            else if (hp > C_22ff7b969a.me.hp)
            {
                long num = (hp - C_22ff7b969a.me.hp) / 2;
                if (num < 1)
                {
                    num = 1;
                }
                hp -= num;
            }
            if (mp < C_22ff7b969a.me.mp)
            {
                long num = (C_22ff7b969a.me.mp - mp) / 2;
                if (num < 1)
                {
                    num = 1;
                }
                mp += num;
            }
            else if (mp > C_22ff7b969a.me.mp)
            {
                long num = (mp - C_22ff7b969a.me.mp) / 2;
                if (num < 1)
                {
                    num = 1;
                }
                mp -= num;
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        C_9f822788a5.instance.Update();
        if (lockTick > 0)
        {
            lockTick--;
            if (lockTick == 0)
            {
                C_a540a610b4.isStopReadMessage = false;
            }
        }
        if (C_df178e1a02.tShock > 0)
        {
            C_df178e1a02.tShock--;
        }
        if (C_22ff7b969a.me.playerFocus == null)
        {
            cmdQues.isShow = false;
        }
        else if (cmdQues.isShow && !C_22ff7b969a.me.m_1b2595ecee(C_22ff7b969a.me.playerFocus))
        {
            cmdQues.x = C_22ff7b969a.me.playerFocus.x;
            cmdQues.y = C_22ff7b969a.me.playerFocus.y - C_22ff7b969a.me.playerFocus.h - cmdQues.h - 50;
        }
        if (tMenuDelay > 0)
        {
            tMenuDelay--;
        }
        if (isAutoPlay && C_19d3544ad4.gameTick % 10 == 0)
        {
            m_0377fa6025();
        }
        try
        {
            m_93dc64ef00();
            m_45e166a252();
            C_22ff7b969a.me.Update();
            for (int i = 0; i < players.Count(); i++)
            {
                players.Get(i).Update();
            }
            C_b5511762f1.update();
            for (int i = 0; i < spaceships.Count(); i++)
            {
                spaceships.Get(i).Update();
            }
            for (int i = 0; i < monsters.Count(); i++)
            {
                monsters.Get(i).Update();
            }
            for (int i = 0; i < npcs.Count(); i++)
            {
                npcs.Get(i).Update();
            }
            for (int i = 0; i < C_49b01cab97.instance.darts.Count(); i++)
            {
                C_49b01cab97.instance.darts.Get(i).Update();
            }
            for (int i = 0; i < itemMaps.Count(); i++)
            {
                itemMaps.Get(i).Update();
            }
            for (int i = 0; i < Map.waypoints.Count(); i++)
            {
                Map.waypoints.Get(i).update();
            }
            for (C_e0060ff81a v_8cf12e0f0c : keySkills)
            {
                if (v_8cf12e0f0c.skill != null)
                {
                    v_8cf12e0f0c.skill.Update();
                }
            }
            if (C_22ff7b969a.me.isDie && !cmdDie.isShow && !C_19d3544ad4.menu.isShow && !C_19d3544ad4.menuBar.isShow)
            {
                cmdDie.isShow = true;
            }
            if (chatTxtField.isShow)
            {
                chatTxtField.Update();
            }
            C_224785491b.updateEff();
            for (int i = 0; i < effects.Count(); i++)
            {
                if (effects.Get(i).IsClear())
                {
                    effects.RemoveAt(i);
                    i--;
                }
                else
                {
                    try
                    {
                        effects.Get(i).Update();
                    }
                    catch (Exception ex)
                    {
                        effects.RemoveAt(i);
                        i--;
                    }
                }
            }
            m_0dafba9cdc();
            textGlobal.update();
            if (C_19d3544ad4.gameTick % 5 == 0 && auto > 0 && C_22ff7b969a.me.currentMovePoint == null)
            {
                if (C_22ff7b969a.me.mySkill != null && C_22ff7b969a.me.mySkill.isPaintCanNotUse)
                {
                    return;
                }
                if ((C_22ff7b969a.me.monsterFocus != null && !C_22ff7b969a.me.monsterFocus.m_848e599ccb() && C_22ff7b969a.me.playerFocus == null)
                        || (C_22ff7b969a.me.playerFocus != null && C_22ff7b969a.me.m_1b2595ecee(C_22ff7b969a.me.playerFocus))
                        || C_22ff7b969a.me.itemFocus != null)
                {
                    if (C_22ff7b969a.me.mySkill.isPaintCanNotUse && C_22ff7b969a.me.itemFocus == null)
                    {
                        return;
                    }
                    if (isAutoFindMob && isCanAutoPlay)
                    {
                        m_0377fa6025();
                    }
                    else
                    {
                        m_65821b8b94();
                    }
                }
            }
            if (auto > 1)
            {
                auto--;
            }
            if (isPaintItemSpin)
            {
                m_c058384eb7();
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        if (xTeamPaintShow > xTeamPaint)
        {
            int num = xTeamPaintShow - xTeamPaint >> 1;
            if (num < 1)
            {
                num = 1;
            }
            xTeamPaintShow -= num;
        }
        else if (xTeamPaintShow < xTeamPaint)
        {
            int num = xTeamPaint - xTeamPaintShow >> 1;
            if (num < 1)
            {
                num = 1;
            }
            xTeamPaintShow += num;
        }
        m_fc4d25c685();
        for (int i = 0; i < messageTimes.Count(); i++)
        {
            messageTimes.Get(i).Update();
        }
        updateChatVip();
        // updateMenuAnim();
    }

    public void m_e00d336030(C_7cc051e905 myFont, String text, int x, int y, int dx, int dy)
    {
        int num = -1;
        for (int i = 0; i < flyTextState.length; i++)
        {
            if (flyTextState[i] == -1)
            {
                num = i;
                break;
            }
        }
        if (num == -1)
        {
            return;
        }
        flyTextColor[num] = myFont;
        flyTextString[num] = text;
        flyTextX[num] = x;
        flyTextY[num] = y;
        flyTextDx[num] = dx;
        flyTextDy[num] = ((dy >= 0) ? 5 : (-5));
        flyTextState[num] = 0;
        flyTime[num] = 0;
        flyTextYTo[num] = 30;
        for (int j = 0; j < flyTextState.length; j++)
        {
            if (flyTextState[j] != -1 && num != j && flyTextDy[num] < 0 && Math.abs(flyTextX[num] - flyTextX[j]) <= 20 && flyTextYTo[num] == flyTextYTo[j])
            {
                flyTextYTo[num] += 30;
            }
        }
    }

    public void levelup()
    {
        C_f5ff327e35 v_1cc4a5433e = new C_f5ff327e35();
        v_1cc4a5433e.x = C_22ff7b969a.me.x;
        v_1cc4a5433e.y = C_22ff7b969a.me.y - C_22ff7b969a.me.h / 2;
        v_1cc4a5433e.dx = 0;
        v_1cc4a5433e.dy = -2;
        v_1cc4a5433e.type = 1;
        v_1cc4a5433e.tick = 0;

        flyTexts.Add(v_1cc4a5433e);
    }

    public void completeTask()
    {
        C_f5ff327e35 v_1cc4a5433e = new C_f5ff327e35();
        v_1cc4a5433e.x = C_22ff7b969a.me.x;
        v_1cc4a5433e.y = C_22ff7b969a.me.y - C_22ff7b969a.me.h / 2;
        v_1cc4a5433e.dx = 0;
        v_1cc4a5433e.dy = -2;
        v_1cc4a5433e.type = 2;
        v_1cc4a5433e.tick = 0;

        flyTexts.Add(v_1cc4a5433e);
    }

    @Override
    public void PointerClicked(int x, int y)
    {
        if (cmdDie.isShow && cmdDie.PointerClicked(x, y))
        {
            return;
        }
        if (chatTxtField.isShow)
        {
            chatTxtField.PointerClicked(x, y);
            return;
        }
        if (cmdChat.isShow && cmdChat.PointerClicked(x, y))
        {
            return;
        }
        // if (cmdTop.isShow && cmdTop.PointerClicked(x, y))
        // {
        //     return;
        // }
        // if (cmdMarket.isShow && cmdMarket.PointerClicked(x, y))
        // {
        //     return;
        // }
        if (cmdAuto.isShow && cmdAuto.PointerClicked(x, y))
        {
            return;
        }
        // if (cmdGift.isShow && cmdGift.PointerClicked(x, y))
        // {
        //     return;
        // }
        if (cmdBag.isShow && cmdBag.PointerClicked(x, y))
        {
            return;
        }
        // if (cmdClan.isShow && cmdClan.PointerClicked(x, y))
        // {
        //     return;
        // }
        // if (cmdTask.isShow && cmdTask.PointerClicked(x, y))
        // {
        //     return;
        // }
        // if (cmdLucky.isShow && cmdLucky.PointerClicked(x, y))
        // {
        //     return;
        // }
        if (cmdLogout.isShow && cmdLogout.PointerClicked(x, y))
        {
            return;
        }
        if (cmdMess.isShow && cmdMess.PointerClicked(x, y))
        {
            return;
        }
        // if (cmdOption.isShow && cmdOption.PointerClicked(x, y))
        // {
        //     return;
        // }
        if (cmdChangeFocus.isShow && cmdChangeFocus.PointerClicked(x, y))
        {
            return;
        }
        if (cmdChangeSkill.isShow && cmdChangeSkill.PointerClicked(x, y))
        {
            return;
        }
        if (cmdCapsule.isShow && cmdCapsule.PointerClicked(x, y))
        {
            return;
        }
        if (cmdMenu.isShow && cmdMenu.PointerClicked(x, y))
        {
            return;
        }
        if (cmdArea.isShow && cmdArea.PointerClicked(x, y))
        {
            return;
        }
        if (C_22ff7b969a.isLockKey || C_22ff7b969a.me.isLockMove || C_9ea9b939e7.isLock || C_a540a610b4.isStopReadMessage)
        {
            return;
        }
        if (cmdBean.isShow && cmdBean.PointerClicked(x, y))
        {
            return;
        }
        if (cmdAttack.isShow && cmdAttack.PointerClicked(x, y))
        {
            return;
        }
        for (int i = 0; i < keySkills.length; i++)
        {
            if (keySkills[i].PointerClicked(x, y))
            {
                return;
            }
        }
        if (cmdQues.isShow && cmdQues.PointerClicked(x, y))
        {
            return;
        }
    }

    @Override
    public void PointerMove(int x, int y)
    {
        if (cmdDie.isShow && cmdDie.PointerMove(x, y))
        {
            return;
        }
        if (chatTxtField.isShow)
        {
            chatTxtField.PointerMove(x, y);
            return;
        }
        if (cmdChangeFocus.isShow && cmdChangeFocus.PointerMove(x, y))
        {
            return;
        }
        if (cmdChangeSkill.isShow && cmdChangeSkill.PointerMove(x, y))
        {
            return;
        }
        // if (cmdTask.isShow && cmdTask.PointerMove(x, y))
        // {
        //     return;
        // }
        // if (cmdLucky.isShow && cmdLucky.PointerMove(x, y))
        // {
        //     return;
        // }
        if (cmdLogout.isShow && cmdLogout.PointerMove(x, y))
        {
            return;
        }
        if (cmdMess.isShow && cmdMess.PointerMove(x, y))
        {
            return;
        }
        // if (cmdOption.isShow && cmdOption.PointerMove(x, y))
        // {
        //     return;
        // }
        if (cmdAuto.isShow && cmdAuto.PointerMove(x, y))
        {
            return;
        }
        if (cmdBag.isShow && cmdBag.PointerMove(x, y))
        {
            return;
        }
        // if (cmdClan.isShow && cmdClan.PointerMove(x, y))
        // {
        //     return;
        // }
        if (cmdCapsule.isShow && cmdCapsule.PointerMove(x, y))
        {
            return;
        }
        // if (cmdGift.isShow && cmdGift.PointerMove(x, y))
        // {
        //     return;
        // }
        if (cmdChat.isShow && cmdChat.PointerMove(x, y))
        {
            return;
        }
        // if (cmdTop.isShow && cmdTop.PointerMove(x, y))
        // {
        //     return;
        // }
        // if (cmdMarket.isShow && cmdMarket.PointerMove(x, y))
        // {
        //     return;
        // }
        if (cmdMenu.isShow && cmdMenu.PointerMove(x, y))
        {
            return;
        }
        if (cmdArea.isShow && cmdArea.PointerMove(x, y))
        {
            return;
        }
        if (C_22ff7b969a.isLockKey || C_22ff7b969a.me.isLockMove || C_9ea9b939e7.isLock || C_a540a610b4.isStopReadMessage)
        {
            return;
        }
        if (cmdBean.isShow && cmdBean.PointerMove(x, y))
        {
            return;
        }
        if (cmdAttack.isShow && cmdAttack.PointerMove(x, y))
        {
            return;
        }
        for (int i = 0; i < keySkills.length; i++)
        {
            if (keySkills[i].PointerMove(x, y))
            {
                return;
            }
        }
        if (cmdQues.isShow && cmdQues.PointerMove(x, y))
        {
            return;
        }
    }

    @Override
    public void PointerReleased(int x, int y)
    {
        if (cmdDie.isShow && cmdDie.PointerReleased(x, y))
        {
            return;
        }
        if (cmdAuto.isShow && cmdAuto.PointerReleased(x, y))
        {
            return;
        }
        // if (cmdTask.isShow && cmdTask.PointerReleased(x, y))
        // {
        //     return;
        // }
        if (cmdBag.isShow && cmdBag.PointerReleased(x, y))
        {
            return;
        }
        // if (cmdLucky.isShow && cmdLucky.PointerReleased(x, y))
        // {
        //     return;
        // }
        if (cmdLogout.isShow && cmdLogout.PointerReleased(x, y))
        {
            return;
        }
        if (cmdMess.isShow && cmdMess.PointerReleased(x, y))
        {
            return;
        }
        // if (cmdOption.isShow && cmdOption.PointerReleased(x, y))
        // {
        //     return;
        // }
        // if (cmdClan.isShow && cmdClan.PointerReleased(x, y))
        // {
        //     return;
        // }
        if (chatTxtField.isShow)
        {
            chatTxtField.PointerReleased(x, y);
            return;
        }
        if (cmdChat.isShow && cmdChat.PointerReleased(x, y))
        {
            return;
        }
        // if (cmdTop.isShow && cmdTop.PointerReleased(x, y))
        // {
        //     return;
        // }
        // if (cmdMarket.isShow && cmdMarket.PointerReleased(x, y))
        // {
        //     return;
        // }
        // if (cmdGift.isShow && cmdGift.PointerReleased(x, y))
        // {
        //     return;
        // }
        if (cmdChangeFocus.isShow && cmdChangeFocus.PointerReleased(x, y))
        {
            return;
        }
        if (cmdChangeSkill.isShow && cmdChangeSkill.PointerReleased(x, y))
        {
            return;
        }
        if (cmdCapsule.isShow && cmdCapsule.PointerReleased(x, y))
        {
            return;
        }
        if (cmdMenu.isShow && cmdMenu.PointerReleased(x, y))
        {
            return;
        }
        if (cmdArea.isShow && cmdArea.PointerReleased(x, y))
        {
            return;
        }
        if (C_22ff7b969a.isLockKey || C_22ff7b969a.me.isLockMove || C_9ea9b939e7.isLock || C_a540a610b4.isStopReadMessage)
        {
            return;
        }
        if (cmdBean.isShow && cmdBean.PointerReleased(x, y))
        {
            return;
        }
        if (cmdAttack.isShow && cmdAttack.PointerReleased(x, y))
        {
            return;
        }
        for (int i = 1; i < keySkills.length; i++)
        {
            if (keySkills[i].PointerReleased(x, y))
            {
                return;
            }
        }
        if (cmdQues.isShow && cmdQues.PointerReleased(x, y))
        {
            return;
        }
        if (x >= 0 && x <= 120 && y >= 0 && y <= 120)
        {
            screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabInventory.type);
            screenManager.panel.m_30e852c0f7();
            return;
        }
        if (C_22ff7b969a.me.task != null)
        {
            if (x >= 60 && x <= 110 && y >= 190 && y <= 240)
            {
                isShowTaskOrther = !isShowTaskOrther;
                return;
            }

            if (!isShowTaskOrther && x >= 32 && x <= 32 + imgBgrTask.m_07a912561e() && y >= 180 && y <= 180 + imgBgrTask.m_831f5eb1fe())
            {
                m_ab259b8294();
                return;
            }
        }
        int v_a4b2eb8908 = 20;
        int v_d59cc43680 = 10;
        int v_a68583ae0c = yTeamPaint;
        int v_5ff93196ed = yTeamPaint + imgTeamBoder.m_831f5eb1fe();

        if (xTeamPaint == xMaxTeamPaint)
        {
            int v_cc28f50f8e = xMaxTeamPaint + imgTeamBoder.m_07a912561e() - v_a4b2eb8908 - v_d59cc43680;
            int v_6eadacea65 = xMaxTeamPaint + imgTeamBoder.m_07a912561e() + v_d59cc43680;

            if (x >= v_cc28f50f8e && x <= v_6eadacea65 && y >= v_a68583ae0c && y <= v_5ff93196ed)
            {
                xTeamPaint = xMinTeamPaint;
                return;
            }
        }
        else if (xTeamPaint == xMinTeamPaint)
        {
            int v_55e14f0bdf = 0;
            int v_bad0237048 = v_a4b2eb8908 + v_d59cc43680;

            if (x >= v_55e14f0bdf && x <= v_bad0237048 && y >= v_a68583ae0c && y <= v_5ff93196ed)
            {
                xTeamPaint = xMaxTeamPaint;
                return;
            }
        }
        long v_eea32ca69b = C_2851929e80.m_2f44611abc();
        try
        {
            C_aa912bb9b3 entity = m_c7639bc101(x, y);
            if (entity != null)
            {
                C_22ff7b969a.me.m_4c8b04de07(entity);
                if (v_eea32ca69b - lastTimePointerReleased < 1000 && Math.abs(x - lastPointerReleasedX) < 20 && Math.abs(y - lastPointerReleasedY) < 20)
                {
                    if (entity instanceof C_d91bd453f1 || (entity instanceof C_22ff7b969a && C_22ff7b969a.me.m_1b2595ecee((C_22ff7b969a)entity)))
                    {
                        if (C_22ff7b969a.me.mySkill != keySkills[0].skill)
                        {
                            //Service.instance.SelectSkill(keySkills[0].skill.template.id);
                            C_22ff7b969a.me.mySkill = keySkills[0].skill;
                        }
                        isAutoPlay = true;
                        auto = 10;
                        entity.effects.Add(new C_ae0c266a56(entity, 11, 1, 0, entity.h / 2, C_e21e0cb3e3.VCENTER_HCENTER));
                    }
                        else if (entity instanceof C_13d6061729)
                    {
                        isAutoPlay = false;
                        auto = 0;
                        entity.effects.Add(new C_ae0c266a56(entity, 10, 1, 0, entity.h + 5, C_e21e0cb3e3.BOTTOM_HCENTER));
                        if (Math.abs(entity.x - C_22ff7b969a.me.x) < 150)
                        {
                            C_a7c56f31b9.m_83c465fd7e(((C_13d6061729)entity).template.id);
                        }
                        else
                        {
                            C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(entity.x, entity.y + 18);
                        }
                    }
                        else if (entity instanceof C_0104442951)
                    {
                        isAutoPlay = false;
                        auto = 0;
                        entity.effects.Add(new C_ae0c266a56(entity, 10, 1, 0, entity.h + 5, C_e21e0cb3e3.BOTTOM_HCENTER));
                        if (Math.abs(entity.x - C_22ff7b969a.me.x) < 50)
                        {
                            C_a7c56f31b9.instance.m_050b35a96c(((C_0104442951)entity).id);
                        }
                        else
                        {
                            C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(entity.x, entity.y);
                        }
                    }
                }
            }
        }
        catch(Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }

        lastTimePointerReleased = v_eea32ca69b;
        lastPointerReleasedX = x;
        lastPointerReleasedY = y;
    }

    @Override
    public void KeyPress(int v_666d890e67)
    {
        if (chatTxtField.isShow)
        {
            chatTxtField.KeyPress(v_666d890e67);
            return;
        }
        if (cmdDie.isShow)
        {
            if (v_666d890e67 == Input.Keys.ENTER)
            {
                cmdDie.PerformAction();
            }
            return;
        }
        if (C_22ff7b969a.isLockKey || C_9ea9b939e7.isLock || C_a540a610b4.isStopReadMessage)
        {
            return;
        }
        if (!C_7b29a43588.instance.dialog.isShow)
        {
            if (v_666d890e67 == Input.Keys.R)
            {
                chatTxtField.name = "Chat";
                chatTxtField.textField.name = "chat";
                chatTxtField.textField.isFocus = true;
                chatTxtField.isShow = true;
            }
            else if (v_666d890e67 == Input.Keys.ENTER)
            {
                if (cmdDie.isShow)
                {
                    cmdDie.PerformAction();
                }
                else if (!C_22ff7b969a.me.m_848e599ccb())
                {
                    m_3d084eb5ff();
                }
            }
            else if (v_666d890e67 == Input.Keys.F1)
            {
                // ShowMenu();
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabInventory.type);
                screenManager.panel.m_30e852c0f7();
            }
            else if (v_666d890e67 == Input.Keys.SPACE)
            {
                m_65a3b3c53c();
            }
            else if (v_666d890e67 == Input.Keys.A)
            {
                C_a7c56f31b9.m_1e95e9d357(0, -1);
            }
            else if (v_666d890e67 == Input.Keys.RIGHT)
            {
                isAutoPlay = false;
                auto = 0;
                C_22ff7b969a.me.currentMovePoint = null;
                C_22ff7b969a.isMoveLeft = false;
                C_22ff7b969a.isMoveRight = true;
            }
            else if (v_666d890e67 == Input.Keys.LEFT)
            {
                isAutoPlay = false;
                auto = 0;
                C_22ff7b969a.me.currentMovePoint = null;
                C_22ff7b969a.isMoveRight = false;
                C_22ff7b969a.isMoveLeft = true;
            }
            else if (v_666d890e67 == Input.Keys.UP)
            {
                isAutoPlay = false;
                auto = 0;
                C_22ff7b969a.me.currentMovePoint = null;
                C_22ff7b969a.isMoveDown = false;
                C_22ff7b969a.isMoveUp = true;
            }
            else if (v_666d890e67 == Input.Keys.DOWN)
            {
                isAutoPlay = false;
                auto = 0;
                C_22ff7b969a.me.currentMovePoint = null;
                C_22ff7b969a.isMoveDown = true;
                C_22ff7b969a.isMoveUp = false;
            }
            else if (v_666d890e67 == Input.Keys.M)
            {
                C_a7c56f31b9.m_83c465fd7e(3);
            }
            else if (v_666d890e67 == Input.Keys.F2 || v_666d890e67 == Input.Keys.TAB)
            {
                C_22ff7b969a.me.m_b619ffaff3();
            }
            else if (v_666d890e67 == Input.Keys.NUM_1)
            {
                m_6130b09207(1);
            }
            else if (v_666d890e67 == Input.Keys.NUM_2)
            {
                m_6130b09207(2);
            }
            else if (v_666d890e67 == Input.Keys.NUM_3)
            {
                m_6130b09207(3);
            }
            else if (v_666d890e67 == Input.Keys.NUM_4)
            {
                m_6130b09207(4);
            }
            else if (v_666d890e67 == Input.Keys.NUM_5)
            {
                m_6130b09207(5);
            }
            else if (v_666d890e67 == Input.Keys.Q)
            {
                m_e7f4d78e8a();
                if (C_22ff7b969a.me.itemFocus != null)
                {
                    m_050b35a96c();
                }
            }
            else if (v_666d890e67 == Input.Keys.S)
            {
                boolean v_d7fb8b2240 = true;
                for (int i = 0; i < players.Count(); i++)
                {
                    if (players.Get(i).typePk == 3 || (players.Get(i).bag != null && players.Get(i).bag.id == 0))
                    {
                        v_d7fb8b2240 = false;
                        C_22ff7b969a.me.m_4c8b04de07(players.Get(i));
                        break;
                    }
                }
                if (v_d7fb8b2240)
                {
                    for (int i = 0; i < monsters.Count(); i++)
                    {
                        if (monsters.Get(i) instanceof C_dce4d91bda)
                        {
                            C_22ff7b969a.me.m_4c8b04de07(monsters.Get(i));
                            break;
                        }
                    }
                }
            }
                /* else if (ServerManager.instance.isLocal)
                 {
                     if (keyCode == KeyCode.T)
                     {
                         Player.me.SetSkillPaint(SkillManager.instance.paints[45]);
                     }
                     else if (keyCode == KeyCode.J)
                     {
                         Waypoint waypoint = findWayPoint(0);
                         if (waypoint != null)
                         {
                             Player.me.x = (waypoint.maxX + waypoint.minX) / 2;
                             Player.me.y = waypoint.maxY;
                         }
                     }
                     else if (keyCode == KeyCode.L)
                     {
                         Waypoint waypoint = findWayPoint(1);
                         if (waypoint != null)
                         {
                             Player.me.x = (waypoint.maxX + waypoint.minX) / 2;
                             Player.me.y = waypoint.maxY;
                         }
                     }
                     else if (keyCode == KeyCode.K)
                     {
                         Waypoint waypoint = findWayPoint(2);
                         if (waypoint != null)
                         {
                             Player.me.x = (waypoint.maxX + waypoint.minX) / 2;
                             Player.me.y = waypoint.maxY;
                         }
                     }
                 }*/
        }
    }

    private void m_6130b09207(int v_eebc7d3a44)
    {
        int v_eaafbb9908 = 5;
        int index = indexChangeSkill * v_eaafbb9908 + v_eebc7d3a44;

        if (index >= 0 && index < keySkills.length && keySkills[index].skill != null)
        {
            m_9a11fee44a(keySkills[index].skill);
        }
    }

    public C_fe7687c151 findWayPoint(int type)
    {
        for (C_fe7687c151 v_6bbc2f86c8 : Map.waypoints)
        {
            if (v_6bbc2f86c8.type == type)
            {
                return v_6bbc2f86c8;
            }
        }
        return null;
    }

    private C_aa912bb9b3 m_c7639bc101(int px, int py)
    {
        C_aa912bb9b3 focus = null;
        int num = 0;

        C_2f74640b42<C_aa912bb9b3> v_291b2af36a = new C_2f74640b42<>();
        if (C_22ff7b969a.isSelectMonster)
        {
            for (C_d91bd453f1 e : monsters){
                v_291b2af36a.Add(e);
            }
        }
        if (C_22ff7b969a.isSelectNpc)
        {
            for (C_13d6061729 e : npcs){
                v_291b2af36a.Add(e);
            }
        }
        if (C_22ff7b969a.isSelectItemMap)
        {
            for (C_0104442951 e : itemMaps){
                v_291b2af36a.Add(e);
            }
        }
        for (C_22ff7b969a player : players)
        {
            if ((C_22ff7b969a.isSelectEnemy && C_22ff7b969a.me.m_1b2595ecee(player)) || (C_22ff7b969a.isSelectPlayer && !C_22ff7b969a.isSelectEnemy))
            {
                v_291b2af36a.Add(player);
            }
        }
        for (int i = 0; i < v_291b2af36a.Count(); i++)
        {
            int x = v_291b2af36a.Get(i).x;
            int y = v_291b2af36a.Get(i).y;
            int w = v_291b2af36a.Get(i).w;
            int h = v_291b2af36a.Get(i).h;
            if (px >= x - cmx - w / 2 && px <= x - cmx + w / 2 && py <= y - cmy && py >= y - cmy - h)
            {
                if (focus == null)
                {
                    focus = v_291b2af36a.Get(i);
                    num = Math.abs(px - x) + Math.abs(py - y);
                }
                else
                {
                    int dis = Math.abs(px - x) + Math.abs(py - y);
                    if (dis < num)
                    {
                        focus = v_291b2af36a.Get(i);
                        num = dis;
                    }
                }
                if (focus instanceof C_13d6061729)
                {
                    return focus;
                }
            }
        }
        return focus;
    }

    private void m_45e166a252()
    {
        if (cmx != cmxTo || cmy != cmyTo)
        {
            cmvx = cmxTo - cmx << 2;
            cmvy = cmyTo - cmy << 2;
            cmdx += cmvx;
            cmx += cmdx >> 4;
            cmdx &= 15;
            cmdy += cmvy;
            cmy += cmdy >> 4;
            cmdy &= 15;
        }
        if (!C_19d3544ad4.IsDragCam && !C_22ff7b969a.me.isSpaceship)
        {
            m_44451e8480(C_22ff7b969a.me.x, C_22ff7b969a.me.y);
        }
    }

    public void onDragCame(int x, int y)
    {
        int dx = C_19d3544ad4.PointerClickX - x;
        int dy = C_19d3544ad4.PointerClickY - y;
        C_d52334bc0e.instance.gameScreen.cmxTo += dx;
        C_d52334bc0e.instance.gameScreen.cmyTo += dy;
        C_19d3544ad4.PointerClickX = x;
        C_19d3544ad4.PointerClickY = y;
        clampCam();
    }

    private void clampCam()
    {
        if (cmxTo < 30)
            cmxTo = 30;
        if (cmxTo > Map.width - screenManager.w - 30)
            cmxTo = Map.width - screenManager.w - 30;
        if (cmyTo < 0)
            cmyTo = 0;
        if (cmyTo > Map.height - screenManager.h)
            cmyTo = Map.height - screenManager.h;
    }

    public void m_44451e8480(int x, int y)
    {
        cmxTo = x - screenManager.w / 2;
        if (cmxTo < 30)
        {
            cmxTo = 30;
        }
        if (cmxTo > Map.width - screenManager.w - 30)
        {
            cmxTo = Map.width - screenManager.w - 30;
        }
        cmyTo = y - screenManager.h * 5 / 7;
        if (cmyTo < 0)
        {
            cmyTo = 0;
        }
        if (cmyTo > Map.height - screenManager.h)
        {
            cmyTo = Map.height - screenManager.h;
        }
    }

    public void m_a0e0abbc0c()
    {
        C_22ff7b969a.isLoadingMap = false;
        C_a7c56f31b9.m_b1726375a8();
        super.m_a0e0abbc0c();
    }

    public C_22ff7b969a m_149eb8d0f9(int playerId)
    {
        for (C_22ff7b969a player : players)
        {
            if (player.id == playerId)
            {
                return player;
            }
        }
        return null;
    }

    public C_13d6061729 m_1a27d2bd2b(int npcId)
    {
        for (C_13d6061729 v_c233a787a9 : npcs)
        {
            if (v_c233a787a9.template.id == npcId)
            {
                return v_c233a787a9;
            }
        }
        return null;
    }

    public C_d91bd453f1 m_7bb03ee768(int v_7f247fc8f8)
    {
        for (C_d91bd453f1 v_cbe4580185 : monsters)
        {
            if (v_cbe4580185.id == v_7f247fc8f8)
            {
                return v_cbe4580185;
            }
        }
        return null;
    }

    public C_dce4d91bda m_3c91f5055f()
    {
        for (C_d91bd453f1 v_cbe4580185 : monsters)
        {
            if (v_cbe4580185 instanceof C_dce4d91bda)
            {
                return (C_dce4d91bda)v_cbe4580185;
            }
        }
        return null;
    }

    public void m_27a685c3d8(String text)
    {
        if (chatTxtField.textField.m_76c80bba0e() == null || chatTxtField.textField.m_76c80bba0e().equals(C_2851929e80.Empty) || text.equals(C_2851929e80.Empty) || text == null)
        {
            chatTxtField.Close();
            return;
        }
        if (C_86e622d440.instance.isLocal)
        {
            if (text.startsWith("y "))
            {
                try
                {
                    C_22ff7b969a.me.y = Integer.parseInt(text.split(" ")[1]);
                }
                catch (Exception ex)
                {
                    C_c1ab3d310e.m_0a0c2016d4(ex);
                }
            }
        }
        if (chatTxtField.name.equals("Chat"))
        {
            C_a7c56f31b9.chat(text);
            chatTxtField.Close();
            return;
        }
    }

    public void m_dd1bd2bea9(String title, C_2f74640b42<String> menu, C_13d6061729 v_c233a787a9)
    {
        C_2f74640b42<C_24715ca426> v_12b407495e = new C_2f74640b42<>();
        for (int i = 0; i < menu.Count(); i++)
        {
            v_12b407495e.Add(new C_24715ca426(menu.Get(i), this, 5, v_c233a787a9 == null ? 9 : v_c233a787a9.template.id));
        }
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e, title, v_c233a787a9 == null ? 0 : v_c233a787a9.template.avatar);
    }

    public void m_65a3b3c53c()
    {
        if (C_2851929e80.m_2f44611abc() - cmdBean.lastTimeUseBean < 10000)
        {
            return;
        }
        for (int i = 0; i < C_22ff7b969a.me.itemsBag.Count(); i++)
        {
            if (C_22ff7b969a.me.itemsBag.Get(i) != null && C_22ff7b969a.me.itemsBag.Get(i).template.type == 19)
            {
                cmdBean.lastTimeUseBean = C_2851929e80.m_2f44611abc();
                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, i);
                C_8a16424191.eatPeans();
                return;
            }
        }
    }

    public void m_be24e1749d(int v_438ce17f9f, Object p)
    {
        switch (v_438ce17f9f)
        {
            case 1:
            {
                cmdDie.isShow = false;
                m_da6cd2cd7b();
                break;
            }
            case 2:
            {
                cmdDie.isShow = true;
                break;
            }
            case 3:
            {
                C_a7c56f31b9.returnFromDie();
                break;
            }
            case 4:
            {
                C_a7c56f31b9.liveFormDie();
                break;
            }
            case 5:
            {
                C_a7c56f31b9.instance.m_938b5423ed((int)p, C_19d3544ad4.menu.indexSelect);
                break;
            }
            case 6:
            {
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabInventory.type);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 7:
            {
                m_8cee2c3317();
                break;
            }
            case 8:
            {
                m_703eded855();
                break;
            }
            case 9:
            {
                // tin nhan
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabChatGlobal.type);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 10:
            {
                m_91687bde87();
                // thoat game
                break;
            }
            case 11:
            {
                // show task
                screenManager.panel.m_3c645f0aed(4);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 12:
            {
                // bang hoi
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_b51320a311(-1, -1, null);
                break;
            }
            case 13:
            {
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabTeam.type);
                screenManager.panel.m_30e852c0f7();
                // nhom
                break;
            }
            case 14:
            {
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.instance.m_08c6aa6e71(C_a7c56f31b9.FRIEND_ACTION_SHOW, -1, null);
                // ban be
                break;
            }
            case 15:
            {
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_9e72bbf165(C_a7c56f31b9.ENEMY_ACTION_SHOW, -1);
                // ke thu
                break;
            }
            case 16:
            {
                // trang thai pk
                //ShowMenuFlag();
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabFlag.type);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 17:
            {
                // Khu vuc
                C_a7c56f31b9.m_83c465fd7e(3);


                break;
            }
            case 18:
            {
                // chat
                chatTxtField.name = "Chat";
                chatTxtField.textField.name = "chat";
                chatTxtField.textField.isFocus = true;
                chatTxtField.isShow = true;
                break;
            }
            case 19:
            {
                // menu
                // isMenuOpen = !isMenuOpen;
                // screenManager.panel.SetType(TabPanel.tabMenu.type);
                // screenManager.panel.Show();
                m_3b6820a7b0();
                break;
            }
            case 20:
            {
                // change focus
                C_22ff7b969a.me.m_b619ffaff3();
                break;
            }
            case 21:
            {
                // use pean
                m_65a3b3c53c();
                break;
            }
            case 22:
            {
                // skill special
                break;
            }
            case 23:
            {
                // do fire
                if (!C_22ff7b969a.me.m_848e599ccb())
                {
                    m_3d084eb5ff();
                }
                break;
            }
            case 24:
            {
                m_9003d55467();
                break;
            }
            case 25:
            {
                // xem thong tin
                C_a7c56f31b9.m_1ff0538198((int)p);
                break;
            }
            case 26:
            {
                // moi vao nhom
                C_a7c56f31b9.m_7d907de799(0, (int)p);
                break;
            }
            case 27:
            {
                // chat rieng
                C_22ff7b969a player = (C_22ff7b969a)p;
                screenManager.panel.m_9bfb28f12d(player);
                break;
            }
            case 28:
            {
                // giao dich
                C_a7c56f31b9.m_0cb0e135b2(0, (int)p, -1, -1);
                break;
            }
            case 29:
            {
                // ti thi
                C_a7c56f31b9.soloActions((int)p);
                break;
            }
            case 30:
            {
                // cuu sat
                break;
            }
            case 31:
            {
                C_a7c56f31b9.instance.m_08c6aa6e71(C_a7c56f31b9.FRIEND_ACTION_ADD, (int)p, null);
                // ket ban
                break;
            }
            case 32:
            {
                // change flag
                int type = (int)p;
                if (type < 2)
                {
                    C_a7c56f31b9.changePk(0, type - 1);
                }
                else
                {
                    C_a7c56f31b9.changePk(1, type - 1);
                }
                break;
            }
            case 33:
            {

                break;
            }
            case 34:
            {
                // moi vao bang
                C_a7c56f31b9.m_b51320a311(0, (int)p, null);
                break;
            }
            case 35:
            {
                // cài đặt
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabSetting.type);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 36:
            {
                // nap tien
                C_d5b16f76be.m_f3801ffae6("https://huyenthoairongthan.com.vn/profile");
                break;
            }
            case 37:
            {
                if (keySkills[(int)p].skill != null)
                {
                    m_9a11fee44a(keySkills[(int)p].skill);
                }
                break;
            }
            case 38:
            {
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_83c465fd7e(3);
                break;
            }
            // case 39:
            //     {
            //         // gift
            //         InfoDlg.ShowWait();
            //         Service.MissionAction(-1, -1);
            //         break;
            //     }
            case 40:
            {
                // hoạt động trong game
                C_a7c56f31b9.m_83c465fd7e(-1);
                break;
            }
            case 41:
            {
                boolean v_d7fb8b2240 = false;
                for (int i = 0; i < C_22ff7b969a.me.itemsBag.Count(); i++)
                {
                    C_02a89de396 item = C_22ff7b969a.me.itemsBag.Get(i);
                    if (item != null && (item.template.id == 84 || item.template.id == 85))
                    {
                        v_d7fb8b2240 = true;
                        C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, i);
                        break;
                    }
                }
                if (!v_d7fb8b2240)
                {
                    C_b5511762f1.addInfo("Không tìm thấy Capsule trong túi đồ", 0);
                }
                break;
            }
            case 42:
            {
                if (isAutoFindMob)
                {
                    auto = 0;
                    isAutoFindMob = false;
                    isAutoPlay = false;
                    C_b5511762f1.addInfo("Đã tắt auto", 0);
                }
                else
                {
                    for (C_02a89de396 item : C_22ff7b969a.me.itemsBag)
                    {
                        if (item != null && item.template.id == 92)
                        {
                            boolean v_d7fb8b2240 = false;
                            for (C_92db69fc0e v_09642ed4da : C_22ff7b969a.me.effects)
                            {
                                if (v_09642ed4da instanceof C_e27ef2caa5)
                                {
                                    C_e27ef2caa5 v_cb178e83e3 = (C_e27ef2caa5)v_09642ed4da;
                                    if (v_cb178e83e3.template.id == 14)
                                    {
                                        v_d7fb8b2240 = true;
                                        break;
                                    }
                                }
                            }
                            if (!v_d7fb8b2240 && item.m_1df0f1adac(24) > 0)
                            {
                                C_7b29a43588.instance.m_b0b504788a("Bạn có muốn sử dụng " + item.template.name + " không?", new C_a99e28ac79("Có", this, 43, 0), new C_a99e28ac79("Không", this, 43, 1));
                                return;
                            }
                            break;
                        }
                    }
                    isAutoFindMob = true;
                    isAutoPlay = true;
                    C_b5511762f1.addInfo("Đã bật auto", 1);
                }
                break;
            }
            case 43:
            {
                C_7b29a43588.instance.dialog.Close();
                int type = (int)p;
                if (type == 0)
                {
                    for (C_02a89de396 item : C_22ff7b969a.me.itemsBag)
                    {
                        if (item != null && item.template.id == 92)
                        {
                            boolean v_d7fb8b2240 = false;
                            for (C_92db69fc0e v_09642ed4da : C_22ff7b969a.me.effects)
                            {
                                if (v_09642ed4da instanceof C_e27ef2caa5)
                                {
                                    C_e27ef2caa5 v_cb178e83e3 = (C_e27ef2caa5)v_09642ed4da;
                                    if (v_cb178e83e3.template.id == 14)
                                    {
                                        v_d7fb8b2240 = true;
                                        break;
                                    }
                                }
                            }
                            if (!v_d7fb8b2240 && item.m_1df0f1adac(24) > 0)
                            {
                                C_a7c56f31b9.m_6d0657c65c(C_a7c56f31b9.ACTION_USE_ITEM, item.indexUI);
                            }
                            break;
                        }
                    }
                }
                isAutoFindMob = true;
                isAutoPlay = true;
                C_b5511762f1.addInfo("Đã bật auto", 1);
                break;
            }
            case 44:
            {
                C_d52334bc0e.instance.panel.m_3c645f0aed(C_6dfb2aae24.tabInventory.type);
                C_d52334bc0e.instance.panel.m_30e852c0f7();
                break;
            }
            // case 45:
            //     {
            //         InfoDlg.ShowWait();
            //         Service.ClanAction(-1, -1, null);
            //         break;
            //     }
            case 46:
            {
                C_d52334bc0e.instance.panel.m_3c645f0aed(C_6dfb2aae24.tabChatGlobal.type);
                C_d52334bc0e.instance.panel.m_30e852c0f7();
                break;
            }
            // case 47:
            //     {
            //         ShowMenuOption();
            //         break;
            //     }
            case 48:
            {
                int action = (int)p;
                if (action == -1)
                {
                    C_7b29a43588.instance.dialog.m_f27374bb26("Bạn có chắc chắn muốn thoát game không?", new C_a99e28ac79("Có", this, 48, 0), null, new C_a99e28ac79("Không", C_7b29a43588.instance, 1, null));
                }
                else
                {
                    m_91687bde87();
                }
                break;
            }
            // case 49:
            //     {
            //         screenManager.panel.SetType(4);
            //         screenManager.panel.Show();
            //         break;
            //     }
            case 50:
            {
                C_a7c56f31b9.m_83c465fd7e(47);
                break;
            }
            // case 51:
            //     {
            //         Service.instance.ViewLucky();
            //         break;
            //     }
            // case 52:
            //     {
            //         Service.instance.ConsignmentAction(-1, -1, -1, -1, -1);
            //         break;
            //     }
            // case 53:
            //     {
            //         Service.instance.ViewTop();
            //         break;
            //     }
            case 54:
            {
                // change skill
                indexChangeSkill++;
                if (indexChangeSkill >= (keySkills.length / 5))
                {
                    indexChangeSkill = 0;
                }
                break;
            }
            case 55:
            {
                screenManager.panel.m_3c645f0aed(C_6dfb2aae24.tabTask.type);
                screenManager.panel.m_30e852c0f7();
                break;
            }
            case 56:
            {
                if (C_22ff7b969a.me.task == null)
                {
                    break;
                }

                C_777a6df75a v_36402be50b = C_22ff7b969a.me.task.subTasks.Get(C_22ff7b969a.me.task.index);
                if (v_36402be50b == null || v_36402be50b.mapId < 0)
                {
                    C_b5511762f1.addInfo("Nhiệm vụ này không có map đích", 0);
                    break;
                }

                autoTaskTargetMapId = v_36402be50b.mapId;
                autoTaskNpcId = v_36402be50b.npcId;
                isAutoTaskMoveToNpc = false;

                if (Map.mapId == v_36402be50b.mapId)
                {
                    m_279eeb6529(v_36402be50b.mapId);
                    break;
                }

                C_a7c56f31b9.instance.m_700ef48d4f();
                break;
            }
        }
    }

    public void m_3b6820a7b0()
    {
        C_19d3544ad4.menuBar.m_30e852c0f7();
        // screenManager.panel.SetType(0);
        // screenManager.panel.Show();
    }

    public void m_8cee2c3317()
    {
        C_2f74640b42<C_24715ca426> v_12b407495e  = new C_2f74640b42<>();
        v_12b407495e.Add(new C_24715ca426("Nhiệm vụ", this, 11, null));
        v_12b407495e.Add(new C_24715ca426("Hoạt động trong game", this, 40, null));
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e);
    }

    public void m_703eded855()
    {
        C_2f74640b42<C_24715ca426> v_12b407495e  = new C_2f74640b42<>();
        v_12b407495e.Add(new C_24715ca426("Mã bảo vệ", this, 50, null));
        v_12b407495e.Add(new C_24715ca426("Tổ đội", this, 13, null));
        v_12b407495e.Add(new C_24715ca426("Bạn bè", this, 14, null));
        v_12b407495e.Add(new C_24715ca426("Kẻ thù", this, 15, null));
        v_12b407495e.Add(new C_24715ca426("Trạng thái PK", this, 16, null));
        v_12b407495e.Add(new C_24715ca426("Cài đặt", this, 35, null));
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e);
    }

    public void m_9f90b5c2be()
    {
        C_2f74640b42<C_24715ca426> v_12b407495e  = new C_2f74640b42<>();
        for (int i = 0; i < strFlags.length; i++)
        {
            v_12b407495e.Add(new C_24715ca426(strFlags[i], this, 32, i));
        }
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e);
    }

    public void m_9b88e8065b()
    {
        C_2f74640b42<C_24715ca426> v_12b407495e  = new C_2f74640b42<>();
        v_12b407495e.Add(new C_24715ca426("Thông tin", this, 36, null));
        v_12b407495e.Add(new C_24715ca426("Thành viên", this, 37, null));
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e);
    }

    public void m_9003d55467()
    {
        C_2f74640b42<C_24715ca426> v_12b407495e  = new C_2f74640b42<>();
        v_12b407495e.Add(new C_24715ca426("Xem thông tin", this, 25, C_22ff7b969a.me.playerFocus.id));
        v_12b407495e.Add(new C_24715ca426("Mời vào tổ đội", this, 26, C_22ff7b969a.me.playerFocus.id));
        if (C_22ff7b969a.me.clan != null && C_22ff7b969a.me.clan.roleId < 2 && C_22ff7b969a.me.playerFocus.clan == null)
        {
            v_12b407495e.Add(new C_24715ca426("Mời vào bang hội", this, 34, C_22ff7b969a.me.playerFocus.id));
        }
        v_12b407495e.Add(new C_24715ca426("Nhắn tin\n" + C_22ff7b969a.me.playerFocus.name, screenManager.panel, 35, C_22ff7b969a.me.playerFocus));
        if (C_22ff7b969a.me.level >= 10)
        {
            v_12b407495e.Add(new C_24715ca426("Giao dịch", this, 28, C_22ff7b969a.me.playerFocus.id));
        }
        if (C_22ff7b969a.me.level >= 5)
        {
            v_12b407495e.Add(new C_24715ca426("Thách đấu", this, 29, C_22ff7b969a.me.playerFocus.id));
        }
        //menus.Add(new CmdMenu("Cừu sát", this, 30, Player.me.playerFocus.id));
        v_12b407495e.Add(new C_24715ca426("Kết bạn", this, 31, C_22ff7b969a.me.playerFocus.id));
        C_19d3544ad4.m_4ac98cbd3d(v_12b407495e);
    }

    private void m_da6cd2cd7b()
    {
        C_2f74640b42<C_24715ca426> menu  = new C_2f74640b42<>();
        menu.Add(new C_24715ca426(C_f59fe6739a.DIES[1], this, 2, null));
        menu.Add(new C_24715ca426(C_f59fe6739a.DIES[2], this, 3, null));
        menu.Add(new C_24715ca426(C_f59fe6739a.DIES[3], this, 4, null));
        C_19d3544ad4.m_4ac98cbd3d(menu);
    }

    public static C_ad1b886588 m_6280d033a6(int id)
    {
        for (C_ad1b886588 m : messageTimes){
            if (m != null && m.id == id){
                return m;
            }
        }
        return null;
    }

    public void m_050b35a96c()
    {
        if (C_22ff7b969a.me.itemFocus == null)
        {
            return;
        }
        C_22ff7b969a.me.dir = C_22ff7b969a.me.x > C_22ff7b969a.me.itemFocus.x ? (-1) : 1;
        if (Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.itemFocus.x) > 50 || Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.itemFocus.y) > 50)
        {
            C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.itemFocus.x, C_22ff7b969a.me.itemFocus.y);
        }
        else
        {
            C_a7c56f31b9.instance.m_050b35a96c(C_22ff7b969a.me.itemFocus.id);
        }
    }

    public boolean m_53ce20bc31(C_d91bd453f1 monster)
    {
        if (monster == null)
        {
            return false;
        }
        return !monster.m_848e599ccb();
    }

    public void m_9a11fee44a(C_846732284d skill)
    {
        if (C_22ff7b969a.me.isBlind || C_22ff7b969a.me.isChocolate || C_22ff7b969a.me.isBindByAmulet)
        {
            return;
        }
        if (skill == null)
        {
            return;
        }
        if (C_22ff7b969a.me.skillPaint != null)
        {
            return;
        }
        if (C_22ff7b969a.me.dart != null)
        {
            return;
        }
        if (C_22ff7b969a.me.mySkill != skill)
        {
            C_22ff7b969a.me.mySkill = skill;
        }
        if (C_22ff7b969a.me.m_1fc0a156ce())
        {
            C_22ff7b969a.me.vx = 0;
            C_22ff7b969a.me.vy = 0;
            if (C_22ff7b969a.me.m_6ac397873d())
            {
                C_22ff7b969a.me.m_1d58860155();
            }
        }
        else if (C_22ff7b969a.me.monsterFocus != null || C_22ff7b969a.me.playerFocus != null)
        {
            if (C_22ff7b969a.me.monsterFocus != null)
            {
                C_22ff7b969a.me.dir = (C_22ff7b969a.me.x < C_22ff7b969a.me.monsterFocus.x) ? 1 : -1;
                if (C_22ff7b969a.me.monsterFocus.m_848e599ccb())
                {
                    return;
                }
            }
            if (C_22ff7b969a.me.playerFocus != null)
            {
                C_22ff7b969a.me.dir = (C_22ff7b969a.me.x < C_22ff7b969a.me.playerFocus.x) ? 1 : -1;
            }
            m_65821b8b94();
        }
    }

    public void m_27a685c3d8(String name, C_2f74640b42<C_44fa36fcc2> textFields)
    {
    }

    public void m_3d084eb5ff()
    {
        C_fe7687c151 v_6bbc2f86c8 = C_22ff7b969a.me.m_94bd7a0998();
        if (v_6bbc2f86c8 != null && v_6bbc2f86c8.type == 2)
        {
            C_a7c56f31b9.instance.m_b29fef798d();
            C_22ff7b969a.isLockKey = true;
            C_22ff7b969a.isChangingMap = true;
            C_9ea9b939e7.m_9e9ddb7e71();
            return;
        }
        if (C_22ff7b969a.me.mySkill != keySkills[0].skill)
        {
            //Service.instance.SelectSkill(keySkills[0].skill.template.id);
            C_22ff7b969a.me.mySkill = keySkills[0].skill;
        }
        if (C_22ff7b969a.me.npcFocus == null && C_22ff7b969a.me.itemFocus == null)
        {
            long v_eea32ca69b = C_2851929e80.m_2f44611abc();
            if (C_22ff7b969a.me.monsterFocus != null)
            {
                isAutoPlay = true;
            }
            if (auto == 0)
            {
                if (v_eea32ca69b - lastTimeFire < 1500 && (C_22ff7b969a.me.monsterFocus != null || (C_22ff7b969a.me.playerFocus != null && C_22ff7b969a.me.m_1b2595ecee(C_22ff7b969a.me.playerFocus))))
                {
                    auto = 10;
                }
            }
            else
            {
                auto = 0;
            }
            lastTimeFire = v_eea32ca69b;
        }
        m_65821b8b94();
    }

    public void m_65821b8b94()
    {
        if (C_22ff7b969a.me.m_848e599ccb())
        {
            return;
        }
        C_22ff7b969a.me.vx = 0;
        C_22ff7b969a.me.vy = 0;
        if (m_9bf95fe966() && C_22ff7b969a.me.m_6ac397873d())
        {
            C_22ff7b969a.me.m_1d58860155();
        }
    }

    public boolean m_9bf95fe966()
    {
        if (chatTxtField.isShow || C_19d3544ad4.clientInput.isShow)
        {
            return false;
        }
        if (C_9ea9b939e7.isLock || C_22ff7b969a.isLockKey)
        {
            return false;
        }
        if (C_22ff7b969a.me.itemFocus != null)
        {
            m_050b35a96c();
            return false;
        }
        if (C_22ff7b969a.me.isBlind || C_22ff7b969a.me.isChocolate || C_22ff7b969a.me.isBindByAmulet)
        {
            return false;
        }
        if (C_22ff7b969a.me.mySkill != null && C_22ff7b969a.me.mySkill.template.type == 1)
        {
            if (C_22ff7b969a.me.mySkill.template.id == C_01cc0c9484.THAI_DUONG_HA_SAN)
            {
                if (C_22ff7b969a.me.playerFocus != null)
                {
                    return C_22ff7b969a.me.m_1b2595ecee(C_22ff7b969a.me.playerFocus);
                }
                return true;
            }
            return C_22ff7b969a.me.m_6ac397873d();
        }
        if (C_22ff7b969a.me.skillPaint != null || (C_22ff7b969a.me.monsterFocus == null && C_22ff7b969a.me.npcFocus == null && C_22ff7b969a.me.playerFocus == null && C_22ff7b969a.me.itemFocus == null))
        {
            return false;
        }
        if (C_22ff7b969a.me.monsterFocus != null)
        {
            if (!m_53ce20bc31(C_22ff7b969a.me.monsterFocus))
            {
                return false;
            }
            if (C_22ff7b969a.me.mySkill == null)
            {
                return false;
            }
            if (C_22ff7b969a.me.mySkill.template.id == C_01cc0c9484.TRI_THUONG)
            {
                return false;
            }
            if (!C_22ff7b969a.me.m_6ac397873d())
            {
                return false;
            }
            if (C_22ff7b969a.me.x < C_22ff7b969a.me.monsterFocus.x)
            {
                C_22ff7b969a.me.dir = 1;
            }
            else
            {
                C_22ff7b969a.me.dir = -1;
            }
            int disX = Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.monsterFocus.x);
            int v_ed68f7a0b5 = Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.monsterFocus.y);
            C_22ff7b969a.me.vx = 0;
            if (disX <= C_22ff7b969a.me.mySkill.m_2be89b0fa1() && v_ed68f7a0b5 <= C_22ff7b969a.me.mySkill.m_9b5b100df2())
            {
                if (C_22ff7b969a.me.mySkill.template.id == 11)
                {
                    return true;
                }
                if (C_22ff7b969a.me.mySkill.template.id == 10)
                {
                    return false;
                }
                if (v_ed68f7a0b5 > disX && Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.monsterFocus.y) > 30 && C_22ff7b969a.me.monsterFocus.template.type == 2)
                {
                    C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.x + C_22ff7b969a.me.dir, C_22ff7b969a.me.monsterFocus.y);
                    return false;
                }
                int num = 60;
                boolean v_d7fb8b2240 = false;
                if (C_22ff7b969a.me.mySkill.m_2be89b0fa1() > 150)
                {
                    num = 60;
                }
                boolean v_04b50c0075 = false;
                if (Map.m_e83343874a(C_22ff7b969a.me.x, C_22ff7b969a.me.y + 3))
                {
                    int v_a0e97a3a25 = ((C_22ff7b969a.me.x > C_22ff7b969a.me.monsterFocus.x) ? 1 : (-1));
                    if (!Map.m_e83343874a(C_22ff7b969a.me.monsterFocus.x + num * v_a0e97a3a25, C_22ff7b969a.me.y + 3))
                    {
                        v_04b50c0075 = true;
                    }
                }
                if (disX <= num && !v_04b50c0075)
                {
                    if (disX >= 90)
                    {
                        int v_448f40c02b = ((C_22ff7b969a.me.x <= C_22ff7b969a.me.monsterFocus.x) ? (-num) : num);
                        C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.x + v_448f40c02b, C_22ff7b969a.me.y);
                        return false;
                    }
                    if (C_22ff7b969a.me.x > C_22ff7b969a.me.monsterFocus.x)
                    {
                        C_22ff7b969a.me.x = C_22ff7b969a.me.monsterFocus.x + num + (v_d7fb8b2240 ? 90 : 0);
                        C_22ff7b969a.me.dir = -1;
                    }
                    else
                    {
                        C_22ff7b969a.me.x = C_22ff7b969a.me.monsterFocus.x - num - (v_d7fb8b2240 ? 90 : 0);
                        C_22ff7b969a.me.dir = 1;
                    }
                    C_a7c56f31b9.instance.m_c52e6e996a();
                }
                return true;
            }
            int v_af3ea3a5e0 = (C_22ff7b969a.me.mySkill.m_2be89b0fa1() - 60) * ((C_22ff7b969a.me.x > C_22ff7b969a.me.monsterFocus.x) ? 1 : (-1));
            if (disX <= C_22ff7b969a.me.mySkill.m_2be89b0fa1())
            {
                v_af3ea3a5e0 = 0;
            }
            C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.monsterFocus.x + v_af3ea3a5e0, C_22ff7b969a.me.monsterFocus.y);
            return false;
        }
        if (C_22ff7b969a.me.npcFocus != null)
        {
            if (C_22ff7b969a.me.x < C_22ff7b969a.me.npcFocus.x)
            {
                C_22ff7b969a.me.npcFocus.dir = -1;
            }
            else
            {
                C_22ff7b969a.me.npcFocus.dir = 1;
            }
            int disX = Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.npcFocus.x);
            int v_ed68f7a0b5 = Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.npcFocus.y);
            if (disX < 200)
            {
                if (tMenuDelay == 0)
                {
                    tMenuDelay = 50;
                    C_9ea9b939e7.m_9e9ddb7e71();
                    C_a7c56f31b9.instance.m_c52e6e996a();
                    C_a7c56f31b9.m_83c465fd7e(C_22ff7b969a.me.npcFocus.template.id);
                }
            }
            else
            {
                int v_8e25c5d8d2 = (20 + C_2851929e80.r.m_b8937570f2(20)) * ((C_22ff7b969a.me.x > C_22ff7b969a.me.npcFocus.x) ? 1 : (-1));
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.npcFocus.x + v_8e25c5d8d2, C_22ff7b969a.me.npcFocus.y + 18);
            }
            return false;
        }
        if (C_22ff7b969a.me.playerFocus != null)
        {
            if (C_22ff7b969a.me.x < C_22ff7b969a.me.playerFocus.x)
            {
                C_22ff7b969a.me.dir = 1;
            }
            else
            {
                C_22ff7b969a.me.dir = -1;
            }
            int v_3a1137231b = Math.abs(C_22ff7b969a.me.x - C_22ff7b969a.me.playerFocus.x);
            int v_81c08b5349 = Math.abs(C_22ff7b969a.me.y - C_22ff7b969a.me.playerFocus.y);
            if (C_22ff7b969a.me.m_1b2595ecee(C_22ff7b969a.me.playerFocus))
            {
                if (C_22ff7b969a.me.mySkill == null)
                {
                    return false;
                }
                if (!C_22ff7b969a.me.m_6ac397873d())
                {
                    return false;
                }
                C_22ff7b969a.me.vx = 0;
                if (v_3a1137231b <= C_22ff7b969a.me.mySkill.m_2be89b0fa1() && v_81c08b5349 <= C_22ff7b969a.me.mySkill.m_9b5b100df2())
                {
                    if (C_22ff7b969a.me.mySkill.template.id == C_01cc0c9484.THAI_DUONG_HA_SAN)
                    {
                        return true;
                    }
                    int v_2fe67d4dab = 60;
                    if (C_22ff7b969a.me.mySkill.m_2be89b0fa1() > 150)
                    {
                        v_2fe67d4dab = 100;
                    }
                    boolean v_209acdaea5 = false;
                    if (Map.m_e83343874a(C_22ff7b969a.me.x, C_22ff7b969a.me.y + 3))
                    {
                        int v_494eac0676 = ((C_22ff7b969a.me.x > C_22ff7b969a.me.playerFocus.x) ? 1 : (-1));
                        if (!Map.m_e83343874a(C_22ff7b969a.me.playerFocus.x + v_2fe67d4dab * v_494eac0676, C_22ff7b969a.me.y + 3))
                        {
                            v_209acdaea5 = true;
                        }
                    }
                    if (v_3a1137231b <= v_2fe67d4dab && !v_209acdaea5)
                    {
                        if (C_22ff7b969a.me.x > C_22ff7b969a.me.playerFocus.x)
                        {
                            C_22ff7b969a.me.x = C_22ff7b969a.me.playerFocus.x + v_2fe67d4dab;
                            C_22ff7b969a.me.dir = -1;
                        }
                        else
                        {
                            C_22ff7b969a.me.x = C_22ff7b969a.me.playerFocus.x - v_2fe67d4dab;
                            C_22ff7b969a.me.dir = 1;
                        }
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                    return true;
                }
                int v_8c5baecee3 = (C_22ff7b969a.me.mySkill.m_2be89b0fa1() - 60) * ((C_22ff7b969a.me.x > C_22ff7b969a.me.playerFocus.x) ? 1 : (-1));
                if (v_3a1137231b <= C_22ff7b969a.me.mySkill.m_2be89b0fa1())
                {
                    v_8c5baecee3 = 0;
                }
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.playerFocus.x + v_8c5baecee3, C_22ff7b969a.me.playerFocus.y);
                return false;
            }
            if (v_3a1137231b < 60 && v_81c08b5349 < 40)
            {
                if (!C_22ff7b969a.me.playerFocus.isDisciple && !C_22ff7b969a.me.playerFocus.isBoss)
                {
                    cmdQues.x = C_22ff7b969a.me.playerFocus.x;
                    cmdQues.y = C_22ff7b969a.me.playerFocus.y - C_22ff7b969a.me.playerFocus.h - cmdQues.h - 50;
                    cmdQues.isShow = true;
                }
            }
            else
            {
                int v_252eaa2c00 = (20 + C_2851929e80.r.m_b8937570f2(20)) * ((C_22ff7b969a.me.x > C_22ff7b969a.me.playerFocus.x) ? 1 : (-1));
                C_22ff7b969a.me.currentMovePoint = new C_a81bbd924a(C_22ff7b969a.me.playerFocus.x + v_252eaa2c00, C_22ff7b969a.me.playerFocus.y);
            }
            return false;
        }
        return true;
    }

}
