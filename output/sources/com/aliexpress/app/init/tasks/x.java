package com.aliexpress.app.init.tasks;

import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25173a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25173a) {
            case 0:
                InitUserGrowthLifeCycleListener.b.e();
                break;
            default:
                OrderActionTipScheduler.b();
                break;
        }
    }
}
