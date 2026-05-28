package com.Scripts.Effects;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.Map;
import com.Scripts.Models.C_e21e0cb3e3;

public class C_064f9a4162 extends C_92db69fc0e
{
    public C_e881af25e9 effectImage;

    public int x;

    public int y;

    public int speedX;

    public int speedY;

    public long timeUpdatePosistion;

     public C_064f9a4162(int v_cc8cfcf007, int x, int y, int speedX, int speedY)
    {
        effectImage = C_3759554887.instance.effectImages.Get(v_cc8cfcf007);
        this.x = x;
        this.y = y;
        this.speedX = speedX;
        this.speedY = speedY;
    }

    public boolean IsClear()
    {
        return y < -200 || y > Map.height + 200 || x < -200 || x > Map.width + 200;
    }

    public void Paint(C_a97feab23d g)
    {
        C_26cac87e5f.instance.m_e54fff262e(g, effectImage.icons.Get(tick), x, y, 0, C_e21e0cb3e3.VCENTER_HCENTER);
    }

    public void Update()
    {
        long v_47a50ab466 = C_2851929e80.m_2f44611abc();
        if (timeUpdatePosistion == 0)
        {
            timeUpdatePosistion = v_47a50ab466;
        }
        else if (v_47a50ab466 - timeUpdatePosistion > 10)
        {
            timeUpdatePosistion = v_47a50ab466;
            x += speedX;
            y += speedY;
        }
        if (currentTick == 0)
        {
            currentTick = v_47a50ab466;
        }
        else if (v_47a50ab466 - currentTick > effectImage.delay)
        {
            if (tick < effectImage.icons.Count() - 1)
            {
                tick++;
            }
            else
            {
                tick = 0;
            }
            currentTick = v_47a50ab466;
        }
    }

}