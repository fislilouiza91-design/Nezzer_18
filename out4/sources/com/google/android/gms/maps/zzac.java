package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzaq;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzac extends zzaq {
    public final /* synthetic */ e a;

    public zzac(MapView.a aVar, e eVar) {
        this.a = eVar;
    }

    @Override // com.google.android.gms.maps.internal.zzap
    public final void zza(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        com.google.android.gms.common.internal.g.i(iGoogleMapDelegate);
        this.a.a();
    }
}
