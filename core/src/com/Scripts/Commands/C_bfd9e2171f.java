package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Models.C_6dfb2aae24;
import com.Scripts.Screens.C_d52334bc0e;

public class C_bfd9e2171f extends C_a99e28ac79 {
    public long timeClick;

    public C_bfd9e2171f(String image, String imageFocus, String imageClick, C_e925b2220a actionListener, int action, Object p) {
        this.image = C_19d3544ad4.m_641c80751b(image);
        this.imageFocus = C_19d3544ad4.m_641c80751b(imageFocus);
        this.imageClick = C_19d3544ad4.m_641c80751b(imageClick);
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        if (this.image != null) {
            w = this.image.m_07a912561e();
            h = this.image.m_831f5eb1fe();
        } else {
            w = 90;
            h = 90;
        }
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public void Paint(C_a97feab23d g) {
        super.Paint(g);
        if (isShow && isClick) {
            long v_afa3560d0f = C_2851929e80.m_2f44611abc();
            if (v_afa3560d0f - timeClick > 1000) {
                isClick = false;
                C_d52334bc0e.instance.panel.m_3c645f0aed(C_6dfb2aae24.tabPlayerInMap.type);
                C_d52334bc0e.instance.panel.m_30e852c0f7();
            }
        }
    }

    @Override
    public boolean PointerClicked(int x, int y) {
        if (!isShow) {
            isClick = false;
            isFocus = false;
            return false;
        }
        if (x >= this.x && x <= this.x + w
                && y >= this.y && y <= this.y + h) {
            if (!isClick) {
                timeClick = C_2851929e80.m_2f44611abc();
            }
            isClick = true;
            return true;
        } else {
            isClick = false;
        }
        return false;
    }
}