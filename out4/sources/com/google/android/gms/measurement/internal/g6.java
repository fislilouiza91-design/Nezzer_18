package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g6 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ z6 h;

    public g6(z6 z6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.h = z6Var;
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = bundle;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.p(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
