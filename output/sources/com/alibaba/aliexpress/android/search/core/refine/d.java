package com.alibaba.aliexpress.android.search.core.refine;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9278c;

    public /* synthetic */ d(Object obj, Object obj2, int i12) {
        this.f9276a = i12;
        this.f9277b = obj;
        this.f9278c = obj2;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) {
        switch (this.f9276a) {
            case 0:
                return f.c((f) this.f9277b, (String) this.f9278c, (d61.f.e) bVar);
            default:
                return up0.c.e((up0.c) this.f9277b, (CountDownLatch) this.f9278c, (d61.f.e) bVar);
        }
    }
}
