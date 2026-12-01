package p1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f65378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65379b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitmapShader f65382e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f65384g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f65388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f65389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f65390m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65380c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f65381d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f65383f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f65385h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f65386i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f65387j = true;

    public d(Resources resources, Bitmap bitmap) {
        this.f65379b = 160;
        if (resources != null) {
            this.f65379b = resources.getDisplayMetrics().densityDpi;
        }
        this.f65378a = bitmap;
        if (bitmap == null) {
            this.f65390m = -1;
            this.f65389l = -1;
            this.f65382e = null;
        } else {
            this.f65389l = bitmap.getScaledWidth(this.f65379b);
            this.f65390m = bitmap.getScaledHeight(this.f65379b);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f65382e = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public void a(int i12, int i13, int i14, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public final void b() {
        if (this.f65387j) {
            boolean z12 = this.f65388k;
            Rect rect = this.f65385h;
            if (z12) {
                int iMin = Math.min(this.f65389l, this.f65390m);
                a(this.f65380c, iMin, iMin, getBounds(), this.f65385h);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f65384g = iMin2 * 0.5f;
            } else {
                a(this.f65380c, this.f65389l, this.f65390m, getBounds(), this.f65385h);
            }
            RectF rectF = this.f65386i;
            rectF.set(rect);
            BitmapShader bitmapShader = this.f65382e;
            if (bitmapShader != null) {
                Matrix matrix = this.f65383f;
                matrix.setTranslate(rectF.left, rectF.top);
                float fWidth = rectF.width();
                Bitmap bitmap = this.f65378a;
                matrix.preScale(fWidth / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                bitmapShader.setLocalMatrix(matrix);
                this.f65381d.setShader(bitmapShader);
            }
            this.f65387j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f65378a;
        if (bitmap == null) {
            return;
        }
        b();
        Paint paint = this.f65381d;
        if (paint.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f65385h, paint);
            return;
        }
        RectF rectF = this.f65386i;
        float f12 = this.f65384g;
        canvas.drawRoundRect(rectF, f12, f12, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f65381d.getAlpha();
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.f65378a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f65381d.getColorFilter();
    }

    public float getCornerRadius() {
        return this.f65384g;
    }

    public int getGravity() {
        return this.f65380c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f65390m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f65389l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f65380c != 119 || this.f65388k || (bitmap = this.f65378a) == null || bitmap.hasAlpha() || this.f65381d.getAlpha() < 255 || this.f65384g > 0.05f) ? -3 : -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.f65381d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        if (this.f65388k) {
            this.f65384g = Math.min(this.f65390m, this.f65389l) / 2;
        }
        this.f65387j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        Paint paint = this.f65381d;
        if (i12 != paint.getAlpha()) {
            paint.setAlpha(i12);
            invalidateSelf();
        }
    }

    public void setAntiAlias(boolean z12) {
        this.f65381d.setAntiAlias(z12);
        invalidateSelf();
    }

    public void setCircular(boolean z12) {
        this.f65388k = z12;
        this.f65387j = true;
        if (!z12) {
            setCornerRadius(0.0f);
            return;
        }
        this.f65384g = Math.min(this.f65390m, this.f65389l) / 2;
        this.f65381d.setShader(this.f65382e);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f65381d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setCornerRadius(float f12) {
        if (this.f65384g == f12) {
            return;
        }
        this.f65388k = false;
        boolean z12 = f12 > 0.05f;
        Paint paint = this.f65381d;
        if (z12) {
            paint.setShader(this.f65382e);
        } else {
            paint.setShader(null);
        }
        this.f65384g = f12;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z12) {
        this.f65381d.setDither(z12);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z12) {
        this.f65381d.setFilterBitmap(z12);
        invalidateSelf();
    }

    public void setGravity(int i12) {
        if (this.f65380c != i12) {
            this.f65380c = i12;
            this.f65387j = true;
            invalidateSelf();
        }
    }

    public void setMipMap(boolean z12) {
        throw new UnsupportedOperationException();
    }

    public void setTargetDensity(@NonNull Canvas canvas) {
        setTargetDensity(canvas.getDensity());
    }

    public void setTargetDensity(@NonNull DisplayMetrics displayMetrics) {
        setTargetDensity(displayMetrics.densityDpi);
    }

    public void setTargetDensity(int i12) {
        if (this.f65379b != i12) {
            if (i12 == 0) {
                i12 = 160;
            }
            this.f65379b = i12;
            Bitmap bitmap = this.f65378a;
            if (bitmap != null) {
                this.f65389l = bitmap.getScaledWidth(i12);
                this.f65390m = bitmap.getScaledHeight(this.f65379b);
            }
            invalidateSelf();
        }
    }
}
