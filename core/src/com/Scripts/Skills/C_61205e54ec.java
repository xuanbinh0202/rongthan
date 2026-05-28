package com.Scripts.Skills;

import com.Scripts.Cores.C_2f74640b42;

public class C_61205e54ec
{
    public int id;

    public C_2f74640b42<C_e18252d67c> info = new C_2f74640b42<>();

    public int index;

    public boolean isFly;// runrime

    public int dxFly;

    public int dyFly;

    public long updateTime;// runrime

    public C_61205e54ec m_8c9765c718()
    {
        C_61205e54ec skillPaint = new C_61205e54ec();
        skillPaint.id = id;
        skillPaint.info = new C_2f74640b42<>();
        for (C_e18252d67c v_3f572fb98f : info)
        {
            C_e18252d67c v_53cbce6f32 = new C_e18252d67c();
            v_53cbce6f32.sound = v_3f572fb98f.sound;
            v_53cbce6f32.dart = v_3f572fb98f.dart;
            v_53cbce6f32.action.AddRange(v_3f572fb98f.action);
            for (C_112cdf85f3 v_5eaee7d88e : v_3f572fb98f.effects)
            {
                C_112cdf85f3 v_9faaebd1b1 = new C_112cdf85f3();
                v_9faaebd1b1.loop = v_5eaee7d88e.loop;
                v_9faaebd1b1.effectInfo = v_5eaee7d88e.effectInfo;
                v_53cbce6f32.effects.Add(v_9faaebd1b1);
            }
            v_53cbce6f32.timeOut = v_3f572fb98f.timeOut;
            skillPaint.info.Add(v_53cbce6f32);
        }
        skillPaint.dxFly = dxFly;
        skillPaint.dyFly = dyFly;
        skillPaint.isFly = isFly;
        return skillPaint;
    }
}