package com.Scripts.Networks;

import com.Scripts.Cores.C_c1ab3d310e;
import com.Scripts.IOs.C_e4b8f6ee35;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.net.HttpRequestBuilder;

import java.util.ArrayDeque;
import java.util.HashSet;

public class C_cc522a27ed {

    public static final C_cc522a27ed instance = new C_cc522a27ed();

    private static class C_19481c3c65 {
        int type;
        String id;
        int size;
        boolean fallback;
        int retry;

        C_19481c3c65(int type, String id, int size, boolean fallback) {
            this.type = type;
            this.id = id;
            this.size = size;
            this.fallback = fallback;
            this.retry = 0;
        }

        String key() {
            return type + "|" + id;
        }
    }

    private final ArrayDeque<C_19481c3c65> pending = new ArrayDeque<>();
    private final HashSet<String> queued = new HashSet<>();
    private final HashSet<String> running = new HashSet<>();

    public String baseUrl = "https://huyenthoairongthan.com.vn/htrt";

    private static final int MAX_RUNNING = 4;
    private static final long DISPATCH_DELAY = 25L;
    private static final int MAX_RETRY = 2;

    private long lastDispatchTime;

    public synchronized int m_b6b6b97789() {
        return running.size();
    }

    public synchronized void request(int type, String id, int size, boolean fallback) {
        String key = type + "|" + id;

        if (C_e4b8f6ee35.m_faedfeda6c(type, id)) {
            C_173cd0f459.instance.onMapDownloaded(type, id, size);
            return;
        }
        if (queued.contains(key) || running.contains(key)) {
            return;
        }

        queued.add(key);
        pending.addLast(new C_19481c3c65(type, id, size, fallback));
    }

    public void update() {
        long v_b65d56af97 = System.currentTimeMillis();
        if (v_b65d56af97 - lastDispatchTime < DISPATCH_DELAY) {
            return;
        }

        while (true) {
            C_19481c3c65 item;

            synchronized (this) {
                if (running.size() >= MAX_RUNNING) {
                    break;
                }

                item = pending.pollFirst();
                if (item == null) {
                    break;
                }

                queued.remove(item.key());
                running.add(item.key());
            }

            send(item);
        }

        lastDispatchTime = v_b65d56af97;
    }

    private void send(C_19481c3c65 item) {
        HttpRequestBuilder v_c389552710 = new HttpRequestBuilder();
        Net.HttpRequest v_d5f6ae8ca2 = v_c389552710.newRequest()
                .method(Net.HttpMethods.GET)
                .url(buildUrl(item.type, item.id))
                .timeout(15000)
                .build();

        // BỎ Connection: close để tận dụng keep-alive
        v_d5f6ae8ca2.setHeader("User-Agent", "RTO-Client");
        v_d5f6ae8ca2.setHeader("Accept", "image/png,image/*;q=0.8,*/*;q=0.5");

        Gdx.net.sendHttpRequest(v_d5f6ae8ca2, new Net.HttpResponseListener() {
            @Override
            public void handleHttpResponse(Net.HttpResponse v_49652bd62e) {
                try {
                    int v_c7bf4f15d7 = v_49652bd62e.getStatus().getStatusCode();
                    String v_d1eda49406 = v_49652bd62e.getHeader("Content-Type");

                    if (v_c7bf4f15d7 != 200) {
                        fail(item);
                        return;
                    }

                    if (v_d1eda49406 != null && !v_d1eda49406.toLowerCase().contains("image")) {
                        fail(item);
                        return;
                    }

                    byte[] data = v_49652bd62e.getResult();
                    if (data == null || data.length == 0) {
                        fail(item);
                        return;
                    }

                    C_e4b8f6ee35.m_4a3f186e25(item.type, item.id, data);
                    C_173cd0f459.instance.onMapDownloaded(item.type, item.id, data.length);
                } catch (Exception ex) {
                    C_c1ab3d310e.m_0a0c2016d4(ex);
                    fail(item);
                } finally {
                    synchronized (C_cc522a27ed.this) {
                        running.remove(item.key());
                    }
                }
            }

            @Override
            public void failed(Throwable t) {
                if (t != null) {
                    C_c1ab3d310e.m_0a0c2016d4(new Exception(t));
                }

                synchronized (C_cc522a27ed.this) {
                    running.remove(item.key());
                }

                fail(item);
            }

            @Override
            public void cancelled() {
                synchronized (C_cc522a27ed.this) {
                    running.remove(item.key());
                }
            }
        });
    }

    private synchronized void requeue(C_19481c3c65 item) {
        queued.add(item.key());
        pending.addLast(item);
    }

    private void fail(C_19481c3c65 item) {
        if (item.retry < MAX_RETRY) {
            item.retry++;
            requeue(item);
            return;
        }

        C_173cd0f459.instance.onMapFailed(item.type, item.id, item.size);
    }

    private String buildUrl(int type, String id) {
        switch (type) {
            case 0:
                return baseUrl + "/maps/" + id + ".png";
            case 1:
                return baseUrl + "/maps/Backgrounds/" + id + ".png";
            case 2:
                return baseUrl + "/maps/BackgroundEffects/" + id + ".png";
            default:
                return baseUrl + "/maps/" + id + ".png";
        }
    }
}