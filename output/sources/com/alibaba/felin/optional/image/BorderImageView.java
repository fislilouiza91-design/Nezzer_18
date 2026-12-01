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
    public final int f12860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f12861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f12862c;

    public BorderImageView(Context context) {
        super(context);
        this.f12860a = -1;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.f12860a == -1 || this.f12861b == null || (rect = this.f12862c) == null) {
            return;
        }
        canvas.getClipBounds(rect);
        this.f12862c.bottom--;
        this.f12861b.setColor(this.f12860a);
        this.f12861b.setAntiAlias(true);
        this.f12861b.setStyle(Paint.Style.STROKE);
        canvas.drawRect(this.f12862c, this.f12861b);
    }

    public BorderImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f12860a = -1;
        if (context == null || attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.H)) == null) {
            return;
        }
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.f12860a = color;
        if (color != -1) {
            Paint paint = new Paint();
            this.f12861b = paint;
            paint.setColor(this.f12860a);
            this.f12862c = new Rect();
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
