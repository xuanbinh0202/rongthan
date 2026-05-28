package com.Scripts.Frames;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_1beaec1009
{
    public int id;
    public C_2f74640b42<Integer> icons = new C_2f74640b42<>();
    public int dxFly;
    public int dyFly;
    public int delay;
    public long updateTime;
    public int tick;
    public boolean isFly;
    public long updateTimeFly;
    public int xFly;
    public int yFly;
    public boolean isFlying;
    public int num;

    public void Update(long v_95cfc8f508)
    {
        try
        {
            if (v_95cfc8f508 - updateTime > delay)
            {
                if (tick < icons.Count() - 1)
                {
                    tick++;
                }
                else
                {
                    tick = 0;
                }
                updateTime = v_95cfc8f508;
            }
            if (isFly)
            {
                if (isFlying)
                {
                    updateTimeFly = v_95cfc8f508;
                    num++;
                    int width = 100;
                    if (num < width)
                    {
                        yFly++;
                        xFly = 200 - m_b166836b21(yFly);
                    }
                    else if (num < width * 2)
                    {
                        yFly--;
                        xFly = m_b166836b21(yFly);
                    }
                    else if (num < width * 3)
                    {
                        yFly--;
                        xFly = m_b166836b21(yFly);
                    }
                    else if (num < width * 4)
                    {
                        yFly++;
                        xFly = 200 - m_b166836b21(yFly);
                    }
                    if (num >= width * 4)
                    {
                        isFlying = false;
                        xFly = 0;
                        yFly = 0;
                    }
                }
                else if (v_95cfc8f508 - updateTimeFly > 3000)
                {
                    isFlying = true;
                    xFly = 0;
                    yFly = 0;
                    num = 0;
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }

    }

    public void Paint(C_a97feab23d g, C_22ff7b969a player)
    {
        int dx = 0;
        if (isFly)
        {
            dx -= 50;
        }
        if (player.body != null && player.body.icon == player.body.template.fly)
        {
            C_26cac87e5f.instance.m_e54fff262e(g, icons.Get(tick), player.x + dxFly * player.dir + player.dx * player.dir + xFly * player.dir + dx * player.dir, player.y + dyFly + player.dy + yFly * player.dir, player.dir == 1 ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
        }
        else
        {
            C_26cac87e5f.instance.m_e54fff262e(g, icons.Get(tick), player.x - player.dx * player.dir + xFly * player.dir + dx * player.dir, player.y + 2 * player.dy + yFly * player.dir, player.dir == 1 ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
        }
    }

    public int m_b166836b21(int x)
    {
        double height = 200;
        double width = 100;
        double num = (double)x;
        return (int)(Math.sqrt(height * height * (1 - x * x / (width * width))));
    }
}