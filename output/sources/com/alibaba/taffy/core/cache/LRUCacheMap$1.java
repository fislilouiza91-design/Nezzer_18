package com.alibaba.taffy.core.cache;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
class LRUCacheMap$1 extends LinkedHashMap<Object, Object> {
    final /* synthetic */ b this$0;

    public LRUCacheMap$1(b bVar, int i12, float f12, boolean z12) {
        super(i12, f12, z12);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
        throw null;
    }
}
