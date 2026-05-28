package com.Scripts.Networks;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.net.Socket;
import com.badlogic.gdx.net.SocketHints;

import java.io.InputStream;
import java.io.OutputStream;

public class C_1c8b031994 {

    public Socket socket;

    public void m_44c984e6ee(String host, int port) {
        SocketHints sc = new SocketHints();
        sc.connectTimeout = 30000;
        sc.keepAlive = true;
        socket = Gdx.net.newClientSocket(Net.Protocol.TCP, host, port, sc);
    }

    public OutputStream m_b1c0fe39e4() {
        return socket.getOutputStream();
    }

    public InputStream m_04b295ce0c() {
        return socket.getInputStream();
    }

    public void Close() {
        if (this.socket != null) {
            this.socket.dispose();
            this.socket = null;
        }
    }
}
