package com.alibaba.fastjson.util;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IdentityHashMap<V> {
    private final Entry<V>[] buckets;
    private final int indexMask;

    public static final class Entry<V> {
        public final int hashCode;
        public final Type key;
        public final Entry<V> next;
        public V value;

        public Entry(Type type, V v12, int i12, Entry<V> entry) {
            this.key = type;
            this.value = v12;
            this.next = entry;
            this.hashCode = i12;
        }
    }

    public IdentityHashMap(int i12) {
        this.indexMask = i12 - 1;
        this.buckets = new Entry[i12];
    }

    public Class findClass(String str) {
        int i12 = 0;
        while (true) {
            Entry<V>[] entryArr = this.buckets;
            if (i12 >= entryArr.length) {
                return null;
            }
            Entry<V> entry = entryArr[i12];
            if (entry != null) {
                for (Entry<V> entry2 = entry; entry2 != null; entry2 = entry2.next) {
                    Type type = entry.key;
                    if (type instanceof Class) {
                        Class cls = (Class) type;
                        if (cls.getName().equals(str)) {
                            return cls;
                        }
                    }
                }
            }
            i12++;
        }
    }

    public final V get(Type type) {
        for (Entry<V> entry = this.buckets[System.identityHashCode(type) & this.indexMask]; entry != null; entry = entry.next) {
            if (type == entry.key) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean put(Type type, V v12) {
        int iIdentityHashCode = System.identityHashCode(type);
        int i12 = this.indexMask & iIdentityHashCode;
        for (Entry<V> entry = this.buckets[i12]; entry != null; entry = entry.next) {
            if (type == entry.key) {
                entry.value = v12;
                return true;
            }
        }
        this.buckets[i12] = new Entry<>(type, v12, iIdentityHashCode, this.buckets[i12]);
        return false;
    }
}
