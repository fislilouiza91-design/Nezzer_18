package io.supercharge.shimmerlayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.aliexpress.android.aeaicart.ui.widget.h;
import com.aliexpress.app.d;
import com.taobao.phenix.builder.SchedulerBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShimmerLayout extends FrameLayout {
    public int a;
    public Rect b;
    public final Paint c;
    public ValueAnimator d;
    public Bitmap e;
    public Bitmap f;
    public Bitmap g;
    public Bitmap h;
    public Canvas i;
    public boolean j;
    public final boolean k;
    public int l;
    public int m;
    public int n;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ShimmerLayout shimmerLayout = ShimmerLayout.this;
            ShimmerLayout.access$000(shimmerLayout, this);
            shimmerLayout.startShimmerAnimation();
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float[] a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public b(float[] fArr, int i, int i2, int i3) {
            this.a = fArr;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float[] fArr = this.a;
            fArr[0] = fFloatValue;
            int i = (int) ((this.c * fArr[0]) + this.b);
            ShimmerLayout shimmerLayout = ShimmerLayout.this;
            shimmerLayout.a = i;
            if (shimmerLayout.a + this.d >= 0) {
                shimmerLayout.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    public static void access$000(ShimmerLayout shimmerLayout, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        shimmerLayout.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static Point b(Point point, float f, float f2, float f3) {
        float[] fArr = {point.x, point.y};
        Matrix matrix = new Matrix();
        matrix.setRotate(f, f2, f3);
        matrix.mapPoints(fArr);
        return new Point((int) fArr[0], (int) fArr[1]);
    }

    private Bitmap getDestinationBitmap() {
        Bitmap bitmapCreateBitmap;
        if (this.g == null) {
            int width = getWidth();
            int height = getHeight();
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError unused) {
                System.gc();
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            }
            this.g = bitmapCreateBitmap;
        }
        return this.g;
    }

    private Animator getShimmerAnimation() {
        Rect rect;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.b == null) {
            int width = getWidth() / 2;
            if (this.n == 0) {
                double d = width;
                rect = new Rect((int) (0.25d * d), 0, (int) (d * 0.75d), getHeight());
            } else {
                int height = (int) (((double) getHeight()) * 0.5d);
                int i = (int) (((double) width) * 0.75d);
                Point point = new Point(i, 0);
                Point point2 = new Point(i, height);
                float f = width / 2;
                Point pointB = b(point, this.n, f, getHeight() / 2);
                Point pointB2 = b(point2, this.n, f, getHeight() / 2);
                double d2 = pointB.x;
                double d3 = pointB2.x;
                double d4 = -pointB.y;
                double d5 = (((double) (-pointB2.y)) - d4) / (d3 - d2);
                Point point3 = new Point((int) ((0.0d - (d4 - (d2 * d5))) / d5), 0);
                int height2 = (getHeight() / 2) - ((int) Math.ceil(Math.sqrt(Math.pow(pointB2.y - point3.y, 2.0d) + Math.pow(pointB2.x - point3.x, 2.0d))));
                int i2 = width - point3.x;
                rect = new Rect(i2, height2, width - i2, getHeight() - height2);
            }
            this.b = rect;
        }
        int width2 = getWidth();
        int i3 = -width2;
        int iWidth = this.b.width();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.l);
        this.d.setRepeatCount(-1);
        this.d.addUpdateListener(new b(new float[1], i3, width2 - i3, iWidth));
        return this.d;
    }

    private Bitmap getSourceMaskBitmap() {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            return bitmap;
        }
        int iWidth = this.b.width();
        int height = getHeight();
        int i = this.m;
        int iArgb = Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
        int i2 = this.b.left;
        float f = -i2;
        float f2 = i2 + iWidth;
        int i3 = this.m;
        LinearGradient linearGradient = new LinearGradient(f, 0.0f, f2, 0.0f, new int[]{iArgb, i3, i3, iArgb}, new float[]{0.25f, 0.47f, 0.53f, 0.75f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setShader(linearGradient);
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, height, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, height, Bitmap.Config.ARGB_8888);
        }
        this.h = bitmapCreateBitmap;
        Canvas canvas = new Canvas(this.h);
        canvas.rotate(this.n, iWidth / 2, height / 2);
        Rect rect = this.b;
        int i4 = rect.left;
        canvas.drawRect(-i4, rect.top, iWidth + i4, rect.bottom, paint);
        return this.h;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.d.removeAllUpdateListeners();
        }
        this.d = null;
        this.j = false;
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            bitmap.recycle();
            this.h = null;
        }
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.g = null;
        }
        this.i = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.j || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
        Bitmap destinationBitmap = getDestinationBitmap();
        this.e = destinationBitmap;
        if (destinationBitmap == null) {
            return;
        }
        if (this.i == null) {
            this.i = new Canvas(this.e);
        }
        Canvas canvas2 = this.i;
        Bitmap sourceMaskBitmap = getSourceMaskBitmap();
        this.f = sourceMaskBitmap;
        if (sourceMaskBitmap != null) {
            canvas2.save();
            int i = this.a;
            canvas2.clipRect(i, 0, this.f.getWidth() + i, getHeight());
            super.dispatchDraw(canvas2);
            canvas2.drawBitmap(this.f, this.a, 0.0f, this.c);
            canvas2.restore();
            this.f = null;
        }
        canvas.save();
        int i2 = this.a;
        canvas.clipRect(i2, 0, this.b.width() + i2, getHeight());
        canvas.drawBitmap(this.e, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        this.e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    public void setShimmerAngle(int i) {
        if (i < 0 || 30 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", 0, 30));
        }
        this.n = i;
        if (this.j) {
            a();
            startShimmerAnimation();
        }
    }

    public void setShimmerAnimationDuration(int i) {
        this.l = i;
        if (this.j) {
            a();
            startShimmerAnimation();
        }
    }

    public void setShimmerColor(int i) {
        this.m = i;
        if (this.j) {
            a();
            startShimmerAnimation();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            stopShimmerAnimation();
        } else if (this.k) {
            startShimmerAnimation();
        }
    }

    public void startShimmerAnimation() {
        if (this.j) {
            return;
        }
        if (getWidth() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
        } else {
            getShimmerAnimation().start();
            this.j = true;
        }
    }

    public void stopShimmerAnimation() {
        a();
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        int color;
        super(context, attributeSet, i);
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.o3, 0, 0);
        try {
            this.n = typedArrayObtainStyledAttributes.getInteger(0, 20);
            this.l = typedArrayObtainStyledAttributes.getInteger(1, SchedulerBuilder.DEFAULT_PATIENCE_CAPACITY);
            if (Build.VERSION.SDK_INT >= 23) {
                color = h.a(getContext());
            } else {
                color = getResources().getColor(2131100992);
            }
            this.m = typedArrayObtainStyledAttributes.getColor(3, color);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.k = z;
            typedArrayObtainStyledAttributes.recycle();
            setShimmerAngle(this.n);
            if (z && getVisibility() == 0) {
                startShimmerAnimation();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
