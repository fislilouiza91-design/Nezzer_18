package com.lazada.msg.ui.util;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Bitmap a(@Nullable Bitmap bitmap, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138091976")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1138091976", new Object[]{bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (i12 > 0 && i13 > 0 && (bitmap.getWidth() > i12 || bitmap.getHeight() > i13)) {
            try {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i13, true);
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
