package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.zzbq;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f4 implements ServiceConnection {
    public final String a;
    public final /* synthetic */ g4 b;

    public f4(g4 g4Var, String str) {
        this.b = g4Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        g4 g4Var = this.b;
        if (iBinder == null) {
            p3 p3Var = g4Var.a.i;
            x4.k(p3Var);
            p3Var.i.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbr zzbrVarZzb = zzbq.zzb(iBinder);
            if (zzbrVarZzb == null) {
                p3 p3Var2 = g4Var.a.i;
                x4.k(p3Var2);
                p3Var2.i.a("Install Referrer Service implementation was not found");
            } else {
                p3 p3Var3 = g4Var.a.i;
                x4.k(p3Var3);
                p3Var3.n.a("Install Referrer Service connected");
                v4 v4Var = g4Var.a.j;
                x4.k(v4Var);
                v4Var.o(new e4(this, zzbrVarZzb, this));
            }
        } catch (RuntimeException e) {
            p3 p3Var4 = g4Var.a.i;
            x4.k(p3Var4);
            p3Var4.i.b(e, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        p3 p3Var = this.b.a.i;
        x4.k(p3Var);
        p3Var.n.a("Install Referrer Service disconnected");
    }
}
