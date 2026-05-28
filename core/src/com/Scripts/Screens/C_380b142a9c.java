package com.Scripts.Screens;

import com.Scripts.Actions.C_e925b2220a;
import com.Scripts.Commands.C_a99e28ac79;
import com.Scripts.Commons.C_f59fe6739a;
import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.Games.C_19d3544ad4;
import com.Scripts.GraphicCustoms.C_05bd58bbbc;
import com.Scripts.GraphicCustoms.C_7cc051e905;
import com.Scripts.GraphicCustoms.C_a97feab23d;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.InputCustoms.C_44fa36fcc2;
import com.Scripts.C_fa37b48a16;
import com.Scripts.Models.C_8a16424191;
import com.Scripts.Models.C_e21e0cb3e3;
import com.Scripts.Networks.C_86e622d440;
import com.Scripts.Networks.C_a7c56f31b9;
import com.badlogic.gdx.Input;
import com.Scripts.Networks.C_173cd0f459;

public class C_380b142a9c extends C_dba850d58b implements C_e925b2220a {
    public C_44fa36fcc2 tfUser;

    public C_44fa36fcc2 tfPass;

    public C_a99e28ac79 cmdLogin;

    public C_a99e28ac79 cmdRegister;

    public C_a99e28ac79 cmdSelectServer;

    public C_05bd58bbbc imgPopupLogin;

    public C_a99e28ac79 cmdClearData;

    public int w;

    public int h;

    public int x;

    public int y;

    public C_05bd58bbbc imgNameServer;

    public C_380b142a9c(C_d52334bc0e screenManager) {
        super(screenManager);
        imgPopupLogin = C_19d3544ad4.m_641c80751b("MainImages/Logins/popup_login");
        imgNameServer = C_19d3544ad4.m_641c80751b("MainImages/Logins/img_name_server");

        cmdClearData = new C_a99e28ac79("MainImages/Logins/btn_clear_data", "MainImages/Logins/btn_clear_data_focus", "MainImages/Logins/btn_clear_data_click", "Xóa dữ liệu", this, 7, null);
        cmdClearData.x = screenManager.w - cmdClearData.w - 10;
        cmdClearData.y = screenManager.h - cmdClearData.h - 10;

        int width = 400;
        tfUser = new C_44fa36fcc2("MainImages/Logins/input_login");
        tfUser.inputStyle = C_44fa36fcc2.STYLE_LOGIN;
        tfUser.name = C_f59fe6739a.username;
        tfUser.x = screenManager.w / 2 - tfUser.w / 2;
        tfUser.type = C_44fa36fcc2.TYPE_USERNAME;

        tfPass = new C_44fa36fcc2("MainImages/Logins/input_login");
        tfPass.inputStyle = C_44fa36fcc2.STYLE_LOGIN;
        tfPass.name = C_f59fe6739a.password;
        tfPass.x = screenManager.w / 2 - tfPass.w / 2;

        tfPass.type = C_44fa36fcc2.TYPE_PASSWORD;

        cmdLogin = new C_a99e28ac79("MainImages/Logins/btn_login", "MainImages/Logins/btn_login_focus", "MainImages/Logins/btn_login_click", C_f59fe6739a.login, this, 1, null);
        cmdLogin.x = screenManager.w / 2 - cmdLogin.w - 10;

        cmdRegister = new C_a99e28ac79("MainImages/Logins/btn_login", "MainImages/Logins/btn_login_focus", "MainImages/Logins/btn_login_click", C_f59fe6739a.register, this, 2, null);
        cmdRegister.x = screenManager.w / 2 + 10;

        w = width + 120;
        h = 250;
        x = screenManager.w / 2 - w / 2;
        y = screenManager.h / 2 - h / 2 + 40;

        tfUser.y = y + 35;
        tfPass.y = tfUser.y + tfPass.h + 30;

        cmdLogin.y = y + h + 25;
        cmdRegister.y = cmdLogin.y;

        cmdSelectServer = new C_a99e28ac79("MainImages/Logins/btn_select_server", "MainImages/Logins/btn_select_server_focus", "MainImages/Logins/btn_select_server_click", this, 3, null);
        cmdSelectServer.w = 120;
        cmdSelectServer.x = imgNameServer.m_07a912561e() + 25;
        cmdSelectServer.y = 20;
        String username = C_e4b8f6ee35.m_d2b54f2933("username");
        if (username != null) {
            tfUser.m_b252ee0485(username);
        }
        String password = C_e4b8f6ee35.m_d2b54f2933("password");
        if (password != null) {
            tfPass.m_b252ee0485(password);
        }
    }


