package com.google.android.gms.common.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 extends b0 {
    public final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public j0(b bVar, int i) {
        super(bVar, i, null);
        this.g = bVar;
    }

    @Override // com.google.android.gms.common.internal.b0
    public final void d(ConnectionResult connectionResult) {
        b bVar = this.g;
        bVar.getClass();
        bVar.j.a(connectionResult);
        connectionResult.getErrorCode();
        System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.internal.b0
    public final boolean e() {
        this.g.j.a(ConnectionResult.RESULT_SUCCESS);
        return true;
    }
}
