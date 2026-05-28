package com.Scripts.Models;

import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.Entites.Players.C_36d1d728bc;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Networks.C_a540a610b4;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Screens.C_d52334bc0e;

public class C_df178e1a02 {
    public int x;

    public int y;

    private int type;

    private boolean isMe;

    private int y2;

    public C_22ff7b969a player;

    private int dir;

    private boolean isUp;

    private boolean isDown;

    public boolean isPaintFire;

    private int tPrepare;

    private int speed = 5;

    private int tDelayHole;

    private boolean isPaintHole;

    private static C_05bd58bbbc[] imagesSpaceship = new C_05bd58bbbc[2];

    private static C_05bd58bbbc[] imagesSpaceshipVip = new C_05bd58bbbc[2];

    private static C_05bd58bbbc imageHole;

    private boolean isShock;

    public static int tShock;

    private static int[][] iconsFire = new int[][]
            {
                    {88, 89, 90, 91},
                    {254, 255, 256, 257}
            };

    private int ticks;

    private int level;

    private C_05bd58bbbc imageSpaceship;

    private C_05bd58bbbc imageSpaceshipOpen;


    static {
        imageHole = C_19d3544ad4.m_641c80751b("imgHole.png");
        imagesSpaceship[0] = C_19d3544ad4.m_641c80751b("imgSpaceship.png");
        imagesSpaceship[1] = C_19d3544ad4.m_641c80751b("imgSpaceshipOpen.png");
        imagesSpaceshipVip[0] = C_19d3544ad4.m_641c80751b("imgSpaceshipVip.png");
        imagesSpaceshipVip[1] = C_19d3544ad4.m_641c80751b("imgSpaceshipVipOpen.png");
    }

    public C_df178e1a02(C_22ff7b969a player, int type) {
        this.player = player;
        this.x = player.x;
        this.y2 = this.y = 5;
        this.type = type; // 0 người bay lên, 1 người bay xuông
        this.isMe = C_22ff7b969a.me.id == player.id;
        this.dir = player.dir;
        this.tPrepare = 0;
        int num = 0;
        this.level = player.spaceship;
        if (this.level == 0) {
            this.imageSpaceship = imagesSpaceship[0];
            this.imageSpaceshipOpen = imagesSpaceship[1];
        } else {
            this.imageSpaceship = imagesSpaceshipVip[0];
            this.imageSpaceshipOpen = imagesSpaceshipVip[1];
        }
        while (num < 100) {
            num++;
            this.y2 += 18;
            if (Map.m_e83343874a(this.x, this.y2)) {
                if (this.y2 % 36 != 0) {
                    this.y2 -= this.y2 % 36;
                }
                break;
            }
        }
        this.isDown = true;
        C_8a16424191.airShip();
    }

    public void Paint(C_a97feab23d g) {
        if (C_22ff7b969a.isLoadingMap || !m_f7cb118140()) {
            return;
        }
        if (isDown) {
            if (tPrepare > 10) {
                g.m_ce36af8041((dir != 1) ? (x + 11) : (x - 11), y + 2, imageSpaceshipOpen, (dir == 1) ? 2 : 0, C_e21e0cb3e3.BOTTOM_HCENTER);
            } else {
                g.m_ce36af8041(x, y, imageSpaceship, (dir == 1) ? 2 : 0, C_e21e0cb3e3.BOTTOM_HCENTER);
            }
        } else if (tPrepare < 20) {
            g.m_ce36af8041((dir != 1) ? (x + 11) : (x - 11), y + 2, imageSpaceshipOpen, (dir == 1) ? 2 : 0, C_e21e0cb3e3.BOTTOM_HCENTER);
        } else {
            g.m_ce36af8041(x, y, imageSpaceship, (dir == 1) ? 2 : 0, C_e21e0cb3e3.BOTTOM_HCENTER);
        }
        if (isPaintFire && y != -80) {
            if (isDown && tPrepare == 0) {
                C_26cac87e5f.instance.m_e54fff262e(g, iconsFire[level][ticks], x, y + 20, 180f, C_e21e0cb3e3.BOTTOM_HCENTER);
            } else if (isUp) {
                C_26cac87e5f.instance.m_e54fff262e(g, iconsFire[level][ticks], x, y - imageSpaceship.m_831f5eb1fe() - 20, 0, C_e21e0cb3e3.TOP_CENTER);
            }
        }
    }

