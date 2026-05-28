package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Screens.C_8060f2da14;
import com.badlogic.gdx.graphics.Color;

public class C_3d55315b4e extends C_a99e28ac79 {
    public C_02a89de396 item;

    public C_3d55315b4e() {
        w = C_8060f2da14.imgBgrItem.m_07a912561e();
        h = C_8060f2da14.imgBgrItem.m_831f5eb1fe();
    }

    public C_3d55315b4e(C_e925b2220a actionListener, int action, Object p) {
        w = C_8060f2da14.imgBgrItem.m_07a912561e();
        h = C_8060f2da14.imgBgrItem.m_831f5eb1fe();
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        isShow = true;
    }

    public void Paint(C_a97feab23d g) {
        int upgrade = 0;
        if (item != null) {
            upgrade = item.m_2333ca3f35();
        }
        if (upgrade == 0) {
            g.m_d217a1c998(Color.BLACK, 0.5f);
            g.m_6391a24dcf(x, y, 54, 54, 8);
        }
        if (item != null) {
            item.Paint(g, x, y, w, h, upgrade);
        }
        if (isClick) {
            g.m_ce36af8041(C_8060f2da14.imgSelectItem, x - 5, y - 5);
        }
    }

    public void Paint(C_a97feab23d g, String name) {
        Paint(g);
           /*if (item == null)
           {
               string[] vs = MyFont.text_mini_white.SplitFontArray(name, w);
               if (vs.Length == 1)
               {
                   MyFont.text_mini_white.DrawString(g, name, x + w / 2, y + (h - MyFont.text_mini_white.GetHeight()) / 2, 2);
               }
               else if (vs.Length == 2)
               {
                   MyFont.text_mini_white.DrawString(g, vs[0], x + w / 2, y + 5, 2);
                   MyFont.text_mini_white.DrawString(g, vs[1], x + w / 2, y + 28, 2);
                   *//* int yStart = y + (h - MyFont.text_mini_white.GetHeight() * 2 - 8) / 2;
                    for (int i = 0; i < 2; i++)
                    {
                        MyFont.text_mini_white.DrawString(g, vs[i], x + w / 2, yStart + (MyFont.text_mini_white.GetHeight() + 8) * i, 2);
                    }
*//*
               }
           }*/
    }
}