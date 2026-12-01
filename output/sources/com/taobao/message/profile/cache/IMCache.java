package com.taobao.message.profile.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IMCache<K, V> extends ExpireCache<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String TAG;
    private Map<K, V> memoryCache;

    public IMCache() {
        super(Integer.MAX_VALUE);
        this.TAG = "IMCache";
        this.memoryCache = new ConcurrentHashMap();
    }

    @Override // com.taobao.message.profile.cache.ExpireCache
    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045893804")) {
            iSurgeon.surgeon$dispatch("1045893804", new Object[]{this});
            return;
        }
        Map<K, V> map = this.memoryCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.taobao.message.profile.cache.ExpireCache
    public V get(K k12) {
        V v12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204864525")) {
            return (V) iSurgeon.surgeon$dispatch("-1204864525", new Object[]{this, k12});
        }
        Map<K, V> map = this.memoryCache;
        if (map == null || (v12 = map.get(k12)) == null) {
            return null;
        }
        return v12;
    }

    @Override // com.taobao.message.profile.cache.ExpireCache
    public void put(K k12, V v12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-854249566")) {
            throw new RuntimeException("Unsupported put");
        }
        iSurgeon.surgeon$dispatch("-854249566", new Object[]{this, k12, v12, Long.valueOf(j12)});
    }

    @Override // com.taobao.message.profile.cache.ExpireCache
    public V remove(K k12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147239575")) {
            return (V) iSurgeon.surgeon$dispatch("-1147239575", new Object[]{this, k12});
        }
        Map<K, V> map = this.memoryCache;
        if (map == null) {
            return null;
        }
        map.remove(k12);
        return null;
    }

    @Override // com.taobao.message.profile.cache.ExpireCache
    public void put(K k12, V v12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388084578")) {
            iSurgeon.surgeon$dispatch("388084578", new Object[]{this, k12, v12});
            return;
        }
        Map<K, V> map = this.memoryCache;
        if (map != null) {
            map.put(k12, v12);
        }
    }
}
