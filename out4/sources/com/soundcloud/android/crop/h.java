package com.soundcloud.android.crop;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {
    public final /* synthetic */ CropImageActivity.a a;

    public h(CropImageActivity.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        CropImageActivity cropImageActivity = CropImageActivity.this;
        if (cropImageActivity.l != null) {
            HighlightView highlightView = new HighlightView(cropImageActivity.m);
            int iB = cropImageActivity.l.b();
            int iA = cropImageActivity.l.a();
            Rect rect = new Rect(0, 0, iB, iA);
            int iMin = (Math.min(iB, iA) * 4) / 5;
            if (cropImageActivity.c == 0 || cropImageActivity.d == 0) {
                i = iMin;
            } else if (cropImageActivity.c > cropImageActivity.d) {
                i = (cropImageActivity.d * iMin) / cropImageActivity.c;
            } else {
                i = iMin;
                iMin = (cropImageActivity.c * iMin) / cropImageActivity.d;
            }
            int i2 = (iB - iMin) / 2;
            int i3 = (iA - i) / 2;
            RectF rectF = new RectF(i2, i3, i2 + iMin, i3 + i);
            Matrix unrotatedMatrix = cropImageActivity.m.getUnrotatedMatrix();
            boolean z = (cropImageActivity.c == 0 || cropImageActivity.d == 0) ? false : true;
            highlightView.c = new Matrix(unrotatedMatrix);
            highlightView.a = rectF;
            highlightView.d = new RectF(rect);
            highlightView.n = z;
            highlightView.o = highlightView.a.width() / highlightView.a.height();
            highlightView.b = highlightView.a();
            highlightView.e.setARGB(125, 50, 50, 50);
            Paint paint = highlightView.f;
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            highlightView.q = 2.0f * highlightView.h.getResources().getDisplayMetrics().density;
            Paint paint2 = highlightView.g;
            paint2.setColor(highlightView.k);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            highlightView.p = 12.0f * highlightView.h.getResources().getDisplayMetrics().density;
            highlightView.l = HighlightView.ModifyMode.None;
            cropImageActivity.m.add(highlightView);
        }
        cropImageActivity.m.invalidate();
        if (cropImageActivity.m.highlightViews.size() == 1) {
            cropImageActivity.n = cropImageActivity.m.highlightViews.get(0);
            cropImageActivity.n.r = true;
        }
    }
}
