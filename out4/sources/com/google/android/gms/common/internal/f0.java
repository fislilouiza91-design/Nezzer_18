package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 extends com.google.android.gms.internal.common.h {
    public final /* synthetic */ b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(b bVar, Looper looper) {
        super(looper);
        this.a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x014c  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.a.w.get() != message.arg1) {
            int i = message.what;
            if (i == 2 || i == 1 || i == 7) {
                g0 g0Var = (g0) message.obj;
                g0Var.getClass();
                g0Var.c();
                return;
            }
            return;
        }
        int i2 = message.what;
        if (i2 != 1 && i2 != 7) {
            if (i2 == 4) {
                this.a.getClass();
            } else if (i2 == 5) {
            }
            if (!this.a.isConnecting()) {
                g0 g0Var2 = (g0) message.obj;
                g0Var2.getClass();
                g0Var2.c();
                return;
            }
        } else if (!this.a.isConnecting()) {
            g0 g0Var3 = (g0) message.obj;
            g0Var3.getClass();
            g0Var3.c();
            return;
        }
        int i3 = message.what;
        if (i3 == 4) {
            this.a.t = new ConnectionResult(message.arg2);
            b bVar = this.a;
            if (!bVar.u && !TextUtils.isEmpty(bVar.t()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(bVar.t());
                    b bVar2 = this.a;
                    if (!bVar2.u) {
                        bVar2.A(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            ConnectionResult connectionResult = this.a.t;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8);
            }
            this.a.j.a(connectionResult);
            this.a.getClass();
            connectionResult.getErrorCode();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 5) {
            ConnectionResult connectionResult2 = this.a.t;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8);
            }
            this.a.j.a(connectionResult2);
            this.a.getClass();
            connectionResult2.getErrorCode();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.a.j.a(connectionResult3);
            this.a.getClass();
            connectionResult3.getErrorCode();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 6) {
            this.a.A(5, null);
            b.a aVar = this.a.o;
            if (aVar != null) {
                aVar.onConnectionSuspended(message.arg2);
            }
            this.a.getClass();
            System.currentTimeMillis();
            b.z(this.a, 5, 1, null);
            return;
        }
        if (i3 == 2 && !this.a.isConnected()) {
            g0 g0Var4 = (g0) message.obj;
            g0Var4.getClass();
            g0Var4.c();
            return;
        }
        int i4 = message.what;
        if (i4 != 2 && i4 != 1 && i4 != 7) {
            new Exception();
            return;
        }
        g0 g0Var5 = (g0) message.obj;
        synchronized (g0Var5) {
            try {
                bool = g0Var5.a;
                if (g0Var5.b) {
                    g0Var5.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            g0Var5.a();
        }
        synchronized (g0Var5) {
            g0Var5.b = true;
        }
        g0Var5.c();
    }
}
