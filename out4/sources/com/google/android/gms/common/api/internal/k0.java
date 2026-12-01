package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.alipay.mobile.common.rpc.RpcException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0 implements xi1.c {
    public final g a;
    public final int b;
    public final b c;
    public final long d;
    public final long e;

    @VisibleForTesting
    public k0(g gVar, int i, b bVar, long j, long j2) {
        this.a = gVar;
        this.b = i;
        this.c = bVar;
        this.d = j;
        this.e = j2;
    }

    @Nullable
    public static ConnectionTelemetryConfiguration b(d0 d0Var, com.google.android.gms.common.internal.b bVar, int i) {
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationV = bVar.v();
        if (connectionTelemetryConfigurationV != null && connectionTelemetryConfigurationV.getMethodInvocationTelemetryEnabled()) {
            int[] methodInvocationMethodKeyAllowlist = connectionTelemetryConfigurationV.getMethodInvocationMethodKeyAllowlist();
            int i2 = 0;
            if (methodInvocationMethodKeyAllowlist == null) {
                int[] methodInvocationMethodKeyDisallowlist = connectionTelemetryConfigurationV.getMethodInvocationMethodKeyDisallowlist();
                if (methodInvocationMethodKeyDisallowlist != null) {
                    while (i2 < methodInvocationMethodKeyDisallowlist.length) {
                        if (methodInvocationMethodKeyDisallowlist[i2] == i) {
                            return null;
                        }
                        i2++;
                    }
                }
            } else {
                while (i2 < methodInvocationMethodKeyAllowlist.length) {
                    if (methodInvocationMethodKeyAllowlist[i2] != i) {
                        i2++;
                    }
                }
            }
            if (d0Var.l < connectionTelemetryConfigurationV.getMaxMethodInvocationsLogged()) {
                return connectionTelemetryConfigurationV;
            }
        }
        return null;
    }

    @Override // xi1.c
    @WorkerThread
    public final void a(@NonNull xi1.g gVar) {
        int version;
        int i;
        int i2;
        int i3;
        int errorCode;
        long j;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        g gVar2 = this.a;
        if (gVar2.c()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = com.google.android.gms.common.internal.h.a().a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.getMethodInvocationTelemetryEnabled()) {
                d0 d0Var = (d0) gVar2.j.get(this.c);
                if (d0Var != null) {
                    Object obj = d0Var.b;
                    if (obj instanceof com.google.android.gms.common.internal.b) {
                        com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) obj;
                        long j2 = this.d;
                        boolean methodTimingTelemetryEnabled = j2 > 0;
                        int i4 = bVar.q;
                        if (rootTelemetryConfiguration != null) {
                            methodTimingTelemetryEnabled &= rootTelemetryConfiguration.getMethodTimingTelemetryEnabled();
                            int batchPeriodMillis = rootTelemetryConfiguration.getBatchPeriodMillis();
                            int maxMethodInvocationsInBatch = rootTelemetryConfiguration.getMaxMethodInvocationsInBatch();
                            version = rootTelemetryConfiguration.getVersion();
                            if (bVar.v != null && !bVar.isConnecting()) {
                                ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(d0Var, bVar, this.b);
                                if (connectionTelemetryConfigurationB == null) {
                                    return;
                                }
                                boolean z = connectionTelemetryConfigurationB.getMethodTimingTelemetryEnabled() && j2 > 0;
                                maxMethodInvocationsInBatch = connectionTelemetryConfigurationB.getMaxMethodInvocationsLogged();
                                methodTimingTelemetryEnabled = z;
                            }
                            i = batchPeriodMillis;
                            i2 = maxMethodInvocationsInBatch;
                        } else {
                            version = 0;
                            i = RpcException.ErrorCode.SERVER_UNKNOWERROR;
                            i2 = 100;
                        }
                        if (gVar.o()) {
                            i3 = 0;
                            errorCode = 0;
                        } else {
                            if (gVar.m()) {
                                i3 = 100;
                            } else {
                                Exception excJ = gVar.j();
                                if (excJ instanceof ApiException) {
                                    Status status = ((ApiException) excJ).getStatus();
                                    int statusCode = status.getStatusCode();
                                    ConnectionResult connectionResult = status.getConnectionResult();
                                    if (connectionResult == null) {
                                        i3 = statusCode;
                                    } else {
                                        errorCode = connectionResult.getErrorCode();
                                        i3 = statusCode;
                                    }
                                } else {
                                    i3 = 101;
                                }
                            }
                            errorCode = -1;
                        }
                        if (methodTimingTelemetryEnabled) {
                            j = j2;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.e);
                        } else {
                            j = 0;
                            jCurrentTimeMillis = 0;
                            iElapsedRealtime = -1;
                        }
                        l0 l0Var = new l0(new MethodInvocation(this.b, i3, errorCode, j, jCurrentTimeMillis, null, null, i4, iElapsedRealtime), version, i, i2);
                        mi1.e eVar = gVar2.n;
                        eVar.sendMessage(eVar.obtainMessage(18, l0Var));
                    }
                }
            }
        }
    }
}
