package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r extends q {
    public final Context a;

    public r(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws IOException {
        ByteString byteString = w.a;
        oVar.getClass();
        Resources resources = this.a.getResources();
        BitmapFactory.Options optionsC = q.c(oVar);
        if (optionsC != null && optionsC.inJustDecodeBounds) {
            BitmapFactory.decodeResource(resources, 0, optionsC);
            q.a(0, 0, optionsC.outWidth, optionsC.outHeight, optionsC, oVar);
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, 0, optionsC);
        Picasso.LoadedFrom loadedFrom = Picasso.LoadedFrom.DISK;
        if (bitmapDecodeResource != null) {
            return new q.a(bitmapDecodeResource, null, loadedFrom, 0);
        }
        throw new NullPointerException("bitmap == null");
    }
}
