package com.Scripts.Screens;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_80f5da5e8b;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_173cd0f459;

public class C_d52334bc0e
{
    public static C_d52334bc0e instance = new C_d52334bc0e();

    public C_dba850d58b currentScreen;

    public C_3c7fac316a createPlayerScreen;

    public C_7116cca0f9 registerScreen;

    public C_380b142a9c loginScreen;

    public C_330b4f9dad serverListScreen;

    public C_cc9dce58d5 gameScreen;

    public C_8060f2da14 panel;

    public int w;

    public int h;

    private C_05bd58bbbc imgWait;

    private C_05bd58bbbc[] imgLoading;

    private int tickLoading;

    private long timeLoading;
    private C_05bd58bbbc imgAssetLoadingBg;
    private C_05bd58bbbc imgAssetLoadingBarFrame;
    private C_05bd58bbbc imgAssetLoadingBarFill;
    private C_05bd58bbbc imgAssetLoadingEff;

    private int cmxBgr;

    private C_05bd58bbbc imgMay;

    private C_05bd58bbbc imgMay1;

    private C_05bd58bbbc imgBgr;

    public C_05bd58bbbc imgLogo;

    public C_d52334bc0e()
    {
        w = C_80f5da5e8b.getWidthUnscaled();
        h = C_80f5da5e8b.getHeightUnscaled();
        imgLoading = new C_05bd58bbbc[8];
        for (int i = 0; i < imgLoading.length; i++)
        {
            imgLoading[i] = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_loading_" + i);
        }
        imgWait = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_wait");
        imgAssetLoadingBg = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/BG_Loading");
        imgAssetLoadingBarFrame = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/BG_Loading_1");
        imgAssetLoadingBarFill = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/BG_Loading_2");
        imgAssetLoadingEff = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/Eff_Loading");
        imgMay = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_may");
        imgMay1 = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_may1");
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_bgr");
        imgLogo = C_19d3544ad4.m_641c80751b("MainImages/ScreenManagers/img_logo");
    }

