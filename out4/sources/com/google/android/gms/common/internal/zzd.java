package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class zzd extends zzac {

    @Nullable
    public b a;
    public final int b;

    public zzd(@NonNull b bVar, int i) {
        this.a = bVar;
        this.b = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void onPostInitComplete(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
        g.j(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
        b bVar = this.a;
        bVar.getClass();
        i0 i0Var = new i0(bVar, i, iBinder, bundle);
        f0 f0Var = bVar.f;
        f0Var.sendMessage(f0Var.obtainMessage(1, this.b, -1, i0Var));
        this.a = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void zzb(int i, @Nullable Bundle bundle) {
        new Exception();
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void zzc(int i, @NonNull IBinder iBinder, @NonNull zzk zzkVar) {
        b bVar = this.a;
        g.j(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        g.i(zzkVar);
        bVar.v = zzkVar;
        if (bVar.x()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.zzd;
            h hVarA = h.a();
            RootTelemetryConfiguration rootTelemetryConfigurationZza = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.zza();
            synchronized (hVarA) {
                try {
                    if (rootTelemetryConfigurationZza == null) {
                        rootTelemetryConfigurationZza = h.c;
                    } else {
                        RootTelemetryConfiguration rootTelemetryConfiguration = hVarA.a;
                        if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.getVersion() < rootTelemetryConfigurationZza.getVersion()) {
                        }
                    }
                    hVarA.a = rootTelemetryConfigurationZza;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onPostInitComplete(i, iBinder, zzkVar.zza);
    }
}
