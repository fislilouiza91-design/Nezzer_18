package com.etao.feimagesearch.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HoleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f42107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f42108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f42109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bitmap f42110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Canvas f42111e;

    public HoleView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f42107a = paint;
        this.f42108b = new RectF();
        this.f42109c = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        RectF rectF = this.f42108b;
        RectF rectF2 = this.f42109c;
        rectF2.set(rectF);
        float f12 = height;
        rectF2.bottom = f12 - rectF2.bottom;
        rectF2.top = f12 - rectF2.top;
        Bitmap bitmap = this.f42110d;
        if (bitmap == null || bitmap.getHeight() != height || this.f42110d.getWidth() != width) {
            this.f42110d = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.f42111e = new Canvas(this.f42110d);
        }
        this.f42111e.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f42111e.drawColor(Color.argb(153, 0, 0, 0));
        this.f42111e.drawOval(rectF2, this.f42107a);
        canvas.drawBitmap(this.f42110d, 0.0f, 0.0f, (Paint) null);
    }

    public void setOval(RectF rectF) {
        this.f42108b = rectF;
    }

    public HoleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f42107a = paint;
        this.f42108b = new RectF();
        this.f42109c = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public HoleView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Paint paint = new Paint();
        this.f42107a = paint;
        this.f42108b = new RectF();
        this.f42109c = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
