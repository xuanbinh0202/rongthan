package com.Scripts.Displays;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Networks.C_a7c56f31b9;

public class C_7b29a43588 implements C_e925b2220a {
    public static C_7b29a43588 instance = new C_7b29a43588();

    public C_05ceb68c60 dialog;

    public C_7b29a43588() {
        dialog = new C_05ceb68c60();
    }

    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1:
                C_9ea9b939e7.m_3d629a3fde();
                dialog.Close();
                break;

            case 2:
                C_9ea9b939e7.m_3d629a3fde();
                dialog.Close();
                C_a7c56f31b9.instance.m_938b5423ed(9, (int) p);
                break;
        }
    }

    public void m_b0b504788a(String info, String v_19ce8c184a, String no) {
        dialog.m_f27374bb26(info, new C_a99e28ac79(v_19ce8c184a, this, 2, 0), null, new C_a99e28ac79(no, this, 2, 1));
    }

    public void m_b0b504788a(String info, C_a99e28ac79 v_19ce8c184a, C_a99e28ac79 no) {
        dialog.m_f27374bb26(info, v_19ce8c184a, null, no);
    }

    public void m_92defbae6f(String info) {
        dialog.m_f27374bb26(info, null, new C_a99e28ac79(C_f59fe6739a.OK, this, 1), null);
    }

    public void m_92defbae6f(String info, C_a99e28ac79 command) {
        dialog.m_f27374bb26(info, null, command, null);
    }


}