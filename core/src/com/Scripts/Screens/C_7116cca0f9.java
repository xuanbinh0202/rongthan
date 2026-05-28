package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_a7c56f31b9;
import com.badlogic.gdx.Input;

public class C_7116cca0f9 extends C_dba850d58b implements C_e925b2220a {
    public C_44fa36fcc2 txtUsername;

    public C_44fa36fcc2 txtPassword;

    public C_44fa36fcc2 txtEmail;

    public int w;

    public int h;

    public int x;

    public int y;

    private C_05bd58bbbc imgPopupRegister;

    private C_a99e28ac79 cmdRegister;

    private C_a99e28ac79 cmdCancel;

    public C_7116cca0f9(C_d52334bc0e screenManager) {
        super(screenManager);
        imgPopupRegister = C_19d3544ad4.m_641c80751b("MainImages/RegisterScreens/img_bgr_reg");
        int width = 400;
        txtEmail = new C_44fa36fcc2("MainImages/Logins/input_login");
        txtEmail.inputStyle = C_44fa36fcc2.STYLE_LOGIN;
        txtEmail.name = C_f59fe6739a.email;
        txtEmail.x = C_d52334bc0e.instance.w / 2 - txtEmail.w / 2;
        txtEmail.type = C_44fa36fcc2.TYPE_NORMAL;

        txtUsername = new C_44fa36fcc2("MainImages/Logins/input_login");
        txtUsername.inputStyle = C_44fa36fcc2.STYLE_LOGIN;
        txtUsername.name = C_f59fe6739a.username;
        txtUsername.x = txtEmail.x;
        txtUsername.type = C_44fa36fcc2.TYPE_USERNAME;

        txtPassword = new C_44fa36fcc2("MainImages/Logins/input_login");
        txtPassword.inputStyle = C_44fa36fcc2.STYLE_LOGIN;
        txtPassword.name = C_f59fe6739a.password;
        txtPassword.x = txtEmail.x;
        txtPassword.type = C_44fa36fcc2.TYPE_PASSWORD;

        cmdRegister = new C_a99e28ac79(C_f59fe6739a.register, this, 1, null);
        cmdRegister.image = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_login");
        cmdRegister.imageClick = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_login_click");
        cmdRegister.imageFocus = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_login_focus");
        cmdRegister.w = cmdRegister.image.m_07a912561e();
        cmdRegister.h = cmdRegister.image.m_831f5eb1fe();

        cmdCancel = new C_a99e28ac79("Hủy", this, 2, null);
        cmdCancel.image = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_register");
        cmdCancel.imageClick = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_register_click");
        cmdCancel.imageFocus = C_19d3544ad4.m_641c80751b("MainImages/Logins/btn_register_focus");
        cmdCancel.w = cmdCancel.image.m_07a912561e();
        cmdCancel.h = cmdCancel.image.m_831f5eb1fe();

        int v_325296786e = 50;
        cmdRegister.x = C_d52334bc0e.instance.w / 2 - cmdRegister.w - v_325296786e / 2;
        cmdCancel.x = C_d52334bc0e.instance.w / 2 + v_325296786e / 2;

        w = width + 120;
        h = 370;
        x = C_d52334bc0e.instance.w / 2 - w / 2;
        y = C_d52334bc0e.instance.h / 2 - h / 2 + 40;

        txtEmail.y = y + 35;
        txtUsername.y = txtEmail.y + txtEmail.h + 30;
        txtPassword.y = txtUsername.y + txtUsername.h + 30;

        cmdRegister.y = y + h - 10;
        cmdCancel.y = cmdRegister.y;

         /*cmdSelectServer = new Command("MainImages/Logins/btn_select_server", "MainImages/Logins/btn_select_server_focus", "MainImages/Logins/btn_select_server_click", "Chọn", this, 3, null);
         cmdSelectServer.w = 120;
         cmdSelectServer.x = imgNameServer.GetWidth() + 25;
         cmdSelectServer.y = 20;*/
    }

