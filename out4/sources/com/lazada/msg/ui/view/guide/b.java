package com.lazada.msg.ui.view.guide;

import m61.h;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                GuideLayout.c((GuideLayout) this.b);
                break;
            case 1:
                i40.b.a((i40.a) this.b);
                break;
            default:
                g0.N((h) this.b);
                break;
        }
    }
}
