package com.taobao.phenix.cache.disk;

import android.annotation.SuppressLint;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NonOpDiskCacheSupplier implements DiskCacheSupplier {
    private final int[] SUPPORT_PRIORITIES = {17};

    @SuppressLint({"UseSparseArrays"})
    private Map<Integer, DiskCache> mPriorityMap = new HashMap();

    private synchronized DiskCache ensureDiskCache(int i) {
        DiskCache nonOpDiskCache;
        nonOpDiskCache = this.mPriorityMap.get(Integer.valueOf(i));
        if (nonOpDiskCache == null) {
            nonOpDiskCache = new NonOpDiskCache(i);
            this.mPriorityMap.put(Integer.valueOf(i), nonOpDiskCache);
        }
        return nonOpDiskCache;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized DiskCache get(int i) {
        for (int i2 : this.SUPPORT_PRIORITIES) {
            if (i2 == i) {
                return ensureDiskCache(i);
            }
        }
        return null;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized Collection<DiskCache> getAll() {
        try {
            for (int i : this.SUPPORT_PRIORITIES) {
                ensureDiskCache(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mPriorityMap.values();
    }
}
