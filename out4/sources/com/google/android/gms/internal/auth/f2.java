package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f2 {
    public static final d2 b = new d2();
    public final e2 a;

    public f2() {
        k2 k2Var;
        try {
            k2Var = (k2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            k2Var = b;
        }
        e2 e2Var = new e2(p1.a, k2Var);
        Charset charset = w1.a;
        this.a = e2Var;
    }
}
