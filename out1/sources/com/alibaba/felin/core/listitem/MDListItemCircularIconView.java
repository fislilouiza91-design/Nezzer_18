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
    public Paint f9687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f9688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f9689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffXfermode f9690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f9691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    public int f9692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9693g;

    public MDListItemCircularIconView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        setLayerType(1, null);
        this.f9690d = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint = new Paint();
        this.f9687a = paint;
        paint.setAntiAlias(true);
        this.f9687a.setStyle(Paint.Style.FILL);
        this.f9692f = a.b(getContext());
        this.f9693g = true;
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
        int i10 = (measuredWidth - intrinsicWidth) / 2;
        int i11 = (measuredHeight - intrinsicHeight) / 2;
        drawable.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public Drawable getIconDrawable() {
        return this.f9691e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas.getHeight() <= 0 || canvas.getWidth() <= 0 || this.f9689c == null) {
            return;
        }
        int iSave = canvas.save();
        this.f9687a.setColor(this.f9692f);
        this.f9687a.setXfermode(null);
        canvas.drawOval(this.f9688b, this.f9687a);
        if (this.f9693g) {
            this.f9687a.setColor(-1);
            this.f9687a.setXfermode(this.f9690d);
            canvas.drawBitmap(this.f9689c, 0.0f, 0.0f, this.f9687a);
        } else {
            this.f9691e.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f9688b = new RectF(0.0f, 0.0f, i10, i11);
        Bitmap bitmapB = b(this.f9691e);
        if (bitmapB != null) {
            Bitmap bitmap = this.f9689c;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f9689c.recycle();
            }
            this.f9689c = bitmapB;
        }
    }

    public void setCircleColor(@ColorInt int i10) {
        this.f9692f = i10;
        invalidate();
    }

    public void setIconDrawable(Drawable drawable) {
        this.f9691e = drawable;
        Bitmap bitmapB = b(drawable);
        if (bitmapB != null) {
            Bitmap bitmap = this.f9689c;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f9689c.recycle();
            }
            this.f9689c = bitmapB;
        }
        invalidate();
    }

    public void setMask(boolean z10) {
        this.f9693g = z10;
        invalidate();
    }

    public MDListItemCircularIconView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
