package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.m8;
import com.google.android.gms.measurement.internal.m9;
import com.google.android.gms.measurement.internal.n8;
import com.google.android.gms.measurement.internal.o8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.x4;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements n8 {
    public o8 a;

    public final o8 a() {
        if (this.a == null) {
            this.a = new o8(this);
        }
        return this.a;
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

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull final JobParameters jobParameters) {
        final o8 o8VarA = a();
        final p3 p3Var = x4.r(o8VarA.a, null, null).i;
        x4.k(p3Var);
        String string = jobParameters.getExtras().getString("action");
        p3Var.n.b(string, "Local AppMeasurementJobService called. action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.measurement.internal.k8
            @Override // java.lang.Runnable
            public final void run() {
                o8 o8Var = o8VarA;
                p3Var.n.a("AppMeasurementJobService processed last upload request.");
                ((n8) o8Var.a).zzb(jobParameters, false);
            }
        };
        m9 m9VarO = m9.O(o8VarA.a);
        m9VarO.f().o(new m8(m9VarO, runnable));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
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
    }

    @Override // com.google.android.gms.measurement.internal.n8
    @TargetApi(24)
    public final void zzb(@NonNull JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    @Override // com.google.android.gms.measurement.internal.n8
    public final boolean zzc(int i) {
        throw new UnsupportedOperationException();
    }
}
