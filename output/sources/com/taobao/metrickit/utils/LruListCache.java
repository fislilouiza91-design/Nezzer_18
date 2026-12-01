package com.taobao.metrickit.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LruListCache<T> {
    private final LinkedList<T> cache = new LinkedList<>();
    private final int capacity;

    public LruListCache(int i12) {
        this.capacity = i12;
    }

    private void removeLeastVisitElement() {
        if (size() > this.capacity - 1) {
            this.cache.removeLast();
        }
    }

    public void clear() {
        this.cache.clear();
    }

    @Nullable
    public T get(int i12) {
        if (i12 < 0 || i12 >= size()) {
            return null;
        }
        return this.cache.get(i12);
    }

    public int getCapacity() {
        return this.capacity;
    }

    @Nullable
    public T getFirst() {
        try {
            return this.cache.getFirst();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    @Nullable
    public T getLast() {
        try {
            return this.cache.getLast();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    public Iterator<T> iterator() {
        return this.cache.iterator();
    }

    public void put(@NonNull T t7) {
        this.cache.remove(t7);
        removeLeastVisitElement();
        this.cache.addFirst(t7);
    }

    public void putLast(@NonNull T t7) {
        this.cache.remove(t7);
        removeLeastVisitElement();
        this.cache.addLast(t7);
    }

    public int size() {
        return this.cache.size();
    }
}
