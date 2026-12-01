package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v0 {
    public static s0 a(s0 s0Var) {
        if ((s0Var instanceof u0) || (s0Var instanceof zzdk)) {
            return s0Var;
        }
        if (s0Var instanceof Serializable) {
            return new zzdk(s0Var);
        }
        u0 u0Var = new u0();
        u0Var.f43736a = s0Var;
        return u0Var;
    }
}
