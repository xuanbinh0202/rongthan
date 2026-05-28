package com.Scripts.GraphicCustoms;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.event.C_8526fa982c;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.Networks.C_86e622d440;
import com.badlogic.gdx.utils.Array;

public class C_26cac87e5f {
    public static C_26cac87e5f instance = new C_26cac87e5f();

    public int versionImage;
    public C_0a98f7f7c1<Integer, C_05bd58bbbc> images;
    public C_0a98f7f7c1<Integer, C_05bd58bbbc> imagesMap;
    public C_0a98f7f7c1<Integer, byte[]> datas;
    public C_0a98f7f7c1<Integer, Long> timeRequestIcons;
    public boolean isLowGraphic;

    public C_26cac87e5f() {
        images = new C_0a98f7f7c1<>();
        imagesMap = new C_0a98f7f7c1<>();
        timeRequestIcons = new C_0a98f7f7c1<>();
        datas = new C_0a98f7f7c1<>();
    }

    public void Init() {
        isLowGraphic = C_e4b8f6ee35.m_242dfece3e("isLowGraphic") == 1;
        C_22ff7b969a.isPaintMedal = !(C_e4b8f6ee35.m_242dfece3e("isPaintMedal") == 0);
    }

    public void m_394630e8d7(int id) {
        try {
            if (images.ContainsKey(id)) {
                return;
            }
            C_05bd58bbbc icon = C_19d3544ad4.m_641c80751b("SmallImages/" + id);
            if (icon != null) {
                images.Add(id, icon);
                return;
            }
            if (datas.ContainsKey(id)) {
                byte[] array = datas.Get(id);
                C_05bd58bbbc image = C_05bd58bbbc.createImage(array);
                if (image != null) {
                    images.Add(id, image);
                    datas.Remove(id);
                }
                return;
            }
            long v_7bbcd4990a = C_2851929e80.m_2f44611abc();
            long time = 0;
            if (timeRequestIcons.containsKey(id)) {
                time = timeRequestIcons.get(id);
            } else {
                timeRequestIcons.put(id, time);
            }

            if (v_7bbcd4990a - time < 5000) {
                return;
            }
            timeRequestIcons.put(id, v_7bbcd4990a);

            if (!C_86e622d440.instance.session.iconRequest.Contains(id)) {
                C_86e622d440.instance.session.iconRequest.Add(id);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_257a3bb7d8(C_a97feab23d g, int id, int x, int y, int transform, int anchor) {
        if (id == -1)
            return;
        if (images.ContainsKey(id)) {
            C_05bd58bbbc _img = images.Get(id);
            //g.drawRegion(_img, 0, 0, _img.GetWidth(), _img.GetHeight(), transform, x, y, anchor, MyGraphics.zoomLevel);
            g.drawRegion(_img, 0, 0, _img.m_07a912561e(), _img.m_831f5eb1fe(), transform, x, y, anchor);
        } else m_394630e8d7(id);
    }

    public void m_e54fff262e(C_a97feab23d g, int id, int x, int y, int transform, int anchor) {
        if (id == -1) {
            return;
        }
        if (images.ContainsKey(id)) {
            Paint(g, images.Get(id), transform, x, y, anchor);
        } else {
            m_394630e8d7(id);
        }
    }

    public void m_e54fff262e(C_a97feab23d g, int id, int x, int y, float angle) {
        if (id == -1) return;
        if (images.ContainsKey(id)) {
            Paint(g, images.Get(id), angle, x, y, 3);
        } else {
            m_394630e8d7(id);
        }
    }

    public void m_e54fff262e(C_a97feab23d g, int id, int x, int y) {
        if (id == -1) {
            return;
        }
        if (images.ContainsKey(id)) {
            Paint(g, images.Get(id), 0, x, y, 3);
        } else {
            m_394630e8d7(id);
        }
    }

    public void m_e54fff262e(C_a97feab23d g, int id, int x, int y, float angle, int anchor) {
        if (id == -1) {
            return;
        }
        if (images.ContainsKey(id)) {
            Paint(g, images.Get(id), angle, x, y, anchor);
        } else {
            m_394630e8d7(id);
        }
    }

    public void Paint(C_a97feab23d g, C_05bd58bbbc image, int transform, int x, int y, int anchor) {
        if (image == null) {
            return;
        }
        g.m_9ecd8c6ed6(image, 0, 0, image.m_07a912561e(), image.m_831f5eb1fe(), transform, x, y, anchor);
    }

    public void Paint(C_a97feab23d g, C_05bd58bbbc image, float angle, int x, int y, int anchor) {
        if (image != null && image.getTexture() != null) {
            g.m_0b7f7273b3(image.getTexture(), 0, 0, image.m_07a912561e(), image.m_831f5eb1fe(), angle, x, y, anchor);
        }
    }


}