package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x3 extends BroadcastReceiver {
    public final m9 a;
    public boolean b;
    public boolean c;

    public x3(m9 m9Var) {
        com.google.android.gms.common.internal.g.i(m9Var);
        this.a = m9Var;
    }

    @WorkerThread
    public final void a() {
        m9 m9Var = this.a;
        m9Var.g();
        m9Var.f().g();
        m9Var.f().g();
        if (this.b) {
            m9Var.d().n.a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                m9Var.l.a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                m9Var.d().f.b(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        m9 m9Var = this.a;
        m9Var.g();
        String action = intent.getAction();
        m9Var.d().n.b(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            m9Var.d().i.b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        u3 u3Var = m9Var.b;
        m9.I(u3Var);
        boolean zK = u3Var.k();
        if (this.c != zK) {
            this.c = zK;
            m9Var.f().o(new w3(this, zK));
        }
    }
}
