package com.Scripts.Models;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;

public class C_fbd273b1e5
{
    public int id;

    public int type;

    public int planetId;

    public String name;

    public int row;

    public int column;

    public String data;

    public int[][] datas;

    public C_2f74640b42<Integer> imgsBgr = new C_2f74640b42<>();

    public int[][] colorsBgr = new int[4][3];


    public C_05bd58bbbc imgBgr;

    public int bgrId;

    public C_fbd273b1e5()
    {

    }

    public String m_72aee255a6()
    {
        if (planetId == 0)
        {
            return "Trái đất";
        }
        if (planetId == 1)
        {
            return "Namek";
        }
        if (planetId == 2)
        {
            return "Sayain";
        }
        return "Kì bí";
    }
}
