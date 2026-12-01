package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzbs extends zzaz {
    static final zzaz zza = new zzbs(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzbs(Object[] objArr, int i12) {
        this.zzb = objArr;
        this.zzc = i12;
    }

    @Override // java.util.List
    public final Object get(int i12) {
        j.a(i12, this.zzc);
        Object obj = this.zzb[i12];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzaz, com.google.android.gms.internal.fido.zzav
    public final int zza(Object[] objArr, int i12) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public final Object[] zze() {
        return this.zzb;
    }
}
