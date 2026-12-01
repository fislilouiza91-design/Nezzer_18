package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class f8 implements ServiceConnection, com.google.android.gms.common.internal.b.a, com.google.android.gms.common.internal.b.InterfaceC0025b {
    public volatile boolean a;
    public volatile l3 b;
    public final /* synthetic */ g8 c;

    public f8(g8 g8Var) {
        this.c = g8Var;
    }

    @WorkerThread
    public final void a() throws Throwable {
        this.c.g();
        Context context = this.c.a.a;
        synchronized (this) {
            try {
                try {
                    if (this.a) {
                        p3 p3Var = this.c.a.i;
                        x4.k(p3Var);
                        p3Var.n.a("Connection attempt already in progress");
                    } else {
                        if (this.b != null && (this.b.isConnecting() || this.b.isConnected())) {
                            p3 p3Var2 = this.c.a.i;
                            x4.k(p3Var2);
                            p3Var2.n.a("Already awaiting connection attempt");
                            return;
                        }
                        this.b = new l3(context, Looper.getMainLooper(), com.google.android.gms.common.internal.e.a(context), com.google.android.gms.common.i.b, 93, this, this, null);
                        p3 p3Var3 = this.c.a.i;
                        x4.k(p3Var3);
                        p3Var3.n.a("Connecting to remote service");
                        this.a = true;
                        com.google.android.gms.common.internal.g.i(this.b);
                        this.b.m();
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b.a
    @MainThread
    public final void onConnected() {
        com.google.android.gms.common.internal.g.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.g.i(this.b);
                zzej zzejVar = (zzej) this.b.s();
                v4 v4Var = this.c.a.j;
                x4.k(v4Var);
                v4Var.o(new c8(this, zzejVar));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0025b
    @MainThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.g.d("MeasurementServiceConnection.onConnectionFailed");
        p3 p3Var = this.c.a.i;
        if (p3Var == null || !p3Var.b) {
            p3Var = null;
        }
        if (p3Var != null) {
            p3Var.i.b(connectionResult, "Service connection failed");
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        v4 v4Var = this.c.a.j;
        x4.k(v4Var);
        v4Var.o(new e8(this, 0));
    }

    @Override // com.google.android.gms.common.internal.b.a
    @MainThread
    public final void onConnectionSuspended(int i) {
        com.google.android.gms.common.internal.g.d("MeasurementServiceConnection.onConnectionSuspended");
        g8 g8Var = this.c;
        p3 p3Var = g8Var.a.i;
        x4.k(p3Var);
        p3Var.m.a("Service connection suspended");
        v4 v4Var = g8Var.a.j;
        x4.k(v4Var);
        v4Var.o(new d8(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.g.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                p3 p3Var = this.c.a.i;
                x4.k(p3Var);
                p3Var.f.a("Service connected with null binder");
                return;
            }
            zzej zzehVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzehVar = iInterfaceQueryLocalInterface instanceof zzej ? (zzej) iInterfaceQueryLocalInterface : new zzeh(iBinder);
                    p3 p3Var2 = this.c.a.i;
                    x4.k(p3Var2);
                    p3Var2.n.a("Bound to IMeasurementService interface");
                } else {
                    p3 p3Var3 = this.c.a.i;
                    x4.k(p3Var3);
                    p3Var3.f.b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                p3 p3Var4 = this.c.a.i;
                x4.k(p3Var4);
                p3Var4.f.a("Service connect failed to get IMeasurementService");
            }
            if (zzehVar == null) {
                this.a = false;
                try {
                    com.google.android.gms.common.stats.b bVarB = com.google.android.gms.common.stats.b.b();
                    g8 g8Var = this.c;
                    bVarB.c(g8Var.a.a, g8Var.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                v4 v4Var = this.c.a.j;
                x4.k(v4Var);
                v4Var.o(new a8(this, zzehVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.g.d("MeasurementServiceConnection.onServiceDisconnected");
        g8 g8Var = this.c;
        p3 p3Var = g8Var.a.i;
        x4.k(p3Var);
        p3Var.m.a("Service disconnected");
        v4 v4Var = g8Var.a.j;
        x4.k(v4Var);
        v4Var.o(new b8(this, componentName));
    }
}
