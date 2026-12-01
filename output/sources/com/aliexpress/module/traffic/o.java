package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f38676b;

    public o(p pVar, String str) {
        this.f38676b = pVar;
        this.f38675a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346655433")) {
            iSurgeon.surgeon$dispatch("-346655433", new Object[]{this});
        } else {
            this.f38676b.f(this.f38675a);
        }
    }
}
