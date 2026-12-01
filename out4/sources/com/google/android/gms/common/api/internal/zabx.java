package com.google.android.gms.common.api.internal;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zabx extends BroadcastReceiver {
    public final i0 a;

    @Nullable
    Context zaa;

    public zabx(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            z0 z0Var = (z0) this.a;
            b1 b1Var = z0Var.b.b;
            b1Var.c.set(null);
            mi1.e eVar = ((t) b1Var).g.n;
            eVar.sendMessage(eVar.obtainMessage(3));
            AlertDialog alertDialog = z0Var.a;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            zab();
        }
    }

    public final void zaa(Context context) {
        this.zaa = context;
    }

    public final synchronized void zab() {
        try {
            Context context = this.zaa;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.zaa = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
