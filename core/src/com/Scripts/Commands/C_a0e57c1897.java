package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_a0e57c1897 extends C_a99e28ac79 {
    public int index;

    public String name;

    public String description;

    public int diamond;

    public int param;

    public int maxParam;

    public boolean isReceive;

    public int playerId;

    public int roleId;

    public int gender;

    public int sex;

    public long power;

    public int point;

    public int pointDay;

    public String joinTime;

    public boolean isOnline;

    public C_a0e57c1897(C_e925b2220a actionListener, int action, Object p) {
        this.image = C_8060f2da14.imgBgrAchivement;
        this.imageClick = C_8060f2da14.imgBgrAchivement;
        this.imageFocus = C_8060f2da14.imgBgrAchivement;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        int v_d2e09199fb = 0;
        if (isClick) {
            v_d2e09199fb += 5;
            g.m_ce36af8041(C_8060f2da14.imgClanMemberClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgClanMember : C_8060f2da14.imgClanMemberFocus, x, y);
        }
        C_7cc051e905 v_75409334c4 = C_7cc051e905.text_white;
        C_7cc051e905 v_7c5a6fd391 = C_7cc051e905.text_green;
        C_7cc051e905 v_dd4853e529 = C_7cc051e905.text_white;
        if (isClick) {
            v_7c5a6fd391 = C_7cc051e905.text_mini_green;
            v_75409334c4 = C_7cc051e905.text_mini_white;
            v_dd4853e529 = C_7cc051e905.text_mini_white;
        }
        int dis = 5;
        int v_3fde7e7c55 = v_75409334c4.m_831f5eb1fe();
        int v_a3c696b2b0 = y + (h - v_3fde7e7c55 * 2 - dis) / 2;
        String v_9eea10a513 = "";
        if (roleId == 0) {
            v_9eea10a513 = "Bang chủ: ";
        } else if (roleId == 1) {
            v_9eea10a513 = "Bang phó: ";
        }
        g.m_ce36af8041(C_8060f2da14.imgGender[gender], x + 15 + v_d2e09199fb, y + 15, 0);
        String name = v_9eea10a513 + this.name + " - " + "Lv" + C_22ff7b969a.m_2a096dbe70(power) + ": " + C_2851929e80.m_61731449d4(power) + " sm";
        if (isOnline) {
            v_7c5a6fd391.m_c444e8768f(g, name, x + 15 + C_8060f2da14.imgGender[index].m_07a912561e() + 15 + v_d2e09199fb, v_a3c696b2b0, 0);
        } else {
            v_75409334c4.m_c444e8768f(g, name, x + 15 + C_8060f2da14.imgGender[index].m_07a912561e() + 15 + v_d2e09199fb, v_a3c696b2b0, 0);
        }
        v_dd4853e529.m_c444e8768f(g, "Thành tích: " + point + " (ngày: " + pointDay + ")", x + 15 + C_8060f2da14.imgGender[index].m_07a912561e() + 15 + v_d2e09199fb, v_a3c696b2b0 + v_3fde7e7c55 + dis, 0);
    }
}