package com.alibaba.felin.core.utils;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static Bitmap a(Context context, Bitmap bitmap, int i10, int i11, boolean z10) {
        if (bitmap == null) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, z10);
        if (context != null && context.getResources() != null) {
            bitmapCreateScaledBitmap.setDensity(context.getResources().getDisplayMetrics().densityDpi);
        }
        return bitmapCreateScaledBitmap;
    }
}
