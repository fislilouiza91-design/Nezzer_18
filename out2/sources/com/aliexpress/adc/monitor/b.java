package com.aliexpress.adc.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public hs.c.a a;

    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097260816")) {
            iSurgeon.surgeon$dispatch("1097260816", new Object[]{this});
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544561456")) {
            iSurgeon.surgeon$dispatch("1544561456", new Object[]{this});
            return;
        }
        try {
            hs.c.a aVar = this.a;
            if (aVar != null) {
                aVar.run();
                lVar = l.a;
            } else {
                a();
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
