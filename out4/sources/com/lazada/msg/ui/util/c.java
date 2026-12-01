package com.lazada.msg.ui.util;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Bitmap a(@Nullable Bitmap bitmap, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138091976")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1138091976", new Object[]{bitmap, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (i > 0 && i2 > 0 && (bitmap.getWidth() > i || bitmap.getHeight() > i2)) {
            try {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                if (bitmapCreateScaledBitmap != bitmap) {
                    bitmap.recycle();
                }
                return bitmapCreateScaledBitmap;
            } catch (OutOfMemoryError unused) {
            }
        }
        return bitmap;
    }
}
