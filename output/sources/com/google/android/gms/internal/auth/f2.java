package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d2 f43636b = new d2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2 f43637a;

    public f2() {
        k2 k2Var;
        try {
            k2Var = (k2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            k2Var = f43636b;
        }
        e2 e2Var = new e2(p1.f43690a, k2Var);
        Charset charset = w1.f43746a;
        this.f43637a = e2Var;
    }
}
