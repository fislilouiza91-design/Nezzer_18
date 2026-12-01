package com.aliexpress.module.launcher.biz.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32178a;

    public /* synthetic */ i(int i12) {
        this.f32178a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32178a) {
            case 0:
                InitHomeFlowTask.m98sendInteractiveEvent$lambda4();
                break;
            default:
                if (!dh1.a.b(sg1.e.class)) {
                    try {
                        sg1.e.f68130a.a();
                    } catch (Throwable th2) {
                        dh1.a.a(sg1.e.class, th2);
                    }
                    break;
                }
                break;
        }
    }
}
