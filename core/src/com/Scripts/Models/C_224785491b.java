package com.Scripts.Models;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.C_fa37b48a16;
import com.Scripts.Networks.C_b83c948979;
import com.Scripts.Screens.C_d52334bc0e;

public class C_224785491b {
    public static C_2f74640b42<C_224785491b> effects = new C_2f74640b42<>();

    private int[] x;

    private int[] y;

    private int[] vx;

    private int[] vy;

    public static int[] wP;

    public static C_05bd58bbbc imgSnow;

    public static C_05bd58bbbc imgHatMua;

    public static C_05bd58bbbc imgMua1;

    public static C_05bd58bbbc imgMua2;

    public static C_05bd58bbbc imgSao;

    private static C_05bd58bbbc imgLacay;

    private int sum;

    public int typeEff;

    public int xx;

    public int waterY;

    private int[] frame;

    private int[] t;

    private boolean[] activeEff;

    public static C_05bd58bbbc imgChamTron1;

    public static C_05bd58bbbc imgChamTron2;

    public static boolean isFog;

    public static boolean isPaintFar;

    public static int nCloud;

    public static C_05bd58bbbc imgCloud1;

    public static C_05bd58bbbc imgFog;

    public static int cloudw;

    public static int xfog;

    public static int yfog;

    public static int fogw;

