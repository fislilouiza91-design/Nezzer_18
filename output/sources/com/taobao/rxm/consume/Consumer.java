package com.taobao.rxm.consume;

import com.taobao.rxm.schedule.Scheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Consumer<OUT, CONTEXT> {
    Consumer<OUT, CONTEXT> consumeOn(Scheduler scheduler);

    CONTEXT getContext();

    void onCancellation();

    void onFailure(Throwable th2);

    void onNewResult(OUT out, boolean z12);

    void onProgressUpdate(float f12);
}
