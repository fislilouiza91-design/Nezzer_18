package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b8 implements Runnable {
    public final /* synthetic */ ComponentName a;
    public final /* synthetic */ f8 b;

    public b8(f8 f8Var, ComponentName componentName) {
        this.b = f8Var;
        this.a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8.t(this.b.c, this.a);
    }
}
