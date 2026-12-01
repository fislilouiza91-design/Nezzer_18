package io.reactivex.internal.util;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum ListAddBiConsumer implements yu1.c<List, Object, List> {
    INSTANCE;

    public static <T> yu1.c<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // yu1.c
    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
