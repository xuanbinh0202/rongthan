package com.Scripts.Cores;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;

public class C_ce1485b5d7 {

    public enum C_16e3c22541 {
        Success,
        ConnectionError,
        ProtocolError
    }

    public boolean isDone = false;
    public C_16e3c22541 result;
    public C_430dcd538a downloadHandler = new C_430dcd538a();

    public static C_ce1485b5d7 Get(String v_1da79f0fc9) {
        C_ce1485b5d7 r = new C_ce1485b5d7();
        r.request = new Net.HttpRequest(Net.HttpMethods.GET);
        r.request.setUrl(v_1da79f0fc9);
        return r;
    }

    private Net.HttpRequest request;

    public void m_531f96983f(String key, String v_b8fb2edb8b) {
        request.setHeader(key, v_b8fb2edb8b);
    }

    public void m_bf9e4a0194() {
        Gdx.net.sendHttpRequest(request, new Net.HttpResponseListener() {
            @Override
            public void handleHttpResponse(Net.HttpResponse v_0354235f3a) {
                downloadHandler.data = v_0354235f3a.getResult();
                result = C_16e3c22541.Success;
                isDone = true;
            }

            @Override
            public void failed(Throwable t) {
                result = C_16e3c22541.ConnectionError;
                isDone = true;
            }

            @Override
            public void cancelled() {
                result = C_16e3c22541.ProtocolError;
                isDone = true;
            }
        });
    }

    // ===== DownloadHandler fake =====
    public static class C_430dcd538a {
        public byte[] data;
    }
}
