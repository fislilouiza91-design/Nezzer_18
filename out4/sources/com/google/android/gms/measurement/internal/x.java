package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z1 c;

    public x(z1 z1Var, String str, long j) {
        this.c = z1Var;
        this.a = str;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1 z1Var = this.c;
        z1Var.g();
        String str = this.a;
        com.google.android.gms.common.internal.g.e(str);
        androidx.collection.a aVar = z1Var.c;
        Integer num = (Integer) aVar.get(str);
        x4 x4Var = z1Var.a;
        if (num == null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b(str, "Call to endAdUnitExposure for unknown ad unit id");
            return;
        }
        l7 l7Var = x4Var.o;
        x4.j(l7Var);
        f7 f7VarM = l7Var.m(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            aVar.put(str, Integer.valueOf(iIntValue));
            return;
        }
        aVar.remove(str);
        androidx.collection.a aVar2 = z1Var.b;
        Long l = (Long) aVar2.get(str);
        long j = this.b;
        p3 p3Var2 = x4Var.i;
        if (l == null) {
            x4.k(p3Var2);
            p3Var2.f.a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            aVar2.remove(str);
            z1Var.l(str, jLongValue, f7VarM);
        }
        if (aVar.isEmpty()) {
            long j2 = z1Var.d;
            if (j2 == 0) {
                x4.k(p3Var2);
                p3Var2.f.a("First ad exposure time was never set");
            } else {
                z1Var.k(j - j2, f7VarM);
                z1Var.d = 0L;
            }
        }
    }
}
