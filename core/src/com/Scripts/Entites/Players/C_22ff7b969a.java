package com.Scripts.Entites.Players;

import com.Scripts.Commands.C_8e13f130e8;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Dialogs.C_b5511762f1;
import com.Scripts.Displays.C_e48a7381e5;
import com.Scripts.Effects.C_92db69fc0e;
import com.Scripts.Effects.C_e881af25e9;
import com.Scripts.Effects.C_ae0c266a56;
import com.Scripts.Effects.C_e27ef2caa5;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.ItemMaps.C_0104442951;
import com.Scripts.Entites.Monsters.C_d91bd453f1;
import com.Scripts.Entites.Monsters.C_e0315be8d1;
import com.Scripts.Entites.Npcs.C_13d6061729;
import com.Scripts.Frames.C_1beaec1009;
import com.Scripts.Frames.C_8f7b3e391a;
import com.Scripts.Frames.C_9f822788a5;
import com.Scripts.Frames.C_a4571c7196;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Models.*;
import com.Scripts.Networks.C_a7c56f31b9;
import com.Scripts.Screens.C_cc9dce58d5;
import com.Scripts.Screens.C_d52334bc0e;
import com.Scripts.Skills.*;
import com.Scripts.Tasks.C_27c1b12de6;
import com.Scripts.Tasks.C_0e8d36bfee;

public class C_22ff7b969a extends C_aa912bb9b3
{
    public static boolean isSelectMonster = true;

    public static boolean isSelectNpc = true;

    public static boolean isSelectPlayer = true;

    public static boolean isSelectItemMap = true;

    public static boolean isPaintMedal = true;

    public static boolean isSelectEnemy;

    public int spaceship;

    public int sex;

    public int baseHp;

    public int baseMp;

    public int baseDamage;

    public int baseConstitution;

    public long maxDamage;

    public String critical;

    public String dodge;

    public int pointActivity;

    // giảm sát thương
    public String reduceDamage;

    // giảm sát thương chí mạng
    public String reduceDamageCritical;

    // chính xác
    public String accurate;

    // tấn công khi đánh chí mạng
    public String criticalStrike;

    // hút máu
    public String bloodsucking;

    // hút mana
    public String manaSucking;

    // phản đòn
    public String strikeBack;

    public int pointSkill;

    public int level;

    public long coin;

    public long coinLock;

    public int diamond;

    public int ruby;

    public int pointPk;

    public long potentialUpDamage;

    public long potentialUpHp;

    public long potentialUpMp;

    public long potentialUpConstitution;

    public static boolean isLoadingMap;

    public static boolean isChangingMap;

    public static boolean isLockKey;

    public static C_22ff7b969a me;

    public static C_22ff7b969a disciple;

    public static C_e0315be8d1 pet;

    public String statusDisciple;

    public static boolean isMoveUp;

    public static boolean isMoveDown;

    public static boolean isMoveRight;

    public static boolean isMoveLeft;

    public C_a81bbd924a currentMovePoint;

    public int vx;

    public int vy;

    public int xSend;

    public int ySend;

    public boolean isCanFly;

    public int checkStatus;

    public int delayFall;

    public C_2f74640b42<C_aa912bb9b3> focus = new C_2f74640b42<>();

    public C_22ff7b969a playerFocus;

    public C_0104442951 itemFocus;

    public C_13d6061729 npcFocus;

    public C_d91bd453f1 monsterFocus;

    public byte timeInjure;

    public C_e48a7381e5 chatInfo;

    public C_61205e54ec skillPaint;

    public int sType;

    public C_802a9d916f dart;

    public C_2f74640b42<C_846732284d> skills;

    public C_846732284d mySkill;

    public long power;

    public long potential;

    public C_27c1b12de6 task;

    public C_2f74640b42<C_02a89de396> itemsBag = new C_2f74640b42<C_02a89de396>();

    public C_2f74640b42<C_02a89de396> itemsBox = new C_2f74640b42<C_02a89de396>();

    public C_2f74640b42<C_02a89de396> itemsBody = new C_2f74640b42<C_02a89de396>();

    public C_2f74640b42<C_02a89de396> itemsOther = new C_2f74640b42<C_02a89de396>();

    private int timeFocusToMob;

    public static boolean isManualFocus;

    public boolean isSpaceship;

    public boolean isWaitDart;

    public long lastTimeWaitDart;

    public C_cd30cff525 team;

    public static boolean isLogin;

    public int killId;

    public int typePk;

    public int typeFlag;

    public static int[] imgsFlag = new int[] { 805, 73, 74, 75, 76, 802, 803, 804, 4912, 4913 };

    public C_647d249717 clan;

    public C_a4571c7196 mount;

    private long lastTimeSoundPlayerRun;

    private long lastTimeSoundPlayerFly;

    private long lastTimeSoundPlayerRescure;

    public C_0e8d36bfee taskDaily;

    public long timeEffect;

    public int indexEffect;

    public long tTimeEffect;

    public long timeEffectEquip;

    public int indexEffectEquip;

    public long tTimeEffectEquip;

    public int countBarrack;

    public int levelEquip;

    public C_1beaec1009 bag;

    public boolean isDisciple;

    public boolean isBoss;

    public int stamina;

    public int maxStamina;

    public boolean isFusion;

    public int tFusion;

    public int medal;

    public int aura = -1;

    public int xDie;

    public int yDie;

    public C_8f7b3e391a head;

    public C_8f7b3e391a body;

    public boolean isCharge;

    public int dx;

    public int dy;

    private int preX, preY;

     public C_22ff7b969a()
    {
        speed = 8;
        h = 96;
        w = 66;
        status = C_36d1d728bc.FALL;
        isCanFly = true;
        chatInfo = new C_e48a7381e5();
    }

    @Override
    public void Paint(C_a97feab23d g)
    {
        if (!m_f7cb118140() || isSpaceship)
        {
            return;
        }
        if (mount != null)
        {
            mount.m_65f5888081(g);
        }
        m_d7569cd555(g);
        //PaintEffectEquip(g);
        if (bag != null && !bag.isFly)
        {
            bag.Paint(g, this);
        }
        m_a29a047893(g, x, y, dir);
        for (C_92db69fc0e v_4b45fcf1f4 : effects)
        {
            v_4b45fcf1f4.Paint(g);
        }
        m_131f511c65(g);
        if (mount != null)
        {
            mount.m_8534710875(g);
        }
        if (bag != null && bag.isFly)
        {
            bag.Paint(g, this);
        }
        m_4e1289bdef(g);
    }

