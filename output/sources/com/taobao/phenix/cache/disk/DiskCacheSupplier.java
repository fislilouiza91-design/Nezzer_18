package com.taobao.phenix.cache.disk;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface DiskCacheSupplier {
    DiskCache get(int i12);

    Collection<DiskCache> getAll();
}
