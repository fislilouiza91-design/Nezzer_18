package com.aliexpress.common.util;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424188208")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-424188208", new Object[]{file})).booleanValue();
        }
        try {
            return DefaultImageHeaderParser.f(new DefaultImageHeaderParser.b(new FileInputStream(file))) == ImageHeaderParser.ImageType.WEBP;
        } catch (FileNotFoundException e) {
            com.aliexpress.service.utils.l.c("BitmapUtil", e.getMessage(), new Object[0]);
        } catch (IOException e2) {
            com.aliexpress.service.utils.l.c("BitmapUtil", e2.getMessage(), new Object[0]);
        }
    }

    public static Bitmap b(Bitmap bitmap, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824999632")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1824999632", new Object[]{bitmap, Integer.valueOf(i)});
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i, bitmap.getWidth(), bitmap.getHeight());
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
