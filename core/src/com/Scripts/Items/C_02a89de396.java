package com.Scripts.Items;

import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Screens.C_8060f2da14;
import com.badlogic.gdx.graphics.Color;

import java.io.IOException;

public class C_02a89de396 extends C_a99e28ac79 {
    public static int TYPE_GANG = 0;

    public static int TYPE_BOI = 1;

    public static int TYPE_GIAY = 2;

    public static int TYPE_NHAN = 3;

    public static int TYPE_QUAN = 4;

    public static int TYPE_DAY_CHUYEN = 5;

    public static int TYPE_AO = 6;

    public static int TYPE_RADAR = 7;

    public static int TYPE_AVATAR = 8;

    public static int TYPE_BONG_TAI = 9;

    public static int TYPE_THU_CUOI = 10;

    public static int TYPE_CLAN = 11;

    public static int TYPE_CHUA_MO_1 = 12;

    public static int TYPE_CHUA_MO_2 = 13;

    public static int TYPE_THUC_AN = 14;

    public static int TYPE_YEN = 15;

    public static int TYPE_DIAMOND = 16;

    public C_0d3a5508fa template;
    public C_2f74640b42<C_132fe1c121> options = new C_2f74640b42<>();
    public int quantity;
    public boolean isLock;
    public int indexUI;
    public int id;
    public int typePrice;
    public int price;
    public String expiryInfo;
    public String sellerName;
    public int status;
    public String strFrom;
    public String strExpiry;
    public String strInfo;

    public C_02a89de396() {
        w = 55;
        h = 55;
    }

    public C_02a89de396(C_1ebf745150 message) throws IOException {
        w = 55;
        h = 55;
        this.template = C_a7d679783a.instance.itemTemplates.Get(message.m_6d90971102());
        this.quantity = message.m_fb73652565();
        this.isLock = message.m_b6616d8b37();
        int v_51b2eb45d4 = message.m_e28209e45c();
        for (int j = 0; j < v_51b2eb45d4; j++) {
            C_132fe1c121 v_826da4fdcf = new C_132fe1c121();
            v_826da4fdcf.template = C_a7d679783a.instance.itemOptionTemplates.Get(message.m_6d90971102());
            v_826da4fdcf.param = message.m_fb73652565();
            this.options.Add(v_826da4fdcf);
        }
    }

    public C_02a89de396(int id, C_1ebf745150 message) throws IOException {
        w = 55;
        h = 55;
        this.template = C_a7d679783a.instance.itemTemplates.Get(id);
        this.quantity = message.m_fb73652565();
        this.isLock = message.m_b6616d8b37();
        int v_51b2eb45d4 = message.m_e28209e45c();
        for (int j = 0; j < v_51b2eb45d4; j++) {
            C_132fe1c121 v_826da4fdcf = new C_132fe1c121();
            v_826da4fdcf.template = C_a7d679783a.instance.itemOptionTemplates.Get(message.m_6d90971102());
            v_826da4fdcf.param = message.m_fb73652565();
            this.options.Add(v_826da4fdcf);
        }
    }

    public void Paint(C_a97feab23d g, int x, int y, int w, int h) {
        int upgrade = m_2333ca3f35();
        if (upgrade > 0) {
            m_427599bc93(g, x + 2, y + 2, upgrade);
        }
        C_26cac87e5f.instance.m_e54fff262e(g, template.iconId, x + w / 2, y + h / 2, 0, 3);
        if (upgrade > 0) {
            m_1a172e6110(g, x, y, upgrade);
        }
        if (quantity > 1) {
            C_7cc051e905.text_mini_yellow.m_c444e8768f(g, C_2851929e80.m_61731449d4(quantity), x + w - 5, y + 30, 1, C_7cc051e905.text_mini_grey);
        }
    }

    public void Paint(C_a97feab23d g, int x, int y, int w, int h, int upgrade) {
        if (upgrade > 0) {
            m_427599bc93(g, x + 2, y + 2, upgrade);
        }
        C_26cac87e5f.instance.m_e54fff262e(g, template.iconId, x + w / 2, y + h / 2, 0, 3);
        if (upgrade > 0) {
            m_1a172e6110(g, x, y, upgrade);
        }
        if (quantity > 1) {
            C_7cc051e905.text_mini_yellow.m_c444e8768f(g, C_2851929e80.m_61731449d4(quantity), x + w - 5, y + 30, 1, C_7cc051e905.text_mini_grey);
        }
    }

    public static void m_427599bc93(C_a97feab23d g, int x, int y, int upgrade) {
        int index = 0;
        if (upgrade == 19) {
            index = 8;
        } else if (upgrade == 18) {
            index = 7;
        } else if (upgrade == 17) {
            index = 6;
        } else if (upgrade == 16) {
            index = 5;
        } else if (upgrade >= 14) {
            index = 4;
        } else if (upgrade >= 12) {
            index = 3;
        } else if (upgrade >= 8) {
            index = 2;
        } else if (upgrade >= 4) {
            index = 1;
        }
        C_26cac87e5f.instance.m_e54fff262e(g, fronts[index][indexFront], x, y, 0, C_e21e0cb3e3.TOP_LEFT);
    }

