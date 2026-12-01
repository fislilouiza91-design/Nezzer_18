package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k3 extends i3 {
    @Override // com.google.android.gms.internal.auth.i3
    public final /* bridge */ /* synthetic */ j3 a(Object obj) {
        s1 s1Var = (s1) obj;
        j3 j3Var = s1Var.zzc;
        if (j3Var != j3.f43660e) {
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
        j3 j3Var = j3.f43660e;
        if (!j3Var.equals(obj2)) {
            if (j3Var.equals(obj)) {
                j3 j3Var2 = (j3) obj2;
                j3 j3Var3 = (j3) obj;
                int i12 = j3Var3.f43661a + j3Var2.f43661a;
                int[] iArrCopyOf = Arrays.copyOf(j3Var3.f43662b, i12);
                System.arraycopy(j3Var2.f43662b, 0, iArrCopyOf, j3Var3.f43661a, j3Var2.f43661a);
                Object[] objArrCopyOf = Arrays.copyOf(j3Var3.f43663c, i12);
                System.arraycopy(j3Var2.f43663c, 0, objArrCopyOf, j3Var3.f43661a, j3Var2.f43661a);
                return new j3(i12, iArrCopyOf, objArrCopyOf, true);
            }
            j3 j3Var4 = (j3) obj2;
            j3 j3Var5 = (j3) obj;
            j3Var5.getClass();
            if (!j3Var4.equals(j3Var)) {
                if (!j3Var5.f43664d) {
                    throw new UnsupportedOperationException();
                }
                int i13 = j3Var5.f43661a + j3Var4.f43661a;
                j3Var5.c(i13);
                System.arraycopy(j3Var4.f43662b, 0, j3Var5.f43662b, j3Var5.f43661a, j3Var4.f43661a);
                System.arraycopy(j3Var4.f43663c, 0, j3Var5.f43663c, j3Var5.f43661a, j3Var4.f43661a);
                j3Var5.f43661a = i13;
                return obj;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final /* bridge */ /* synthetic */ void d(Object obj, int i12, long j12) {
        ((j3) obj).b(i12 << 3, Long.valueOf(j12));
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final void e(Object obj) {
        j3 j3Var = ((s1) obj).zzc;
        if (j3Var.f43664d) {
            j3Var.f43664d = false;
        }
    }

    @Override // com.google.android.gms.internal.auth.i3
    public final /* synthetic */ void f(Object obj, Object obj2) {
        ((s1) obj).zzc = (j3) obj2;
    }
}
