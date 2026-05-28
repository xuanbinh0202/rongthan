package com.Scripts.Models;

import com.Scripts.Commands.C_8e13f130e8;
import com.Scripts.Cores.C_2f74640b42;

public class C_cd30cff525 {
    public int id;

    public int status;

    public C_2f74640b42<C_8e13f130e8> members = new C_2f74640b42<>();

    public String m_60908d21fe() {
        if (status == 0) {
            return "Không khóa";
        }
        if (status == 1) {
            return "Đã khóa";
        }
        return "Tự động duyệt";
    }
}
