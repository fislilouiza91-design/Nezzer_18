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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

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
    public final float[] a;
    public ImageView.ScaleType b;
    public AccelerateDecelerateInterpolator c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public Runnable h;
    public d i;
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
        public final /* synthetic */ long a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;

        public c(long j, float f, float f2, float f3, float f4, float f5) {
            this.a = j;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2121909662")) {
                iSurgeon.surgeon$dispatch("-2121909662", new Object[]{this});
                return;
            }
            float fCurrentTimeMillis = (System.currentTimeMillis() - this.a) / this.b;
            boolean z = fCurrentTimeMillis < 1.0f;
            float fMax = Math.max(Math.min(fCurrentTimeMillis, 1.0f), BitmapDescriptorFactory.HUE_RED);
            TransformImageView transformImageView = TransformImageView.this;
            float interpolation = transformImageView.c.getInterpolation(fMax);
            float f = this.d;
            float f2 = this.c;
            transformImageView.zoomToSpecial(androidx.appcompat.graphics.drawable.a.a(f, f2, interpolation, f2), this.e, this.f);
            if (z) {
                transformImageView.post(this);
            }
        }
    }

    public interface d {
    }

    public static class e implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Matrix a(TransformImageView transformImageView, int i, int i2, int i3, int i4, Matrix matrix) {
            float fMin;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1112491201")) {
                return (Matrix) iSurgeon.surgeon$dispatch("1112491201", new Object[]{this, transformImageView, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), matrix});
            }
            float f = i;
            float f2 = i2;
            float f3 = f * 2.0f;
            float f4 = f2 * 2.0f;
            if (i3 < i4) {
                fMin = i3 / f;
            } else {
                float f5 = i3;
                fMin = (f3 > f5 || f4 > ((float) i4)) ? Math.min(f5 / f, i4 / f2) : 1.5f;
            }
            matrix.reset();
            matrix.postScale(fMin, fMin);
            float f6 = f2 * fMin;
            float f7 = i4;
            if (f6 > f7) {
                matrix.postTranslate((i3 - (f * fMin)) / 2.0f, BitmapDescriptorFactory.HUE_RED);
                return matrix;
            }
            matrix.postTranslate((i3 - (f * fMin)) / 2.0f, (f7 - f6) / 2.0f);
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

    public final float a(Matrix matrix, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18842248")) {
            return ((Float) iSurgeon.surgeon$dispatch("18842248", new Object[]{this, matrix, Integer.valueOf(i)})).floatValue();
        }
        float[] fArr = this.a;
        matrix.getValues(fArr);
        return fArr[i];
    }

    public void animationZoomTo(float f, float f2, float f3, float f4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123115052")) {
            iSurgeon.surgeon$dispatch("123115052", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float zoomScale = getZoomScale();
        ensureInterpolator();
        post(new c(jCurrentTimeMillis, f4, zoomScale, f, f2, f3));
    }

    public void applyTransform() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879462830")) {
            iSurgeon.surgeon$dispatch("879462830", new Object[]{this});
        } else if (isTransformEnabled()) {
            setImageMatrix(getTransform());
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654514252")) {
            iSurgeon.surgeon$dispatch("-654514252", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)});
        } else {
            this.mTransformMatrix.postScale(f, f2, f3, f4);
        }
    }

    public final void c(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95233360")) {
            iSurgeon.surgeon$dispatch("-95233360", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
        } else {
            this.mTransformMatrix.postTranslate(f, f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    public int center(boolean z, boolean z2) {
        float f;
        float f2;
        float height;
        float f3;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589302090")) {
            return ((Integer) iSurgeon.surgeon$dispatch("589302090", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)})).intValue();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 0;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float f4 = BitmapDescriptorFactory.HUE_RED;
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, intrinsicWidth, intrinsicHeight);
        getTransform().mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        if (z2) {
            float height2 = getHeight();
            if (fHeight < height2) {
                height = (height2 - fHeight) / 2.0f;
                f3 = rectF.top;
            } else {
                float f5 = rectF.top;
                if (f5 > BitmapDescriptorFactory.HUE_RED) {
                    i = TOP_EDGE_REACHED;
                    f = -f5;
                } else if (rectF.bottom < height2) {
                    i = BOTTOM_EDGE_REACHED;
                    height = getHeight();
                    f3 = rectF.bottom;
                } else {
                    f = BitmapDescriptorFactory.HUE_RED;
                }
            }
            f = height - f3;
        } else {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        if (z) {
            float width = getWidth();
            if (fWidth < width) {
                width = (width - fWidth) / 2.0f;
                f2 = rectF.left;
            } else {
                float f6 = rectF.left;
                if (f6 > BitmapDescriptorFactory.HUE_RED) {
                    i |= LEFT_EDGE_REACHED;
                    f4 = -f6;
                } else {
                    f2 = rectF.right;
                    if (f2 < width) {
                        i |= RIGHT_EDGE_REACHED;
                    }
                }
            }
            f4 = width - f2;
        }
        c(f4, f);
        applyTransform();
        return i;
    }

    public void ensureInterpolator() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761541191")) {
            iSurgeon.surgeon$dispatch("1761541191", new Object[]{this});
        } else if (this.c == null) {
            this.c = new AccelerateDecelerateInterpolator();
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
        return ((double) (fAbs - BitmapDescriptorFactory.HUE_RED)) < 1.0E-6d ? Math.abs(a(matrix, 1)) : fAbs;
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
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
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
        return this.d && getScaleType() == ImageView.ScaleType.MATRIX;
    }

    public float maxZoomScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-346794327") ? ((Float) iSurgeon.surgeon$dispatch("-346794327", new Object[]{this})).floatValue() : this.e;
    }

    public float minZoomScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457233257") ? ((Float) iSurgeon.surgeon$dispatch("-1457233257", new Object[]{this})).floatValue() : this.f;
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
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49263833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("49263833", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i == 4 && keyEvent.getRepeatCount() == 0) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87343744")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-87343744", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4 || getZoomScale() <= 1.0f) {
            return super.onKeyUp(i, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241319247")) {
            iSurgeon.surgeon$dispatch("-241319247", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        Runnable runnable = this.h;
        if (runnable != null) {
            this.h = null;
            runnable.run();
        } else if (getDrawable() != null) {
            updateTransformBaseIfNeed();
        }
    }

    public void panBy(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32978474")) {
            iSurgeon.surgeon$dispatch("32978474", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
        } else {
            c(f, f2);
            applyTransform();
        }
    }

    public int postTranslateCenter(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567122674")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1567122674", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)})).intValue();
        }
        c(f, f2);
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

    public void rotateBy(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522505082")) {
            iSurgeon.surgeon$dispatch("-1522505082", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "207790223")) {
            iSurgeon2.surgeon$dispatch("207790223", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
        } else {
            this.mTransformMatrix.postRotate(f, f2, f3);
        }
        applyTransform();
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903912571")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1903912571", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)})).booleanValue();
        }
        boolean frame = super.setFrame(i, i2, i3, i4);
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
            this.h = new a();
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
            this.h = new b();
        } else {
            updateTransformBaseIfNeed();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022387714")) {
            iSurgeon.surgeon$dispatch("-1022387714", new Object[]{this, Integer.valueOf(i)});
        } else {
            super.setImageResource(i);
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
            this.i = dVar;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565019524")) {
            iSurgeon.surgeon$dispatch("565019524", new Object[]{this, scaleType});
        } else {
            super.setScaleType(scaleType);
            this.b = scaleType;
        }
    }

    public void setTransformEnabled(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179829107")) {
            iSurgeon.surgeon$dispatch("-179829107", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.d != z) {
            this.d = z;
            if (z) {
                setScaleTypeInternal(ImageView.ScaleType.MATRIX);
            } else {
                ImageView.ScaleType scaleType = this.b;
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

    public void setZoomLimit(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886903514")) {
            iSurgeon.surgeon$dispatch("-1886903514", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        this.e = f2 > f ? f2 : f;
        if (f2 <= f) {
            f = f2;
        }
        this.f = f;
    }

    public void setZoomStep(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579042435")) {
            iSurgeon.surgeon$dispatch("1579042435", new Object[]{this, Float.valueOf(f)});
        } else {
            if (f <= BitmapDescriptorFactory.HUE_RED || f >= 1.0f) {
                return;
            }
            this.g = f;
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
                    d dVar = this.i;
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

    public void zoomBy(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716644162")) {
            iSurgeon.surgeon$dispatch("-1716644162", new Object[]{this, Float.valueOf(f)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= BitmapDescriptorFactory.HUE_RED || availableHeight <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        zoomBy(f, availableWidth, availableHeight);
    }

    public void zoomIn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920591796")) {
            iSurgeon.surgeon$dispatch("920591796", new Object[]{this});
        } else {
            zoomBy(this.g + 1.0f);
        }
    }

    public void zoomOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345923997")) {
            iSurgeon.surgeon$dispatch("-1345923997", new Object[]{this});
        } else {
            zoomBy(1.0f - this.g);
        }
    }

    public void zoomTo(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210554654")) {
            iSurgeon.surgeon$dispatch("-1210554654", new Object[]{this, Float.valueOf(f)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= BitmapDescriptorFactory.HUE_RED || availableHeight <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        zoomTo(f, availableWidth, availableHeight);
    }

    public void zoomToSpecial(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313671699")) {
            iSurgeon.surgeon$dispatch("-313671699", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            return;
        }
        float zoomScale = f / getZoomScale();
        b(zoomScale, zoomScale, f2, f3);
        center(true, true);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTransformMatrix(Matrix matrix, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024881703")) {
            iSurgeon.surgeon$dispatch("-2024881703", new Object[]{this, matrix, Boolean.valueOf(z)});
            return;
        }
        this.mTransformMatrix.set(matrix);
        if (z) {
            applyTransform();
        }
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaseMatrix = new Matrix();
        this.mTransformMatrix = new Matrix();
        this.mDisplayMatrix = new Matrix();
        this.a = new float[9];
        this.d = false;
        this.e = 4.0f;
        this.f = 0.25f;
        this.g = 0.2f;
        this.h = null;
        this.i = new e();
    }

    public void rotateBy(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765830138")) {
            iSurgeon.surgeon$dispatch("-765830138", new Object[]{this, Float.valueOf(f)});
            return;
        }
        float availableWidth = getAvailableWidth() / 2.0f;
        float availableHeight = getAvailableHeight() / 2.0f;
        if (availableWidth <= BitmapDescriptorFactory.HUE_RED || availableHeight <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        rotateBy(f, availableWidth, availableHeight);
    }

    public void zoomBy(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426748098")) {
            iSurgeon.surgeon$dispatch("-426748098", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
        } else {
            zoomTo(getZoomScale() * f, f2, f3);
        }
    }

    public void zoomTo(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593964642")) {
            iSurgeon.surgeon$dispatch("593964642", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            return;
        }
        float fMinZoomScale = minZoomScale();
        float fMaxZoomScale = maxZoomScale();
        if (f < fMinZoomScale) {
            f = fMinZoomScale;
        } else if (f > fMaxZoomScale) {
            f = fMaxZoomScale;
        }
        float zoomScale = f / getZoomScale();
        b(zoomScale, zoomScale, f2, f3);
        center(true, true);
    }
}
