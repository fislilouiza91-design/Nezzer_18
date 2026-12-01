package com.taobao.message.profile.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ExpireCache<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected int capacity;

    public ExpireCache(int i12) {
        this.capacity = i12;
    }

    public abstract void clear();

    public abstract V get(K k12);

    public abstract void put(K k12, V v12);

    public abstract void put(K k12, V v12, long j12);

    public abstract V remove(K k12);

    public void setCapacity(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127371937")) {
            iSurgeon.surgeon$dispatch("127371937", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.capacity = i12;
        }
    }
}
