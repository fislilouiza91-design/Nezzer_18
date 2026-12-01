package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y3 extends s1 implements m2 {
    private static final y3 zzb;
    private v1 zzd = u2.f43738d;

    static {
        y3 y3Var = new y3();
        zzb = y3Var;
        s1.e(y3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0044, code lost:
    
        if (r7 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.y3 i(byte[] r7) throws com.google.android.gms.internal.auth.zzfb {
        /*
            com.google.android.gms.internal.auth.y3 r0 = com.google.android.gms.internal.auth.y3.zzb
            int r5 = r7.length
            com.google.android.gms.internal.auth.i1 r1 = com.google.android.gms.internal.auth.i1.f43656b
            com.google.android.gms.internal.auth.s1 r2 = r0.b()
            com.google.android.gms.internal.auth.t2 r0 = com.google.android.gms.internal.auth.t2.f43728c     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            java.lang.Class r3 = r2.getClass()     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            com.google.android.gms.internal.auth.w2 r3 = r0.a(r3)     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            com.google.android.gms.internal.auth.a1 r6 = new com.google.android.gms.internal.auth.a1     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            r6.<init>()     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            r1.getClass()     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            r4 = 0
            r1 = r3
            r3 = r7
            r1.d(r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            r1.a(r2)     // Catch: java.io.IOException -> L56 com.google.android.gms.internal.auth.zzgy -> L59 com.google.android.gms.internal.auth.zzfb -> L5c java.lang.IndexOutOfBoundsException -> L5f
            r7 = 1
            java.lang.Object r1 = r2.h(r7)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r7) goto L32
            goto L46
        L32:
            if (r1 == 0) goto L49
            java.lang.Class r7 = r2.getClass()
            com.google.android.gms.internal.auth.w2 r7 = r0.a(r7)
            boolean r7 = r7.f(r2)
            r0 = 2
            r2.h(r0)
            if (r7 == 0) goto L49
        L46:
            com.google.android.gms.internal.auth.y3 r2 = (com.google.android.gms.internal.auth.y3) r2
            return r2
        L49:
            com.google.android.gms.internal.auth.zzgy r7 = new com.google.android.gms.internal.auth.zzgy
            r7.<init>(r2)
            com.google.android.gms.internal.auth.zzfb r7 = r7.zza()
            r7.zze(r2)
            throw r7
        L56:
            r0 = move-exception
            r7 = r0
            goto L67
        L59:
            r0 = move-exception
            r7 = r0
            goto L7f
        L5c:
            r0 = move-exception
            r7 = r0
            goto L87
        L5f:
            com.google.android.gms.internal.auth.zzfb r7 = com.google.android.gms.internal.auth.zzfb.zzf()
            r7.zze(r2)
            throw r7
        L67:
            java.lang.Throwable r0 = r7.getCause()
            boolean r0 = r0 instanceof com.google.android.gms.internal.auth.zzfb
            if (r0 == 0) goto L76
            java.lang.Throwable r7 = r7.getCause()
            com.google.android.gms.internal.auth.zzfb r7 = (com.google.android.gms.internal.auth.zzfb) r7
            throw r7
        L76:
            com.google.android.gms.internal.auth.zzfb r0 = new com.google.android.gms.internal.auth.zzfb
            r0.<init>(r7)
            r0.zze(r2)
            throw r0
        L7f:
            com.google.android.gms.internal.auth.zzfb r7 = r7.zza()
            r7.zze(r2)
            throw r7
        L87:
            r7.zze(r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.y3.i(byte[]):com.google.android.gms.internal.auth.y3");
    }

    @Override // com.google.android.gms.internal.auth.s1
    public final Object h(int i12) {
        int i13 = i12 - 1;
        if (i13 == 0) {
            return (byte) 1;
        }
        if (i13 == 2) {
            return new v2(zzb, new Object[]{"zzd"});
        }
        if (i13 == 3) {
            return new y3();
        }
        if (i13 == 4) {
            return new x3(zzb);
        }
        if (i13 != 5) {
            return null;
        }
        return zzb;
    }

    public final v1 j() {
        return this.zzd;
    }
}
