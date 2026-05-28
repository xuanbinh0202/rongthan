package com.Scripts.Models;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_d52334bc0e;

public class Map {

    public static int mapId;

    public static int type;

    public static int planetId;

    public static int areaId;

    public static byte size = 72;

    public static int column;

    public static int row;

    public static int width; // column * size

    public static int height; // row * size

    public static int[][] maps;

    public static C_2f74640b42<C_fe7687c151> waypoints = new C_2f74640b42<>();

    public static C_05bd58bbbc[] imgMaps;

    public static C_05bd58bbbc bong = C_19d3544ad4.m_641c80751b("imgBong.png");

    public static String data;

    public static String name;

    public static C_0a98f7f7c1<Integer, C_05bd58bbbc> imgBgrs = new C_0a98f7f7c1<>("imgBgrs");

    public static C_fbd273b1e5 template;

    public static int cmxMini;

    public static int cmyMini;

    public static C_0a98f7f7c1<Integer, C_fbd273b1e5> mapTemplates = new C_0a98f7f7c1<>();

    public static C_2f74640b42<C_4f34731485> backGrounds = new C_2f74640b42<>();

    public static int[] SHOCK_X = new int[]{9, -9, 9, -9};

    public static int[] SHOCK_Y = new int[]{9, -9, -9, 9};

    public static long updateTime;

    public static void Init() {
    }

