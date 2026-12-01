package com.google.android.gms.internal.fido;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class s0 implements Comparable {
    public static int d(byte b12) {
        return (b12 >> 5) & 7;
    }

    public static void h(String str) {
        new r0(str);
    }

    public static s0 i(byte... bArr) throws zzdl {
        bArr.getClass();
        v0 v0Var = new v0(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return t0.a(v0Var);
        } finally {
            try {
                v0Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final s0 b(Class cls) throws zzdq {
        if (cls.isInstance(this)) {
            return (s0) cls.cast(this);
        }
        throw new zzdq(com.facebook.m.c("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public abstract int zza();
}
