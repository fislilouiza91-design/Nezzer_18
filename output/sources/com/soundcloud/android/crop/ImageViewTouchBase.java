package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class ImageViewTouchBase extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f48681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f48682b;
    protected Matrix baseMatrix;
    protected final l bitmapDisplayed;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f48683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f48684d;
    protected Handler handler;
    float maxZoom;
    protected Matrix suppMatrix;
    int thisHeight;
    int thisWidth;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f48685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f48686b;

        public a(l lVar, boolean z12) {
            this.f48685a = lVar;
            this.f48686b = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageViewTouchBase.this.setImageRotateBitmapResetBase(this.f48685a, this.f48686b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f48688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f48689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f48690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f48691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f48692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f48693f;

        public b(float f12, long j12, float f13, float f14, float f15, float f16) {
            this.f48688a = f12;
            this.f48689b = j12;
            this.f48690c = f13;
            this.f48691d = f14;
            this.f48692e = f15;
            this.f48693f = f16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float fCurrentTimeMillis = System.currentTimeMillis() - this.f48689b;
            float f12 = this.f48688a;
            float fMin = Math.min(f12, fCurrentTimeMillis);
            float f13 = (this.f48691d * fMin) + this.f48690c;
            float f14 = this.f48692e;
            float f15 = this.f48693f;
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            imageViewTouchBase.zoomTo(f13, f14, f15);
            if (fMin < f12) {
                imageViewTouchBase.handler.post(this);
            }
        }
    }

    public interface c {
    }

    public ImageViewTouchBase(Context context) {
        super(context);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.f48681a = new Matrix();
        this.f48682b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void a(l lVar, Matrix matrix, boolean z12) {
        float width = getWidth();
        float height = getHeight();
        float fB = lVar.b();
        float fA = lVar.a();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fB, 3.0f), Math.min(height / fA, 3.0f));
        if (z12) {
            Matrix matrix2 = new Matrix();
            Bitmap bitmap = lVar.f48716a;
            if (bitmap != null && lVar.f48717b != 0) {
                matrix2.preTranslate(-(bitmap.getWidth() / 2), -(lVar.f48716a.getHeight() / 2));
                matrix2.postRotate(lVar.f48717b);
                matrix2.postTranslate(lVar.b() / 2, lVar.a() / 2);
            }
            matrix.postConcat(matrix2);
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (fB * fMin)) / 2.0f, (height - (fA * fMin)) / 2.0f);
    }

    public final void b(Bitmap bitmap, int i12) {
        c cVar;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        l lVar = this.bitmapDisplayed;
        Bitmap bitmap2 = lVar.f48716a;
        lVar.f48716a = bitmap;
        lVar.f48717b = i12;
        if (bitmap2 == null || bitmap2 == bitmap || (cVar = this.f48684d) == null) {
            return;
        }
        ((com.soundcloud.android.crop.b) cVar).getClass();
        bitmap2.recycle();
        System.gc();
    }

    public float calculateMaxZoom() {
        l lVar = this.bitmapDisplayed;
        if (lVar.f48716a == null) {
            return 1.0f;
        }
        return Math.max(lVar.b() / this.thisWidth, this.bitmapDisplayed.a() / this.thisHeight) * 4.0f;
    }

    public void center() {
        float height;
        float f12;
        Bitmap bitmap = this.bitmapDisplayed.f48716a;
        if (bitmap == null) {
            return;
        }
        Matrix imageViewMatrix = getImageViewMatrix();
        float f13 = 0.0f;
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        float height2 = getHeight();
        if (fHeight < height2) {
            height = ((height2 - fHeight) / 2.0f) - rectF.top;
        } else {
            float f14 = rectF.top;
            if (f14 > 0.0f) {
                height = -f14;
            } else {
                height = rectF.bottom < height2 ? getHeight() - rectF.bottom : 0.0f;
            }
        }
        float width = getWidth();
        if (fWidth >= width) {
            float f15 = rectF.left;
            if (f15 > 0.0f) {
                f13 = -f15;
            } else {
                f12 = rectF.right;
                if (f12 < width) {
                }
            }
            postTranslate(f13, height);
            setImageMatrix(getImageViewMatrix());
        }
        width = (width - fWidth) / 2.0f;
        f12 = rectF.left;
        f13 = width - f12;
        postTranslate(f13, height);
        setImageMatrix(getImageViewMatrix());
    }

    public void clear() {
        setImageBitmapResetBase(null, true);
    }

    public Matrix getImageViewMatrix() {
        Matrix matrix = this.baseMatrix;
        Matrix matrix2 = this.f48681a;
        matrix2.set(matrix);
        matrix2.postConcat(this.suppMatrix);
        return matrix2;
    }

    public float getScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    public Matrix getUnrotatedMatrix() {
        Matrix matrix = new Matrix();
        a(this.bitmapDisplayed, matrix, false);
        matrix.postConcat(this.suppMatrix);
        return matrix;
    }

    public float getValue(Matrix matrix, int i12) {
        float[] fArr = this.f48682b;
        matrix.getValues(fArr);
        return fArr[i12];
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        if (i12 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i12, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i12, KeyEvent keyEvent) {
        if (i12 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i12, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        this.thisWidth = i14 - i12;
        this.thisHeight = i15 - i13;
        a aVar = this.f48683c;
        if (aVar != null) {
            this.f48683c = null;
            aVar.run();
        }
        l lVar = this.bitmapDisplayed;
        if (lVar.f48716a != null) {
            a(lVar, this.baseMatrix, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void panBy(float f12, float f13) {
        postTranslate(f12, f13);
        setImageMatrix(getImageViewMatrix());
    }

    public void postTranslate(float f12, float f13) {
        this.suppMatrix.postTranslate(f12, f13);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b(bitmap, 0);
    }

    public void setImageBitmapResetBase(Bitmap bitmap, boolean z12) {
        setImageRotateBitmapResetBase(new l(bitmap, 0), z12);
    }

    public void setImageRotateBitmapResetBase(l lVar, boolean z12) {
        if (getWidth() <= 0) {
            this.f48683c = new a(lVar, z12);
            return;
        }
        if (lVar.f48716a != null) {
            a(lVar, this.baseMatrix, true);
            b(lVar.f48716a, lVar.f48717b);
        } else {
            this.baseMatrix.reset();
            setImageBitmap(null);
        }
        if (z12) {
            this.suppMatrix.reset();
        }
        setImageMatrix(getImageViewMatrix());
        this.maxZoom = calculateMaxZoom();
    }

    public void setRecycler(c cVar) {
        this.f48684d = cVar;
    }

    public void zoomIn() {
        zoomIn(1.25f);
    }

    public void zoomOut() {
        zoomOut(1.25f);
    }

    public void zoomTo(float f12, float f13, float f14) {
        float f15 = this.maxZoom;
        if (f12 > f15) {
            f12 = f15;
        }
        float scale = f12 / getScale();
        this.suppMatrix.postScale(scale, scale, f13, f14);
        setImageMatrix(getImageViewMatrix());
        center();
    }

    public float getScale() {
        return getScale(this.suppMatrix);
    }

    public void zoomIn(float f12) {
        if (getScale() < this.maxZoom && this.bitmapDisplayed.f48716a != null) {
            this.suppMatrix.postScale(f12, f12, getWidth() / 2.0f, getHeight() / 2.0f);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void zoomOut(float f12) {
        if (this.bitmapDisplayed.f48716a == null) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Matrix matrix = new Matrix(this.suppMatrix);
        float f13 = 1.0f / f12;
        matrix.postScale(f13, f13, width, height);
        if (getScale(matrix) < 1.0f) {
            this.suppMatrix.setScale(1.0f, 1.0f, width, height);
        } else {
            this.suppMatrix.postScale(f13, f13, width, height);
        }
        setImageMatrix(getImageViewMatrix());
        center();
    }

    public void zoomTo(float f12, float f13, float f14, float f15) {
        float scale = (f12 - getScale()) / f15;
        float scale2 = getScale();
        this.handler.post(new b(f15, System.currentTimeMillis(), scale2, scale, f13, f14));
    }

    public void zoomTo(float f12) {
        zoomTo(f12, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.f48681a = new Matrix();
        this.f48682b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.f48681a = new Matrix();
        this.f48682b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
