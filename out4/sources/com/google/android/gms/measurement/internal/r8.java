package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzqo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class r8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r8(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s8 s8Var = (s8) this.b;
                t8 t8Var = s8Var.c;
                t8Var.b.g();
                x8 x8Var = t8Var.b;
                p3 p3Var = x8Var.a.i;
                x4.k(p3Var);
                p3Var.m.a("Application going to the background");
                x4 x4Var = x8Var.a;
                d4 d4Var = x4Var.h;
                x4.i(d4Var);
                d4Var.q.a(true);
                x8Var.g();
                x8Var.d = true;
                if (!x4Var.g.p()) {
                    v8 v8Var = x8Var.f;
                    v8Var.c.a();
                    v8Var.a(s8Var.b, false, false);
                }
                zzqo.zzc();
                boolean zO = x4Var.g.o(null, g3.v0);
                long j = s8Var.a;
                if (!zO) {
                    z6 z6Var = x4Var.p;
                    x4.j(z6Var);
                    z6Var.o("auto", "_ab", new Bundle(), j);
                } else {
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.l.b(Long.valueOf(j), "Application backgrounded at: timestamp_millis");
                }
                break;
            default:
                ((com.google.android.material.snackbar.f) this.b).a.c();
                break;
        }
    }
}
