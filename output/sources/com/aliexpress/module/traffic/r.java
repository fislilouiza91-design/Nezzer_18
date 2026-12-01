package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f38689a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super("thread_huawei_oaid_load");
        this.f38689a = sVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952874812")) {
            iSurgeon.surgeon$dispatch("-1952874812", new Object[]{this});
            return;
        }
        synchronized (this.f38689a.f38702d) {
            s.a(this.f38689a);
        }
    }
}
