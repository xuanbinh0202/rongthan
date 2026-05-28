package com.Scripts.Frames;

import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_d52334bc0e;

public class C_a4571c7196 {
    public C_3062ce2873 template;

    public int x;

    public int y;

    public int dir;

    public int speed;

    public int disX;

    public int playerX;

    public boolean isStart;

    public boolean isEnd;

    public boolean isShow;

    public void m_8534710875(C_a97feab23d g) {
        if (template.layer == 1 && (isStart || isEnd)) {
            template.Paint(g, x, y, dir);
        }
    }

    public void m_65f5888081(C_a97feab23d g) {
        if (template.layer == 0 && (isStart || isEnd)) {
            template.Paint(g, x, y, dir);
        }
    }

    public void m_122c0ffffb(C_22ff7b969a player) {
        if (player.ySd - player.y <= 60) {
            playerX = player.x;
        }
        if (disX < 300) {
            disX = Math.abs(playerX - player.x);
        }
        if (disX >= 210 && player.ySd - player.y > 90 && !isStart && !isEnd) {
            dir = player.dir;
            speed = 50;
            if (dir < 0) {
                x = C_d52334bc0e.instance.gameScreen.cmx + C_d52334bc0e.instance.w + 50;
            } else if (dir == 1) {
                x = C_d52334bc0e.instance.gameScreen.cmx - 100;
            }
            y = player.y;
            isEnd = false;
            isShow = false;
            isStart = true;
        }
    }

    public void m_d28fbb2677(C_22ff7b969a player) {
        if (player.ySd - player.y < 72 && !isEnd) {
            isStart = false;
            isShow = false;
            disX = 0;
            isEnd = true;
        }
    }

    public void Update(C_22ff7b969a player) {
        if (isStart && !isShow) {
            y = player.y;
            if (dir == -1 && x - player.x >= speed) {
                x -= speed;
                return;
            }
            if (dir == 1 && player.x - x >= speed) {
                x += speed;
                return;
            }
            x = player.x;
            isShow = true;
            isEnd = false;
        } else if (isShow) {
            if (player.m_848e599ccb() || player.ySd - player.y < 24 || player.m_4b0f954f58(24) || player.status == C_36d1d728bc.STAND) {
                m_d28fbb2677(player);
            }
            dir = player.dir;
            y = player.y;
            x = player.x;
        } else if (isEnd) {
            if (dir == -1 && x > C_d52334bc0e.instance.gameScreen.cmx - 100) {
                x -= 60;
                return;
            }
            if (dir == 1 && x < C_d52334bc0e.instance.gameScreen.cmx + C_d52334bc0e.instance.w + 50) {
                x += 60;
                return;
            }
            isStart = false;
            isShow = false;
            isEnd = false;
        } else if (!isStart || !isShow || !isEnd) {
            x = C_d52334bc0e.instance.gameScreen.cmx - 100;
            y = C_d52334bc0e.instance.gameScreen.cmy - 100;
        }
    }

}