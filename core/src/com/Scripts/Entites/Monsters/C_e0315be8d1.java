package com.Scripts.Entites.Monsters;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Items.C_132fe1c121;

public class C_e0315be8d1 extends C_d91bd453f1 {
    public int xTo;

    public int yTo;

    public C_2f74640b42<C_02a89de396> itemsBody = new C_2f74640b42<>();

    public C_2f74640b42<C_132fe1c121> options = new C_2f74640b42<>();

    public int stamina;

    public int maxStamina;

    public long damage;

    public int maxExp;

    public int exp;

    public C_e0315be8d1(int templateId) {
        super(templateId);
    }

    @Override
    public void m_b43a0c9961() {
        long v_71d98e444f = C_2851929e80.m_2f44611abc();
        if (x == xTo && y == yTo) {
             /* if (now - lastTimeFrame > 40)
              {
                  lastTimeFrame = now;
                  frameTick++;
              }
              if (frameTick > 30)
              {
                  frameTick = 0;
              }
              int index = 1;
              if (frameTick % 15 < 5)
              {
                  index = 0;
              }
              iconPaint = template.iconsMove[index];
              return;*/
        } else {
            dir = x < xTo ? 1 : -1;
            if (Math.abs(x - xTo) > 500) {
                x += (xTo - x) / 4;
            } else if (Math.abs(x - xTo) < speed) {
                x = xTo;
            } else {
                x += speed * dir;
            }
            if (Math.abs(y - yTo) > 500) {
                y += (yTo - y) / 4;
            } else if (Math.abs(y - yTo) < speed) {
                y = yTo;
            } else {
                y += speed * (y < yTo ? 1 : -1);
            }
        }
        if (frame >= template.iconsMove.Count() || frame < 0) {
            frame = 0;
        } else {
            if (v_71d98e444f - timeFrame >= 100) {
                timeFrame = v_71d98e444f;
                if (frame < template.iconsMove.Count() - 1) {
                    frame++;
                } else {
                    frame = 0;
                }
            }
        }
        iconPaint = template.iconsMove.Get(frame);
    }

    public void m_4865bf63a5(int xTo, int yTo, int speed) {
        this.xTo = xTo;
        this.yTo = yTo;
        this.speed = speed;
        if (speed < 4) {
            this.speed = 4;
        }
        this.status = C_e7c316101f.MOVE;
    }
}