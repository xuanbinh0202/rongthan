package com.Scripts.Cores;

import com.Scripts.Commons.C_2851929e80;

public final class C_47cd57904f {

    private static final C_2f74640b42<C_47cd57904f> QUEUE = new C_2f74640b42<>();

    private Runnable action;
    private long periodMs;
    private int remainingRuns;
    private long nextRunTime;
    public Object data;

    private C_47cd57904f(Runnable action, long v_6dc5ac75b8, long periodMs, int v_8ce97c6fff) {
        this.action = action;
        this.periodMs = Math.max(0, periodMs);
        this.remainingRuns = v_8ce97c6fff;
        this.nextRunTime = C_2851929e80.m_2f44611abc() + Math.max(0, v_6dc5ac75b8);
    }

    public static C_47cd57904f once(Runnable action) {
        return add(new C_47cd57904f(action, 0, 0, 1));
    }

    public static C_47cd57904f once(Runnable action, long v_6dc5ac75b8) {
        return add(new C_47cd57904f(action, v_6dc5ac75b8, 0, 1));
    }

    public static C_47cd57904f repeat(Runnable action, long periodMs) {
        return add(new C_47cd57904f(action, 0, periodMs, -1));
    }

    public static C_47cd57904f repeat(Runnable action, long v_a33b18fcb9, long periodMs, int v_81f81e7fbe) {
        return add(new C_47cd57904f(action, v_a33b18fcb9, periodMs, v_81f81e7fbe));
    }

    private static C_47cd57904f add(C_47cd57904f qa) {
        QUEUE.add(qa);
        return qa;
    }

    public static void remove(C_47cd57904f qa) {
        QUEUE.remove(qa);
    }

    public static void clear() {
        QUEUE.clear();
    }

    public static void Update() {
        long v_22a86c5458 = C_2851929e80.m_2f44611abc();

        for (int i = QUEUE.size() - 1; i >= 0; i--) {
            C_47cd57904f qa = QUEUE.get(i);
            if (v_22a86c5458 < qa.nextRunTime)
                continue;
            try {
                if (qa.action != null) {
                    qa.action.run();
                }
            } catch (Throwable t) {
                t.printStackTrace();
            }
            if (qa.remainingRuns > 0) {
                qa.remainingRuns--;
            }
            if (qa.remainingRuns == 0) {
                QUEUE.remove(i);
                continue;
            }
            if (qa.periodMs > 0) {
                qa.nextRunTime = v_22a86c5458 + qa.periodMs;
            } else {
                QUEUE.remove(i);
            }
        }
    }
}

