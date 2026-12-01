package com.google.android.gms.maps.model;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class UrlTileProvider implements TileProvider {
    private final int height;
    private final int width;

    public UrlTileProvider(int i12, int i13) {
        this.width = i12;
        this.height = i13;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public final Tile getTile(int i12, int i13, int i14) {
        URL tileUrl = getTileUrl(i12, i13, i14);
        if (tileUrl == null) {
            return TileProvider.NO_TILE;
        }
        try {
            int i15 = this.width;
            int i16 = this.height;
            InputStream inputStreamOpenStream = tileUrl.openStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i17 = inputStreamOpenStream.read(bArr);
                if (i17 == -1) {
                    return new Tile(i15, i16, byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, i17);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public abstract URL getTileUrl(int i12, int i13, int i14);
}
