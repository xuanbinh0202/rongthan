package com.Scripts.Models;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.Screens.C_8060f2da14;
import com.badlogic.gdx.Input;

public class C_5f32b80cc3 implements C_e925b2220a
{

    public boolean isShow;

    private int x;

    private int y;

    private int w;

    private int h;

    private int xScroll;

    private int yScroll;

    private int wScroll;

    private int hScroll;

    private int cmyTo;

    private int cmy;

    private int cmdy;

    private int cmvy;

    private int cmyLim;

    private static final int DRAG_THRESHOLD = 18;

    private boolean isPointerDownInScroll;
    private boolean isTouchDownInScroll;
    private int touchStartX;
    private int touchStartY;
    private int lastDragY;
    private int pointerX;
    private int pointerY;

    private boolean isPointerUp;


    private String[] says;

    private String title;

    private C_2f74640b42<C_a99e28ac79> commands;

    private int iconId;

    private C_a99e28ac79 cmdClose;

    private int star;

    private int star_use;

    private C_05bd58bbbc imgBgr;

    private C_05bd58bbbc imgStar;

    public static C_05bd58bbbc imgStarUse;


    public C_5f32b80cc3()
    {
        commands = new C_2f74640b42<>();
        cmdClose = new C_a99e28ac79("MainImages/Panels/TabInfos/btn_close", "MainImages/Panels/TabInfos/btn_close_focus", "MainImages/Panels/TabInfos/btn_close_click", this, 1, null);
        imgBgr = C_19d3544ad4.m_641c80751b("MainImages/Panels/TabInfos/img_tab_info_item");
        imgStar = C_19d3544ad4.m_641c80751b("MainImages/Panels/TabInfos/img_star");
        imgStarUse = C_19d3544ad4.m_641c80751b("MainImages/Panels/TabInfos/img_star_use");
        w = imgBgr.m_07a912561e();
        h = imgBgr.m_831f5eb1fe();
        x = (C_19d3544ad4.w - w) / 2;
        y = (C_19d3544ad4.h - h) / 2 - 30;
        cmdClose.x = x + w - cmdClose.w - 15;
        cmdClose.y = y + 15;
    }

    public void Paint(C_a97feab23d g)
    {
        if (!isShow)
        {
            return;
        }
        g.m_ce36af8041(imgBgr, x, y);
        cmdClose.Paint(g);
        int v_fd274048df = 0;
        if (iconId != -1)
        {
            v_fd274048df += 30;
            C_26cac87e5f.instance.m_e54fff262e(g, iconId, x + 40, y + 40, 0);
        }
        C_7cc051e905.text_big_green.m_c444e8768f(g, title, x + 40 + v_fd274048df, y + 20, 0);
        for (int i = 0; i < this.commands.Count(); i++)
        {
            commands.Get(i).Paint(g);
        }
        g.m_6b5041ff9a(xScroll, yScroll, wScroll, hScroll);
        g.m_f6cf0ddff8(0, -cmy);

        int v_238c01e340 = yScroll + 5 - C_7cc051e905.text_black.m_831f5eb1fe();

        if (this.star > 0)
        {
            int v_a3da440d8b = imgStarUse.m_07a912561e();
            for (int i = 0; i < this.star; i++)
            {
                if (i < this.star_use)
                {
                    g.m_ce36af8041(imgStarUse, xScroll + 20 + (v_a3da440d8b + 10) * i, v_238c01e340 + C_7cc051e905.text_black.m_831f5eb1fe());
                }
                else
                {
                    g.m_ce36af8041(imgStar, xScroll + 20 + (v_a3da440d8b + 10) * i, v_238c01e340 + C_7cc051e905.text_black.m_831f5eb1fe());
                }
            }
            v_238c01e340 += imgStarUse.m_831f5eb1fe() + 5;
        }
        for (int i = 0; i < says.length; i++)
        {
            C_7cc051e905 myFont = m_89c2aac4aa(says[i].substring(0, 2));
            String[] vs = myFont.m_4ac840b2ce(says[i].substring(2), wScroll - 20);
            for (String info : vs)
            {
                myFont.m_c444e8768f(g, info, xScroll + 20, v_238c01e340 += C_7cc051e905.text_white.m_831f5eb1fe(), 0);
            }
        }
        cmyLim = v_238c01e340 - (yScroll + 5 - C_7cc051e905.text_white.m_831f5eb1fe()) - hScroll + 5;
        if (cmyLim < 0)
        {
            cmyLim = 0;
        }
        g.m_6a84df0078();
        if (cmyLim > 0)
        {
            C_8060f2da14.m_d0d8717b3f(g, xScroll + wScroll + 5, yScroll + 20, 1, hScroll - 40, cmyLim + hScroll, hScroll, cmy);
        }
    }

