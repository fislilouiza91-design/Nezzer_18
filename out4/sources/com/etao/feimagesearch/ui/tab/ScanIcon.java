package com.etao.feimagesearch.ui.tab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DrawFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.g0;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanIcon extends FrameLayout implements ScanTabLayout.b {
    public static String TAG = "com.etao.feimagesearch.ui.tab.ScanIcon";
    public List<ScanTabLayout.c> a;
    public final Paint b;
    public final Paint c;
    public Path d;
    public final LinearLayout e;
    public final Scroller f;
    public final int g;
    public final int h;
    public Bitmap i;
    public Bitmap j;
    public final ValueAnimator k;
    public float l;
    public PaintFlagsDrawFilter m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScanIcon scanIcon = ScanIcon.this;
            scanIcon.b(scanIcon.a);
        }
    }

    public ScanIcon(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, Bitmap bitmap, float f, Paint paint) {
        paint.setAlpha(Math.min(Math.max(0, (int) (f * 255.0f)), 255));
        if (bitmap == null || bitmap.isRecycled()) {
            canvas.drawPath(this.d, paint);
        } else {
            DrawFilter drawFilter = canvas.getDrawFilter();
            canvas.setDrawFilter(this.m);
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            int width = getWidth();
            int i = this.g;
            canvas.drawBitmap(bitmap, rect, new Rect(i, i, width - i, getHeight() - i), paint);
            canvas.setDrawFilter(drawFilter);
        }
        paint.setAlpha(255);
    }

    public final void b(List<ScanTabLayout.c> list) {
        int dimension = (int) getResources().getDimension(2131165699);
        int dimension2 = (int) getResources().getDimension(2131165698);
        LinearLayout linearLayout = this.e;
        try {
            linearLayout.removeAllViews();
            for (ScanTabLayout.c cVar : list) {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((dimension2 * 2) + dimension, dimension);
                layoutParams.setMargins(dimension2, 0, dimension2, 0);
                imageView.setImageDrawable(getResources().getDrawable(cVar.b));
                linearLayout.addView(imageView, layoutParams);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void bind(ScanTabLayout scanTabLayout) {
        this.a = scanTabLayout.getCurrentTabs();
        scanTabLayout.addTabSelectedListener(this);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new a());
        } else {
            b(this.a);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        LinearLayout linearLayout;
        super.computeScroll();
        Scroller scroller = this.f;
        if (!scroller.computeScrollOffset() || (linearLayout = this.e) == null) {
            return;
        }
        try {
            linearLayout.scrollTo(scroller.getCurrX(), scroller.getCurrY());
            invalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        try {
            canvas2 = canvas;
            try {
                canvas2.saveLayer(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), null, 31);
                ValueAnimator valueAnimator = this.k;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    a(canvas2, this.j, 1.0f - this.l, this.c);
                }
                a(canvas2, this.i, this.l, this.c);
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        int i = this.g;
        try {
            canvas2.drawRoundRect(new RectF(i / 2, i / 2, getWidth() - (i / 2), getHeight() - (i / 2)), (getWidth() - (i / 2)) / 2, (getHeight() - (i / 2)) / 2, this.b);
            canvas2.restore();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k.cancel();
            }
            Bitmap bitmap = this.i;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.i.recycle();
                this.i = null;
            }
            this.e.removeAllViews();
            this.a = null;
            this.m = null;
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        try {
            if (this.d == null) {
                Path path = new Path();
                this.d = path;
                int i5 = this.g;
                path.addRoundRect(new RectF(i5, i5, getWidth() - i5, getHeight() - i5), g0.a(i5, 2, getWidth(), 2), g0.a(i5, 2, getHeight(), 2), Path.Direction.CW);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.etao.feimagesearch.ui.tab.ScanTabLayout.b
    public void onTabReselected(ScanTabLayout.c cVar) {
    }

    @Override // com.etao.feimagesearch.ui.tab.ScanTabLayout.b
    public void onTabSelected(ScanTabLayout.c cVar) {
        if (this.a.contains(cVar)) {
            int iIndexOf = this.a.indexOf(cVar);
            LinearLayout linearLayout = this.e;
            View childAt = linearLayout.getChildAt(iIndexOf);
            if (childAt == null) {
                return;
            }
            Scroller scroller = this.f;
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
            }
            Bitmap bitmap = this.i;
            boolean z = (bitmap == null || bitmap.isRecycled()) ? false : true;
            boolean z2 = cVar.c > 0;
            if (z) {
                this.j = this.i;
                this.i = null;
            }
            if (z2) {
                try {
                    this.i = BitmapFactory.decodeResource(getResources(), cVar.c);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (z2 || z) {
                if (this.k.isRunning()) {
                    this.k.cancel();
                }
                this.k.start();
            }
            scroller.startScroll(linearLayout.getScrollX(), 0, ((childAt.getLeft() + ((int) (((double) childAt.getWidth()) / 2.0d))) - (linearLayout.getWidth() / 2)) - linearLayout.getScrollX(), 0, 400);
            invalidate();
        }
    }

    @Override // com.etao.feimagesearch.ui.tab.ScanTabLayout.b
    public void onTabUnselected(ScanTabLayout.c cVar) {
    }

    public ScanIcon(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanIcon(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int color = Color.parseColor("#4Dffffff");
        this.l = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.N0);
        if (typedArrayObtainStyledAttributes != null) {
            this.g = (int) typedArrayObtainStyledAttributes.getDimension(1, BitmapDescriptorFactory.HUE_RED);
            this.h = typedArrayObtainStyledAttributes.getColor(0, color);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.g = color;
        }
        int i2 = this.g + 4;
        this.g = i2;
        setPadding(i2, i2, i2, i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        addView(linearLayout);
        this.e = linearLayout;
        this.f = new Scroller(getContext());
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(this.h);
        this.b.setStrokeWidth(i2);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setColor(-1);
        this.m = new PaintFlagsDrawFilter(0, 3);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new com.etao.feimagesearch.ui.tab.a(this));
        this.k.setDuration(400L);
        this.k.setInterpolator(new AccelerateInterpolator());
        this.k.addListener(new b(this));
    }
}
