package com.alibaba.aliexpress.res.widget.rounded;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.app.d;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundedImageView extends RemoteImageView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final float DEFAULT_BORDER_WIDTH = 0.0f;
    public static final float DEFAULT_RADIUS = 0.0f;
    public static final Shader.TileMode DEFAULT_TILE_MODE = Shader.TileMode.CLAMP;
    public static final ImageView.ScaleType[] R = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public static final String TAG = "RoundedImageView";
    public final float[] C;
    public Drawable D;
    public ColorStateList E;
    public float F;
    public ColorFilter G;
    public boolean H;
    public Drawable I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public ImageView.ScaleType O;
    public Shader.TileMode P;
    public Shader.TileMode Q;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10157a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f10157a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10157a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10157a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10157a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10157a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10157a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10157a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.C = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.E = ColorStateList.valueOf(-16777216);
        this.F = 0.0f;
        this.G = null;
        this.H = false;
        this.J = false;
        this.K = false;
        this.L = false;
        Shader.TileMode tileMode = DEFAULT_TILE_MODE;
        this.P = tileMode;
        this.Q = tileMode;
    }

    public static Shader.TileMode c(int i12) {
        if (i12 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i12 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i12 != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    public final void d(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof b)) {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i12 = 0; i12 < numberOfLayers; i12++) {
                    d(layerDrawable.getDrawable(i12), scaleType);
                }
                return;
            }
            return;
        }
        b bVar = (b) drawable;
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (bVar.f10202t != scaleType) {
            bVar.f10202t = scaleType;
            bVar.c();
        }
        float f12 = this.F;
        bVar.f10200r = f12;
        Paint paint = bVar.f10191i;
        paint.setStrokeWidth(f12);
        ColorStateList colorStateListValueOf = this.E;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        bVar.f10201s = colorStateListValueOf;
        paint.setColor(colorStateListValueOf.getColorForState(bVar.getState(), -16777216));
        bVar.f10199q = this.K;
        Shader.TileMode tileMode = this.P;
        if (bVar.f10194l != tileMode) {
            bVar.f10194l = tileMode;
            bVar.f10196n = true;
            bVar.invalidateSelf();
        }
        Shader.TileMode tileMode2 = this.Q;
        if (bVar.f10195m != tileMode2) {
            bVar.f10195m = tileMode2;
            bVar.f10196n = true;
            bVar.invalidateSelf();
        }
        float[] fArr = this.C;
        if (fArr != null) {
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[2];
            float f16 = fArr[3];
            HashSet hashSet = new HashSet(4);
            hashSet.add(Float.valueOf(f13));
            hashSet.add(Float.valueOf(f14));
            hashSet.add(Float.valueOf(f15));
            hashSet.add(Float.valueOf(f16));
            hashSet.remove(Float.valueOf(0.0f));
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
            }
            if (hashSet.isEmpty()) {
                bVar.f10197o = 0.0f;
            } else {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                    throw new IllegalArgumentException("Invalid radius value: " + fFloatValue);
                }
                bVar.f10197o = fFloatValue;
            }
            boolean z12 = f13 > 0.0f;
            boolean[] zArr = bVar.f10198p;
            zArr[0] = z12;
            zArr[1] = f14 > 0.0f;
            zArr[2] = f15 > 0.0f;
            zArr[3] = f16 > 0.0f;
        }
        Drawable drawable2 = this.I;
        if (drawable2 == null || !this.H) {
            return;
        }
        Drawable drawableMutate = drawable2.mutate();
        this.I = drawableMutate;
        if (this.J) {
            drawableMutate.setColorFilter(this.G);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public final void e(boolean z12) {
        if (this.L) {
            if (z12) {
                this.D = b.a(this.D);
            }
            d(this.D, ImageView.ScaleType.FIT_XY);
        }
    }

    public final void f() {
        d(this.I, this.O);
    }

    @ColorInt
    public int getBorderColor() {
        return this.E.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.E;
    }

    public float getBorderWidth() {
        return this.F;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f12 : this.C) {
            fMax = Math.max(f12, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.O;
    }

    public Shader.TileMode getTileModeX() {
        return this.P;
    }

    public Shader.TileMode getTileModeY() {
        return this.Q;
    }

    public boolean isOval() {
        return this.K;
    }

    public void mutateBackground(boolean z12) {
        if (this.L == z12) {
            return;
        }
        this.L = z12;
        e(true);
        invalidate();
    }

    public boolean mutatesBackground() {
        return this.L;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i12) {
        ColorDrawable colorDrawable = new ColorDrawable(i12);
        this.D = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.D = drawable;
        e(true);
        super.setBackgroundDrawable(this.D);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(@DrawableRes int i12) {
        this.N = i12;
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources != null) {
            int i13 = this.N;
            if (i13 != 0) {
                try {
                    drawable = resources.getDrawable(i13);
                } catch (Exception unused) {
                    this.N = 0;
                }
            }
            drawable = b.a(drawable);
        }
        this.D = drawable;
        setBackgroundDrawable(drawable);
    }

    public void setBorderColor(@ColorInt int i12) {
        setBorderColor(ColorStateList.valueOf(i12));
    }

    public void setBorderWidth(@DimenRes int i12) {
        setBorderWidth(getResources().getDimension(i12));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.G != colorFilter) {
            this.G = colorFilter;
            this.J = true;
            this.H = true;
            Drawable drawable = this.I;
            if (drawable != null) {
                Drawable drawableMutate = drawable.mutate();
                this.I = drawableMutate;
                if (this.J) {
                    drawableMutate.setColorFilter(this.G);
                }
            }
            invalidate();
        }
    }

    public void setCornerRadius(float f12) {
        setCornerRadius(f12, f12, f12, f12);
    }

    public void setCornerRadiusDimen(@DimenRes int i12) {
        float dimension = getResources().getDimension(i12);
        setCornerRadius(dimension, dimension, dimension, dimension);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b bVar;
        this.M = 0;
        if (bitmap != null) {
            bVar = new b(bitmap);
        } else {
            int i12 = b.f10182u;
            bVar = null;
        }
        this.I = bVar;
        f();
        super.setImageDrawable(this.I);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.M = 0;
        this.I = b.a(drawable);
        f();
        super.setImageDrawable(this.I);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(@DrawableRes int i12) {
        if (this.M != i12) {
            this.M = i12;
            Resources resources = getResources();
            Drawable drawable = null;
            if (resources != null) {
                int i13 = this.M;
                if (i13 != 0) {
                    try {
                        drawable = resources.getDrawable(i13);
                    } catch (Exception unused) {
                        this.M = 0;
                    }
                }
                drawable = b.a(drawable);
            }
            this.I = drawable;
            f();
            super.setImageDrawable(this.I);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z12) {
        this.K = z12;
        f();
        e(false);
        invalidate();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.O != scaleType) {
            this.O = scaleType;
            switch (a.f10157a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            f();
            e(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.P == tileMode) {
            return;
        }
        this.P = tileMode;
        f();
        e(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.Q == tileMode) {
            return;
        }
        this.Q = tileMode;
        f();
        e(false);
        invalidate();
    }

    public float getCornerRadius(int i12) {
        return this.C[i12];
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.E.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.E = colorStateList;
        f();
        e(false);
        if (this.F > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f12) {
        if (this.F == f12) {
            return;
        }
        this.F = f12;
        f();
        e(false);
        invalidate();
    }

    public void setCornerRadius(int i12, float f12) {
        float[] fArr = this.C;
        if (fArr[i12] == f12) {
            return;
        }
        fArr[i12] = f12;
        f();
        e(false);
        invalidate();
    }

    public void setCornerRadiusDimen(int i12, @DimenRes int i13) {
        setCornerRadius(i12, getResources().getDimensionPixelSize(i13));
    }

    public void setCornerRadius(float f12, float f13, float f14, float f15) {
        float[] fArr = this.C;
        if (fArr[0] == f12 && fArr[1] == f13 && fArr[2] == f15 && fArr[3] == f14) {
            return;
        }
        fArr[0] = f12;
        fArr[1] = f13;
        fArr[3] = f14;
        fArr[2] = f15;
        f();
        e(false);
        invalidate();
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.C = fArr;
        this.E = ColorStateList.valueOf(-16777216);
        this.F = 0.0f;
        this.G = null;
        this.H = false;
        this.J = false;
        this.K = false;
        this.L = false;
        Shader.TileMode tileMode = DEFAULT_TILE_MODE;
        this.P = tileMode;
        this.Q = tileMode;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25000c3);
            int i12 = typedArrayObtainStyledAttributes.getInt(0, -1);
            if (i12 >= 0) {
                setScaleType(R[i12]);
            } else {
                setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
            fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -1);
            int length = fArr.length;
            boolean z12 = false;
            for (int i13 = 0; i13 < length; i13++) {
                float[] fArr2 = this.C;
                if (fArr2[i13] < 0.0f) {
                    fArr2[i13] = 0.0f;
                } else {
                    z12 = true;
                }
            }
            if (!z12) {
                dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
                int length2 = this.C.length;
                for (int i14 = 0; i14 < length2; i14++) {
                    this.C[i14] = dimensionPixelSize;
                }
            }
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
            this.F = dimensionPixelSize2;
            if (dimensionPixelSize2 < 0.0f) {
                this.F = 0.0f;
            }
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
            this.E = colorStateList;
            if (colorStateList == null) {
                this.E = ColorStateList.valueOf(-16777216);
            }
            this.L = typedArrayObtainStyledAttributes.getBoolean(8, false);
            this.K = typedArrayObtainStyledAttributes.getBoolean(9, false);
            int i15 = typedArrayObtainStyledAttributes.getInt(10, -2);
            if (i15 != -2) {
                setTileModeX(c(i15));
                setTileModeY(c(i15));
            }
            int i16 = typedArrayObtainStyledAttributes.getInt(11, -2);
            if (i16 != -2) {
                setTileModeX(c(i16));
            }
            int i17 = typedArrayObtainStyledAttributes.getInt(12, -2);
            if (i17 != -2) {
                setTileModeY(c(i17));
            }
            f();
            e(true);
            if (this.L) {
                super.setBackgroundDrawable(this.D);
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
