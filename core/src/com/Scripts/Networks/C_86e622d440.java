package com.Scripts.Networks;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Cores.C_ce1485b5d7;
import com.Scripts.Dialogs.C_9ea9b939e7;
import com.Scripts.Displays.C_7b29a43588;
import com.Scripts.IOs.C_f4e34ae757;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.Scripts.Screens.C_d52334bc0e;
import com.Scripts.Screens.C_330b4f9dad;
import com.Scripts.Screens.C_0e7f3bc64d;

import java.io.IOException;

public class C_86e622d440 {
    public static C_86e622d440 instance;
    public static String VERSION = "0.9.5";
    public static String LINKWEB = "https://huyenthoairongthan.com.vn";
    public static String baseIP = "s1.huyenthoairongthan.com.vn";
    public static int LOGIN_VERSION = 1;

    public static final int UPDATE_START = 0;
    public static final int UPDATE_LOAD_RMS_COMPLETED = 1;
    public static final int UPDATE_SERVER_COMPLETED = 2;
    public static final int UPDATE_ALL_COMPLETED = 3;

    public C_d52334bc0e screenManager;

    public C_b83c948979 session;
    public C_a540a610b4 controller;
    public C_2f74640b42<C_9dc619471b> servers;
    public C_ce1485b5d7 request;
    public int indexServer;
    public long timeGetData;
    public int statusUpdate;
    public long timeConnect;
    public boolean isConnecting;
    public boolean isLocal;
    public boolean[] isUpdateCompleted;
    public String keyClient = "ACiWQrROnq5BewjnCpBvCTcYVxT7P1jWCpBvCTcYVxT7P1jW";

    public C_86e622d440(C_d52334bc0e screenManager) {
        this.screenManager = screenManager;
        request = C_ce1485b5d7.Get("http://huyenthoairongthan.com.vn/api/get-server");
        request.m_531f96983f("X-Secret-Key", keyClient);
        request.m_bf9e4a0194();
        servers = new C_2f74640b42<>("servers");
        statusUpdate = UPDATE_START;
        timeGetData = C_2851929e80.m_2f44611abc();
//        isLocal = true;
        if (isLocal) {
            C_9dc619471b v_a9a8d5d18b = new C_9dc619471b();
            v_a9a8d5d18b.name = "1 sao";
            if (com.badlogic.gdx.Gdx.app.getType() == com.badlogic.gdx.Application.ApplicationType.Android) {
                v_a9a8d5d18b.ip = "10.0.2.2";
            } else {
                v_a9a8d5d18b.ip = "127.0.0.1";
            }
            v_a9a8d5d18b.port = 1707;
            servers.Add(v_a9a8d5d18b);
            statusUpdate = UPDATE_SERVER_COMPLETED;
            indexServer = 0;
        }
        isUpdateCompleted = new boolean[12];
        controller = new C_a540a610b4(screenManager);
        session = new C_b83c948979(controller);
    }

    public void Update() {
        C_173cd0f459.instance.update();
        C_cc522a27ed.instance.update();
        if (isConnecting) {
            long v_2b70820fca = C_2851929e80.m_2f44611abc();
            if (v_2b70820fca - timeConnect > 5000) {
                isConnecting = false;
                if (screenManager.currentScreen instanceof C_330b4f9dad) {
                    if (!session.m_24016c492c()) {
                        String text = "Không thể kết nối đến máy chủ " + servers.Get(indexServer).name
                                + "\nVui lòng thử lại sau hoặc chọn máy chủ khác";
                        C_7b29a43588.instance.m_92defbae6f(text);
                    }
                } else if (screenManager.currentScreen instanceof C_0e7f3bc64d) {
                    C_9ea9b939e7.m_3d629a3fde();
                    if (screenManager.serverListScreen == null) {
                        screenManager.serverListScreen = new C_330b4f9dad(screenManager);
                    }
                    screenManager.serverListScreen.m_a0e0abbc0c();
                }
            }
        }
        if (statusUpdate == UPDATE_ALL_COMPLETED) {
            return;
        }
        if (statusUpdate == UPDATE_SERVER_COMPLETED) {
            statusUpdate = UPDATE_ALL_COMPLETED;
            if (indexServer != -1) {
                m_44c984e6ee();
            } else {
                if (screenManager.serverListScreen == null) {
                    screenManager.serverListScreen = new C_330b4f9dad(screenManager);
                }
                screenManager.serverListScreen.m_a0e0abbc0c();
            }
            return;
        }
        if (statusUpdate == UPDATE_LOAD_RMS_COMPLETED) {
            long v_2b70820fca = C_2851929e80.m_2f44611abc();
            if (v_2b70820fca - timeGetData < 10000) {
                if (request != null && request.isDone) {
                    try {
                        if (request.result == C_ce1485b5d7.C_16e3c22541.Success) {
                            servers.Clear();
                            byte[] bytes = request.downloadHandler.data;
                            C_f4e34ae757 reader = new C_f4e34ae757(bytes);
                            int size = reader.m_e28209e45c();
                            for (int i = 0; i < size; i++) {
                                C_9dc619471b v_a9a8d5d18b = new C_9dc619471b();
                                v_a9a8d5d18b.name = reader.m_c8aef3f062();
                                v_a9a8d5d18b.ip = reader.m_c8aef3f062();
                                v_a9a8d5d18b.port = reader.m_6d90971102();
                                servers.Add(v_a9a8d5d18b);
                            }
                        }
                    } catch (IOException ex) {
                        servers.Clear();
                        C_9dc619471b v_a9a8d5d18b = new C_9dc619471b();
                        v_a9a8d5d18b.name = "1 sao";
                        v_a9a8d5d18b.ip = baseIP;
                        v_a9a8d5d18b.port = 1707;
                        servers.Add(v_a9a8d5d18b);
                    } finally {
                        request = null;
                        statusUpdate = UPDATE_SERVER_COMPLETED;
                    }
                }
            } else {
                statusUpdate = UPDATE_SERVER_COMPLETED;
            }
        }
    }

    public void Init() {
        if (isLocal) {
            return;
        }
        try {
            indexServer = C_e4b8f6ee35.m_242dfece3e("index_server");
        } finally {
            statusUpdate = UPDATE_LOAD_RMS_COMPLETED;
        }
    }

    public void m_44c984e6ee() {
        if (indexServer < 0) {
            indexServer = 0;
        } else if (indexServer >= servers.Count()) {
            indexServer = servers.Count() - 1;
        }
        if (!session.m_24016c492c()) {
            timeConnect = C_2851929e80.m_2f44611abc();
            isConnecting = true;
            C_9ea9b939e7.m_9e9ddb7e71();
            C_9dc619471b v_b8d21427c9 = servers.Get(indexServer);
            session.m_44c984e6ee(v_b8d21427c9.ip, v_b8d21427c9.port);
        }
    }

    public boolean m_e9da3efe0b() {
        for (int i = 0; i < isUpdateCompleted.length; i++) {
            if (!isUpdateCompleted[i]) {
                return false;
            }
        }
        return true;
    }
}