    public void m_d7569cd555(C_a97feab23d g)
    {
        if (isBoss || aura == -1)
        {
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (status != C_36d1d728bc.STAND)
        {
            timeAura = v_cd752a54d2;
            return;
        }
        if (v_cd752a54d2 - timeAura < 1500)
        {
            return;
        }
        if (C_9f822788a5.instance.auras.ContainsKey(aura))
        {
            C_9f822788a5.instance.auras.Get(aura).Paint(g, x, y, dir);
        }
    }

    int indexAura;
    long timeAura;
    long tTimeAura;

    public void m_9ef562bf83(C_a97feab23d g)
    {
        if (!C_d52334bc0e.instance.gameScreen.isShowEffectPower)
        {
            return;
        }
        if (isBoss)
        {
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (status != C_36d1d728bc.STAND)
        {
            timeEffectEquip = v_cd752a54d2;
            return;
        }
        if (v_cd752a54d2 - timeEffectEquip < 1500)
        {
            return;
        }
        if (v_cd752a54d2 - tTimeEffectEquip > 100)
        {
            tTimeEffectEquip = v_cd752a54d2;
            indexEffectEquip++;
        }
        int level = levelEquip;
        if (equals(this) && itemsBody != null && itemsBody.Count() >= 8)
        {
            level = 16;
            for (int i = 0; i < 8; i++)
            {
                C_02a89de396 item = itemsBody.Get(i);
                if (item == null)
                {
                    level = 0;
                    break;
                }
                else
                {
                    int upgrade = item.m_2333ca3f35();
                    if (level > upgrade)
                    {
                        level = upgrade;
                    }
                }
            }
        }
        if (level < 4)
        {
            return;
        }
        int v_58a8c8ae41;
        if (level < 8)
        {
            v_58a8c8ae41 = 0;
        }
        else if (level < 12)
        {
            v_58a8c8ae41 = 1;
        }
        else if (level < 14)
        {
            v_58a8c8ae41 = 2;
        }
        else if (level < 16)
        {
            v_58a8c8ae41 = 3;
        }
        else
        {
            v_58a8c8ae41 = 4;
        }
        int[] effects = C_9f822788a5.instance.effectEquips.Get(v_58a8c8ae41);
        if (indexEffectEquip >= effects.length)
        {
            indexEffectEquip = 0;
        }
        C_26cac87e5f.instance.m_e54fff262e(g, effects[indexEffectEquip], x, y, 0, C_e21e0cb3e3.VCENTER_HCENTER);
    }

    public void m_131f511c65(C_a97feab23d g)
    {
        if (isBoss || level == 0)
        {
            return;
        }
        if (isFusion)
        {
            long v_e0a679234c = C_2851929e80.m_2f44611abc();
            if (v_e0a679234c - tTimeEffect > 100)
            {
                tTimeEffect = v_e0a679234c;
                indexEffect++;
            }
            if (indexEffect > 3)
            {
                indexEffect = 0;
            }
            C_26cac87e5f.instance.m_e54fff262e(g, 3171 + indexEffect, x, y + 25, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
            C_26cac87e5f.instance.m_e54fff262e(g, 2188 + indexEffect, x, y + 25, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
            return;
        }
        if (!C_d52334bc0e.instance.gameScreen.isShowEffectPower)
        {
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (status != C_36d1d728bc.STAND)
        {
            timeEffect = v_cd752a54d2;
            return;
        }
        if (v_cd752a54d2 - timeEffect < 1500)
        {
            return;
        }
        for (C_92db69fc0e v_4b45fcf1f4 : effects)
        {
            if (v_4b45fcf1f4 instanceof C_e27ef2caa5)
            {
                if (((C_e27ef2caa5)v_4b45fcf1f4).template.effectImage != null)
                {
                    return;
                }
            }
        }
        int dx = 0;
        int dy = 0;
        int num = level / 10;
        num = 10;
        if (num == 0 || num == 1 || num == 2)
        {
            dy = 15;
        }
        else if (num == 9)
        {
            dy = 10;
        }
        else if (num == 3)
        {
            dy = 15;
            dx = -5;
        }
        else if (num == 4 || num == 8 || num == 7 || num == 6 || num == 10)
        {
            dy = 25;
        }
        else if (num == 5)
        {
            dx = -5;
            dy = 25;
        }
        int[] effectPowers = C_9f822788a5.instance.effectPowers.Get(num);
        if (v_cd752a54d2 - tTimeEffect > 100)
        {
            tTimeEffect = v_cd752a54d2;
            indexEffect++;
        }
        if (indexEffect >= effectPowers.length)
        {
            indexEffect = 0;
        }
        C_26cac87e5f.instance.m_e54fff262e(g, effectPowers[indexEffect], x + dx * dir, y + dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
    }

    public void m_4e1289bdef(C_a97feab23d g)
    {
        int v_ec35a28f8a = y - h - 30;
        if (me.playerFocus != null && me.playerFocus.equals(this))
        {
            g.m_ce36af8041(C_cc9dce58d5.imgSelect, x, v_ec35a28f8a, 3);
            v_ec35a28f8a -= C_cc9dce58d5.imgSelect.m_831f5eb1fe() / 2;
        }
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isDisciple)
        {
            myFont = C_7cc051e905.text_blue;
        }
        if (typePk == 1 || typePk == 2 || typePk == 3 || (bag != null && bag.id == 0))
        {
            myFont = C_7cc051e905.text_red;
        }
        else if (team != null)
        {
            for (C_8e13f130e8 info : me.team.members)
            {
                if (info.player.id == this.id)
                {
                    myFont = C_7cc051e905.text_yellow;
                    break;
                }
            }
        }
        boolean v_67f7272e30 = false;
        if (equals(me) && (playerFocus != null || npcFocus != null))
        {
            v_67f7272e30 = true;
        }
        if (!v_67f7272e30)
        {
            v_ec35a28f8a -= myFont.m_831f5eb1fe();
            myFont.m_c444e8768f(g, name, x, v_ec35a28f8a, 2, C_7cc051e905.text_grey);
            if (typePk == 2 || typeFlag > 0)
            {
                int v_88a40301fe = x + 30 + myFont.m_07a912561e(name) / 2;
                if (typePk == 2)
                {
                    C_26cac87e5f.instance.m_e54fff262e(g, 77, v_88a40301fe, v_ec35a28f8a + myFont.m_831f5eb1fe() / 2, 0, C_e21e0cb3e3.VCENTER_HCENTER);
                }
                else if (typeFlag > 0)
                {
                    C_26cac87e5f.instance.m_e54fff262e(g, imgsFlag[typeFlag - 1], v_88a40301fe, v_ec35a28f8a + myFont.m_831f5eb1fe() / 2, 0, C_e21e0cb3e3.VCENTER_HCENTER);
                }
            }
            if (clan != null)
            {
                v_ec35a28f8a -= myFont.m_831f5eb1fe();
                C_7cc051e905.text_blue.m_c444e8768f(g, clan.name, x, v_ec35a28f8a, 2, C_7cc051e905.text_grey);
            }
            if (medal != -1 && isPaintMedal && C_9f822788a5.instance.medals.ContainsKey(medal))
            {
                C_9f822788a5.instance.medals.Get(medal).Paint(g, x, v_ec35a28f8a + 30);
            }
        }
    }

    public void m_a29a047893(C_a97feab23d g, int x, int y, int dir)
    {
         /*if (head != null && head.template.id != 241)
         {
             head = FrameManager.instance.GetFrame(241);
         }
         if (body != null && body.template.id != 242)
         {
             body = FrameManager.instance.GetFrame(242);
         }*/
        if (body != null && body.icon != -1)
        {
            int _dx = (int)(body.template.dx * C_a97feab23d.zoomLevel);
            int _dy = (int)(body.template.dy * C_a97feab23d.zoomLevel);
            C_26cac87e5f.instance.m_257a3bb7d8(g, body.icon, x + _dx * dir, y + _dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);

             /*
             if (isDisciple)
             {
                 int _dx = (int)(body.template.dx * MyGraphics.zoomLevel);
                 int _dy = (int)(body.template.dy * MyGraphics.zoomLevel);
                 GraphicManager.instance.Draw_(g, body.icon, x + _dx * dir, y + _dy, (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
                 return;
             }
             GraphicManager.instance.Draw(g, body.icon, x + body.template.dx * dir, y + body.template.dy, (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
             */
        }
        if (head != null && head.icon != -1)
        {
            int _dx = (int)(head.template.dx * C_a97feab23d.zoomLevel);
            int _dy = (int)(head.template.dy * C_a97feab23d.zoomLevel);
            C_26cac87e5f.instance.m_257a3bb7d8(g, head.icon, x + _dx * dir, y + _dy, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);
             /*
             if (isDisciple)
             {
                 int _dx = (int)(head.template.dx * MyGraphics.zoomLevel);
                 int _dy = (int)(head.template.dy * MyGraphics.zoomLevel);
                 GraphicManager.instance.Draw_(g, head.icon, x + _dx * dir, y + _dy, (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
                 return;
             }
             GraphicManager.instance.Draw(g, head.icon, x + head.template.dx * dir, y + head.template.dy, (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
             */
        }
        try
        {
            if (skillPaint != null)
            {
                C_2f74640b42<C_e18252d67c> v_f8903a364a = skillPaint.info;
                if (skillPaint.index < v_f8903a364a.Count())
                {
                    C_e18252d67c v_51f94f9084 = v_f8903a364a.Get(skillPaint.index);
                    C_2f74640b42<C_112cdf85f3> effects = v_51f94f9084.effects;
                    for (C_112cdf85f3 v_4b45fcf1f4 : effects)
                    {
                        C_acffcd2b9d effectInfo = v_4b45fcf1f4.effectInfo;

                        int _dx = (int)(effectInfo.dx * C_a97feab23d.zoomLevel);
                        int _dy = (int)(effectInfo.dy * C_a97feab23d.zoomLevel);
                        int _dxFly = (int)((skillPaint.isFly ? skillPaint.dxFly : 0) * C_a97feab23d.zoomLevel);
                        int _dyFly = (int)((skillPaint.isFly ? skillPaint.dyFly : 0) * C_a97feab23d.zoomLevel);
                        C_26cac87e5f.instance.m_257a3bb7d8(g, effectInfo.icons.Get(v_4b45fcf1f4.index), x + dir * (_dx + dx + (skillPaint.isFly ? _dxFly : 0)),
                                y + _dy + dy + _dyFly, (dir == 1) ? 0 : 2, C_e21e0cb3e3.BOTTOM_HCENTER);


                         /*
                         GraphicManager.instance.Draw(g, effectInfo.icons[effect.index], x + dir * (effectInfo.dx + dx + (skillPaint.isFly ? skillPaint.dxFly : 0)),
                             y + effectInfo.dy + dy + (skillPaint.isFly ? skillPaint.dyFly : 0), (dir == 1) ? 0 : 2, StaticObj.BOTTOM_HCENTER);
                         */
                    }
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_66c9efde35()
    {
        try
        {
            if (body != null && body.template.height >= 150)
            {
                w = 90;
                h = 150;
                dx = 10;
                dy = -10;
                return;
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        m_19e449ae30();
    }

    public void m_19e449ae30()
    {
        dx = 0;
        dy = 0;
        w = 66;
        h = 96;
    }

    public void m_1d58860155()
    {
        if (hp <= 0)
        {
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (mySkill.timeCanUse > v_cd752a54d2)
        {
            return;
        }
        if (!m_a245db8e1f())
        {
            C_b5511762f1.addInfo("Không đủ KI để sử dụng", 0);
            return;
        }
        mp -= m_da0c74bb18();
        mySkill.timeCanUse = v_cd752a54d2 + mySkill.m_0ee4a33051();
        C_aa912bb9b3 entity = playerFocus;
        if (entity == null)
        {
            entity = monsterFocus;
        }
        m_9be481cf44(entity);
    }

    public void m_c1a0e1aef4()
    {
        if (skillPaint == null)
        {
            return;
        }
        C_2f74640b42<C_e18252d67c> v_f8903a364a = skillPaint.info;
        if (skillPaint.index >= v_f8903a364a.Count())
        {
            if (skillPaint.isFly)
            {
                m_477a571782(C_36d1d728bc.FALL);
            }
            else
            {
                m_477a571782(C_36d1d728bc.STAND);
            }
            vx = 0;
            skillPaint = null;
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (skillPaint.updateTime == 0)
        {
            skillPaint.updateTime = v_cd752a54d2;
        }
        C_e18252d67c v_51f94f9084 = v_f8903a364a.Get(skillPaint.index);
        if (head != null)
        {
            head.icon = head.template.action.Get(v_51f94f9084.action.Get(skillPaint.isFly ? 1 : 0));
        }
        if (body != null)
        {
            body.icon = body.template.action.Get(v_51f94f9084.action.Get(skillPaint.isFly ? 1 : 0));
        }
        C_2f74640b42<C_112cdf85f3> effects = v_51f94f9084.effects;
        boolean v_b9f6e6206b = true;
        for (C_112cdf85f3 v_4b45fcf1f4 : effects)
        {
            if (v_cd752a54d2 - v_4b45fcf1f4.updateTime > 10)
            {
                v_4b45fcf1f4.updateTime = v_cd752a54d2;
                if (v_4b45fcf1f4.index < v_4b45fcf1f4.effectInfo.icons.Count() - 1)
                {
                    v_4b45fcf1f4.index++;
                }
                else
                {
                    if (v_51f94f9084.timeOut != -1 || v_4b45fcf1f4.loop > 0 || v_4b45fcf1f4.loop == -1 || v_51f94f9084.dart != null)
                    {
                        v_4b45fcf1f4.index = 0;
                        if (v_4b45fcf1f4.loop > 0)
                        {
                            v_4b45fcf1f4.loop--;
                        }
                    }
                }
            }
        }
        for (C_112cdf85f3 v_4b45fcf1f4 : effects)
        {
            if (v_4b45fcf1f4.loop > 0)
            {
                v_b9f6e6206b = false;
                break;
            }
        }
        if (v_51f94f9084.timeOut != -1)
        {
            if (!isCharge || v_cd752a54d2 - skillPaint.updateTime > v_51f94f9084.timeOut)
            {
                v_b9f6e6206b = true;
            }
            else
            {
                v_b9f6e6206b = false;
            }
        }
        if (v_b9f6e6206b)
        {
            if (v_51f94f9084.dart != null && dart == null)
            {
                dart = new C_802a9d916f(this, v_51f94f9084.dart, x + v_51f94f9084.dart.bullet.dx * dir, y + v_51f94f9084.dart.bullet.dy);
            }
            if (dart == null || !dart.template.isLine)
            {
                skillPaint.updateTime = v_cd752a54d2;
                skillPaint.index++;
            }
        }

    }

    public void m_9be481cf44(C_aa912bb9b3 entity)
    {
        if (mySkill == null)
        {
            return;
        }
        if (equals(me))
        {
            C_a7c56f31b9.instance.m_7dee613a00(mySkill, entity);
        }
        m_37ccb03b26(mySkill.m_a883921188());
    }

    public void m_37ccb03b26(C_61205e54ec skillPaint)
    {
        if (skillPaint == null)
        {
            return;
        }
        C_61205e54ec v_58a8c8ae41 = skillPaint.m_8c9765c718();
        v_58a8c8ae41.isFly = !m_4b0f954f58();
        isCharge = false;
        for (C_e18252d67c v_c5270b88f1 : skillPaint.info)
        {
            if (v_c5270b88f1.timeOut != -1)
            {
                isCharge = true;
                break;
            }
        }
        this.skillPaint = v_58a8c8ae41;
        m_477a571782(C_36d1d728bc.ACTION);
        if (monsterFocus != null)
        {
            monsterFocus.dir = x > monsterFocus.x ? 1 : -1;
        }
        if (v_58a8c8ae41.id == 36)
        {
            C_d52334bc0e.instance.gameScreen.dem = 0;
            C_d52334bc0e.instance.gameScreen.isUseFreez = true;
        }
    }

    public void m_37ccb03b26(int v_28c16b2b12)
    {
        if (C_f1c5a455d1.instance.paints.ContainsKey(v_28c16b2b12))
        {
            m_37ccb03b26(C_f1c5a455d1.instance.paints.Get(v_28c16b2b12));
        }
    }

    public boolean m_d36d0b42f5() {
        for (C_fe7687c151 wp : Map.waypoints) {
            if (y <= wp.maxY && y >= wp.maxY - 150 && x >= wp.minX - 200 && x <= wp.minX + 200) {
                return true;
            }
        }
        return false;
    }

    public C_fe7687c151 m_94bd7a0998() {
        if (isSpaceship) {
            return null;
        }
        for (C_fe7687c151 wp : Map.waypoints) {
            if (x >= wp.minX && x <= wp.maxX && y >= wp.minY && y <= wp.maxY) {
                return wp;
            }
        }
        return null;
    }

    @Override
    public void Update()
    {
        super.Update();
        if (isSpaceship)
        {
            currentMovePoint = null;
        }
        chatInfo.Update();
        if (!equals(me) && hp <= 0 && status != C_36d1d728bc.DEAD)
        {
            m_5b60d303b9(x, y);
        }
        try
        {
            if (skillPaint != null)
            {
                m_c1a0e1aef4();
            }
            if (dart != null)
            {
                dart.Update();
                if (equals(me) && m_848e599ccb())
                {
                    dart.m_d13e04f132();
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        if (isBlind)
        {
            if (head != null)
            {
                head.icon = head.template.injure;
            }
            if (body != null)
            {
                body.icon = body.template.injure;
            }
            return;
        }
        if (this.equals(me))
        {
            boolean v_e152d1bf41 = m_454130609c();
            boolean v_9eae69e9e5 = x < 0 || y < 0;
            boolean v_8858a155f2 = v_9eae69e9e5 || (v_e152d1bf41 && currentMovePoint == null);

            if (v_8858a155f2)
            {
                x = preX;
                y = preY;
                if (status != C_36d1d728bc.JUMP && status != C_36d1d728bc.FLY)
                {
                    m_477a571782(C_36d1d728bc.FALL);
                }
            }
            else if (!v_e152d1bf41 && (x != preX || y != preY))
            {
                preX = x;
                preY = y;
            }
            if (x < 10)
            {
                vx = 0;
                x = 10;
            }
            else if (x > Map.width - 10)
            {
                vx = 0;
                x = Map.width - 10;
            }
            if (x < 50)
            {
                if (!m_d36d0b42f5())
                {
                    vx = 0;
                    x = 50;
                }
            }
            else if (x > Map.width - 50 && !m_d36d0b42f5())
            {
                vx = 0;
                x = Map.width - 50;
            }
            if (!isChangingMap)
            {
                boolean blockAutoChangeMap = C_d52334bc0e.instance != null
                        && C_d52334bc0e.instance.gameScreen != null
                        && C_d52334bc0e.instance.gameScreen.m_70517c9a7f();

                if (!blockAutoChangeMap)
                {
                    C_fe7687c151 v_946ae39c85 = m_94bd7a0998();
                    if (v_946ae39c85 != null && v_946ae39c85.type != 2)
                    {
                        C_a7c56f31b9.instance.m_c52e6e996a();
                        C_a7c56f31b9.instance.m_b29fef798d();
                        isLockKey = true;
                        isChangingMap = true;
                        C_9ea9b939e7.m_9e9ddb7e71();
                        return;
                    }
                }
            }
            if (isChangingMap)
            {
                return;
            }
            if (status != C_36d1d728bc.FALL && Math.abs(x - xSend) + Math.abs(y - ySend) >= 70 && y - ySend <= 0)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            if (isLockMove)
            {
                currentMovePoint = null;
            }
            if (currentMovePoint != null)
            {
                if (Math.abs(x - currentMovePoint.xEnd) <= 16 && Math.abs(y - currentMovePoint.yEnd) <= 16)
                {
                    x = (currentMovePoint.xEnd + x) / 2;
                    y = currentMovePoint.yEnd;
                    currentMovePoint = null;
                    vx = (vy = 0);
                    if (m_4b0f954f58())
                    {
                        m_477a571782(C_36d1d728bc.STAND);
                    }
                    else
                    {
                        m_477a571782(C_36d1d728bc.FALL);
                    }
                    C_a7c56f31b9.instance.m_c52e6e996a();
                }
                else
                {
                    dir = (currentMovePoint.xEnd > x) ? 1 : (-1);
                    if (m_4b0f954f58())
                    {
                        m_477a571782(C_36d1d728bc.RUN);
                        if (currentMovePoint != null)
                        {
                            vx = speed * dir;
                            vy = 0;
                        }
                        if (Math.abs(x - currentMovePoint.xEnd) <= 10)
                        {
                            if (currentMovePoint.yEnd > y)
                            {
                                currentMovePoint = null;
                                m_477a571782(C_36d1d728bc.STAND);
                                vx = (vy = 0);
                            }
                            else
                            {
                                x = currentMovePoint.xEnd;
                                m_477a571782(C_36d1d728bc.FLY);
                                vy = -speed;
                                vx = 0;
                            }
                        }
                        if (m_454130609c(speed * dir))
                        {
                            m_477a571782(C_36d1d728bc.FLY);
                            vx = dir * speed;
                            vy = -speed;
                        }
                    }
                    else
                    {
                        if (currentMovePoint.yEnd < y + 10)
                        {
                            m_477a571782(C_36d1d728bc.FLY);
                            vy = -speed;
                            if (Math.abs(y - currentMovePoint.yEnd) <= 10)
                            {
                                m_477a571782(C_36d1d728bc.RUN);
                                y = currentMovePoint.yEnd;
                                vy = 0;
                                vx = speed * dir;
                            }
                            if (Math.abs(x - currentMovePoint.xEnd) <= 10)
                            {
                                vx = 0;
                            }
                            else
                            {
                                vx = speed * dir;
                            }
                        }
                        else
                        {
                            vy = speed;
                            if (status == C_36d1d728bc.FLY || status == C_36d1d728bc.RUN)
                            {
                                vy = 0;
                            }
                            m_477a571782(C_36d1d728bc.FALL);
                        }
                        if (currentMovePoint.yEnd > y && m_454130609c())
                        {
                            currentMovePoint = null;
                            vx = (vy = 0);
                            m_477a571782(C_36d1d728bc.FALL);
                        }
                    }

                }
            }
            m_92a80fd0e8();
            m_b43a0c9961();
        }
        else
        {
            if (currentMovePoint != null)
            {
                if (Math.abs(x - currentMovePoint.xEnd) <= 16 && Math.abs(y - currentMovePoint.yEnd) <= 16)
                {
                    x = (currentMovePoint.xEnd + x) / 2;
                    y = currentMovePoint.yEnd;
                    currentMovePoint = null;
                    vx = (vy = 0);
                    if (m_4b0f954f58())
                    {
                        m_477a571782(C_36d1d728bc.STAND);
                    }
                    else
                    {
                        m_477a571782(C_36d1d728bc.FALL);
                    }
                }
                else
                {
                    dir = (currentMovePoint.xEnd > x) ? 1 : (-1);
                    if (m_4b0f954f58())
                    {
                        m_477a571782(C_36d1d728bc.RUN);
                        if (currentMovePoint != null)
                        {
                            vx = speed * dir;
                            vy = 0;
                        }
                        if (Math.abs(x - currentMovePoint.xEnd) <= 10)
                        {
                            if (currentMovePoint.yEnd > y)
                            {
                                currentMovePoint = null;
                                m_477a571782(C_36d1d728bc.STAND);
                                vx = (vy = 0);
                            }
                            else
                            {
                                x = currentMovePoint.xEnd;
                                m_477a571782(C_36d1d728bc.JUMP);
                                vy = -speed;
                                vx = 0;
                            }
                        }
                        if (m_454130609c(speed * dir))
                        {
                            m_477a571782(C_36d1d728bc.JUMP);
                            vx = dir * speed;
                            vy = -speed;
                        }
                    }
                    else
                    {
                        if (currentMovePoint.yEnd < y + 10)
                        {
                            m_477a571782(C_36d1d728bc.JUMP);
                            vy = -speed;
                            if (Math.abs(y - currentMovePoint.yEnd) <= 10)
                            {
                                m_477a571782(C_36d1d728bc.RUN);
                                y = currentMovePoint.yEnd;
                                vy = 0;
                                vx = speed * dir;
                            }
                            if (Math.abs(x - currentMovePoint.xEnd) <= 10)
                            {
                                vx = 0;
                            }
                            else
                            {
                                vx = speed * dir;
                            }
                        }
                        else
                        {
                            vy = speed;
                            if (status == C_36d1d728bc.FLY || status == C_36d1d728bc.RUN)
                            {
                                vy = 0;
                            }
                            m_477a571782(C_36d1d728bc.FALL);
                        }
                        if (!m_4b0f954f58(h) && Math.abs(vx) > speed / 2)
                        {
                            m_477a571782(C_36d1d728bc.FLY);
                        }
                        if (currentMovePoint.yEnd > y && m_454130609c())
                        {
                            currentMovePoint = null;
                            vx = (vy = 0);
                            m_477a571782(C_36d1d728bc.FALL);
                        }
                    }

                }
            }
        }

        if (skillPaint == null && !isSpaceship)
        {
            switch (status)
            {
                case C_36d1d728bc.STAND:
                    m_8c6764878c();
                    break;
                case C_36d1d728bc.RUN:
                    m_9316fdbfdd();
                    break;
                case C_36d1d728bc.JUMP:
                    m_e29cbe6625();
                    break;
                case C_36d1d728bc.FALL:
                    m_9222cf4977();
                    break;
                case C_36d1d728bc.START_DEAD:
                    m_60ce4b9854();
                    break;
                case C_36d1d728bc.DEAD:
                    m_0fbcfe27ce();
                    break;
                case C_36d1d728bc.FLY:
                    m_9508f503a5();
                    break;
                case C_36d1d728bc.ACTION:
                    //UpdateSkill();
                    break;
            }
        }

        if (mount != null)
        {
            m_50a90af203();
        }
        if (timeInjure > 0)
        {
            timeInjure--;
            if (skillPaint == null)
            {
                if (head != null)
                {
                    head.icon = head.template.injure;
                }
                if (body != null)
                {
                    body.icon = body.template.injure;
                }
            }
        }
    }

    public void m_50a90af203()
    {
        if (mount == null)
        {
            return;
        }
        mount.Update(this);
    }

    public void m_5530d7baff()
    {
        if (mount == null)
        {
            return;
        }
        mount.m_122c0ffffb(this);
    }

    private void m_60ce4b9854()
    {
        frameTick++;
        x += (xDie - x) / 4;
        if (frameTick > 7)
        {
            y += (yDie - y) / 4;
        }
        else
        {
            y += frameTick - 10;
        }
        if (Math.abs(xDie - x) < 10 && Math.abs(yDie - y) < 10)
        {
            x = xDie;
            y = yDie;
            m_477a571782(C_36d1d728bc.DEAD);
        }
        if (head != null)
        {
            head.icon = head.template.injure;
        }
        if (body != null)
        {
            body.icon = body.template.injure;
        }
    }

    private void m_0fbcfe27ce()
    {
        frameTick++;
        if (frameTick > 30)
        {
            frameTick = 0;
        }
        int index = 0;
        if (frameTick % 15 >= 5)
        {
            index = 1;
        }
        if (head != null)
        {
            head.icon = head.template.dead.Get(index);
        }
        if (body != null)
        {
            body.icon = body.template.dead.Get(index);
        }
    }

    private void m_9222cf4977()
    {
        if ((x <= 50 && vx < 0) || (x >= Map.width - 50 && vx > 0))
        {
            vx = 0;
        }
        if (y + 12 >= Map.height)
        {
            m_477a571782(C_36d1d728bc.STAND);
            vx = 0;
            vy = 0;
            return;
        }
        if (m_4b0f954f58())
        {
            if (equals(me) && (y - ySend != 0 || x - xSend != 0))
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            m_477a571782(C_36d1d728bc.STAND);
            vx = 0;
            vy = 0;
            m_55821f9fb0(1);
            return;
        }
        vy++;
        if (vy > speed * 3 / 2)
        {
            vy = speed * 3 / 2;
        }
        x += vx;
        y += vy;
        while (m_4b0f954f58(-1))
        {
            y--;
        }
        if (m_454130609c())
        {
            vx = 0;
            if (dir == 1)
            {
                x = Map.m_a6fd99756d(x + w / 2) + w / 2;
            }
            else
            {
                x = Map.m_a6fd99756d(x - w / 2 - 1) + Map.size + w / 2;
            }
        }
        if (m_4b0f954f58())
        {
            if (equals(me) && (y - ySend != 0 || x - xSend != 0))
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            vx = (vy = 0);
            m_477a571782(C_36d1d728bc.STAND);
            m_55821f9fb0(1);
            return;
        }
        if (mount != null && mount.isShow)
        {
            frameTick++;
            if (frameTick > 30)
            {
                frameTick = 0;
            }
            int index = 0;
            if (frameTick % 15 >= 5)
            {
                index = 1;
            }
            if (head != null)
            {
                head.icon = head.template.stand.Get(index);
            }
            if (body != null)
            {
                body.icon = body.template.stand.Get(index);
            }
        }
        else
        {
            if (head != null)
            {
                head.icon = head.template.fall;
            }
            if (body != null)
            {
                body.icon = body.template.fall;
            }
        }
    }

    private void m_9508f503a5()
    {
        m_5530d7baff();
        if ((x <= 50 && vx < 0) || (x > Map.width - 50 - Math.abs(vx) && vx > 0))
        {
            m_477a571782(C_36d1d728bc.FALL);
            vx = 0;
            vy = 5;
            return;
        }

        if (y - h < 0 || Map.m_e83343874a(x, y - h))
        {
            if (y - h < 0)
            {
                y = h;
            }
            m_477a571782(C_36d1d728bc.FALL);
            vx = 0;
            vy = 5;
            return;
        }
         /*if (Math.abs(vx) <= 4)
         {
             if (vy < 0)
             {
                 vy = 0;
             }
             if (vy > speed)
             {
                 vy = speed;
             }
         }*/
        if (m_454130609c())
        {
            vx = 0;
            if (dir == 1)
            {
                x = Map.m_a6fd99756d(x + w / 2) - w / 2;
            }
            else
            {
                x = Map.m_a6fd99756d(x - w / 2 - 1) + Map.size + w / 2;
            }
        }
        x += vx;
        y += vy;
        if (equals(me))
        {
            if (vx > 0)
            {
                vx--;
            }
            else if (vx < 0)
            {
                vx++;
            }
            else if (vy == 0)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
                m_477a571782(C_36d1d728bc.FALL);
                vy = 5;
                return;
            }
            if (currentMovePoint == null)
            {
                boolean v_3875c2049a = false;
                for (int i = 0; i < h; i++)
                {
                    if (Map.m_e83343874a(x, y + i))
                    {
                        v_3875c2049a = true;
                        break;
                    }
                }
                if (v_3875c2049a)
                {
                    vx = 0;
                    vy = speed / 2;
                    m_477a571782(C_36d1d728bc.FALL);
                    return;
                }
            }
            if (Math.abs(x - xSend) > 96 || Math.abs(y - ySend) > 24)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
        }
        if (mount != null && mount.isShow)
        {
            frameTick++;
            if (frameTick > 30)
            {
                frameTick = 0;
            }
            int index = 0;
            if (frameTick % 15 >= 5)
            {
                index = 1;
            }
            if (head != null)
            {
                head.icon = head.template.stand.Get(index);
            }
            if (body != null)
            {
                body.icon = body.template.stand.Get(index);
            }
        }
        else
        {
            if (head != null)
            {
                head.icon = head.template.fly;
            }
            if (body != null)
            {
                body.icon = body.template.fly;
            }
            if (C_19d3544ad4.gameTick % 15 == 0)
            {
                C_2f74640b42<Integer> v_5511e97b2a = new C_2f74640b42<>();
                v_5511e97b2a.Add(2908);
                v_5511e97b2a.Add(2909);
                C_e881af25e9 effectImage = new C_e881af25e9(-1, 0, 0, 30, v_5511e97b2a);
                effects.Add(new C_ae0c266a56(this, effectImage, 1, -w, this.h * 2 / 3, C_e21e0cb3e3.VCENTER_HCENTER, dir < 0 ? 2 : 0));
            }
        }
    }

    private void m_8c6764878c()
    {
        frameTick++;
        if (frameTick > 30)
        {
            frameTick = 0;
        }
        int index = 0;
        if (frameTick % 15 >= 5)
        {
            index = 1;
        }
        if (head != null)
        {
            head.icon = head.template.stand.Get(index);
        }
        if (body != null)
        {
            body.icon = body.template.stand.Get(index);
        }
    }

    public boolean m_7604715ee1(int dir, int vx)
    {
        return !m_454130609c(vx) || this.dir != dir;
    }

    private void m_9316fdbfdd()
    {
        x += vx;
        if (m_454130609c())
        {
            vx = 0;
            if (dir == 1)
            {
                x = Map.m_a6fd99756d(x + w / 2) - w / 2;
            }
            else
            {
                x = Map.m_a6fd99756d(x - w / 2 - 1) + Map.size + w / 2;
            }
            m_477a571782(C_36d1d728bc.STAND);
            return;
        }
        if (equals(me))
        {
            if (vx > 0)
            {
                vx--;
            }
            else if (vx < 0)
            {
                vx++;
            }
            else
            {
                if (x - xSend != 0)
                {
                    C_a7c56f31b9.instance.m_c52e6e996a();
                }
                m_477a571782(C_36d1d728bc.STAND);
                return;
            }
        }
        if (!m_4b0f954f58())
        {
            if (equals(me) && x - xSend != 0)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            m_477a571782(C_36d1d728bc.FALL);
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();
        if (v_cd752a54d2 - timeFrame > 60)
        {
            timeFrame = v_cd752a54d2;
            if (frameTick < 5)
            {
                frameTick++;
            }
            else
            {
                frameTick = 0;
                m_55821f9fb0(0);
            }
        }
        if (head != null)
        {
            head.icon = head.template.run.Get(frameTick);
        }
        if (body != null)
        {
            body.icon = body.template.run.Get(frameTick);
        }
    }

    public void m_e29cbe6625()
    {
        m_5530d7baff();
        if (m_4b0f954f58())
        {
            m_55821f9fb0(1);
        }
        if (Map.m_e83343874a(x, y - h - vy) && vy < 0)
        {
            vy = 1;
        }
        x += vx;
        y += vy;
        if (y < h)
        {
            y = h;
            vy = -1;
        }
        if (!isMoveUp)
        {
            vy += 2;
        }
        if (vy > 0)
        {
            vy = 0;
        }
        if (m_454130609c())
        {
            vx = 0;
            if (dir == 1)
            {
                x = Map.m_a6fd99756d(x + w / 2) - w / 2;
            }
            else
            {
                x = Map.m_a6fd99756d(x - w / 2 - 1) + Map.size + w / 2;
            }
        }
        if (vy == 0)
        {
            if (equals(me) && x - xSend != 0)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            m_477a571782(C_36d1d728bc.FALL);
            vx = 0;
            return;
        }
        if (Map.m_e83343874a(x, y - h) || (y - h) < 0)
        {
            if (equals(me) && x - xSend != 0)
            {
                C_a7c56f31b9.instance.m_c52e6e996a();
            }
            m_477a571782(C_36d1d728bc.FALL);
            if (y < h)
            {
                y = h;
            }
            y = Map.m_4cadf45f72(y);
            return;
        }
        if (mount != null && mount.isShow)
        {
            frameTick++;
            if (frameTick > 30)
            {
                frameTick = 0;
            }
            int index = 0;
            if (frameTick % 15 >= 5)
            {
                index = 1;
            }
            if (head != null)
            {
                head.icon = head.template.stand.Get(index);
            }
            if (body != null)
            {
                body.icon = body.template.stand.Get(index);
            }
        }
        else
        {
            if (head != null)
            {
                head.icon = head.template.jump;
            }
            if (body != null)
            {
                body.icon = body.template.jump;
            }
        }
    }

    public void m_b43a0c9961()
    {
        if (isLockMove || isSpaceship)
        {
            return;
        }
        long v_cd752a54d2 = C_2851929e80.m_2f44611abc();

        switch (status)
        {
            case C_36d1d728bc.STAND:
            {
                if (isMoveUp)
                {
                    if (x - xSend != 0 || y - ySend != 0)
                    {
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                    m_477a571782(C_36d1d728bc.JUMP);
                    vx = dir * speed / 3;
                    vy = -speed;
                }
                else if (isMoveLeft && !m_454130609c())
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                    else
                    {
                        if (x - xSend != 0)
                        {
                            C_a7c56f31b9.instance.m_c52e6e996a();
                        }
                        if (m_7604715ee1(-1, -speed))
                        {
                            m_477a571782(C_36d1d728bc.RUN);
                            vx = -speed;
                        }
                    }
                }
                else if (isMoveRight && !m_454130609c())
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                    else
                    {
                        if (x - xSend != 0)
                        {
                            C_a7c56f31b9.instance.m_c52e6e996a();
                        }
                        if (m_7604715ee1(1, speed))
                        {
                            m_477a571782(C_36d1d728bc.RUN);
                            vx = speed;
                        }
                    }
                }
                break;
            }
            case C_36d1d728bc.RUN:
            {
                if (isMoveUp)
                {
                    if (x - xSend != 0 || y - ySend != 0)
                    {
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                    m_477a571782(C_36d1d728bc.JUMP);
                    vy = -speed;
                }
                else if (isMoveLeft)
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                    else
                    {
                        vx = -speed;
                    }
                }
                else if (isMoveRight)
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                    else
                    {
                        vx = speed;
                    }
                }
                break;
            }
            case C_36d1d728bc.JUMP:
            {
                if (isMoveLeft)
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                    else
                    {
                        vx = -speed;
                    }
                }
                else if (isMoveRight)
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                    else
                    {
                        vx = speed;
                    }
                }
                if (isMoveUp)
                {
                    boolean v_3875c2049a = true;
                    for (int i = 0; i < h; i++)
                    {
                        if (Map.m_e83343874a(x, y + i) || y + i > Map.height - Map.size)
                        {
                            v_3875c2049a = false;
                            break;
                        }
                    }
                    if (v_3875c2049a)
                    {
                        vy = -speed;
                    }
                }
                break;
            }
            case C_36d1d728bc.FALL:
            {
                if (isMoveUp)
                {
                    if ((x - xSend != 0 || y - ySend != 0) && (Math.abs(x - xSend) > 96 || Math.abs(y - me.ySend) > 24))
                    {
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                    vy = -speed;
                    m_477a571782(C_36d1d728bc.JUMP);
                }
                if (isMoveLeft)
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                    else
                    {
                        vx = -speed;
                        boolean v_3875c2049a = true;
                        for (int i = 0; i < h; i++)
                        {
                            if (Map.m_e83343874a(x, y + i) || y + i > Map.height - Map.size)
                            {
                                v_3875c2049a = false;
                                break;
                            }
                        }
                        if (v_3875c2049a && x > 50 + Math.abs(vx) && x < Map.width - 50 - Math.abs(vx) && !Map.m_e83343874a(x - w / 2 - 1, y - 1))
                        {
                            m_477a571782(C_36d1d728bc.FLY);
                            vy = 0;
                        }
                    }
                }
                else if (isMoveRight)
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                    else
                    {
                        vx = speed;
                        boolean v_3875c2049a = true;
                        for (int i = 0; i < h; i++)
                        {
                            if (Map.m_e83343874a(x, y + i) || y + i > Map.height - Map.size)
                            {
                                v_3875c2049a = false;
                                break;
                            }
                        }
                        if (v_3875c2049a && x > 50 + Math.abs(vx) && x < Map.width - 50 - Math.abs(vx) && !Map.m_e83343874a(x + w / 2, y - 1))
                        {
                            m_477a571782(C_36d1d728bc.FLY);
                            vy = 0;
                        }
                    }
                }
                break;
            }
            case C_36d1d728bc.FLY:
            {
                if (isMoveUp)
                {
                    if ((x - xSend != 0 || y - ySend != 0) && (Math.abs(x - xSend) > 96 || Math.abs(y - ySend) > 24))
                    {
                        C_a7c56f31b9.instance.m_c52e6e996a();
                    }
                    vy = -speed;
                    m_477a571782(C_36d1d728bc.JUMP);
                }
                else if (isMoveLeft)
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                    else
                    {
                        vx = -(speed + 1);
                    }
                }
                else if (isMoveRight)
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                    else
                    {
                        vx = speed + 1;
                    }
                }
                break;
            }
            case C_36d1d728bc.DEAD:
            {
                if (isMoveLeft)
                {
                    if (dir == 1)
                    {
                        dir = -1;
                    }
                }
                else if (isMoveRight)
                {
                    if (dir == -1)
                    {
                        dir = 1;
                    }
                }
                break;
            }

        }
    }

    public void m_5b60d303b9(int x, int y)
    {
        if (equals(me))
        {
            isLockMove = true;
        }
        xDie = x;
        yDie = y;
        hp = 0;
        m_477a571782(C_36d1d728bc.START_DEAD);
    }

    public void m_f59e6c5f7d()
    {
        hp = maxHp;
        mp = maxMp;
        m_477a571782(C_36d1d728bc.FALL);
    }

    public void m_0cacfc52df(long hp, boolean v_4969dc5e76)
    {
        this.hp -= hp;
        if (this.hp < 0)
        {
            this.hp = 0;
        }
        if (hp <= 0)
        {
            C_d52334bc0e.instance.gameScreen.m_e00d336030(C_7cc051e905.text_fly_white, C_f59fe6739a.miss, x, y - h, 0, -2);
        }
        else if (v_4969dc5e76)
        {
            C_d52334bc0e.instance.gameScreen.m_e00d336030(C_7cc051e905.text_fly_yellow, "-" + C_2851929e80.m_bd1197958c(hp), x, y - h, 0, -2);
        }
        else
        {
            C_d52334bc0e.instance.gameScreen.m_e00d336030(C_7cc051e905.text_fly_red, "-" + C_2851929e80.m_bd1197958c(hp), x, y - h, 0, -2);
        }
        if (hp > 0)
        {
            timeInjure = 10;
        }
        if (isDie)
        {
            isDie = false;
            isLockKey = false;
        }
    }

    @Override
    public void m_68c5357817(C_a97feab23d g)
    {
        if (isSpaceship)
        {
            return;
        }
        m_9ef562bf83(g);
        super.m_68c5357817(g);
    }

    @Override
    public void m_78251409c7()
    {
        if (isSpaceship)
        {
            return;
        }
        super.m_78251409c7();
    }

    public void m_477a571782(String status)
    {
        if (this.status != status)
        {
            this.status = status;
            frameTick = 0;
            frameIndex = 0;
        }
    }

    public void m_55821f9fb0(int type)
    {
        if (type == 0)
        {
            effects.Add(new C_ae0c266a56(this, 6, 1, w / 2 - 5, 0, -1));
        }
        if (type == 1)
        {
            effects.Add(new C_ae0c266a56(this, 7, 1, 0, 0, C_e21e0cb3e3.BOTTOM_HCENTER));
        }
    }

    public void m_266d74f177(int v_8361286891, int v_cbed10ca5e)
    {
        if (Math.abs(v_8361286891 - x) > 500 || Math.abs(v_cbed10ca5e - y) > 500)
        {
            x = v_8361286891;
            y = v_cbed10ca5e;
            vx = vy = 0;
            currentMovePoint = null;
            if (m_4b0f954f58())
            {
                m_477a571782(C_36d1d728bc.STAND);
            }
            else
            {
                m_477a571782(C_36d1d728bc.FALL);
            }
            return;
        }
        if (currentMovePoint == null)
        {
            currentMovePoint = new C_a81bbd924a(v_8361286891, v_cbed10ca5e);
            return;
        }
        currentMovePoint.xEnd = v_8361286891;
        currentMovePoint.yEnd = v_cbed10ca5e;
    }

    public void m_b619ffaff3()
    {
        if (skillPaint != null)
        {
            return;
        }
        C_d52334bc0e.instance.gameScreen.cmdQues.isShow = false;
        focus.Clear();
        int minX = C_d52334bc0e.instance.gameScreen.cmx + 10;
        int minY = C_d52334bc0e.instance.gameScreen.cmy + 10;
        int maxX = C_d52334bc0e.instance.gameScreen.cmx + C_19d3544ad4.w - 10;
        int maxY = C_d52334bc0e.instance.gameScreen.cmy + C_19d3544ad4.h - 10;

        int index = 0;

        for (C_22ff7b969a player : C_d52334bc0e.instance.gameScreen.players)
        {
            if (player.x >= minX && player.y >= minY && player.x <= maxX && player.y <= maxY)
            {
                if ((isSelectEnemy && m_1b2595ecee(player)) || (isSelectPlayer && !isSelectEnemy))
                {
                    focus.Add(player);
                    if (playerFocus != null && playerFocus.equals(player))
                    {
                        index = focus.Count();
                    }
                }
            }
        }

        if (isSelectItemMap)
        {
            for (C_0104442951 v_c1766673d2 : C_d52334bc0e.instance.gameScreen.itemMaps)
            {
                if (v_c1766673d2.x >= minX && v_c1766673d2.y >= minY && v_c1766673d2.x <= maxX && v_c1766673d2.y <= maxY)
                {
                    focus.Add(v_c1766673d2);
                    if (itemFocus != null && itemFocus.equals(v_c1766673d2))
                    {
                        index = focus.Count();
                    }
                }
            }
        }

        if (isSelectMonster)
        {
            for (C_d91bd453f1 v_66e8c4520e : C_d52334bc0e.instance.gameScreen.monsters)
            {
                if (v_66e8c4520e.x >= minX && v_66e8c4520e.y >= minY && v_66e8c4520e.x <= maxX && v_66e8c4520e.y <= maxY)
                {
                    focus.Add(v_66e8c4520e);
                    if (monsterFocus != null && monsterFocus.equals(v_66e8c4520e))
                    {
                        index = focus.Count();
                    }
                }
            }
        }

        if (isSelectNpc)
        {
            for (C_13d6061729 v_140db4b56a : C_d52334bc0e.instance.gameScreen.npcs)
            {
                if (v_140db4b56a.x >= minX && v_140db4b56a.y >= minY && v_140db4b56a.x <= maxX && v_140db4b56a.y <= maxY)
                {
                    focus.Add(v_140db4b56a);
                    if (npcFocus != null && npcFocus.equals(v_140db4b56a))
                    {
                        index = focus.Count();
                    }
                }
            }
        }

        if (focus.Count() > 0)
        {
            if (index >= focus.Count())
            {
                index = 0;
            }
            m_4c8b04de07(focus.Get(index));
        }
        else
        {
            monsterFocus = null;
            npcFocus = null;
            playerFocus = null;
            itemFocus = null;
        }
    }

    public boolean m_1b2595ecee(C_22ff7b969a player)
    {
        if (equals(player))
        {
            return false;
        }
        if (player == null || mySkill == null)
        {
            return false;
        }
        if (mySkill.template.id == 10)
        {
            return true;
        }
        if (player.m_848e599ccb())
        {
            return false;
        }
        if (typePk == 1 && player.typePk == 1 && player.id == killId)
        {
            return true;
        }
        if (player.typePk == 3)
        {
            return true;
        }

        if (Map.mapId != 0 && Map.mapId != 22)
        {
            if (typePk == 2)
            {
                return true;
            }
            if (player.typePk == 2)
            {
                return true;
            }
            if (typeFlag > 0 && player.typeFlag > 0 && (typeFlag != player.typeFlag || player.typeFlag == 1))
            {
                return true;
            }
        }
        return false;
    }

    public void m_92a80fd0e8()
    {
        if (me.monsterFocus != null && monsterFocus.hp <= 0 && timeFocusToMob > 5)
        {
            timeFocusToMob = 5;
            return;
        }
        if (me.skillPaint != null || me.dart != null)
        {
            timeFocusToMob = 100;
            return;
        }
        if (timeFocusToMob > 0)
        {
            timeFocusToMob--;
            return;
        }
        if (C_19d3544ad4.gameTick % 2 == 0 || m_1b2595ecee(playerFocus))
        {
            return;
        }
        C_cc9dce58d5 gameScreen = C_d52334bc0e.instance.gameScreen;
        if ((gameScreen.isCanAutoPlay || gameScreen.isAutoFindMob) && gameScreen.isAutoPlay)
        {
            return;
        }
        int num = 60;
        int[] array = new int[] { -1, -1, -1, -1 };
        int v_e1d9d4e406 = gameScreen.cmx - 10;
        int v_7d26f47f21 = gameScreen.cmx + C_19d3544ad4.w + 10;
        int cmy = gameScreen.cmy;
        int v_d41adecb6d = gameScreen.cmy + C_19d3544ad4.h + 10;
        if (isManualFocus)
        {
            if ((monsterFocus != null && !monsterFocus.m_848e599ccb() && v_e1d9d4e406 <= monsterFocus.x && monsterFocus.x <= v_7d26f47f21 && cmy <= monsterFocus.y && monsterFocus.y <= v_d41adecb6d)
                    || (npcFocus != null && v_e1d9d4e406 <= npcFocus.x && npcFocus.x <= v_7d26f47f21 && cmy <= npcFocus.y && npcFocus.y <= v_d41adecb6d)
                    || (playerFocus != null && v_e1d9d4e406 <= playerFocus.x && playerFocus.x <= v_7d26f47f21 && cmy <= playerFocus.y && playerFocus.y <= v_d41adecb6d)
                    || (itemFocus != null && v_e1d9d4e406 <= itemFocus.x && itemFocus.x <= v_7d26f47f21 && cmy <= itemFocus.y && itemFocus.y <= v_d41adecb6d))
            {
                return;
            }
            isManualFocus = false;
        }
        v_e1d9d4e406 = me.x - 160;
        v_7d26f47f21 = me.x + 160;
        cmy = me.y - 60;
        v_d41adecb6d = me.y + 60;
        if (npcFocus == null)
        {
            if (isSelectNpc)
            {
                for (int i = 0; i < gameScreen.npcs.Count(); i++)
                {
                    C_13d6061729 v_140db4b56a = gameScreen.npcs.Get(i);
                    int v_3829dd884c = Math.abs(me.x - v_140db4b56a.x);
                    int v_ae600f544f = Math.abs(me.y - v_140db4b56a.y);
                    int v_217bb8949e = ((v_3829dd884c <= v_ae600f544f) ? v_ae600f544f : v_3829dd884c);
                    v_e1d9d4e406 = me.x - 160;
                    v_7d26f47f21 = me.x + 160;
                    cmy = me.y - 60;
                    v_d41adecb6d = me.y + 60;
                    if (v_e1d9d4e406 <= v_140db4b56a.x && v_140db4b56a.x <= v_7d26f47f21 && cmy <= v_140db4b56a.y && v_140db4b56a.y <= v_d41adecb6d && (npcFocus == null || v_217bb8949e < array[1]))
                    {
                        npcFocus = v_140db4b56a;
                        array[1] = v_217bb8949e;
                    }
                }
            }
        }
        else
        {
            if (v_e1d9d4e406 <= npcFocus.x && npcFocus.x <= v_7d26f47f21 && cmy <= npcFocus.y && npcFocus.y <= v_d41adecb6d)
            {
                clearFocus(1);
                return;
            }
            npcFocus = null;
            if (isSelectNpc)
            {
                for (int j = 0; j < gameScreen.npcs.Count(); j++)
                {
                    C_13d6061729 v_778758f970 = gameScreen.npcs.Get(j);
                    int v_0602e9aed3 = Math.abs(me.x - v_778758f970.x);
                    int v_6f958c1a86 = Math.abs(me.y - v_778758f970.y);
                    int v_5afc427077 = ((v_0602e9aed3 <= v_6f958c1a86) ? v_6f958c1a86 : v_0602e9aed3);
                    v_e1d9d4e406 = me.x - 160;
                    v_7d26f47f21 = me.x + 160;
                    cmy = me.y - 60;
                    v_d41adecb6d = me.y + 60;
                    if (v_e1d9d4e406 <= v_778758f970.x && v_778758f970.x <= v_7d26f47f21 && cmy <= v_778758f970.y && v_778758f970.y <= v_d41adecb6d && (npcFocus == null || v_5afc427077 < array[1]))
                    {
                        npcFocus = v_778758f970;
                        array[1] = v_5afc427077;
                    }
                }
            }
        }
        if (itemFocus == null)
        {
            if (isSelectItemMap)
            {
                for (int k = 0; k < gameScreen.itemMaps.Count(); k++)
                {
                    C_0104442951 v_c1766673d2 = gameScreen.itemMaps.Get(k);
                    int v_2c889f5d46 = Math.abs(me.x - v_c1766673d2.x);
                    int v_227171f5ac = Math.abs(me.y - v_c1766673d2.y);
                    int v_b3bfe4848c = ((v_2c889f5d46 <= v_227171f5ac) ? v_227171f5ac : v_2c889f5d46);
                    if (v_2c889f5d46 > 48 || v_227171f5ac > 48 || (itemFocus != null && v_b3bfe4848c >= array[3]))
                    {
                        continue;
                    }
                    itemFocus = v_c1766673d2;
                    array[3] = v_b3bfe4848c;
                }
            }
        }
        else
        {
            if (v_e1d9d4e406 <= itemFocus.x && itemFocus.x <= v_7d26f47f21 && cmy <= itemFocus.y && itemFocus.y <= v_d41adecb6d)
            {
                clearFocus(3);
                return;
            }
            itemFocus = null;
            if (isSelectItemMap)
            {
                for (int l = 0; l < gameScreen.itemMaps.Count(); l++)
                {
                    C_0104442951 v_0a7f465a5e = gameScreen.itemMaps.Get(l);
                    int v_8fca5b7372 = Math.abs(me.x - v_0a7f465a5e.x);
                    int v_3b67ca0cc9 = Math.abs(me.y - v_0a7f465a5e.y);
                    int v_16e205730d = ((v_8fca5b7372 <= v_3b67ca0cc9) ? v_3b67ca0cc9 : v_8fca5b7372);
                    if (v_e1d9d4e406 > v_0a7f465a5e.x || v_0a7f465a5e.x > v_7d26f47f21 || cmy > v_0a7f465a5e.y || v_0a7f465a5e.y > v_d41adecb6d || (itemFocus != null && v_16e205730d >= array[3]))
                    {
                        continue;
                    }
                    itemFocus = v_0a7f465a5e;
                    array[3] = v_16e205730d;
                }
            }
        }
        v_e1d9d4e406 = me.x - me.mySkill.m_2be89b0fa1() - 90;
        v_7d26f47f21 = me.x + me.mySkill.m_2be89b0fa1() + 90;
        cmy = me.y - me.mySkill.m_9b5b100df2() - num - 120;
        v_d41adecb6d = me.y + me.mySkill.m_9b5b100df2() + 120;
        if (v_d41adecb6d > me.y + 180)
        {
            v_d41adecb6d = me.y + 180;
        }
        if (monsterFocus == null)
        {
            if (isSelectMonster)
            {
                for (int m = 0; m < gameScreen.monsters.Count(); m++)
                {
                    C_d91bd453f1 v_66e8c4520e = gameScreen.monsters.Get(m);
                    if (v_66e8c4520e instanceof C_e0315be8d1)
                    {
                        continue;
                    }
                    int v_87c5dc6d89 = Math.abs(me.x - v_66e8c4520e.x);
                    int v_adca43d3c9 = Math.abs(me.y - v_66e8c4520e.y);
                    int v_161683ecaa = ((v_87c5dc6d89 <= v_adca43d3c9) ? v_adca43d3c9 : v_87c5dc6d89);
                    if (v_e1d9d4e406 <= v_66e8c4520e.x && v_66e8c4520e.x <= v_7d26f47f21 && cmy <= v_66e8c4520e.y && v_66e8c4520e.y <= v_d41adecb6d && (monsterFocus == null || v_161683ecaa < array[0]))
                    {
                        monsterFocus = v_66e8c4520e;
                        array[0] = v_161683ecaa;
                    }
                }
            }
        }
        else
        {
            if (!monsterFocus.m_848e599ccb() && v_e1d9d4e406 <= monsterFocus.x && monsterFocus.x <= v_7d26f47f21 && cmy <= monsterFocus.y && monsterFocus.y <= v_d41adecb6d)
            {
                clearFocus(0);
                return;
            }
            monsterFocus = null;
            if (isSelectMonster)
            {
                for (int n = 0; n < gameScreen.monsters.Count(); n++)
                {
                    C_d91bd453f1 v_71535d0639 = gameScreen.monsters.Get(n);
                    if (v_71535d0639 instanceof C_e0315be8d1)
                    {
                        continue;
                    }
                    int v_27ee4b1186 = Math.abs(me.x - v_71535d0639.x);
                    int v_de37941a1b = Math.abs(me.y - v_71535d0639.y);
                    int v_2211d14066 = ((v_27ee4b1186 <= v_de37941a1b) ? v_de37941a1b : v_27ee4b1186);
                    if (v_e1d9d4e406 <= v_71535d0639.x && v_71535d0639.x <= v_7d26f47f21 && cmy <= v_71535d0639.y && v_71535d0639.y <= v_d41adecb6d && (monsterFocus == null || v_2211d14066 < array[0]))
                    {
                        monsterFocus = v_71535d0639;
                        array[0] = v_2211d14066;
                    }
                }
            }
        }
        if (!gameScreen.isCanAutoPlay || !gameScreen.isAutoPlay)
        {
            if (playerFocus == null)
            {
                for (int v_e95a823a08 = 0; v_e95a823a08 < gameScreen.players.Count(); v_e95a823a08++)
                {
                    C_22ff7b969a player = gameScreen.players.Get(v_e95a823a08);
                    if (!player.isDisciple)
                    {
                        int v_e0c2c75c1b = Math.abs(me.x - player.x);
                        int v_e61e7cb42c = Math.abs(me.y - player.y);
                        int v_2cfd6ce552 = ((v_e0c2c75c1b <= v_e61e7cb42c) ? v_e61e7cb42c : v_e0c2c75c1b);
                        if (v_e1d9d4e406 <= player.x && player.x <= v_7d26f47f21 && cmy <= player.y && player.y <= v_d41adecb6d && (playerFocus == null || v_2cfd6ce552 < array[2]))
                        {
                            if ((isSelectEnemy && m_1b2595ecee(player)) || (isSelectPlayer && !isSelectEnemy))
                            {
                                playerFocus = player;
                                array[2] = v_2cfd6ce552;
                            }
                        }
                    }
                }
            }
            else
            {
                if (v_e1d9d4e406 <= playerFocus.x && playerFocus.x <= v_7d26f47f21 && cmy <= playerFocus.y && playerFocus.y <= v_d41adecb6d)
                {
                    clearFocus(2);
                    return;
                }
                playerFocus = null;
                for (int v_284b0fd1f0 = 0; v_284b0fd1f0 < gameScreen.players.Count(); v_284b0fd1f0++)
                {
                    C_22ff7b969a v_2369bf85b4 = gameScreen.players.Get(v_284b0fd1f0);
                    int v_ad3cc78a2f = Math.abs(me.x - v_2369bf85b4.x);
                    int v_63155cbad9 = Math.abs(me.y - v_2369bf85b4.y);
                    int v_823f923544 = ((v_ad3cc78a2f <= v_63155cbad9) ? v_63155cbad9 : v_ad3cc78a2f);
                    if (v_e1d9d4e406 <= v_2369bf85b4.x && v_2369bf85b4.x <= v_7d26f47f21 && cmy <= v_2369bf85b4.y && v_2369bf85b4.y <= v_d41adecb6d && (playerFocus == null || v_823f923544 < array[2]))
                    {
                        if ((isSelectEnemy && m_1b2595ecee(v_2369bf85b4)) || (isSelectPlayer && !isSelectEnemy))
                        {
                            playerFocus = v_2369bf85b4;
                            array[2] = v_823f923544;
                        }
                    }
                }
            }
        }

        int v_a87dbc34b7 = -1;
        for (int v_8df902816a = 0; v_8df902816a < array.length; v_8df902816a++)
        {
            if (v_a87dbc34b7 == -1)
            {
                if (array[v_8df902816a] != -1)
                {
                    v_a87dbc34b7 = v_8df902816a;
                }
            }
            else if (array[v_8df902816a] < array[v_a87dbc34b7] && array[v_8df902816a] != -1)
            {
                v_a87dbc34b7 = v_8df902816a;
            }
        }
        clearFocus(v_a87dbc34b7);
        if (this.equals(me) && m_1b2595ecee(C_22ff7b969a.me.playerFocus))
        {
            npcFocus = null;
            itemFocus = null;
        }
    }

    public void clearFocus(int index)
    {
        switch (index)
        {
            case 0:
                npcFocus = null;
                playerFocus = null;
                itemFocus = null;
                break;
            case 1:
                monsterFocus = null;
                playerFocus = null;
                itemFocus = null;
                break;
            case 2:
                monsterFocus = null;
                npcFocus = null;
                itemFocus = null;
                break;
            case 3:
                monsterFocus = null;
                npcFocus = null;
                playerFocus = null;
                break;
        }
    }

    public boolean m_a245db8e1f()
    {
        return mp >= m_da0c74bb18();
    }

    public int m_da0c74bb18()
    {
        try
        {
            if (mySkill.template.typeMana != 1)
            {
                return mySkill.m_085fd7e198();
            }
            return (int)(mySkill.m_085fd7e198() * maxMp / 100);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return 0;
    }

    public boolean m_45b45dd13d()
    {
        for (int i = 0; i < itemsBag.Count(); i++) {
            if (itemsBag.Get(i) != null){
                return true;
            }
        }
        return false;
    }

    public void m_4c8b04de07(C_aa912bb9b3 v_c3d11d3b13)
    {
        if (v_c3d11d3b13 == null)
        {
            return;
        }
        if (v_c3d11d3b13 instanceof C_d91bd453f1)
        {
            monsterFocus = (C_d91bd453f1)v_c3d11d3b13;
            npcFocus = null;
            playerFocus = null;
            itemFocus = null;
        }
         else if (v_c3d11d3b13 instanceof C_13d6061729)
        {
            monsterFocus = null;
            npcFocus = (C_13d6061729)v_c3d11d3b13;
            playerFocus = null;
            itemFocus = null;
        }
         else if (v_c3d11d3b13 instanceof C_22ff7b969a)
        {
            monsterFocus = null;
            npcFocus = null;
            playerFocus = (C_22ff7b969a)v_c3d11d3b13;
            itemFocus = null;
        }
         else if (v_c3d11d3b13 instanceof C_0104442951)
        {
            monsterFocus = null;
            npcFocus = null;
            playerFocus = null;
            itemFocus = (C_0104442951)v_c3d11d3b13;
        }
        isManualFocus = true;
    }

    public C_846732284d m_bb2b5283d8(int id)
    {
        for (C_846732284d skill : skills)
        {
            if (skill.template.id == id)
            {
                return skill;
            }
        }
        return null;
    }

    public boolean m_1fc0a156ce()
    {
        if (mySkill != null)
        {
            return mySkill.template.type == 1;
        }
        return false;
    }

    public boolean m_6ac397873d()
    {
        if (mySkill == null)
        {
            return false;
        }
        if (mySkill.level == 0)
        {
            return false;
        }
        if (mySkill.template.typeMana == 0 && mp < mySkill.m_085fd7e198())
        {
            C_b5511762f1.addInfo(C_f59fe6739a.NOT_ENOUGH_MP, 0);
            return false;
        }
        if (mySkill.template.typeMana == 1 && mp * 100 / maxMp < mySkill.m_085fd7e198())
        {
            C_b5511762f1.addInfo(C_f59fe6739a.NOT_ENOUGH_MP, 0);
            return false;
        }
        return true;
    }

    public void m_baff664666(String info)
    {
        chatInfo.m_baff664666(info);
    }

    private static final String ZERO_PERCENT = "0.00%";

    public String m_a00f6ec068() {
        try {
            if (level >= C_19d3544ad4.levels.size() - 1) {
                return ZERO_PERCENT;
            }
            long min = C_19d3544ad4.levels.get(level).power;
            long max = C_19d3544ad4.levels.get(level + 1).power;
            if (max <= min) {
                return ZERO_PERCENT;
            }
            float v_8e943ff8bd = (float)(power - min) * 100f / (max - min);
            return String.format("%.2f%%", Math.max(0, Math.min(100, v_8e943ff8bd)));
        } catch (Exception e) {
            return ZERO_PERCENT;
        }
    }

    public static int m_2a096dbe70(long power)
    {
        for (int i = 0; i < C_19d3544ad4.levels.Count(); i++)
        {
            if (power >= C_19d3544ad4.levels.get(i).power)
            {
                if (i < C_19d3544ad4.levels.Count() - 1 && power < C_19d3544ad4.levels.Get(i + 1).power)
                {
                    return i;
                }
                else if (i == C_19d3544ad4.levels.Count() - 1)
                {
                    return i;
                }
            }
        }
        return 0;
    }

    public void m_ece65cf6f2()
    {
        isFusion = false;
        isLockKey = false;
        tFusion = 0;
    }

    public void m_6f9cbc6729(int v_a207602f52)
    {
        tFusion = 0;
        if (equals(me))
        {
            C_d52334bc0e.instance.panel.Close();
            isLockKey = true;
        }
        isFusion = true;
    }

    public boolean m_454130609c()
    {
        try
        {
            int y = this.y;
            if (m_4b0f954f58())
            {
                y--;
            }
            int start = x - w / 2 + 1;
            int v_144775cd43 = x + w / 2 - 1;
            for (int i = y - h + 1; i <= y; i++)
            {
                for (int j = start; j <= v_144775cd43; j++)
                {
                    if (Map.m_e83343874a(j, i))
                    {
                        return true;
                    }
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return false;
    }

    public boolean m_454130609c(int vx)
    {
        try
        {
            int y = this.y;
            if (m_4b0f954f58())
            {
                y--;
            }
            int start = x + vx - w / 2 + 1;
            int v_144775cd43 = x + vx + w / 2 + 1;
            for (int i = y - h + 1; i <= y; i++)
            {
                for (int j = start; j <= v_144775cd43; j++)
                {
                    if (Map.m_e83343874a(j, i))
                    {
                        return true;
                    }
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return false;
    }

    public boolean m_4b0f954f58()
    {
        try
        {
            int start = x - w / 2 + 1;
            int v_144775cd43 = x + w / 2 - 1;
            for (int i = start; i <= v_144775cd43; i++)
            {
                if (Map.m_e83343874a(i, y))
                {
                    return true;
                }
            }
            return false;
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return false;
    }

    public boolean m_4b0f954f58(int v_239a3a9c18)
    {
        try
        {
            int start = x - w / 2 + 1;
            int v_144775cd43 = x + w / 2 - 1;
            for (int i = start; i <= v_144775cd43; i++)
            {
                if (Map.m_e83343874a(i, y + v_239a3a9c18))
                {
                    return true;
                }
            }
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
        return false;
    }


}