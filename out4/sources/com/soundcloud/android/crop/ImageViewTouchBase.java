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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class ImageViewTouchBase extends ImageView {
    public final Matrix a;
    public final float[] b;
    protected Matrix baseMatrix;
    protected final l bitmapDisplayed;
    public a c;
    public c d;
    protected Handler handler;
    float maxZoom;
    protected Matrix suppMatrix;
    int thisHeight;
    int thisWidth;

    public class a implements Runnable {
        public final /* synthetic */ l a;
        public final /* synthetic */ boolean b;

        public a(l lVar, boolean z) {
            this.a = lVar;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageViewTouchBase.this.setImageRotateBitmapResetBase(this.a, this.b);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ long b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;

        public b(float f, long j, float f2, float f3, float f4, float f5) {
            this.a = f;
            this.b = j;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float fCurrentTimeMillis = System.currentTimeMillis() - this.b;
            float f = this.a;
            float fMin = Math.min(f, fCurrentTimeMillis);
            float f2 = (this.d * fMin) + this.c;
            float f3 = this.e;
            float f4 = this.f;
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            imageViewTouchBase.zoomTo(f2, f3, f4);
            if (fMin < f) {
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
        this.a = new Matrix();
        this.b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void a(l lVar, Matrix matrix, boolean z) {
        float width = getWidth();
        float height = getHeight();
        float fB = lVar.b();
        float fA = lVar.a();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fB, 3.0f), Math.min(height / fA, 3.0f));
        if (z) {
            Matrix matrix2 = new Matrix();
            Bitmap bitmap = lVar.a;
            if (bitmap != null && lVar.b != 0) {
                matrix2.preTranslate(-(bitmap.getWidth() / 2), -(lVar.a.getHeight() / 2));
                matrix2.postRotate(lVar.b);
                matrix2.postTranslate(lVar.b() / 2, lVar.a() / 2);
            }
            matrix.postConcat(matrix2);
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (fB * fMin)) / 2.0f, (height - (fA * fMin)) / 2.0f);
    }

    public final void b(Bitmap bitmap, int i) {
        c cVar;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        l lVar = this.bitmapDisplayed;
        Bitmap bitmap2 = lVar.a;
        lVar.a = bitmap;
        lVar.b = i;
        if (bitmap2 == null || bitmap2 == bitmap || (cVar = this.d) == null) {
            return;
        }
        ((com.soundcloud.android.crop.b) cVar).getClass();
        bitmap2.recycle();
        System.gc();
    }

    public float calculateMaxZoom() {
        l lVar = this.bitmapDisplayed;
        if (lVar.a == null) {
            return 1.0f;
        }
        return Math.max(lVar.b() / this.thisWidth, this.bitmapDisplayed.a() / this.thisHeight) * 4.0f;
    }

    public void center() {
        float height;
        float f;
        Bitmap bitmap = this.bitmapDisplayed.a;
        if (bitmap == null) {
            return;
        }
        Matrix imageViewMatrix = getImageViewMatrix();
        float width = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float f2 = BitmapDescriptorFactory.HUE_RED;
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, width, height2);
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        float height3 = getHeight();
        if (fHeight < height3) {
            height = ((height3 - fHeight) / 2.0f) - rectF.top;
        } else {
            float f3 = rectF.top;
            if (f3 > BitmapDescriptorFactory.HUE_RED) {
                height = -f3;
            } else {
                height = rectF.bottom < height3 ? getHeight() - rectF.bottom : BitmapDescriptorFactory.HUE_RED;
            }
        }
        float width2 = getWidth();
        if (fWidth >= width2) {
            float f4 = rectF.left;
            if (f4 > BitmapDescriptorFactory.HUE_RED) {
                f2 = -f4;
            } else {
                f = rectF.right;
                if (f < width2) {
                }
            }
            postTranslate(f2, height);
            setImageMatrix(getImageViewMatrix());
        }
        width2 = (width2 - fWidth) / 2.0f;
        f = rectF.left;
        f2 = width2 - f;
        postTranslate(f2, height);
        setImageMatrix(getImageViewMatrix());
    }

    public void clear() {
        setImageBitmapResetBase(null, true);
    }

    public Matrix getImageViewMatrix() {
        Matrix matrix = this.baseMatrix;
        Matrix matrix2 = this.a;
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

    public float getValue(Matrix matrix, int i) {
        float[] fArr = this.b;
        matrix.getValues(fArr);
        return fArr[i];
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.thisWidth = i3 - i;
        this.thisHeight = i4 - i2;
        a aVar = this.c;
        if (aVar != null) {
            this.c = null;
            aVar.run();
        }
        l lVar = this.bitmapDisplayed;
        if (lVar.a != null) {
            a(lVar, this.baseMatrix, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void panBy(float f, float f2) {
        postTranslate(f, f2);
        setImageMatrix(getImageViewMatrix());
    }

    public void postTranslate(float f, float f2) {
        this.suppMatrix.postTranslate(f, f2);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b(bitmap, 0);
    }

    public void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        setImageRotateBitmapResetBase(new l(bitmap, 0), z);
    }

    public void setImageRotateBitmapResetBase(l lVar, boolean z) {
        if (getWidth() <= 0) {
            this.c = new a(lVar, z);
            return;
        }
        if (lVar.a != null) {
            a(lVar, this.baseMatrix, true);
            b(lVar.a, lVar.b);
        } else {
            this.baseMatrix.reset();
            setImageBitmap(null);
        }
        if (z) {
            this.suppMatrix.reset();
        }
        setImageMatrix(getImageViewMatrix());
        this.maxZoom = calculateMaxZoom();
    }

    public void setRecycler(c cVar) {
        this.d = cVar;
    }

    public void zoomIn() {
        zoomIn(1.25f);
    }

    public void zoomOut() {
        zoomOut(1.25f);
    }

    public void zoomTo(float f, float f2, float f3) {
        float f4 = this.maxZoom;
        if (f > f4) {
            f = f4;
        }
        float scale = f / getScale();
        this.suppMatrix.postScale(scale, scale, f2, f3);
        setImageMatrix(getImageViewMatrix());
        center();
    }

    public float getScale() {
        return getScale(this.suppMatrix);
    }

    public void zoomIn(float f) {
        if (getScale() < this.maxZoom && this.bitmapDisplayed.a != null) {
            this.suppMatrix.postScale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void zoomOut(float f) {
        if (this.bitmapDisplayed.a == null) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Matrix matrix = new Matrix(this.suppMatrix);
        float f2 = 1.0f / f;
        matrix.postScale(f2, f2, width, height);
        if (getScale(matrix) < 1.0f) {
            this.suppMatrix.setScale(1.0f, 1.0f, width, height);
        } else {
            this.suppMatrix.postScale(f2, f2, width, height);
        }
        setImageMatrix(getImageViewMatrix());
        center();
    }

    public void zoomTo(float f, float f2, float f3, float f4) {
        float scale = (f - getScale()) / f4;
        float scale2 = getScale();
        this.handler.post(new b(f4, System.currentTimeMillis(), scale2, scale, f2, f3));
    }

    public void zoomTo(float f) {
        zoomTo(f, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.a = new Matrix();
        this.b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.a = new Matrix();
        this.b = new float[9];
        this.bitmapDisplayed = new l(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
