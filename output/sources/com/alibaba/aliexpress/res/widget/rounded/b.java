package com.alibaba.aliexpress.res.widget.rounded;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f10182u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f10183a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f10184b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f10185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f10186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f10187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f10190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f10191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f10192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f10193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Shader.TileMode f10194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Shader.TileMode f10195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean[] f10198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f10201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView.ScaleType f10202t;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10203a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f10203a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10203a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10203a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10203a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10203a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10203a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10203a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public b(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f10185c = rectF;
        this.f10190h = new RectF();
        this.f10192j = new Matrix();
        this.f10193k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f10194l = tileMode;
        this.f10195m = tileMode;
        this.f10196n = true;
        this.f10197o = 0.0f;
        this.f10198p = new boolean[]{true, true, true, true};
        this.f10199q = false;
        this.f10200r = 0.0f;
        this.f10201s = ColorStateList.valueOf(-16777216);
        this.f10202t = ImageView.ScaleType.FIT_CENTER;
        this.f10186d = bitmap;
        int width = bitmap.getWidth();
        this.f10188f = width;
        int height = bitmap.getHeight();
        this.f10189g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f10187e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f10191i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f10201s.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f10200r);
    }

    public static Drawable a(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null || (drawable instanceof b)) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                layerDrawable.setDrawableByLayerId(layerDrawable.getId(i12), a(layerDrawable.getDrawable(i12)));
            }
            return layerDrawable;
        }
        if (drawable instanceof BitmapDrawable) {
            bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            } catch (Exception e12) {
                e12.printStackTrace();
                bitmapCreateBitmap = null;
            }
        }
        return bitmapCreateBitmap != null ? new b(bitmapCreateBitmap) : drawable;
    }

    public final void b(Canvas canvas) {
        boolean[] zArr = this.f10198p;
        for (boolean z12 : zArr) {
            if (z12) {
                if (this.f10197o == 0.0f) {
                    return;
                }
                RectF rectF = this.f10184b;
                float f12 = rectF.left;
                float f13 = rectF.top;
                float fWidth = rectF.width() + f12;
                float fHeight = rectF.height() + f13;
                float f14 = this.f10197o;
                boolean z13 = zArr[0];
                Paint paint = this.f10187e;
                RectF rectF2 = this.f10193k;
                if (!z13) {
                    rectF2.set(f12, f13, f12 + f14, f13 + f14);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[1]) {
                    rectF2.set(fWidth - f14, f13, fWidth, f14);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[2]) {
                    rectF2.set(fWidth - f14, fHeight - f14, fWidth, fHeight);
                    canvas.drawRect(rectF2, paint);
                }
                if (zArr[3]) {
                    return;
                }
                rectF2.set(f12, fHeight - f14, f14 + f12, fHeight);
                canvas.drawRect(rectF2, paint);
                return;
            }
        }
    }

    public final void c() {
        float fWidth;
        float fHeight;
        int i12 = a.f10203a[this.f10202t.ordinal()];
        int i13 = this.f10189g;
        int i14 = this.f10188f;
        RectF rectF = this.f10183a;
        Matrix matrix = this.f10192j;
        RectF rectF2 = this.f10190h;
        if (i12 == 1) {
            rectF2.set(rectF);
            float f12 = this.f10200r;
            rectF2.inset(f12 / 2.0f, f12 / 2.0f);
            matrix.reset();
            matrix.setTranslate((int) androidx.appcompat.graphics.drawable.a.a(rectF2.width(), i14, 0.5f, 0.5f), (int) androidx.appcompat.graphics.drawable.a.a(rectF2.height(), i13, 0.5f, 0.5f));
        } else if (i12 != 2) {
            RectF rectF3 = this.f10185c;
            if (i12 == 3) {
                matrix.reset();
                float fMin = (((float) i14) > rectF.width() || ((float) i13) > rectF.height()) ? Math.min(rectF.width() / i14, rectF.height() / i13) : 1.0f;
                float fWidth2 = (int) (((rectF.width() - (i14 * fMin)) * 0.5f) + 0.5f);
                float fHeight2 = (int) (((rectF.height() - (i13 * fMin)) * 0.5f) + 0.5f);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate(fWidth2, fHeight2);
                rectF2.set(rectF3);
                matrix.mapRect(rectF2);
                float f13 = this.f10200r;
                rectF2.inset(f13 / 2.0f, f13 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i12 == 5) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.END);
                matrix.mapRect(rectF2);
                float f14 = this.f10200r;
                rectF2.inset(f14 / 2.0f, f14 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i12 == 6) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.START);
                matrix.mapRect(rectF2);
                float f15 = this.f10200r;
                rectF2.inset(f15 / 2.0f, f15 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i12 != 7) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
                matrix.mapRect(rectF2);
                float f16 = this.f10200r;
                rectF2.inset(f16 / 2.0f, f16 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else {
                rectF2.set(rectF);
                float f17 = this.f10200r;
                rectF2.inset(f17 / 2.0f, f17 / 2.0f);
                matrix.reset();
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            }
        } else {
            rectF2.set(rectF);
            float f18 = this.f10200r;
            rectF2.inset(f18 / 2.0f, f18 / 2.0f);
            matrix.reset();
            float fWidth3 = 0.0f;
            if (rectF2.height() * i14 > rectF2.width() * i13) {
                fWidth = rectF2.height() / i13;
                fWidth3 = (rectF2.width() - (i14 * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = rectF2.width() / i14;
                fHeight = (rectF2.height() - (i13 * fWidth)) * 0.5f;
            }
            matrix.setScale(fWidth, fWidth);
            float f19 = this.f10200r;
            matrix.postTranslate((f19 / 2.0f) + ((int) (fWidth3 + 0.5f)), (f19 / 2.0f) + ((int) (fHeight + 0.5f)));
        }
        this.f10184b.set(rectF2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        float f12;
        float f13;
        boolean z12 = this.f10196n;
        Paint paint = this.f10187e;
        if (z12) {
            BitmapShader bitmapShader = new BitmapShader(this.f10186d, this.f10194l, this.f10195m);
            Shader.TileMode tileMode = this.f10194l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f10195m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f10192j);
            }
            paint.setShader(bitmapShader);
            this.f10196n = false;
        }
        boolean z13 = this.f10199q;
        RectF rectF = this.f10190h;
        Paint paint2 = this.f10191i;
        RectF rectF2 = this.f10184b;
        if (z13) {
            if (this.f10200r <= 0.0f) {
                canvas.drawOval(rectF2, paint);
                return;
            } else {
                canvas.drawOval(rectF2, paint);
                canvas.drawOval(rectF, paint2);
                return;
            }
        }
        boolean[] zArr = this.f10198p;
        for (boolean z14 : zArr) {
            if (z14) {
                float f14 = this.f10197o;
                if (this.f10200r <= 0.0f) {
                    canvas.drawRoundRect(rectF2, f14, f14, paint);
                    b(canvas);
                    return;
                }
                canvas.drawRoundRect(rectF2, f14, f14, paint);
                canvas.drawRoundRect(rectF, f14, f14, paint2);
                b(canvas);
                for (boolean z15 : zArr) {
                    if (z15) {
                        if (this.f10197o == 0.0f) {
                            return;
                        }
                        float f15 = rectF2.left;
                        float f16 = rectF2.top;
                        float fWidth = rectF2.width() + f15;
                        float fHeight = rectF2.height() + f16;
                        float f17 = this.f10197o;
                        float f18 = this.f10200r / 2.0f;
                        if (zArr[0]) {
                            canvas2 = canvas;
                            f12 = f16;
                        } else {
                            canvas2 = canvas;
                            canvas2.drawLine(f15 - f18, f16, f15 + f17, f16, paint2);
                            f12 = f16;
                            canvas2.drawLine(f15, f12 - f18, f15, f12 + f17, paint2);
                        }
                        if (!zArr[1]) {
                            float f19 = f12;
                            canvas2.drawLine((fWidth - f17) - f18, f19, fWidth, f12, paint2);
                            canvas2.drawLine(fWidth, f19 - f18, fWidth, f19 + f17, paint2);
                            fWidth = fWidth;
                        }
                        if (zArr[2]) {
                            f13 = fHeight;
                        } else {
                            canvas2.drawLine((fWidth - f17) - f18, fHeight, fWidth + f18, fHeight, paint2);
                            canvas2.drawLine(fWidth, fHeight - f17, fWidth, fHeight, paint2);
                            f13 = fHeight;
                        }
                        if (zArr[3]) {
                            return;
                        }
                        float f22 = f13;
                        canvas2.drawLine(f15 - f18, f13, f15 + f17, f22, paint2);
                        canvas2.drawLine(f15, f13 - f17, f15, f22, paint2);
                        return;
                    }
                }
                return;
            }
        }
        canvas.drawRect(rectF2, paint);
        if (this.f10200r > 0.0f) {
            canvas.drawRect(rectF, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10187e.getAlpha();
    }

    public int getBorderColor() {
        return this.f10201s.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f10201s;
    }

    public float getBorderWidth() {
        return this.f10200r;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f10187e.getColorFilter();
    }

    public float getCornerRadius() {
        return this.f10197o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10189g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10188f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f10202t;
    }

    public Bitmap getSourceBitmap() {
        return this.f10186d;
    }

    public Shader.TileMode getTileModeX() {
        return this.f10194l;
    }

    public Shader.TileMode getTileModeY() {
        return this.f10195m;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f10201s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f10183a.set(rect);
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState = this.f10201s.getColorForState(iArr, 0);
        Paint paint = this.f10191i;
        if (paint.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        this.f10187e.setAlpha(i12);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10187e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z12) {
        this.f10187e.setDither(z12);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z12) {
        this.f10187e.setFilterBitmap(z12);
        invalidateSelf();
    }
}
