package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b1 extends LifecycleCallback implements DialogInterface.OnCancelListener {
    public volatile boolean b;
    public final AtomicReference c;
    public final mi1.e d;
    public final com.google.android.gms.common.h e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    public b1(i iVar) {
        super(iVar);
        com.google.android.gms.common.h hVar = com.google.android.gms.common.h.d;
        this.c = new AtomicReference(null);
        this.d = new mi1.e(Looper.getMainLooper());
        this.e = hVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void c(int i, int i2, Intent intent) {
        AtomicReference atomicReference = this.c;
        y0 y0Var = (y0) atomicReference.get();
        if (i != 1) {
            if (i == 2) {
                int iB = this.e.b(com.google.android.gms.common.i.a, a());
                if (iB == 0) {
                    atomicReference.set(null);
                    mi1.e eVar = ((t) this).g.n;
                    eVar.sendMessage(eVar.obtainMessage(3));
                    return;
                } else {
                    if (y0Var == null) {
                        return;
                    }
                    if (y0Var.b.getErrorCode() == 18 && iB == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            atomicReference.set(null);
            mi1.e eVar2 = ((t) this).g.n;
            eVar2.sendMessage(eVar2.obtainMessage(3));
            return;
        } else if (i2 == 0) {
            if (y0Var != null) {
                i(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, y0Var.b.toString()), y0Var.a);
                return;
            }
            return;
        }
        if (y0Var != null) {
            i(y0Var.b, y0Var.a);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void d(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.c.set(bundle.getBoolean("resolving_error", false) ? new y0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        y0 y0Var = (y0) this.c.get();
        if (y0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", y0Var.a);
        ConnectionResult connectionResult = y0Var.b;
        bundle.putInt("failed_status", connectionResult.getErrorCode());
        bundle.putParcelable("failed_resolution", connectionResult.getResolution());
    }

    public final void i(ConnectionResult connectionResult, int i) {
        this.c.set(null);
        ((t) this).g.h(connectionResult, i);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null);
        y0 y0Var = (y0) this.c.get();
        i(connectionResult, y0Var == null ? -1 : y0Var.a);
    }
}
