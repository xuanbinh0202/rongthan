package com.Scripts.Models;

import com.Scripts.Cores.C_2f74640b42;

public class C_e38290fbae
{
    public C_2f74640b42<C_30bfa29e76> startDarts = new C_2f74640b42<>();

    public C_2f74640b42<Integer> midDarts = new C_2f74640b42<>();

    public C_2f74640b42<Integer> endDarts = new C_2f74640b42<>();

    public int dx;

    public int dy;

    public C_e38290fbae()
    {
    }

    public C_e38290fbae m_8c9765c718()
    {
        C_e38290fbae dart = new C_e38290fbae();

        dart.dx = dx;
        dart.dy = dy;
        dart.startDarts.AddRange(startDarts);
        dart.endDarts.AddRange(endDarts);
        dart.midDarts.AddRange(midDarts);

        return dart;
    }
}
