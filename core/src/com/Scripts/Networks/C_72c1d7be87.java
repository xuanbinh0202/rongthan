package com.Scripts.Networks;


import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.IOs.C_f4e34ae757;

import java.io.IOException;

public class C_72c1d7be87 implements Runnable {

    final C_b83c948979 session;
    final C_f4e34ae757 reader;

    public C_72c1d7be87(C_b83c948979 session) {
        this.session = session;
        this.reader = new C_f4e34ae757(session.socket.m_04b295ce0c());
    }

    @Override
    public void run() {
        try {
            while (session.m_24016c492c()) {
                C_1ebf745150 message = m_a9d6170639();
                if (message.command == -128) {
                    session.m_bae7a19125(message);
                } else if (message.command == C_54767b3f5c.UPDATE_DATA || message.command == -22) {
                    session.recieveMsgIcon.Add(message);
                } else {
                    session.recieveMsg.Add(message);
                }
            }
        } catch (IOException e) {
            if (session.m_24016c492c()) {
                C_c1ab3d310e.m_0a0c2016d4(e);
            }
        }
        if (session.m_24016c492c()) {
            session.m_6f0313ef90();
        }
    }

    private C_1ebf745150 m_a9d6170639() throws IOException {
        byte command = reader.m_e28209e45c();
        if (session.isGetKeyComplete) {
            command = session.m_73199bd645(command);
        }
        int length;
        if (command == -127
                || command == C_54767b3f5c.REQUEST_ICON
                || command == -125
                || command == C_54767b3f5c.ASSET_MANIFEST) {
            int a = session.m_73199bd645(reader.m_e28209e45c()) + 128;
            int b = session.m_73199bd645(reader.m_e28209e45c()) + 128;
            int c = session.m_73199bd645(reader.m_e28209e45c()) + 128;
            length = (c * 256 + b) * 256 + a;
            byte[] data = reader.m_133fa2d014(length);
            if (session.isGetKeyComplete) {
                for (int i = 0; i < data.length; i++) {
                    data[i] = session.m_73199bd645(data[i]);
                }
            }
            return new C_1ebf745150(command, data);
        }
        byte a = reader.m_e28209e45c();
        byte b = reader.m_e28209e45c();
        if (session.isGetKeyComplete) {
            length = ((session.m_73199bd645(a) & 255) << 8) | (session.m_73199bd645(b) & 255);
        } else {
            length = (a & 65280) | (b & 255);
        }
        byte[] data = reader.m_133fa2d014(length);
        if (session.isGetKeyComplete) {
            for (int i = 0; i < data.length; i++) {
                data[i] = session.m_73199bd645(data[i]);
            }
        }
        return new C_1ebf745150(command, data);
    }

    public void Close() {
        reader.Close();
    }


}
