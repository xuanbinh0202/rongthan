package com.Scripts.Cores;

import java.util.ArrayList;

import java.util.Collections;

public class C_2f74640b42<T> extends ArrayList<T> {

    private String name = "";

    public C_2f74640b42() {
        super();
    }

    public C_2f74640b42(String name) {
        this();
        this.name = name;
    }

    public int Count() {
        return this.size();
    }

    public void Add(T item) {
        this.add(item);
    }

    public void AddRange(C_2f74640b42<T> items) {
        this.addAll(items);
    }

    public void Clear() {
        this.clear();
    }

    public boolean Contains(T item) {
        return this.contains(item);
    }

    public int IndexOf(T item) {
        return this.indexOf(item);
    }

    public void Insert(int index, T item) {
        if (index < 0) return;

        if (index < size()) {
            this.set(index, item);
        } else {
            this.add(index,item);
        }
    }

    public boolean Remove(T item) {
        return this.remove(item);
    }

    public T RemoveAt(int index) {
        return this.remove(index);
    }

    public void Reverse() {
        Collections.reverse(this);
    }

    public Object[] ToArray() {
        return this.toArray();
    }

    public T getItem(int index) {
        return this.get(index);
    }

    public void setItem(int index, T v_424ba57964) {
        this.set(index, v_424ba57964);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public T Get(int index) {
        if (index < 0 || index >= size()) {
            return null;
        }
        return this.get(index);
    }
}
