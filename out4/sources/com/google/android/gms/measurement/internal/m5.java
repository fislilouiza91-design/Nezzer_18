package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m5 implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ zzgv b;

    public m5(zzgv zzgvVar, String str) {
        this.b = zzgvVar;
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        zzgv zzgvVar = this.b;
        zzgvVar.a.e();
        j jVar = zzgvVar.a.c;
        m9.I(jVar);
        return jVar.I(this.a);
    }
}
