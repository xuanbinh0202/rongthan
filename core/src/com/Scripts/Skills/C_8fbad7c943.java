package com.Scripts.Skills;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;

public class C_8fbad7c943 {

    public C_17f62f81cc template;
    public C_2f74640b42<Integer> paramNormal = new C_2f74640b42<>();
    public C_2f74640b42<Integer> paramUpgrade = new C_2f74640b42<>();

    public String m_bc7f09dc08(int level, int v_987b9cd519) {
        int param = m_1df0f1adac(level, v_987b9cd519);
        if (template.id == 40 || template.id == 41) {
            return template.name.replace("#", ((float) param / 100) + "");
        }
        return template.name.replace("#", C_2851929e80.m_bd1197958c(param));
    }

    public int m_1df0f1adac(int level, int v_987b9cd519) {
        if (level == 0) {
            return paramNormal.Get(0);
        }
        if (v_987b9cd519 > 0) {
            if (v_987b9cd519 > paramUpgrade.Count()) {
                return paramUpgrade.Get(paramUpgrade.Count() - 1);
            }
            return paramUpgrade.Get(v_987b9cd519 - 1);
        }
        if (level > paramNormal.Count()) {
            return paramNormal.Get(paramNormal.Count() - 1);
        }
        return paramNormal.Get(level - 1);
    }
}