    public void Paint(C_a97feab23d g) {
        screenManager.m_2f3eee8b52(g);

        if (C_173cd0f459.instance.m_5a5974c5ce()) {
            screenManager.m_e72efd4889(g);
            return;
        }

        if (!C_86e622d440.instance.m_e9da3efe0b()) {
            screenManager.m_3883f4f4a7(g);
            return;
        }

        if (!C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            g.m_ce36af8041(screenManager.imgLogo, screenManager.w / 2, y - 30, C_e21e0cb3e3.BOTTOM_HCENTER);

            g.m_ce36af8041(imgPopupLogin, screenManager.w / 2, y - 30, C_e21e0cb3e3.TOP_CENTER);
            cmdLogin.Paint(g);
            cmdRegister.Paint(g);

            tfUser.Paint(g);
            tfPass.Paint(g);

            g.m_ce36af8041(imgNameServer, 20, cmdSelectServer.y, 0);
            cmdSelectServer.Paint(g);
            cmdClearData.Paint(g);

            C_7cc051e905.text_blue.m_c444e8768f(
                    g,
                    "Máy chủ: " + C_86e622d440.instance.servers.Get(C_86e622d440.instance.indexServer).name,
                    40,
                    cmdSelectServer.y + 16,
                    0
            );
        }
    }

    @Override
    public void m_a0e0abbc0c() {
        tfUser.isFocus = false;
        tfPass.isFocus = false;
        super.m_a0e0abbc0c();
        C_8a16424191.playSoundBgr();
    }
    private boolean m_5a5974c5ce() {
        return !C_86e622d440.instance.m_e9da3efe0b() || C_173cd0f459.instance.m_5a5974c5ce();
    }

    @Override
    public void Update() {
        tfUser.Update();
        tfPass.Update();
        if (screenManager.gameScreen.isAutoLogin && !C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow && !m_5a5974c5ce() && C_19d3544ad4.gameTick % 200 == 0) {
            m_7090860a52();
        }
    }

    @Override
    public void PointerClicked(int x, int y) {
        if (m_5a5974c5ce()) {
            return;
        }
        if (cmdLogin != null) {
            cmdLogin.PointerClicked(x, y);
        }
        if (cmdRegister != null) {
            cmdRegister.PointerClicked(x, y);
        }
        if (tfUser != null) {
            tfUser.PointerClicked(x, y);
        }
        if (tfPass != null) {
            tfPass.PointerClicked(x, y);
        }
        if (cmdSelectServer != null) {
            cmdSelectServer.PointerClicked(x, y);
        }
        if (cmdClearData.PointerClicked(x, y)) {
            return;
        }
    }

    public void PointerReleased(int x, int y) {
        if (m_5a5974c5ce()) {
            return;
        }
        if (cmdLogin != null) {
            cmdLogin.PointerReleased(x, y);
        }
        if (cmdRegister != null) {
            cmdRegister.PointerReleased(x, y);
        }
        if (cmdSelectServer != null) {
            cmdSelectServer.PointerReleased(x, y);
        }
        if (cmdClearData.PointerReleased(x, y)) {
            return;
        }
    }

    @Override
    public void PointerMove(int x, int y) {
        if (m_5a5974c5ce()) {
            return;
        }
        if (cmdLogin != null) {
            cmdLogin.PointerMove(x, y);
        }
        if (cmdRegister != null) {
            cmdRegister.PointerMove(x, y);
        }
        if (cmdSelectServer != null) {
            cmdSelectServer.PointerMove(x, y);
        }
        if (cmdClearData.PointerMove(x, y)) {
            return;
        }
    }

