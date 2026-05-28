package com.Scripts.Dialogs;

import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_973e25f417;

public class C_b5511762f1 {
    public static C_2f74640b42<C_973e25f417> infoWait = new C_2f74640b42<>();

    public static C_973e25f417 info;

    public static int p1 = 5;

    public static int p2;

    public static int p3;

    public static int x;

    public static int strWidth;

    public static int limLeft = 2;

    public static int hI = 50;

    public static int TYPE_ERROR = 0;

    public static int TYPE_RECIVE_ITEM = 1;
    public static int TYPE_TASK = 2;

    public static void Paint(C_a97feab23d g) {
        g.m_6b5041ff9a(0, -200, C_19d3544ad4.w, 200 + C_19d3544ad4.h);
        limLeft = 264;
        int num = 260;
        int v_bff368da1b = C_19d3544ad4.h - 180;
        int v_a74c5b5d01 = C_19d3544ad4.w - 2 * num;
        if (info != null && (!C_7b29a43588.instance.dialog.isShow || C_7b29a43588.instance.dialog.cmdCenter == null)) {
            g.m_6b5041ff9a(0, 0, C_19d3544ad4.w, C_19d3544ad4.h);
            g.m_d217a1c998(0, 0.4f);
            g.m_6391a24dcf(num - 2, v_bff368da1b, v_a74c5b5d01 + 2, hI, 8);
            g.m_6b5041ff9a(num, v_bff368da1b, v_a74c5b5d01, hI);
            info.f.m_c444e8768f(g, info.info, x, v_bff368da1b + 10, 0);
        }
    }

    public static void update() {
        if (p1 == 0) {
            x += (limLeft - x) / 3;
            if (x - limLeft < 3) {
                x = limLeft + 2;
                p1 = 2;
                p2 = 0;
            }
        } else if (p1 == 2) {
            p2++;
            if (p2 > info.speed) {
                p1 = 3;
                p2 = 0;
            }
        } else if (p1 == 3) {
            if (x + strWidth < limLeft + C_19d3544ad4.w - 20) {
                x -= 6;
            } else {
                x -= 2;
            }
            if (x + strWidth < limLeft) {
                p1 = 4;
                p2 = 0;
            }
        } else if (p1 == 4) {
            p2++;
            if (p2 > 10) {
                p1 = 5;
                p2 = 0;
            }
        } else {
            if (p1 != 5) {
                return;
            }
            if (infoWait.Count() > 0) {
                C_973e25f417 v_d3e2d3756b = infoWait.Get(0);
                infoWait.RemoveAt(0);
                if (info == null || !v_d3e2d3756b.info.equals(info.info)) {
                    info = v_d3e2d3756b;
                    strWidth = info.f.m_07a912561e(info.info);
                    p1 = (p2 = 0);
                    x = C_19d3544ad4.w;
                }
            } else {
                info = null;
            }
        }
    }

    private static boolean isCanMergeString(String s, int type) {
        if (info != null && info.info != null && s.equals(info.info)) {
            return true;
        }
        if (infoWait.Count() > 0 && s.equals(infoWait.Get(infoWait.Count() - 1).info)) {
            return true;
        }
        if (s.length() < 8) {
            return false;
        }
        if (type == TYPE_RECIVE_ITEM) {
            if (info != null && info.info != null && p1 < 3 && info.info.length() >= 8) {
                String text = s.substring(0, 8);
                String v_e93b36f465 = info.info.substring(0, 8);
                if (text.equals(v_e93b36f465)) {
                    int i;
                    for (i = 7; i < s.length() && i < info.info.length()
                            && (s.charAt(i) < '0' || s.charAt(i) > '9')
                            && s.charAt(i) == info.info.charAt(i); i++) {
                    }
                    String v_bcced720a1 = s.substring(i);
                    info.info = info.info.replace(".", "") + ", " + v_bcced720a1;
                    p1 = 2;
                    p2 = 0;
                    return true;
                }
            }

            if (!infoWait.isEmpty()) {
                C_973e25f417 v_7f0b034e76 = infoWait.get(infoWait.size() - 1);
                if (v_7f0b034e76.info.length() >= 8) {
                    String v_34b4f5ad02 = s.substring(0, 8);
                    String v_02a73fec82 = v_7f0b034e76.info.substring(0, 8);
                    if (v_34b4f5ad02.equals(v_02a73fec82)) {
                        int j;
                        for (j = 7; j < s.length() && j < v_7f0b034e76.info.length()
                                && (s.charAt(j) < '0' || s.charAt(j) > '9')
                                && s.charAt(j) == v_7f0b034e76.info.charAt(j); j++) {
                        }
                        String v_02a86e9dc8 = s.substring(j);
                        v_7f0b034e76.info = v_7f0b034e76.info.replace(".", "") + ", " + v_02a86e9dc8;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void addInfo(String s, int type) {
        if (!isCanMergeString(s, type)) {
            if (infoWait.Count() > 10) {
                infoWait.RemoveAt(0);
            }
            C_7cc051e905 font = C_7cc051e905.text_white;
            if (type == TYPE_ERROR) {
                font = C_7cc051e905.text_red;
            } else if (type == TYPE_RECIVE_ITEM) {
                font = C_7cc051e905.text_yellow;
            } else if (type == TYPE_TASK) {
                font = C_7cc051e905.text_orange;
            }
            infoWait.Add(new C_973e25f417(s, font, 20));
        }
    }

    public static boolean isEmpty() {
        return p1 == 5 && infoWait.Count() == 0;
    }
}
