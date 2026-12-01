package io.reactivex.parallel;

import yu1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum ParallelFailureHandling implements c<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // yu1.c
    public ParallelFailureHandling apply(Long l12, Throwable th2) {
        return this;
    }
}
