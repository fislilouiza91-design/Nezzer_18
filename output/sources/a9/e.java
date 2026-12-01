package a9;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f303b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f302a = i12;
        this.f303b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f302a) {
            case 0:
                g.c((ViewGroup) this.f303b);
                break;
            case 1:
                com.aliexpress.android.aeaicart.ui.island.c.c((com.aliexpress.android.aeaicart.ui.island.c) this.f303b);
                break;
            case 2:
                FeedbackModule.p((FeedbackModule) this.f303b);
                break;
            default:
                com.aliexpress.android.order.ui.widget.h.a((View) this.f303b);
                break;
        }
    }
}
