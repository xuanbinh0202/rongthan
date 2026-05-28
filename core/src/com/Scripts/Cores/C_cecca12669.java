package com.Scripts.Cores;

import com.badlogic.gdx.math.RandomXS128;

import java.util.Map;
import java.util.TreeMap;

public class C_cecca12669<T> {
    private final TreeMap<Double, T> map = new TreeMap<>();
    private final RandomXS128 rand = new RandomXS128();
    private double total = 0;

    public C_cecca12669() { }

    public void Add(double v_483bfd6655, T result) {
        if (v_483bfd6655 <= 0) return;

        total += v_483bfd6655;
        map.put(total, result);
    }

    public void m_a0a6cf10ce(T result) {
        double v_483bfd6655 = 100 - total;
        if (v_483bfd6655 <= 0) return;

        total += v_483bfd6655;
        map.put(total, result);
    }

    public boolean m_5ccad5de5a() {
        return map.isEmpty();
    }

    public T m_b8937570f2() {
        if (map.isEmpty()) return null;
        double v_ed998cd377 = rand.nextDouble() * total;
        Map.Entry<Double, T> entry = map.higherEntry(v_ed998cd377);
        return entry != null ? entry.getValue() : null;
    }
}

