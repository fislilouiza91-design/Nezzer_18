package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 extends w0 {
    public final com.google.android.gms.auth.api.signin.internal.i b;

    public t0(com.google.android.gms.auth.api.signin.internal.i iVar) {
        super(1);
        this.b = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void a(@NonNull Status status) {
        try {
            this.b.j(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void b(@NonNull RuntimeException runtimeException) {
        try {
            this.b.j(new Status(10, com.aliexpress.framework.base.a.a(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage())));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void c(d0 d0Var) throws DeadObjectException {
        try {
            com.google.android.gms.auth.api.signin.internal.i iVar = this.b;
            com.google.android.gms.common.api.a.f fVar = d0Var.b;
            iVar.getClass();
            try {
                iVar.i(fVar);
            } catch (DeadObjectException e) {
                iVar.j(new Status(8, e.getLocalizedMessage(), (PendingIntent) null));
                throw e;
            } catch (RemoteException e2) {
                iVar.j(new Status(8, e2.getLocalizedMessage(), (PendingIntent) null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final void d(@NonNull s sVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = sVar.a;
        com.google.android.gms.auth.api.signin.internal.i iVar = this.b;
        map.put(iVar, boolValueOf);
        iVar.b(new q(sVar, iVar));
    }
}
