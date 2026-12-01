package com.google.android.gms.common.api.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ShowFirstParty
@KeepForSdk
public final class g implements Handler.Callback {

    @NonNull
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status q = new Status(4, "The user must be signed in to make this API call.");
    public static final Object r = new Object();

    @Nullable
    @GuardedBy("lock")
    public static g s;
    public long a;
    public boolean b;

    @Nullable
    public TelemetryData c;

    @Nullable
    public com.google.android.gms.common.internal.service.c d;
    public final Context e;
    public final com.google.android.gms.common.h f;
    public final com.google.android.gms.common.internal.t g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;

    @Nullable
    @GuardedBy("lock")
    public t k;

    @GuardedBy("lock")
    public final androidx.collection.c l;
    public final androidx.collection.c m;

    @NotOnlyInitialized
    public final mi1.e n;
    public volatile boolean o;

    @KeepForSdk
    public g(Context context, Looper looper) {
        com.google.android.gms.common.h hVar = com.google.android.gms.common.h.d;
        this.a = Constants.TIMEOUT_PING;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = null;
        this.l = new androidx.collection.c();
        this.m = new androidx.collection.c();
        this.o = true;
        this.e = context;
        mi1.e eVar = new mi1.e(looper, this);
        Looper.getMainLooper();
        this.n = eVar;
        this.f = hVar;
        this.g = new com.google.android.gms.common.internal.t();
        PackageManager packageManager = context.getPackageManager();
        if (ei1.d.d == null) {
            ei1.d.d = Boolean.valueOf(ei1.i.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (ei1.d.d.booleanValue()) {
            this.o = false;
        }
        eVar.sendMessage(eVar.obtainMessage(6));
    }

    @KeepForSdk
    public static void a() {
        synchronized (r) {
            try {
                g gVar = s;
                if (gVar != null) {
                    gVar.i.incrementAndGet();
                    mi1.e eVar = gVar.n;
                    eVar.sendMessageAtFrontOfQueue(eVar.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status e(b bVar, ConnectionResult connectionResult) {
        return new Status(connectionResult, com.facebook.m.c("API: ", bVar.b.b, " is not available on this device. Connection failed with: ", String.valueOf(connectionResult)));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static g g(@NonNull Context context) {
        g gVar;
        synchronized (r) {
            try {
                if (s == null) {
                    Looper looper = com.google.android.gms.common.internal.e.b().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = com.google.android.gms.common.h.c;
                    s = new g(applicationContext, looper);
                }
                gVar = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public final void b(@NonNull t tVar) {
        synchronized (r) {
            try {
                if (this.k != tVar) {
                    this.k = tVar;
                    this.l.clear();
                }
                this.l.addAll(tVar.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final boolean c() {
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = com.google.android.gms.common.internal.h.a().a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.getMethodInvocationTelemetryEnabled()) {
            return false;
        }
        int i = this.g.a.get(203400000, -1);
        return i == -1 || i == 0;
    }

    @ResultIgnorabilityUnspecified
    public final boolean d(ConnectionResult connectionResult, int i) {
        PendingIntent activity;
        com.google.android.gms.common.h hVar = this.f;
        hVar.getClass();
        Context context = this.e;
        if (!gi1.a.a(context)) {
            if (connectionResult.hasResolution()) {
                activity = connectionResult.getResolution();
            } else {
                Intent intentA = hVar.a(context, connectionResult.getErrorCode(), null);
                activity = intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, com.google.android.gms.internal.common.g.a | 134217728);
            }
            if (activity != null) {
                hVar.f(context, connectionResult.getErrorCode(), PendingIntent.getActivity(context, 0, GoogleApiActivity.zaa(context, activity, i, true), mi1.d.a | 134217728));
                return true;
            }
        }
        return false;
    }

    @ResultIgnorabilityUnspecified
    @WorkerThread
    public final d0 f(com.google.android.gms.common.api.d dVar) {
        ConcurrentHashMap concurrentHashMap = this.j;
        b bVar = dVar.e;
        d0 d0Var = (d0) concurrentHashMap.get(bVar);
        if (d0Var == null) {
            d0Var = new d0(this, dVar);
            concurrentHashMap.put(bVar, d0Var);
        }
        if (d0Var.b.e()) {
            this.m.add(bVar);
        }
        d0Var.k();
        return d0Var;
    }

    public final void h(@NonNull ConnectionResult connectionResult, int i) {
        if (d(connectionResult, i)) {
            return;
        }
        mi1.e eVar = this.n;
        eVar.sendMessage(eVar.obtainMessage(5, i, 0, connectionResult));
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0333  */
    /* JADX WARN: Code duplicated, block: B:144:0x033b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0361  */
    /* JADX WARN: Code duplicated, block: B:148:0x036b  */
    @Override // android.os.Handler.Callback
    @WorkerThread
    public final boolean handleMessage(@NonNull Message message) {
        Feature[] featureArrG;
        final TelemetryData telemetryData;
        int i = message.what;
        mi1.e eVar = this.n;
        ConcurrentHashMap concurrentHashMap = this.j;
        com.google.android.gms.common.internal.j jVar = com.google.android.gms.common.internal.j.a;
        d0 d0Var = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? Constants.TIMEOUT_PING : 300000L;
                eVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    eVar.sendMessageDelayed(eVar.obtainMessage(12, (b) it.next()), this.a);
                }
                return true;
            case 2:
                ((x0) message.obj).getClass();
                throw null;
            case 3:
                for (d0 d0Var2 : concurrentHashMap.values()) {
                    com.google.android.gms.common.internal.g.c(d0Var2.m.n);
                    d0Var2.k = null;
                    d0Var2.k();
                }
                return true;
            case 4:
            case 8:
            case 13:
                m0 m0Var = (m0) message.obj;
                d0 d0VarF = (d0) concurrentHashMap.get(m0Var.c.e);
                if (d0VarF == null) {
                    d0VarF = f(m0Var.c);
                }
                boolean zE = d0VarF.b.e();
                w0 w0Var = m0Var.a;
                if (!zE || this.i.get() == m0Var.b) {
                    d0VarF.l(w0Var);
                    return true;
                }
                w0Var.a(p);
                d0VarF.o();
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                for (d0 d0Var3 : concurrentHashMap.values()) {
                    if (d0Var3.g == i2) {
                        d0Var = d0Var3;
                        if (d0Var != null) {
                            new Exception();
                            return true;
                        }
                        if (connectionResult.getErrorCode() == 13) {
                            d0Var.b(e(d0Var.c, connectionResult));
                            return true;
                        }
                        int errorCode = connectionResult.getErrorCode();
                        this.f.getClass();
                        AtomicBoolean atomicBoolean = com.google.android.gms.common.k.a;
                        d0Var.b(new Status(17, com.facebook.m.c("Error resolution was canceled by the user, original error message: ", ConnectionResult.zza(errorCode), ": ", connectionResult.getErrorMessage())));
                        return true;
                    }
                }
                if (d0Var != null) {
                    new Exception();
                    return true;
                }
                if (connectionResult.getErrorCode() == 13) {
                    d0Var.b(e(d0Var.c, connectionResult));
                    return true;
                }
                int errorCode2 = connectionResult.getErrorCode();
                this.f.getClass();
                AtomicBoolean atomicBoolean2 = com.google.android.gms.common.k.a;
                d0Var.b(new Status(17, com.facebook.m.c("Error resolution was canceled by the user, original error message: ", ConnectionResult.zza(errorCode2), ": ", connectionResult.getErrorMessage())));
                return true;
            case 6:
                Context context = this.e;
                if (context.getApplicationContext() instanceof Application) {
                    c.b((Application) context.getApplicationContext());
                    c cVar = c.e;
                    cVar.a(new y(this));
                    AtomicBoolean atomicBoolean3 = cVar.b;
                    boolean z = atomicBoolean3.get();
                    AtomicBoolean atomicBoolean4 = cVar.a;
                    if (!z) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean3.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean4.set(true);
                        }
                    }
                    if (!atomicBoolean4.get()) {
                        this.a = 300000L;
                        return true;
                    }
                }
                return true;
            case 7:
                f((com.google.android.gms.common.api.d) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    d0 d0Var4 = (d0) concurrentHashMap.get(message.obj);
                    com.google.android.gms.common.internal.g.c(d0Var4.m.n);
                    if (d0Var4.i) {
                        d0Var4.k();
                        return true;
                    }
                }
                return true;
            case 10:
                androidx.collection.c cVar2 = this.m;
                androidx.collection.g.a it2 = cVar2.iterator();
                while (true) {
                    androidx.collection.g.a aVar = it2;
                    if (!aVar.hasNext()) {
                        cVar2.clear();
                        return true;
                    }
                    d0 d0Var5 = (d0) concurrentHashMap.remove((b) aVar.next());
                    if (d0Var5 != null) {
                        d0Var5.o();
                    }
                }
                break;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    d0 d0Var6 = (d0) concurrentHashMap.get(message.obj);
                    g gVar = d0Var6.m;
                    com.google.android.gms.common.internal.g.c(gVar.n);
                    boolean z2 = d0Var6.i;
                    if (z2) {
                        if (z2) {
                            g gVar2 = d0Var6.m;
                            mi1.e eVar2 = gVar2.n;
                            b bVar = d0Var6.c;
                            eVar2.removeMessages(11, bVar);
                            gVar2.n.removeMessages(9, bVar);
                            d0Var6.i = false;
                        }
                        d0Var6.b(gVar.f.b(com.google.android.gms.common.i.a, gVar.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
                        d0Var6.b.a("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((d0) concurrentHashMap.get(message.obj)).j(true);
                    return true;
                }
                return true;
            case 14:
                ((u) message.obj).getClass();
                if (!concurrentHashMap.containsKey(null)) {
                    throw null;
                }
                ((d0) concurrentHashMap.get(null)).j(false);
                throw null;
            case 15:
                e0 e0Var = (e0) message.obj;
                if (concurrentHashMap.containsKey(e0Var.a)) {
                    d0 d0Var7 = (d0) concurrentHashMap.get(e0Var.a);
                    if (d0Var7.j.contains(e0Var) && !d0Var7.i) {
                        if (d0Var7.b.isConnected()) {
                            d0Var7.d();
                            return true;
                        }
                        d0Var7.k();
                        return true;
                    }
                }
                return true;
            case 16:
                e0 e0Var2 = (e0) message.obj;
                if (concurrentHashMap.containsKey(e0Var2.a)) {
                    d0 d0Var8 = (d0) concurrentHashMap.get(e0Var2.a);
                    if (d0Var8.j.remove(e0Var2)) {
                        g gVar3 = d0Var8.m;
                        gVar3.n.removeMessages(15, e0Var2);
                        gVar3.n.removeMessages(16, e0Var2);
                        LinkedList linkedList = d0Var8.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            Feature feature = e0Var2.b;
                            if (zHasNext) {
                                w0 w0Var2 = (w0) it3.next();
                                if ((w0Var2 instanceof j0) && (featureArrG = ((j0) w0Var2).g(d0Var8)) != null) {
                                    int length = featureArrG.length;
                                    for (int i3 = 0; i3 < length; i3++) {
                                        if (com.google.android.gms.common.internal.f.a(featureArrG[i3], feature)) {
                                            if (i3 < 0) {
                                            }
                                            arrayList.add(w0Var2);
                                        }
                                        break;
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i4 = 0; i4 < size; i4++) {
                                    w0 w0Var3 = (w0) arrayList.get(i4);
                                    linkedList.remove(w0Var3);
                                    w0Var3.b(new UnsupportedApiCallException(feature));
                                }
                            }
                        }
                    }
                }
                return true;
            case 17:
                final TelemetryData telemetryData2 = this.c;
                if (telemetryData2 != null) {
                    if (telemetryData2.zaa() > 0 || c()) {
                        if (this.d == null) {
                            this.d = new com.google.android.gms.common.internal.service.c(this.e, null, com.google.android.gms.common.internal.service.c.k, jVar, com.google.android.gms.common.api.d.a.c);
                        }
                        com.google.android.gms.common.internal.service.c cVar3 = this.d;
                        cVar3.getClass();
                        o.a aVarA = o.a();
                        aVarA.c = new Feature[]{mi1.b.a};
                        aVarA.b = false;
                        aVarA.a = new m() { // from class: com.google.android.gms.common.internal.service.a
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.google.android.gms.common.api.internal.m
                            public final void a(com.google.android.gms.common.api.a.b bVar2, h hVar) throws RemoteException {
                                com.google.android.gms.common.api.a aVar2 = c.k;
                                ((zai) ((d) bVar2).s()).zae(telemetryData2);
                                hVar.b(null);
                            }
                        };
                        cVar3.b(2, aVarA.a());
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                l0 l0Var = (l0) message.obj;
                long j = l0Var.c;
                MethodInvocation methodInvocation = l0Var.a;
                int i5 = l0Var.b;
                if (j == 0) {
                    final TelemetryData telemetryData3 = new TelemetryData(i5, Arrays.asList(methodInvocation));
                    if (this.d == null) {
                        this.d = new com.google.android.gms.common.internal.service.c(this.e, null, com.google.android.gms.common.internal.service.c.k, jVar, com.google.android.gms.common.api.d.a.c);
                    }
                    com.google.android.gms.common.internal.service.c cVar4 = this.d;
                    cVar4.getClass();
                    o.a aVarA2 = o.a();
                    aVarA2.c = new Feature[]{mi1.b.a};
                    aVarA2.b = false;
                    aVarA2.a = new m() { // from class: com.google.android.gms.common.internal.service.a
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.google.android.gms.common.api.internal.m
                        public final void a(com.google.android.gms.common.api.a.b bVar2, h hVar) throws RemoteException {
                            com.google.android.gms.common.api.a aVar2 = c.k;
                            ((zai) ((d) bVar2).s()).zae(telemetryData3);
                            hVar.b(null);
                        }
                    };
                    cVar4.b(2, aVarA2.a());
                    return true;
                }
                TelemetryData telemetryData4 = this.c;
                if (telemetryData4 != null) {
                    List listZab = telemetryData4.zab();
                    if (telemetryData4.zaa() != i5 || (listZab != null && listZab.size() >= l0Var.d)) {
                        eVar.removeMessages(17);
                        TelemetryData telemetryData5 = this.c;
                        if (telemetryData5 != null) {
                            if (telemetryData5.zaa() > 0 || c()) {
                                if (this.d == null) {
                                    telemetryData = telemetryData5;
                                    this.d = new com.google.android.gms.common.internal.service.c(this.e, null, com.google.android.gms.common.internal.service.c.k, jVar, com.google.android.gms.common.api.d.a.c);
                                } else {
                                    telemetryData = telemetryData5;
                                }
                                com.google.android.gms.common.internal.service.c cVar5 = this.d;
                                cVar5.getClass();
                                o.a aVarA3 = o.a();
                                aVarA3.c = new Feature[]{mi1.b.a};
                                aVarA3.b = false;
                                aVarA3.a = new m() { // from class: com.google.android.gms.common.internal.service.a
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // com.google.android.gms.common.api.internal.m
                                    public final void a(com.google.android.gms.common.api.a.b bVar2, h hVar) throws RemoteException {
                                        com.google.android.gms.common.api.a aVar2 = c.k;
                                        ((zai) ((d) bVar2).s()).zae(telemetryData);
                                        hVar.b(null);
                                    }
                                };
                                cVar5.b(2, aVarA3.a());
                            }
                            this.c = null;
                        }
                    } else {
                        this.c.zac(methodInvocation);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(methodInvocation);
                    this.c = new TelemetryData(i5, arrayList2);
                    eVar.sendMessageDelayed(eVar.obtainMessage(17), l0Var.c);
                    return true;
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                return false;
        }
    }
}
