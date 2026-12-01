package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements com.google.android.gms.common.api.h.a {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ xi1.h b;

    public v(BasePendingResult basePendingResult, xi1.h hVar, w wVar) {
        this.a = basePendingResult;
        this.b = hVar;
    }

    @Override // com.google.android.gms.common.api.h.a
    public final void a(Status status) {
        com.google.android.gms.common.api.j jVar;
        if (!status.isSuccess()) {
            this.b.a(a.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        g.k("Result has already been consumed.", !basePendingResult.g);
        try {
            if (!basePendingResult.b.await(0L, timeUnit)) {
                basePendingResult.d(Status.RESULT_TIMEOUT);
            }
        } catch (InterruptedException unused) {
            basePendingResult.d(Status.RESULT_INTERRUPTED);
        }
        g.k("Result is not ready.", basePendingResult.e());
        synchronized (basePendingResult.a) {
            g.k("Result has already been consumed.", !basePendingResult.g);
            g.k("Result is not ready.", basePendingResult.e());
            jVar = basePendingResult.e;
            basePendingResult.e = null;
            basePendingResult.g = true;
        }
        if (((com.google.android.gms.common.api.internal.s0) basePendingResult.d.getAndSet(null)) != null) {
            throw null;
        }
        g.i(jVar);
        this.b.b(null);
    }
}
