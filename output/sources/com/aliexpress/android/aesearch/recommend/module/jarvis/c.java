package com.aliexpress.android.aesearch.recommend.module.jarvis;

import android.app.Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19035c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f19033a = i12;
        this.f19034b = obj;
        this.f19035c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19033a) {
            case 0:
                d.d((d) this.f19034b, (JarvisOverlayRenderer$closeWithFlipOrRemove$1) this.f19035c);
                break;
            default:
                com.aliexpress.component.monitor.launch.e.g((Activity) this.f19035c, (String) this.f19034b);
                break;
        }
    }
}
