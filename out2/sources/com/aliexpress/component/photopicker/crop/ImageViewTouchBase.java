package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class ImageViewTouchBase extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Matrix a;
    public final float[] b;
    protected Matrix baseMatrix;
    protected final i bitmapDisplayed;
    public a c;
    public c d;
    protected Handler handler;
    float maxZoom;
    protected Matrix suppMatrix;
    int thisHeight;
    int thisWidth;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ i a;
        public final /* synthetic */ boolean b;

        public a(i iVar, boolean z) {
            this.a = iVar;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-824845944")) {
                iSurgeon.surgeon$dispatch("-824845944", new Object[]{this});
            } else {
                ImageViewTouchBase.this.setImageRotateBitmapResetBase(this.a, this.b);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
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
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1662666889")) {
                iSurgeon.surgeon$dispatch("1662666889", new Object[]{this});
                return;
            }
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
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }

    public final void a(i iVar, Matrix matrix, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438671556")) {
            iSurgeon.surgeon$dispatch("-1438671556", new Object[]{this, iVar, matrix, Boolean.valueOf(z)});
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float fE = iVar.e();
        float fB = iVar.b();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fE, 3.0f), Math.min(height / fB, 3.0f));
        if (z) {
            matrix.postConcat(iVar.c());
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (fE * fMin)) / 2.0f, (height - (fB * fMin)) / 2.0f);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813262444")) {
            iSurgeon.surgeon$dispatch("-813262444", new Object[]{this});
        } else {
            setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    public final void c(Bitmap bitmap, int i) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475055057")) {
            iSurgeon.surgeon$dispatch("475055057", new Object[]{this, bitmap, Integer.valueOf(i)});
            return;
        }
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        Bitmap bitmapA = this.bitmapDisplayed.a();
        this.bitmapDisplayed.h(bitmap);
        this.bitmapDisplayed.i(i);
        if (bitmapA == null || bitmapA == bitmap || (cVar = this.d) == null) {
            return;
        }
        ((com.aliexpress.component.photopicker.crop.b) cVar).a(bitmapA);
    }

    public float calculateMaxZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739629411")) {
            return ((Float) iSurgeon.surgeon$dispatch("1739629411", new Object[]{this})).floatValue();
        }
        if (this.bitmapDisplayed.a() == null) {
            return 1.0f;
        }
        return Math.max(this.bitmapDisplayed.e() / this.thisWidth, this.bitmapDisplayed.b() / this.thisHeight) * 4.0f;
    }

    public void center() {
        float height;
        float f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205741969")) {
            iSurgeon.surgeon$dispatch("-205741969", new Object[]{this});
            return;
        }
        Bitmap bitmapA = this.bitmapDisplayed.a();
        if (bitmapA == null) {
            return;
        }
        Matrix imageViewMatrix = getImageViewMatrix();
        float width = bitmapA.getWidth();
        float height2 = bitmapA.getHeight();
        float fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        RectF rectF = new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width, height2);
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2044413082")) {
            height = ((Float) iSurgeon2.surgeon$dispatch("2044413082", new Object[]{this, rectF, Float.valueOf(fHeight), Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT)})).floatValue();
        } else {
            float height3 = getHeight();
            if (fHeight < height3) {
                height = ((height3 - fHeight) / 2.0f) - rectF.top;
            } else {
                float f2 = rectF.top;
                if (f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    height = -f2;
                } else {
                    height = rectF.bottom < height3 ? getHeight() - rectF.bottom : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1902450732")) {
            fFloatValue = ((Float) iSurgeon3.surgeon$dispatch("1902450732", new Object[]{this, rectF, Float.valueOf(fWidth), Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT)})).floatValue();
        } else {
            float width2 = getWidth();
            if (fWidth < width2) {
                width2 = (width2 - fWidth) / 2.0f;
                f = rectF.left;
            } else {
                float f3 = rectF.left;
                if (f3 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    fFloatValue = -f3;
                } else {
                    f = rectF.right;
                    if (f < width2) {
                    }
                }
            }
            fFloatValue = width2 - f;
        }
        postTranslate(fFloatValue, height);
        setImageMatrix(getImageViewMatrix());
    }

    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081839289")) {
            iSurgeon.surgeon$dispatch("1081839289", new Object[]{this});
        } else {
            setImageBitmapResetBase(null, true);
        }
    }

    public Matrix getImageViewMatrix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606107589")) {
            return (Matrix) iSurgeon.surgeon$dispatch("1606107589", new Object[]{this});
        }
        Matrix matrix = this.baseMatrix;
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.postConcat(this.suppMatrix);
        return matrix2;
    }

    public float getScale(Matrix matrix) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1465090876") ? ((Float) iSurgeon.surgeon$dispatch("1465090876", new Object[]{this, matrix})).floatValue() : getValue(matrix, 0);
    }

    public Matrix getUnrotatedMatrix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468515509")) {
            return (Matrix) iSurgeon.surgeon$dispatch("1468515509", new Object[]{this});
        }
        Matrix matrix = new Matrix();
        a(this.bitmapDisplayed, matrix, false);
        matrix.postConcat(this.suppMatrix);
        return matrix;
    }

    public float getValue(Matrix matrix, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452004256")) {
            return ((Float) iSurgeon.surgeon$dispatch("-452004256", new Object[]{this, matrix, Integer.valueOf(i)})).floatValue();
        }
        float[] fArr = this.b;
        matrix.getValues(fArr);
        return fArr[i];
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003906561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1003906561", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595847000")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-595847000", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537566759")) {
            iSurgeon.surgeon$dispatch("-1537566759", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        this.thisWidth = i3 - i;
        this.thisHeight = i4 - i2;
        a aVar = this.c;
        if (aVar != null) {
            this.c = null;
            aVar.run();
        }
        if (this.bitmapDisplayed.a() != null) {
            a(this.bitmapDisplayed, this.baseMatrix, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void panBy(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671760210")) {
            iSurgeon.surgeon$dispatch("1671760210", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
        } else {
            postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void postTranslate(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248576552")) {
            iSurgeon.surgeon$dispatch("-248576552", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
        } else {
            this.suppMatrix.postTranslate(f, f2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954507918")) {
            iSurgeon.surgeon$dispatch("-954507918", new Object[]{this, bitmap});
        } else {
            c(bitmap, 0);
        }
    }

    public void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321329364")) {
            iSurgeon.surgeon$dispatch("1321329364", new Object[]{this, bitmap, Boolean.valueOf(z)});
        } else {
            setImageRotateBitmapResetBase(new i(bitmap, 0), z);
        }
    }

    public void setImageRotateBitmapResetBase(i iVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493676757")) {
            iSurgeon.surgeon$dispatch("493676757", new Object[]{this, iVar, Boolean.valueOf(z)});
            return;
        }
        if (getWidth() <= 0) {
            this.c = new a(iVar, z);
            return;
        }
        if (iVar.a() != null) {
            a(iVar, this.baseMatrix, true);
            c(iVar.a(), iVar.d());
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696270360")) {
            iSurgeon.surgeon$dispatch("696270360", new Object[]{this, cVar});
        } else {
            this.d = cVar;
        }
    }

    public void zoomIn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2081834380")) {
            iSurgeon.surgeon$dispatch("2081834380", new Object[]{this});
        } else {
            zoomIn(1.25f);
        }
    }

    public void zoomOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292857739")) {
            iSurgeon.surgeon$dispatch("292857739", new Object[]{this});
        } else {
            zoomOut(1.25f);
        }
    }

    public void zoomTo(float f, float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-789784694")) {
            iSurgeon.surgeon$dispatch("-789784694", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
            return;
        }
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
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-582557440") ? ((Float) iSurgeon.surgeon$dispatch("-582557440", new Object[]{this})).floatValue() : getScale(this.suppMatrix);
    }

    public void zoomIn(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112382900")) {
            iSurgeon.surgeon$dispatch("112382900", new Object[]{this, Float.valueOf(f)});
        } else if (getScale() < this.maxZoom && this.bitmapDisplayed.a() != null) {
            this.suppMatrix.postScale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void zoomOut(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488681877")) {
            iSurgeon.surgeon$dispatch("488681877", new Object[]{this, Float.valueOf(f)});
            return;
        }
        if (this.bitmapDisplayed.a() == null) {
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286504822")) {
            iSurgeon.surgeon$dispatch("1286504822", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)});
            return;
        }
        float scale = (f - getScale()) / f4;
        this.handler.post(new b(f4, System.currentTimeMillis(), getScale(), scale, f2, f3));
    }

    public void zoomTo(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428227082")) {
            iSurgeon.surgeon$dispatch("428227082", new Object[]{this, Float.valueOf(f)});
        } else {
            zoomTo(f, getWidth() / 2.0f, getHeight() / 2.0f);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.a = new Matrix();
        this.b = new float[9];
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.a = new Matrix();
        this.b = new float[9];
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }
}