    private C_7cc051e905 m_89c2aac4aa(String id)
    {
        C_7cc051e905 v_4dd4fa0e25 = C_7cc051e905.text_white;

        if (id.length() > 2)
        {
            id = id.substring(0, 2);
        }
        switch (id)
        {
            case "n0":
                v_4dd4fa0e25 = C_7cc051e905.text_white;
                break;
            case "n1":
                v_4dd4fa0e25 = C_7cc051e905.text_yellow;
                break;
            case "n2":
                v_4dd4fa0e25 = C_7cc051e905.text_black;
                break;
            case "n3":
                v_4dd4fa0e25 = C_7cc051e905.text_red;
                break;
            case "n4":
                v_4dd4fa0e25 = C_7cc051e905.text_grey;
                break;
            case "n5":
                v_4dd4fa0e25 = C_7cc051e905.text_brown;
                break;
            case "n6":
                v_4dd4fa0e25 = C_7cc051e905.text_blue;
                break;
            case "n7":
                v_4dd4fa0e25 = C_7cc051e905.text_green;
                break;
            case "m0":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_white;
                break;
            case "m1":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_yellow;
                break;
            case "m2":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_black;
                break;
            case "m3":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_red;
                break;
            case "m4":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_grey;
                break;
            case "m5":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_brown;
                break;
            case "m6":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_blue;
                break;
            case "m7":
                v_4dd4fa0e25 = C_7cc051e905.text_mini_green;
                break;
            case "b0":
                v_4dd4fa0e25 = C_7cc051e905.text_big_white;
                break;
            case "b1":
                v_4dd4fa0e25 = C_7cc051e905.text_big_yellow;
                break;
            case "b2":
                v_4dd4fa0e25 = C_7cc051e905.text_big_black;
                break;
            case "b3":
                v_4dd4fa0e25 = C_7cc051e905.text_big_red;
                break;
            case "b4":
                v_4dd4fa0e25 = C_7cc051e905.text_big_grey;
                break;
            case "b5":
                v_4dd4fa0e25 = C_7cc051e905.text_big_brown;
                break;
            case "b6":
                v_4dd4fa0e25 = C_7cc051e905.text_big_blue;
                break;
            case "b7":
                v_4dd4fa0e25 = C_7cc051e905.text_big_green;
                break;
        }

        return v_4dd4fa0e25;
    }


    public void Update()
    {
        if (isPointerDownInScroll)
        {
            int dy = pointerY - lastDragY;
            if (dy != 0)
            {
                cmyTo -= dy;
                lastDragY = pointerY;
            }
        }
        if (!isPointerDownInScroll)
        {
            if (cmyTo < 0)
            {
                cmyTo = 0;
            }
            if (cmyTo > cmyLim)
            {
                cmyTo = cmyLim;
            }
        }
        if (cmy < cmyTo)
        {
            int num = cmyTo - cmy >> 1;
            if (num < 1)
            {
                num = 1;
            }
            cmy += num;
        }
        else if (cmy > cmyTo)
        {
            int num = cmy - cmyTo >> 1;
            if (num < 1)
            {
                num = 1;
            }
            cmy -= num;
        }
    }

