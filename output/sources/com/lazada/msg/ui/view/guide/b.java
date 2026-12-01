package com.lazada.msg.ui.view.guide;

import m61.h;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48481b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f48480a = i12;
        this.f48481b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48480a) {
            case 0:
                GuideLayout.c((GuideLayout) this.f48481b);
                break;
            case 1:
                i40.b.a((i40.a) this.f48481b);
                break;
            default:
                g0.N((h) this.f48481b);
                break;
        }
    }
}
