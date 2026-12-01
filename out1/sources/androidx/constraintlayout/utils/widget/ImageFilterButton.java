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
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageFilterView.c f1392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f1396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1397f;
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
            outline.setRoundRect(0, 0, width, height, (imageFilterButton.f1394c * Math.min(width, height)) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterButton imageFilterButton = ImageFilterButton.this;
            outline.setRoundRect(0, 0, imageFilterButton.getWidth(), imageFilterButton.getHeight(), imageFilterButton.f1395d);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.f1392a = new ImageFilterView.c();
        this.f1393b = 0.0f;
        this.f1394c = 0.0f;
        this.f1395d = Float.NaN;
        this.f1397f = true;
        setPadding(0, 0, 0, 0);
    }

    private void setOverlay(boolean z10) {
        this.f1397f = z10;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.J1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 3) {
                    this.f1393b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1397f));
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
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1393b * 255.0f));
                super.setImageDrawable(this.mLayer);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f1392a.f1413f;
    }

    public float getCrossfade() {
        return this.f1393b;
    }

    public float getRound() {
        return this.f1395d;
    }

    public float getRoundPercent() {
        return this.f1394c;
    }

    public float getSaturation() {
        return this.f1392a.f1412e;
    }

    public float getWarmth() {
        return this.f1392a.f1414g;
    }

    public void setBrightness(float f10) {
        ImageFilterView.c cVar = this.f1392a;
        cVar.f1411d = f10;
        cVar.a(this);
    }

    public void setContrast(float f10) {
        ImageFilterView.c cVar = this.f1392a;
        cVar.f1413f = f10;
        cVar.a(this);
    }

    public void setCrossfade(float f10) {
        this.f1393b = f10;
        if (this.mLayers != null) {
            if (!this.f1397f) {
                this.mLayer.getDrawable(0).setAlpha((int) ((1.0f - this.f1393b) * 255.0f));
            }
            this.mLayer.getDrawable(1).setAlpha((int) (this.f1393b * 255.0f));
            super.setImageDrawable(this.mLayer);
        }
    }

    @RequiresApi(JSONToken.SET)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f1395d = f10;
            float f11 = this.f1394c;
            this.f1394c = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f1395d != f10;
        this.f1395d = f10;
        if (f10 != 0.0f) {
            if (this.f1396e == null) {
                this.f1396e = new Path();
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
            this.f1396e.reset();
            Path path = this.f1396e;
            RectF rectF = this.mRect;
            float f12 = this.f1395d;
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
        boolean z10 = this.f1394c != f10;
        this.f1394c = f10;
        if (f10 != 0.0f) {
            if (this.f1396e == null) {
                this.f1396e = new Path();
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
            float fMin = (Math.min(width, height) * this.f1394c) / 2.0f;
            this.mRect.set(0.0f, 0.0f, width, height);
            this.f1396e.reset();
            this.f1396e.addRoundRect(this.mRect, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        ImageFilterView.c cVar = this.f1392a;
        cVar.f1412e = f10;
        cVar.a(this);
    }

    public void setWarmth(float f10) {
        ImageFilterView.c cVar = this.f1392a;
        cVar.f1414g = f10;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1392a = new ImageFilterView.c();
        this.f1393b = 0.0f;
        this.f1394c = 0.0f;
        this.f1395d = Float.NaN;
        this.f1397f = true;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1392a = new ImageFilterView.c();
        this.f1393b = 0.0f;
        this.f1394c = 0.0f;
        this.f1395d = Float.NaN;
        this.f1397f = true;
        a(attributeSet);
    }
}
