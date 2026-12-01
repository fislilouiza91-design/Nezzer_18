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
import com.aliexpress.app.d;
import com.taobao.ju.track.csv.CsvReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f1933f;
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
            outline.setRoundRect(0, 0, width, height, (imageFilterView.f1931d * Math.min(width, height)) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterView imageFilterView = ImageFilterView.this;
            outline.setRoundRect(0, 0, imageFilterView.getWidth(), imageFilterView.getHeight(), imageFilterView.f1932e);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f1936a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ColorMatrix f1937b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ColorMatrix f1938c = new ColorMatrix();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1939d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1940e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1941f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1942g = 1.0f;

        public final void a(ImageView imageView) {
            boolean z12;
            char c12;
            char c13;
            float f12;
            char c14;
            char c15;
            char c16;
            char c17;
            float f13;
            float fLog;
            float fPow;
            float f14;
            float fLog2;
            ColorMatrix colorMatrix = this.f1937b;
            colorMatrix.reset();
            float f15 = this.f1940e;
            float[] fArr = this.f1936a;
            boolean z13 = true;
            if (f15 != 1.0f) {
                float f16 = 1.0f - f15;
                float f17 = 0.2999f * f16;
                float f18 = 0.587f * f16;
                float f19 = f16 * 0.114f;
                fArr[0] = f17 + f15;
                fArr[1] = f18;
                fArr[2] = f19;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = f17;
                fArr[6] = f18 + f15;
                fArr[7] = f19;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = f17;
                fArr[11] = f18;
                fArr[12] = f19 + f15;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix.set(fArr);
                z12 = true;
            } else {
                z12 = false;
            }
            float f22 = this.f1941f;
            ColorMatrix colorMatrix2 = this.f1938c;
            if (f22 != 1.0f) {
                colorMatrix2.setScale(f22, f22, f22, 1.0f);
                colorMatrix.postConcat(colorMatrix2);
                z12 = true;
            }
            float f23 = this.f1942g;
            if (f23 != 1.0f) {
                if (f23 <= 0.0f) {
                    f23 = 0.01f;
                }
                float f24 = (5000.0f / f23) / 100.0f;
                f12 = 1.0f;
                if (f24 > 66.0f) {
                    f13 = 161.11957f;
                    c14 = 15;
                    c15 = 14;
                    double d12 = f24 - 60.0f;
                    c12 = '\r';
                    c16 = CsvReader.Letters.FORM_FEED;
                    fPow = ((float) Math.pow(d12, -0.13320475816726685d)) * 329.69873f;
                    c17 = '\n';
                    fLog = ((float) Math.pow(d12, 0.07551484555006027d)) * 288.12216f;
                } else {
                    c12 = '\r';
                    c14 = 15;
                    f13 = 161.11957f;
                    c15 = 14;
                    c16 = CsvReader.Letters.FORM_FEED;
                    c17 = '\n';
                    fLog = (((float) Math.log(f24)) * 99.4708f) - 161.11957f;
                    fPow = 255.0f;
                }
                if (f24 >= 66.0f) {
                    c13 = CsvReader.Letters.VERTICAL_TAB;
                    f14 = 138.51773f;
                    fLog2 = 255.0f;
                } else if (f24 > 19.0f) {
                    c13 = CsvReader.Letters.VERTICAL_TAB;
                    f14 = 138.51773f;
                    fLog2 = (((float) Math.log(f24 - 10.0f)) * 138.51773f) - 305.0448f;
                } else {
                    c13 = CsvReader.Letters.VERTICAL_TAB;
                    f14 = 138.51773f;
                    fLog2 = 0.0f;
                }
                float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
                float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
                float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
                float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - f13;
                float fLog4 = (((float) Math.log(40.0f)) * f14) - 305.0448f;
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
                fArr[c17] = 0.0f;
                fArr[c13] = 0.0f;
                fArr[c16] = fMin6;
                fArr[c12] = 0.0f;
                fArr[c15] = 0.0f;
                fArr[c14] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
                z12 = true;
            } else {
                c12 = '\r';
                c13 = CsvReader.Letters.VERTICAL_TAB;
                f12 = 1.0f;
                c14 = 15;
                c15 = 14;
                c16 = CsvReader.Letters.FORM_FEED;
                c17 = '\n';
            }
            float f25 = this.f1939d;
            if (f25 != f12) {
                fArr[0] = f25;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f25;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[c17] = 0.0f;
                fArr[c13] = 0.0f;
                fArr[c16] = f25;
                fArr[c12] = 0.0f;
                fArr[c15] = 0.0f;
                fArr[c14] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = f12;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
            } else {
                z13 = z12;
            }
            if (z13) {
                imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.f1928a = new c();
        this.f1929b = true;
        this.f1930c = 0.0f;
        this.f1931d = 0.0f;
        this.f1932e = Float.NaN;
    }

    private void setOverlay(boolean z12) {
        this.f1929b = z12;
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.J1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 3) {
                    this.f1930c = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1929b));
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
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1930c * 255.0f));
                super.setImageDrawable(this.mLayer);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f1928a.f1939d;
    }

    public float getContrast() {
        return this.f1928a.f1941f;
    }

    public float getCrossfade() {
        return this.f1930c;
    }

    public float getRound() {
        return this.f1932e;
    }

    public float getRoundPercent() {
        return this.f1931d;
    }

    public float getSaturation() {
        return this.f1928a.f1940e;
    }

    public float getWarmth() {
        return this.f1928a.f1942g;
    }

    public void setBrightness(float f12) {
        c cVar = this.f1928a;
        cVar.f1939d = f12;
        cVar.a(this);
    }

    public void setContrast(float f12) {
        c cVar = this.f1928a;
        cVar.f1941f = f12;
        cVar.a(this);
    }

    public void setCrossfade(float f12) {
        this.f1930c = f12;
        if (this.mLayers != null) {
            if (!this.f1929b) {
                this.mLayer.getDrawable(0).setAlpha((int) ((1.0f - this.f1930c) * 255.0f));
            }
            this.mLayer.getDrawable(1).setAlpha((int) (this.f1930c * 255.0f));
            super.setImageDrawable(this.mLayer);
        }
    }

    @RequiresApi(21)
    public void setRound(float f12) {
        if (Float.isNaN(f12)) {
            this.f1932e = f12;
            float f13 = this.f1931d;
            this.f1931d = -1.0f;
            setRoundPercent(f13);
            return;
        }
        boolean z12 = this.f1932e != f12;
        this.f1932e = f12;
        if (f12 != 0.0f) {
            if (this.f1933f == null) {
                this.f1933f = new Path();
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
            this.f1933f.reset();
            Path path = this.f1933f;
            RectF rectF = this.mRect;
            float f14 = this.f1932e;
            path.addRoundRect(rectF, f14, f14, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z12) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRoundPercent(float f12) {
        boolean z12 = this.f1931d != f12;
        this.f1931d = f12;
        if (f12 != 0.0f) {
            if (this.f1933f == null) {
                this.f1933f = new Path();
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
            float fMin = (Math.min(width, height) * this.f1931d) / 2.0f;
            this.mRect.set(0.0f, 0.0f, width, height);
            this.f1933f.reset();
            this.f1933f.addRoundRect(this.mRect, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z12) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f12) {
        c cVar = this.f1928a;
        cVar.f1940e = f12;
        cVar.a(this);
    }

    public void setWarmth(float f12) {
        c cVar = this.f1928a;
        cVar.f1942g = f12;
        cVar.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1928a = new c();
        this.f1929b = true;
        this.f1930c = 0.0f;
        this.f1931d = 0.0f;
        this.f1932e = Float.NaN;
        a(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f1928a = new c();
        this.f1929b = true;
        this.f1930c = 0.0f;
        this.f1931d = 0.0f;
        this.f1932e = Float.NaN;
        a(attributeSet);
    }
}
