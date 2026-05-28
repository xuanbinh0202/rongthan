package com.Scripts.Cores;

import java.util.LinkedHashMap;
import java.util.Map;

public class C_0a98f7f7c1<K, V> extends LinkedHashMap<K, V> {

    private String name;

    public C_0a98f7f7c1() {
        super();
        name = "";
    }

    public C_0a98f7f7c1(String name) {
        super();
        this.name = name;
    }

    public boolean ContainsKey(K key) {
        return containsKey(key);
    }

    public void Add(K key, V value) {
        this.put(key, value);
    }

    public int Count() {
        return this.size();
    }

    public boolean Remove(K key) {
        return this.remove(key) != null;
    }

    public void Clear() {
        this.clear();
    }

    public boolean TryGetValue(K key, C_30d6f49bbd<V> v_d1eac389b0) {
        if (containsKey(key)) {
            v_d1eac389b0.value = get(key);
            return true;
        }
        v_d1eac389b0.value = null;
        return false;
    }

    public V Get(K key) {
        return get(key);
    }

    public K KeyAt(int index) {
        if (index < 0 || index >= size()) return null;
        int i = 0;
        for (K key : keySet()) {
            if (i == index) return key;
            i++;
        }
        return null;
    }

    public Map.Entry<K, V> ElementAt(int index) {
        if (index < 0 || index >= size()) return null;
        int i = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (i == index) return entry;
            i++;
        }
        return null;
    }

    public static class C_30d6f49bbd<V> {
        public V value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}