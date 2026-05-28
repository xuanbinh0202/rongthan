package com.Scripts.IOs;

import com.Scripts.Cores.C_d5b16f76be;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class C_f4e34ae757 {

    public ByteArrayInputStream input;
    public DataInputStream dis;

    public C_f4e34ae757(byte[] data) {
        if(data == null)
            return;
        input = new ByteArrayInputStream(data);
        dis = new DataInputStream(input);
    }

    public C_f4e34ae757(InputStream input) {
        dis = new DataInputStream(input);
    }

    public void m_28983e12f5(int v_0d01a475ec) {
        dis.mark(v_0d01a475ec);
    }

    public void m_6a84df0078() throws IOException {
        dis.reset();
    }

    public boolean m_b6616d8b37() throws IOException {
        return dis.readBoolean();
    }

    public byte m_e28209e45c() throws IOException {
        return dis.readByte();
    }

    public int m_bbee93a744() throws IOException {
        return dis.readUnsignedByte();
    }

    public int m_6d90971102() throws IOException {
        return dis.readShort();
    }

    public int m_42bea26547() throws IOException {
        return dis.readUnsignedShort();
    }

    public int m_fb73652565() throws IOException {
        return dis.readInt();
    }

    public long m_181ad26332() throws IOException {
        return dis.readLong();
    }

    public float m_6d0896a358() throws IOException {
        return dis.readFloat();
    }

    public double m_f2c46f369c() throws IOException {
        return dis.readDouble();
    }

    public String m_c8aef3f062() throws IOException {
        return dis.readUTF();
    }

    public byte[] m_133fa2d014(int v_6d1394a58a) throws IOException {
        byte[] data = new byte[v_6d1394a58a];
        int v_e0b9f56ed2 = 0;
        while (v_e0b9f56ed2 < v_6d1394a58a) {
            int count = dis.read(data, v_e0b9f56ed2, v_6d1394a58a - v_e0b9f56ed2);
            if (count == -1) break;
            v_e0b9f56ed2 += count;
        }
        return data;
    }

    public int m_133fa2d014(byte[] data) throws IOException {
        return dis.read(data);
    }

    public void m_133fa2d014(byte[] data, int v_44e165f2a1, int v_6d1394a58a) throws IOException {
        int v_e0b9f56ed2 = 0;
        while (v_e0b9f56ed2 < v_6d1394a58a) {
            int count = dis.read(data, v_44e165f2a1 + v_e0b9f56ed2, v_6d1394a58a - v_e0b9f56ed2);
            if (count == -1)
                break;
            v_e0b9f56ed2 += count;
        }
    }

    public void m_9174603709(byte[] data) throws IOException {
        dis.readFully(data);
    }

    public int m_7d0aa6487d(int n) throws IOException {
        return dis.skipBytes(n);
    }

    public int m_648605a16a() throws IOException {
        return dis.available();
    }

    public void Close() {
        if (input != null) {
            C_d5b16f76be.safeClose(input);
        }
        if (dis != null) {
            C_d5b16f76be.safeClose(dis);
        }
    }
}
