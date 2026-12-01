package com.alibaba.global.payment.ui.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Bitmap a(int i10, View view) {
        ColorDrawable colorDrawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656137502")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-656137502", new Object[]{view, Integer.valueOf(i10)});
        }
        if (view == null) {
            return null;
        }
        try {
            colorDrawable = new ColorDrawable(i10);
        } catch (Exception e10) {
            e10.printStackTrace();
            colorDrawable = null;
        }
        if (colorDrawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        colorDrawable.draw(canvas);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }
}
