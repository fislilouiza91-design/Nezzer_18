package com.aliexpress.android.aeflash.utils;

import com.aliexpress.android.aeflash.config.AESreRuntimeConfigs$doSomethingAboutVersion$1;
import com.facebook.internal.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17646b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f17645a = i12;
        this.f17646b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17645a) {
            case 0:
                h.c((AESreRuntimeConfigs$doSomethingAboutVersion$1) this.f17646b);
                break;
            case 1:
                m.g((m) this.f17646b);
                break;
            case 2:
                rq.d.f((String) this.f17646b);
                break;
            default:
                zl0.e.g((zl0.e) this.f17646b);
                break;
        }
    }
}
