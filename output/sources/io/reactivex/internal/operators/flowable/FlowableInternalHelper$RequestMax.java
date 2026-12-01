package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum FlowableInternalHelper$RequestMax implements yu1.g<oz1.d> {
    INSTANCE;

    @Override // yu1.g
    public void accept(oz1.d dVar) throws Exception {
        dVar.request(Long.MAX_VALUE);
    }
}
