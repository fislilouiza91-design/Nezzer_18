package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j8 extends c9 {
    public final HashMap d;
    public final a4 e;
    public final a4 f;
    public final a4 g;
    public final a4 h;
    public final a4 i;

    public j8(m9 m9Var) {
        super(m9Var);
        this.d = new HashMap();
        d4 d4Var = this.a.h;
        x4.i(d4Var);
        this.e = new a4(d4Var, "last_delete_stale", 0L);
        d4 d4Var2 = this.a.h;
        x4.i(d4Var2);
        this.f = new a4(d4Var2, "backoff", 0L);
        d4 d4Var3 = this.a.h;
        x4.i(d4Var3);
        this.g = new a4(d4Var3, "last_upload", 0L);
        d4 d4Var4 = this.a.h;
        x4.i(d4Var4);
        this.h = new a4(d4Var4, "last_upload_attempt", 0L);
        d4 d4Var5 = this.a.h;
        x4.i(d4Var5);
        this.i = new a4(d4Var5, "midnight_offset", 0L);
    }

    @WorkerThread
    @Deprecated
    public final Pair k(String str) {
        i8 i8Var;
        xh1.a.C0142a c0142aA;
        g();
        x4 x4Var = this.a;
        x4Var.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.d;
        i8 i8Var2 = (i8) map.get(str);
        if (i8Var2 != null && jElapsedRealtime < i8Var2.c) {
            return new Pair(i8Var2.a, Boolean.valueOf(i8Var2.b));
        }
        f3 f3Var = g3.b;
        f fVar = x4Var.g;
        long jL = fVar.l(str, f3Var) + jElapsedRealtime;
        try {
            long jL2 = fVar.l(str, g3.c);
            Context context = x4Var.a;
            if (jL2 > 0) {
                try {
                    c0142aA = xh1.a.a(context);
                } catch (PackageManager.NameNotFoundException unused) {
                    if (i8Var2 != null && jElapsedRealtime < i8Var2.c + jL2) {
                        return new Pair(i8Var2.a, Boolean.valueOf(i8Var2.b));
                    }
                    c0142aA = null;
                }
            } else {
                c0142aA = xh1.a.a(context);
            }
            if (c0142aA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = c0142aA.a;
            boolean z = c0142aA.b;
            i8Var = str2 != null ? new i8(jL, str2, z) : new i8(jL, "", z);
            map.put(str, i8Var);
            return new Pair(i8Var.a, Boolean.valueOf(i8Var.b));
        } catch (Exception e) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.m.b(e, "Unable to get advertising id");
            i8Var = new i8(jL, "", false);
        }
    }

    @WorkerThread
    @Deprecated
    public final String l(String str, boolean z) {
        g();
        String str2 = z ? (String) k(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestN = s9.n();
        if (messageDigestN == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestN.digest(str2.getBytes())));
    }

    @Override // com.google.android.gms.measurement.internal.c9
    public final void j() {
    }
}
