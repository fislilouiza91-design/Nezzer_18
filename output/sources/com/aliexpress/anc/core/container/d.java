package com.aliexpress.anc.core.container;

import android.app.Application;
import com.taobao.metrickit.IdleLauncher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16158b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f16157a = i12;
        this.f16158b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16157a) {
            case 0:
                ANCContainerView.m23setupView$lambda4((ANCContainerView) this.f16158b);
                break;
            case 1:
                com.aliexpress.component.ahe.ext.a.a((com.aliexpress.component.ahe.ext.a) this.f16158b);
                break;
            case 2:
                IdleLauncher.lambda$init$12((Application) this.f16158b);
                break;
            default:
                ((oa.a) this.f16158b).a();
                break;
        }
    }
}
