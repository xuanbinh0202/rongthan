package com.Scripts.IOs;

import java.io.IOException;

public class C_1ebf745150 {

    public byte command;
    public C_f4e34ae757 reader;
    public C_8c3e57f12e writer;

    public C_1ebf745150(int command) {
        this.command = (byte) command;
        this.writer = new C_8c3e57f12e();
    }

    public C_1ebf745150(int command, byte[] data) {
        this.command = (byte) command;
        this.reader = new C_f4e34ae757(data);
    }

    public byte[] m_79da3fda32() {
        return writer.m_79da3fda32();
    }

    public C_8c3e57f12e writer() {
        return writer;
    }

    public C_f4e34ae757 reader() {
        return reader;
    }

    public int m_fb73652565() throws IOException {
        return reader().m_fb73652565();
    }

    public int m_6d90971102() throws IOException {
        return reader().m_6d90971102();
    }

    public byte m_e28209e45c() throws IOException {
        return reader().m_e28209e45c();
    }

    public long m_181ad26332() throws IOException {
        return reader().m_181ad26332();
    }

    public String m_c8aef3f062() throws IOException {
        return reader().m_c8aef3f062();
    }

    public boolean m_b6616d8b37() throws IOException {
        return reader().m_b6616d8b37();
    }

    public void cleanup() {

    }
}
