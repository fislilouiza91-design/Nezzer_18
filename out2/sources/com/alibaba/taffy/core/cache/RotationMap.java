package com.alibaba.taffy.core.cache;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RotationMap<K, V> implements Serializable {
    private static final int DEFAULT_NUM_BUCKETS = 3;
    private static final long serialVersionUID = -3338540531940954473L;
    private LinkedList<Map<K, V>> buckets;
    private a<K, V> listener;

    public RotationMap(int i, a<K, V> aVar) {
        if (i < 2) {
            throw new IllegalArgumentException("buckets must be >= 2");
        }
        this.buckets = new LinkedList<>();
        for (int i2 = 0; i2 < i; i2++) {
            this.buckets.add(new HashMap());
        }
    }

    public boolean containsKey(K k) {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        while (it.hasNext()) {
            if (it.next().containsKey(k)) {
                return true;
            }
        }
        return false;
    }

    public V get(K k) {
        for (Map<K, V> map : this.buckets) {
            if (map.containsKey(k)) {
                return map.get(k);
            }
        }
        return null;
    }

    public boolean isEmpty() {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        while (it.hasNext()) {
            if (!it.next().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void offer(K k, V v) {
        Iterator<Map<K, V>> itDescendingIterator = this.buckets.descendingIterator();
        Map<K, V> next = null;
        while (itDescendingIterator.hasNext()) {
            next = itDescendingIterator.next();
            if (next.containsKey(k)) {
                next.put(k, v);
                return;
            }
        }
        if (next != null) {
            next.put(k, v);
        }
    }

    public void put(K k, V v) {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        it.next().put(k, v);
        while (it.hasNext()) {
            it.next().remove(k);
        }
    }

    public Object remove(K k) {
        for (Map<K, V> map : this.buckets) {
            if (map.containsKey(k)) {
                return map.remove(k);
            }
        }
        return null;
    }

    public Map<K, V> rotate() {
        Map<K, V> mapRemoveLast = this.buckets.removeLast();
        if (mapRemoveLast == null || mapRemoveLast.isEmpty()) {
            this.buckets.addFirst(mapRemoveLast);
        } else {
            this.buckets.addFirst(new HashMap());
        }
        return mapRemoveLast;
    }

    public void setListener(a<K, V> aVar) {
    }

    public int size() {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public RotationMap(a<K, V> aVar) {
        this(3, aVar);
    }

    public RotationMap(int i) {
        this(i, null);
    }
}
