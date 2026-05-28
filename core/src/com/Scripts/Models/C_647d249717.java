package com.Scripts.Models;

import com.Scripts.Commands.C_a0e57c1897;
import com.Scripts.Cores.C_2f74640b42;

public class C_647d249717 {
    public int id;

    public String name;

    public int roleId;

    public String slogan;

    public String notification;

    public String createTime;

    public long exp;

    public int level;

    public C_2f74640b42<String> histories = new C_2f74640b42<>();

    public C_2f74640b42<C_a0e57c1897> members = new C_2f74640b42<>();

    public int maxMember;

    public long maxExp;

    public long coin;

    public String m_ec58aef3ed() {
        return this.name;
    }

    public String m_f5848ae71a() {
        return this.slogan;
    }

    public String m_9492811bef() {
        return this.notification;
    }

    public String m_8dc4fc1825() {
        return this.createTime;
    }

    public long m_cfb40e37ff() {
        return this.exp;
    }

    public C_2f74640b42<C_a0e57c1897> m_c3fd8ed08f() {
        return this.members;
    }

    public C_2f74640b42<String> m_2e467a4bec() {
        return this.histories;
    }

    public int m_2a096dbe70() {
        return this.level;
    }

    public void m_da9d00af1c(int id) {
        this.id = id;
    }

    public void m_3735585ae9(String name) {
        this.name = name;
    }

    public void m_949c01873d(int roleId) {
        this.roleId = roleId;
    }

    public void m_c290603c04(String slogan) {
        this.slogan = slogan;
    }

    public void m_5f2f36f2f1(String notification) {
        this.notification = notification;
    }

    public void m_f6ebba6124(String createTime) {
        this.createTime = createTime;
    }

    public void m_e2bb92b362(long exp) {
        this.exp = exp;
    }

    public void m_02076408c2(C_2f74640b42<C_a0e57c1897> v_2f7108b212) {
        this.members = v_2f7108b212;
    }

    public void m_1b9e79570d(C_2f74640b42<String> histories) {
        this.histories = histories;
    }

    public void m_4c027898c5(int level) {
        this.level = level;
    }

    public int m_8894219f74() {
        return this.maxMember;
    }

    public void m_fbf179e630(int maxPlayer) {
        this.maxMember = maxPlayer;
    }

    public long m_223df53cab() {
        return this.maxExp;
    }

    public void m_8d29a73b17(long maxExp) {
        this.maxExp = maxExp;
    }
}