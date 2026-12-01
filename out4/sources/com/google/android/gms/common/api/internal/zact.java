package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zact extends zac implements com.google.android.gms.common.api.e.a, com.google.android.gms.common.api.e.b {
    public static final vi1.b h = vi1.e.a;
    public final Context a;
    public final Handler b;
    public final vi1.b c;
    public final Set d;
    public final com.google.android.gms.common.internal.c e;
    public vi1.f f;
    public p0 g;

    @WorkerThread
    public zact(Context context, Handler handler, @NonNull com.google.android.gms.common.internal.c cVar) {
        this.a = context;
        this.b = handler;
        com.google.android.gms.common.internal.g.j(cVar, "ClientSettings must not be null");
        this.e = cVar;
        this.d = cVar.b;
        this.c = h;
    }

    public static void zad(zact zactVar, zak zakVar) {
        Set<Scope> set;
        ConnectionResult connectionResultZaa = zakVar.zaa();
        if (connectionResultZaa.isSuccess()) {
            zav zavVarZab = zakVar.zab();
            com.google.android.gms.common.internal.g.i(zavVarZab);
            ConnectionResult connectionResultZaa2 = zavVarZab.zaa();
            if (!connectionResultZaa2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZaa2);
                new Exception();
                "Sign-in succeeded with resolve account failure: ".concat(strValueOf);
                ((g0) zactVar.g).b(connectionResultZaa2);
                zactVar.f.disconnect();
                return;
            }
            p0 p0Var = zactVar.g;
            IAccountAccessor iAccountAccessorZab = zavVarZab.zab();
            g0 g0Var = (g0) p0Var;
            g0Var.getClass();
            if (iAccountAccessorZab == null || (set = zactVar.d) == null) {
                new Exception();
                g0Var.b(new ConnectionResult(4));
            } else {
                g0Var.c = iAccountAccessorZab;
                g0Var.d = set;
                if (g0Var.e) {
                    g0Var.a.h(iAccountAccessorZab, set);
                }
            }
        } else {
            ((g0) zactVar.g).b(connectionResultZaa);
        }
        zactVar.f.disconnect();
    }

    @Override // com.google.android.gms.common.api.internal.f
    @WorkerThread
    public final void onConnected(@Nullable Bundle bundle) {
        this.f.f(this);
    }

    @Override // com.google.android.gms.common.api.internal.l
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        ((g0) this.g).b(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.f
    @WorkerThread
    public final void onConnectionSuspended(int i) {
        g0 g0Var = (g0) this.g;
        d0 d0Var = (d0) g0Var.f.j.get(g0Var.b);
        if (d0Var != null) {
            if (d0Var.i) {
                d0Var.n(new ConnectionResult(17));
            } else {
                d0Var.onConnectionSuspended(i);
            }
        }
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        this.b.post(new o0(this, zakVar));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.common.api.a$f, vi1.f] */
    @WorkerThread
    public final void zae(p0 p0Var) {
        vi1.f fVar = this.f;
        if (fVar != null) {
            fVar.disconnect();
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
        com.google.android.gms.common.internal.c cVar = this.e;
        cVar.h = numValueOf;
        Handler handler = this.b;
        Looper looper = handler.getLooper();
        this.f = this.c.a(this.a, looper, cVar, cVar.g, this, this);
        this.g = p0Var;
        Set set = this.d;
        if (set == null || set.isEmpty()) {
            handler.post(new com.aidc.immortal.n(this, 1));
        } else {
            this.f.zab();
        }
    }

    public final void zaf() {
        vi1.f fVar = this.f;
        if (fVar != null) {
            fVar.disconnect();
        }
    }
}
