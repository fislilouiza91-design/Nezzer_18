package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public abstract class b<T extends IInterface> {
    public static final Feature[] x = new Feature[0];

    @VisibleForTesting
    public v0 b;
    public final Context c;
    public final t0 d;
    public final com.google.android.gms.common.i e;
    public final f0 f;

    @Nullable
    @GuardedBy("serviceBrokerLock")
    public IGmsServiceBroker i;

    @NonNull
    @VisibleForTesting
    public c j;

    @Nullable
    @GuardedBy("lock")
    public IInterface k;

    @Nullable
    @GuardedBy("lock")
    public h0 m;

    @Nullable
    public final a o;

    @Nullable
    public final InterfaceC0025b p;
    public final int q;

    @Nullable
    public final String r;

    @Nullable
    public volatile String s;

    @Nullable
    public volatile String a = null;
    public final Object g = new Object();
    public final Object h = new Object();
    public final ArrayList l = new ArrayList();

    @GuardedBy("lock")
    public int n = 1;

    @Nullable
    public ConnectionResult t = null;
    public boolean u = false;

    @Nullable
    public volatile zzk v = null;

    @NonNull
    @VisibleForTesting
    public final AtomicInteger w = new AtomicInteger(0);

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void onConnected();

        @KeepForSdk
        void onConnectionSuspended(int i);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    @KeepForSdk
    public interface InterfaceC0025b {
        @KeepForSdk
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    @KeepForSdk
    public interface c {
        @KeepForSdk
        void a(@NonNull ConnectionResult connectionResult);
    }

    public class d implements c {
        @KeepForSdk
        public d() {
        }

        @Override // com.google.android.gms.common.internal.b.c
        public final void a(@NonNull ConnectionResult connectionResult) {
            boolean zIsSuccess = connectionResult.isSuccess();
            b bVar = b.this;
            if (zIsSuccess) {
                bVar.h(null, bVar.r());
                return;
            }
            InterfaceC0025b interfaceC0025b = bVar.p;
            if (interfaceC0025b != null) {
                interfaceC0025b.onConnectionFailed(connectionResult);
            }
        }
    }

    @KeepForSdk
    @VisibleForTesting
    public b(@NonNull Context context, @NonNull Looper looper, @NonNull t0 t0Var, @NonNull com.google.android.gms.common.i iVar, int i, @Nullable a aVar, @Nullable InterfaceC0025b interfaceC0025b, @Nullable String str) {
        g.j(context, "Context must not be null");
        this.c = context;
        g.j(looper, "Looper must not be null");
        g.j(t0Var, "Supervisor must not be null");
        this.d = t0Var;
        g.j(iVar, "API availability must not be null");
        this.e = iVar;
        this.f = new f0(this, looper);
        this.q = i;
        this.o = aVar;
        this.p = interfaceC0025b;
        this.r = str;
    }

    public static /* bridge */ /* synthetic */ void y(b bVar) {
        int i;
        int i2;
        synchronized (bVar.g) {
            i = bVar.n;
        }
        if (i == 3) {
            bVar.u = true;
            i2 = 5;
        } else {
            i2 = 4;
        }
        f0 f0Var = bVar.f;
        f0Var.sendMessage(f0Var.obtainMessage(i2, bVar.w.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean z(b bVar, int i, int i2, IInterface iInterface) {
        synchronized (bVar.g) {
            try {
                if (bVar.n != i) {
                    return false;
                }
                bVar.A(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(int i, @Nullable IInterface iInterface) {
        v0 v0Var;
        g.b((i == 4) == (iInterface != null));
        synchronized (this.g) {
            try {
                this.n = i;
                this.k = iInterface;
                if (i == 1) {
                    h0 h0Var = this.m;
                    if (h0Var != null) {
                        t0 t0Var = this.d;
                        String str = this.b.a;
                        g.i(str);
                        this.b.getClass();
                        if (this.r == null) {
                            this.c.getClass();
                        }
                        boolean z = this.b.b;
                        t0Var.getClass();
                        t0Var.c(new p0(str, z), h0Var);
                        this.m = null;
                    }
                } else if (i == 2 || i == 3) {
                    h0 h0Var2 = this.m;
                    if (h0Var2 != null && (v0Var = this.b) != null) {
                        String str2 = v0Var.a;
                        t0 t0Var2 = this.d;
                        g.i(str2);
                        this.b.getClass();
                        if (this.r == null) {
                            this.c.getClass();
                        }
                        boolean z2 = this.b.b;
                        t0Var2.getClass();
                        t0Var2.c(new p0(str2, z2), h0Var2);
                        this.w.incrementAndGet();
                    }
                    h0 h0Var3 = new h0(this, this.w.get());
                    this.m = h0Var3;
                    String strU = u();
                    boolean zW = w();
                    this.b = new v0(strU, zW);
                    if (zW && j() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.a)));
                    }
                    t0 t0Var3 = this.d;
                    String str3 = this.b.a;
                    g.i(str3);
                    this.b.getClass();
                    String name = this.r;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    if (!t0Var3.d(new p0(str3, this.b.b), h0Var3, name, null)) {
                        String str4 = this.b.a;
                        int i2 = this.w.get();
                        j0 j0Var = new j0(this, 16);
                        f0 f0Var = this.f;
                        f0Var.sendMessage(f0Var.obtainMessage(7, i2, -1, j0Var));
                    }
                } else if (i == 4) {
                    g.i(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @KeepForSdk
    public void a(@NonNull String str) {
        this.a = str;
        disconnect();
    }

    @NonNull
    @KeepForSdk
    public final String b() {
        if (!isConnected() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return "com.google.android.gms";
    }

    @KeepForSdk
    public final void c(@NonNull c cVar) {
        this.j = cVar;
        A(2, null);
    }

    @KeepForSdk
    public final boolean d() {
        return true;
    }

    @KeepForSdk
    public final void disconnect() {
        this.w.incrementAndGet();
        synchronized (this.l) {
            try {
                int size = this.l.size();
                for (int i = 0; i < size; i++) {
                    ((g0) this.l.get(i)).b();
                }
                this.l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.h) {
            this.i = null;
        }
        A(1, null);
    }

    @KeepForSdk
    public boolean e() {
        return false;
    }

    @KeepForSdk
    @WorkerThread
    public final void h(@Nullable IAccountAccessor iAccountAccessor, @NonNull Set<Scope> set) {
        Bundle bundleQ = q();
        String str = this.s;
        int i = com.google.android.gms.common.i.a;
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        int i2 = this.q;
        Feature[] featureArr = GetServiceRequest.zzb;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i2, i, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.zzf = this.c.getPackageName();
        getServiceRequest.zzi = bundleQ;
        if (set != null) {
            getServiceRequest.zzh = (Scope[]) set.toArray(new Scope[0]);
        }
        if (e()) {
            Account accountO = o();
            if (accountO == null) {
                accountO = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            getServiceRequest.zzj = accountO;
            if (iAccountAccessor != null) {
                getServiceRequest.zzg = iAccountAccessor.asBinder();
            }
        } else if (this instanceof com.google.android.gms.internal.wallet.a) {
            getServiceRequest.zzj = ((com.google.android.gms.common.internal.d) this).A;
        }
        getServiceRequest.zzk = x;
        getServiceRequest.zzl = p();
        if (x()) {
            getServiceRequest.zzo = true;
        }
        try {
            try {
                synchronized (this.h) {
                    try {
                        IGmsServiceBroker iGmsServiceBroker = this.i;
                        if (iGmsServiceBroker != null) {
                            iGmsServiceBroker.getService(new zzd(this, this.w.get()), getServiceRequest);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                int i3 = this.w.get();
                i0 i0Var = new i0(this, 8, null, null);
                f0 f0Var = this.f;
                f0Var.sendMessage(f0Var.obtainMessage(1, i3, -1, i0Var));
            }
        } catch (DeadObjectException unused2) {
            int i4 = this.w.get();
            f0 f0Var2 = this.f;
            f0Var2.sendMessage(f0Var2.obtainMessage(6, i4, 3));
        } catch (SecurityException e) {
            throw e;
        }
    }

    @KeepForSdk
    public final void i(@NonNull com.google.android.gms.common.api.internal.c0 c0Var) {
        c0Var.a.m.n.post(new com.google.android.gms.common.api.internal.b0(c0Var));
    }

    @KeepForSdk
    public final boolean isConnected() {
        boolean z;
        synchronized (this.g) {
            z = this.n == 4;
        }
        return z;
    }

    @KeepForSdk
    public final boolean isConnecting() {
        boolean z;
        synchronized (this.g) {
            int i = this.n;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @KeepForSdk
    public int j() {
        return com.google.android.gms.common.i.a;
    }

    @Nullable
    @KeepForSdk
    public final Feature[] k() {
        zzk zzkVar = this.v;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.zzb;
    }

    @Nullable
    @KeepForSdk
    public final String l() {
        return this.a;
    }

    @KeepForSdk
    public final void m() {
        int iB = this.e.b(j(), this.c);
        if (iB == 0) {
            c(new d());
            return;
        }
        A(1, null);
        this.j = new d();
        int i = this.w.get();
        f0 f0Var = this.f;
        f0Var.sendMessage(f0Var.obtainMessage(3, i, iB, null));
    }

    @Nullable
    @KeepForSdk
    public abstract T n(@NonNull IBinder iBinder);

    @Nullable
    @KeepForSdk
    public Account o() {
        return null;
    }

    @NonNull
    @KeepForSdk
    public Feature[] p() {
        return x;
    }

    @NonNull
    @KeepForSdk
    public Bundle q() {
        return new Bundle();
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> r() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    @KeepForSdk
    public final T s() throws DeadObjectException {
        T t;
        synchronized (this.g) {
            try {
                if (this.n == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                t = (T) this.k;
                g.j(t, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @NonNull
    @KeepForSdk
    public abstract String t();

    @NonNull
    @KeepForSdk
    public abstract String u();

    @Nullable
    @KeepForSdk
    public final ConnectionTelemetryConfiguration v() {
        zzk zzkVar = this.v;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.zzd;
    }

    @KeepForSdk
    public boolean w() {
        return j() >= 211700000;
    }

    @KeepForSdk
    public boolean x() {
        return this instanceof com.google.android.gms.internal.p001authapiphone.f;
    }
}
