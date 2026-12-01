package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 extends j0 {
    public final o b;
    public final xi1.h c;
    public final a d;

    public u0(int i, o oVar, xi1.h hVar, a aVar) {
        super(i);
        this.c = hVar;
        this.b = oVar;
        this.d = aVar;
        if (i == 2 && oVar.b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void a(@NonNull Status status) {
        this.d.getClass();
        this.c.c(com.google.android.gms.common.internal.a.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void b(@NonNull RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void c(d0 d0Var) throws DeadObjectException {
        xi1.h hVar = this.c;
        try {
            this.b.b(d0Var.b, hVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(w0.e(e2));
        } catch (RuntimeException e3) {
            hVar.c(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void d(@NonNull s sVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = sVar.b;
        xi1.h hVar = this.c;
        map.put(hVar, boolValueOf);
        hVar.a.c(new r(sVar, hVar));
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final boolean f(d0 d0Var) {
        return this.b.b;
    }

    @Override // com.google.android.gms.common.api.internal.j0
    @Nullable
    public final Feature[] g(d0 d0Var) {
        return this.b.a;
    }
}
