package com.etao.feimagesearch.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FeisRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f42104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f42105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f42106c;

    public FeisRoundImageView(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Point point;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        Rect rect2 = new Rect(0, 0, width, height);
        Point point2 = new Point(getWidth(), getHeight());
        Point point3 = new Point(width, height);
        if (point2.x / point2.y > point3.x / point3.y) {
            int i12 = point3.x;
            point = new Point(i12, (point2.y * i12) / point2.x);
        } else {
            int i13 = point3.y;
            point = new Point((point2.x * i13) / point2.y, i13);
        }
        int i14 = point.x;
        int i15 = point.y;
        rect2.set((width - i14) / 2, (height - i15) / 2, (width + i14) / 2, (height + i15) / 2);
        RectF rectF = new RectF(rect);
        Paint paint = this.f42104a;
        paint.setAntiAlias(true);
        canvas2.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas2.drawRoundRect(rectF, this.f42105b, this.f42106c, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas2.drawBitmap(bitmap, rect2, rect, paint);
        Rect rect3 = new Rect(0, 0, getWidth(), getHeight());
        Rect rect4 = new Rect(0, 0, getWidth(), getHeight());
        paint.reset();
        canvas.drawBitmap(bitmapCreateBitmap, rect3, rect4, paint);
    }

    public FeisRoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FeisRoundImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f42104a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.M0);
        try {
            this.f42105b = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.f42106c = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
