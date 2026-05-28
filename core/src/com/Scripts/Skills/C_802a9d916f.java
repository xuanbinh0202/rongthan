package com.Scripts.Skills;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Effects.C_e881af25e9;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Monsters.C_d91bd453f1;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_a7c56f31b9;

public class C_802a9d916f {
    public C_b6a425cb3d template;

    private C_22ff7b969a player;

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

    private boolean isLine;

    private long timeLine;

    public C_802a9d916f(C_22ff7b969a player, C_b6a425cb3d template, int x, int y) {
        this.player = player;
        this.template = template;
        isLine = template.isLine;
        va = 24576;
        xEnd = xStart = this.x = x;
        yEnd = yStart = this.y = y;
        if (player.monsterFocus == null) {
            target = player.playerFocus;
        } else {
            target = player.monsterFocus;
        }
        if (target != null) {
            xEnd = target.x;
            yEnd = target.y - target.h * 2 / 3;
            // SetAngle(Utils.Angle(xEnd - x, yEnd - y));
            if (isLine) {
                int dx = player.x - target.x;
                int dy = player.y - target.y;
                if (Math.abs(dx) < 200 && Math.abs(dy) < 200) {
                    if (Math.abs(dx) >= Math.abs(dy)) {
                        xEnd = xStart + 200 * (dx < 0 ? 1 : -1);
                    } else {
                        yEnd = yStart + 200 * (dy < 0 ? 1 : -1);
                    }
                }
                if (dy == 0 && Math.abs(xStart - xEnd) > 200) {
                    yEnd = y;
                }
            }
            m_68d8f90c4c(C_2851929e80.m_61b3777f5e(xEnd - xStart, yEnd - yStart));
            //SetAngle(Utils.Angle(xStart - xEnd, yStart - yEnd));
        }
        if (!template.isTarget) {
            target = player;
        }
    }

    public void Paint(C_a97feab23d g) {
        if (status == 0 && template.bullet.icon.Count() > 0) {
            if (template.isLine) {
                if (xStart != xEnd || yStart != yEnd) {
                    if (Math.abs(xStart - xEnd) >= Math.abs(yStart - yEnd)) {
                        int v_8c02893faf = xEnd > xStart ? 1 : -1;
                        for (int i = 10; i < (xEnd - xStart) * v_8c02893faf - 10; i += 2) {
                            int num = 0;
                            if (yStart != yEnd) {
                                num = i * (yEnd - yStart) / (xEnd - xStart);
                            }
                            if ((yEnd > yStart && num < 0) || (yEnd < yStart && num > 0)) {
                                num *= (-1);
                            }
                            C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(1), xStart + i * v_8c02893faf, yStart + num, angle);
                        }
                    } else {
                        int v_8c02893faf = yEnd > yStart ? 1 : -1;
                        for (int i = 10; i < (yEnd - yStart) * v_8c02893faf - 10; i += 2) {
                            int num = 0;
                            if (xStart != xEnd) {
                                num = i * (xEnd - xStart) / (yEnd - yStart);
                            }
                            if ((xEnd > xStart && num < 0) || (xEnd < xStart && num > 0)) {
                                num *= (-1);
                            }
                            C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(1), xStart + num, yStart + i * v_8c02893faf, angle);
                        }
                    }
                    C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(0), xStart, yStart, angle);
                    C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(2), xEnd, yEnd, angle);
                }
            } else {
                C_26cac87e5f.instance.m_e54fff262e(g, template.bullet.icon.Get(tick), x, y, angle);
            }
        }
    }

    public void Update() {
        if (status == 2) {
            // stop
            return;
        }
        if (template.isTarget && target == null) {
            m_d13e04f132();
            return;
        }
        if (status == 0) {
            // update đạn bay
            if (!template.isTarget) {
                status = 1;
                if (player.equals(C_22ff7b969a.me)) {
                    C_a7c56f31b9.instance.m_8e3471d031(null);
                }
                return;
            }
            boolean v_1a85bc60bf = false;
            long v_0710445881 = C_2851929e80.m_2f44611abc();
            if (template.bullet.icon.Count() > 0 && !template.isLine) {
                if (currentTick == 0) {
                    currentTick = v_0710445881;
                } else if (v_0710445881 - currentTick > template.bullet.delay) {
                    currentTick = v_0710445881;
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
                        if (!v_1a85bc60bf) {
                            v_1a85bc60bf = true;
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
            if (isLine) {
                if (timeLine == 0) {
                    timeLine = v_0710445881;
                } else if (v_0710445881 - timeLine > template.bullet.delay) {
                    isLine = false;
                    v_1a85bc60bf = true;
                }
            }
            if ((v_1a85bc60bf && !isLine) || template.bullet.icon.Count() == 0) {
                status = 1;
                if (player.equals(C_22ff7b969a.me)) {
                    C_a7c56f31b9.instance.m_8e3471d031(target);
                }
            }
            return;
        }
        if (status == 1) {
            // update nổ
            if (target instanceof C_d91bd453f1) {
                ((C_d91bd453f1) target).m_91e2ec8446();
            }
            if (target != player) {
                target.dir = player.x > target.x ? 1 : -1;
                if (template.bullet.icon.Count() == 0) {
                    target.effects.Add(new C_ae0c266a56(target, 13, 1, 0, target.h / 2, player.x > target.x ? C_e21e0cb3e3.BOTTOM_RIGHT : C_e21e0cb3e3.BOTTOM_LEFT, player.x > target.x ? 0 : 2));
                }
            }
            C_e881af25e9 effectImage = new C_e881af25e9(-1, 0, 0, template.explode.delay, template.explode.icon);
            target.effects.Add(new C_ae0c266a56(target, effectImage, 1, 0, target.h * 2 / 3, C_e21e0cb3e3.VCENTER_HCENTER, player.x > target.x ? 2 : 0));
            m_d13e04f132();
        }
    }

    public void m_d13e04f132() {
        status = 2;
        player.dart = null;
        //player.skillPaint = null;
        if (template.isLine || target == null)
            player.skillPaint = null;

        if (!player.m_848e599ccb()) {
            if (player.m_4b0f954f58()) {
                player.m_477a571782(C_36d1d728bc.STAND);
            } else {
                player.m_477a571782(C_36d1d728bc.FALL);
            }
        }
    }

    public void m_68d8f90c4c(int angle) {
        this.angle = angle;
        vx = va * C_2851929e80.cos(angle) >> 10;
        vy = va * C_2851929e80.sin(angle) >> 10;
    }
}