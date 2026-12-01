package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzs implements TileProvider {
    private final zzaf zzel;
    private final /* synthetic */ TileOverlayOptions zzem;

    public zzs(TileOverlayOptions tileOverlayOptions) {
        this.zzem = tileOverlayOptions;
        this.zzel = tileOverlayOptions.zzei;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public final Tile getTile(int i12, int i13, int i14) {
        try {
            return this.zzel.getTile(i12, i13, i14);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
