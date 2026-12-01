package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.aliexpress.w.library.widget.CodeInputView;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.Nullable;
import mk1.e;
import uk1.k;
import uk1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    public final long a;
    public final PowerManager.WakeLock b;
    public final FirebaseInstanceId c;

    @VisibleForTesting
    public final ThreadPoolExecutor d = e.b.c();

    @VisibleForTesting
    public static class a extends BroadcastReceiver {

        @Nullable
        public b a;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            b bVar = this.a;
            if (bVar == null) {
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) bVar.a().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return;
            }
            com.google.firebase.iid.a aVar = FirebaseInstanceId.j;
            b bVar2 = this.a;
            bVar2.c.getClass();
            FirebaseInstanceId.e(bVar2, 0L);
            this.a.a().unregisterReceiver(this);
            this.a = null;
        }
    }

    @VisibleForTesting
    public b(FirebaseInstanceId firebaseInstanceId, long j) {
        this.c = firebaseInstanceId;
        this.a = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public final Context a() {
        e eVar = this.c.b;
        eVar.a();
        return eVar.a;
    }

    @VisibleForTesting
    public final boolean b() throws IOException {
        FirebaseInstanceId firebaseInstanceId = this.c;
        if (!firebaseInstanceId.m(firebaseInstanceId.i(k.c(firebaseInstanceId.b), CodeInputView.MASK_TEXT))) {
            return true;
        }
        try {
            return firebaseInstanceId.c() != null;
        } catch (IOException e) {
            String message = e.getMessage();
            if ("SERVICE_NOT_AVAILABLE".equals(message) || "INTERNAL_SERVER_ERROR".equals(message) || "InternalServerError".equals(message)) {
                new StringBuilder(String.valueOf(e.getMessage()).length() + 52);
                return false;
            }
            if (e.getMessage() != null) {
                throw e;
            }
        } catch (SecurityException unused) {
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        boolean z;
        FirebaseInstanceId firebaseInstanceId = this.c;
        boolean zC = q.a().c(a());
        PowerManager.WakeLock wakeLock = this.b;
        if (zC) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseInstanceId) {
                    z = true;
                    firebaseInstanceId.g = true;
                }
                if (!firebaseInstanceId.j()) {
                    firebaseInstanceId.k(false);
                    if (q.a().c(a())) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (q.a().b(a())) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) a().getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        z = false;
                    }
                    if (!z) {
                        a aVar = new a();
                        aVar.a = this;
                        com.google.firebase.iid.a aVar2 = FirebaseInstanceId.j;
                        aVar.a.a().registerReceiver(aVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        if (q.a().c(a())) {
                            wakeLock.release();
                            return;
                        }
                        return;
                    }
                }
                if (b()) {
                    firebaseInstanceId.k(false);
                } else {
                    firebaseInstanceId.l(this.a);
                }
                if (q.a().c(a())) {
                    wakeLock.release();
                }
            } catch (IOException e) {
                new StringBuilder(String.valueOf(e.getMessage()).length() + 93);
                firebaseInstanceId.k(false);
                if (q.a().c(a())) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th) {
            if (q.a().c(a())) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
