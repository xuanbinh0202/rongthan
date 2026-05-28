package com.Scripts.Entites.ItemMaps;

import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Items.C_0d3a5508fa;
import com.Scripts.Models.Map;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_d52334bc0e;

public class C_0104442951 extends C_aa912bb9b3
{
    public C_0d3a5508fa template;

    public int xEnd;

    public int yEnd;

    public int vx;

    public int vy;

    public static C_05bd58bbbc imgLight= C_19d3544ad4.m_641c80751b("imgLight.png");

    public int playerId;

    public C_0104442951()
    {
        status = C_4a15c1199c.NONE;
    }

    public void Paint(C_a97feab23d g)
    {
        if (C_19d3544ad4.gameTick % 20 < 10)
        {
            g.m_ce36af8041(imgLight, x, y - h / 2 - 20, C_e21e0cb3e3.VCENTER_HCENTER);
        }

        C_26cac87e5f.instance.m_e54fff262e(g, template.iconId, x, y - 20, 0, C_e21e0cb3e3.BOTTOM_HCENTER);

        if (C_22ff7b969a.me.itemFocus != null && C_22ff7b969a.me.itemFocus.equals(this))
        {
            g.m_ce36af8041(C_cc9dce58d5.imgSelect, x, y - h - 35, 3);
        }
        for (C_92db69fc0e v_f71e7025d1 : effects)
        {
            v_f71e7025d1.Paint(g);
        }
    }

    public void m_a44374a9a2(int xEnd, int yEnd)
    {
        this.xEnd = xEnd;
        this.yEnd = yEnd;
        vx = xEnd - x >> 2;
        vy = yEnd - y >> 2;
        status = C_4a15c1199c.REMOVE;
    }

    @Override
    public void Update()
    {
        super.m_b2a51ba69d();
        if (status == C_4a15c1199c.REMOVE && x == xEnd && y == yEnd)
        {
            C_d52334bc0e.instance.gameScreen.itemMaps.Remove(this);
            if (C_22ff7b969a.me.itemFocus != null && C_22ff7b969a.me.itemFocus.equals(this))
            {
                C_22ff7b969a.me.itemFocus = null;
            }
            return;
        }
        if (vx == 0)
        {
            x = xEnd;
        }
        if (vy == 0)
        {
            y = yEnd;
        }
        if (x != xEnd)
        {
            x += vx;
            if ((vx > 0 && x > xEnd) || (vx < 0 && x < xEnd))
            {
                x = xEnd;
            }
        }
        if (y != yEnd)
        {
            y += vy;
            if ((vy > 0 && y > yEnd) || (vy < 0 && y < yEnd))
            {
                y = yEnd;
            }
        }
        if (status != C_4a15c1199c.REMOVE && !Map.m_e83343874a(x, y))
        {
            y += 8;
            if (y % 8 != 0)
            {
                y -= y % 8;
            }
            yEnd = y;
        }
    }

    public void m_0cd6e7b880()
    {
        C_26cac87e5f.instance.m_394630e8d7(template.iconId);
        try
        {
            h = C_26cac87e5f.instance.images.Get(template.iconId).m_831f5eb1fe();
            w = C_26cac87e5f.instance.images.Get(template.iconId).m_07a912561e();
        }
        catch (Exception ex)
        {
            h = 50;
            w = 50;
        }
    }
}
