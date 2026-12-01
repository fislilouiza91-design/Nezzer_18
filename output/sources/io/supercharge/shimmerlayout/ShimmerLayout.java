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
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShimmerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f56494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f56495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f56496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f56497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f56498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f56499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f56500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Canvas f56501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f56502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f56503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f56504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f56505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f56506n;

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float[] f56508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f56509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f56510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f56511d;

        public b(float[] fArr, int i12, int i13, int i14) {
            this.f56508a = fArr;
            this.f56509b = i12;
            this.f56510c = i13;
            this.f56511d = i14;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float[] fArr = this.f56508a;
            fArr[0] = fFloatValue;
            int i12 = (int) ((this.f56510c * fArr[0]) + this.f56509b);
            ShimmerLayout shimmerLayout = ShimmerLayout.this;
            shimmerLayout.f56493a = i12;
            if (shimmerLayout.f56493a + this.f56511d >= 0) {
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

    public static Point b(Point point, float f12, float f13, float f14) {
        float[] fArr = {point.x, point.y};
        Matrix matrix = new Matrix();
        matrix.setRotate(f12, f13, f14);
        matrix.mapPoints(fArr);
        return new Point((int) fArr[0], (int) fArr[1]);
    }

    private Bitmap getDestinationBitmap() {
        Bitmap bitmapCreateBitmap;
        if (this.f56499g == null) {
            int width = getWidth();
            int height = getHeight();
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError unused) {
                System.gc();
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            }
            this.f56499g = bitmapCreateBitmap;
        }
        return this.f56499g;
    }

    private Animator getShimmerAnimation() {
        Rect rect;
        ValueAnimator valueAnimator = this.f56496d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f56494b == null) {
            int width = getWidth() / 2;
            if (this.f56506n == 0) {
                double d12 = width;
                rect = new Rect((int) (0.25d * d12), 0, (int) (d12 * 0.75d), getHeight());
            } else {
                int height = (int) (((double) getHeight()) * 0.5d);
                int i12 = (int) (((double) width) * 0.75d);
                Point point = new Point(i12, 0);
                Point point2 = new Point(i12, height);
                float f12 = width / 2;
                Point pointB = b(point, this.f56506n, f12, getHeight() / 2);
                Point pointB2 = b(point2, this.f56506n, f12, getHeight() / 2);
                double d13 = pointB.x;
                double d14 = pointB2.x;
                double d15 = -pointB.y;
                double d16 = (((double) (-pointB2.y)) - d15) / (d14 - d13);
                Point point3 = new Point((int) ((0.0d - (d15 - (d13 * d16))) / d16), 0);
                int height2 = (getHeight() / 2) - ((int) Math.ceil(Math.sqrt(Math.pow(pointB2.y - point3.y, 2.0d) + Math.pow(pointB2.x - point3.x, 2.0d))));
                int i13 = width - point3.x;
                rect = new Rect(i13, height2, width - i13, getHeight() - height2);
            }
            this.f56494b = rect;
        }
        int width2 = getWidth();
        int i14 = -width2;
        int iWidth = this.f56494b.width();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f56496d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f56504l);
        this.f56496d.setRepeatCount(-1);
        this.f56496d.addUpdateListener(new b(new float[1], i14, width2 - i14, iWidth));
        return this.f56496d;
    }

    private Bitmap getSourceMaskBitmap() {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.f56500h;
        if (bitmap != null) {
            return bitmap;
        }
        int iWidth = this.f56494b.width();
        int height = getHeight();
        int i12 = this.f56505m;
        int iArgb = Color.argb(0, Color.red(i12), Color.green(i12), Color.blue(i12));
        int i13 = this.f56494b.left;
        float f12 = -i13;
        float f13 = i13 + iWidth;
        int i14 = this.f56505m;
        LinearGradient linearGradient = new LinearGradient(f12, 0.0f, f13, 0.0f, new int[]{iArgb, i14, i14, iArgb}, new float[]{0.25f, 0.47f, 0.53f, 0.75f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setShader(linearGradient);
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, height, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, height, Bitmap.Config.ARGB_8888);
        }
        this.f56500h = bitmapCreateBitmap;
        Canvas canvas = new Canvas(this.f56500h);
        canvas.rotate(this.f56506n, iWidth / 2, height / 2);
        Rect rect = this.f56494b;
        int i15 = rect.left;
        canvas.drawRect(-i15, rect.top, iWidth + i15, rect.bottom, paint);
        return this.f56500h;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f56496d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f56496d.removeAllUpdateListeners();
        }
        this.f56496d = null;
        this.f56502j = false;
        Bitmap bitmap = this.f56500h;
        if (bitmap != null) {
            bitmap.recycle();
            this.f56500h = null;
        }
        Bitmap bitmap2 = this.f56499g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f56499g = null;
        }
        this.f56501i = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.f56502j || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
        Bitmap destinationBitmap = getDestinationBitmap();
        this.f56497e = destinationBitmap;
        if (destinationBitmap == null) {
            return;
        }
        if (this.f56501i == null) {
            this.f56501i = new Canvas(this.f56497e);
        }
        Canvas canvas2 = this.f56501i;
        Bitmap sourceMaskBitmap = getSourceMaskBitmap();
        this.f56498f = sourceMaskBitmap;
        if (sourceMaskBitmap != null) {
            canvas2.save();
            int i12 = this.f56493a;
            canvas2.clipRect(i12, 0, this.f56498f.getWidth() + i12, getHeight());
            super.dispatchDraw(canvas2);
            canvas2.drawBitmap(this.f56498f, this.f56493a, 0.0f, this.f56495c);
            canvas2.restore();
            this.f56498f = null;
        }
        canvas.save();
        int i13 = this.f56493a;
        canvas.clipRect(i13, 0, this.f56494b.width() + i13, getHeight());
        canvas.drawBitmap(this.f56497e, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        this.f56497e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    public void setShimmerAngle(int i12) {
        if (i12 < 0 || 30 < i12) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", 0, 30));
        }
        this.f56506n = i12;
        if (this.f56502j) {
            a();
            startShimmerAnimation();
        }
    }

    public void setShimmerAnimationDuration(int i12) {
        this.f56504l = i12;
        if (this.f56502j) {
            a();
            startShimmerAnimation();
        }
    }

    public void setShimmerColor(int i12) {
        this.f56505m = i12;
        if (this.f56502j) {
            a();
            startShimmerAnimation();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i12) {
        super.setVisibility(i12);
        if (i12 != 0) {
            stopShimmerAnimation();
        } else if (this.f56503k) {
            startShimmerAnimation();
        }
    }

    public void startShimmerAnimation() {
        if (this.f56502j) {
            return;
        }
        if (getWidth() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
        } else {
            getShimmerAnimation().start();
            this.f56502j = true;
        }
    }

    public void stopShimmerAnimation() {
        a();
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i12) {
        int color;
        super(context, attributeSet, i12);
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.f56495c = paint;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.f25066o3, 0, 0);
        try {
            this.f56506n = typedArrayObtainStyledAttributes.getInteger(0, 20);
            this.f56504l = typedArrayObtainStyledAttributes.getInteger(1, 1500);
            if (Build.VERSION.SDK_INT >= 23) {
                color = getContext().getColor(2131100992);
            } else {
                color = getResources().getColor(2131100992);
            }
            this.f56505m = typedArrayObtainStyledAttributes.getColor(3, color);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.f56503k = z12;
            typedArrayObtainStyledAttributes.recycle();
            setShimmerAngle(this.f56506n);
            if (z12 && getVisibility() == 0) {
                startShimmerAnimation();
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