    @Override
    public void KeyPress(int v_db7a89f317) {
        if (m_5a5974c5ce()) {
            return;
        }
        if (v_db7a89f317 == Input.Keys.TAB && !C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            if (tfUser.isFocus) {
                tfUser.isFocus = false;
                tfPass.isFocus = true;
            } else {
                tfUser.isFocus = true;
                tfPass.isFocus = false;
            }
        }
        if (v_db7a89f317 == Input.Keys.ENTER && !C_7b29a43588.instance.dialog.isShow && !C_19d3544ad4.menu.isShow) {
            m_7090860a52();
        }
        if (tfUser.isFocus) {
            tfUser.KeyPress(v_db7a89f317);
        } else if (tfPass.isFocus) {
            tfPass.KeyPress(v_db7a89f317);
        }
    }

    public void m_be24e1749d(int v_9c0048c8f9, Object p) {
        switch (v_9c0048c8f9) {
            case 1:
                m_7090860a52();
                break;
            case 2: {
                C_a99e28ac79 v_317dd08b2f = new C_a99e28ac79("Có", this, 5);
                C_a99e28ac79 no = new C_a99e28ac79("Không", this, 6);
                C_7b29a43588.instance.m_b0b504788a("Bạn có muốn đăng ký tài khoản tại đây không?\nChọn không để đi đến website đăng ký", v_317dd08b2f, no);
                break;
            }

            case 3:
                m_0ed3c8eed7();
                break;
            case 4:
                break;
            case 5:
                C_7b29a43588.instance.dialog.Close();
                if (screenManager.registerScreen == null) {
                    screenManager.registerScreen = new C_7116cca0f9(screenManager);
                }
                screenManager.registerScreen.m_a0e0abbc0c();
                break;
            case 6:
                C_7b29a43588.instance.dialog.Close();
                C_d5b16f76be.m_f3801ffae6("https://huyenthoairongthan.com.vn/");
                break;
            case 7: {
                C_a99e28ac79 v_317dd08b2f = new C_a99e28ac79("Có", this, 8);
                C_a99e28ac79 no = new C_a99e28ac79("Không", this, 9);
                C_7b29a43588.instance.m_b0b504788a("Bạn có muốn xóa dữ liệu tạm thời của trò chơi không?", v_317dd08b2f, no);
                break;
            }
            case 8: {
                C_e4b8f6ee35.m_e24e2678fc();
                C_7b29a43588.instance.m_92defbae6f("Vui lòng khởi động lại trò chơi", new C_a99e28ac79("OK", this, 10));
                break;
            }
            case 9: {
                C_7b29a43588.instance.dialog.Close();
                break;
            }
            case 10: {
                C_fa37b48a16.main.Exit();
                break;
            }

            default:
                break;
        }
    }

    public void m_0ed3c8eed7() {
        if (screenManager.serverListScreen == null) {
            screenManager.serverListScreen = new C_330b4f9dad(C_d52334bc0e.instance);
        }
        screenManager.serverListScreen.m_a0e0abbc0c();
    }

    public void m_7090860a52() {
        if (tfUser.m_76c80bba0e().equals(C_2851929e80.Empty)) {
            C_19d3544ad4.m_92defbae6f(C_f59fe6739a.userBlank);
            return;
        }
        if (tfPass.m_76c80bba0e().equals(C_2851929e80.Empty)) {
            C_19d3544ad4.m_92defbae6f(C_f59fe6739a.passwordBlank);
            return;
        }
        C_86e622d440.instance.m_44c984e6ee();
        C_a7c56f31b9.m_1eed410f6d(tfUser.m_76c80bba0e(), tfPass.m_76c80bba0e());
        C_19d3544ad4.startWaitDlg();
        C_e4b8f6ee35.m_e763c694e2("username", tfUser.m_76c80bba0e());
        C_e4b8f6ee35.m_e763c694e2("password", tfPass.m_76c80bba0e());
    }
}