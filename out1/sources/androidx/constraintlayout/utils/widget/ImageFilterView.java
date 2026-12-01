package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f1405f;
    LayerDrawable mLayer;
    Drawable[] mLayers;
    RectF mRect;
    ViewOutlineProvider mViewOutlineProvider;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterView imageFilterView = ImageFilterView.this;
            int width = imageFilterView.getWidth();
            int height = imageFilterView.getHeight();
            outline.setRoundRect(0, 0, width, height, (imageFilterView.f1403d * Math.min(width, height)) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterView imageFilterView = ImageFilterView.this;
            outline.setRoundRect(0, 0, imageFilterView.getWidth(), imageFilterView.getHeight(), imageFilterView.f1404e);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f1408a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ColorMatrix f1409b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ColorMatrix f1410c = new ColorMatrix();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1411d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1412e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1413f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1414g = 1.0f;

        public final void a(ImageView imageView) {
            boolean z10;
            char c10;
            char c11;
            float f10;
            char c12;
            char c13;
            char c14;
            char c15;
            float f11;
            float fLog;
            float fPow;
            float f12;
            float fLog2;
            ColorMatrix colorMatrix = this.f1409b;
            colorMatrix.reset();
            float f13 = this.f1412e;
            float[] fArr = this.f1408a;
            boolean z11 = true;
            if (f13 != 1.0f) {
                float f14 = 1.0f - f13;
                float f15 = 0.2999f * f14;
                float f16 = 0.587f * f14;
                float f17 = f14 * 0.114f;
                fArr[0] = f15 + f13;
                fArr[1] = f16;
                fArr[2] = f17;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = f15;
                fArr[6] = f16 + f13;
                fArr[7] = f17;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = f15;
                fArr[11] = f16;
                fArr[12] = f17 + f13;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix.set(fArr);
                z10 = true;
            } else {
                z10 = false;
            }
            float f18 = this.f1413f;
            ColorMatrix colorMatrix2 = this.f1410c;
            if (f18 != 1.0f) {
                colorMatrix2.setScale(f18, f18, f18, 1.0f);
                colorMatrix.postConcat(colorMatrix2);
                z10 = true;
            }
            float f19 = this.f1414g;
            if (f19 != 1.0f) {
                if (f19 <= 0.0f) {
                    f19 = 0.01f;
                }
                float f20 = (5000.0f / f19) / 100.0f;
                f10 = 1.0f;
                if (f20 > 66.0f) {
                    f11 = 161.11957f;
                    c12 = 15;
                    c13 = 14;
                    double d10 = f20 - 60.0f;
                    c10 = '\r';
                    c14 = '\f';
                    fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                    c15 = '\n';
                    fLog = ((float) Math.pow(d10, 0.07551484555006027d)) * 288.12216f;
                } else {
                    c10 = '\r';
                    c12 = 15;
                    f11 = 161.11957f;
                    c13 = 14;
                    c14 = '\f';
                    c15 = '\n';
                    fLog = (((float) Math.log(f20)) * 99.4708f) - 161.11957f;
                    fPow = 255.0f;
                }
                if (f20 >= 66.0f) {
                    c11 = 11;
                    f12 = 138.51773f;
                    fLog2 = 255.0f;
                } else if (f20 > 19.0f) {
                    c11 = 11;
                    f12 = 138.51773f;
                    fLog2 = (((float) Math.log(f20 - 10.0f)) * 138.51773f) - 305.0448f;
                } else {
                    c11 = 11;
                    f12 = 138.51773f;
                    fLog2 = 0.0f;
                }
                float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
                float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
                float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
                float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - f11;
                float fLog4 = (((float) Math.log(40.0f)) * f12) - 305.0448f;
                float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
                float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
                float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
                fArr[0] = fMin / fMin4;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = fMin2 / fMin5;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[c15] = 0.0f;
                fArr[c11] = 0.0f;
                fArr[c14] = fMin6;
                fArr[c10] = 0.0f;
                fArr[c13] = 0.0f;
                fArr[c12] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
                z10 = true;
            } else {
                c10 = '\r';
                c11 = 11;
                f10 = 1.0f;
                c12 = 15;
                c13 = 14;
                c14 = '\f';
                c15 = '\n';
            }
            float f21 = this.f1411d;
            if (f21 != f10) {
                fArr[0] = f21;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f21;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[c15] = 0.0f;
                fArr[c11] = 0.0f;
                fArr[c14] = f21;
                fArr[c10] = 0.0f;
                fArr[c13] = 0.0f;
                fArr[c12] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = f10;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.f1400a = new c();
        this.f1401b = true;
        this.f1402c = 0.0f;
        this.f1403d = 0.0f;
        this.f1404e = Float.NaN;
    }

    private void setOverlay(boolean z10) {
        this.f1401b = z10;
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.J1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 3) {
                    this.f1402c = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 8) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 7) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 5) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 6) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 4) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1401b));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.mLayers = drawableArr;
                drawableArr[0] = getDrawable();
                this.mLayers[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.mLayers);
                this.mLayer = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1402c * 255.0f));
                super.setImageDrawable(this.mLayer);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f1400a.f1411d;
    }

    public float getContrast() {
        return this.f1400a.f1413f;
    }

    public float getCrossfade() {
        return this.f1402c;
    }

    public float getRound() {
        return this.f1404e;
    }

    public float getRoundPercent() {
        return this.f1403d;
    }

    public float getSaturation() {
        return this.f1400a.f1412e;
    }

    public float getWarmth() {
        return this.f1400a.f1414g;
    }

    public void setBrightness(float f10) {
        c cVar = this.f1400a;
        cVar.f1411d = f10;
        cVar.a(this);
    }

    public void setContrast(float f10) {
        c cVar = this.f1400a;
        cVar.f1413f = f10;
        cVar.a(this);
    }

    public void setCrossfade(float f10) {
        this.f1402c = f10;
        if (this.mLayers != null) {
            if (!this.f1401b) {
                this.mLayer.getDrawable(0).setAlpha((int) ((1.0f - this.f1402c) * 255.0f));
            }
            this.mLayer.getDrawable(1).setAlpha((int) (this.f1402c * 255.0f));
            super.setImageDrawable(this.mLayer);
        }
    }

    @RequiresApi(JSONToken.SET)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f1404e = f10;
            float f11 = this.f1403d;
            this.f1403d = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f1404e != f10;
        this.f1404e = f10;
        if (f10 != 0.0f) {
            if (this.f1405f == null) {
                this.f1405f = new Path();
            }
            if (this.mRect == null) {
                this.mRect = new RectF();
            }
            if (this.mViewOutlineProvider == null) {
                b bVar = new b();
                this.mViewOutlineProvider = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.mRect.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1405f.reset();
            Path path = this.f1405f;
            RectF rectF = this.mRect;
            float f12 = this.f1404e;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @RequiresApi(JSONToken.SET)
    public void setRoundPercent(float f10) {
        boolean z10 = this.f1403d != f10;
        this.f1403d = f10;
        if (f10 != 0.0f) {
            if (this.f1405f == null) {
                this.f1405f = new Path();
            }
            if (this.mRect == null) {
                this.mRect = new RectF();
            }
            if (this.mViewOutlineProvider == null) {
                a aVar = new a();
                this.mViewOutlineProvider = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1403d) / 2.0f;
            this.mRect.set(0.0f, 0.0f, width, height);
            this.f1405f.reset();
            this.f1405f.addRoundRect(this.mRect, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        c cVar = this.f1400a;
        cVar.f1412e = f10;
        cVar.a(this);
    }

    public void setWarmth(float f10) {
        c cVar = this.f1400a;
        cVar.f1414g = f10;
        cVar.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1400a = new c();
        this.f1401b = true;
        this.f1402c = 0.0f;
        this.f1403d = 0.0f;
        this.f1404e = Float.NaN;
        a(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1400a = new c();
        this.f1401b = true;
        this.f1402c = 0.0f;
        this.f1403d = 0.0f;
        this.f1404e = Float.NaN;
        a(attributeSet);
    }
}
