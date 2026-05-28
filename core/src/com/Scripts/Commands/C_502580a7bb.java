package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;

public class C_502580a7bb extends C_a99e28ac79
{
    public int index;

    public String name;

    public String description;

    public int type;

    public C_2f74640b42<C_3d55315b4e> items = new C_2f74640b42<>();

    public C_2f74640b42<C_02a89de396> gifts = new C_2f74640b42<>();

     public C_502580a7bb(C_e925b2220a actionListener, int action, Object p)
    {
        this.image = C_8060f2da14.imgBgrGift;
        this.imageClick = C_8060f2da14.imgBgrGift;
        this.imageFocus = C_8060f2da14.imgBgrGift;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        w = image.m_07a912561e();
        h = image.m_831f5eb1fe();
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    @Override
    public void Paint(C_a97feab23d g)
    {
        g.m_ce36af8041(C_8060f2da14.imgBgrGift, x, y);
        int dis = 5;
        int v_48c2c0d6f3 = C_7cc051e905.text_white.m_831f5eb1fe();
        int v_e26edc085a = y + 20;
        C_7cc051e905.text_white.m_c444e8768f(g, index + ". " + name, x + 23, v_e26edc085a, 0);
        C_7cc051e905.text_white.m_c444e8768f(g, description, x + 23, v_e26edc085a + v_48c2c0d6f3 + dis, 0);
        if (type == 1)
        {
            int v_3b6baeef9c = C_8060f2da14.imgBtnSmall.m_07a912561e();
            int v_15b8e3a96a = x + w - 20 - v_3b6baeef9c;
            int v_8685eabb40 = 0;
            C_7cc051e905 myFont = C_7cc051e905.text_white;
            if (isClick)
            {
                v_8685eabb40 += 5;
                myFont = C_7cc051e905.text_mini_white;
                g.m_ce36af8041(C_8060f2da14.imgBtnSmallClick, v_15b8e3a96a, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
            }
            else
            {
                if (isFocus)
                {
                    myFont = C_7cc051e905.text_white;
                }
                g.m_ce36af8041(!isFocus ? C_8060f2da14.imgBtnSmallFocus : C_8060f2da14.imgBtnSmallFocus, v_15b8e3a96a, y + (h - C_8060f2da14.imgBtnSmall.m_831f5eb1fe()) / 2);
            }
            v_48c2c0d6f3 = myFont.m_831f5eb1fe();
            myFont.m_c444e8768f(g, "Nhận", v_15b8e3a96a + v_3b6baeef9c / 2, y + (h - v_48c2c0d6f3) / 2, 2);
        }
        else if (type == 2)
        {
            int v_3b6baeef9c = C_8060f2da14.imgBtnSmall.m_07a912561e();
            int v_15b8e3a96a = x + w - 20 - v_3b6baeef9c;
            C_7cc051e905 myFont = C_7cc051e905.text_white;
            v_48c2c0d6f3 = myFont.m_831f5eb1fe();
            myFont.m_c444e8768f(g, "(Đã nhận)", v_15b8e3a96a + v_3b6baeef9c / 2, y + (h - v_48c2c0d6f3) / 2, 2);
        }
        else
        {
            C_7cc051e905 myFont = C_7cc051e905.text_white;
            v_48c2c0d6f3 = myFont.m_831f5eb1fe();
            myFont.m_c444e8768f(g, "(Chưa hoàn thành)", x + w - 20, y + (h - v_48c2c0d6f3) / 2, 1);
        }
        int v_83e82009b7 = y + C_7cc051e905.text_white.m_831f5eb1fe() * 2 + dis * 2 + 23;
        for (int i = 0; i < items.Count(); i++)
        {
            C_3d55315b4e _it = items.Get(i);
            _it.item = gifts.Get(i);
            _it.y = v_83e82009b7;
            _it.x = x + 23 + (_it.w + 6) * i;
            _it.Paint(g);
        }
    }
}