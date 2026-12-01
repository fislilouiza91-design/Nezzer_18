package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k3 extends i3 {
    @Override // com.google.android.gms.internal.auth.i3
    public final /* bridge */ /* synthetic */ j3 a(Object obj) {
        s1 s1Var = (s1) obj;
        j3 j3Var = s1Var.zzc;
        if (j3Var != j3.e) {
            return j3Var;
        }
        j3 j3VarA = j3.a();
        s1Var.zzc = j3VarA;
        return j3VarA;
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final /* synthetic */ j3 b(Object obj) {
        return ((s1) obj).zzc;
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final Object c(Object obj, Object obj2) {
        j3 j3Var = j3.e;
        if (!j3Var.equals(obj2)) {
            if (j3Var.equals(obj)) {
                j3 j3Var2 = (j3) obj2;
                j3 j3Var3 = (j3) obj;
                int i = j3Var3.a + j3Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(j3Var3.b, i);
                System.arraycopy(j3Var2.b, 0, iArrCopyOf, j3Var3.a, j3Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(j3Var3.c, i);
                System.arraycopy(j3Var2.c, 0, objArrCopyOf, j3Var3.a, j3Var2.a);
                return new j3(i, iArrCopyOf, objArrCopyOf, true);
            }
            j3 j3Var4 = (j3) obj2;
            j3 j3Var5 = (j3) obj;
            j3Var5.getClass();
            if (!j3Var4.equals(j3Var)) {
                if (!j3Var5.d) {
                    throw new UnsupportedOperationException();
                }
                int i2 = j3Var5.a + j3Var4.a;
                j3Var5.c(i2);
                System.arraycopy(j3Var4.b, 0, j3Var5.b, j3Var5.a, j3Var4.a);
                System.arraycopy(j3Var4.c, 0, j3Var5.c, j3Var5.a, j3Var4.a);
                j3Var5.a = i2;
                return obj;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final /* bridge */ /* synthetic */ void d(Object obj, int i, long j) {
        ((j3) obj).b(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final void e(Object obj) {
        j3 j3Var = ((s1) obj).zzc;
        if (j3Var.d) {
            j3Var.d = false;
        }
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final /* synthetic */ void f(Object obj, Object obj2) {
        ((s1) obj).zzc = (j3) obj2;
    }
}
