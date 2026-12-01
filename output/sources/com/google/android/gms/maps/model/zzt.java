package com.google.android.gms.maps.model;

import com.google.android.gms.internal.maps.zzag;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzt extends zzag {
    private final /* synthetic */ TileProvider zzen;

    public zzt(TileOverlayOptions tileOverlayOptions, TileProvider tileProvider) {
        this.zzen = tileProvider;
    }

    @Override // com.google.android.gms.internal.maps.zzaf
    public final Tile getTile(int i12, int i13, int i14) {
        return this.zzen.getTile(i12, i13, i14);
    }
}
