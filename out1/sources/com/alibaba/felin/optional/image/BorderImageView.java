package com.alibaba.felin.optional.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BorderImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f10752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10753c;

    public BorderImageView(Context context) {
        super(context);
        this.f10751a = -1;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.f10751a == -1 || this.f10752b == null || (rect = this.f10753c) == null) {
            return;
        }
        canvas.getClipBounds(rect);
        this.f10753c.bottom--;
        this.f10752b.setColor(this.f10751a);
        this.f10752b.setAntiAlias(true);
        this.f10752b.setStyle(Paint.Style.STROKE);
        canvas.drawRect(this.f10753c, this.f10752b);
    }

    public BorderImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f10751a = -1;
        if (context == null || attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.H)) == null) {
            return;
        }
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.f10751a = color;
        if (color != -1) {
            Paint paint = new Paint();
            this.f10752b = paint;
            paint.setColor(this.f10751a);
            this.f10753c = new Rect();
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