    private static int[][] fronts =
            {
                    {1622, 1623, 1624, 1625, 1626, 1627, 1628, 1629},
                    {1630, 1631, 1632, 1633, 1634, 1635, 1636, 1637},
                    {1638, 1639, 1640, 1641, 1642, 1643, 1644, 1645},
                    {1646, 1647, 1648, 1649, 1650, 1651, 1652, 1653},
                    {1654, 1655, 1656, 1657, 1658, 1659, 1660, 1661},
                    {1662, 1663, 1664, 1665, 1666, 1667, 1668, 1669},
                    {1670, 1671, 1672, 1673, 1674, 1675, 1676, 1677},
                    {1678, 1679, 1680, 1681, 1682, 1683, 1684, 1685},
                    {1686, 1687, 1688, 1689, 1690, 1691, 1692, 1693}
            };

    private static int[][] behinds =
            {
                    {1516, 1517, 1518, 1519, 1520, 1521, 1522, 1523},
                    {1524, 1525, 1526, 1527, 1528, 1529, 1530, 1531},
                    {1532, 1533, 1534, 1535, 1536, 1537, 1538, 1539},
                    {1540, 1541, 1542, 1543, 1544, 1545, 1546, 1547},
                    {1548, 1549, 1550, 1551, 1552, 1553, 1554, 1555},
                    {1556, 1557, 1558, 1559, 1560, 1561, 1562, 1563},
                    {1564, 1565, 1566, 1567, 1568, 1569, 1570, 1571},
                    {1572, 1573, 1574, 1575, 1576, 1577, 1578, 1579},
                    {1580, 1581, 1582, 1583, 1584, 1585, 1586, 1587}
            };


    public static void m_1a172e6110(C_a97feab23d g, int x, int y, int upgrade) {
        int index = 0;
        if (upgrade == 19) {
            index = 8;
        } else if (upgrade == 18) {
            index = 7;
        } else if (upgrade == 17) {
            index = 6;
        } else if (upgrade == 16) {
            index = 5;
        } else if (upgrade >= 14) {
            index = 4;
        } else if (upgrade >= 12) {
            index = 3;
        } else if (upgrade >= 8) {
            index = 2;
        } else if (upgrade >= 4) {
            index = 1;
        }
        C_26cac87e5f.instance.m_e54fff262e(g, behinds[index][indexBehind], x, y, 0, C_e21e0cb3e3.TOP_LEFT);
    }

    public static int indexBehind;
    public static int indexFront;
    public static long tTimeUpdate;

    public static void Update() {
        long v_bfb1f319fb = C_2851929e80.m_2f44611abc();
        if (v_bfb1f319fb - tTimeUpdate > 50) {
            tTimeUpdate = v_bfb1f319fb;
            if (indexBehind < 7) {
                indexBehind++;
            } else {
                indexBehind = 0;
            }
            if (indexFront < 7) {
                indexFront++;
            } else {
                indexFront = 0;
            }
        }
    }

