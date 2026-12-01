package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzas f;

    public o(x4 x4Var, String str, String str2, String str3, long j, Bundle bundle) {
        zzas zzasVar;
        com.google.android.gms.common.internal.g.e(str2);
        com.google.android.gms.common.internal.g.e(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = 0L;
        if (bundle == null || bundle.isEmpty()) {
            zzasVar = new zzas(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Param name can't be null");
                    it.remove();
                } else {
                    s9 s9Var = x4Var.l;
                    x4.i(s9Var);
                    Object objK = s9Var.k(bundle2.get(next), next);
                    if (objK == null) {
                        p3 p3Var2 = x4Var.i;
                        x4.k(p3Var2);
                        p3Var2.i.b(x4Var.m.e(next), "Param value can't be null");
                        it.remove();
                    } else {
                        s9 s9Var2 = x4Var.l;
                        x4.i(s9Var2);
                        s9Var2.x(next, bundle2, objK);
                    }
                }
            }
            zzasVar = new zzas(bundle2);
        }
        this.f = zzasVar;
    }

    public final o a(x4 x4Var, long j) {
        return new o(x4Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        String string = this.f.toString();
        StringBuilder sb = new StringBuilder("Event{appId='");
        sb.append(this.a);
        sb.append("', name='");
        return android.taobao.windvane.jsbridge.a.a(sb, this.b, "', params=", string, "}");
    }

    public o(x4 x4Var, String str, String str2, String str3, long j, long j2, zzas zzasVar) {
        com.google.android.gms.common.internal.g.e(str2);
        com.google.android.gms.common.internal.g.e(str3);
        com.google.android.gms.common.internal.g.i(zzasVar);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.i.c(p3.n(str2), p3.n(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f = zzasVar;
    }
}
