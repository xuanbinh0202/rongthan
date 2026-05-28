package com.Scripts.Skills;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_cecca12669;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;

public class C_846732284d {
    public C_a4839aedbf template;

    public int level;

    public static C_05bd58bbbc imgCooldown;

    public boolean isPaintCanNotUse;

    public int upgrade;

    public int point;

    public int coolDownReduction;

    public int coolDownIntrinsic;

    public long timeCanUse;

    public C_cecca12669<Integer> paints = new C_cecca12669<Integer>();

    static {
        imgCooldown = C_19d3544ad4.m_641c80751b("imgCooldown.png");
    }

    public void Update() {
        long num = timeCanUse - C_2851929e80.m_2f44611abc();
        if (num > 0) {
            isPaintCanNotUse = true;
        } else {
            isPaintCanNotUse = false;
        }
    }

    public int m_f847f42b6e() {
        if (upgrade > 0) {
            return template.iconId[template.iconId.length - 1];
        }
        return template.iconId[0];
    }

    public int m_085fd7e198() {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.manaUse[1].length) {
                return template.manaUse[1][template.manaUse[1].length - 1];
            }
            return template.manaUse[1][index];
        }
        index = level - 1;
        if (index >= template.manaUse[0].length) {
            return template.manaUse[0][template.manaUse[0].length - 1];
        }
        return template.manaUse[0][index];
    }

    public String m_ec58aef3ed() {
        if (upgrade > 0 && template.name.Count() > 1) {
            return template.name.Get(1);
        }
        return template.name.Get(0);
    }

    public String m_37ea2ef000() {
        if (upgrade > 0 && template.description.Count() > 1) {
            return template.description.Get(1);
        }
        return template.description.Get(0);
    }

    public int m_085fd7e198(int level) {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.manaUse[1].length) {
                return template.manaUse[1][template.manaUse[1].length - 1];
            }
            return template.manaUse[1][index];
        }
        index = level - 1;
        if (index >= template.manaUse[0].length) {
            return template.manaUse[0][template.manaUse[0].length - 1];
        }
        return template.manaUse[0][index];
    }

    public long m_0ee4a33051() {
        long time = m_cf268e0abd();
        if (coolDownReduction > 0) {
            time -= time * coolDownReduction / 100;
        }
        if (coolDownIntrinsic > 0) {
            time -= time * coolDownIntrinsic / 100;
        }
        if (time < 100) {
            time = 100;
        }
        return time;
    }

    public long m_cf268e0abd() {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.coolDown[1].length) {
                return template.coolDown[1][template.coolDown[1].length - 1];
            }
            return template.coolDown[1][index];
        }
        index = level - 1;
        if (index >= template.coolDown[0].length) {
            return template.coolDown[0][template.coolDown[0].length - 1];
        }
        return template.coolDown[0][index];
    }

    public long m_cf268e0abd(int level) {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.coolDown[1].length) {
                return template.coolDown[1][template.coolDown[1].length - 1];
            }
            return template.coolDown[1][index];
        }
        index = level - 1;
        if (index >= template.coolDown[0].length) {
            return template.coolDown[0][template.coolDown[0].length - 1];
        }
        return template.coolDown[0][index];
    }

    public long m_0ee4a33051(int level) {
        long time = m_cf268e0abd(level);
        if (coolDownReduction > 0) {
            time -= time * coolDownReduction / 100;
        }
        return time;
    }

    public int m_2be89b0fa1() {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.dx[1].length) {
                return template.dx[1][template.dx[1].length - 1];
            }
            return template.dx[1][index];
        }
        index = level - 1;
        if (index >= template.dx[0].length) {
            return template.dx[0][template.dx[0].length - 1];
        }
        return template.dx[0][index];
    }

    public int m_9b5b100df2() {
        if (level < 0) {
            return 0;
        }
        int index;
        if (upgrade > 0) {
            index = upgrade - 1;
            if (index >= template.dy[1].length) {
                return template.dy[1][template.dy[1].length - 1];
            }
            return template.dy[1][index];
        }
        index = level - 1;
        if (index >= template.dy[0].length) {
            return template.dy[0][template.dy[0].length - 1];
        }
        return template.dy[0][index];
    }

    public C_61205e54ec m_a883921188() {
        if (paints.m_5ccad5de5a()) {
            return null;
        }
        int id = paints.m_b8937570f2();
        if (C_f1c5a455d1.instance.paints.ContainsKey(id)) {
            return C_f1c5a455d1.instance.paints.Get(id);
        }
        return null;
    }

}