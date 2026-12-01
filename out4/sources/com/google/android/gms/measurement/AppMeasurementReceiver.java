package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.h4;
import com.google.android.gms.measurement.internal.i4;
import com.google.android.gms.measurement.internal.n3;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.x4;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements h4 {
    public i4 c;

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public BroadcastReceiver.PendingResult doGoAsync() {
        return goAsync();
    }

    @Override // com.google.android.gms.measurement.internal.h4
    @MainThread
    public void doStartService(@NonNull Context context, @NonNull Intent intent) {
        WakefulBroadcastReceiver.startWakefulService(context, intent);
    }

    @MainThread
    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.c == null) {
            this.c = new i4(this);
        }
        i4 i4Var = this.c;
        i4Var.getClass();
        p3 p3Var = x4.r(context, null, null).i;
        x4.k(p3Var);
        n3 n3Var = p3Var.i;
        if (intent == null) {
            n3Var.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        n3 n3Var2 = p3Var.n;
        n3Var2.b(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                n3Var.a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            n3Var2.a("Starting wakeful intent.");
            i4Var.a.doStartService(context, className);
        }
    }
}
