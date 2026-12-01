package com.aliexpress.module.navigation.ahe;

import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33018c;

    public /* synthetic */ m(Object obj, Object obj2, int i12) {
        this.f33016a = i12;
        this.f33017b = obj;
        this.f33018c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33016a) {
            case 0:
                RcmdController.b((RcmdController) this.f33017b, (TeslaPageData) this.f33018c);
                break;
            case 1:
                g0.b((m61.c) this.f33017b, (PasskeyCreateAccountResult) this.f33018c);
                break;
            default:
                com.aliexpress.adc.manifest.provider.d.e((com.aliexpress.adc.manifest.provider.d) this.f33018c, (String) this.f33017b);
                break;
        }
    }
}