    public void m_41bb5cd557(String title, String info, int iconId, int star, int star_use, C_2f74640b42<C_a99e28ac79> commands)
    {
        this.title = title;
        this.iconId = iconId;
        this.star = star;
        this.star_use = star_use;
        this.commands.Clear();
        this.commands.AddRange(commands);
        for (int i = 0; i < this.commands.Count(); i++)
        {
            C_a99e28ac79 _cmd = this.commands.Get(i);
            _cmd.x = x + w - 15 - _cmd.w - (_cmd.w + 10) * i;
            _cmd.y = y + h - 15 - _cmd.h;
        }
        says = info.split("\\|");

        xScroll = x + 20;
        wScroll = w - 40;
        yScroll = y + 60;
        hScroll = h - 120;

        cmyLim = says.length * C_7cc051e905.text_white.m_831f5eb1fe() - hScroll + (this.star == 0 ? 0 : 30);
        if (cmyLim < 0)
        {
            cmyLim = 0;
        }
        cmy = (cmyTo = 0);

        isShow = true;
    }

    public void Close()
    {
        isShow = false;
    }

    public void PointerClicked(int x, int y)
    {
        if (x <= this.x || x >= this.x + w || y >= this.y + h || y <= this.y)
        {
            Close();
            return;
        }
        if (cmdClose.PointerClicked(x, y))
        {
            return;
        }
        for (C_a99e28ac79 command : commands)
        {
            if (command.PointerClicked(x, y))
            {
                return;
            }
        }
        pointerX = x;
        pointerY = y;

        isPointerDownInScroll = false;
        isTouchDownInScroll = (x >= xScroll && x <= xScroll + wScroll
                && y >= yScroll && y <= yScroll + hScroll);

        if (isTouchDownInScroll)
        {
            touchStartX = x;
            touchStartY = y;
            lastDragY = y;
        }
    }

    public void PointerReleased(int x, int y)
    {
        isPointerDownInScroll = false;
        isTouchDownInScroll = false;
        if (cmdClose.PointerReleased(x, y))
        {
            return;
        }
        for (C_a99e28ac79 command : commands)
        {
            if (command.PointerReleased(x, y))
            {
                return;
            }
        }
    }

    public void PointerMove(int x, int y)
    {
        pointerX = x;
        pointerY = y;

        if (isTouchDownInScroll && !isPointerDownInScroll)
        {
            if (Math.abs(x - touchStartX) > DRAG_THRESHOLD
                    || Math.abs(y - touchStartY) > DRAG_THRESHOLD)
            {
                isPointerDownInScroll = true;
                lastDragY = y;
                C_19d3544ad4.PointerClickX = -100000;
                C_19d3544ad4.PointerClickY = -100000;
                return;
            }
        }

        if (isPointerDownInScroll)
        {
            return;
        }

        if (cmdClose.PointerMove(x, y))
        {
            return;
        }
        for (C_a99e28ac79 command : commands)
        {
            if (command.PointerMove(x, y))
            {
                return;
            }
        }
    }

    public void KeyPress(int v_ebfb99b9be)
    {
        if (v_ebfb99b9be == Input.Keys.F1)
        {
            commands.Get(commands.Count() - 1).PerformAction();
        }
        else if (v_ebfb99b9be == Input.Keys.F2)
        {
            Close();
        }
    }

    public void m_bca2e38cd9(int a)
    {
        if (a == 0 || cmyLim == 0)
        {
            return;
        }
        cmyTo -= a * 20;
        if (cmyTo > cmyLim)
        {
            cmyTo = cmyLim;
        }
        if (cmyTo < 0)
        {
            cmyTo = 0;
        }
    }

    public void m_be24e1749d(int v_1122d648e8, Object p)
    {
        switch (v_1122d648e8)
        {
            case 1:
                Close();
                break;
        }
    }
}