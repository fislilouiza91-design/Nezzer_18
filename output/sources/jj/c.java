package jj;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends Drawable implements Drawable.Callback, e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f57060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f57061b;

    static {
        new Matrix();
    }

    public c(ColorDrawable colorDrawable) {
        a aVar = new a();
        aVar.f57055a = -1;
        aVar.f57056b = false;
        aVar.f57057c = null;
        aVar.f57058d = -1;
        aVar.f57059e = -1;
        this.f57061b = aVar;
        this.f57060a = colorDrawable;
        b.a(colorDrawable, this, this);
    }

    public final void a(Drawable drawable) {
        a aVar;
        b.a(this.f57060a, null, null);
        b.a(drawable, null, null);
        if (drawable != null && (aVar = this.f57061b) != null) {
            int i12 = aVar.f57055a;
            if (i12 != -1) {
                drawable.setAlpha(i12);
            }
            if (aVar.f57056b) {
                drawable.setColorFilter(aVar.f57057c);
            }
            int i13 = aVar.f57058d;
            if (i13 != -1) {
                drawable.setDither(i13 != 0);
            }
            int i14 = aVar.f57059e;
            if (i14 != -1) {
                drawable.setFilterBitmap(i14 != 0);
            }
        }
        if (drawable != null && drawable != this) {
            drawable.setBounds(getBounds());
            drawable.setChangingConfigurations(getChangingConfigurations());
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            drawable.setState(getState());
        }
        b.a(drawable, this, this);
        this.f57060a = drawable;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f57060a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f57060a;
    }

    public Drawable getDrawable() {
        return getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f57060a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f57060a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f57060a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f57060a.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f57060a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f57060a.mutate();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f57060a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i12) {
        return this.f57060a.setLevel(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        return this.f57060a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j12) {
        scheduleSelf(runnable, j12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        this.f57061b.f57055a = i12;
        this.f57060a.setAlpha(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        a aVar = this.f57061b;
        aVar.f57057c = colorFilter;
        aVar.f57056b = true;
        this.f57060a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z12) {
        this.f57061b.f57058d = z12 ? 1 : 0;
        this.f57060a.setDither(z12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z12) {
        this.f57061b.f57059e = z12 ? 1 : 0;
        this.f57060a.setFilterBitmap(z12);
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void setHotspot(float f12, float f13) {
        this.f57060a.setHotspot(f12, f13);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z12, boolean z13) {
        super.setVisible(z12, z13);
        return this.f57060a.setVisible(z12, z13);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // jj.d
    public void setTransformCallback(e eVar) {
    }
}
