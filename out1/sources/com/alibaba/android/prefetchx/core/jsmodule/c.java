package com.alibaba.android.prefetchx.core.jsmodule;

import uh.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSModulePojo f9200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f9201c;

    public c(int i10, JSModulePojo jSModulePojo, d dVar) {
        this.f9201c = dVar;
        this.f9199a = i10;
        this.f9200b = jSModulePojo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf = Integer.valueOf(this.f9199a);
        JSModulePojo jSModulePojo = this.f9200b;
        uh.a.b.a("[", numValueOf, "] start send download request", " pojo: ", jSModulePojo);
        f.a().f16523b.d(jSModulePojo.jsModuleUrl, new d.b(0, jSModulePojo, this.f9201c));
    }
}
