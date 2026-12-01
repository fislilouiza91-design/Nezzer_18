package com.google.android.gms.internal.auth;

import android.os.Build;
import android.os.StrictMode;
import android.os.UserManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 implements c0 {

    @GuardedBy("SharedPreferencesLoader.class")
    public static final androidx.collection.a a = new androidx.collection.a();

    @Nullable
    public static r0 a() {
        r0 r0Var;
        UserManager userManager = w.a;
        if (Build.VERSION.SDK_INT >= 24) {
            throw null;
        }
        synchronized (r0.class) {
            try {
                r0Var = (r0) a.get(null);
                if (r0Var == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return r0Var;
    }

    public static synchronized void b() {
        androidx.collection.a aVar = a;
        Iterator it = aVar.values().iterator();
        if (it.hasNext()) {
            ((r0) it.next()).getClass();
            throw null;
        }
        aVar.clear();
    }

    @Override // com.google.android.gms.internal.auth.c0
    @Nullable
    public final Object zzb(String str) {
        throw null;
    }
}
