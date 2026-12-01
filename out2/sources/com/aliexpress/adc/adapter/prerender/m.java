package com.aliexpress.adc.adapter.prerender;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                n.a.b((o) this.b);
                break;
            case 1:
                com.aliexpress.android.aehome.page.g.a((List) this.b);
                break;
            case 2:
                com.aliexpress.module.global.payment.result.e.Q1((com.aliexpress.module.global.payment.result.e) this.b);
                break;
            default:
                fs.e.a((fs.e) this.b);
                break;
        }
    }
}
