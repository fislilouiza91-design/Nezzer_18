package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z1 c;

    public a(z1 z1Var, String str, long j) {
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
        boolean zIsEmpty = aVar.isEmpty();
        long j = this.b;
        if (zIsEmpty) {
            z1Var.d = j;
        }
        Integer num = (Integer) aVar.get(str);
        if (num != null) {
            aVar.put(str, Integer.valueOf(num.intValue() + 1));
            return;
        }
        if (aVar.size() < 100) {
            aVar.put(str, 1);
            z1Var.b.put(str, Long.valueOf(j));
        } else {
            p3 p3Var = z1Var.a.i;
            x4.k(p3Var);
            p3Var.i.a("Too many ads visible");
        }
    }
}
