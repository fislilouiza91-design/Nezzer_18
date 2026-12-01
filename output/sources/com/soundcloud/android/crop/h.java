package com.soundcloud.android.crop;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropImageActivity.a f48707a;

    public h(CropImageActivity.a aVar) {
        this.f48707a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i12;
        CropImageActivity cropImageActivity = CropImageActivity.this;
        if (cropImageActivity.f48655l != null) {
            HighlightView highlightView = new HighlightView(cropImageActivity.f48656m);
            int iB = cropImageActivity.f48655l.b();
            int iA = cropImageActivity.f48655l.a();
            Rect rect = new Rect(0, 0, iB, iA);
            int iMin = (Math.min(iB, iA) * 4) / 5;
            if (cropImageActivity.f48646c == 0 || cropImageActivity.f48647d == 0) {
                i12 = iMin;
            } else if (cropImageActivity.f48646c > cropImageActivity.f48647d) {
                i12 = (cropImageActivity.f48647d * iMin) / cropImageActivity.f48646c;
            } else {
                i12 = iMin;
                iMin = (cropImageActivity.f48646c * iMin) / cropImageActivity.f48647d;
            }
            int i13 = (iB - iMin) / 2;
            int i14 = (iA - i12) / 2;
            RectF rectF = new RectF(i13, i14, i13 + iMin, i14 + i12);
            Matrix unrotatedMatrix = cropImageActivity.f48656m.getUnrotatedMatrix();
            boolean z12 = (cropImageActivity.f48646c == 0 || cropImageActivity.f48647d == 0) ? false : true;
            highlightView.f48665c = new Matrix(unrotatedMatrix);
            highlightView.f48663a = rectF;
            highlightView.f48666d = new RectF(rect);
            highlightView.f48676n = z12;
            highlightView.f48677o = highlightView.f48663a.width() / highlightView.f48663a.height();
            highlightView.f48664b = highlightView.a();
            highlightView.f48667e.setARGB(125, 50, 50, 50);
            Paint paint = highlightView.f48668f;
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            highlightView.f48679q = 2.0f * highlightView.f48670h.getResources().getDisplayMetrics().density;
            Paint paint2 = highlightView.f48669g;
            paint2.setColor(highlightView.f48673k);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            highlightView.f48678p = 12.0f * highlightView.f48670h.getResources().getDisplayMetrics().density;
            highlightView.f48674l = HighlightView.ModifyMode.None;
            cropImageActivity.f48656m.add(highlightView);
        }
        cropImageActivity.f48656m.invalidate();
        if (cropImageActivity.f48656m.highlightViews.size() == 1) {
            cropImageActivity.f48657n = cropImageActivity.f48656m.highlightViews.get(0);
            cropImageActivity.f48657n.f48680r = true;
        }
    }
}
