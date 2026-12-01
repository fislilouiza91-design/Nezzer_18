package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c5 implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzgv d;

    public c5(zzgv zzgvVar, String str, String str2, String str3) {
        this.d = zzgvVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        zzgv zzgvVar = this.d;
        zzgvVar.a.e();
        j jVar = zzgvVar.a.c;
        m9.I(jVar);
        return jVar.J(this.a, this.b, this.c);
    }
}
