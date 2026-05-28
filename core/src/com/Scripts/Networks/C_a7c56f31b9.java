package com.Scripts.Networks;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Dialogs.C_b5511762f1;
import com.Scripts.Entites.C_aa912bb9b3;
import com.Scripts.Entites.Monsters.C_d91bd453f1;
import com.Scripts.Entites.Players.C_22ff7b969a;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Items.C_02a89de396;
import com.Scripts.Models.Map;
import com.Scripts.Skills.C_846732284d;

public class C_a7c56f31b9
{
    public static C_a7c56f31b9 instance = new C_a7c56f31b9();

    public static final int ACTION_USE_ITEM = 0;

    public static final int ACTION_UNDRESS_ITEM = 1;

    public static final int ACTION_BUY_ITEM = 2;

    public static final int ACTION_THROW_ITEM = 3;

    public static int ACTION_PUT_IN_ITEM = 4;

    public static int ACTION_TYPE_PUT_OUT_ITEM = 5;

    public static int ACTION_TYPE_SELL_ITEM = 6;

    public static int ACTION_TYPE_DISCIPLE_UNDRESS = 7;

    public static int ACTION_TYPE_DISCIPLE_WEAR = 8;

    public static int ACTION_TYPE_PET_WEAR = 9;

    public static int ACTION_TYPE_PET_UNDRESS = 10;

    public static final int ACTION_UNDRESS_ITEM_OTHER = 11;

    public static int ACTION_TYPE_DISCIPLE_UNDRESS_OTHER = 12;

    public static int TYPE_UPGRADE_ITEM = 4;

    public static int TYPE_UPGRADE_STONE = 5;

    public static int TYPE_TRADE = 6;

    public static int TYPE_TRADE_FRIEND = 7;

    public static int TYPE_BOX = 8;

    public static int FRIEND_ACTION_SHOW = 0;

    public static int FRIEND_ACTION_ADD = 1;

    public static int FRIEND_ACTION_DEL = 2;

    public static int ENEMY_ACTION_SHOW = 0;

    public static int ENEMY_ACTION_DEL = 1;

    public static long lastTimeChangeZone;

