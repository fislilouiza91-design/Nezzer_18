package com.google.android.gms.measurement.internal;

import anet.channel.util.ALog;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public m6(z6 z6Var, AtomicReference atomicReference) {
        this.a = 0;
        this.c = z6Var;
        this.b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.b;
                            x4 x4Var = ((z6) this.c).a;
                            atomicReference.set(Boolean.valueOf(x4Var.g.o(x4Var.o().k(), g3.L)));
                            ((AtomicReference) this.b).notify();
                        } catch (Throwable th) {
                            ((AtomicReference) this.b).notify();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 1:
                q3.b.e.incrementAndGet();
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping session=" + ((anet.channel.k) this.b).mSeq, (String) this.c, new Object[]{"pingReqCount", Long.valueOf(q3.b.d.get()), "pingingCount", Long.valueOf(q3.b.e.get())});
                ((anet.channel.k) this.b).ping(true, 1000);
                return;
            default:
                vl1.g gVar = (vl1.g) this.b;
                try {
                    gVar.b(((Callable) this.c).call());
                    return;
                } catch (Exception e) {
                    gVar.a(e);
                    return;
                }
        }
    }

    public /* synthetic */ m6(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
