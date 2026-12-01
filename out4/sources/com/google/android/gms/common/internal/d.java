package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public abstract class d<T extends IInterface> extends b<T> implements com.google.android.gms.common.api.a.f {

    @Nullable
    public final Account A;
    public final c y;
    public final Set z;

    /* JADX WARN: Illegal instructions before constructor call */
    @KeepForSdk
    public d(@NonNull Context context, @NonNull Looper looper, int i, @NonNull c cVar, @NonNull com.google.android.gms.common.api.internal.f fVar, @NonNull com.google.android.gms.common.api.internal.l lVar) {
        t0 t0VarA = e.a(context);
        com.google.android.gms.common.h hVar = com.google.android.gms.common.h.d;
        g.i(fVar);
        g.i(lVar);
        super(context, looper, t0VarA, hVar, i, new r(fVar), new s(lVar), cVar.f);
        this.y = cVar;
        this.A = cVar.a;
        Set set = cVar.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.z = set;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    @KeepForSdk
    public final Set<Scope> g() {
        return e() ? this.z : Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.internal.b
    @Nullable
    public final Account o() {
        return this.A;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    @KeepForSdk
    public final Set<Scope> r() {
        return this.z;
    }
}