    public static void paint(C_a97feab23d g) {
        if (C_22ff7b969a.isLoadingMap) {
            return;
        }

        if (template.imgsBgr.Get(0) != -1) {
            g.m_d217a1c998(template.colorsBgr[0][0], template.colorsBgr[0][1], template.colorsBgr[0][2]);
            g.m_6391a24dcf(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
            if (!C_26cac87e5f.instance.isLowGraphic) {
                int wB = 0;
                C_05bd58bbbc v_2beef9672b = imgBgrs.Get(template.imgsBgr.Get(0));
                while (wB < C_19d3544ad4.w && v_2beef9672b != null) {
                    g.m_ce36af8041(v_2beef9672b, wB, C_19d3544ad4.h / 5 * 4, C_e21e0cb3e3.BOTTOM_LEFT);
                    wB += v_2beef9672b.m_07a912561e();
                }

                g.m_d217a1c998(template.colorsBgr[1][0], template.colorsBgr[1][1], template.colorsBgr[1][2]);
                g.m_6391a24dcf(0, C_19d3544ad4.h / 5 * 4, C_19d3544ad4.w, C_19d3544ad4.h / 5);

                int hB = C_19d3544ad4.h - (C_d52334bc0e.instance.gameScreen.cmy >> 1) / 2;
                wB = 0 - (C_d52334bc0e.instance.gameScreen.cmx >> 2);
                C_05bd58bbbc v_efa6394a8a = imgBgrs.Get(template.imgsBgr.Get(1));
                while (wB < C_19d3544ad4.w && v_efa6394a8a != null) {
                    g.m_ce36af8041(v_efa6394a8a, wB, hB, C_e21e0cb3e3.BOTTOM_LEFT);
                    wB += v_efa6394a8a.m_07a912561e();
                }

                if (hB < C_19d3544ad4.h) {
                    g.m_d217a1c998(template.colorsBgr[2][0], template.colorsBgr[2][1], template.colorsBgr[2][2]);
                    g.m_6391a24dcf(0, hB, C_19d3544ad4.w, C_19d3544ad4.h - hB);
                }

                hB = C_19d3544ad4.h - (C_d52334bc0e.instance.gameScreen.cmy >> 1) / 2 + C_19d3544ad4.h / 5;
                wB = 0 - (C_d52334bc0e.instance.gameScreen.cmx >> 1);
                C_05bd58bbbc v_c183944c46 = imgBgrs.Get(template.imgsBgr.Get(2));
                while (wB < C_19d3544ad4.w && v_c183944c46 != null) {
                    g.m_ce36af8041(v_c183944c46, wB, hB, C_e21e0cb3e3.BOTTOM_LEFT);
                    wB += v_c183944c46.m_07a912561e();
                }

                if (hB < C_19d3544ad4.h) {
                    g.m_d217a1c998(template.colorsBgr[3][0], template.colorsBgr[3][1], template.colorsBgr[3][2]);
                    g.m_6391a24dcf(0, hB, C_19d3544ad4.w, C_19d3544ad4.h - hB);
                }
            }
        }

        if (C_df178e1a02.tShock > 0) {
            g.m_ce36af8041(template.imgBgr, -C_d52334bc0e.instance.gameScreen.cmx + SHOCK_X[C_df178e1a02.tShock % SHOCK_X.length], -C_d52334bc0e.instance.gameScreen.cmy + SHOCK_Y[C_df178e1a02.tShock % SHOCK_Y.length]);
        } else {
            g.m_ce36af8041(template.imgBgr, -C_d52334bc0e.instance.gameScreen.cmx, -C_d52334bc0e.instance.gameScreen.cmy);
        }

        g.m_f6cf0ddff8(-C_d52334bc0e.instance.gameScreen.cmx, -C_d52334bc0e.instance.gameScreen.cmy);

        long v_a1274e83ae = C_2851929e80.m_2f44611abc();
        if (v_a1274e83ae - updateTime > 100) {
            updateTime = v_a1274e83ae;
            for (int i = 0; i < backGrounds.Count(); i++) {
                C_4f34731485 v_ee114ac857 = backGrounds.Get(i);
                v_ee114ac857.index++;
            }
        }
        for (int i = 0; i < backGrounds.Count(); i++) {
            C_4f34731485 v_ee114ac857 = backGrounds.Get(i);
            if (v_ee114ac857.index >= v_ee114ac857.icons.length) {
                v_ee114ac857.index = 0;
            }
            C_26cac87e5f.instance.m_e54fff262e(g, v_ee114ac857.icons[v_ee114ac857.index], v_ee114ac857.x, v_ee114ac857.y, 0, C_e21e0cb3e3.BOTTOM_HCENTER);
        }
        for (C_92db69fc0e v_ee114ac857 : C_d52334bc0e.instance.gameScreen.effects) {
            v_ee114ac857.Paint(g);
        }
        if (C_d52334bc0e.instance.gameScreen.isShowDragon) {
            g.m_6a84df0078();
            g.m_d217a1c998(0, 0.4f);
            g.m_6391a24dcf(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
        }
        g.m_6a84df0078();
    }

    public static void m_f82c9c924c() {
        backGrounds.Clear();

        // noel
        /*
          int num = Utils.random(500, 800);
          int[][] icons = new int[][] { new int[] { 377, 378, 379 }, new int[] { 380, 381, 382 } };
          while (num < width - 500)
          {
              EffectMap effectInfoImage = new EffectMap();
              effectInfoImage.icons = icons[Utils.random(0, 1)];
              effectInfoImage.x = num;
              effectInfoImage.y = GetYSd(num) - 13;
              backGrounds.Add(effectInfoImage);
              num += Utils.random(500, 600);
          }
         */
        // tết
        /*
         int num = Utils.random(500, 800);
         int[][] icons = new int[][] { new int[] { 383, 384 }, new int[] { 385, 386 } };
         while (num < width - 500)
         {
             EffectMap effectInfoImage = new EffectMap();
             effectInfoImage.icons = icons[Utils.random(0, 1)];
             effectInfoImage.x = num;
             effectInfoImage.y = GetYSd(num) - 13;
             backGrounds.Add(effectInfoImage);
             num += Utils.random(500, 600);
         }
         */
    }

    public static int m_aed33b1e46(int x) {
        int num = 0;
        int ySd = 0;
        while (num < 90) {
            num++;
            ySd += size;
            if (m_e83343874a(x, ySd)) {
                if (ySd % size != 0) {
                    ySd -= ySd % size;
                }
                break;
            }
        }
        return ySd;
    }

    public static boolean m_e83343874a(int px, int py) {
        if (maps == null || maps.length == 0) {
            return false;
        }

        int column = px / size;
        int row = py / size;

        if (row < 0 || row >= maps.length) {
            return true;
        }
        if (maps[row] == null || column < 0 || column >= maps[row].length) {
            return true;
        }
        return maps[row][column] != 0;
    }

    public static boolean m_45a51270e3(int px, int py) {
        int v_709de0c89f = px / size;
        int v_8b05cbde4c = py / size;
        int num = 0;
        try {
            num = maps[v_8b05cbde4c][v_709de0c89f];
        } catch (Exception ex) {
            //Debug.Log(ex);
        }
        return num != 0;
    }

    public static int m_4cadf45f72(int py) {
        return py / size * size;
    }

    public static int m_a6fd99756d(int px) {
        return px / size * size;
    }

    public static boolean m_b85e191f7d() {
        if (mapId == 22 || mapId == 25) {
            return true;
        }
        return false;
    }

}
