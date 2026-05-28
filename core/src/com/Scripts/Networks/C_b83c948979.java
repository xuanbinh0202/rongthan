package com.Scripts.Networks;

import com.Scripts.Commons.C_2851929e80;
import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.GraphicCustoms.C_26cac87e5f;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.IOs.C_e4b8f6ee35;

import java.io.IOException;
import com.badlogic.gdx.utils.Base64Coder;

public class C_b83c948979 {

    public boolean isConnected;
    public boolean isConnecting;
    public boolean isGetKeyComplete;
    public long timeConnect;
    public C_1c8b031994 socket;
    public C_f25245f70f messageHandler;
    public C_72c1d7be87 collector;
    public C_9bb0bf28ce sender;
    public Thread initThread;
    public Thread collectorThread;
    public Thread senderThread;
    public byte[] key;
    private int curR;
    private int curW;
    private String host;
    private int port;
    public C_2f74640b42<Integer> iconRequest = new C_2f74640b42<>();
    public C_2f74640b42<C_1ebf745150> recieveMsg = new C_2f74640b42<>();
    public C_2f74640b42<C_1ebf745150> recieveMsgIcon = new C_2f74640b42<>();
    public C_2f74640b42<C_1ebf745150> pendingMessages = new C_2f74640b42<>();


    public C_b83c948979(C_f25245f70f v_65d583a25a){
        this.messageHandler = v_65d583a25a;
        this.timeConnect = C_2851929e80.m_2f44611abc();
    }

    public boolean m_24016c492c() {
        return isConnected && socket != null && socket.socket != null && socket.socket.isConnected();
    }

    public void m_bae7a19125(C_1ebf745150 v_7803e62f68) throws IOException {
        int v_5323bd53a4 = v_7803e62f68.m_e28209e45c();
        byte[] key = new byte[v_5323bd53a4];
        for (int i = 0; i < v_5323bd53a4; i++) {
            key[i] = v_7803e62f68.m_e28209e45c();
        }
        for (int i = 0; i < key.length - 1; i++) {
            key[i + 1] ^= key[i];
        }
        this.key = key;
        this.isGetKeyComplete = true;
    }

    public byte m_73199bd645(final byte b) {
        byte v_c8ee88b59f = (byte) ((this.key[this.curR++] & 0xFF) ^ (b & 0xFF));
        if (this.curR >= this.key.length) {
            this.curR %= this.key.length;
        }
        return v_c8ee88b59f;
    }

    public byte m_f3cea7006b(byte b) {
        byte v_c8ee88b59f = (byte) ((this.key[this.curW++] & 0xFF) ^ (b & 0xFF));
        if (this.curW >= this.key.length) {
            this.curW %= this.key.length;
        }
        return v_c8ee88b59f;
    }

    public void Update() {
        if (m_24016c492c()) {
            while (!recieveMsg.isEmpty()) {
                if (C_a540a610b4.isStopReadMessage)
                    break;
                C_1ebf745150 v_7803e62f68 = recieveMsg.RemoveAt(0);
                if (v_7803e62f68 == null)
                    break;
                messageHandler.m_7d8bf38127(v_7803e62f68);
            }
        }
    }

    public void Close() {
        m_6f0313ef90();
    }

    public void m_6f0313ef90() {
        key = null;
        curR = 0;
        curW = 0;
        try {
            isConnected = false;
            isConnecting = false;
            recieveMsgIcon.clear();
            recieveMsg.clear();
            pendingMessages.clear();
            if (socket != null) {
                socket.Close();
                socket = null;
            }
            if (collector != null) {
                collector.Close();
                collector = null;
            }
            if (sender != null) {
                sender.Close();
                sender = null;
            }
            if (initThread != null) {
                initThread.interrupt();
                initThread = null;
            }
            if (collectorThread != null) {
                collectorThread.interrupt();
                collectorThread = null;
            }
            if (senderThread != null) {
                senderThread.interrupt();
                senderThread = null;
            }
        } catch (Exception ex) {
            C_c1ab3d310e.m_0a0c2016d4(ex);
        }
    }

    public void m_44c984e6ee(String host, int port)
    {
        if (!isConnected && !isConnecting)
        {
            isConnecting = true;
            timeConnect = C_2851929e80.m_2f44611abc();
            this.host = host;
            this.port = port;
            isGetKeyComplete = false;
            socket = null;
            initThread = new Thread(this::m_46410758ab);
            initThread.start();
        }
    }

    private void m_46410758ab()
    {
        try
        {
            socket = new C_1c8b031994();
            socket.m_44c984e6ee(host, port);
            isConnecting = false;
            isConnected = true;
            collector = new C_72c1d7be87(this);
            collectorThread = new Thread(collector);
            collectorThread.start();

            sender = new C_9bb0bf28ce(this);
            senderThread = new Thread(sender);
            senderThread.start();

            sender.m_4ef34de1b4(new C_1ebf745150(C_54767b3f5c.CONNECT_SERVER));

            while (!pendingMessages.isEmpty()) {
                C_1ebf745150 m = pendingMessages.RemoveAt(0);
                if (m != null) {
                    sender.addMessage(m);
                }
            }
            while (m_24016c492c()){
                while (recieveMsgIcon.Count() > 0)
                    messageHandler.m_7d8bf38127(recieveMsgIcon.RemoveAt(0));
                while (iconRequest.Count() > 0) {
                    int id = iconRequest.Get(0);
                    byte[] array = null;

                    try {
                        array = C_e4b8f6ee35.m_79b17d4e1c("iconbin_" + C_26cac87e5f.instance.versionImage + "_" + id);
                    } catch (Exception e) {
                        C_c1ab3d310e.m_0a0c2016d4(e);
                    }

                    if (array != null && array.length > 0) {
                        if (C_26cac87e5f.instance.datas.ContainsKey(id)) {
                            C_26cac87e5f.instance.datas.Remove(id);
                        }
                        C_26cac87e5f.instance.datas.Add(id, array);
                    } else {
                        C_a7c56f31b9.instance.m_3d70c3322e(id);
                    }

                    iconRequest.RemoveAt(0);
                }
               C_d5b16f76be.sleep(5);
            }
        }
        catch (Exception ex)
        {
            m_6f0313ef90();
            //Debug.Log(ex);
        }
    }


    public synchronized void m_1843058be8(C_1ebf745150 message) {
        if (message == null) {
            return;
        }
        if (sender != null && m_24016c492c()) {
            sender.addMessage(message);
        } else {
            pendingMessages.Add(message);
        }
    }
}
