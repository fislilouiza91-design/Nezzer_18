package com.taobao.tao.powermsg.common.Utils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SortedFixedSizeMap<K, V> {
    private int mMax;
    private TreeMap<K, V> map;

    public SortedFixedSizeMap(int i12, Comparator<? super K> comparator) {
        this.mMax = i12;
        this.map = new TreeMap<>(comparator);
    }

    private void ensureSize() {
        int size = this.map.size() - this.mMax;
        while (true) {
            int i12 = size - 1;
            if (size <= 0) {
                return;
            }
            this.map.pollFirstEntry();
            size = i12;
        }
    }

    public synchronized void clear() {
        this.map.clear();
    }

    public synchronized V get(K k12) {
        return this.map.get(k12);
    }

    public synchronized K getFirstKey() {
        return this.map.firstKey();
    }

    public synchronized ArrayList<V> getFromOrder(K k12) {
        return new ArrayList<>(this.map.tailMap(k12, false).values());
    }

    public synchronized K getLastKey() {
        return this.map.lastKey();
    }

    public synchronized boolean putInOrder(K k12, V v12) {
        this.map.put(k12, v12);
        ensureSize();
        return true;
    }

    public int size() {
        return this.map.size();
    }

    public synchronized ArrayList<V> getFromOrder(K k12, int i12) {
        ArrayList<V> arrayList;
        arrayList = new ArrayList<>();
        NavigableMap<K, V> navigableMapTailMap = this.map.tailMap(k12, false);
        if (navigableMapTailMap.size() > 0) {
            for (int i13 = 0; i13 < i12; i13++) {
                Map.Entry<K, V> entryPollFirstEntry = navigableMapTailMap.pollFirstEntry();
                if (entryPollFirstEntry == null) {
                    break;
                }
                arrayList.add(entryPollFirstEntry.getValue());
            }
        }
        return arrayList;
    }

    public synchronized boolean putInOrder(Map<K, V> map) {
        this.map.putAll(map);
        ensureSize();
        return true;
    }
}
