package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v0 extends r0 {
    public final j.a c;

    public v0(j.a aVar, xi1.h hVar) {
        super(hVar);
        this.c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.w0
    public final /* bridge */ /* synthetic */ void d(@NonNull s sVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final boolean f(d0 d0Var) {
        if (((n0) d0Var.f.get(this.c)) == null) {
            return false;
        }
        throw null;
    }

    @Override // com.google.android.gms.common.api.internal.j0
    @Nullable
    public final Feature[] g(d0 d0Var) {
        if (((n0) d0Var.f.get(this.c)) == null) {
            return null;
        }
        throw null;
    }

    @Override // com.google.android.gms.common.api.internal.r0
    public final void h(d0 d0Var) throws RemoteException {
        if (((n0) d0Var.f.remove(this.c)) != null) {
            throw null;
        }
        this.b.d(Boolean.FALSE);
    }
}
