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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.d;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanIcon extends FrameLayout implements ScanTabLayout.b {
    public static String TAG = "com.etao.feimagesearch.ui.tab.ScanIcon";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<ScanTabLayout.c> f42206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f42208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Path f42209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f42210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Scroller f42211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f42214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f42215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ValueAnimator f42216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f42217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PaintFlagsDrawFilter f42218m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScanIcon scanIcon = ScanIcon.this;
            scanIcon.b(scanIcon.f42206a);
        }
    }

    public ScanIcon(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, Bitmap bitmap, float f12, Paint paint) {
        paint.setAlpha(Math.min(Math.max(0, (int) (f12 * 255.0f)), CommonSearchBar.STROKE_ALPHA_OPAQUE));
        if (bitmap == null || bitmap.isRecycled()) {
            canvas.drawPath(this.f42209d, paint);
        } else {
            DrawFilter drawFilter = canvas.getDrawFilter();
            canvas.setDrawFilter(this.f42218m);
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            int width = getWidth();
            int i12 = this.f42212g;
            canvas.drawBitmap(bitmap, rect, new Rect(i12, i12, width - i12, getHeight() - i12), paint);
            canvas.setDrawFilter(drawFilter);
        }
        paint.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    public final void b(List<ScanTabLayout.c> list) {
        int dimension = (int) getResources().getDimension(2131165699);
        int dimension2 = (int) getResources().getDimension(2131165698);
        LinearLayout linearLayout = this.f42210e;
        try {
            linearLayout.removeAllViews();
            for (ScanTabLayout.c cVar : list) {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((dimension2 * 2) + dimension, dimension);
                layoutParams.setMargins(dimension2, 0, dimension2, 0);
                imageView.setImageDrawable(getResources().getDrawable(cVar.f42229b));
                linearLayout.addView(imageView, layoutParams);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void bind(ScanTabLayout scanTabLayout) {
        this.f42206a = scanTabLayout.getCurrentTabs();
        scanTabLayout.addTabSelectedListener(this);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new a());
        } else {
            b(this.f42206a);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        LinearLayout linearLayout;
        super.computeScroll();
        Scroller scroller = this.f42211f;
        if (!scroller.computeScrollOffset() || (linearLayout = this.f42210e) == null) {
            return;
        }
        try {
            linearLayout.scrollTo(scroller.getCurrX(), scroller.getCurrY());
            invalidate();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        try {
            canvas2 = canvas;
            try {
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                ValueAnimator valueAnimator = this.f42216k;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    a(canvas2, this.f42215j, 1.0f - this.f42217l, this.f42208c);
                }
                a(canvas2, this.f42214i, this.f42217l, this.f42208c);
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        int i12 = this.f42212g;
        try {
            canvas2.drawRoundRect(new RectF(i12 / 2, i12 / 2, getWidth() - (i12 / 2), getHeight() - (i12 / 2)), (getWidth() - (i12 / 2)) / 2, (getHeight() - (i12 / 2)) / 2, this.f42207b);
            canvas2.restore();
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ValueAnimator valueAnimator = this.f42216k;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f42216k.cancel();
            }
            Bitmap bitmap = this.f42214i;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f42214i.recycle();
                this.f42214i = null;
            }
            this.f42210e.removeAllViews();
            this.f42206a = null;
            this.f42218m = null;
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        try {
            if (this.f42209d == null) {
                Path path = new Path();
                this.f42209d = path;
                int i16 = this.f42212g;
                path.addRoundRect(new RectF(i16, i16, getWidth() - i16, getHeight() - i16), g0.a(i16, 2, getWidth(), 2), g0.a(i16, 2, getHeight(), 2), Path.Direction.CW);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.etao.feimagesearch.ui.tab.ScanTabLayout.b
    public void onTabReselected(ScanTabLayout.c cVar) {
    }

    @Override // com.etao.feimagesearch.ui.tab.ScanTabLayout.b
    public void onTabSelected(ScanTabLayout.c cVar) {
        if (this.f42206a.contains(cVar)) {
            int iIndexOf = this.f42206a.indexOf(cVar);
            LinearLayout linearLayout = this.f42210e;
            View childAt = linearLayout.getChildAt(iIndexOf);
            if (childAt == null) {
                return;
            }
            Scroller scroller = this.f42211f;
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
            }
            Bitmap bitmap = this.f42214i;
            boolean z12 = (bitmap == null || bitmap.isRecycled()) ? false : true;
            boolean z13 = cVar.f42230c > 0;
            if (z12) {
                this.f42215j = this.f42214i;
                this.f42214i = null;
            }
            if (z13) {
                try {
                    this.f42214i = BitmapFactory.decodeResource(getResources(), cVar.f42230c);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            if (z13 || z12) {
                if (this.f42216k.isRunning()) {
                    this.f42216k.cancel();
                }
                this.f42216k.start();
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

    public ScanIcon(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        int color = Color.parseColor("#4Dffffff");
        this.f42217l = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.N0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f42212g = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.f42213h = typedArrayObtainStyledAttributes.getColor(0, color);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f42212g = color;
        }
        int i13 = this.f42212g + 4;
        this.f42212g = i13;
        setPadding(i13, i13, i13, i13);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        addView(linearLayout);
        this.f42210e = linearLayout;
        this.f42211f = new Scroller(getContext());
        Paint paint = new Paint(1);
        this.f42207b = paint;
        paint.setColor(this.f42213h);
        this.f42207b.setStrokeWidth(i13);
        this.f42207b.setStyle(Paint.Style.STROKE);
        this.f42207b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        Paint paint2 = new Paint(1);
        this.f42208c = paint2;
        paint2.setColor(-1);
        this.f42218m = new PaintFlagsDrawFilter(0, 3);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f42216k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new com.etao.feimagesearch.ui.tab.a(this));
        this.f42216k.setDuration(400L);
        this.f42216k.setInterpolator(new AccelerateInterpolator());
        this.f42216k.addListener(new b(this));
    }
}
