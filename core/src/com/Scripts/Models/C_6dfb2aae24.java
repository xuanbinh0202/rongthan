package com.Scripts.Models;

import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public class C_6dfb2aae24 extends C_a99e28ac79 {
    public String name;

    public int type;

    public static C_6dfb2aae24 tabInventory;

    public static C_6dfb2aae24 tabSkill;

    public static C_6dfb2aae24 tabTask;

    public static C_6dfb2aae24 tabTaskOrther;

    public static C_6dfb2aae24 tabArea;

    public static C_6dfb2aae24 tabUpgrade;

    public static C_6dfb2aae24 tabShop;

    public static C_6dfb2aae24 tabTeam;

    public static C_6dfb2aae24 tabFriend;

    public static C_6dfb2aae24 tabEnemy;

    public static C_6dfb2aae24 tabClanMember;

    public static C_6dfb2aae24 tabClanInfo;

    public static C_6dfb2aae24 tabChatGlobal;

    public static C_6dfb2aae24 tabChatPlayer;

    public static C_6dfb2aae24 tabChatClan;

    public static C_6dfb2aae24 tabChatTeam;

    public static C_6dfb2aae24 tabMapSpaceship;

    public static C_6dfb2aae24 tabTrade;

    public static C_6dfb2aae24 tabBox;

    public static C_6dfb2aae24 tabTop;

    public static C_6dfb2aae24 tabSetting;

    public static C_6dfb2aae24 tabAchievement;

    public static C_6dfb2aae24 tabNotification;

    public static C_6dfb2aae24 tabDisciple;

    public static C_6dfb2aae24 tabViewPlayer;

    public static C_6dfb2aae24 tabFlag;

    public static C_6dfb2aae24 tabChatServer;

    public static C_6dfb2aae24 tabMiniGame;

    public static C_6dfb2aae24 tabReward;

    public static C_6dfb2aae24 tabGift;

    public static C_6dfb2aae24 tabPlayerInMap;

    public static C_6dfb2aae24 tabSettingFocus;

    public static C_6dfb2aae24 tabPet;

    public static C_6dfb2aae24 tabIntrinsic;

    public static C_6dfb2aae24 tabPickMe;

    public static C_6dfb2aae24 tabLucky;


    public C_6dfb2aae24() {

    }

    public C_6dfb2aae24(String name, int type) {
        this.name = name;
        this.type = type;
    }

    static {
        tabInventory = new C_6dfb2aae24("Trang bị", 0);
        tabSkill = new C_6dfb2aae24("Kỹ năng", 1);
        tabUpgrade = new C_6dfb2aae24("Cường hóa", 2);
        tabShop = new C_6dfb2aae24("Cửa hàng", 3);
        tabTask = new C_6dfb2aae24("Chính tuyến", 4);
        tabTaskOrther = new C_6dfb2aae24("Phụ tuyến", 5);
        tabArea = new C_6dfb2aae24("Khu vực", 6);
        tabFriend = new C_6dfb2aae24("Bạn bè", 7);
        tabEnemy = new C_6dfb2aae24("Kẻ thù", 8);
        tabTop = new C_6dfb2aae24("Bảng XH", 9);
        tabMapSpaceship = new C_6dfb2aae24("Điểm đến", 10);
        tabAchievement = new C_6dfb2aae24("Thành tựu", 11);
        tabNotification = new C_6dfb2aae24("Thông báo", 12);
        tabTeam = new C_6dfb2aae24("Tổ đội", 13);
        tabChatGlobal = new C_6dfb2aae24("Thế giới", 14);
        tabChatClan = new C_6dfb2aae24("Bang hội", 15);
        tabChatTeam = new C_6dfb2aae24("Tổ đội", 16);
        tabChatPlayer = new C_6dfb2aae24("Tin nhắn", 17);
        tabTrade = new C_6dfb2aae24("Giao dịch", 18);
        tabClanInfo = new C_6dfb2aae24("Thông tin", 19);
        tabClanMember = new C_6dfb2aae24("Thành viên", 20);
        tabViewPlayer = new C_6dfb2aae24("Thông tin", 21);
        tabSetting = new C_6dfb2aae24("Cài đặt", 22);
        tabFlag = new C_6dfb2aae24("PK", 23);
        tabChatServer = new C_6dfb2aae24("Thông báo", 24);
        tabMiniGame = new C_6dfb2aae24("Quản trò", 25);
        tabDisciple = new C_6dfb2aae24("Đệ tử", 26);
        tabReward = new C_6dfb2aae24("Quà tặng", 27);
        tabGift = new C_6dfb2aae24("Nhiệm vụ", 28);
        tabPlayerInMap = new C_6dfb2aae24("Danh sách", 29);
        tabSettingFocus = new C_6dfb2aae24("Mục tiêu", 30);
        tabPet = new C_6dfb2aae24("Thú nuôi", 31);
        tabIntrinsic = new C_6dfb2aae24("Bản năng", 32);
        tabPickMe = new C_6dfb2aae24("Chọn ai đây", 33);
        tabLucky = new C_6dfb2aae24("Ô may mắn", 34);
    }

    public void Paint(C_a97feab23d g, boolean v_fcb7d942e7) {
        if (isClick) {
            g.m_ce36af8041(imageClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
        }
        if (v_fcb7d942e7) {
            C_7cc051e905.text_white.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_white.m_831f5eb1fe()) / 2 + 4, 2);
        } else {
            C_7cc051e905.text_grey.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_grey.m_831f5eb1fe()) / 2 + 2, 2);
        }
    }
}