    public void Paint(C_a97feab23d g) {
        C_d52334bc0e.instance.m_2f3eee8b52(g);
        if (!C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            g.m_ce36af8041(C_d52334bc0e.instance.imgLogo, C_d52334bc0e.instance.w / 2, y - 30, C_e21e0cb3e3.BOTTOM_HCENTER);
            g.m_ce36af8041(imgPopupRegister, C_d52334bc0e.instance.w / 2, y - 30, C_e21e0cb3e3.TOP_CENTER);
            cmdRegister.Paint(g);
            cmdCancel.Paint(g);
            txtEmail.Paint(g);
            txtUsername.Paint(g);
            txtPassword.Paint(g);
        }
    }

    public void Update() {
        txtUsername.Update();
        txtPassword.Update();
        txtEmail.Update();
    }

    public void m_a0e0abbc0c() {
        txtUsername.isFocus = false;
        txtPassword.isFocus = false;
        txtEmail.isFocus = false;
        super.m_a0e0abbc0c();
        C_8a16424191.playSoundBgr();
    }

    public void PointerClicked(int x, int y) {
        if (cmdRegister.PointerClicked(x, y)) {
            return;
        }
        if (cmdCancel.PointerClicked(x, y)) {
            return;
        }
        txtUsername.PointerClicked(x, y);
        txtPassword.PointerClicked(x, y);
        txtEmail.PointerClicked(x, y);
    }

    public void PointerReleased(int x, int y) {
        if (cmdRegister.PointerReleased(x, y)) {
            return;
        }
        if (cmdCancel.PointerReleased(x, y)) {
            return;
        }
    }

    public void PointerMove(int x, int y) {
        if (cmdRegister.PointerMove(x, y)) {
            return;
        }
        if (cmdCancel.PointerMove(x, y)) {
            return;
        }
    }

    public void KeyPress(int v_aebae26c38) {
        if (v_aebae26c38 == Input.Keys.TAB && !C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            if (txtEmail.isFocus) {
                txtEmail.isFocus = false;
                txtUsername.isFocus = true;
                txtPassword.isFocus = false;
            } else if (txtUsername.isFocus) {
                txtEmail.isFocus = false;
                txtUsername.isFocus = false;
                txtPassword.isFocus = true;
            } else {
                txtEmail.isFocus = true;
                txtUsername.isFocus = false;
                txtPassword.isFocus = false;
            }
        }
        if (v_aebae26c38 == Input.Keys.ENTER && !C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            //DoLogin();
        }
        if (txtEmail.isFocus) {
            txtEmail.KeyPress(v_aebae26c38);
        } else if (txtUsername.isFocus) {
            txtUsername.KeyPress(v_aebae26c38);
        } else if (txtPassword.isFocus) {
            txtPassword.KeyPress(v_aebae26c38);
        }
    }

    public void m_be24e1749d(int actionId, Object p) {
        switch (actionId) {
            case 1:
                m_4ede2cc3b6();
                break;

            case 2:
                C_d52334bc0e.instance.loginScreen.m_a0e0abbc0c();
                break;
        }
    }

    public void m_4ede2cc3b6() {
        if (txtEmail.m_76c80bba0e().equals(C_2851929e80.Empty)) {
            C_19d3544ad4.m_92defbae6f(C_f59fe6739a.emailBlank);
            return;
        }
        if (txtUsername.m_76c80bba0e().equals(C_2851929e80.Empty)) {
            C_19d3544ad4.m_92defbae6f(C_f59fe6739a.userBlank);
            return;
        }
        if (txtPassword.m_76c80bba0e().equals(C_2851929e80.Empty)) {
            C_19d3544ad4.m_92defbae6f(C_f59fe6739a.passwordBlank);
            return;
        }
        C_86e622d440.instance.m_44c984e6ee();
        C_a7c56f31b9.instance.m_ed11e73624(txtEmail.m_76c80bba0e(), txtUsername.m_76c80bba0e(), txtPassword.m_76c80bba0e());
        C_19d3544ad4.startWaitDlg();
    }
}