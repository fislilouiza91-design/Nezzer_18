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

    private synchronized DiskCache ensureDiskCache(int i12) {
        DiskCache nonOpDiskCache;
        nonOpDiskCache = this.mPriorityMap.get(Integer.valueOf(i12));
        if (nonOpDiskCache == null) {
            nonOpDiskCache = new NonOpDiskCache(i12);
            this.mPriorityMap.put(Integer.valueOf(i12), nonOpDiskCache);
        }
        return nonOpDiskCache;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized DiskCache get(int i12) {
        for (int i13 : this.SUPPORT_PRIORITIES) {
            if (i13 == i12) {
                return ensureDiskCache(i12);
            }
        }
        return null;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized Collection<DiskCache> getAll() {
        try {
            for (int i12 : this.SUPPORT_PRIORITIES) {
                ensureDiskCache(i12);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.mPriorityMap.values();
    }
}
