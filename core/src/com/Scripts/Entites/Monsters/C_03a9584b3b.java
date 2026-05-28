package com.Scripts.Entites.Monsters;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Effects.C_e881af25e9;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_df178e1a02;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_d52334bc0e;

public class C_03a9584b3b {
    public C_96314e1451 template;

    private C_d91bd453f1 monster;

    private C_aa912bb9b3 target;

    private int status;

    private int tick;

    private long currentTick;

    private int vx;

    private int vy;

    private int va;

    private int xStart;

    private int yStart;

    private int xEnd;

    private int yEnd;

    private int x;

    private int y;

    private int dx;

    private int dy;

    private int angle;

    private int timeFly;

    private long damage;

    public C_03a9584b3b(C_d91bd453f1 monster, C_aa912bb9b3 target, long damage) {
        this.monster = monster;
        this.template = monster.template.dart;
        this.damage = damage;
        this.target = target;
        va = 24576;
        int dir = monster.x > target.x ? 1 : -1;
        xStart = x = monster.x - monster.w / 2 * dir;
        yStart = y = monster.y - monster.h * 2 / 3;
        xEnd = target.x;
        yEnd = target.y - target.h * 2 / 3;
        if (template.isMeteorite) {
            x = xStart = xEnd;
            y = yStart = C_d52334bc0e.instance.gameScreen.cmy;
        }
        m_68d8f90c4c(C_2851929e80.m_61b3777f5e(xEnd - xStart, yEnd - yStart));
    }

    public void Paint(C_a97feab23d g) {
        try {
            if (status == 0 && template.light.icon.Count() > 0) {
                C_26cac87e5f.instance.m_e54fff262e(g, template.light.icon.Get(tick), xStart, yStart, angle);
                return;
            }
            if (status == 1 && template.bullet.icon.Count() > 0) {
                C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(tick), x, y, angle);
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }

    }

    public void Update() {
        if (status == 3) {
            // stop
            return;
        }
        if (target instanceof C_22ff7b969a && target.id != C_22ff7b969a.me.id && C_d52334bc0e.instance.gameScreen.m_149eb8d0f9(target.id) == null) {
            m_d13e04f132();
            return;
        }
        if (target instanceof C_d91bd453f1 && C_d52334bc0e.instance.gameScreen.m_7bb03ee768(target.id) == null) {
            m_d13e04f132();
            return;
        }
        if (status == 0) {
            if (template.light.icon.Count() > 0) {
                long v_41b43975ed = C_2851929e80.m_2f44611abc();
                if (currentTick == 0) {
                    currentTick = v_41b43975ed;
                } else if (v_41b43975ed - currentTick > template.light.delay) {
                    currentTick = v_41b43975ed;
                    if (tick < template.light.icon.Count() - 1) {
                        tick++;
                    } else {
                        tick = 0;
                        currentTick = 0;
                        status = 1;
                    }
                }
            } else {
                status = 1;
            }
            return;
        }
        if (status == 1) {
            // update đạn bay
            boolean v_76a30848da = false;
            long v_41b43975ed = C_2851929e80.m_2f44611abc();
            if (template.bullet.icon.Count() > 0) {
                if (currentTick == 0) {
                    currentTick = v_41b43975ed;
                } else if (v_41b43975ed - currentTick > template.bullet.delay) {
                    currentTick = v_41b43975ed;
                    if (tick < template.bullet.icon.Count() - 1) {
                        tick++;
                    } else {
                        tick = 0;
                    }
                }
                for (int i = 0; i < 2; i++) {
                    dx = target.x - x;
                    dy = target.y - target.h * 2 / 3 - y;
                    timeFly++;
                    if ((Math.abs(dx) < target.w / 2 && Math.abs(dy) < target.h) || timeFly > 180) {
                        if (!v_76a30848da) {
                            v_76a30848da = true;
                            break;
                        }
                    }
                    int angle = C_2851929e80.m_61b3777f5e(dx, dy);
                    if (Math.abs(angle - this.angle) < 90 || dx * dx + dy * dy > 4096) {
                        if (Math.abs(angle - this.angle) < 15) {
                            this.angle = angle;
                        } else if ((angle - this.angle >= 0 && angle - this.angle < 180) || angle - this.angle < -180) {
                            this.angle = C_2851929e80.fixangle(this.angle + 15);
                        } else {
                            this.angle = C_2851929e80.fixangle(this.angle - 15);
                        }
                    }
                    if (va < 16384) {
                        va += 2048;
                    }
                    vx = va * C_2851929e80.cos(this.angle) >> 10;
                    vy = va * C_2851929e80.sin(this.angle) >> 10;
                    x += (dx + vx) >> 10;
                    y += (dy + vy) >> 10;
                }
            }
            if (v_76a30848da || template.bullet.icon.Count() == 0) {
                status = 2;
            }
            return;
        }
        if (status == 2) {
            // update nổ
            if (target instanceof C_22ff7b969a) {
                C_22ff7b969a player = (C_22ff7b969a) target;
                player.m_0cacfc52df(damage, false);

            }
            if (template.isMeteorite) {
                C_df178e1a02.tShock = 10;
            }
            C_e881af25e9 effectImage = new C_e881af25e9(-1, 0, 0, template.explode.delay, template.explode.icon);
            target.effects.Add(new C_ae0c266a56(target, effectImage, 1, 0, target.h * 2 / 3, C_e21e0cb3e3.VCENTER_HCENTER, monster.x > target.x ? 2 : 0));
            m_d13e04f132();
        }
    }

    public void m_d13e04f132() {
        status = 3;
        C_49b01cab97.instance.darts.Remove(this);
    }

    public void m_68d8f90c4c(int angle) {
        this.angle = angle;
        vx = va * C_2851929e80.cos(angle) >> 10;
        vy = va * C_2851929e80.sin(angle) >> 10;
    }
}