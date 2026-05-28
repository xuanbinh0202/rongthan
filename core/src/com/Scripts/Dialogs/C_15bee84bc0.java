package com.Scripts.Dialogs;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_d52334bc0e;
import com.badlogic.gdx.graphics.Color;

public class C_15bee84bc0 implements C_e925b2220a {
    public int x;

    public int y;

    public int w;

    public int h;

    public C_a99e28ac79[] commands;

    public C_e925b2220a actionListener;

    public C_05bd58bbbc imgBar;

    public int indexSelect = -1;

    public boolean isShow;

    public boolean isClickOut;

    public int yMax;

    public int yMin;

    public boolean isClose;

    public C_15bee84bc0() {
        imgBar = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/Menus/img_menu_bar");
        w = imgBar.m_07a912561e();
        h = imgBar.m_831f5eb1fe();
        x = (C_19d3544ad4.w - w) / 2;
        y = C_19d3544ad4.h - h - 50;
        yMax = C_19d3544ad4.h;
        yMin = y;
        commands = new C_a99e28ac79[7];
        for (int i = 0; i < commands.length; i++) {
            commands[i] = new C_a99e28ac79();
            switch (i) {
                case 0: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_top");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_top_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_top_click");
                    break;
                }
                case 1: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_market");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_market_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_market_click");
                    break;
                }
                case 2: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_task");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_task_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_task_click");
                    break;
                }
                case 3: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_clan");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_clan_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_clan_click");
                    break;
                }
                case 4: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_gift");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_gift_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_gift_click");
                    break;
                }
                case 5: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_lucky");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_lucky_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_lucky_click");
                    break;
                }
                case 6: {
                    commands[i].image = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_option");
                    commands[i].imageFocus = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_option_focus");
                    commands[i].imageClick = C_19d3544ad4.m_641c80751b("MainImages/GameScrs/img_option_click");
                    break;
                }
            }
            commands[i].actionListener = this;
            commands[i]._object = i;
            commands[i].actionId = i + 1;
            commands[i].w = commands[i].image.m_07a912561e();
            commands[i].h = commands[i].image.m_831f5eb1fe();
        }
    }

    public void m_5d0bdef919() {
        for (int i = 0; i < commands.length; i++) {
            commands[i].x = x + 53 + 100 * i;
            commands[i].y = y + (h - 20 - commands[i].image.m_831f5eb1fe());
        }
    }

    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1: {
                indexSelect = (int) p;
                Close();
                C_a7c56f31b9.instance.m_c7e1148cf7();
                break;
            }
            case 2: {
                indexSelect = (int) p;
                Close();
                C_a7c56f31b9.instance.m_6efb022a33(-1, -1, -1, -1, -1);
                break;
            }
            case 3: {
                indexSelect = (int) p;
                Close();
                C_d52334bc0e.instance.panel.m_3c645f0aed(4);
                C_d52334bc0e.instance.panel.m_30e852c0f7();
                break;
            }
            case 4: {
                indexSelect = (int) p;
                Close();
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_b51320a311(-1, -1, null);
                break;
            }
            case 5: {
                indexSelect = (int) p;
                Close();
                C_9ea9b939e7.m_9e9ddb7e71();
                C_a7c56f31b9.m_58ff7e1bee(-1, -1);
                break;
            }
            case 6: {
                indexSelect = (int) p;
                Close();
                C_a7c56f31b9.instance.m_3c774a81cf();
                break;
            }
            case 7: {
                indexSelect = (int) p;
                Close();
                C_d52334bc0e.instance.gameScreen.m_703eded855();
                break;
            }
        }
    }

    public void Update() {
        if (!isClose) {
            if (y > yMin) {
                int num = y - yMin >> 1;
                if (num < 1) {
                    num = 1;
                }
                y -= num;
            }
        } else {
            if (y < yMax) {
                int num = yMax - this.y >> 1;
                if (num < 1) {
                    num = 1;
                }
                y += num;
            } else {
                isShow = false;
            }
        }
        m_5d0bdef919();
    }

    public void Paint(C_a97feab23d g) {
        if (!isShow) {
            return;
        }
        g.m_ce36af8041(imgBar, x, y);
        for (int i = 0; i < commands.length; i++) {
            commands[i].Paint(g);
            if (i == 4 && C_d52334bc0e.instance.panel.m_d51a72866e() && C_19d3544ad4.gameTick % 30 < 15) {
                g.m_ce36af8041(C_cc9dce58d5.imgLight, commands[i].x + commands[i].w / 2, commands[i].y + commands[i].h / 2, C_e21e0cb3e3.VCENTER_HCENTER);
            }
            if (indexSelect == i) {
                g.m_d217a1c998(Color.WHITE);
                g.m_a4c9c8359f(commands[i].x - 10, y + 15, commands[i].w + 20, 95);
            }
        }
    }

    public void PointerClicked(int x, int y) {
        if (x < this.x || x > this.x + w || y < this.y || y > this.y + h) {
            isClickOut = true;
            return;
        }
        for (int i = 0; i < commands.length; i++) {
            commands[i].PointerClicked(x, y);
        }
    }

    public void PointerReleased(int x, int y) {
        if (isClickOut && (x < this.x || x > this.x + w || y < this.y || y > this.y + h)) {
            Close();
            return;
        }
        for (int i = 0; i < commands.length; i++) {
            commands[i].PointerReleased(x, y);
        }
    }

    public void PointerMove(int x, int y) {
        for (int i = 0; i < commands.length; i++) {
            commands[i].PointerMove(x, y);
        }
    }

    public void m_30e852c0f7() {
        isClose = false;
        indexSelect = -1;
        y = yMax;
        isShow = true;
    }

    public void Close() {
        isShow = false;
    }
}
