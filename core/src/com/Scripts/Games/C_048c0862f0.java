package com.Scripts.Games;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_d52334bc0e;

public class C_048c0862f0 {
    public int x;

    public int y;

    public int width;

    public int height;

    public static C_05bd58bbbc imgBgr = C_19d3544ad4.m_641c80751b("MainImages/GamePads/MovePad_1");

    public static C_05bd58bbbc imgMove = C_19d3544ad4.m_641c80751b("MainImages/GamePads/MovePad_2");

    public int yMove;

    public int xMove;

    private int deltaX;

    private int deltaY;

    private int delta;

    private int angle;

    public static int max = 50;

    public boolean isPointerClicked;

    public C_048c0862f0() {
        width = imgMove.m_07a912561e();
        height = imgMove.m_831f5eb1fe();
        xMove = x = 125 + width / 2;
        yMove = y = C_19d3544ad4.h - 100 - height / 2;
    }

    public void paint(C_a97feab23d g) {
        g.m_ce36af8041(imgBgr, x, y, C_a97feab23d.HCENTER | C_a97feab23d.VCENTER);
        g.m_ce36af8041(imgMove, xMove, yMove, C_a97feab23d.HCENTER | C_a97feab23d.VCENTER);
    }

    public void update() {

    }

    public void PointerClicked(int x, int y) {

        if (x >= this.x - this.width / 2 && x <= this.x + this.width / 2 && y >= this.y - this.height / 2 && y <= this.y + this.height / 2) {
            isPointerClicked = true;
        } else {
            isPointerClicked = false;
        }
    }

    public void PointerMove(int x, int y) {
        if (!isPointerClicked) {
            return;
        }
        C_d52334bc0e.instance.gameScreen.auto = 0;
        C_d52334bc0e.instance.gameScreen.isAutoPlay = false;
        deltaX = x - this.x;
        deltaY = y - this.y;

        if (Math.abs(deltaX) <= 4 && Math.abs(deltaY) <= 4) {
            return;
        }
        delta = (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);

        if (delta > max) {
            xMove = this.x + deltaX * max / delta;
            yMove = this.y + deltaY * max / delta;
        } else {
            xMove = x;
            yMove = y;
        }

        angle = C_2851929e80.m_61b3777f5e(deltaX, deltaY);
        if ((angle <= 360 && angle >= 340) || (angle >= 0 && angle <= 20)) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveDown = false;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveRight = true;
        } else if (angle > 20 && angle < 70) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveDown = true;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveRight = true;
        } else if (angle >= 70 && angle <= 110) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveDown = true;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveRight = false;
        } else if (angle > 110 && angle < 160) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveDown = true;
            C_22ff7b969a.isMoveLeft = true;
            C_22ff7b969a.isMoveRight = false;
        } else if (angle >= 160 && angle <= 200) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveDown = false;
            C_22ff7b969a.isMoveLeft = true;
            C_22ff7b969a.isMoveRight = false;
        } else if (angle > 200 && angle < 250) {
            C_22ff7b969a.isMoveUp = true;
            C_22ff7b969a.isMoveDown = false;
            C_22ff7b969a.isMoveLeft = true;
            C_22ff7b969a.isMoveRight = false;
        } else if (angle >= 250 && angle <= 290) {
            C_22ff7b969a.isMoveUp = true;
            C_22ff7b969a.isMoveDown = false;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveRight = false;
        } else if (angle > 290 && angle < 340) {
            C_22ff7b969a.isMoveUp = true;
            C_22ff7b969a.isMoveDown = false;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveRight = true;
        }
    }

    public void PointerReleased(int x, int y) {
        if (isPointerClicked) {
            C_22ff7b969a.isMoveUp = false;
            C_22ff7b969a.isMoveRight = false;
            C_22ff7b969a.isMoveLeft = false;
            C_22ff7b969a.isMoveDown = false;
        }
        isPointerClicked = false;
        xMove = this.x;
        yMove = this.y;
    }
}
