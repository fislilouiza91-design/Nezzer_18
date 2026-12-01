package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzns extends zznt {
    public zzns(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final double zza(Object obj, long j12) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j12));
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final float zzb(Object obj, long j12) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j12));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.zznu.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.zznu.zzj(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z12' boolean)' in method call: com.google.android.gms.internal.measurement.zznu.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z12' boolean)' in method call: com.google.android.gms.internal.measurement.zznu.zzj(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.zznt
    public final void zzc(Object obj, long j12, boolean z12) {
        if (zznu.zzb) {
            zznu.zzi(obj, j12, z12);
        } else {
            zznu.zzj(obj, j12, z12);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final void zzd(Object obj, long j12, byte b12) {
        if (zznu.zzb) {
            zznu.zzD(obj, j12, b12);
        } else {
            zznu.zzE(obj, j12, b12);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final void zze(Object obj, long j12, double d12) {
        this.zza.putLong(obj, j12, Double.doubleToLongBits(d12));
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final void zzf(Object obj, long j12, float f12) {
        this.zza.putInt(obj, j12, Float.floatToIntBits(f12));
    }

    @Override // com.google.android.gms.internal.measurement.zznt
    public final boolean zzg(Object obj, long j12) {
        return zznu.zzb ? zznu.zzt(obj, j12) : zznu.zzu(obj, j12);
    }
}
