package android.taobao.windvane.util;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 2230704826523879449L;
    private Object lock;
    private long maxSize;

    public FixedSizeLinkedHashMap() {
        this.maxSize = 10L;
        this.lock = new Object();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        V v10;
        synchronized (this.lock) {
            v10 = (V) super.get(obj);
        }
        return v10;
    }

    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        V v11;
        synchronized (this.lock) {
            v11 = (V) super.put(k10, v10);
        }
        return v11;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return ((long) size()) > this.maxSize;
    }

    public void setMaxSize(long j10) {
        this.maxSize = j10;
    }

    public FixedSizeLinkedHashMap(long j10) {
        this.lock = new Object();
        this.maxSize = j10;
    }
}
