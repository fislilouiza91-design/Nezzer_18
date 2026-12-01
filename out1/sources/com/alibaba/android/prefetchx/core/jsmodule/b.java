package com.alibaba.android.prefetchx.core.jsmodule;

import uh.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSModulePojo f9197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f9198c;

    public b(int i10, JSModulePojo jSModulePojo, d dVar) {
        this.f9198c = dVar;
        this.f9196a = i10;
        this.f9197b = jSModulePojo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf = Integer.valueOf(this.f9196a);
        JSModulePojo jSModulePojo = this.f9197b;
        uh.a.b.a("[", numValueOf, "] start send download request", " pojo: ", jSModulePojo);
        f.a().f16523b.d(jSModulePojo.jsModuleUrl, new d.b(0, jSModulePojo, this.f9198c));
    }
}
