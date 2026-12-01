package com.taobao.message.kit.cache;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface MemoryCache<KEY, VALUE> {
    VALUE get(KEY key);

    void invalid();

    void put(KEY key, VALUE value);

    int size();

    Collection<VALUE> valueSet();
}
