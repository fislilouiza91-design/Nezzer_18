package com.aliexpress.framework.init.image;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f27571a = new c();

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "431874301") ? (c) iSurgeon.surgeon$dispatch("431874301", new Object[0]) : f27571a;
    }

    public final void a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989839176")) {
            iSurgeon.surgeon$dispatch("989839176", new Object[]{this, Integer.valueOf(i12)});
        } else {
            t51.c.a().d();
        }
    }

    public final void c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353153137")) {
            iSurgeon.surgeon$dispatch("-1353153137", new Object[]{this, Integer.valueOf(i12)});
        } else {
            t51.c.a().b();
        }
    }
}
