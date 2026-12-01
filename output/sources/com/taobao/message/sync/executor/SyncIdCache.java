package com.taobao.message.sync.executor;

import android.util.LruCache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncIdCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static Object EMPTY_OBJECT = new Object();
    private LruCache<Long, Object> syncIdLruCache = new LruCache<>(500);

    public void addSyncId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683198347")) {
            iSurgeon.surgeon$dispatch("1683198347", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.syncIdLruCache.put(Long.valueOf(j12), EMPTY_OBJECT);
        }
    }

    public boolean isContainsInCache(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345255596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1345255596", new Object[]{this, Long.valueOf(j12)})).booleanValue();
        }
        return this.syncIdLruCache.get(Long.valueOf(j12)) != null;
    }
}
