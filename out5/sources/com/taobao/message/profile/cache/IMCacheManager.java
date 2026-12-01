package com.taobao.message.profile.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IMCacheManager extends IMCache<String, CacheItem> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    IMCache<String, CacheItem> imCache;

    public static class SingletonHolder {
        private static final IMCacheManager instance = new IMCacheManager();

        private SingletonHolder() {
        }
    }

    public static IMCacheManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1025548841") ? (IMCacheManager) iSurgeon.surgeon$dispatch("1025548841", new Object[0]) : SingletonHolder.instance;
    }

    @Override // com.taobao.message.profile.cache.IMCache, com.taobao.message.profile.cache.ExpireCache
    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714856115")) {
            iSurgeon.surgeon$dispatch("714856115", new Object[]{this});
        } else {
            this.imCache.clear();
        }
    }

    public CacheItem getSync(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-253134651") ? (CacheItem) iSurgeon.surgeon$dispatch("-253134651", new Object[]{this, str}) : this.imCache.get(str);
    }

    public void putSync(String str, CacheItem cacheItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85587368")) {
            iSurgeon.surgeon$dispatch("85587368", new Object[]{this, str, cacheItem});
        } else {
            this.imCache.put(str, cacheItem);
        }
    }

    private IMCacheManager() {
        this.imCache = null;
        this.imCache = new IMCache<>();
    }
}
