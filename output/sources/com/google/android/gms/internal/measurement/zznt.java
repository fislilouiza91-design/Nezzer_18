package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class zznt {
    final Unsafe zza;

    public zznt(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j12);

    public abstract float zzb(Object obj, long j12);

    public abstract void zzc(Object obj, long j12, boolean z12);

    public abstract void zzd(Object obj, long j12, byte b12);

    public abstract void zze(Object obj, long j12, double d12);

    public abstract void zzf(Object obj, long j12, float f12);

    public abstract boolean zzg(Object obj, long j12);
}
