package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 implements com.google.android.gms.common.internal.b.c, p0 {
    public final com.google.android.gms.common.api.a.f a;
    public final b b;

    @Nullable
    public IAccountAccessor c = null;

    @Nullable
    public Set d = null;
    public boolean e = false;
    public final /* synthetic */ g f;

    public g0(g gVar, com.google.android.gms.common.api.a.f fVar, b bVar) {
        this.f = gVar;
        this.a = fVar;
        this.b = bVar;
    }

    @Override // com.google.android.gms.common.internal.b.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.f.n.post(new f0(this, connectionResult));
    }

    @WorkerThread
    public final void b(ConnectionResult connectionResult) {
        d0 d0Var = (d0) this.f.j.get(this.b);
        if (d0Var != null) {
            d0Var.n(connectionResult);
        }
    }
}
