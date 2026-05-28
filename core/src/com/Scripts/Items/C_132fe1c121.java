package com.Scripts.Items;

import com.Scripts.Commons.C_2851929e80;

public class C_132fe1c121 {
    public int param;

    public C_15e8cc47b9 template;

    public String m_c88da64248() {
        String name;
        if (template.id == 176) {
            name = template.name.replace("#", "<color=green>" + C_a7d679783a.instance.itemTemplates.Get(param).name + "</color>");
        } else {
            name = template.name.replace("#", "<color=green>" + C_2851929e80.m_bd1197958c(param) + "</color>");
        }

        if (name.contains("</color>%")) {
            name = name.replace("</color>%", "%</color>");
        }
        if (name.contains("+<color=green>")) {
            name = name.replace("+<color=green>", "<color=green>+");
        }


        return name;
    }
    
    public String m_022228cef0() {
    String name;

    if (template.id == 176) {
        name = template.name.replace(
                "#",
                "[GREEN]" + C_a7d679783a.instance.itemTemplates.get(param).name + "[]"
        );
    } else {
        name = template.name.replace(
                "#",
                "[GREEN]" + C_2851929e80.m_bd1197958c(param) + "[]"
        );
    }

    if (name.contains("[]%")) {
        name = name.replace("[]%", "%[]");
    }
    if (name.contains("+[GREEN]")) {
        name = name.replace("+[GREEN]", "[GREEN]+");
    }

    return name;
}


    public C_132fe1c121() {

    }

    public C_132fe1c121(int id, int param) {
        this.param = param;
        this.template = C_a7d679783a.instance.itemOptionTemplates.Get(id);
    }
}
