package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 extends v {

    @NotOnlyInitialized
    public final com.google.android.gms.common.api.d b;

    public h0(com.google.android.gms.common.api.d dVar) {
        this.b = dVar;
    }

    public final d a(@NonNull com.google.android.gms.auth.api.signin.internal.i iVar) {
        com.google.android.gms.common.api.d dVar = this.b;
        dVar.getClass();
        boolean z = true;
        if (!iVar.i && !((Boolean) BasePendingResult.j.get()).booleanValue()) {
            z = false;
        }
        iVar.i = z;
        g gVar = dVar.j;
        gVar.getClass();
        m0 m0Var = new m0(new t0(iVar), gVar.i.get(), dVar);
        mi1.e eVar = gVar.n;
        eVar.sendMessage(eVar.obtainMessage(4, m0Var));
        return iVar;
    }
}
