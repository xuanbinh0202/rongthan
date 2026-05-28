package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Networks.C_9dc619471b;
import com.Scripts.Networks.C_86e622d440;

public class C_330b4f9dad extends C_dba850d58b implements C_e925b2220a
{
    public C_2f74640b42<C_a99e28ac79> servers;

      public C_330b4f9dad(C_d52334bc0e screenManager)
    {
        super(screenManager);
        servers = new C_2f74640b42<>();
    }

    public void Init()
    {
        servers.Clear();
        int count = C_86e622d440.instance.servers.Count();
        for (int i = 0; i < count; i++)
        {
            C_9dc619471b v_58077d5a13 = C_86e622d440.instance.servers.Get(i);
            servers.Add(new C_a99e28ac79(v_58077d5a13.name, this, 1, i));
        }
        int v_bda3bb3d66 = Math.min(count, 3);
        int x = (C_d52334bc0e.instance.w - v_bda3bb3d66 * servers.Get(0).w - (count - 1) * 20) / 2;
        int y = (C_d52334bc0e.instance.h - servers.Get(0).h * (count / 3 + 1) - 10 * count / 3) / 2;
        for (int i = 0; i < count; i++)
        {
            servers.Get(i).x = x + (servers.Get(i).w + 20) * (i % 3);
            servers.Get(i).y = y + (servers.Get(i).h + 10) * (i / 3);
        }
    }

    public void m_a0e0abbc0c()
    {
        Init();
        super.m_a0e0abbc0c();
        C_8a16424191.playSoundBgr();
    }

    public void KeyPress(int v_8f0a269d57)
    {
    }

    public void Paint(C_a97feab23d g)
    {
        C_d52334bc0e.instance.m_2f3eee8b52(g);
        if (!C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow)
        {
            for (int i = 0; i < servers.Count(); i++)
            {
                servers.Get(i).Paint(g);
            }
        }
    }

    public void PointerClicked(int x, int y)
    {
        for (int i = 0; i < servers.Count(); i++)
        {
            if (servers.Get(i).PointerClicked(x, y))
            {
                return;
            }
        }
    }

    public void PointerMove(int x, int y)
    {
        for (int i = 0; i < servers.Count(); i++)
        {
            if (servers.Get(i).PointerMove(x, y))
            {
                return;
            }
        }
    }

    public void PointerReleased(int x, int y)
    {
        for (int i = 0; i < servers.Count(); i++)
        {
            if (servers.Get(i).PointerReleased(x, y))
            {
                return;
            }
        }
    }

    public void Update()
    {

    }

    public void m_be24e1749d(int actionId, Object p)
    {
        if (actionId == 1)
        {
            int index = (int)p;
            if (C_86e622d440.instance.indexServer == index && C_86e622d440.instance.session.m_24016c492c())
            {
                if (C_d52334bc0e.instance.currentScreen instanceof C_330b4f9dad)
                {
                    C_d52334bc0e.instance.loginScreen.m_a0e0abbc0c();
                }
            }
            else
            {
                if (C_86e622d440.instance.session.m_24016c492c())
                {
                    C_86e622d440.instance.session.Close();
                }
                C_e4b8f6ee35.m_ce4ce3bde7("index_server", index);
                C_86e622d440.instance.indexServer = index;
                C_86e622d440.instance.m_44c984e6ee();
            }
        }
    }

}