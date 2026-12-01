package com.taobao.android.tcrash.scheduler;

import com.taobao.android.tcrash.common.Global;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ServiceScheduler implements Scheduler {
    @Override // com.taobao.android.tcrash.scheduler.Scheduler
    public void schedule(Runnable runnable) {
        Global.instance().executor().execute(runnable);
    }

    @Override // com.taobao.android.tcrash.scheduler.Scheduler
    public void schedule(Runnable runnable, long j12) {
        if (j12 > 0) {
            Global.instance().executor().schedule(runnable, j12, TimeUnit.MILLISECONDS);
        } else {
            Global.instance().executor().execute(runnable);
        }
    }
}
