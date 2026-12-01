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
    public final float[] f12427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f12428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f12429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Region f12433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12434j;

    public RoundedRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
        super.dispatchDraw(canvas);
        Path path = this.f12428d;
        Paint paint = this.f12429e;
        int i12 = this.f12432h;
        if (i12 > 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            paint.setStrokeWidth(i12 * 2);
            paint.setColor(this.f12431g);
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
        if (this.f12433i.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.alibaba.felin.core.foreground.ForegroundRelativeLayout, android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        RectF rectF = new RectF();
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = i12 - getPaddingRight();
        rectF.bottom = i13 - getPaddingBottom();
        Path path = this.f12428d;
        path.reset();
        if (this.f12430f) {
            float fHeight = rectF.width() >= rectF.height() ? rectF.height() : rectF.width();
            PointF pointF = new PointF(i12 / 2, i13 / 2);
            path.addCircle(pointF.x, pointF.y, fHeight / 2.0f, Path.Direction.CW);
            int i16 = this.f12434j;
            float f12 = -i16;
            path.moveTo(f12, f12);
            path.moveTo(i12 + i16, i13 + i16);
        } else {
            path.addRoundRect(rectF, this.f12427c, Path.Direction.CW);
        }
        this.f12433i.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
    }

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedRelativeLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12427c = new float[]{f, f, f, f, f, f, f, f};
        this.f12430f = false;
        this.f12434j = 10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25006d3);
        this.f12430f = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f12431g = typedArrayObtainStyledAttributes.getColor(6, -1);
        this.f12432h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        typedArrayObtainStyledAttributes.recycle();
        float f12 = dimensionPixelSize2;
        float f13 = dimensionPixelSize3;
        float f14 = dimensionPixelSize5;
        float f15 = dimensionPixelSize4;
        this.f12428d = new Path();
        this.f12433i = new Region();
        Paint paint = new Paint();
        this.f12429e = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
    }
}
