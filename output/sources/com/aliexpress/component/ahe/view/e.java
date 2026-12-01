package com.aliexpress.component.ahe.view;

import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25609c;

    public /* synthetic */ e(Object obj, Object obj2, int i12) {
        this.f25607a = i12;
        this.f25608b = obj;
        this.f25609c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25607a) {
            case 0:
                AHEAELocalPriceTextWidgetNode.m71bindView$lambda2((AHEAELocalPriceTextWidgetNode) this.f25608b, (TextView) this.f25609c);
                break;
            default:
                s50.a.a((s50.a) this.f25608b, (t50.a) this.f25609c);
                break;
        }
    }
}