    public void m_a347366b64(int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.UPDATE_DATA);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_3a2b7fac11(String v_8fbfb533d9)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.CHECK_KEY_CONNECTION);
            message.writer().m_c30ed01d39(v_8fbfb533d9);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
        }
    }

    public void m_3d70c3322e(int iconId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-22);
            message.writer().m_9349723376(iconId);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_1eed410f6d(String username, String password)
    {
        try
        {
            C_22ff7b969a.me = new C_22ff7b969a();
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.LOGIN);
            message.writer().m_c30ed01d39(C_86e622d440.VERSION);
            message.writer().m_c30ed01d39(username);
            message.writer().m_c30ed01d39(password);
            message.writer().m_cd6c81cd6c(C_86e622d440.LOGIN_VERSION);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_097e178366(String name, int gender)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.CREATE_PALYER);
            message.writer().m_c30ed01d39(name);
            message.writer().m_cd6c81cd6c(gender);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_ed11e73624(String email, String username, String password)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-118);
            message.writer().m_c30ed01d39(email);
            message.writer().m_c30ed01d39(username);
            message.writer().m_c30ed01d39(password);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_b1726375a8()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-115);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_c52e6e996a()
    {
        if (C_22ff7b969a.isChangingMap || (C_22ff7b969a.me.x == C_22ff7b969a.me.xSend && C_22ff7b969a.me.y == C_22ff7b969a.me.ySend)
                || C_a540a610b4.isStopReadMessage || C_22ff7b969a.me.isSpaceship || C_22ff7b969a.me.y <= 0)
        {
            return;
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150((-114));
            C_22ff7b969a.me.xSend = C_22ff7b969a.me.x;
            C_22ff7b969a.me.ySend = C_22ff7b969a.me.y;
            message.writer().m_9349723376(C_22ff7b969a.me.x);
            message.writer().m_9349723376(C_22ff7b969a.me.y);
            m_1843058be8(message);
            message.cleanup();
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_b29fef798d()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-113);
            m_1843058be8(message);
            message.cleanup();
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_a6c999a562(int type, String id)
    {
//        try
//        {
//            Message message = new Message(MessageName.REQUEST_MAP);
//            message.writer().WriteByte(type);
//            message.writer().WriteUTF(id);
//            SendMessage(message);
//        }
//        catch (Exception ex)
//        {
//            Debug.Log(ex);
//        }
    }
    public void m_d308daf90d()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.REQUEST_ASSET_MANIFEST);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void chat(String text)
    {

        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-112);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void chatPlayer(int id, String text)
    {
        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-110);
            message.writer().m_2d31059fbc(id);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_20d1c3ca16(String text)
    {
        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-111);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_a1c408e7ab(String text)
    {
        if (C_22ff7b969a.me.clan == null)
        {
            return;
        }
        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-63);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_c601af9650(String text)
    {
        if (C_22ff7b969a.me.team == null)
        {
            return;
        }
        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-62);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void chatPlayer(String text, int playerId)
    {
        if (text == null || text.length() == 0)
        {
            return;
        }
        if (text.length() > 200)
        {
            text = text.substring(0, 200);
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-61);
            message.writer().m_2d31059fbc(playerId);
            message.writer().m_c30ed01d39(text);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_8e3471d031(C_aa912bb9b3 focus)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-108);
            if (focus == null)
            {
                message.writer().m_cd6c81cd6c(-1);
            }
            else if (focus instanceof C_22ff7b969a)
            {
                message.writer().m_cd6c81cd6c(0);
                message.writer().m_2d31059fbc(focus.id);
            }
             else
            {
                message.writer().m_cd6c81cd6c(1);
                message.writer().m_2d31059fbc(focus.id);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_7dee613a00(C_846732284d skill, C_aa912bb9b3 focus)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-72);
            message.writer().m_cd6c81cd6c(skill.template.id);
            if (focus != null && C_22ff7b969a.me.mySkill.template.type != 1)
            {
                if (focus instanceof C_d91bd453f1)
                {
                    message.writer().m_cd6c81cd6c(1);
                }
                 else if (focus instanceof C_22ff7b969a)
                {
                    message.writer().m_cd6c81cd6c(0);
                }
                message.writer().m_2d31059fbc(focus.id);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
        }
    }

    public void m_b95a419f57(int templateId)
    {
         /*try
         {
             Message message = new Message(-103);
             message.writer().WriteByte(templateId);
             SendMessage(message);
         }
         catch (Exception ex)
         {
             Debug.Log(ex);
         }*/
    }

    public static void returnFromDie()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-97);
            m_1843058be8(message);
            message.cleanup();
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void liveFormDie()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-96);
            m_1843058be8(message);
            message.cleanup();
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_83c465fd7e(int templateId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-93);
            message.writer().m_cd6c81cd6c(templateId);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_938b5423ed(int templateId, int v_44920c05fa)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-92);
            message.writer().m_cd6c81cd6c(templateId);
            message.writer().m_cd6c81cd6c(v_44920c05fa);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_b3e273b829(int index, int point)
    {
        if (C_22ff7b969a.me.task == null)
        {
            return;
        }
        if (C_22ff7b969a.me.task.id < 1 || (C_22ff7b969a.me.task.id == 1 && C_22ff7b969a.me.task.index < 2))
        {
            C_b5511762f1.addInfo("Chưa đủ cấp độ để nâng cấp!", 0);
            return;
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-90);
            message.writer().m_cd6c81cd6c(index);
            message.writer().m_9349723376(point);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_1bb05e95af(int index, int point)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-26);
            message.writer().m_cd6c81cd6c(3);
            message.writer().m_cd6c81cd6c(index);
            message.writer().m_9349723376(point);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_82dbdf42ab()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-26);
            message.writer().m_cd6c81cd6c(7);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void upSkill(int templateId, int point)
    {
        if (C_22ff7b969a.me.task == null)
        {
            return;
        }
        if (C_22ff7b969a.me.task.id < 1 || (C_22ff7b969a.me.task.id == 1 && C_22ff7b969a.me.task.index < 1))
        {
            C_b5511762f1.addInfo("Chưa đủ cấp độ để nâng cấp!", 0);
            return;
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-89);
            message.writer().m_cd6c81cd6c(templateId);
            // message.writer().WriteByte(point);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_6d0657c65c(int type, int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-88);
            message.writer().m_cd6c81cd6c(type);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_abda8320e6(int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-24);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_a6f9d039c9(int v_d1ca32319d, int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-86);
            message.writer().m_cd6c81cd6c(v_d1ca32319d);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_41c334c200(int areaId)
    {
        if (Map.areaId == areaId)
        {
            C_b5511762f1.addInfo("Bạn đang ở khu vực này", 0);
            return;
        }
        if (C_2851929e80.m_2f44611abc() - lastTimeChangeZone < 500)
        {
            return;
        }
        C_9ea9b939e7.m_9e9ddb7e71();
        lastTimeChangeZone = C_2851929e80.m_2f44611abc();
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-84);
            message.writer().m_cd6c81cd6c(areaId);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_facbd09199(int v_44920c05fa)
    {
        if (C_22ff7b969a.me.hp <= 0 || C_22ff7b969a.me.isDie)
        {
            C_b5511762f1.addInfo("Không thể thực hiện khi đang kiệt sức", 0);
            return;
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-59);
            message.writer().m_cd6c81cd6c(v_44920c05fa);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_050b35a96c(int v_6a0e8eec4d)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-79);
            message.writer().m_2d31059fbc(v_6a0e8eec4d);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_2db995ff50(int tabIndex, int id, int quantity)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-78);
            message.writer().m_cd6c81cd6c(tabIndex);
            message.writer().m_2d31059fbc(id);
            message.writer().m_2d31059fbc(quantity);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void sellItem(int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-76);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_08c6aa6e71(int type, int playerId, String name)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-75);
            message.writer().m_cd6c81cd6c(type);
            if (type == 3)
            {
                message.writer().m_c30ed01d39(name);
            }
            else if (type != 0)
            {
                message.writer().m_2d31059fbc(playerId);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_9e72bbf165(int type, int playerId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-74);
            message.writer().m_cd6c81cd6c(type);
            if (type != 0)
            {
                message.writer().m_2d31059fbc(playerId);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_7d907de799(int type, int playerId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-71);
            message.writer().m_cd6c81cd6c(type);
            if (type == 0 || type == 4 || type == 5 || type == 7)
            {
                message.writer().m_2d31059fbc(playerId);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void soloActions(int playerId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-66);
            message.writer().m_2d31059fbc(playerId);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void changePk(int type, int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-64);
            message.writer().m_cd6c81cd6c(type);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_7075b8735d(C_02a89de396 item, C_2f74640b42<Integer> items)
    {
        if (item == null)
        {
            return;
        }
        if (items == null || items.Count() == 0)
        {
            return;
        }
         /*try
         {
             Message message = new Message(-58);
             message.writer().WriteByte(item.indexUI);
             message.writer().WriteByte(items.Count);
             foreach (int i in items)
             {
                 message.writer().WriteByte(i);
             }
             SendMessage(message);
         }
         catch (Exception ex)
         {
             Debug.Log(ex);
         }*/
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-37);
            message.writer().m_cd6c81cd6c(items.Count() + 1);
            message.writer().m_cd6c81cd6c(item.indexUI);
            for (int i : items)
            {
                message.writer().m_cd6c81cd6c(i);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_7075b8735d(C_2f74640b42<Integer> items)
    {
        if (items == null || items.Count() == 0)
        {
            return;
        }
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-37);
            message.writer().m_cd6c81cd6c(items.Count());
            for (int i : items)
            {
                message.writer().m_cd6c81cd6c(i);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_a87e840c26(C_2f74640b42<Integer> items)
    {
        m_7075b8735d(items);
         /*if (items == null || items.Count == 0)
         {
             return;
         }
         try
         {
             Message message = new Message(-56);
             message.writer().WriteByte(items[0]);
             SendMessage(message);
         }
         catch (Exception ex)
         {
             Debug.Log(ex);
         }*/
    }

    public static void m_1ff0538198(int id)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-50);
            message.writer().m_2d31059fbc(id);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_0cb0e135b2(int type, int playerId, int index, int quantity)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-55);
            message.writer().m_cd6c81cd6c(type);
            if (type == 0)
            {
                message.writer().m_2d31059fbc(playerId);
            }
            else if (type == 3)
            {
                message.writer().m_cd6c81cd6c(index);
                message.writer().m_2d31059fbc(quantity);
            }
            else if (type == 4)
            {
                message.writer().m_cd6c81cd6c(index);
            }
            else if (type == 5)
            {
                if (index > C_22ff7b969a.me.coin)
                {
                    C_b5511762f1.addInfo("Bạn không đủ xu để giao dịch.", 0);
                    return;
                }
                message.writer().m_e8ba6820e9(quantity);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_96431f1314(int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-49);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void C_261fd587a8(C_2f74640b42<C_44fa36fcc2> textFields)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-46);
            for (C_44fa36fcc2 item : textFields)
            {
                message.writer().m_c30ed01d39(item.m_76c80bba0e());
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_4f8f16c1b0()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-42);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_00994d4112()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-21);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_d555a49b5a()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-20);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_b51320a311(int type, int v_18325bd8fe, String content)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-44);
            if (type == -1 || type == 8)
            {
                message.writer().m_cd6c81cd6c(type);
            }
            else if (type == 0 || type == 1 || type == 2 || type == 5 || type == 6 || type == 7 || type == 9)
            {
                message.writer().m_cd6c81cd6c(type);
                message.writer().m_2d31059fbc(v_18325bd8fe);
            }
            else if (type == 3 || type == 4)
            {
                message.writer().m_cd6c81cd6c(type);
                if (type == 3 && content.length() > 50)
                {
                    content = content.substring(0, 50);
                }
                if (type == 4 && content.length() > 200)
                {
                    content = content.substring(0, 200);
                }
                message.writer().m_c30ed01d39(content);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_6efb022a33(int type, int index, int id, int price, int quantity)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-41);
            message.writer().m_cd6c81cd6c(type);
            if (type == 0)
            {
                message.writer().m_cd6c81cd6c(index);
                message.writer().m_2d31059fbc(quantity);
                message.writer().m_2d31059fbc(price);
            }
            else if (type == 1 || type == 2)
            {
                message.writer().m_2d31059fbc(id);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_1e95e9d357(int action, int playerId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-29);
            message.writer().m_cd6c81cd6c(action);
            if (playerId != -1)
            {
                message.writer().m_2d31059fbc(playerId);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public static void m_58ff7e1bee(int action, int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-23);
            message.writer().m_cd6c81cd6c(action);
            if (action != -1)
            {
                message.writer().m_cd6c81cd6c(index);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_a0f40e93bf(int playerId)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-19);
            message.writer().m_2d31059fbc(playerId);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_75d60be214(int id)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-13);
            message.writer().m_cd6c81cd6c(id);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_1aef1f6c1f(int action, int coin)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-12);
            message.writer().m_cd6c81cd6c(action);
            if (action != 0)
            {
                message.writer().m_2d31059fbc(coin);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_791f83fc75(boolean v_e0f70206ac, int v_5f20f08708)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-11);
            message.writer().m_3a746f13c3(v_e0f70206ac);
            if (v_e0f70206ac)
            {
                message.writer().m_cd6c81cd6c(v_5f20f08708);
            }
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_dca729a989(int index)
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-10);
            message.writer().m_cd6c81cd6c(index);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_c7e1148cf7()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-9);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_3c774a81cf()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(-8);
            m_1843058be8(message);
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }
    public void m_700ef48d4f()
    {
        try
        {
            C_1ebf745150 message = new C_1ebf745150(C_54767b3f5c.TASK_GO_TO_MAP);
            m_1843058be8(message);
            message.cleanup();
        }
        catch (Exception ex)
        {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }
    public static void m_1843058be8(C_1ebf745150 message)
    {
        C_86e622d440.instance.session.m_1843058be8(message);
    }
}
