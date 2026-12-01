package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageButton;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageFilterView.c f1920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f1924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1925f;
    LayerDrawable mLayer;
    Drawable[] mLayers;
    RectF mRect;
    ViewOutlineProvider mViewOutlineProvider;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterButton imageFilterButton = ImageFilterButton.this;
            int width = imageFilterButton.getWidth();
            int height = imageFilterButton.getHeight();
            outline.setRoundRect(0, 0, width, height, (imageFilterButton.f1922c * Math.min(width, height)) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterButton imageFilterButton = ImageFilterButton.this;
            outline.setRoundRect(0, 0, imageFilterButton.getWidth(), imageFilterButton.getHeight(), imageFilterButton.f1923d);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.f1920a = new ImageFilterView.c();
        this.f1921b = 0.0f;
        this.f1922c = 0.0f;
        this.f1923d = Float.NaN;
        this.f1925f = true;
        setPadding(0, 0, 0, 0);
    }

    private void setOverlay(boolean z12) {
        this.f1925f = z12;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.J1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 3) {
                    this.f1921b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1925f));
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
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1921b * 255.0f));
                super.setImageDrawable(this.mLayer);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f1920a.f1941f;
    }

    public float getCrossfade() {
        return this.f1921b;
    }

    public float getRound() {
        return this.f1923d;
    }

    public float getRoundPercent() {
        return this.f1922c;
    }

    public float getSaturation() {
        return this.f1920a.f1940e;
    }

    public float getWarmth() {
        return this.f1920a.f1942g;
    }

    public void setBrightness(float f12) {
        ImageFilterView.c cVar = this.f1920a;
        cVar.f1939d = f12;
        cVar.a(this);
    }

    public void setContrast(float f12) {
        ImageFilterView.c cVar = this.f1920a;
        cVar.f1941f = f12;
        cVar.a(this);
    }

    public void setCrossfade(float f12) {
        this.f1921b = f12;
        if (this.mLayers != null) {
            if (!this.f1925f) {
                this.mLayer.getDrawable(0).setAlpha((int) ((1.0f - this.f1921b) * 255.0f));
            }
            this.mLayer.getDrawable(1).setAlpha((int) (this.f1921b * 255.0f));
            super.setImageDrawable(this.mLayer);
        }
    }

    @RequiresApi(21)
    public void setRound(float f12) {
        if (Float.isNaN(f12)) {
            this.f1923d = f12;
            float f13 = this.f1922c;
            this.f1922c = -1.0f;
            setRoundPercent(f13);
            return;
        }
        boolean z12 = this.f1923d != f12;
        this.f1923d = f12;
        if (f12 != 0.0f) {
            if (this.f1924e == null) {
                this.f1924e = new Path();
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
            this.f1924e.reset();
            Path path = this.f1924e;
            RectF rectF = this.mRect;
            float f14 = this.f1923d;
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
        boolean z12 = this.f1922c != f12;
        this.f1922c = f12;
        if (f12 != 0.0f) {
            if (this.f1924e == null) {
                this.f1924e = new Path();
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
            float fMin = (Math.min(width, height) * this.f1922c) / 2.0f;
            this.mRect.set(0.0f, 0.0f, width, height);
            this.f1924e.reset();
            this.f1924e.addRoundRect(this.mRect, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z12) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f12) {
        ImageFilterView.c cVar = this.f1920a;
        cVar.f1940e = f12;
        cVar.a(this);
    }

    public void setWarmth(float f12) {
        ImageFilterView.c cVar = this.f1920a;
        cVar.f1942g = f12;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1920a = new ImageFilterView.c();
        this.f1921b = 0.0f;
        this.f1922c = 0.0f;
        this.f1923d = Float.NaN;
        this.f1925f = true;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f1920a = new ImageFilterView.c();
        this.f1921b = 0.0f;
        this.f1922c = 0.0f;
        this.f1923d = Float.NaN;
        this.f1925f = true;
        a(attributeSet);
    }
}
