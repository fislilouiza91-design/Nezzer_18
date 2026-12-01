package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e2 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2[] f43629a;

    public e2(k2... k2VarArr) {
        this.f43629a = k2VarArr;
    }

    @Override // com.google.android.gms.internal.auth.k2
    public final j2 zzb(Class cls) {
        for (int i12 = 0; i12 < 2; i12++) {
            k2 k2Var = this.f43629a[i12];
            if (k2Var.zzc(cls)) {
                return k2Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.auth.k2
    public final boolean zzc(Class cls) {
        for (int i12 = 0; i12 < 2; i12++) {
            if (this.f43629a[i12].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
