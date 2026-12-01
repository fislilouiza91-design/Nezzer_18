package com.google.android.gms.internal.fido;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzbp extends q implements Serializable {
    static final zzbp zza = new zzbp();

    private zzbp() {
    }

    @Override // com.google.android.gms.internal.fido.q, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.android.gms.internal.fido.q
    public final q zza() {
        return zzbv.zza;
    }
}
