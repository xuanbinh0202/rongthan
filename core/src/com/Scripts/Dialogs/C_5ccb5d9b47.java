package com.Scripts.Dialogs;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_24715ca426;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.GraphicCustoms.C_a97feab23d;

public abstract class C_5ccb5d9b47 implements C_e925b2220a
{
    public boolean isShow;

    public C_2f74640b42<C_24715ca426> commands;

    public int indexSelect;

    public int x;

    public int y;

    public int w;

    public int h;

    public int xPopup;

    public int yPopup;

    public int wPopup;

    public int hPopup;

    public String title;

    public String[] subTitle;

    public int iconId;

    public int cmxTo;

    public int cmx;

    public int cmxLim;

    public int cmyTo;

    public int cmy;

    public int cmyLim;

    public int xScroll;

    public int yScroll;

    public int wScroll;

    public int hScroll;

    public boolean isPointerDownInScroll;

    public int xPointerDown;

    public int yPointerDown;

    public int pointerX;

    public int pointerY;


    public C_5ccb5d9b47()
    {
    }

    public abstract void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands);

    public abstract void m_4ac98cbd3d(C_2f74640b42<C_24715ca426> commands, String title, int iconId);

    public abstract void Update();

    public abstract void Paint(C_a97feab23d g);

    public abstract void KeyPress(int v_c30c064b61);

    public abstract void PointerClicked(int x, int y);

    public abstract void PointerReleased(int x, int y);

    public abstract void PointerMove(int x, int y);

    public void m_be24e1749d(int actionId, Object p)
    {
        if (actionId == 1) {
            Close();
        }
    }

    public abstract void Close();
}