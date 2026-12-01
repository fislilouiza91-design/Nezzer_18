package com.alibaba.aliexpress.android.search.core.pop.feedback;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.android.aehome.ahe.aheevent.AHEAeSearchShadingExposeEventHandler;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7134b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f7133a = i10;
        this.f7134b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7133a) {
            case 0:
                FeedbackContainer.b((FeedbackContainer) this.f7134b);
                break;
            case 1:
                com.alibaba.global.payment.ui.widgets.p.L2((com.alibaba.global.payment.ui.widgets.p) this.f7134b);
                break;
            case 2:
                com.aliexpress.module.global.payment.result.e.H1((FragmentActivity) this.f7134b);
                break;
            case 3:
                AHEAeSearchShadingExposeEventHandler.a((Object[]) this.f7134b);
                break;
            default:
                v30.b.a((List) this.f7134b);
                break;
        }
    }
}
