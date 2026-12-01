package anetwork.channel.entity;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.a f4298a;

    public d(e.a aVar) {
        this.f4298a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ALog.e("anet.ProbeTaskInfo", "[handleTimerTaskFinished] 计时器任务完成", null, new Object[0]);
        e.a aVar = this.f4298a;
        aVar.f4302b.countDown();
        e.c(aVar);
    }
}
