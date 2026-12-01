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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CustomBottomLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f42201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f42205e;

    public CustomBottomLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        try {
            if (this.f42201a == null) {
                Paint paint = new Paint();
                this.f42201a = paint;
                paint.setAntiAlias(true);
                this.f42201a.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), this.f42203c, this.f42204d, Shader.TileMode.CLAMP));
            }
            canvas2 = canvas;
            try {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), CommonSearchBar.STROKE_ALPHA_OPAQUE, 31);
                try {
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f42201a);
                    float f12 = this.f42205e;
                    if (f12 > 0.0f) {
                        canvas2.drawRoundRect(new RectF(0.0f, -f12, getWidth(), f12), f12, f12, this.f42202b);
                    }
                    canvas2.restore();
                } catch (Throwable th2) {
                    th = th2;
                    canvas2 = canvas2;
                    th.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    public void updateBgColors(int i12, int i13) {
        try {
            this.f42203c = i12;
            this.f42204d = i13;
            Paint paint = this.f42201a;
            if (paint != null) {
                paint.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), this.f42203c, this.f42204d, Shader.TileMode.CLAMP));
            }
            invalidate();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public CustomBottomLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomBottomLayout(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f42203c = -16777216;
        this.f42204d = -16777216;
        this.f42205e = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.L0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f42205e = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            this.f42203c = typedArrayObtainStyledAttributes.getColor(0, -16777216);
            this.f42204d = typedArrayObtainStyledAttributes.getColor(1, -16777216);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.f42202b = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
