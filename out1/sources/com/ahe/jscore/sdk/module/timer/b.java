package com.ahe.jscore.sdk.module.timer;

import com.ahe.android.hybridengine.util.DebugInfoHelper;
import com.ahe.jscore.jni.JSValue;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6234b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f6233a = i10;
        this.f6234b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6233a) {
            case 0:
                SingleTimer.AnonymousClass2.lambda$run$0((JSValue) this.f6234b);
                break;
            case 1:
                ANCCartFragment.R2((ANCCartFragment) this.f6234b);
                break;
            default:
                DebugInfoHelper.DebugBadgeView.a((DebugInfoHelper.DebugBadgeView) this.f6234b);
                break;
        }
    }
}
