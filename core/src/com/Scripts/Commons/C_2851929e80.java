package com.Scripts.Commons;

import com.Scripts.Cores.C_a57a8ca950;
import com.badlogic.gdx.utils.Base64Coder;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class C_2851929e80 {
    public final static String Empty = "";
    public final static C_a57a8ca950 r = new C_a57a8ca950();
    private static final int[] tanFinal;
    private static final short[] sinFinal = new short[]{0, 18, 36, 54, 71, 89, 107, 125, 143, 160, 178, 195, 213, 230, 248, 265, 282, 299, 316, 333, 350, 367, 384, 400, 416, 433, 449, 465, 481, 496, 512, 527, 543, 558, 573, 587, 602, 616, 630, 644, 658, 672, 685, 698, 711, 724, 737, 749, 761, 773, 784, 796, 807, 818, 828, 839, 849, 859, 868, 878, 887, 896, 904, 912, 920, 928, 935, 943, 949, 956, 962, 968, 974, 979, 984, 989, 994, 998, 1002, 1005, 1008, 1011, 1014, 1016, 1018, 1020, 1022, 1023, 1023, 1024, 1024};
    private static final short[] cosFinal;

    static {
        cosFinal = new short[91];
        tanFinal = new int[91];
        for (int i = 0; i <= 90; i++) {
            cosFinal[i] = sinFinal[90 - i];
            if (cosFinal[i] == 0) {
                tanFinal[i] = Integer.MAX_VALUE;
            } else {
                tanFinal[i] = (sinFinal[i] << 10) / cosFinal[i];
            }
        }
    }

    public static long m_2f44611abc() {
        return System.currentTimeMillis();
    }

    public static int distance(int x1, int y1, int x2, int y2) {
        return sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    public static int sqrt(int a) {
        if (a <= 0) {
            return 0;
        }
        int num = (a + 1) / 2;
        int v_6039730836;
        do {
            v_6039730836 = num;
            num = num / 2 + a / (2 * num);
        }
        while (Math.abs(v_6039730836 - num) > 1);
        return num;
    }

    public static String m_61731449d4(long v_14f0077650) {
        String text = "";
        String v_e166fd7124 = "";
        if (v_14f0077650 >= 1_000_000_000_000_000L) { // Tr Tỉ
            v_e166fd7124 = "Tr Tỉ";
            long num = (v_14f0077650 % 1_000_000_000_000_000L) / 100_000_000_000_000L;
            v_14f0077650 /= 1_000_000_000_000_000L;
            text = Long.toString(v_14f0077650);
            if (num > 0) return text + "," + num + v_e166fd7124;
            return text + v_e166fd7124;
        }
        if (v_14f0077650 >= 1_000_000_000_000L) { // K Tỉ
            v_e166fd7124 = "K Tỉ";
            long num = (v_14f0077650 % 1_000_000_000_000L) / 100_000_000_000L;
            v_14f0077650 /= 1_000_000_000_000L;
            text = Long.toString(v_14f0077650);
            if (num > 0) return text + "," + num + v_e166fd7124;
            return text + v_e166fd7124;
        }
        if (v_14f0077650 >= 1_000_000_000L) { // Tỉ
            v_e166fd7124 = "Tỉ";
            long num = (v_14f0077650 % 1_000_000_000L) / 100_000_000L;
            v_14f0077650 /= 1_000_000_000L;
            text = Long.toString(v_14f0077650);
            if (num > 0) return text + "," + num + v_e166fd7124;
            return text + v_e166fd7124;
        }
        if (v_14f0077650 >= 1_000_000L) { // Triệu
            v_e166fd7124 = "Tr";
            long num = (v_14f0077650 % 1_000_000L) / 100_000L;
            v_14f0077650 /= 1_000_000L;
            text = Long.toString(v_14f0077650);
            if (num > 0) return text + "," + num + v_e166fd7124;
            return text + v_e166fd7124;
        }
        if (v_14f0077650 >= 1_000L) { // Nghìn
            v_e166fd7124 = "K";
            long num = (v_14f0077650 % 1_000L) / 100L;
            v_14f0077650 /= 1_000L;
            text = Long.toString(v_14f0077650);
            if (num > 0) return text + "," + num + v_e166fd7124;
            return text + v_e166fd7124;
        }
        return m_bd1197958c(v_14f0077650);
    }


    public static String m_ee619707e2(long v_14f0077650) {
        String text = "";
        String v_ded229de1d = "";

        if (v_14f0077650 >= 1_000_000_000L) { // Tỉ
            v_ded229de1d = "Tỉ";
            long num = v_14f0077650 % 1_000_000_000L / 10_000_000L;
            v_14f0077650 /= 1_000_000_000L;
            text = Long.toString(v_14f0077650);
            if (num >= 10L) {
                if (num % 10L == 0L) {
                    num /= 10L;
                }
                text = text + "," + num + v_ded229de1d;
            } else if (num > 0L) {
                text = text + ",0" + num + v_ded229de1d;
            } else {
                text += v_ded229de1d;
            }

        } else if (v_14f0077650 >= 1_000_000L) { // Triệu
            v_ded229de1d = "Tr";
            long v_6039730836 = v_14f0077650 % 1_000_000L / 10_000L;
            v_14f0077650 /= 1_000_000L;
            text = Long.toString(v_14f0077650);
            if (v_6039730836 >= 10L) {
                if (v_6039730836 % 10L == 0L) {
                    v_6039730836 /= 10L;
                }
                text = text + "," + v_6039730836 + v_ded229de1d;
            } else if (v_6039730836 > 0L) {
                text = text + ",0" + v_6039730836 + v_ded229de1d;
            } else {
                text += v_ded229de1d;
            }

        } else if (v_14f0077650 >= 10_000L) { // Nghìn
            v_ded229de1d = "K";
            long v_44781f21f5 = v_14f0077650 % 1_000L / 10L;
            v_14f0077650 /= 1_000L;
            text = Long.toString(v_14f0077650);
            if (v_44781f21f5 >= 10L) {
                if (v_44781f21f5 % 10L == 0L) {
                    v_44781f21f5 /= 10L;
                }
                text = text + "," + v_44781f21f5 + v_ded229de1d;
            } else if (v_44781f21f5 > 0L) {
                text = text + ",0" + v_44781f21f5 + v_ded229de1d;
            } else {
                text += v_ded229de1d;
            }

        } else if (v_14f0077650 >= 1_000L) { // Nghìn
            v_ded229de1d = "K";
            long v_44781f21f5 = v_14f0077650 % 1_000L / 10L;
            v_14f0077650 /= 1_000L;
            text = Long.toString(v_14f0077650);
            if (v_44781f21f5 >= 10L) {
                if (v_44781f21f5 % 10L == 0L) {
                    v_44781f21f5 /= 10L;
                }
                text = text + "," + v_44781f21f5 + v_ded229de1d;
            } else if (v_44781f21f5 > 0L) {
                text = text + ",0" + v_44781f21f5 + v_ded229de1d;
            } else {
                text += v_ded229de1d;
            }

        } else {
            text = Long.toString(v_14f0077650);
        }

        return text;
    }


    public static int random(int start, int v_36a7fe7d3d) {
        return r.m_b8937570f2(start, v_36a7fe7d3d + 1);
    }

    public static int atan(int a) {
        for (int i = 0; i <= 90; i++) {
            if (tanFinal[i] >= a) {
                return i;
            }
        }
        return 0;
    }

    public static int m_61b3777f5e(int dx, int dy) {
        int num;
        if (dx != 0) {
            int a = Math.abs((dy << 10) / dx);
            num = atan(a);
            if (dy >= 0 && dx < 0) {
                num = 180 - num;
            }
            if (dy < 0 && dx < 0) {
                num = 180 + num;
            }
            if (dy < 0 && dx >= 0) {
                num = 360 - num;
            }
        } else {
            num = ((dy <= 0) ? 270 : 90);
        }
        return num;
    }

    public static int sin(int a) {
        a = fixangle(a);
        if (a >= 0 && a < 90) {
            return sinFinal[a];
        }
        if (a >= 90 && a < 180) {
            return sinFinal[180 - a];
        }
        if (a >= 180 && a < 270) {
            return -sinFinal[a - 180];
        }
        return -sinFinal[360 - a];
    }

    public static int cos(int a) {
        a = fixangle(a);
        if (a >= 0 && a < 90) {
            return cosFinal[a];
        }
        if (a >= 90 && a < 180) {
            return -cosFinal[180 - a];
        }
        if (a >= 180 && a < 270) {
            return -cosFinal[a - 180];
        }
        return cosFinal[360 - a];
    }

    public static int fixangle(int angle) {
        if (angle >= 360) {
            angle -= 360;
        }
        if (angle < 0) {
            angle += 360;
        }
        return angle;
    }

    public static String m_bd1197958c(long m) {
        String text = C_2851929e80.Empty;
        long num = m / 1000 + 1;
        for (int i = 0; i < num; i++) {
            if (m >= 1000) {
                long v_6039730836 = m % 1000;
                text = ((v_6039730836 != 0L) ? ((v_6039730836 >= 10) ? ((v_6039730836 >= 100) ? ("." + v_6039730836 + text) : (".0" + v_6039730836 + text)) : (".00" + v_6039730836 + text)) : (".000" + text));
                m /= 1000;
                continue;
            }
            text = m + text;
            break;
        }
        return text;
    }

    public static String m_f1a21e9c75(String v_bfd2b757d4, String keyVersion) {
        try {
            byte[] keyBytes = new byte[16];
            byte[] temp = keyVersion.getBytes(StandardCharsets.UTF_8);
            int v_2e6c60d653 = Math.min(temp.length, keyBytes.length);
            System.arraycopy(temp, 0, keyBytes, 0, v_2e6c60d653);

            byte[] combined = Base64Coder.decode(v_bfd2b757d4);

            byte[] iv = new byte[16];
            System.arraycopy(combined, 0, iv, 0, 16);

            byte[] cipher = new byte[combined.length - 16];
            System.arraycopy(combined, 16, cipher, 0, cipher.length);

            Cipher v_c19b1cb3af = Cipher.getInstance("AES/CBC/PKCS5Padding");
            SecretKeySpec v_4b64259af3 = new SecretKeySpec(keyBytes, "AES");
            IvParameterSpec v_ba09f408aa = new IvParameterSpec(iv);

            v_c19b1cb3af.init(Cipher.DECRYPT_MODE, v_4b64259af3, v_ba09f408aa);
            byte[] plaintext = v_c19b1cb3af.doFinal(cipher);
            return new String(plaintext, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }



}
