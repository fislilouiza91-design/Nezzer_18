package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.internal.zzbq;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzah extends zzbq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f43874a;

    public zzah(h hVar, f fVar) {
        this.f43874a = fVar;
    }

    @Override // com.google.android.gms.maps.internal.zzbp
    public final void zza(IStreetViewPanoramaDelegate iStreetViewPanoramaDelegate) throws RemoteException {
        com.google.android.gms.common.internal.g.j(iStreetViewPanoramaDelegate, "delegate");
        this.f43874a.a();
    }
}
