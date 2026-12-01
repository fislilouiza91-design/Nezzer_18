package com.aliexpress.service.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetWorkUtil.e f39299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39300b;

    public r(NetWorkUtil.e eVar, int i12) {
        this.f39299a = eVar;
        this.f39300b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f39299a.a(this.f39300b);
    }
}
