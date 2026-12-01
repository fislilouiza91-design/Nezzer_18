package com.taobao.rxm.consume;

import com.taobao.rxm.schedule.Scheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ChainConsumer<OUT, NEXT_OUT, CONTEXT> {
    void consumeCancellation(Consumer<OUT, CONTEXT> consumer);

    void consumeFailure(Consumer<OUT, CONTEXT> consumer, Throwable th2);

    void consumeNewResult(Consumer<OUT, CONTEXT> consumer, boolean z12, NEXT_OUT next_out);

    ChainConsumer<OUT, NEXT_OUT, CONTEXT> consumeOn(Scheduler scheduler);

    void consumeProgressUpdate(Consumer<OUT, CONTEXT> consumer, float f12);

    Scheduler getConsumeScheduler();
}
