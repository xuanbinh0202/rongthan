package com.Scripts.Entites.Monsters;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_0a98f7f7c1;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Models.Map;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_d52334bc0e;

public class C_d91bd453f1 extends C_aa912bb9b3 {
    public C_eb149aa34d template;

    public boolean isDontMove;

    public int xFirst;

    public int yFirst;

    public int dirV = 1;

    public int timeStatus;

    public int levelStatus;

    public long lastTimeFrame;

    public int iconPaint;

    public int percentHp;

    public int level;

    public C_0a98f7f7c1<C_aa912bb9b3, Long> targets;

    public long timeDie;

    public C_d91bd453f1(int templateId) {
        template = C_49b01cab97.instance.monsterTemplates.Get(templateId);
        status = C_e7c316101f.MOVE;
        targets = new C_0a98f7f7c1<>();
        Init();
    }

    public void Init() {
        w = template.w;
        h = template.h;
    }

    @Override
    public void Paint(C_a97feab23d g) {
        try {
            if (!m_f7cb118140()) {
                return;
            }
            if (status != C_e7c316101f.DEAD) {
                if (!isChocolate) {
                    int _dx = (int) (template.dx * C_a97feab23d.zoomLevel);
                    int _dy = (int) (template.dy * C_a97feab23d.zoomLevel);
                    C_26cac87e5f.instance.m_257a3bb7d8(g, iconPaint, x + _dx, y + _dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
                    //GraphicManager.instance.Draw(g, iconPaint, x + template.dx, y + template.dx, (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
                }
                for (C_92db69fc0e v_4e58d9de26 : effects) {
                    v_4e58d9de26.Paint(g);
                }
                if (C_22ff7b969a.me.monsterFocus != null && C_22ff7b969a.me.monsterFocus.equals(this)) {
                    try {
                        m_9ae5870a21(g, x, y - h);
                    } catch (Exception ex) {
                        C_c1ab3d310e.m_0a0c2016d4(ex);
                    }
                }
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_9ae5870a21(C_a97feab23d g, int x, int y) {
        if (levelStatus == 1) {
            C_7cc051e905.text_red.m_c444e8768f(g, "Tinh Ranh", x, y - 20, 2, C_7cc051e905.text_grey);
        } else if (levelStatus == 2) {
            C_7cc051e905.text_red.m_c444e8768f(g, "Thủ Lĩnh", x, y - 20, 2, C_7cc051e905.text_grey);
        } else if (levelStatus == 3) {
            C_7cc051e905.text_red.m_c444e8768f(g, "Tà Thần", x, y - 20, 2, C_7cc051e905.text_grey);
        }
        g.m_ce36af8041(C_cc9dce58d5.imgSelect, x, y - 10, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

    @Override
    public void m_78251409c7() {
        if (status == C_e7c316101f.DEAD) {
            xSd = ySd = -100;
            return;
        }
        super.m_78251409c7();
    }

    @Override
    public void Update() {
        super.Update();
        switch (status) {
            case C_e7c316101f.START_DEAD:
                m_0fbcfe27ce();
                break;

            case C_e7c316101f.MOVE:
                if (isBlind || isChocolate) {
                    break;
                }
                timeStatus = 0;
                m_b43a0c9961();
                break;
            case C_e7c316101f.ATTACK:
                if (isBlind || isChocolate) {
                    break;
                }
                m_10a6c9dc4b();
                break;
            case C_e7c316101f.INJURE:
                m_dd51847224();
                break;
        }
    }

    public void m_0fbcfe27ce() {
        isDontMove = false;
        iconPaint = template.iconInjure;
        long v_e1258dc0fa = C_2851929e80.m_2f44611abc();
        if (timeDie == 0) {
            timeDie = v_e1258dc0fa;
            return;
        }
        long time = v_e1258dc0fa - timeDie;
        if (time < 500) {
            if (template.type == C_81ed51ceea.FLY) {
                if (time < 100) {
                    x -= (int) (time / 5) * dir;
                    y -= (int) (time / 5);
                } else if (!Map.m_e83343874a(x, y)) {
                    x -= dir * 3;
                    y += (int) (time / 10);
                }
            } else {
                x -= dir * 3;
                if (time % 100 < 50) {
                    y -= (int) (time % 5) * 3;
                } else if (!Map.m_e83343874a(x, y)) {
                    y += (int) (time % 5) * 3;
                }
            }
            return;
        }
        C_d52334bc0e.instance.gameScreen.effects.Add(new C_ae0c266a56(17, 1, x, y - h / 2, C_e21e0cb3e3.VCENTER_HCENTER, 0));
        x = (y = -100);
        status = C_e7c316101f.DEAD;
        timeStatus = 0;
        if (C_22ff7b969a.me.monsterFocus == this) {
            C_22ff7b969a.me.monsterFocus = null;
        }
    }

    public void m_10a6c9dc4b() {
        iconPaint = template.iconAttack;
        if (targets.Count() == 0) {
            status = C_e7c316101f.MOVE;
            return;
        }
        dir = (targets.ElementAt(0).getKey().x > x) ? 1 : (-1);
        for (int i = 0; i < targets.Count(); i++) {
            C_49b01cab97.instance.darts.Add(new C_03a9584b3b(this, targets.ElementAt(i).getKey(), targets.ElementAt(i).getValue()));
        }
        targets.Clear();
    }

    public void m_91e2ec8446() {
        if (status == C_e7c316101f.ATTACK || m_848e599ccb()) {
            return;
        }
        timeStatus = 5;
        status = C_e7c316101f.INJURE;
        if (template.type != 0 && template.speed > 0 && Math.abs(x - xFirst) < 30) {
            x -= 10 * dir;
        }
    }

    private void m_dd51847224() {
        iconPaint = template.iconInjure;
        timeStatus--;
        if (timeStatus <= 0) {
            if (isDie || hp <= 0) {
                status = C_e7c316101f.START_DEAD;
            } else {
                timeStatus = 0;
                status = C_e7c316101f.MOVE;
            }
        }
    }

    public void m_b43a0c9961() {
        try {
            long v_e1258dc0fa = C_2851929e80.m_2f44611abc();
            switch (template.type) {
                case C_81ed51ceea.STAND: {
                    if (v_e1258dc0fa - lastTimeFrame > 40) {
                        lastTimeFrame = v_e1258dc0fa;
                        frameTick++;
                    }
                    if (frameTick > 30) {
                        frameTick = 0;
                    }
                    int index = 1;
                    if (frameTick % 15 < 5) {
                        index = 0;
                    }
                    iconPaint = template.iconsMove.Get(index);
                    return;
                }

                case C_81ed51ceea.RUN: {
                    if (v_e1258dc0fa - lastTimeFrame > 40) {
                        lastTimeFrame = v_e1258dc0fa;
                        return;
                    }
                    x += template.speed * dir;
                    if (x > xFirst + template.rangeMove) {
                        dir = -1;
                    } else if (x < xFirst - template.rangeMove) {
                        dir = 1;
                    }
                    break;
                }

                case C_81ed51ceea.FLY: {
                    x += template.speed * dir;
                    if (v_e1258dc0fa - lastTimeFrame > 100) {
                        lastTimeFrame = v_e1258dc0fa;
                        y += template.speed * dirV;
                    }
                    if (x > xFirst + template.rangeMove) {
                        dir = -1;
                    } else if (x < xFirst - template.rangeMove) {
                        dir = 1;
                    }
                    if (y > yFirst + template.rangeMove / 2) {
                        dirV = -1;
                    } else if (y < yFirst - template.rangeMove / 2) {
                        dirV = 1;
                    }
                    break;
                }
            }
            if (frame >= template.iconsMove.Count() || frame < 0) {
                frame = 0;
            } else {
                if (v_e1258dc0fa - timeFrame >= 100) {
                    timeFrame = v_e1258dc0fa;
                    if (frame < template.iconsMove.Count() - 1) {
                        frame++;
                    } else {
                        frame = 0;
                    }
                }
            }
            iconPaint = template.iconsMove.Get(frame);
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_9be481cf44(C_aa912bb9b3 player, long damage) {
        if (targets.ContainsKey(player)) {
            long num = targets.Get(player) + damage;
            targets.Add(player, num);
        } else {
            targets.Add(player, damage);
        }
        status = C_e7c316101f.ATTACK;
    }

    public void m_5b60d303b9() {
        timeDie = C_2851929e80.m_2f44611abc();
        hp = 0;
        isDie = true;
        status = C_e7c316101f.START_DEAD;
    }

    public void m_d2aae66d31(int status) {
        if (status == 0) {
            this.status = C_e7c316101f.MOVE;
        } else {
            this.status = C_e7c316101f.DEAD;
            x = -100;
            y = -100;
        }
    }

    public boolean m_848e599ccb() {
        return hp <= 0 || isDie || status == C_e7c316101f.DEAD;
    }


}
