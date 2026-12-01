package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzlu extends zzlw {
    public /* synthetic */ zzlu(zzlt zzltVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zza(Object obj, long j12) {
        ((zzli) zznu.zzf(obj, j12)).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzb(Object obj, Object obj2, long j12) {
        zzli zzliVarZzd = (zzli) zznu.zzf(obj, j12);
        zzli zzliVar = (zzli) zznu.zzf(obj2, j12);
        int size = zzliVarZzd.size();
        int size2 = zzliVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzliVarZzd.zzc()) {
                zzliVarZzd = zzliVarZzd.zzd(size2 + size);
            }
            zzliVarZzd.addAll(zzliVar);
        }
        if (size > 0) {
            zzliVar = zzliVarZzd;
        }
        zznu.zzs(obj, j12, zzliVar);
    }

    private zzlu() {
        super(null);
    }
}
