package com.aliexpress.component.ahe.view;

import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAELocalPriceTextWidgetNode.m961bindView$lambda2((AHEAELocalPriceTextWidgetNode) this.b, (TextView) this.c);
                break;
            default:
                s50.a.a((s50.a) this.b, (t50.a) this.c);
                break;
        }
    }
}
