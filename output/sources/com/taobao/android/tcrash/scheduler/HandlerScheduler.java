package com.taobao.android.tcrash.scheduler;

import android.os.Handler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HandlerScheduler implements Scheduler {
    private final Handler handler;

    public HandlerScheduler() {
        this.handler = new Handler();
    }

    @Override // com.taobao.android.tcrash.scheduler.Scheduler
    public void schedule(Runnable runnable) {
        this.handler.post(runnable);
    }

    @Override // com.taobao.android.tcrash.scheduler.Scheduler
    public void schedule(Runnable runnable, long j12) {
        if (j12 <= 0) {
            this.handler.post(runnable);
        } else {
            this.handler.postDelayed(runnable, j12);
        }
    }

    public HandlerScheduler(Handler handler) {
        this.handler = handler;
    }
}
