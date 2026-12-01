package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zziy extends zzis {
    private final zzja zza;

    public zziy(zzja zzjaVar, int i12) {
        super(zzjaVar.size(), i12);
        this.zza = zzjaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzis
    public final Object zza(int i12) {
        return this.zza.get(i12);
    }
}
