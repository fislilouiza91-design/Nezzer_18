package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f43707a;

    public r3(Unsafe unsafe) {
        this.f43707a = unsafe;
    }

    public abstract double a(Object obj, long j12);

    public abstract float b(Object obj, long j12);

    public abstract void c(Object obj, long j12, boolean z12);

    public abstract void d(Object obj, long j12, double d12);

    public abstract void e(Object obj, long j12, float f12);

    public abstract boolean f(long j12, Object obj);
}
