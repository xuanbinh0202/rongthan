package com.Scripts.Sounds;

import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.IOs.C_e4b8f6ee35;

public class C_8cd067c951
{
    public static C_8cd067c951 instance = new C_8cd067c951();

    public boolean isPlay;

    public C_0a98f7f7c1<Integer, Sound> sounds;

    public C_8cd067c951()
    {
        sounds = new C_0a98f7f7c1<>();
    }

    public void Init()
    {
        isPlay = C_e4b8f6ee35.m_242dfece3e("isPlaySound") != 0;
    }


}
