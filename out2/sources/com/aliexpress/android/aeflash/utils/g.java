package com.aliexpress.android.aeflash.utils;

import com.aliexpress.android.aeflash.config.AESreRuntimeConfigs$doSomethingAboutVersion$1;
import com.facebook.internal.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h.c((AESreRuntimeConfigs$doSomethingAboutVersion$1) this.b);
                break;
            case 1:
                m.g((m) this.b);
                break;
            case 2:
                rq.d.f((String) this.b);
                break;
            default:
                zl0.e.g((zl0.e) this.b);
                break;
        }
    }
}
