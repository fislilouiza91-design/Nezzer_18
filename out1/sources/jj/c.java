package jj;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends Drawable implements Drawable.Callback, e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f14256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14257b;

    static {
        new Matrix();
    }

    public c(ColorDrawable colorDrawable) {
        a aVar = new a();
        aVar.f14251a = -1;
        aVar.f14252b = false;
        aVar.f14253c = null;
        aVar.f14254d = -1;
        aVar.f14255e = -1;
        this.f14257b = aVar;
        this.f14256a = colorDrawable;
        b.a(colorDrawable, this, this);
    }

    public final void a(Drawable drawable) {
        a aVar;
        b.a(this.f14256a, null, null);
        b.a(drawable, null, null);
        if (drawable != null && (aVar = this.f14257b) != null) {
            int i10 = aVar.f14251a;
            if (i10 != -1) {
                drawable.setAlpha(i10);
            }
            if (aVar.f14252b) {
                drawable.setColorFilter(aVar.f14253c);
            }
            int i11 = aVar.f14254d;
            if (i11 != -1) {
                drawable.setDither(i11 != 0);
            }
            int i12 = aVar.f14255e;
            if (i12 != -1) {
                drawable.setFilterBitmap(i12 != 0);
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
        this.f14256a = drawable;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f14256a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f14256a;
    }

    public Drawable getDrawable() {
        return getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14256a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14256a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f14256a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f14256a.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f14256a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f14256a.mutate();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f14256a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        return this.f14256a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        return this.f14256a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f14257b.f14251a = i10;
        this.f14256a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        a aVar = this.f14257b;
        aVar.f14253c = colorFilter;
        aVar.f14252b = true;
        this.f14256a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f14257b.f14254d = z10 ? 1 : 0;
        this.f14256a.setDither(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f14257b.f14255e = z10 ? 1 : 0;
        this.f14256a.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(JSONToken.SET)
    public final void setHotspot(float f10, float f11) {
        this.f14256a.setHotspot(f10, f11);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        super.setVisible(z10, z11);
        return this.f14256a.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // jj.d
    public void setTransformCallback(e eVar) {
    }
}
