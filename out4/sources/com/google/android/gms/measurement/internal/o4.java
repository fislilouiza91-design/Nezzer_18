package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzr;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o4 implements zzr {
    public final /* synthetic */ q4 a;

    public o4(q4 q4Var) {
        this.a = q4Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int i, String str, List list, boolean z, boolean z2) {
        n3 n3Var;
        int i2 = i - 1;
        q4 q4Var = this.a;
        if (i2 == 0) {
            p3 p3Var = q4Var.a.i;
            x4.k(p3Var);
            n3Var = p3Var.m;
        } else if (i2 != 1) {
            if (i2 == 3) {
                p3 p3Var2 = q4Var.a.i;
                x4.k(p3Var2);
                n3Var = p3Var2.n;
            } else if (i2 != 4) {
                p3 p3Var3 = q4Var.a.i;
                x4.k(p3Var3);
                n3Var = p3Var3.l;
            } else if (z) {
                p3 p3Var4 = q4Var.a.i;
                x4.k(p3Var4);
                n3Var = p3Var4.j;
            } else if (z2) {
                p3 p3Var5 = q4Var.a.i;
                x4.k(p3Var5);
                n3Var = p3Var5.i;
            } else {
                p3 p3Var6 = q4Var.a.i;
                x4.k(p3Var6);
                n3Var = p3Var6.k;
            }
        } else if (z) {
            p3 p3Var7 = q4Var.a.i;
            x4.k(p3Var7);
            n3Var = p3Var7.g;
        } else if (z2) {
            p3 p3Var8 = q4Var.a.i;
            x4.k(p3Var8);
            n3Var = p3Var8.f;
        } else {
            p3 p3Var9 = q4Var.a.i;
            x4.k(p3Var9);
            n3Var = p3Var9.h;
        }
        int size = list.size();
        if (size == 1) {
            n3Var.b(list.get(0), str);
            return;
        }
        if (size == 2) {
            n3Var.c(list.get(0), list.get(1), str);
        } else if (size != 3) {
            n3Var.a(str);
        } else {
            n3Var.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
