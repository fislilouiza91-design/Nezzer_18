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
    public static final PorterDuff.Mode f15202g = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f15204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f15206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f15208f;

    @Override // p1.f
    public final Drawable a() {
        return this.f15208f;
    }

    @Override // p1.f
    public final void b(Drawable drawable) {
        Drawable drawable2 = this.f15208f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f15208f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            i iVar = this.f15206d;
            if (iVar != null) {
                iVar.f15211b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    public boolean c() {
        throw null;
    }

    @NonNull
    public final i d() {
        i iVar = this.f15206d;
        i iVar2 = new i();
        iVar2.f15212c = null;
        iVar2.f15213d = f15202g;
        if (iVar != null) {
            iVar2.f15210a = iVar.f15210a;
            iVar2.f15211b = iVar.f15211b;
            iVar2.f15212c = iVar.f15212c;
            iVar2.f15213d = iVar.f15213d;
        }
        return iVar2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f15208f.draw(canvas);
    }

    public final boolean e(int[] iArr) {
        if (c()) {
            i iVar = this.f15206d;
            ColorStateList colorStateList = iVar.f15212c;
            PorterDuff.Mode mode = iVar.f15213d;
            if (colorStateList == null || mode == null) {
                this.f15205c = false;
                clearColorFilter();
                return false;
            }
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f15205c || colorForState != this.f15203a || mode != this.f15204b) {
                setColorFilter(colorForState, mode);
                this.f15203a = colorForState;
                this.f15204b = mode;
                this.f15205c = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.f15206d;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f15208f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        i iVar = this.f15206d;
        if (iVar == null || iVar.f15211b == null) {
            return null;
        }
        iVar.f15210a = getChangingConfigurations();
        return this.f15206d;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable getCurrent() {
        return this.f15208f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f15208f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f15208f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public final int getLayoutDirection() {
        return a.b(this.f15208f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f15208f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f15208f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f15208f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        return this.f15208f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final int[] getState() {
        return this.f15208f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f15208f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public final boolean isAutoMirrored() {
        return a.C0174a.d(this.f15208f);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        i iVar;
        ColorStateList colorStateList = (!c() || (iVar = this.f15206d) == null) ? null : iVar.f15212c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f15208f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f15208f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        if (!this.f15207e && super.mutate() == this) {
            this.f15206d = d();
            Drawable drawable = this.f15208f;
            if (drawable != null) {
                drawable.mutate();
            }
            i iVar = this.f15206d;
            if (iVar != null) {
                Drawable drawable2 = this.f15208f;
                iVar.f15211b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f15207e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15208f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public final boolean onLayoutDirectionChanged(int i10) {
        return a.c(this.f15208f, i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        return this.f15208f.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f15208f.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public final void setAutoMirrored(boolean z10) {
        a.C0174a.e(this.f15208f, z10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i10) {
        this.f15208f.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f15208f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        this.f15208f.setDither(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z10) {
        this.f15208f.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] iArr) {
        return e(iArr) || this.f15208f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f15206d.f15212c = colorStateList;
        e(this.f15208f.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f15206d.f15213d = mode;
        e(this.f15208f.getState());
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f15208f.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