    public C_224785491b(int v_78758411a6) {
        typeEff = v_78758411a6;
        switch (typeEff) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12: {
                String v_f2164391b6 = "";
                if (typeEff == 1) {
                    v_f2164391b6 = "lacay";
                }
                if (typeEff == 2) {
                    v_f2164391b6 = "lacay2";
                }
                if (typeEff == 5) {
                    v_f2164391b6 = "lacay3";
                }
                if (typeEff == 6) {
                    v_f2164391b6 = "lacay4";
                }
                if (typeEff == 7) {
                    v_f2164391b6 = "lacay5";
                }
                if (typeEff == 11) {
                    v_f2164391b6 = "tuyet";
                }
                if (typeEff == 12) {
                    if (C_2851929e80.random(0, 1) == 0) {
                        v_f2164391b6 = "mai";
                    } else {
                        v_f2164391b6 = "dao";
                    }
                }

                if (com.Scripts.IOs.C_e4b8f6ee35.m_faedfeda6c(2, v_f2164391b6)) {
                    imgLacay = com.Scripts.IOs.C_e4b8f6ee35.createMapImage(2, v_f2164391b6);
                } else {
                    com.Scripts.Networks.C_cc522a27ed.instance.request(2, v_f2164391b6, 0, true);
                }

                if (typeEff == 11 || typeEff == 12) {
                    sum = 100;
                } else {
                    sum = C_2851929e80.random(15, 25);
                }
                x = new int[sum];
                y = new int[sum];
                vx = new int[sum];
                vy = new int[sum];
                t = new int[sum];
                frame = new int[sum];
                activeEff = new boolean[sum];
                for (int j = 0; j < sum; j++) {
                    x[j] = C_2851929e80.random(-10, Map.width + 10);
                    y[j] = C_2851929e80.random(0, Map.height);
                    frame[j] = C_2851929e80.random(0, 1);
                    t[j] = C_2851929e80.random(0, 1);
                    vx[j] = C_2851929e80.random(-3, 3);
                    vy[j] = C_2851929e80.random(1, 4);
                    if (typeEff == 11) {
                        frame[j] = C_2851929e80.random(0, 2);
                        vx[j] = Math.abs(C_2851929e80.random(1, 3));
                        vy[j] = Math.abs(C_2851929e80.random(1, 3));
                    }
                }
                break;
            }
        }
    }

    public void update() {
        switch (typeEff) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12: {
                for (int j = 0; j < sum; j++) {
                    if (j % 3 != 0 && Map.m_e83343874a(x[j], y[j] + C_2851929e80.random(20, 36))) {
                        activeEff[j] = true;
                    }
                    if (j % 3 == 0 && y[j] > Map.height) {
                        x[j] = C_2851929e80.random(-10, Map.width + 50);
                        y[j] = C_2851929e80.random(-50, 0);
                    }
                    if (!activeEff[j]) {
                        y[j] += vy[j];
                        x[j] += vx[j];
                        t[j]++;
                        int num = ((typeEff != 11) ? 4 : 3);
                        if (t[j] > ((typeEff == 2) ? 4 : 2)) {
                            if (typeEff != 11) {
                                frame[j]++;
                            }
                            t[j] = 0;
                            if (frame[j] > num - 1) {
                                frame[j] = 0;
                            }
                        }
                    } else {
                        t[j]++;
                        if (t[j] == 100) {
                            t[j] = 0;
                            x[j] = C_2851929e80.random(-10, Map.width + 50);
                            y[j] = C_2851929e80.random(-50, 0);
                            activeEff[j] = false;
                        }
                    }
                }
                break;
            }
        }
    }

    public void paintFront(C_a97feab23d g) {
        if (C_26cac87e5f.instance.isLowGraphic) {
            return;
        }
        switch (typeEff) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
                paintLacay1(g, imgLacay);
                break;
        }
    }

    public void paintLacay1(C_a97feab23d g, C_05bd58bbbc v_cf4260230e) {
        if (v_cf4260230e == null) return;
        int num = ((typeEff != 11) ? 4 : 3);
        for (int i = 0; i < sum; i++) {
            if (i % 3 == 0 && x[i] >= C_d52334bc0e.instance.gameScreen.cmx && x[i] <= C_19d3544ad4.w + C_d52334bc0e.instance.gameScreen.cmx && y[i] >= C_d52334bc0e.instance.gameScreen.cmy && y[i] <= C_19d3544ad4.h + C_d52334bc0e.instance.gameScreen.cmy) {
                g.drawRegion(v_cf4260230e, 0, C_a97feab23d.getImageHeight(v_cf4260230e) / num * frame[i], C_a97feab23d.getImageWidth(v_cf4260230e), C_a97feab23d.getImageHeight(v_cf4260230e) / num, 0, x[i], y[i], 0);
            }
        }
    }

    public void paintLacay2(C_a97feab23d g, C_05bd58bbbc v_cf4260230e) {
        if (v_cf4260230e == null) return;
        int num = ((typeEff != 11) ? 4 : 3);
        for (int i = 0; i < sum; i++) {
            if (i % 3 != 0 && x[i] >= C_d52334bc0e.instance.gameScreen.cmx && x[i] <= C_19d3544ad4.w + C_d52334bc0e.instance.gameScreen.cmx && y[i] >= C_d52334bc0e.instance.gameScreen.cmy && y[i] <= C_19d3544ad4.h + C_d52334bc0e.instance.gameScreen.cmy) {
                g.drawRegion(v_cf4260230e, 0, C_a97feab23d.getImageHeight(v_cf4260230e) / num * frame[i], C_a97feab23d.getImageWidth(v_cf4260230e), C_a97feab23d.getImageHeight(v_cf4260230e) / num, 0, x[i], y[i], 0);
            }
        }
    }

    public void paintBack(C_a97feab23d g) {
        switch (typeEff) {
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
                paintLacay2(g, imgLacay);
                break;
        }
    }

    public static void addEffect(int id) {
        effects.Add(new C_224785491b(id));
    }

    public static void m_6a75346059(int mapId) {
        if (C_26cac87e5f.instance.isLowGraphic) {
            return;
        }
        addEffect(12);
        /* if (mapId == 10 || mapId == 15 || mapId == 16 || mapId == 17 || mapId == 18)
         {
             addEffect(5);
             return;
         }
         if (mapId == 0 || mapId == 1 || mapId == 9 || mapId == 11 || mapId == 12
             || mapId == 13 || mapId == 14 || mapId == 19 || mapId == 20 || mapId == 21
             || mapId == 23 || mapId == 24 || mapId == 26 || mapId == 27 || mapId == 28
             || mapId == 29 || mapId == 30 || mapId == 32 || mapId == 35 || mapId == 43
             || mapId == 44 || mapId == 45 || mapId == 46)
         {
             addEffect(11);
             return;
         }
         if (mapId == 3)
         {
             addEffect(1);
             return;
         }
         if (mapId == 2 || mapId == 4 || mapId == 7)
         {
             addEffect(2);
             return;
         }
         if (mapId == 5 || mapId == 6 || mapId == 8)
         {
             addEffect(6);
             return;
         }*/
    }

    public static void paintFrontAll(C_a97feab23d g) {
        if (C_26cac87e5f.instance.isLowGraphic) {
            return;
        }
        for (int i = 0; i < effects.Count(); i++) {
            effects.Get(i).paintFront(g);
        }
    }

    public static void paintBackAll(C_a97feab23d g) {
        if (C_26cac87e5f.instance.isLowGraphic) {
            return;
        }
        for (int i = 0; i < effects.Count(); i++) {
            effects.Get(i).paintBack(g);
        }
    }

    public static void updateEff() {
        if (C_26cac87e5f.instance.isLowGraphic) {
            return;
        }
        for (int i = 0; i < effects.Count(); i++) {
            effects.Get(i).update();
        }
    }
}
