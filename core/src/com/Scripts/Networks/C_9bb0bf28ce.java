package com.Scripts.Networks;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.Cores.C_2f74640b42;
import com.Scripts.Cores.C_d5b16f76be;
import com.Scripts.IOs.C_1ebf745150;
import com.Scripts.IOs.C_8c3e57f12e;
import java.io.IOException;

public class C_9bb0bf28ce implements Runnable {

    final C_b83c948979 session;
    final C_8c3e57f12e writer;
    final C_2f74640b42<C_1ebf745150> listMsg;

    public C_9bb0bf28ce(C_b83c948979 session) {
        this.session = session;
        this.writer = new C_8c3e57f12e(session.socket.m_b1c0fe39e4());
        this.listMsg = new C_2f74640b42<>();
    }

    @Override
    public void run() {
        while (session != null && session.m_24016c492c()) {
            try {
                if (session.isGetKeyComplete) {
                    while (!listMsg.isEmpty()) {
                        C_1ebf745150 m = listMsg.RemoveAt(0);
                        if (m != null)
                            m_4ef34de1b4(m);
                    }
                }
                C_d5b16f76be.sleep(5);
            } catch (IOException e) {
                C_c1ab3d310e.m_0a0c2016d4(e);
            }
        }
    }

    public void addMessage(C_1ebf745150 message) {
        listMsg.Add(message);
    }

    public synchronized void m_4ef34de1b4(C_1ebf745150 m) throws IOException {
        byte[] data = m.m_79da3fda32();
        if (session.isGetKeyComplete) {
            writer.m_cd6c81cd6c(session.m_f3cea7006b(m.command));
        } else {
            writer.m_cd6c81cd6c(m.command);
        }
        if (data != null) {
            int v_6abd5b585a = data.length;
            if (session.isGetKeyComplete) {
                writer.m_cd6c81cd6c(session.m_f3cea7006b((byte) (v_6abd5b585a >> 8)));
                writer.m_cd6c81cd6c(session.m_f3cea7006b((byte) (v_6abd5b585a & 0xFF)));
            } else {
                writer.m_9349723376(v_6abd5b585a);
            }
            if (session.isGetKeyComplete) {
                for (int i = 0; i < data.length; i++) {
                    writer.m_cd6c81cd6c(session.m_f3cea7006b(data[i]));
                }
            }
        } else {
            if (session.isGetKeyComplete) {
                writer.m_cd6c81cd6c(session.m_f3cea7006b((byte) 0));
                writer.m_cd6c81cd6c(session.m_f3cea7006b((byte) 0));
            } else {
                writer.m_9349723376(0);
            }
        }
        writer.m_4356ae06d7();
    }

    public void Close() {
        listMsg.clear();
        writer.Close();
    }
}
