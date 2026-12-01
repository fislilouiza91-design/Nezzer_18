package com.aliexpress.module.home.widget;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BottomCropRemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BottomCropRemoteImageView(Context context) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294685242")) {
            iSurgeon.surgeon$dispatch("1294685242", new Object[]{this});
        } else {
            setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i12, int i13, int i14, int i15) {
        float f12;
        float f13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774825100")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1774825100", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)})).booleanValue();
        }
        if (getDrawable() == null) {
            return super.setFrame(i12, i13, i14, i15);
        }
        Matrix imageMatrix = getImageMatrix();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        if (intrinsicWidth * measuredHeight > intrinsicHeight * measuredWidth) {
            f12 = measuredHeight;
            f13 = intrinsicHeight;
        } else {
            f12 = measuredWidth;
            f13 = intrinsicWidth;
        }
        float f14 = intrinsicHeight;
        float f15 = measuredHeight;
        imageMatrix.setRectToRect(new RectF(0.0f, f14 - (f15 / (f12 / f13)), intrinsicWidth, f14), new RectF(0.0f, 0.0f, measuredWidth, f15), Matrix.ScaleToFit.FILL);
        setImageMatrix(imageMatrix);
        return super.setFrame(i12, i13, i14, i15);
    }
}
