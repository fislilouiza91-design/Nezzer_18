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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class ImageViewTouchBase extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f26590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f26591b;
    protected Matrix baseMatrix;
    protected final i bitmapDisplayed;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f26592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f26593d;
    protected Handler handler;
    float maxZoom;
    protected Matrix suppMatrix;
    int thisHeight;
    int thisWidth;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f26594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f26595b;

        public a(i iVar, boolean z12) {
            this.f26594a = iVar;
            this.f26595b = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-824845944")) {
                iSurgeon.surgeon$dispatch("-824845944", new Object[]{this});
            } else {
                ImageViewTouchBase.this.setImageRotateBitmapResetBase(this.f26594a, this.f26595b);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f26597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f26598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f26599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f26600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f26601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f26602f;

        public b(float f12, long j12, float f13, float f14, float f15, float f16) {
            this.f26597a = f12;
            this.f26598b = j12;
            this.f26599c = f13;
            this.f26600d = f14;
            this.f26601e = f15;
            this.f26602f = f16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1662666889")) {
                iSurgeon.surgeon$dispatch("1662666889", new Object[]{this});
                return;
            }
            float fCurrentTimeMillis = System.currentTimeMillis() - this.f26598b;
            float f12 = this.f26597a;
            float fMin = Math.min(f12, fCurrentTimeMillis);
            float f13 = (this.f26600d * fMin) + this.f26599c;
            float f14 = this.f26601e;
            float f15 = this.f26602f;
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
        this.f26590a = new Matrix();
        this.f26591b = new float[9];
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }

    public final void a(i iVar, Matrix matrix, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438671556")) {
            iSurgeon.surgeon$dispatch("-1438671556", new Object[]{this, iVar, matrix, Boolean.valueOf(z12)});
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float fE = iVar.e();
        float fB = iVar.b();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fE, 3.0f), Math.min(height / fB, 3.0f));
        if (z12) {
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

    public final void c(Bitmap bitmap, int i12) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475055057")) {
            iSurgeon.surgeon$dispatch("475055057", new Object[]{this, bitmap, Integer.valueOf(i12)});
            return;
        }
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        Bitmap bitmapA = this.bitmapDisplayed.a();
        this.bitmapDisplayed.h(bitmap);
        this.bitmapDisplayed.i(i12);
        if (bitmapA == null || bitmapA == bitmap || (cVar = this.f26593d) == null) {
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
        float f12;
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
        float fFloatValue = 0.0f;
        RectF rectF = new RectF(0.0f, 0.0f, bitmapA.getWidth(), bitmapA.getHeight());
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2044413082")) {
            height = ((Float) iSurgeon2.surgeon$dispatch("2044413082", new Object[]{this, rectF, Float.valueOf(fHeight), Float.valueOf(0.0f)})).floatValue();
        } else {
            float height2 = getHeight();
            if (fHeight < height2) {
                height = ((height2 - fHeight) / 2.0f) - rectF.top;
            } else {
                float f13 = rectF.top;
                if (f13 > 0.0f) {
                    height = -f13;
                } else {
                    height = rectF.bottom < height2 ? getHeight() - rectF.bottom : 0.0f;
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1902450732")) {
            fFloatValue = ((Float) iSurgeon3.surgeon$dispatch("1902450732", new Object[]{this, rectF, Float.valueOf(fWidth), Float.valueOf(0.0f)})).floatValue();
        } else {
            float width = getWidth();
            if (fWidth < width) {
                width = (width - fWidth) / 2.0f;
                f12 = rectF.left;
            } else {
                float f14 = rectF.left;
                if (f14 > 0.0f) {
                    fFloatValue = -f14;
                } else {
                    f12 = rectF.right;
                    if (f12 < width) {
                    }
                }
            }
            fFloatValue = width - f12;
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
        Matrix matrix2 = this.f26590a;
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

    public float getValue(Matrix matrix, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452004256")) {
            return ((Float) iSurgeon.surgeon$dispatch("-452004256", new Object[]{this, matrix, Integer.valueOf(i12)})).floatValue();
        }
        float[] fArr = this.f26591b;
        matrix.getValues(fArr);
        return fArr[i12];
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003906561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1003906561", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i12, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595847000")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-595847000", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i12, keyEvent);
        }
        zoomTo(1.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537566759")) {
            iSurgeon.surgeon$dispatch("-1537566759", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        this.thisWidth = i14 - i12;
        this.thisHeight = i15 - i13;
        a aVar = this.f26592c;
        if (aVar != null) {
            this.f26592c = null;
            aVar.run();
        }
        if (this.bitmapDisplayed.a() != null) {
            a(this.bitmapDisplayed, this.baseMatrix, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void panBy(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671760210")) {
            iSurgeon.surgeon$dispatch("1671760210", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            postTranslate(f12, f13);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void postTranslate(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248576552")) {
            iSurgeon.surgeon$dispatch("-248576552", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            this.suppMatrix.postTranslate(f12, f13);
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

    public void setImageBitmapResetBase(Bitmap bitmap, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321329364")) {
            iSurgeon.surgeon$dispatch("1321329364", new Object[]{this, bitmap, Boolean.valueOf(z12)});
        } else {
            setImageRotateBitmapResetBase(new i(bitmap, 0), z12);
        }
    }

    public void setImageRotateBitmapResetBase(i iVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493676757")) {
            iSurgeon.surgeon$dispatch("493676757", new Object[]{this, iVar, Boolean.valueOf(z12)});
            return;
        }
        if (getWidth() <= 0) {
            this.f26592c = new a(iVar, z12);
            return;
        }
        if (iVar.a() != null) {
            a(iVar, this.baseMatrix, true);
            c(iVar.a(), iVar.d());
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696270360")) {
            iSurgeon.surgeon$dispatch("696270360", new Object[]{this, cVar});
        } else {
            this.f26593d = cVar;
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

    public void zoomTo(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-789784694")) {
            iSurgeon.surgeon$dispatch("-789784694", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
            return;
        }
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
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-582557440") ? ((Float) iSurgeon.surgeon$dispatch("-582557440", new Object[]{this})).floatValue() : getScale(this.suppMatrix);
    }

    public void zoomIn(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112382900")) {
            iSurgeon.surgeon$dispatch("112382900", new Object[]{this, Float.valueOf(f12)});
        } else if (getScale() < this.maxZoom && this.bitmapDisplayed.a() != null) {
            this.suppMatrix.postScale(f12, f12, getWidth() / 2.0f, getHeight() / 2.0f);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void zoomOut(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488681877")) {
            iSurgeon.surgeon$dispatch("488681877", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        if (this.bitmapDisplayed.a() == null) {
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286504822")) {
            iSurgeon.surgeon$dispatch("1286504822", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15)});
            return;
        }
        float scale = (f12 - getScale()) / f15;
        this.handler.post(new b(f15, System.currentTimeMillis(), getScale(), scale, f13, f14));
    }

    public void zoomTo(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428227082")) {
            iSurgeon.surgeon$dispatch("428227082", new Object[]{this, Float.valueOf(f12)});
        } else {
            zoomTo(f12, getWidth() / 2.0f, getHeight() / 2.0f);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.f26590a = new Matrix();
        this.f26591b = new float[9];
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.baseMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.f26590a = new Matrix();
        this.f26591b = new float[9];
        this.bitmapDisplayed = new i(null, 0);
        this.thisWidth = -1;
        this.thisHeight = -1;
        this.handler = new Handler();
        b();
    }
}
