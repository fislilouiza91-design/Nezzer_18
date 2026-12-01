package com.alibaba.aliexpresshd.home.ui;

import com.aliexpress.android.aeflash.safemode.SafemodeActivity;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10610a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10610a) {
            case 0:
                o0.a();
                break;
            case 1:
                SafemodeActivity.k();
                break;
            default:
                OrderActionTipScheduler.a();
                break;
        }
    }
}
