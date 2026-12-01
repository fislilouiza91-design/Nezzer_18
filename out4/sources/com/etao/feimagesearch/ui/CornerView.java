package com.etao.feimagesearch.ui;

import android.app.Application;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CornerView extends View {
    public static final float d;
    public final Paint a;
    public float[] b;
    public final RectF c;

    static {
        Application applicationA = am1.d.b.a();
        d = applicationA == null ? BitmapDescriptorFactory.HUE_RED : applicationA.getResources().getDisplayMetrics().density * 3.5f;
    }

    public CornerView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        long jCurrentTimeMillis = System.currentTimeMillis() % 1500;
        if (this.b == null) {
            return;
        }
        int i = 0;
        while (true) {
            float[] fArr = this.b;
            if (i >= fArr.length) {
                invalidate();
                return;
            }
            int i2 = (int) (width * fArr[i]);
            int i3 = (int) (height * fArr[i + 1]);
            float f = (d * ((((long) (i * 100)) + jCurrentTimeMillis) % 1500)) / 1500.0f;
            RectF rectF = this.c;
            float f2 = i2;
            float f3 = i3;
            rectF.set(f2 - f, f3 - f, f2 + f, f3 + f);
            canvas.drawRoundRect(rectF, f, f, this.a);
            i += 2;
        }
    }

    public void setData(float[] fArr) {
        this.b = fArr;
        invalidate();
    }

    public CornerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CornerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.a = paint;
        this.c = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
    }
}
