package com.taobao.android.tcrash.scheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface Scheduler {
    void schedule(Runnable runnable);

    void schedule(Runnable runnable, long j12);
}
