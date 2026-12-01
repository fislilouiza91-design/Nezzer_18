package com.aliexpress.module.traffic;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f38674a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super("thread_adid_load");
        this.f38674a = pVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460799030")) {
            iSurgeon.surgeon$dispatch("1460799030", new Object[]{this});
            return;
        }
        if (com.aliexpress.service.utils.t.f39302a) {
            Process.setThreadPriority(-8);
        }
        synchronized (this.f38674a) {
            p.c(this.f38674a);
        }
    }
}
