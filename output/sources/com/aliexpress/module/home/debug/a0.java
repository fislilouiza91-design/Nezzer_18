package com.aliexpress.module.home.debug;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a0 implements d61.f.a, xi1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f31199b;

    public /* synthetic */ a0(Context context, String str) {
        this.f31199b = context;
        this.f31198a = str;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        l71.a.b(this.f31199b, this.f31198a, gVar);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return c0.b(this.f31198a, (ContextWrapper) this.f31199b, (d61.f.e) bVar);
    }

    public /* synthetic */ a0(ContextWrapper contextWrapper, String str) {
        this.f31198a = str;
        this.f31199b = contextWrapper;
    }
}
