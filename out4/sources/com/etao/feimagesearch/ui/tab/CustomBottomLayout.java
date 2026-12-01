package com.etao.feimagesearch.ui.tab;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CustomBottomLayout extends LinearLayout {
    public Paint a;
    public final Paint b;
    public int c;
    public int d;
    public final float e;

    public CustomBottomLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        try {
            if (this.a == null) {
                Paint paint = new Paint();
                this.a = paint;
                paint.setAntiAlias(true);
                this.a.setShader(new LinearGradient(getMeasuredWidth() / 2, BitmapDescriptorFactory.HUE_RED, getMeasuredWidth() / 2, getMeasuredHeight(), this.c, this.d, Shader.TileMode.CLAMP));
            }
            canvas2 = canvas;
            try {
                canvas2.saveLayerAlpha(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), 255, 31);
                try {
                    canvas2.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), this.a);
                    float f = this.e;
                    if (f > BitmapDescriptorFactory.HUE_RED) {
                        canvas2.drawRoundRect(new RectF(BitmapDescriptorFactory.HUE_RED, -f, getWidth(), f), f, f, this.b);
                    }
                    canvas2.restore();
                } catch (Throwable th) {
                    th = th;
                    canvas2 = canvas2;
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    public void updateBgColors(int i, int i2) {
        try {
            this.c = i;
            this.d = i2;
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(new LinearGradient(getMeasuredWidth() / 2, BitmapDescriptorFactory.HUE_RED, getMeasuredWidth() / 2, getMeasuredHeight(), this.c, this.d, Shader.TileMode.CLAMP));
            }
            invalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public CustomBottomLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomBottomLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -16777216;
        this.d = -16777216;
        this.e = BitmapDescriptorFactory.HUE_RED;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.L0);
        if (typedArrayObtainStyledAttributes != null) {
            this.e = typedArrayObtainStyledAttributes.getDimension(2, BitmapDescriptorFactory.HUE_RED);
            this.c = typedArrayObtainStyledAttributes.getColor(0, -16777216);
            this.d = typedArrayObtainStyledAttributes.getColor(1, -16777216);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
