package com.aliexpress.android.aesearch.recommend.module.jarvis;

import android.app.Activity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d.d((d) this.b, (JarvisOverlayRenderer$closeWithFlipOrRemove$1) this.c);
                break;
            default:
                com.aliexpress.component.monitor.launch.e.g((Activity) this.c, (String) this.b);
                break;
        }
    }
}
