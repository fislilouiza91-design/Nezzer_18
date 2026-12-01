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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FeisRoundImageView extends AppCompatImageView {
    public final Paint a;
    public final float b;
    public final float c;

    public FeisRoundImageView(Context context) {
        this(context, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Point point;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super/*android.widget.ImageView*/.onDraw(canvas);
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
            int i = point3.x;
            point = new Point(i, (point2.y * i) / point2.x);
        } else {
            int i2 = point3.y;
            point = new Point((point2.x * i2) / point2.y, i2);
        }
        int i3 = point.x;
        int i4 = point.y;
        rect2.set((width - i3) / 2, (height - i4) / 2, (width + i3) / 2, (height + i4) / 2);
        RectF rectF = new RectF(rect);
        Paint paint = this.a;
        paint.setAntiAlias(true);
        canvas2.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas2.drawRoundRect(rectF, this.b, this.c, paint);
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

    public FeisRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.M0);
        try {
            this.b = typedArrayObtainStyledAttributes.getDimension(0, BitmapDescriptorFactory.HUE_RED);
            this.c = typedArrayObtainStyledAttributes.getDimension(1, BitmapDescriptorFactory.HUE_RED);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
