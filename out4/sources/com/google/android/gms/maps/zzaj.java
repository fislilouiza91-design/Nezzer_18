package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.internal.zzbq;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzaj extends zzbq {
    public final /* synthetic */ f a;

    public zzaj(StreetViewPanoramaView.a aVar, f fVar) {
        this.a = fVar;
    }

    @Override // com.google.android.gms.maps.internal.zzbp
    public final void zza(IStreetViewPanoramaDelegate iStreetViewPanoramaDelegate) throws RemoteException {
        com.google.android.gms.common.internal.g.j(iStreetViewPanoramaDelegate, "delegate");
        this.a.a();
    }
}
