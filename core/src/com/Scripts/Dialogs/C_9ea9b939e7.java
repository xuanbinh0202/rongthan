package com.Scripts.Dialogs;

import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_d52334bc0e;

public class C_9ea9b939e7
{
    public static boolean isShow;

    private static String title;

    private static String subtitle;

    public static int delay;

    public static boolean isLock;

    public static int x;

    public static int y;

    public static int w;

    public static int h;

    static
    {
        w = 360;
        h = 120;
        x = (C_19d3544ad4.w - w) / 2;
        y = 15;
    }

    public static void m_30e852c0f7(String title, String subtitle, int delay)
    {
        if (title != null)
        {
            isShow = true;
            C_9ea9b939e7.title = title;
            C_9ea9b939e7.subtitle = subtitle;
            C_9ea9b939e7.delay = delay;
        }
    }

    public static void m_9e9ddb7e71()
    {
        m_30e852c0f7(C_f59fe6739a.PLEASEWAIT, null, 1000);
        isLock = true;
    }

    public static void Paint(C_a97feab23d g)
    {
        if (isShow && (!isLock || delay <= 4990))
        {

            if (isLock)
            {
                C_d52334bc0e.instance.m_3883f4f4a7(g);
                return;
            }
            g.m_d217a1c998(0, 0.5f);
            g.m_6391a24dcf(x, y, w, h, 16);

            int v_871a53353c = C_7cc051e905.text_big_white.m_831f5eb1fe();

            if (subtitle != null)
            {
                int v_a55bac245f = y + (h - 2 * v_871a53353c) / 2;
                C_7cc051e905.text_big_white.m_c444e8768f(g, title, x + w / 2, v_a55bac245f + 2, 2);
                C_7cc051e905.text_big_white.m_c444e8768f(g, subtitle, x + w / 2, v_a55bac245f + v_871a53353c, 2);
            }
            else
            {
                C_7cc051e905.text_big_white.m_c444e8768f(g, title, x + w / 2, y + (h - v_871a53353c) / 2, 2);
            }
        }
    }

    public static boolean m_ee54cb56b8()
    {
        return isShow && isLock;
    }

    public static void Update()
    {
        if (delay > 0)
        {
            delay--;
            if (delay == 0)
            {
                m_3d629a3fde();
            }
        }
    }

    public static void m_3d629a3fde()
    {
        title = C_2851929e80.Empty;
        subtitle = null;
        isLock = false;
        delay = 0;
        isShow = false;
    }
}