package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r {

    @Nullable
    @GuardedBy("MessengerIpcClient.class")
    public static r e;
    public final Context a;
    public final ScheduledExecutorService b;

    @GuardedBy("this")
    public m c = new m(this);

    @GuardedBy("this")
    public int d = 1;

    @VisibleForTesting
    public r(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized r a(Context context) {
        try {
            if (e == null) {
                e = new r(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new fi1.a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public final synchronized int b() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    public final synchronized b0 c(p pVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                new StringBuilder(String.valueOf(pVar).length() + 9);
            }
            if (!this.c.d(pVar)) {
                m mVar = new m(this);
                this.c = mVar;
                mVar.d(pVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pVar.b.a;
    }
}