    public void m_7b550ffacc(C_a97feab23d g) {
        if (C_22ff7b969a.isLoadingMap || !m_f7cb118140() || !isPaintHole) {
            return;
        }
        g.m_ce36af8041(imageHole, x, y2 + 30, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

    private boolean m_f7cb118140() {
        if (y < C_d52334bc0e.instance.gameScreen.cmy - 100) {
            return false;
        }
        if (y > C_d52334bc0e.instance.gameScreen.cmy + C_19d3544ad4.h + 100) {
            return false;
        }
        if (x < C_d52334bc0e.instance.gameScreen.cmx - 100) {
            return false;
        }
        if (x > C_d52334bc0e.instance.gameScreen.cmx + C_19d3544ad4.w + 100) {
            return false;
        }
        return true;
    }

    public void Update() {
        if (isPaintFire && y != -80 && C_19d3544ad4.gameTick % 3 == 0) {
            if (ticks < iconsFire[1].length - 1) {
                ticks++;
            } else {
                ticks = 0;
            }
        }
        if (isDown) {
            isPaintFire = true;
            speed += 2;
            if (y2 - y < speed) {
                y = y2;
                isPaintFire = false;
            } else {
                y += speed;
            }
            if (isMe && type == 1 && C_22ff7b969a.me.isSpaceship) {
                C_22ff7b969a.me.x = x;
                C_22ff7b969a.me.y = y - 30;
                C_22ff7b969a.me.m_477a571782(C_36d1d728bc.FALL);
                C_d52334bc0e.instance.gameScreen.m_44451e8480(x, y);
            }
            if (player != null && !isMe && type == 1 && player.isSpaceship) {
                player.x = x;
                player.y = y - 30;
                player.m_477a571782(C_36d1d728bc.FALL);
            }
            if (Math.abs(y - y2) < 50 && Map.m_e83343874a(x, y)) {
                isPaintHole = true;
                y = y2;
                if (!isShock) {
                    isShock = true;
                    tShock = 10;
                }
                tPrepare++;
                if (tPrepare > 30) {
                    tPrepare = 0;
                    isDown = false;
                    isUp = true;
                    isPaintFire = false;
                }
                if (type == 1) {
                    if (isMe) {
                        C_22ff7b969a.me.isSpaceship = false;
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    } else if (player != null) {
                        player.isSpaceship = false;
                        if (!C_d52334bc0e.instance.gameScreen.players.Contains(player)) {
                            C_d52334bc0e.instance.gameScreen.players.Add(player);
                        }
                    }
                }
            }
        } else if (isUp) {
            tPrepare++;
            if (tPrepare > 30) {
                int num = y2 + 24 - y >> 2;
                if (num > 90) {
                    num = 90;
                }
                y -= num;
                isPaintFire = true;
            } else {
                if (tPrepare > 0 && type == 0) {
                    if (isMe) {
                        C_22ff7b969a.me.isSpaceship = false;
                        if (!C_22ff7b969a.me.m_848e599ccb()) {
                            C_22ff7b969a.me.m_477a571782(C_36d1d728bc.JUMP);
                            C_22ff7b969a.me.vy = -3;
                        }
                    } else if (player != null) {
                        player.isSpaceship = false;
                        if (!player.m_848e599ccb()) {
                            player.m_477a571782(C_36d1d728bc.JUMP);
                            player.vy = -3;
                        }
                    }
                }
                if (tPrepare > 12 && type == 0) {
                    if (isMe) {
                        C_22ff7b969a.me.isSpaceship = true;
                    } else if (player != null) {
                        player.x = x;
                        player.y = y;
                        player.isSpaceship = true;
                    }
                }
            }
            if (isMe) {
                if (type == 0) {
                    C_d52334bc0e.instance.gameScreen.m_44451e8480(x, y);
                }
            }
            if (y <= -80) {
                if (isMe && type == 0) {
                    C_a540a610b4.isStopReadMessage = false;
                    C_22ff7b969a.isChangingMap = true;
                }
                if (!isMe && player != null && type == 0) {
                    if (C_22ff7b969a.me.playerFocus == player) {
                        C_22ff7b969a.me.playerFocus = null;
                        C_22ff7b969a.isManualFocus = false;
                    }
                    C_d52334bc0e.instance.gameScreen.players.Remove(player);
                }
                y = -80;
                tDelayHole++;
                if (tDelayHole > 80) {
                    tDelayHole = 0;
                    C_d52334bc0e.instance.gameScreen.spaceships.Remove(this);
                }
            }
        }
    }
}