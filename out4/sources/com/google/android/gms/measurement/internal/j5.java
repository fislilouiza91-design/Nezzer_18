package com.google.android.gms.measurement.internal;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j5 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public j5(zzgv zzgvVar, zzau zzauVar, String str) {
        this.d = zzgvVar;
        this.c = zzauVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.a) {
            case 0:
                zzgv zzgvVar = (zzgv) this.d;
                zzgvVar.a.e();
                zzgvVar.a.k((zzau) this.c, this.b);
                break;
            default:
                if (!dh1.a.b(this)) {
                    try {
                        xg1.a.a((Context) this.c, this.b, (lz0.b.b) this.d);
                    } catch (Throwable th) {
                        dh1.a.a(this, th);
                    }
                    break;
                }
                break;
        }
    }

    public j5(Context context, String str, lz0.b.b bVar) {
        this.c = context;
        this.b = str;
        this.d = bVar;
    }
}
