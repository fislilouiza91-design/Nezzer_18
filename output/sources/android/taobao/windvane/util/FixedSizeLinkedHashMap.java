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
        V v12;
        synchronized (this.lock) {
            v12 = (V) super.get(obj);
        }
        return v12;
    }

    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k12, V v12) {
        V v13;
        synchronized (this.lock) {
            v13 = (V) super.put(k12, v12);
        }
        return v13;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return ((long) size()) > this.maxSize;
    }

    public void setMaxSize(long j12) {
        this.maxSize = j12;
    }

    public FixedSizeLinkedHashMap(long j12) {
        this.lock = new Object();
        this.maxSize = j12;
    }
}
