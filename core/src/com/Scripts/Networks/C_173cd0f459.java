package com.Scripts.Networks;

import com.Scripts.IOs.C_e4b8f6ee35;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class C_173cd0f459 {

    public static final int TYPE_MAP = 0;
    public static final int TYPE_BACKGROUND = 1;
    public static final int TYPE_EFFECT = 2;

    public static final C_173cd0f459 instance = new C_173cd0f459();

    public static class C_a4b99e756a {
        public int type;
        public String id;
        public int size;

        public C_a4b99e756a(int type, String id, int size) {
            this.type = type;
            this.id = id;
            this.size = size;
        }

        public String key() {
            return type + "|" + id;
        }
    }

    private final ArrayDeque<C_a4b99e756a> pending = new ArrayDeque<>();
    private final HashSet<String> completed = new HashSet<>();
    private final HashSet<String> requested = new HashSet<>();
    private final java.util.HashMap<String, Integer> failedCounts = new java.util.HashMap<>();
    private static final int MAX_FAIL_PER_ITEM = 5;

    public boolean manifestRequested;
    public boolean manifestReceived;
    public boolean running;
    public boolean done;

    public int assetVersion;
    public int totalCount;
    public int completedCount;

    public long totalBytes;
    public long downloadedBytes;

    public String title = "Đang kiểm tra dữ liệu...";


    private long lastSendTime;

    public boolean m_5a5974c5ce() {
        return manifestRequested && !done;
    }

    public int m_87365a3025() {
        if (totalBytes <= 0) {
            return done ? 100 : 0;
        }
        return (int) Math.min(100L, (downloadedBytes * 100L) / Math.max(1L, totalBytes));
    }


    public void requestManifestIfNeeded() {
        if (manifestRequested) {
            return;
        }

        manifestRequested = true;
        manifestReceived = false;
        running = true;
        done = false;

        totalCount = 0;
        completedCount = 0;
        totalBytes = 0;
        downloadedBytes = 0;

        pending.clear();
        completed.clear();
        requested.clear();
        failedCounts.clear();

        title = "Đang kiểm tra dữ liệu...";

        C_a7c56f31b9.instance.m_d308daf90d();
    }

    public void onManifest(int assetVersion,
                           List<C_a4b99e756a> v_0d0a322e96,
                           List<C_a4b99e756a> v_5a6c0db8e9,
                           List<C_a4b99e756a> v_b479310fce) {
        this.assetVersion = assetVersion;
        C_e4b8f6ee35.m_ce4ce3bde7("asset_cache_target_version", assetVersion);
        this.manifestReceived = true;
        this.running = true;
        this.done = false;
        this.title = "Đang tải dữ liệu, lần khởi động đầu tiên sẽ mất nhiều thời gian";

        pending.clear();
        completed.clear();
        requested.clear();
        failedCounts.clear();

        totalCount = 0;
        completedCount = 0;
        totalBytes = 0;
        downloadedBytes = 0;


        addItems(v_0d0a322e96);
        addItems(v_5a6c0db8e9);
        addItems(v_b479310fce);

        if (totalCount == 0 || completedCount >= totalCount) {
            finish();
        }
    }

    private void addItems(List<C_a4b99e756a> items) {
        for (C_a4b99e756a item : items) {
            addAsset(item.type, item.id, item.size);
        }
    }

    private void addAsset(int type, String id, int size) {
        String key = buildKey(type, id);

        totalCount++;
        totalBytes += Math.max(size, 0);

        if (C_e4b8f6ee35.m_faedfeda6c(type, id)) {
            if (completed.add(key)) {
                completedCount++;
                downloadedBytes += Math.max(size, 0);
            }
            return;
        }

        pending.add(new C_a4b99e756a(type, id, size));
    }

    public void update() {
        if (!running || done) {
            return;
        }

        if (C_86e622d440.instance == null
                || C_86e622d440.instance.session == null
                || !C_86e622d440.instance.session.m_24016c492c()) {
            return;
        }

        if (manifestReceived && completedCount >= totalCount) {
            finish();
            return;
        }

        long v_8421ff5535 = System.currentTimeMillis();
        if (v_8421ff5535 - lastSendTime < 25) {
            return;
        }
        if (C_cc522a27ed.instance.m_b6b6b97789() >= 4) {
            return;
        }

        C_a4b99e756a item = pending.poll();
        if (item == null) {
            if (manifestReceived && requested.isEmpty()) {
                finish();
            }
            return;
        }

        String key = item.key();
        if (completed.contains(key) || requested.contains(key)) {
            return;
        }

        requested.add(key);
        lastSendTime = v_8421ff5535;

        C_cc522a27ed.instance.request(item.type, item.id, item.size, false);
    }

    public void onMapDownloaded(int type, String id, int size) {
        String key = buildKey(type, id);
        requested.remove(key);

        if (completed.add(key)) {
            completedCount++;
            downloadedBytes += Math.max(size, 0);
            if (downloadedBytes > totalBytes) {
                downloadedBytes = totalBytes;
            }
        }

        if (manifestReceived && completedCount >= totalCount) {
            finish();
        }
    }
    public void onMapFailed(int type, String id, int size) {
        String key = buildKey(type, id);
        requested.remove(key);

        @SuppressWarnings("NewApi") int v_7436310603 = failedCounts.getOrDefault(key, 0) + 1;
        failedCounts.put(key, v_7436310603);

        if (v_7436310603 <= MAX_FAIL_PER_ITEM) {
            pending.addLast(new C_a4b99e756a(type, id, size));
            return;
        }

        totalCount--;
        totalBytes -= Math.max(size, 0);

        if (totalCount < 0) totalCount = 0;
        if (totalBytes < 0) totalBytes = 0;
        if (downloadedBytes > totalBytes) downloadedBytes = totalBytes;

        if (manifestReceived && completedCount >= totalCount) {
            finish();
        }
    }

    private String buildKey(int type, String id) {
        return type + "|" + id;
    }

    private void finish() {
        running = false;
        done = true;
        manifestReceived = true;
        title = "Dữ liệu đã sẵn sàng";
        C_e4b8f6ee35.m_ce4ce3bde7("asset_cache_target_version", assetVersion);
        C_e4b8f6ee35.m_ce4ce3bde7("asset_cache_version", assetVersion);
    }

    private String m_9c03a9872f(long v_5a9a7d2697) {
        return String.format(Locale.US, "%.3f", v_5a9a7d2697 / 1048576f);
    }
}