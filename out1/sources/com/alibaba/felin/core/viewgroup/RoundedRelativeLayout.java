package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.felin.core.foreground.ForegroundRelativeLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundedRelativeLayout extends ForegroundRelativeLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f10318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f10319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f10320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Region f10324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10325j;

    public RoundedRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
        super.dispatchDraw(canvas);
        Path path = this.f10319d;
        Paint paint = this.f10320e;
        int i10 = this.f10323h;
        if (i10 > 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            paint.setStrokeWidth(i10 * 2);
            paint.setColor(this.f10322g);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawPath(path, paint);
        }
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f10324i.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.alibaba.felin.core.foreground.ForegroundRelativeLayout, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        RectF rectF = new RectF();
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = i10 - getPaddingRight();
        rectF.bottom = i11 - getPaddingBottom();
        Path path = this.f10319d;
        path.reset();
        if (this.f10321f) {
            float fHeight = rectF.width() >= rectF.height() ? rectF.height() : rectF.width();
            PointF pointF = new PointF(i10 / 2, i11 / 2);
            path.addCircle(pointF.x, pointF.y, fHeight / 2.0f, Path.Direction.CW);
            int i14 = this.f10325j;
            float f10 = -i14;
            path.moveTo(f10, f10);
            path.moveTo(i10 + i14, i11 + i14);
        } else {
            path.addRoundRect(rectF, this.f10318c, Path.Direction.CW);
        }
        this.f10324i.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
    }

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10318c = new float[]{f, f, f, f, f, f, f, f};
        this.f10321f = false;
        this.f10325j = 10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.d3);
        this.f10321f = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f10322g = typedArrayObtainStyledAttributes.getColor(6, -1);
        this.f10323h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        typedArrayObtainStyledAttributes.recycle();
        float f10 = dimensionPixelSize2;
        float f11 = dimensionPixelSize3;
        float f12 = dimensionPixelSize5;
        float f13 = dimensionPixelSize4;
        this.f10319d = new Path();
        this.f10324i = new Region();
        Paint paint = new Paint();
        this.f10320e = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
    }
}
