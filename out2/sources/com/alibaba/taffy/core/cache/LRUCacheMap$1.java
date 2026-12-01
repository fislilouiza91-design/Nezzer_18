package com.alibaba.taffy.core.cache;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
class LRUCacheMap$1 extends LinkedHashMap<Object, Object> {
    final /* synthetic */ b this$0;

    public LRUCacheMap$1(b bVar, int i, float f, boolean z) {
        super(i, f, z);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
        throw null;
    }
}
