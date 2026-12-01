package com.aliexpress.anc.core.container;

import android.app.Application;
import com.taobao.metrickit.IdleLauncher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ANCContainerView.m70setupView$lambda4((ANCContainerView) this.b);
                break;
            case 1:
                com.aliexpress.component.ahe.ext.a.a((com.aliexpress.component.ahe.ext.a) this.b);
                break;
            case 2:
                IdleLauncher.a((Application) this.b);
                break;
            default:
                ((oa.a) this.b).a();
                break;
        }
    }
}
