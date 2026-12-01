package com.alibaba.felin.core.listitem;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDListItemCircularIconView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f11796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f11797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f11798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffXfermode f11799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f11800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    public int f11801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11802g;

    public MDListItemCircularIconView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        setLayerType(1, null);
        this.f11799d = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint = new Paint();
        this.f11796a = paint;
        paint.setAntiAlias(true);
        this.f11796a.setStyle(Paint.Style.FILL);
        this.f11801f = a.b(getContext());
        this.f11802g = true;
    }

    @Nullable
    public final Bitmap b(@Nullable Drawable drawable) {
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (drawable == null || measuredWidth <= 0 || measuredHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i12 = (measuredWidth - intrinsicWidth) / 2;
        int i13 = (measuredHeight - intrinsicHeight) / 2;
        drawable.setBounds(i12, i13, intrinsicWidth + i12, intrinsicHeight + i13);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public Drawable getIconDrawable() {
        return this.f11800e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas.getHeight() <= 0 || canvas.getWidth() <= 0 || this.f11798c == null) {
            return;
        }
        int iSave = canvas.save();
        this.f11796a.setColor(this.f11801f);
        this.f11796a.setXfermode(null);
        canvas.drawOval(this.f11797b, this.f11796a);
        if (this.f11802g) {
            this.f11796a.setColor(-1);
            this.f11796a.setXfermode(this.f11799d);
            canvas.drawBitmap(this.f11798c, 0.0f, 0.0f, this.f11796a);
        } else {
            this.f11800e.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        this.f11797b = new RectF(0.0f, 0.0f, i12, i13);
        Bitmap bitmapB = b(this.f11800e);
        if (bitmapB != null) {
            Bitmap bitmap = this.f11798c;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f11798c.recycle();
            }
            this.f11798c = bitmapB;
        }
    }

    public void setCircleColor(@ColorInt int i12) {
        this.f11801f = i12;
        invalidate();
    }

    public void setIconDrawable(Drawable drawable) {
        this.f11800e = drawable;
        Bitmap bitmapB = b(drawable);
        if (bitmapB != null) {
            Bitmap bitmap = this.f11798c;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f11798c.recycle();
            }
            this.f11798c = bitmapB;
        }
        invalidate();
    }

    public void setMask(boolean z12) {
        this.f11802g = z12;
        invalidate();
    }

    public MDListItemCircularIconView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
