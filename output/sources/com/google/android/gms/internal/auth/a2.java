package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a2 extends b2 {
    @Override // com.google.android.gms.internal.auth.b2
    public final void a(Object obj, long j12) {
        ((v1) s3.d(obj, j12)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.b2
    public final void b(Object obj, Object obj2, long j12) {
        v1 v1VarZzd = (v1) s3.d(obj, j12);
        v1 v1Var = (v1) s3.d(obj2, j12);
        int size = v1VarZzd.size();
        int size2 = v1Var.size();
        if (size > 0 && size2 > 0) {
            if (!v1VarZzd.zzc()) {
                v1VarZzd = v1VarZzd.zzd(size2 + size);
            }
            v1VarZzd.addAll(v1Var);
        }
        if (size > 0) {
            v1Var = v1VarZzd;
        }
        s3.j(j12, obj, v1Var);
    }
}