    public void m_cb991ba06e(C_a97feab23d g) {
        int v_769cbb097b = 0;
        if (isClick) {
            v_769cbb097b += 10;
            g.m_ce36af8041(C_8060f2da14.imgItemShopClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemShop : C_8060f2da14.imgItemShopFocus, x, y);
        }
        //g.DrawImage(Panel.imgBgrItem, x + xBonus + 15, y + 15);
        int upgrade = m_2333ca3f35();
        if (upgrade == 0) {
            g.m_d217a1c998(Color.BLACK, 0.5f);
            g.m_6391a24dcf(x + 15 + v_769cbb097b, y + 15, 54, 54, 8);
        }
        Paint(g, x + 15 + v_769cbb097b, y + 15, C_8060f2da14.imgBgrItem.m_07a912561e(), C_8060f2da14.imgBgrItem.m_831f5eb1fe(), upgrade);
        int dis = 5;
        String v_cb49954c8c = " Xu";
        if (typePrice == 1) {
            v_cb49954c8c = " Kim cương";
//        } else if (typePrice == 2) {
//            namePrice = " Xu khóa";
//        } else if (typePrice == 3) {
//            namePrice = " Ruby";
        } else if (typePrice > 3) {
            v_cb49954c8c = " Điểm";
        }
        String str = C_2851929e80.Empty;
        if (upgrade > 0) {
            str = " [+" + upgrade + "]";
        }
        String name = template.name + str;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick || myFont.m_07a912561e(name) > w - C_8060f2da14.imgBgrItem.m_07a912561e() - v_769cbb097b - 30) {
            myFont = C_7cc051e905.text_mini_white;
        }
        int v_452ee88214 = myFont.m_831f5eb1fe();
        int v_dd5deadee0 = y + (h - v_452ee88214 * 2 - dis) / 2;
        myFont.m_c444e8768f(g, name, x + v_769cbb097b + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_dd5deadee0, 0);
        myFont.m_c444e8768f(g, "Giá: " + C_2851929e80.m_ee619707e2(price) + v_cb49954c8c, x + v_769cbb097b + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_dd5deadee0 + v_452ee88214 + dis, 0);
    }

    public void m_752f2249cb(C_a97feab23d g) {
        int v_769cbb097b = 0;
        if (isClick) {
            v_769cbb097b += 10;
            g.m_ce36af8041(C_8060f2da14.imgItemTradeClick, x, y);
        } else {
            g.m_ce36af8041(!isFocus ? C_8060f2da14.imgItemTrade : C_8060f2da14.imgItemTradeFocus, x, y);
        }
        int upgrade = m_2333ca3f35();
        if (upgrade == 0) {
            g.m_d217a1c998(Color.BLACK, 0.5f);
            g.m_6391a24dcf(x + 15 + v_769cbb097b, y + 15, 54, 54, 8);
        }
        Paint(g, x + 15 + v_769cbb097b, y + 15, C_8060f2da14.imgBgrItem.m_07a912561e(), C_8060f2da14.imgBgrItem.m_831f5eb1fe(), upgrade);
        int dis = 5;
        String str = C_2851929e80.Empty;
        if (upgrade > 0) {
            str = " [+" + upgrade + "]";
        }
        String name = template.name + str;
        C_7cc051e905 myFont = C_7cc051e905.text_white;
        if (isClick || myFont.m_07a912561e(name) > w - C_8060f2da14.imgBgrItem.m_07a912561e() - v_769cbb097b - 30) {
            myFont = C_7cc051e905.text_mini_white;
        }
        int v_452ee88214 = myFont.m_831f5eb1fe();
        int v_dd5deadee0 = y + (h - v_452ee88214 * 2 - dis) / 2;
        myFont.m_c444e8768f(g, name, x + v_769cbb097b + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_dd5deadee0, 0);
        String v_0bdc869084 = template.description;
        if (quantity > 1) {
            v_0bdc869084 = "Số lượng: " + C_2851929e80.m_bd1197958c(quantity);
        } else if (options.Count() > 0) {
            v_0bdc869084 = options.Get(0).m_022228cef0();
        }
        myFont.m_c444e8768f(g, v_0bdc869084, x + v_769cbb097b + 30 + C_8060f2da14.imgBgrItem.m_07a912561e(), v_dd5deadee0 + v_452ee88214 + dis, 0);
    }

    public C_02a89de396 m_8c9765c718() {
        C_02a89de396 item = new C_02a89de396();
        item.template = this.template;
        item.quantity = this.quantity;
        item.indexUI = this.indexUI;
        item.typePrice = this.typePrice;
        item.price = this.price;
        for (C_132fe1c121 op : this.options) {
            C_132fe1c121 v_606f900d11 = new C_132fe1c121();
            v_606f900d11.template = op.template;
            v_606f900d11.param = op.param;
            item.options.Add(v_606f900d11);
        }
        return item;
    }

    public C_02a89de396 m_dafd2c8afb() {
        C_02a89de396 item = new C_02a89de396();
        item.template = this.template;
        item.quantity = this.quantity;
        int upgrade = m_2333ca3f35();
        if (upgrade == 0) {
            this.options.Add(new C_132fe1c121(19, 0));
        }
        for (C_132fe1c121 op : this.options) {
            C_132fe1c121 v_606f900d11 = new C_132fe1c121();
            v_606f900d11.template = op.template;
            v_606f900d11.param = op.param;
            if (v_606f900d11.template.id == 19) {
                v_606f900d11.param += 1;
            }
            if (v_606f900d11.template.type == 0) {
                int v_951198b940 = 10;
                if (v_606f900d11.template.id == 0 || v_606f900d11.template.id == 3 || v_606f900d11.template.id == 4) {
                    if (upgrade >= 14) {
                        v_951198b940 = 15;
                    } else if (upgrade >= 12) {
                        v_951198b940 = 12;
                    } else if (upgrade >= 8) {
                        v_951198b940 = 10;
                    } else if (upgrade >= 4) {
                        v_951198b940 = 7;
                    }
                }
                int min = v_606f900d11.param * v_951198b940 / 100;
                if (min < 1) {
                    min = 1;
                }
                v_606f900d11.param += min;
            }
            if (v_606f900d11.template.type == 2) {
                v_606f900d11.param += 10;
            }
            item.options.Add(v_606f900d11);
        }

        return item;
    }

    public int m_2333ca3f35() {
        for (C_132fe1c121 op : this.options) {
            int id = op.template.id;
            if (id == 33 || id == 34 || id == 35 || id == 78 || id == 110) {
                return 19;
            }
            if (id == 19) {
                return op.param;
            }
        }
        return 0;
    }

    public int m_1df0f1adac(int v_666620c395) {
        for (C_132fe1c121 op : options) {
            if (op.template.id == v_666620c395) {
                return op.param;
            }
        }
        return 0;
    }

    public boolean m_6ba726714a() {
        for (C_132fe1c121 op : options) {
            int id = op.template.id;
            if (id == 33 || id == 34 || id == 35 || id == 78 || id == 110) {
                return true;
            }
        }
        return false;
    }
}