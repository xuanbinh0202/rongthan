package com.Scripts.Cores;

import java.util.Random;

public class C_a57a8ca950 {

    private final Random random;

    public C_a57a8ca950() {
        random = new Random();
    }

    public C_a57a8ca950(long v_76b7ffa223) {
        random = new Random(v_76b7ffa223);
    }

    public int m_b8937570f2() {
        return random.nextInt(Integer.MAX_VALUE);
    }

    public int m_b8937570f2(int max) {
        if (max <= 0) return 0;
        return random.nextInt(max);
    }

    public int m_b8937570f2(int min, int max) {
        if (max <= min) return min;
        return min + random.nextInt(max - min);
    }

    public double m_b654ed737c() {
        return random.nextDouble();
    }

    public boolean m_5e16c1bb15() {
        return random.nextBoolean();
    }

    public float m_9b32417d2d() {
        return random.nextFloat();
    }

    public void m_ea3a6dd974(long v_76b7ffa223) {
        random.setSeed(v_76b7ffa223);
    }
}

