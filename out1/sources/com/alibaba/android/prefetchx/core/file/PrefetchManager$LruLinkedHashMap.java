package com.alibaba.android.prefetchx.core.file;

import androidx.annotation.VisibleForTesting;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@VisibleForTesting
class PrefetchManager$LruLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    int maxSize;

    public PrefetchManager$LruLinkedHashMap(int i10) {
        super(16, 0.75f, true);
        this.maxSize = i10;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.maxSize;
    }
}
