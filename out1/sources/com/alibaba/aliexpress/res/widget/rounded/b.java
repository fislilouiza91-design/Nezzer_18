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
    public static final /* synthetic */ int f8075u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f8076a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f8077b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f8078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f8079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f8080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f8083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f8084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f8085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f8086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Shader.TileMode f8087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Shader.TileMode f8088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean[] f8091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f8093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f8094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView.ScaleType f8095t;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8096a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f8096a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8096a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8096a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8096a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8096a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8096a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8096a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public b(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f8078c = rectF;
        this.f8083h = new RectF();
        this.f8085j = new Matrix();
        this.f8086k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f8087l = tileMode;
        this.f8088m = tileMode;
        this.f8089n = true;
        this.f8090o = 0.0f;
        this.f8091p = new boolean[]{true, true, true, true};
        this.f8092q = false;
        this.f8093r = 0.0f;
        this.f8094s = ColorStateList.valueOf(-16777216);
        this.f8095t = ImageView.ScaleType.FIT_CENTER;
        this.f8079d = bitmap;
        int width = bitmap.getWidth();
        this.f8081f = width;
        int height = bitmap.getHeight();
        this.f8082g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f8080e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f8084i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f8094s.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f8093r);
    }

    public static Drawable a(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null || (drawable instanceof b)) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                layerDrawable.setDrawableByLayerId(layerDrawable.getId(i10), a(layerDrawable.getDrawable(i10)));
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
            } catch (Exception e10) {
                e10.printStackTrace();
                bitmapCreateBitmap = null;
            }
        }
        return bitmapCreateBitmap != null ? new b(bitmapCreateBitmap) : drawable;
    }

    public final void b(Canvas canvas) {
        boolean[] zArr = this.f8091p;
        for (boolean z10 : zArr) {
            if (z10) {
                if (this.f8090o == 0.0f) {
                    return;
                }
                RectF rectF = this.f8077b;
                float f10 = rectF.left;
                float f11 = rectF.top;
                float fWidth = rectF.width() + f10;
                float fHeight = rectF.height() + f11;
                float f12 = this.f8090o;
                boolean z11 = zArr[0];
                Paint paint = this.f8080e;
                RectF rectF2 = this.f8086k;
                if (!z11) {
                    rectF2.set(f10, f11, f10 + f12, f11 + f12);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[1]) {
                    rectF2.set(fWidth - f12, f11, fWidth, f12);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[2]) {
                    rectF2.set(fWidth - f12, fHeight - f12, fWidth, fHeight);
                    canvas.drawRect(rectF2, paint);
                }
                if (zArr[3]) {
                    return;
                }
                rectF2.set(f10, fHeight - f12, f12 + f10, fHeight);
                canvas.drawRect(rectF2, paint);
                return;
            }
        }
    }

    public final void c() {
        float fWidth;
        float fHeight;
        int i10 = a.f8096a[this.f8095t.ordinal()];
        int i11 = this.f8082g;
        int i12 = this.f8081f;
        RectF rectF = this.f8076a;
        Matrix matrix = this.f8085j;
        RectF rectF2 = this.f8083h;
        if (i10 == 1) {
            rectF2.set(rectF);
            float f10 = this.f8093r;
            rectF2.inset(f10 / 2.0f, f10 / 2.0f);
            matrix.reset();
            matrix.setTranslate((int) androidx.appcompat.graphics.drawable.a.a(rectF2.width(), i12, 0.5f, 0.5f), (int) androidx.appcompat.graphics.drawable.a.a(rectF2.height(), i11, 0.5f, 0.5f));
        } else if (i10 != 2) {
            RectF rectF3 = this.f8078c;
            if (i10 == 3) {
                matrix.reset();
                float fMin = (((float) i12) > rectF.width() || ((float) i11) > rectF.height()) ? Math.min(rectF.width() / i12, rectF.height() / i11) : 1.0f;
                float fWidth2 = (int) (((rectF.width() - (i12 * fMin)) * 0.5f) + 0.5f);
                float fHeight2 = (int) (((rectF.height() - (i11 * fMin)) * 0.5f) + 0.5f);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate(fWidth2, fHeight2);
                rectF2.set(rectF3);
                matrix.mapRect(rectF2);
                float f11 = this.f8093r;
                rectF2.inset(f11 / 2.0f, f11 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 == 5) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.END);
                matrix.mapRect(rectF2);
                float f12 = this.f8093r;
                rectF2.inset(f12 / 2.0f, f12 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 == 6) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.START);
                matrix.mapRect(rectF2);
                float f13 = this.f8093r;
                rectF2.inset(f13 / 2.0f, f13 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 != 7) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
                matrix.mapRect(rectF2);
                float f14 = this.f8093r;
                rectF2.inset(f14 / 2.0f, f14 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else {
                rectF2.set(rectF);
                float f15 = this.f8093r;
                rectF2.inset(f15 / 2.0f, f15 / 2.0f);
                matrix.reset();
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            }
        } else {
            rectF2.set(rectF);
            float f16 = this.f8093r;
            rectF2.inset(f16 / 2.0f, f16 / 2.0f);
            matrix.reset();
            float fWidth3 = 0.0f;
            if (rectF2.height() * i12 > rectF2.width() * i11) {
                fWidth = rectF2.height() / i11;
                fWidth3 = (rectF2.width() - (i12 * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = rectF2.width() / i12;
                fHeight = (rectF2.height() - (i11 * fWidth)) * 0.5f;
            }
            matrix.setScale(fWidth, fWidth);
            float f17 = this.f8093r;
            matrix.postTranslate((f17 / 2.0f) + ((int) (fWidth3 + 0.5f)), (f17 / 2.0f) + ((int) (fHeight + 0.5f)));
        }
        this.f8077b.set(rectF2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        float f10;
        float f11;
        boolean z10 = this.f8089n;
        Paint paint = this.f8080e;
        if (z10) {
            BitmapShader bitmapShader = new BitmapShader(this.f8079d, this.f8087l, this.f8088m);
            Shader.TileMode tileMode = this.f8087l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f8088m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f8085j);
            }
            paint.setShader(bitmapShader);
            this.f8089n = false;
        }
        boolean z11 = this.f8092q;
        RectF rectF = this.f8083h;
        Paint paint2 = this.f8084i;
        RectF rectF2 = this.f8077b;
        if (z11) {
            if (this.f8093r <= 0.0f) {
                canvas.drawOval(rectF2, paint);
                return;
            } else {
                canvas.drawOval(rectF2, paint);
                canvas.drawOval(rectF, paint2);
                return;
            }
        }
        boolean[] zArr = this.f8091p;
        for (boolean z12 : zArr) {
            if (z12) {
                float f12 = this.f8090o;
                if (this.f8093r <= 0.0f) {
                    canvas.drawRoundRect(rectF2, f12, f12, paint);
                    b(canvas);
                    return;
                }
                canvas.drawRoundRect(rectF2, f12, f12, paint);
                canvas.drawRoundRect(rectF, f12, f12, paint2);
                b(canvas);
                for (boolean z13 : zArr) {
                    if (z13) {
                        if (this.f8090o == 0.0f) {
                            return;
                        }
                        float f13 = rectF2.left;
                        float f14 = rectF2.top;
                        float fWidth = rectF2.width() + f13;
                        float fHeight = rectF2.height() + f14;
                        float f15 = this.f8090o;
                        float f16 = this.f8093r / 2.0f;
                        if (zArr[0]) {
                            canvas2 = canvas;
                            f10 = f14;
                        } else {
                            canvas2 = canvas;
                            canvas2.drawLine(f13 - f16, f14, f13 + f15, f14, paint2);
                            f10 = f14;
                            canvas2.drawLine(f13, f10 - f16, f13, f10 + f15, paint2);
                        }
                        if (!zArr[1]) {
                            float f17 = f10;
                            canvas2.drawLine((fWidth - f15) - f16, f17, fWidth, f10, paint2);
                            canvas2.drawLine(fWidth, f17 - f16, fWidth, f17 + f15, paint2);
                            fWidth = fWidth;
                        }
                        if (zArr[2]) {
                            f11 = fHeight;
                        } else {
                            canvas2.drawLine((fWidth - f15) - f16, fHeight, fWidth + f16, fHeight, paint2);
                            canvas2.drawLine(fWidth, fHeight - f15, fWidth, fHeight, paint2);
                            f11 = fHeight;
                        }
                        if (zArr[3]) {
                            return;
                        }
                        float f18 = f11;
                        canvas2.drawLine(f13 - f16, f11, f13 + f15, f18, paint2);
                        canvas2.drawLine(f13, f11 - f15, f13, f18, paint2);
                        return;
                    }
                }
                return;
            }
        }
        canvas.drawRect(rectF2, paint);
        if (this.f8093r > 0.0f) {
            canvas.drawRect(rectF, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8080e.getAlpha();
    }

    public int getBorderColor() {
        return this.f8094s.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.f8094s;
    }

    public float getBorderWidth() {
        return this.f8093r;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f8080e.getColorFilter();
    }

    public float getCornerRadius() {
        return this.f8090o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f8082g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f8081f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f8095t;
    }

    public Bitmap getSourceBitmap() {
        return this.f8079d;
    }

    public Shader.TileMode getTileModeX() {
        return this.f8087l;
    }

    public Shader.TileMode getTileModeY() {
        return this.f8088m;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f8094s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f8076a.set(rect);
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState = this.f8094s.getColorForState(iArr, 0);
        Paint paint = this.f8084i;
        if (paint.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f8080e.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8080e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f8080e.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f8080e.setFilterBitmap(z10);
        invalidateSelf();
    }
}
