package com.taobao.phenix.cache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class CacheKeyInspector {
    public int inspectDiskCacheCatalog(String str, int i12) {
        return i12;
    }

    public abstract String inspectDiskCacheKey(String str, String str2);

    public abstract String inspectMemoryCacheKey(String str, String str2);
}
