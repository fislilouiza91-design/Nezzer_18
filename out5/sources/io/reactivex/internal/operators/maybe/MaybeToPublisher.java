package io.reactivex.internal.operators.maybe;

import uu1.j;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum MaybeToPublisher implements h<j<Object>, oz1.b<Object>> {
    INSTANCE;

    public static <T> h<j<T>, oz1.b<T>> instance() {
        return INSTANCE;
    }

    @Override // yu1.h
    public oz1.b<Object> apply(j<Object> jVar) throws Exception {
        return new MaybeToFlowable(jVar);
    }
}