    public void Init()
    {
        w = C_80f5da5e8b.worldW;
        h = C_80f5da5e8b.worldH;

        currentScreen = new C_0e7f3bc64d(instance);

        panel = new C_8060f2da14(instance);

        loginScreen = new C_380b142a9c(instance);
        gameScreen = new C_cc9dce58d5(instance);
    }
    private void m_df8b00cbb0(C_05bd58bbbc image, int x, int y, int v_285b5f9151, int v_c2a0cb7ef5) {
        if (image == null) {
            return;
        }
        C_80f5da5e8b.spriteBatch.draw(image.getTexture(), x, C_80f5da5e8b.worldH - y - v_c2a0cb7ef5, v_285b5f9151, v_c2a0cb7ef5);
    }
    public void m_3883f4f4a7(C_a97feab23d g)
    {
        g.m_6a84df0078();
        int x = w / 2;
        int y = h / 2;
        int anchor = C_a97feab23d.HCENTER | C_a97feab23d.VCENTER;
        g.m_ce36af8041(imgWait, x, y, anchor);
        long v_5ff2e4e29a = C_2851929e80.m_2f44611abc();
        if (v_5ff2e4e29a - timeLoading > 25)
        {
            if (tickLoading < imgLoading.length - 1)
            {
                tickLoading++;
            }
            else
            {
                tickLoading = 0;
            }
            timeLoading = v_5ff2e4e29a;
        }
        g.m_ce36af8041(imgLoading[tickLoading], x, y, anchor);
    }
    public void m_e72efd4889(C_a97feab23d g)
    {
        g.m_6a84df0078();

        if (imgAssetLoadingBg != null) {
            m_df8b00cbb0(imgAssetLoadingBg, 0, 0, w, h);
        } else {
            g.m_d217a1c998(0);
            g.m_6391a24dcf(0, 0, w, h);
        }

        String v_4b30ee1303 = "Đang tải dữ liệu, lần khởi động đầu tiên sẽ mất nhiều thời gian";
        int v_54047a1a4b = w / 2;

        float v_21ac40fdff = Math.min(1f, (w - 100f) / imgAssetLoadingBarFrame.m_07a912561e());
        int v_c5b4bab075 = (int) (imgAssetLoadingBarFrame.m_07a912561e() * v_21ac40fdff);
        int v_ec9dde453a = (int) (imgAssetLoadingBarFrame.m_831f5eb1fe() * v_21ac40fdff);

        float v_8c54ca9595 = v_21ac40fdff;
        int v_b4182cf9a7 = (int) (imgAssetLoadingBarFill.m_07a912561e() * v_8c54ca9595);
        int v_b6e9b5fc4f = (int) (imgAssetLoadingBarFill.m_831f5eb1fe() * v_8c54ca9595);

        int v_a1a61b8bed = v_54047a1a4b - v_c5b4bab075 / 2;
        int v_afc494c2f8 = h - v_ec9dde453a - 45;

        int v_a5167ab0f1 = v_54047a1a4b - v_b4182cf9a7 / 2;
        int v_f092f61c87 = v_afc494c2f8 + (v_ec9dde453a - v_b6e9b5fc4f) / 2;

        int v_e0c57d06b0 = C_173cd0f459.instance.m_87365a3025();
        int v_f75d6926e4 = (v_b4182cf9a7 * v_e0c57d06b0) / 100;

        int v_388b9d2fe6 = Math.min(w - 180, 760);
        int v_56f33e8fcb = 82;
        int v_40bdea1e29 = v_54047a1a4b - v_388b9d2fe6 / 2;
        int v_3d11138661 = v_afc494c2f8 - 98;

        g.m_d217a1c998(0);
        g.m_6391a24dcf(v_40bdea1e29 - 4, v_3d11138661 - 4, v_388b9d2fe6 + 8, v_56f33e8fcb + 8, 8);

        g.m_d217a1c998(0x101010);
        g.m_6391a24dcf(v_40bdea1e29, v_3d11138661, v_388b9d2fe6, v_56f33e8fcb, 6);

        C_7cc051e905.text_white.m_c444e8768f(g, v_4b30ee1303, v_54047a1a4b, v_3d11138661 + 16, 2);

        m_df8b00cbb0(imgAssetLoadingBarFrame, v_a1a61b8bed, v_afc494c2f8, v_c5b4bab075, v_ec9dde453a);

        if (v_f75d6926e4 > 0) {
            g.m_6b5041ff9a(v_a5167ab0f1, v_f092f61c87, v_f75d6926e4, v_b6e9b5fc4f);
            m_df8b00cbb0(imgAssetLoadingBarFill, v_a5167ab0f1, v_f092f61c87, v_b4182cf9a7, v_b6e9b5fc4f);
            g.m_6a84df0078();
        }

        if (imgAssetLoadingEff != null && v_f75d6926e4 > 0) {
            float v_954ad0d048 = v_21ac40fdff * 0.88f;
            int v_6eba1eda22 = (int) (imgAssetLoadingEff.m_07a912561e() * v_954ad0d048);
            int v_6073959943 = (int) (imgAssetLoadingEff.m_831f5eb1fe() * v_954ad0d048);

            int v_933c5a8bd0 = v_a5167ab0f1 + v_f75d6926e4;


            float v_4651203949 = 0.80f;
            int v_93a0ead4ff = v_933c5a8bd0 - (int) (v_6eba1eda22 * v_4651203949);
            int v_8c72b9e045 = v_f092f61c87 + (v_b6e9b5fc4f - v_6073959943) / 2;

            int v_62e8cc7aa7 = v_a5167ab0f1 - (int) (v_6eba1eda22 * v_4651203949);
            int v_daa4f1d0c8 = v_a5167ab0f1 + v_b4182cf9a7 - (int) (v_6eba1eda22 * v_4651203949);

            if (v_93a0ead4ff < v_62e8cc7aa7) v_93a0ead4ff = v_62e8cc7aa7;
            if (v_93a0ead4ff > v_daa4f1d0c8) v_93a0ead4ff = v_daa4f1d0c8;

            m_df8b00cbb0(imgAssetLoadingEff, v_93a0ead4ff, v_8c72b9e045, v_6eba1eda22, v_6073959943);
        }

        C_7cc051e905.text_white.m_c444e8768f(g, v_e0c57d06b0 + "%", v_54047a1a4b, v_afc494c2f8 + v_ec9dde453a / 2 - 10, 2);
    }
    public void m_2f3eee8b52(C_a97feab23d g)
    {
        if (C_22ff7b969a.isLoadingMap)
        {
            return;
        }
        g.m_6a84df0078();
        //Graphics.DrawTexture(new Rect(0, 0, w, h), imgBgr.texture);
        C_80f5da5e8b.spriteBatch.draw(imgBgr.getTexture(), 0, 0, w, h) ;
        cmxBgr += 10;
        int wB = -(cmxBgr >> 3);
        while (wB < w)
        {
            if (wB > -1440)
            {
                g.m_ce36af8041(imgMay, wB, h, C_e21e0cb3e3.BOTTOM_LEFT);
            }
            wB += 1440;
        }
        wB = -(cmxBgr >> 4);
        while (wB < w)
        {
            if (wB > -873)
            {
                g.m_ce36af8041(imgMay1, wB, 0, C_e21e0cb3e3.TOP_LEFT);
            }
            wB += 872;
        }
        C_7cc051e905.text_white.m_c444e8768f(g, C_86e622d440.LINKWEB, w - 2, 0, 1);
        C_7cc051e905.text_white.m_c444e8768f(g, "version " + C_86e622d440.VERSION, w - 2, 30, 1);
    }

}
