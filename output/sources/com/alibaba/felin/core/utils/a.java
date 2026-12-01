package com.alibaba.felin.core.utils;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static Bitmap a(Context context, Bitmap bitmap, int i12, int i13, boolean z12) {
        if (bitmap == null) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i13, z12);
        if (context != null && context.getResources() != null) {
            bitmapCreateScaledBitmap.setDensity(context.getResources().getDisplayMetrics().densityDpi);
        }
        return bitmapCreateScaledBitmap;
    }
}
