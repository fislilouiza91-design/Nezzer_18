package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcb;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.internal.measurement.zzck;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzcb {

    @VisibleForTesting
    x4 zza = null;

    @GuardedBy("listenerMap")
    public final androidx.collection.a a = new androidx.collection.a();

    @EnsuresNonNull({"scion"})
    public final void a() {
        if (this.zza == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public final void b(String str, zzcf zzcfVar) {
        a();
        s9 s9Var = this.zza.l;
        x4.i(s9Var);
        s9Var.E(str, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(@NonNull String str, long j) throws RemoteException {
        a();
        this.zza.m().h(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.k(bundle, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.h();
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new com.google.android.gms.cloudmessaging.l(z6Var, (Boolean) null));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(@NonNull String str, long j) throws RemoteException {
        a();
        this.zza.m().i(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(zzcf zzcfVar) throws RemoteException {
        a();
        s9 s9Var = this.zza.l;
        x4.i(s9Var);
        long jJ0 = s9Var.j0();
        a();
        s9 s9Var2 = this.zza.l;
        x4.i(s9Var2);
        s9Var2.D(zzcfVar, jJ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(zzcf zzcfVar) throws RemoteException {
        a();
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        v4Var.o(new q6(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        b(z6Var.z(), zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) throws RemoteException {
        a();
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        v4Var.o(new t9(this, zzcfVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        l7 l7Var = z6Var.a.o;
        x4.j(l7Var);
        f7 f7Var = l7Var.c;
        b(f7Var != null ? f7Var.b : null, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        l7 l7Var = z6Var.a.o;
        x4.j(l7Var);
        f7 f7Var = l7Var.c;
        b(f7Var != null ? f7Var.a : null, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        x4 x4Var = z6Var.a;
        String strB = x4Var.b;
        if (strB == null) {
            try {
                strB = t0.b(x4Var.a, x4Var.s);
            } catch (IllegalStateException e) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.b(e, "getGoogleAppId failed with exception");
                strB = null;
            }
        }
        b(strB, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String str, zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        com.google.android.gms.common.internal.g.e(str);
        z6Var.a.getClass();
        a();
        s9 s9Var = this.zza.l;
        x4.i(s9Var);
        s9Var.C(zzcfVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getSessionId(zzcf zzcfVar) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new o6(z6Var, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(zzcf zzcfVar, int i) throws RemoteException {
        a();
        if (i == 0) {
            s9 s9Var = this.zza.l;
            x4.i(s9Var);
            z6 z6Var = this.zza.p;
            x4.j(z6Var);
            AtomicReference atomicReference = new AtomicReference();
            v4 v4Var = z6Var.a.j;
            x4.k(v4Var);
            s9Var.E((String) v4Var.l(atomicReference, 15000L, "String test flag value", new r6(z6Var, atomicReference)), zzcfVar);
            return;
        }
        if (i == 1) {
            s9 s9Var2 = this.zza.l;
            x4.i(s9Var2);
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            v4 v4Var2 = z6Var2.a.j;
            x4.k(v4Var2);
            s9Var2.D(zzcfVar, ((Long) v4Var2.l(atomicReference2, 15000L, "long test flag value", new s6(z6Var2, atomicReference2))).longValue());
            return;
        }
        if (i == 2) {
            s9 s9Var3 = this.zza.l;
            x4.i(s9Var3);
            z6 z6Var3 = this.zza.p;
            x4.j(z6Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            v4 v4Var3 = z6Var3.a.j;
            x4.k(v4Var3);
            double dDoubleValue = ((Double) v4Var3.l(atomicReference3, 15000L, "double test flag value", new com.google.android.gms.cloudmessaging.k(z6Var3, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                zzcfVar.zze(bundle);
                return;
            } catch (RemoteException e) {
                p3 p3Var = s9Var3.a.i;
                x4.k(p3Var);
                p3Var.i.b(e, "Error returning double value to wrapper");
                return;
            }
        }
        if (i == 3) {
            s9 s9Var4 = this.zza.l;
            x4.i(s9Var4);
            z6 z6Var4 = this.zza.p;
            x4.j(z6Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            v4 v4Var4 = z6Var4.a.j;
            x4.k(v4Var4);
            s9Var4.C(zzcfVar, ((Integer) v4Var4.l(atomicReference4, 15000L, "int test flag value", new t6(z6Var4, atomicReference4))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        s9 s9Var5 = this.zza.l;
        x4.i(s9Var5);
        z6 z6Var5 = this.zza.p;
        x4.j(z6Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        v4 v4Var5 = z6Var5.a.j;
        x4.k(v4Var5);
        s9Var5.y(zzcfVar, ((Boolean) v4Var5.l(atomicReference5, 15000L, "boolean test flag value", new m6(z6Var5, atomicReference5))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String str, String str2, boolean z, zzcf zzcfVar) throws RemoteException {
        a();
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        v4Var.o(new h8(this, zzcfVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(@NonNull Map map) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(IObjectWrapper iObjectWrapper, zzcl zzclVar, long j) throws RemoteException {
        x4 x4Var = this.zza;
        if (x4Var == null) {
            Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
            com.google.android.gms.common.internal.g.i(context);
            this.zza = x4.r(context, zzclVar, Long.valueOf(j));
        } else {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.i.a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(zzcf zzcfVar) throws RemoteException {
        a();
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        v4Var.o(new u9(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.m(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j) throws RemoteException {
        a();
        com.google.android.gms.common.internal.g.e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        zzau zzauVar = new zzau(str2, new zzas(bundle), "app", j);
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        v4Var.o(new m7(this, zzcfVar, zzauVar, str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int i, @NonNull String str, @NonNull IObjectWrapper iObjectWrapper, @NonNull IObjectWrapper iObjectWrapper2, @NonNull IObjectWrapper iObjectWrapper3) throws RemoteException {
        a();
        Object objUnwrap = iObjectWrapper == null ? null : ObjectWrapper.unwrap(iObjectWrapper);
        Object objUnwrap2 = iObjectWrapper2 == null ? null : ObjectWrapper.unwrap(iObjectWrapper2);
        Object objUnwrap3 = iObjectWrapper3 != null ? ObjectWrapper.unwrap(iObjectWrapper3) : null;
        p3 p3Var = this.zza.i;
        x4.k(p3Var);
        p3Var.s(i, true, false, str, objUnwrap, objUnwrap2, objUnwrap3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(@NonNull IObjectWrapper iObjectWrapper, @NonNull Bundle bundle, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        y6 y6Var = z6Var.c;
        if (y6Var != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
            y6Var.onActivityCreated((Activity) ObjectWrapper.unwrap(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        y6 y6Var = z6Var.c;
        if (y6Var != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
            y6Var.onActivityDestroyed((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        y6 y6Var = z6Var.c;
        if (y6Var != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
            y6Var.onActivityPaused((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        y6 y6Var = z6Var.c;
        if (y6Var != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
            y6Var.onActivityResumed((Activity) ObjectWrapper.unwrap(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        y6 y6Var = z6Var.c;
        Bundle bundle = new Bundle();
        if (y6Var != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
            y6Var.onActivitySaveInstanceState((Activity) ObjectWrapper.unwrap(iObjectWrapper), bundle);
        }
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e) {
            p3 p3Var = this.zza.i;
            x4.k(p3Var);
            p3Var.i.b(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        if (z6Var.c != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(@NonNull IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        if (z6Var.c != null) {
            z6 z6Var2 = this.zza.p;
            x4.j(z6Var2);
            z6Var2.l();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle bundle, zzcf zzcfVar, long j) throws RemoteException {
        a();
        zzcfVar.zze(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        Object w9Var;
        a();
        synchronized (this.a) {
            try {
                w9Var = (y5) this.a.get(Integer.valueOf(zzciVar.zzd()));
                if (w9Var == null) {
                    w9Var = new w9(this, zzciVar);
                    this.a.put(Integer.valueOf(zzciVar.zzd()), w9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.h();
        if (z6Var.e.add(w9Var)) {
            return;
        }
        p3 p3Var = z6Var.a.i;
        x4.k(p3Var);
        p3Var.i.a("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.g.set(null);
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new i6(z6Var, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j) throws RemoteException {
        a();
        if (bundle == null) {
            p3 p3Var = this.zza.i;
            x4.k(p3Var);
            p3Var.f.a("Conditional user property must not be null");
        } else {
            z6 z6Var = this.zza.p;
            x4.j(z6Var);
            z6Var.r(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(@NonNull final Bundle bundle, final long j) throws RemoteException {
        a();
        final z6 z6Var = this.zza.p;
        x4.j(z6Var);
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.p(new Runnable() { // from class: com.google.android.gms.measurement.internal.b6
            @Override // java.lang.Runnable
            public final void run() {
                z6 z6Var2 = z6Var;
                if (TextUtils.isEmpty(z6Var2.a.o().l())) {
                    z6Var2.t(bundle, 0, j);
                    return;
                }
                p3 p3Var = z6Var2.a.i;
                x4.k(p3Var);
                p3Var.k.a("Using developer consent only; google app id found");
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(@NonNull Bundle bundle, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.t(bundle, -20, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r0 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bf, code lost:
    
        if (r0 <= 100) goto L39;
     */
    @Override // com.google.android.gms.internal.measurement.zzcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreen(@androidx.annotation.NonNull com.google.android.gms.dynamic.IObjectWrapper r3, @androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, long r6) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreen(com.google.android.gms.dynamic.IObjectWrapper, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.h();
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new w6(z6Var, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new l(z6Var, bundle2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setEventInterceptor(zzci zzciVar) throws RemoteException {
        a();
        v9 v9Var = new v9(this, zzciVar);
        v4 v4Var = this.zza.j;
        x4.k(v4Var);
        if (!v4Var.q()) {
            v4 v4Var2 = this.zza.j;
            x4.k(v4Var2);
            v4Var2.o(new h9(this, v9Var));
            return;
        }
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.g();
        z6Var.h();
        x5 x5Var = z6Var.d;
        if (v9Var != x5Var) {
            com.google.android.gms.common.internal.g.k("EventInterceptor already set.", x5Var == null);
        }
        z6Var.d = v9Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(zzck zzckVar) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        z6Var.h();
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new com.google.android.gms.cloudmessaging.l(z6Var, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long j) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        a();
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        v4 v4Var = z6Var.a.j;
        x4.k(v4Var);
        v4Var.o(new f6(z6Var, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(@NonNull final String str, long j) throws RemoteException {
        a();
        final z6 z6Var = this.zza.p;
        x4.j(z6Var);
        x4 x4Var = z6Var.a;
        if (str != null && TextUtils.isEmpty(str)) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.i.a("User ID must be non-empty or null");
        } else {
            v4 v4Var = x4Var.j;
            x4.k(v4Var);
            v4Var.o(new Runnable() { // from class: com.google.android.gms.measurement.internal.c6
                @Override // java.lang.Runnable
                public final void run() {
                    z6 z6Var2 = z6Var;
                    h3 h3VarO = z6Var2.a.o();
                    String str2 = h3VarO.p;
                    String str3 = str;
                    boolean z = false;
                    if (str2 != null && !str2.equals(str3)) {
                        z = true;
                    }
                    h3VarO.p = str3;
                    if (z) {
                        z6Var2.a.o().m();
                    }
                }
            });
            z6Var.v(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull IObjectWrapper iObjectWrapper, boolean z, long j) throws RemoteException {
        a();
        Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.v(str, str2, objUnwrap, z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        Object w9Var;
        a();
        synchronized (this.a) {
            w9Var = (y5) this.a.remove(Integer.valueOf(zzciVar.zzd()));
        }
        if (w9Var == null) {
            w9Var = new w9(this, zzciVar);
        }
        z6 z6Var = this.zza.p;
        x4.j(z6Var);
        z6Var.h();
        if (z6Var.e.remove(w9Var)) {
            return;
        }
        p3 p3Var = z6Var.a.i;
        x4.k(p3Var);
        p3Var.i.a("OnEventListener had not been registered");
    }
}
