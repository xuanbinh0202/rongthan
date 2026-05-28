package com.Scripts.Commands;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Skills.C_846732284d;

public class C_e0060ff81a extends C_a99e28ac79 {
    public static C_05bd58bbbc imgBgr;

    public static C_05bd58bbbc imgBgrClick;

    public static C_05bd58bbbc imgCooldown;

    public C_846732284d skill;

    static {
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/Skills/img_skill_bgr");
        imgBgrClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/Skills/img_skill_bgr_click");
        imgCooldown = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/Skills/img_skill_cooldown");
    }

    public C_e0060ff81a() {
        isShow = true;
        anchor = C_e21e0cb3e3.VCENTER_HCENTER;
        w = imgBgr.m_07a912561e();
        h = imgBgr.m_831f5eb1fe();
    }

    public void Paint(C_a97feab23d g) {
        if (isClick) {
            g.m_ce36af8041(imgBgrClick, x, y, anchor);
        } else {
            g.m_ce36af8041(imgBgr, x, y, anchor);
        }

        if (skill != null) {
            //skill.Paint(g, x + 17, y + 14);
            C_26cac87e5f.instance.m_e54fff262e(g, skill.m_f847f42b6e(), x, y, 0, C_e21e0cb3e3.VCENTER_HCENTER);
            if (skill.isPaintCanNotUse) {
                g.m_ce36af8041(imgCooldown, x, y + 1, C_e21e0cb3e3.VCENTER_HCENTER);
                try {
                    long num = skill.timeCanUse - C_2851929e80.m_2f44611abc();
                    if (num > 10000L) {
                        C_7cc051e905.text_yellow.m_c444e8768f(g, C_2851929e80.m_bd1197958c(num).split("\\.")[0], x, y - 12, 2);
                    } else if (num > 1000L) {
                        C_7cc051e905.text_yellow.m_c444e8768f(g, C_2851929e80.m_bd1197958c(num).substring(0, 3), x, y - 12, 2);
                    } else if (num > 0) {
                        String s = String.format("%02d", num).substring(0, 2);
                        C_7cc051e905.text_yellow.m_c444e8768f(g, "0." + s, x, y - 12, 2);
                    }
                } catch (Exception ex) {
                    C_c1ab3d310e.m_0a0c2016d4(ex);
                }
            }
            return;
        }
    }
}