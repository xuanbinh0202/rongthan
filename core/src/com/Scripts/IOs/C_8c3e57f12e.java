package com.Scripts.IOs;

import com.Scripts.Cores.C_d5b16f76be;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class C_8c3e57f12e {

    public ByteArrayOutputStream output;
    public DataOutputStream dos;

    public C_8c3e57f12e() {
        this.output = new ByteArrayOutputStream();
        this.dos = new DataOutputStream(output);
    }

    public C_8c3e57f12e(OutputStream os) {
        this.dos = new DataOutputStream(os);
    }

    public void m_3a746f13c3(boolean v_2ae6ed5aa7) throws IOException {
        dos.writeBoolean(v_2ae6ed5aa7);
    }

    public void m_cd6c81cd6c(int v_2ae6ed5aa7) throws IOException {
        dos.writeByte(v_2ae6ed5aa7);
    }

    public void m_9349723376(int v_2ae6ed5aa7) throws IOException {
        dos.writeShort(v_2ae6ed5aa7);
    }

    public void m_2d31059fbc(int v_2ae6ed5aa7) throws IOException {
        dos.writeInt(v_2ae6ed5aa7);
    }

    public void m_e8ba6820e9(long v_2ae6ed5aa7) throws IOException {
        dos.writeLong(v_2ae6ed5aa7);
    }

    public void m_92b2da8ca5(float v_2ae6ed5aa7) throws IOException {
        dos.writeFloat(v_2ae6ed5aa7);
    }

    public void m_e0a287ae9d(double v_2ae6ed5aa7) throws IOException {
        dos.writeDouble(v_2ae6ed5aa7);
    }

    public void m_c30ed01d39(String v_2ae6ed5aa7) throws IOException {
        dos.writeUTF(v_2ae6ed5aa7);
    }

    public void m_e4f464ce4f(byte[] v_2ae6ed5aa7) throws IOException {
        dos.write(v_2ae6ed5aa7);
    }

    public byte[] m_79da3fda32() {
        return output.toByteArray();
    }

    public void Close() {
        if (output != null) {
            C_d5b16f76be.safeClose(output);
        }
        if (dos != null) {
            C_d5b16f76be.safeClose(dos);
        }
    }

    public void m_4356ae06d7() throws IOException {
        dos.flush();
    }
}
