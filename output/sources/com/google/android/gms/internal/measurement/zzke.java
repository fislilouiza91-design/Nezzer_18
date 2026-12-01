package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zzke {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public /* synthetic */ zzke(zzkd zzkdVar) {
    }

    public static int zzb(int i12) {
        return (i12 >>> 1) ^ (-(i12 & 1));
    }

    public static long zzc(long j12) {
        return (j12 >>> 1) ^ (-(1 & j12));
    }
}
