package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.m8;
import com.google.android.gms.measurement.internal.m9;
import com.google.android.gms.measurement.internal.n8;
import com.google.android.gms.measurement.internal.o8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzgv;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AppMeasurementService extends Service implements n8 {
    public o8 a;

    public final o8 a() {
        if (this.a == null) {
            this.a = new o8(this);
        }
        return this.a;
    }

    @Override // android.app.Service
    @Nullable
    @MainThread
    public IBinder onBind(@NonNull Intent intent) {
        o8 o8VarA = a();
        if (intent == null) {
            o8VarA.a().f.a("onBind called with null intent");
            return null;
        }
        o8VarA.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgv(m9.O(o8VarA.a), null);
        }
        o8VarA.a().i.b(action, "onBind received unknown action");
        return null;
    }

    @Override // android.app.Service
    @MainThread
    public void onCreate() {
        super.onCreate();
        p3 p3Var = x4.r(a().a, null, null).i;
        x4.k(p3Var);
        p3Var.n.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    @MainThread
    public void onDestroy() {
        p3 p3Var = x4.r(a().a, null, null).i;
        x4.k(p3Var);
        p3Var.n.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public void onRebind(@NonNull Intent intent) {
        o8 o8VarA = a();
        if (intent == null) {
            o8VarA.a().f.a("onRebind called with null intent");
            return;
        }
        o8VarA.getClass();
        o8VarA.a().n.b(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.Service
    @MainThread
    public int onStartCommand(@NonNull final Intent intent, int i, final int i2) {
        final o8 o8VarA = a();
        final p3 p3Var = x4.r(o8VarA.a, null, null).i;
        x4.k(p3Var);
        if (intent == null) {
            p3Var.i.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        p3Var.n.c(Integer.valueOf(i2), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.measurement.internal.l8
            @Override // java.lang.Runnable
            public final void run() {
                o8 o8Var = o8VarA;
                n8 n8Var = (n8) o8Var.a;
                int i3 = i2;
                if (n8Var.zzc(i3)) {
                    p3Var.n.b(Integer.valueOf(i3), "Local AppMeasurementService processed last upload request. StartId");
                    o8Var.a().n.a("Completed wakeful intent.");
                    n8Var.zza(intent);
                }
            }
        };
        m9 m9VarO = m9.O(o8VarA.a);
        m9VarO.f().o(new m8(m9VarO, runnable));
        return 2;
    }

    @Override // android.app.Service
    @MainThread
    public boolean onUnbind(@NonNull Intent intent) {
        o8 o8VarA = a();
        if (intent == null) {
            o8VarA.a().f.a("onUnbind called with null intent");
            return true;
        }
        o8VarA.getClass();
        o8VarA.a().n.b(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.n8
    public final void zza(@NonNull Intent intent) {
        WakefulBroadcastReceiver.completeWakefulIntent(intent);
    }

    @Override // com.google.android.gms.measurement.internal.n8
    public final void zzb(@NonNull JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.n8
    public final boolean zzc(int i) {
        return stopSelfResult(i);
    }
}
