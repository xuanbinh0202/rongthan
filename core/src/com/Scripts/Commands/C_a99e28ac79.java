package com.Scripts.Commands;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_d52334bc0e;

public class C_a99e28ac79 {
    public String caption;

    public String[] subCaption;

    public C_e925b2220a actionListener;

    public int actionId;

    public int x;

    public int y;

    public int w;

    public int h;

    public boolean isFocus;

    public Object _object;

    public boolean isShow;

    public C_05bd58bbbc image;

    public C_05bd58bbbc imageFocus;

    public C_05bd58bbbc imageClick;

    public boolean isClick;

    public int anchor = C_e21e0cb3e3.TOP_LEFT;

    public boolean isFollowWithCamera = false;

    public static C_05bd58bbbc imgButtonMini;

    public static C_05bd58bbbc imgButtonMiniClicked;

    public static C_05bd58bbbc imgButtonMiniFocus;

    private static C_05bd58bbbc imgButton;

    private static C_05bd58bbbc imgButtonClicked;

    private static C_05bd58bbbc imgButtonFocus;

    public boolean isZoomText = true;


    static {
        imgButtonMini = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd_mini");
        imgButtonMiniClicked = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd_mini_click");
        imgButtonMiniFocus = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd_mini_focus");
        imgButton = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd");
        imgButtonClicked = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd_click");
        imgButtonFocus = C_19d3544ad4.m_641c80751b("MainImages/GameCanvas/btn_cmd_focus");
    }

    public C_a99e28ac79() {
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public C_a99e28ac79(C_05bd58bbbc image, C_05bd58bbbc imageFocus, C_05bd58bbbc imageClick, C_e925b2220a actionListener, int action, Object p) {
        this.image = image;
        this.imageFocus = imageFocus;
        this.imageClick = imageClick;
        actionId = action;
        this.actionListener = actionListener;
        this._object = p;
        if (image != null) {
            w = image.m_07a912561e();
            h = image.m_831f5eb1fe();
        } else {
            w = 90;
            h = 90;
        }
        isShow = true;
        anchor = C_e21e0cb3e3.TOP_LEFT;
    }

    public C_a99e28ac79(String image, String imageFocus, String imageClick, String caption, C_e925b2220a actionListener, int action, Object p) {
        this.caption = caption;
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

    public C_a99e28ac79(String image, String imageFocus, String imageClick, C_e925b2220a actionListener, int action, Object p) {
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

    public C_a99e28ac79(String caption, C_e925b2220a actionListener, int action, Object p) {
        image = imgButton;
        imageFocus = imgButtonFocus;
        imageClick = imgButtonClicked;
        this.caption = caption;
        actionId = action;
        this.actionListener = actionListener;
        _object = p;
        w = 220;
        h = 65;
        isShow = true;
    }

    public C_a99e28ac79(String caption, C_e925b2220a actionListener, int action) {
        image = imgButton;
        imageFocus = imgButtonFocus;
        imageClick = imgButtonClicked;
        this.caption = caption;
        actionId = action;
        this.actionListener = actionListener;
        _object = null;
        w = 220;
        h = 65;
        isShow = true;
    }

    public void Paint(C_a97feab23d g) {
        if (!isShow) {
            return;
        }
        if (image != null && imageFocus != null) {
            if (anchor == C_e21e0cb3e3.TOP_LEFT) {
                if (isClick) {
                    g.m_ce36af8041(imageClick, x, y);
                } else {
                    g.m_ce36af8041(!isFocus ? image : imageFocus, x, y);
                }
            } else if (anchor == C_e21e0cb3e3.VCENTER_HCENTER) {
                if (isClick) {
                    g.m_ce36af8041(imageClick, x, y, C_e21e0cb3e3.VCENTER_HCENTER);
                } else {
                    g.m_ce36af8041(!isFocus ? image : imageFocus, x, y, C_e21e0cb3e3.VCENTER_HCENTER);
                }
            }
            if (isClick && isZoomText) {
                C_7cc051e905.text_mini_white.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_mini_white.m_831f5eb1fe()) / 2 - 1, 2);
            } else if (isFocus) {
                C_7cc051e905.text_white.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_white.m_831f5eb1fe()) / 2 - 1, 2);
            } else {
                C_7cc051e905.text_white.m_c444e8768f(g, caption, x + w / 2, y + (h - C_7cc051e905.text_white.m_831f5eb1fe()) / 2 - 1, 2);
            }
        }
    }

    public boolean PointerClicked(int x, int y) {
        if (!isShow) {
            isClick = false;
            isFocus = false;
            return false;
        }
        int v_14086587bb = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmx) : 0);
        int v_754462b2b7 = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmy) : 0);
        if (anchor == C_e21e0cb3e3.VCENTER_HCENTER) {
            v_14086587bb -= w / 2;
            v_754462b2b7 -= h / 2;
        }
        if (x >= this.x + v_14086587bb && x <= this.x + w + v_14086587bb
                && y >= this.y + v_754462b2b7 && y <= this.y + h + v_754462b2b7) {
            isClick = true;
            return true;
        } else {
            isClick = false;
        }
        return false;
    }

    public boolean PointerReleased(int x, int y) {
        if (!isShow) {
            isClick = false;
            isFocus = false;
            return false;
        }
        int v_14086587bb = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmx) : 0);
        int v_754462b2b7 = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmy) : 0);
        if (anchor == C_e21e0cb3e3.VCENTER_HCENTER) {
            v_14086587bb -= w / 2;
            v_754462b2b7 -= h / 2;
        }
        if (!isClick) {
            isClick = false;
            return false;
        }
        isClick = false;
        if (x >= this.x + v_14086587bb && x <= this.x + w + v_14086587bb
                && y >= this.y + v_754462b2b7 && y <= this.y + h + v_754462b2b7) {
            if (Math.abs(C_19d3544ad4.PointerReleaseX - C_19d3544ad4.PointerClickX) < 40
                    && Math.abs(C_19d3544ad4.PointerReleaseY - C_19d3544ad4.PointerClickY) < 40) {
                PerformAction();
            }

            return true;
        }
        return false;
    }

    public boolean PointerMove(int x, int y) {
        if (!isShow) {
            isClick = false;
            isFocus = false;
            return false;
        }
        int v_14086587bb = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmx) : 0);
        int v_754462b2b7 = (isFollowWithCamera ? (-C_d52334bc0e.instance.gameScreen.cmy) : 0);
        if (anchor == C_e21e0cb3e3.VCENTER_HCENTER) {
            v_14086587bb -= w / 2;
            v_754462b2b7 -= h / 2;
        }
        if (x >= this.x + v_14086587bb && x <= this.x + w + v_14086587bb
                && y >= this.y + v_754462b2b7 && y <= this.y + h + v_754462b2b7) {
            isFocus = true;
            return true;
        } else {
            isFocus = false;
        }
        return false;
    }

    public void PerformAction() {
        if (actionId > 0 && actionListener != null) {
            C_8a16424191.buttonClick();
            isClick = false;
            isFocus = false;
            actionListener.m_be24e1749d(actionId, _object);
        }
    }
}
