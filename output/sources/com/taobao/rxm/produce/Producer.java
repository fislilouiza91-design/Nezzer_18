package com.taobao.rxm.produce;

import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.schedule.Scheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Producer<OUT, CONTEXT> {
    String getName();

    Scheduler getProduceScheduler();

    Producer<OUT, CONTEXT> produceOn(Scheduler scheduler);

    void produceResults(Consumer<OUT, CONTEXT> consumer);
}
