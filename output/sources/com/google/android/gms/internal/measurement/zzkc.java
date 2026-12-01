package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzkc extends zzke {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public /* synthetic */ zzkc(byte[] bArr, int i12, int i13, boolean z12, zzkb zzkbVar) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i12) throws zzll {
        int i13 = this.zze;
        this.zze = 0;
        int i14 = this.zzc + this.zzd;
        this.zzc = i14;
        if (i14 <= 0) {
            this.zzd = 0;
            return i13;
        }
        this.zzd = i14;
        this.zzc = 0;
        return i13;
    }
}
