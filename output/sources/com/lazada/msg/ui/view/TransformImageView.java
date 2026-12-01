package com.lazada.msg.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TransformImageView extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int BOTTOM_EDGE_REACHED = 8;
    public static final float DEFAULT_ZOOM_MAX = 4.0f;
    public static final float DEFAULT_ZOOM_MIN = 0.25f;
    public static final float DEFAULT_ZOOM_STEP = 0.2f;
    public static int LEFT_EDGE_REACHED = 1;
    public static int RIGHT_EDGE_REACHED = 4;
    public static int TOP_EDGE_REACHED = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f48339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView.ScaleType f48340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AccelerateDecelerateInterpolator f48341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f48342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f48343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f48344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f48345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f48346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f48347i;
    protected Matrix mBaseMatrix;
    protected final Matrix mDisplayMatrix;
    protected Matrix mTransformMatrix;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1492999264")) {
                iSurgeon.surgeon$dispatch("1492999264", new Object[]{this});
            } else {
                TransformImageView transformImageView = TransformImageView.this;
                transformImageView.setImageDrawable(transformImageView.getDrawable());
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-314455199")) {
                iSurgeon.surgeon$dispatch("-314455199", new Object[]{this});
            } else {
                TransformImageView transformImageView = TransformImageView.this;
                transformImageView.setImageDrawable(transformImageView.getDrawable());
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f48350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f48351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f48352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f48353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f48354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f48355f;

        public c(long j12, float f12, float f13, float f14, float f15, float f16) {
            this.f48350a = j12;
            this.f48351b = f12;
            this.f48352c = f13;
            this.f48353d = f14;
            this.f48354e = f15;
            this.f48355f = f16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2121909662")) {
                iSurgeon.surgeon$dispatch("-2121909662", new Object[]{this});
                return;
            }
            float fCurrentTimeMillis = (System.currentTimeMillis() - this.f48350a) / this.f48351b;
            boolean z12 = fCurrentTimeMillis < 1.0f;
            float fMax = Math.max(Math.min(fCurrentTimeMillis, 1.0f), 0.0f);
            TransformImageView transformImageView = TransformImageView.this;
            float interpolation = transformImageView.f48341c.getInterpolation(fMax);
            float f12 = this.f48353d;
            float f13 = this.f48352c;
            transformImageView.zoomToSpecial(androidx.appcompat.graphics.drawable.a.a(f12, f13, interpolation, f13), this.f48354e, this.f48355f);
            if (z12) {
                transformImageView.post(this);
            }
        }
    }

    public interface d {
    }

    public static class e implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Matrix a(TransformImageView transformImageView, int i12, int i13, int i14, int i15, Matrix matrix) {
            float fMin;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1112491201")) {
                return (Matrix) iSurgeon.surgeon$dispatch("1112491201", new Object[]{this, transformImageView, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), matrix});
            }
            float f12 = i12;
            float f13 = i13;
            float f14 = f12 * 2.0f;
            float f15 = f13 * 2.0f;
            if (i14 < i15) {
                fMin = i14 / f12;
            } else {
                float f16 = i14;
                fMin = (f14 > f16 || f15 > ((float) i15)) ? Math.min(f16 / f12, i15 / f13) : 1.5f;
            }
            matrix.reset();
            matrix.postScale(fMin, fMin);
            float f17 = f13 * fMin;
            float f18 = i15;
            if (f17 > f18) {
                matrix.postTranslate((i14 - (f12 * fMin)) / 2.0f, 0.0f);
                return matrix;
            }
            matrix.postTranslate((i14 - (f12 * fMin)) / 2.0f, (f18 - f17) / 2.0f);
            return matrix;
        }
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    private int getAvailableHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850130651") ? ((Integer) iSurgeon.surgeon$dispatch("-850130651", new Object[]{this})).intValue() : (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getAvailableWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-808332514") ? ((Integer) iSurgeon.surgeon$dispatch("-808332514", new Object[]{this})).intValue() : (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScaleTypeInternal(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220660999")) {
            iSurgeon.surgeon$dispatch("220660999", new Object[]{this, scaleType});
        } else {
            super.setScaleType(scaleType);
        }
    }

    public final float a(Matrix matrix, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18842248")) {
            return ((Float) iSurgeon.surgeon$dispatch("18842248", new Object[]{this, matrix, Integer.valueOf(i12)})).floatValue();
        }
        float[] fArr = this.f48339a;
        matrix.getValues(fArr);
        return fArr[i12];
    }

    public void animationZoomTo(float f12, float f13, float f14, float f15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123115052")) {
            iSurgeon.surgeon$dispatch("123115052", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15)});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float zoomScale = getZoomScale();
        ensureInterpolator();
        post(new c(jCurrentTimeMillis, f15, zoomScale, f12, f13, f14));
    }

    public void applyTransform() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879462830")) {
            iSurgeon.surgeon$dispatch("879462830", new Object[]{this});
        } else if (isTransformEnabled()) {
            setImageMatrix(getTransform());
        }
    }

    public final void b(float f12, float f13, float f14, float f15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654514252")) {
            iSurgeon.surgeon$dispatch("-654514252", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15)});
        } else {
            this.mTransformMatrix.postScale(f12, f13, f14, f15);
        }
    }

    public final void c(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95233360")) {
            iSurgeon.surgeon$dispatch("-95233360", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            this.mTransformMatrix.postTranslate(f12, f13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    public int center(boolean z12, boolean z13) {
        float f12;
        float f13;
        float height;
        float f14;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589302090")) {
            return ((Integer) iSurgeon.surgeon$dispatch("589302090", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)})).intValue();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 0;
        }
        float f15 = 0.0f;
        RectF rectF = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        getTransform().mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        if (z13) {
            float height2 = getHeight();
            if (fHeight < height2) {
                height = (height2 - fHeight) / 2.0f;
                f14 = rectF.top;
            } else {
                float f16 = rectF.top;
                if (f16 > 0.0f) {
                    i12 = TOP_EDGE_REACHED;
                    f12 = -f16;
                } else if (rectF.bottom < height2) {
                    i12 = BOTTOM_EDGE_REACHED;
                    height = getHeight();
                    f14 = rectF.bottom;
                } else {
                    f12 = 0.0f;
                }
            }
            f12 = height - f14;
        } else {
            f12 = 0.0f;
        }
        if (z12) {
            float width = getWidth();
            if (fWidth < width) {
                width = (width - fWidth) / 2.0f;
                f13 = rectF.left;
            } else {
                float f17 = rectF.left;
                if (f17 > 0.0f) {
                    i12 |= LEFT_EDGE_REACHED;
                    f15 = -f17;
                } else {
                    f13 = rectF.right;
                    if (f13 < width) {
                        i12 |= RIGHT_EDGE_REACHED;
                    }
                }
            }
            f15 = width - f13;
        }
        c(f15, f12);
        applyTransform();
        return i12;
    }

    public void ensureInterpolator() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761541191")) {
            iSurgeon.surgeon$dispatch("1761541191", new Object[]{this});
        } else if (this.f48341c == null) {
            this.f48341c = new AccelerateDecelerateInterpolator();
        }
    }

    public Matrix getBaseTransformMatrix() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1756542418") ? (Matrix) iSurgeon.surgeon$dispatch("1756542418", new Object[]{this}) : new Matrix(this.mBaseMatrix);
    }

    public float getScale(Matrix matrix) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510448148")) {
            return ((Float) iSurgeon.surgeon$dispatch("510448148", new Object[]{this, matrix})).floatValue();
        }
        float fAbs = Math.abs(a(matrix, 0));
        return ((double) (fAbs - 0.0f)) < 1.0E-6d ? Math.abs(a(matrix, 1)) : fAbs;
    }

    public Matrix getTransform() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035013090")) {
            return (Matrix) iSurgeon.surgeon$dispatch("1035013090", new Object[]{this});
        }
        Matrix matrix = this.mDisplayMatrix;
        matrix.set(this.mBaseMatrix);
        matrix.postConcat(this.mTransformMatrix);
        return matrix;
    }

    public Matrix getTransformMatrix() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1359792479") ? (Matrix) iSurgeon.surgeon$dispatch("-1359792479", new Object[]{this}) : new Matrix(this.mTransformMatrix);
    }

    public RectF getTransformRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260456149")) {
            return (RectF) iSurgeon.surgeon$dispatch("260456149", new Object[]{this});
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        RectF rectF = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        getTransform().mapRect(rectF);
        return rectF;
    }

    public float getZoomScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1650793061") ? ((Float) iSurgeon.surgeon$dispatch("-1650793061", new Object[]{this})).floatValue() : getScale(this.mTransformMatrix);
    }

    public boolean isTransformEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344084145")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("344084145", new Object[]{this})).booleanValue();
        }
        return this.f48342d && getScaleType() == ImageView.ScaleType.MATRIX;
    }

    public float maxZoomScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-346794327") ? ((Float) iSurgeon.surgeon$dispatch("-346794327", new Object[]{this})).floatValue() : this.f48343e;
    }

    public float minZoomScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457233257") ? ((Float) iSurgeon.surgeon$dispatch("-1457233257", new Object[]{this})).floatValue() : this.f48344f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080779492")) {
            iSurgeon.surgeon$dispatch("-2080779492", new Object[]{this, canvas});
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49263833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("49263833", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 == 4 && keyEvent.getRepeatCount() == 0) {
            return true;
        }
        return super.onKeyDown(i12, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87343744")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-87343744", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 4 || getZoomScale() <= 1.0f) {
            return super.onKeyUp(i12, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241319247")) {
            iSurgeon.surgeon$dispatch("-241319247", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        Runnable runnable = this.f48346h;
        if (runnable != null) {
            this.f48346h = null;
            runnable.run();
        } else if (getDrawable() != null) {
            updateTransformBaseIfNeed();
        }
    }

    public void panBy(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32978474")) {
            iSurgeon.surgeon$dispatch("32978474", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            c(f12, f13);
            applyTransform();
        }
    }

    public int postTranslateCenter(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567122674")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1567122674", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)})).intValue();
        }
        c(f12, f13);
        return center(true, true);
    }

    public void resetTransformMatrix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916153102")) {
            iSurgeon.surgeon$dispatch("916153102", new Object[]{this});
        } else {
            if (this.mTransformMatrix.isIdentity()) {
                return;
            }
            this.mTransformMatrix.reset();
            applyTransform();
        }
    }

    public void rotateBy(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522505082")) {
            iSurgeon.surgeon$dispatch("-1522505082", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "207790223")) {
            iSurgeon2.surgeon$dispatch("207790223", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
        } else {
            this.mTransformMatrix.postRotate(f12, f13, f14);
        }
        applyTransform();
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903912571")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1903912571", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)})).booleanValue();
        }
        boolean frame = super.setFrame(i12, i13, i14, i15);
        updateTransformBaseIfNeed();
        return frame;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540792246")) {
            iSurgeon.surgeon$dispatch("-540792246", new Object[]{this, bitmap});
            return;
        }
        super.setImageBitmap(bitmap);
        if (getWidth() <= 0) {
            this.f48346h = new a();
        } else {
            updateTransformBaseIfNeed();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600163257")) {
            iSurgeon.surgeon$dispatch("600163257", new Object[]{this, drawable});
            return;
        }
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.mBaseMatrix.reset();
            this.mTransformMatrix.reset();
            applyTransform();
        } else if (getWidth() <= 0) {
            this.f48346h = new b();
        } else {
            updateTransformBaseIfNeed();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022387714")) {
            iSurgeon.surgeon$dispatch("-1022387714", new Object[]{this, Integer.valueOf(i12)});
        } else {
            super.setImageResource(i12);
            updateTransformBaseIfNeed();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069297188")) {
            iSurgeon.surgeon$dispatch("-1069297188", new Object[]{this, uri});
        } else {
            super.setImageURI(uri);
            updateTransformBaseIfNeed();
        }
    }

    public void setInitialImageShowStratege(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436138118")) {
            iSurgeon.surgeon$dispatch("1436138118", new Object[]{this, dVar});
        } else {
            this.f48347i = dVar;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565019524")) {
            iSurgeon.surgeon$dispatch("565019524", new Object[]{this, scaleType});
        } else {
            super.setScaleType(scaleType);
            this.f48340b = scaleType;
        }
    }

    public void setTransformEnabled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179829107")) {
            iSurgeon.surgeon$dispatch("-179829107", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (this.f48342d != z12) {
            this.f48342d = z12;
            if (z12) {
                setScaleTypeInternal(ImageView.ScaleType.MATRIX);
            } else {
                ImageView.ScaleType scaleType = this.f48340b;
                if (scaleType != null) {
                    setScaleTypeInternal(scaleType);
                }
            }
            updateTransformBaseIfNeed();
        }
    }

    public void setTransformMatrix(Matrix matrix) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350321755")) {
            iSurgeon.surgeon$dispatch("350321755", new Object[]{this, matrix});
        } else {
            this.mTransformMatrix.set(matrix);
        }
    }

    public void setZoomLimit(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886903514")) {
            iSurgeon.surgeon$dispatch("-1886903514", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        this.f48343e = f13 > f12 ? f13 : f12;
        if (f13 <= f12) {
            f12 = f13;
        }
        this.f48344f = f12;
    }

    public void setZoomStep(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579042435")) {
            iSurgeon.surgeon$dispatch("1579042435", new Object[]{this, Float.valueOf(f12)});
        } else {
            if (f12 <= 0.0f || f12 >= 1.0f) {
                return;
            }
            this.f48345g = f12;
        }
    }

    public boolean updateTransformBaseIfNeed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868615525")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1868615525", new Object[]{this})).booleanValue();
        }
        if (isTransformEnabled()) {
            int availableWidth = getAvailableWidth();
            int availableHeight = getAvailableHeight();
            if (availableWidth > 0 && availableHeight > 0) {
                Drawable drawable = getDrawable();
                Matrix matrix = this.mBaseMatrix;
                if (drawable == null) {
                    matrix.reset();
                } else {
                    d dVar = this.f48347i;
                    if (dVar != null) {
                        ((e) dVar).a(this, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), availableWidth, availableHeight, matrix);
                    }
                }
                applyTransform();
                return true;
            }
        }
        return false;
    }

    public void zoomBy(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716644162")) {
            iSurgeon.surgeon$dispatch("-1716644162", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= 0.0f || availableHeight <= 0.0f) {
            return;
        }
        zoomBy(f12, availableWidth, availableHeight);
    }

    public void zoomIn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920591796")) {
            iSurgeon.surgeon$dispatch("920591796", new Object[]{this});
        } else {
            zoomBy(this.f48345g + 1.0f);
        }
    }

    public void zoomOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345923997")) {
            iSurgeon.surgeon$dispatch("-1345923997", new Object[]{this});
        } else {
            zoomBy(1.0f - this.f48345g);
        }
    }

    public void zoomTo(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210554654")) {
            iSurgeon.surgeon$dispatch("-1210554654", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= 0.0f || availableHeight <= 0.0f) {
            return;
        }
        zoomTo(f12, availableWidth, availableHeight);
    }

    public void zoomToSpecial(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313671699")) {
            iSurgeon.surgeon$dispatch("-313671699", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
            return;
        }
        float zoomScale = f12 / getZoomScale();
        b(zoomScale, zoomScale, f13, f14);
        center(true, true);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTransformMatrix(Matrix matrix, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024881703")) {
            iSurgeon.surgeon$dispatch("-2024881703", new Object[]{this, matrix, Boolean.valueOf(z12)});
            return;
        }
        this.mTransformMatrix.set(matrix);
        if (z12) {
            applyTransform();
        }
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mBaseMatrix = new Matrix();
        this.mTransformMatrix = new Matrix();
        this.mDisplayMatrix = new Matrix();
        this.f48339a = new float[9];
        this.f48342d = false;
        this.f48343e = 4.0f;
        this.f48344f = 0.25f;
        this.f48345g = 0.2f;
        this.f48346h = null;
        this.f48347i = new e();
    }

    public void rotateBy(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765830138")) {
            iSurgeon.surgeon$dispatch("-765830138", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= 0.0f || availableHeight <= 0.0f) {
            return;
        }
        rotateBy(f12, availableWidth, availableHeight);
    }

    public void zoomBy(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426748098")) {
            iSurgeon.surgeon$dispatch("-426748098", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
        } else {
            zoomTo(getZoomScale() * f12, f13, f14);
        }
    }

    public void zoomTo(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593964642")) {
            iSurgeon.surgeon$dispatch("593964642", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
            return;
        }
        float fMinZoomScale = minZoomScale();
        float fMaxZoomScale = maxZoomScale();
        if (f12 < fMinZoomScale) {
            f12 = fMinZoomScale;
        } else if (f12 > fMaxZoomScale) {
            f12 = fMaxZoomScale;
        }
        float zoomScale = f12 / getZoomScale();
        b(zoomScale, zoomScale, f13, f14);
        center(true, true);
    }
}
