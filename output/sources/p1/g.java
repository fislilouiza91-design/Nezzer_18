package p1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g extends Drawable implements Drawable.Callback, f, e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PorterDuff.Mode f65391g = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f65393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f65395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f65397f;

    @Override // p1.f
    public final Drawable a() {
        return this.f65397f;
    }

    @Override // p1.f
    public final void b(Drawable drawable) {
        Drawable drawable2 = this.f65397f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f65397f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            i iVar = this.f65395d;
            if (iVar != null) {
                iVar.f65400b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    public boolean c() {
        throw null;
    }

    @NonNull
    public final i d() {
        i iVar = this.f65395d;
        i iVar2 = new i();
        iVar2.f65401c = null;
        iVar2.f65402d = f65391g;
        if (iVar != null) {
            iVar2.f65399a = iVar.f65399a;
            iVar2.f65400b = iVar.f65400b;
            iVar2.f65401c = iVar.f65401c;
            iVar2.f65402d = iVar.f65402d;
        }
        return iVar2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f65397f.draw(canvas);
    }

    public final boolean e(int[] iArr) {
        if (c()) {
            i iVar = this.f65395d;
            ColorStateList colorStateList = iVar.f65401c;
            PorterDuff.Mode mode = iVar.f65402d;
            if (colorStateList == null || mode == null) {
                this.f65394c = false;
                clearColorFilter();
                return false;
            }
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f65394c || colorForState != this.f65392a || mode != this.f65393b) {
                setColorFilter(colorForState, mode);
                this.f65392a = colorForState;
                this.f65393b = mode;
                this.f65394c = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.f65395d;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f65397f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        i iVar = this.f65395d;
        if (iVar == null || iVar.f65400b == null) {
            return null;
        }
        iVar.f65399a = getChangingConfigurations();
        return this.f65395d;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable getCurrent() {
        return this.f65397f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f65397f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f65397f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public final int getLayoutDirection() {
        return a.b(this.f65397f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f65397f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f65397f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f65397f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        return this.f65397f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final int[] getState() {
        return this.f65397f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f65397f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public final boolean isAutoMirrored() {
        return a.C0840a.d(this.f65397f);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        i iVar;
        ColorStateList colorStateList = (!c() || (iVar = this.f65395d) == null) ? null : iVar.f65401c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f65397f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f65397f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        if (!this.f65396e && super.mutate() == this) {
            this.f65395d = d();
            Drawable drawable = this.f65397f;
            if (drawable != null) {
                drawable.mutate();
            }
            i iVar = this.f65395d;
            if (iVar != null) {
                Drawable drawable2 = this.f65397f;
                iVar.f65400b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f65396e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f65397f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public final boolean onLayoutDirectionChanged(int i12) {
        return a.c(this.f65397f, i12);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i12) {
        return this.f65397f.setLevel(i12);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j12) {
        scheduleSelf(runnable, j12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i12) {
        this.f65397f.setAlpha(i12);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public final void setAutoMirrored(boolean z12) {
        a.C0840a.e(this.f65397f, z12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i12) {
        this.f65397f.setChangingConfigurations(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f65397f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z12) {
        this.f65397f.setDither(z12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z12) {
        this.f65397f.setFilterBitmap(z12);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] iArr) {
        return e(iArr) || this.f65397f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i12) {
        setTintList(ColorStateList.valueOf(i12));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f65395d.f65401c = colorStateList;
        e(this.f65397f.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f65395d.f65402d = mode;
        e(this.f65397f.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z12, boolean z13) {
        return super.setVisible(z12, z13) || this.f65397f.setVisible(z12, z13);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
