package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l1 {
    public static final k1 a = new k1();
    public static final j1 b;

    static {
        j1 j1Var;
        try {
            j1Var = (j1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            j1Var = null;
        }
        b = j1Var;
    }
}
