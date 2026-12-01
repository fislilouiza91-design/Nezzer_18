package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e2 implements k2 {
    public final k2[] a;

    public e2(k2... k2VarArr) {
        this.a = k2VarArr;
    }

    @Override // com.google.android.gms.internal.auth.k2
    public final j2 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            k2 k2Var = this.a[i];
            if (k2Var.zzc(cls)) {
                return k2Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.auth.k2
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
