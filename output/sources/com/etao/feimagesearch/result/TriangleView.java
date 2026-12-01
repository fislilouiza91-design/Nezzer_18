package com.etao.feimagesearch.result;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TriangleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f41959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f41960b;

    public TriangleView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f41959a = paint;
        paint.setColor(Color.parseColor("#FD384F"));
        this.f41959a.setStyle(Paint.Style.FILL);
        this.f41960b = new Path();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        this.f41960b.moveTo(width / 2, getHeight());
        this.f41960b.lineTo(0.0f, 0.0f);
        this.f41960b.lineTo(width, 0.0f);
        this.f41960b.close();
        canvas.drawPath(this.f41960b, this.f41959a);
    }

    public TriangleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public TriangleView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }
}
