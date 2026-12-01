package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.aliexpress.android.order.ui.OrderListFragment;
import com.aliexpress.module.widget.widget.AEFarm2x2NormalWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9234b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f9233a = i12;
        this.f9234b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9233a) {
            case 0:
                FeedbackContainer.j((FeedbackContainer) this.f9234b);
                break;
            case 1:
                OrderListFragment.I2((OrderListFragment) this.f9234b);
                break;
            default:
                AEFarm2x2NormalWidget.b((AEFarm2x2NormalWidget) this.f9234b);
                break;
        }
    }
}
