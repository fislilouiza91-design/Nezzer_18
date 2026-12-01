package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.common.api.internal.h0;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.common.api.internal.m0;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.common.api.internal.u0;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d<O extends com.google.android.gms.common.api.a.d> implements f<O> {
    public final Context a;

    @Nullable
    public final String b;
    public final com.google.android.gms.common.api.a c;
    public final com.google.android.gms.common.api.a.d d;
    public final com.google.android.gms.common.api.internal.b e;
    public final Looper f;
    public final int g;

    @NotOnlyInitialized
    public final h0 h;
    public final com.google.android.gms.common.api.internal.a i;

    @NonNull
    public final com.google.android.gms.common.api.internal.g j;

    @KeepForSdk
    public static class a {

        @NonNull
        @KeepForSdk
        public static final a c = new a(new com.google.android.gms.common.api.internal.a(), Looper.getMainLooper());

        @NonNull
        public final com.google.android.gms.common.api.internal.a a;

        @NonNull
        public final Looper b;

        public a(com.google.android.gms.common.api.internal.a aVar, Looper looper) {
            this.a = aVar;
            this.b = looper;
        }
    }

    @KeepForSdk
    @MainThread
    public d() {
        throw null;
    }

    public d(@NonNull Context context, @Nullable Activity activity, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, a aVar2) {
        com.google.android.gms.common.internal.g.j(context, "Null context is not permitted.");
        com.google.android.gms.common.internal.g.j(aVar, "Api must not be null.");
        com.google.android.gms.common.internal.g.j(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.g.j(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = aVar;
        this.d = dVar;
        this.f = aVar2.b;
        com.google.android.gms.common.api.internal.b bVar = new com.google.android.gms.common.api.internal.b(aVar, dVar, attributionTag);
        this.e = bVar;
        this.h = new h0(this);
        com.google.android.gms.common.api.internal.g gVarG = com.google.android.gms.common.api.internal.g.g(applicationContext);
        this.j = gVarG;
        this.g = gVarG.h.getAndIncrement();
        this.i = aVar2.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.i iVarB = LifecycleCallback.b(activity);
            t tVar = (t) iVarB.W(t.class, "ConnectionlessLifecycleHelper");
            if (tVar == null) {
                Object obj = com.google.android.gms.common.h.c;
                tVar = new t(iVarB, gVarG);
            }
            tVar.f.add(bVar);
            gVarG.b(tVar);
        }
        mi1.e eVar = gVarG.n;
        eVar.sendMessage(eVar.obtainMessage(7, this));
    }

    @NonNull
    @KeepForSdk
    public final com.google.android.gms.common.internal.c.a a() {
        Account account;
        GoogleSignInAccount googleSignInAccountH;
        GoogleSignInAccount googleSignInAccountH2;
        com.google.android.gms.common.internal.c.a aVar = new com.google.android.gms.common.internal.c.a();
        com.google.android.gms.common.api.a.d dVar = this.d;
        boolean z = dVar instanceof com.google.android.gms.common.api.a.d.b;
        if (!z || (googleSignInAccountH2 = ((com.google.android.gms.common.api.a.d.b) dVar).h()) == null) {
            if (dVar instanceof com.google.android.gms.common.api.a.d.InterfaceC0024a) {
                ((com.google.android.gms.common.api.a.d.InterfaceC0024a) dVar).getClass();
            }
            account = null;
        } else {
            account = googleSignInAccountH2.getAccount();
        }
        aVar.a = account;
        Set<Scope> requestedScopes = (!z || (googleSignInAccountH = ((com.google.android.gms.common.api.a.d.b) dVar).h()) == null) ? Collections.EMPTY_SET : googleSignInAccountH.getRequestedScopes();
        if (aVar.b == null) {
            aVar.b = new androidx.collection.c();
        }
        aVar.b.addAll(requestedScopes);
        Context context = this.a;
        aVar.d = context.getClass().getName();
        aVar.c = context.getPackageName();
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public final b0 b(int i, @NonNull o oVar) {
        k0 k0Var;
        xi1.h hVar = new xi1.h();
        com.google.android.gms.common.api.internal.g gVar = this.j;
        gVar.getClass();
        int i2 = oVar.c;
        if (i2 != 0) {
            com.google.android.gms.common.api.internal.b bVar = this.e;
            if (gVar.c()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = com.google.android.gms.common.internal.h.a().a;
                boolean methodTimingTelemetryEnabled = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.getMethodInvocationTelemetryEnabled()) {
                        boolean methodTimingTelemetryEnabled2 = rootTelemetryConfiguration.getMethodTimingTelemetryEnabled();
                        d0 d0Var = (d0) gVar.j.get(bVar);
                        if (d0Var != null) {
                            Object obj = d0Var.b;
                            if (obj instanceof com.google.android.gms.common.internal.b) {
                                com.google.android.gms.common.internal.b bVar2 = (com.google.android.gms.common.internal.b) obj;
                                if (bVar2.v == null || bVar2.isConnecting()) {
                                    methodTimingTelemetryEnabled = methodTimingTelemetryEnabled2;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = k0.b(d0Var, bVar2, i2);
                                    if (connectionTelemetryConfigurationB != null) {
                                        d0Var.l++;
                                        methodTimingTelemetryEnabled = connectionTelemetryConfigurationB.getMethodTimingTelemetryEnabled();
                                    }
                                }
                            }
                        } else {
                            methodTimingTelemetryEnabled = methodTimingTelemetryEnabled2;
                        }
                    }
                    k0Var = null;
                }
                k0Var = new k0(gVar, i2, bVar, methodTimingTelemetryEnabled ? System.currentTimeMillis() : 0L, methodTimingTelemetryEnabled ? SystemClock.elapsedRealtime() : 0L);
            } else {
                k0Var = null;
            }
            if (k0Var != null) {
                b0 b0Var = hVar.a;
                final mi1.e eVar = gVar.n;
                eVar.getClass();
                b0Var.b(new Executor() { // from class: com.google.android.gms.common.api.internal.x
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        eVar.post(runnable);
                    }
                }, k0Var);
            }
        }
        m0 m0Var = new m0(new u0(i, oVar, hVar, this.i), gVar.i.get(), this);
        mi1.e eVar2 = gVar.n;
        eVar2.sendMessage(eVar2.obtainMessage(4, m0Var));
        return hVar.a;
    }
}
