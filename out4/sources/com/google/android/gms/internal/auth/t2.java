package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t2 {
    public static final t2 c = new t2();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final f2 a = new f2();

    public final w2 a(Class cls) {
        w2 w2VarN;
        Class cls2;
        Charset charset = w1.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        w2 w2Var = (w2) concurrentHashMap.get(cls);
        if (w2Var != null) {
            return w2Var;
        }
        f2 f2Var = this.a;
        f2Var.getClass();
        Class cls3 = x2.a;
        if (!s1.class.isAssignableFrom(cls) && (cls2 = x2.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        j2 j2VarZzb = f2Var.a.zzb(cls);
        if (j2VarZzb.zzb()) {
            if (s1.class.isAssignableFrom(cls)) {
                w2VarN = new p2(x2.c, l1.a, j2VarZzb.zza());
            } else {
                i3 i3Var = x2.b;
                j1 j1Var = l1.b;
                if (j1Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                w2VarN = new p2(i3Var, j1Var, j2VarZzb.zza());
            }
        } else if (s1.class.isAssignableFrom(cls)) {
            if (j2VarZzb.zzc() - 1 != 1) {
                int i = r2.a;
                a2 a2Var = b2.b;
                k3 k3Var = x2.c;
                k1 k1Var = l1.a;
                int i2 = i2.a;
                w2VarN = o2.n(j2VarZzb, a2Var, k3Var);
            } else {
                int i3 = r2.a;
                a2 a2Var2 = b2.b;
                k3 k3Var2 = x2.c;
                int i4 = i2.a;
                w2VarN = o2.n(j2VarZzb, a2Var2, k3Var2);
            }
        } else if (j2VarZzb.zzc() - 1 != 1) {
            int i5 = r2.a;
            z1 z1Var = b2.a;
            i3 i3Var2 = x2.b;
            if (l1.b == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            int i6 = i2.a;
            w2VarN = o2.n(j2VarZzb, z1Var, i3Var2);
        } else {
            int i7 = r2.a;
            z1 z1Var2 = b2.a;
            i3 i3Var3 = x2.b;
            int i8 = i2.a;
            w2VarN = o2.n(j2VarZzb, z1Var2, i3Var3);
        }
        w2 w2Var2 = (w2) concurrentHashMap.putIfAbsent(cls, w2VarN);
        return w2Var2 == null ? w2VarN : w2Var2;
    }
}
