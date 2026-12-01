package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 extends e {

    @GuardedBy("connectionStatus")
    public final HashMap d = new HashMap();
    public final Context e;
    public volatile com.google.android.gms.internal.common.h f;
    public final com.google.android.gms.common.stats.b g;
    public final long h;
    public final long i;

    public t0(Context context, Looper looper) {
        s0 s0Var = new s0(this);
        this.e = context.getApplicationContext();
        com.google.android.gms.internal.common.h hVar = new com.google.android.gms.internal.common.h(looper, s0Var);
        Looper.getMainLooper();
        this.f = hVar;
        this.g = com.google.android.gms.common.stats.b.b();
        this.h = 5000L;
        this.i = 300000L;
    }

    public final void c(p0 p0Var, ServiceConnection serviceConnection) {
        g.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.d) {
            try {
                r0 r0Var = (r0) this.d.get(p0Var);
                if (r0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + p0Var.toString());
                }
                if (!r0Var.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + p0Var.toString());
                }
                r0Var.a.remove(serviceConnection);
                if (r0Var.a.isEmpty()) {
                    this.f.sendMessageDelayed(this.f.obtainMessage(0, p0Var), this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(p0 p0Var, ServiceConnection serviceConnection, String str, @Nullable Executor executor) {
        boolean z;
        synchronized (this.d) {
            try {
                r0 r0Var = (r0) this.d.get(p0Var);
                if (executor == null) {
                    executor = null;
                }
                if (r0Var == null) {
                    r0Var = new r0(this, p0Var);
                    r0Var.a.put(serviceConnection, serviceConnection);
                    r0Var.a(str, executor);
                    this.d.put(p0Var, r0Var);
                } else {
                    this.f.removeMessages(0, p0Var);
                    if (r0Var.a.containsKey(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + p0Var.toString());
                    }
                    r0Var.a.put(serviceConnection, serviceConnection);
                    int i = r0Var.b;
                    if (i == 1) {
                        serviceConnection.onServiceConnected(r0Var.f, r0Var.d);
                    } else if (i == 2) {
                        r0Var.a(str, executor);
                    }
                }
                z = r0Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
