package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o5 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zzgv e;

    public o5(zzgv zzgvVar, String str, String str2, String str3, long j) {
        this.e = zzgvVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgv zzgvVar = this.e;
        String str = this.b;
        String str2 = this.a;
        if (str2 == null) {
            m9 m9Var = zzgvVar.a;
            m9Var.f().g();
            String str3 = m9Var.D;
            if (str3 == null || str3.equals(str)) {
                m9Var.D = str;
                m9Var.C = null;
                return;
            }
            return;
        }
        f7 f7Var = new f7(this.c, str2, this.d);
        m9 m9Var2 = zzgvVar.a;
        m9Var2.f().g();
        String str4 = m9Var2.D;
        if (str4 != null) {
            str4.equals(str);
        }
        m9Var2.D = str;
        m9Var2.C = f7Var;
    }
}
