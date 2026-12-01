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
    public final Bitmap f15189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15190b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitmapShader f15193e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15195g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15201m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15191c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15192d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f15194f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f15196h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f15197i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15198j = true;

    public d(Resources resources, Bitmap bitmap) {
        this.f15190b = 160;
        if (resources != null) {
            this.f15190b = resources.getDisplayMetrics().densityDpi;
        }
        this.f15189a = bitmap;
        if (bitmap == null) {
            this.f15201m = -1;
            this.f15200l = -1;
            this.f15193e = null;
        } else {
            this.f15200l = bitmap.getScaledWidth(this.f15190b);
            this.f15201m = bitmap.getScaledHeight(this.f15190b);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f15193e = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public void a(int i10, int i11, int i12, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public final void b() {
        if (this.f15198j) {
            boolean z10 = this.f15199k;
            Rect rect = this.f15196h;
            if (z10) {
                int iMin = Math.min(this.f15200l, this.f15201m);
                a(this.f15191c, iMin, iMin, getBounds(), this.f15196h);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f15195g = iMin2 * 0.5f;
            } else {
                a(this.f15191c, this.f15200l, this.f15201m, getBounds(), this.f15196h);
            }
            RectF rectF = this.f15197i;
            rectF.set(rect);
            BitmapShader bitmapShader = this.f15193e;
            if (bitmapShader != null) {
                Matrix matrix = this.f15194f;
                matrix.setTranslate(rectF.left, rectF.top);
                float fWidth = rectF.width();
                Bitmap bitmap = this.f15189a;
                matrix.preScale(fWidth / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                bitmapShader.setLocalMatrix(matrix);
                this.f15192d.setShader(bitmapShader);
            }
            this.f15198j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f15189a;
        if (bitmap == null) {
            return;
        }
        b();
        Paint paint = this.f15192d;
        if (paint.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f15196h, paint);
            return;
        }
        RectF rectF = this.f15197i;
        float f10 = this.f15195g;
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f15192d.getAlpha();
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.f15189a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f15192d.getColorFilter();
    }

    public float getCornerRadius() {
        return this.f15195g;
    }

    public int getGravity() {
        return this.f15191c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15201m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15200l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f15191c != 119 || this.f15199k || (bitmap = this.f15189a) == null || bitmap.hasAlpha() || this.f15192d.getAlpha() < 255 || this.f15195g > 0.05f) ? -3 : -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.f15192d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        if (this.f15199k) {
            this.f15195g = Math.min(this.f15201m, this.f15200l) / 2;
        }
        this.f15198j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Paint paint = this.f15192d;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    public void setAntiAlias(boolean z10) {
        this.f15192d.setAntiAlias(z10);
        invalidateSelf();
    }

    public void setCircular(boolean z10) {
        this.f15199k = z10;
        this.f15198j = true;
        if (!z10) {
            setCornerRadius(0.0f);
            return;
        }
        this.f15195g = Math.min(this.f15201m, this.f15200l) / 2;
        this.f15192d.setShader(this.f15193e);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15192d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setCornerRadius(float f10) {
        if (this.f15195g == f10) {
            return;
        }
        this.f15199k = false;
        boolean z10 = f10 > 0.05f;
        Paint paint = this.f15192d;
        if (z10) {
            paint.setShader(this.f15193e);
        } else {
            paint.setShader(null);
        }
        this.f15195g = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f15192d.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f15192d.setFilterBitmap(z10);
        invalidateSelf();
    }

    public void setGravity(int i10) {
        if (this.f15191c != i10) {
            this.f15191c = i10;
            this.f15198j = true;
            invalidateSelf();
        }
    }

    public void setMipMap(boolean z10) {
        throw new UnsupportedOperationException();
    }

    public void setTargetDensity(@NonNull Canvas canvas) {
        setTargetDensity(canvas.getDensity());
    }

    public void setTargetDensity(@NonNull DisplayMetrics displayMetrics) {
        setTargetDensity(displayMetrics.densityDpi);
    }

    public void setTargetDensity(int i10) {
        if (this.f15190b != i10) {
            if (i10 == 0) {
                i10 = 160;
            }
            this.f15190b = i10;
            Bitmap bitmap = this.f15189a;
            if (bitmap != null) {
                this.f15200l = bitmap.getScaledWidth(i10);
                this.f15201m = bitmap.getScaledHeight(this.f15190b);
            }
            invalidateSelf();
        }
    }
}
