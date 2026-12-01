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

    public RotationMap(int i12, a<K, V> aVar) {
        if (i12 < 2) {
            throw new IllegalArgumentException("buckets must be >= 2");
        }
        this.buckets = new LinkedList<>();
        for (int i13 = 0; i13 < i12; i13++) {
            this.buckets.add(new HashMap());
        }
    }

    public boolean containsKey(K k12) {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        while (it.hasNext()) {
            if (it.next().containsKey(k12)) {
                return true;
            }
        }
        return false;
    }

    public V get(K k12) {
        for (Map<K, V> map : this.buckets) {
            if (map.containsKey(k12)) {
                return map.get(k12);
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

    public void offer(K k12, V v12) {
        Iterator<Map<K, V>> itDescendingIterator = this.buckets.descendingIterator();
        Map<K, V> next = null;
        while (itDescendingIterator.hasNext()) {
            next = itDescendingIterator.next();
            if (next.containsKey(k12)) {
                next.put(k12, v12);
                return;
            }
        }
        if (next != null) {
            next.put(k12, v12);
        }
    }

    public void put(K k12, V v12) {
        Iterator<Map<K, V>> it = this.buckets.iterator();
        it.next().put(k12, v12);
        while (it.hasNext()) {
            it.next().remove(k12);
        }
    }

    public Object remove(K k12) {
        for (Map<K, V> map : this.buckets) {
            if (map.containsKey(k12)) {
                return map.remove(k12);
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

    public RotationMap(int i12) {
        this(i12, null);
    }
}
