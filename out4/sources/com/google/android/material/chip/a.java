package com.google.android.material.chip;

import aj1.h;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.AnimatorRes;
import androidx.annotation.AttrRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.k;
import com.google.android.material.internal.n;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.huawei.hms.framework.common.NetworkUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import lj1.c;
import p1.f;
import u1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends MaterialShapeDrawable implements Drawable.Callback, k.b {
    public static final int[] w1 = {R.attr.state_enabled};
    public static final ShapeDrawable x1 = new ShapeDrawable(new OvalShape());
    public float A;

    @Nullable
    public ColorStateList B;
    public float C;
    public float C0;

    @Nullable
    public ColorStateList D;

    @Nullable
    public CharSequence E;
    public boolean F;

    @Nullable
    public Drawable G;

    @Nullable
    public ColorStateList H;
    public float I;
    public boolean J;
    public boolean K;

    @Nullable
    public Drawable L;

    @Nullable
    public RippleDrawable M;

    @Nullable
    public ColorStateList N;
    public float O;

    @Nullable
    public SpannableStringBuilder P;
    public boolean Q;
    public boolean R;
    public float R0;

    @Nullable
    public Drawable S;
    public float S0;

    @Nullable
    public ColorStateList T;
    public float T0;

    @NonNull
    public final Context U0;

    @Nullable
    public h V;
    public final Paint V0;

    @Nullable
    public h W;
    public final Paint.FontMetrics W0;
    public float X;
    public final RectF X0;
    public float Y;
    public final PointF Y0;
    public float Z;
    public final Path Z0;

    @NonNull
    public final k a1;

    @ColorInt
    public int b1;
    public float c0;

    @ColorInt
    public int c1;

    @ColorInt
    public int d1;

    @ColorInt
    public int e1;

    @ColorInt
    public int f1;

    @ColorInt
    public int g1;
    public boolean h1;

    @ColorInt
    public int i1;
    public int j1;

    @Nullable
    public ColorFilter k1;

    @Nullable
    public PorterDuffColorFilter l1;

    @Nullable
    public ColorStateList m1;

    @Nullable
    public PorterDuff.Mode n1;
    public int[] o1;
    public boolean p1;

    @Nullable
    public ColorStateList q1;

    @NonNull
    public WeakReference<InterfaceC0028a> r1;
    public TextUtils.TruncateAt s1;
    public boolean t1;
    public int u1;
    public boolean v1;

    @Nullable
    public ColorStateList x;

    @Nullable
    public ColorStateList y;
    public float z;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0028a {
        void onChipDrawableSizeChange();
    }

    public a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, 2131952914);
        this.A = -1.0f;
        this.V0 = new Paint(1);
        this.W0 = new Paint.FontMetrics();
        this.X0 = new RectF();
        this.Y0 = new PointF();
        this.Z0 = new Path();
        this.j1 = 255;
        this.n1 = PorterDuff.Mode.SRC_IN;
        this.r1 = new WeakReference<>(null);
        h(context);
        this.U0 = context;
        k kVar = new k(this);
        this.a1 = kVar;
        this.E = "";
        kVar.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = w1;
        setState(iArr);
        if (!Arrays.equals(this.o1, iArr)) {
            this.o1 = iArr;
            if (w()) {
                t(getState(), iArr);
            }
        }
        this.t1 = true;
        x1.setTint(-1);
    }

    private float getCurrentChipIconHeight() {
        Drawable drawable = this.h1 ? this.S : this.G;
        float fCeil = this.I;
        if (fCeil <= BitmapDescriptorFactory.HUE_RED && drawable != null) {
            fCeil = (float) Math.ceil(s.b(24, this.U0));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float getCurrentChipIconWidth() {
        Drawable drawable = this.h1 ? this.S : this.G;
        float f = this.I;
        return (f > BitmapDescriptorFactory.HUE_RED || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    @Nullable
    private ColorFilter getTintColorFilter() {
        ColorFilter colorFilter = this.k1;
        return colorFilter != null ? colorFilter : this.l1;
    }

    @NonNull
    public static a p(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        int resourceId;
        a aVar = new a(context, attributeSet, i);
        TypedArray typedArrayD = n.d(aVar.U0, attributeSet, d.S, i, 2131952914, new int[0]);
        aVar.v1 = typedArrayD.hasValue(37);
        Context context2 = aVar.U0;
        aVar.setChipSurfaceColor(c.a(context2, typedArrayD, 24));
        aVar.setChipBackgroundColor(c.a(context2, typedArrayD, 11));
        aVar.setChipMinHeight(typedArrayD.getDimension(19, BitmapDescriptorFactory.HUE_RED));
        if (typedArrayD.hasValue(12)) {
            aVar.setChipCornerRadius(typedArrayD.getDimension(12, BitmapDescriptorFactory.HUE_RED));
        }
        aVar.setChipStrokeColor(c.a(context2, typedArrayD, 22));
        aVar.setChipStrokeWidth(typedArrayD.getDimension(23, BitmapDescriptorFactory.HUE_RED));
        aVar.setRippleColor(c.a(context2, typedArrayD, 36));
        aVar.setText(typedArrayD.getText(5));
        lj1.d dVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new lj1.d(context2, resourceId);
        dVar.k = typedArrayD.getDimension(1, dVar.k);
        aVar.setTextAppearance(dVar);
        int i2 = typedArrayD.getInt(3, 0);
        if (i2 == 1) {
            aVar.setEllipsize(TextUtils.TruncateAt.START);
        } else if (i2 == 2) {
            aVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i2 == 3) {
            aVar.setEllipsize(TextUtils.TruncateAt.END);
        }
        aVar.setChipIconVisible(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            aVar.setChipIconVisible(typedArrayD.getBoolean(15, false));
        }
        aVar.setChipIcon(c.d(context2, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            aVar.setChipIconTint(c.a(context2, typedArrayD, 17));
        }
        aVar.setChipIconSize(typedArrayD.getDimension(16, -1.0f));
        aVar.setCloseIconVisible(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            aVar.setCloseIconVisible(typedArrayD.getBoolean(26, false));
        }
        aVar.setCloseIcon(c.d(context2, typedArrayD, 25));
        aVar.setCloseIconTint(c.a(context2, typedArrayD, 30));
        aVar.setCloseIconSize(typedArrayD.getDimension(28, BitmapDescriptorFactory.HUE_RED));
        aVar.setCheckable(typedArrayD.getBoolean(6, false));
        aVar.setCheckedIconVisible(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            aVar.setCheckedIconVisible(typedArrayD.getBoolean(8, false));
        }
        aVar.setCheckedIcon(c.d(context2, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            aVar.setCheckedIconTint(c.a(context2, typedArrayD, 9));
        }
        aVar.setShowMotionSpec(h.a(context2, typedArrayD, 39));
        aVar.setHideMotionSpec(h.a(context2, typedArrayD, 33));
        aVar.setChipStartPadding(typedArrayD.getDimension(21, BitmapDescriptorFactory.HUE_RED));
        aVar.setIconStartPadding(typedArrayD.getDimension(35, BitmapDescriptorFactory.HUE_RED));
        aVar.setIconEndPadding(typedArrayD.getDimension(34, BitmapDescriptorFactory.HUE_RED));
        aVar.setTextStartPadding(typedArrayD.getDimension(41, BitmapDescriptorFactory.HUE_RED));
        aVar.setTextEndPadding(typedArrayD.getDimension(40, BitmapDescriptorFactory.HUE_RED));
        aVar.setCloseIconStartPadding(typedArrayD.getDimension(29, BitmapDescriptorFactory.HUE_RED));
        aVar.setCloseIconEndPadding(typedArrayD.getDimension(27, BitmapDescriptorFactory.HUE_RED));
        aVar.setChipEndPadding(typedArrayD.getDimension(13, BitmapDescriptorFactory.HUE_RED));
        aVar.setMaxWidth(typedArrayD.getDimensionPixelSize(4, NetworkUtil.UNAVAILABLE));
        typedArrayD.recycle();
        return aVar;
    }

    public static boolean q(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean r(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private void setChipSurfaceColor(@Nullable ColorStateList colorStateList) {
        if (this.x != colorStateList) {
            this.x = colorStateList;
            onStateChange(getState());
        }
    }

    public static void x(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, com.google.android.material.internal.k.b
    public final void a() {
        s();
        invalidateSelf();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7231. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(@androidx.annotation.NonNull android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.j1;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.S;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.T;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        return this.y;
    }

    public float getChipCornerRadius() {
        return this.v1 ? getTopLeftCornerResolvedSize() : this.A;
    }

    public float getChipEndPadding() {
        return this.T0;
    }

    @Nullable
    public Drawable getChipIcon() {
        f fVar = this.G;
        if (fVar != null) {
            return fVar instanceof f ? fVar.a() : fVar;
        }
        return null;
    }

    public float getChipIconSize() {
        return this.I;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        return this.H;
    }

    public float getChipMinHeight() {
        return this.z;
    }

    public float getChipStartPadding() {
        return this.X;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        return this.B;
    }

    public float getChipStrokeWidth() {
        return this.C;
    }

    @Nullable
    public Drawable getCloseIcon() {
        f fVar = this.L;
        if (fVar != null) {
            return fVar instanceof f ? fVar.a() : fVar;
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        return this.P;
    }

    public float getCloseIconEndPadding() {
        return this.S0;
    }

    public float getCloseIconSize() {
        return this.O;
    }

    public float getCloseIconStartPadding() {
        return this.R0;
    }

    @NonNull
    public int[] getCloseIconState() {
        return this.o1;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        return this.N;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.k1;
    }

    public TextUtils.TruncateAt getEllipsize() {
        return this.s1;
    }

    @Nullable
    public h getHideMotionSpec() {
        return this.W;
    }

    public float getIconEndPadding() {
        return this.Z;
    }

    public float getIconStartPadding() {
        return this.Y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(o() + this.a1.a(getText().toString()) + n() + this.X + this.c0 + this.C0 + this.T0), this.u1);
    }

    @Px
    public int getMaxWidth() {
        return this.u1;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(@NonNull Outline outline) {
        Outline outline2;
        if (this.v1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    @Nullable
    public ColorStateList getRippleColor() {
        return this.D;
    }

    @Nullable
    public h getShowMotionSpec() {
        return this.V;
    }

    @Nullable
    public CharSequence getText() {
        return this.E;
    }

    @Nullable
    public lj1.d getTextAppearance() {
        return this.a1.f;
    }

    public float getTextEndPadding() {
        return this.C0;
    }

    public float getTextStartPadding() {
        return this.c0;
    }

    public boolean getUseCompatRipple() {
        return this.p1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (q(this.x) || q(this.y) || q(this.B)) {
            return true;
        }
        if (this.p1 && q(this.q1)) {
            return true;
        }
        lj1.d dVar = this.a1.f;
        if (dVar == null || (colorStateList = dVar.a) == null || !colorStateList.isStateful()) {
            return (this.R && this.S != null && this.Q) || r(this.G) || r(this.S) || q(this.m1);
        }
        return true;
    }

    public final void l(@Nullable Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        p1.a.c(drawable, p1.a.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.L) {
            if (drawable.isStateful()) {
                drawable.setState(getCloseIconState());
            }
            p1.a.b.h(drawable, this.N);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.G;
        if (drawable == drawable2 && this.J) {
            p1.a.b.h(drawable2, this.H);
        }
    }

    public final void m(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (v() || u()) {
            float f = this.X + this.Y;
            float currentChipIconWidth = getCurrentChipIconWidth();
            if (p1.a.b(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + currentChipIconWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - currentChipIconWidth;
            }
            float currentChipIconHeight = getCurrentChipIconHeight();
            float fExactCenterY = rect.exactCenterY() - (currentChipIconHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + currentChipIconHeight;
        }
    }

    public final float n() {
        return (v() || u()) ? this.Y + getCurrentChipIconWidth() + this.Z : BitmapDescriptorFactory.HUE_RED;
    }

    public final float o() {
        return w() ? this.R0 + this.O + this.S0 : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (v()) {
            zOnLayoutDirectionChanged |= p1.a.c(this.G, i);
        }
        if (u()) {
            zOnLayoutDirectionChanged |= p1.a.c(this.S, i);
        }
        if (w()) {
            zOnLayoutDirectionChanged |= p1.a.c(this.L, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (v()) {
            zOnLevelChange |= this.G.setLevel(i);
        }
        if (u()) {
            zOnLevelChange |= this.S.setLevel(i);
        }
        if (w()) {
            zOnLevelChange |= this.L.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public final boolean onStateChange(@NonNull int[] iArr) {
        if (this.v1) {
            super.onStateChange(iArr);
        }
        return t(iArr, getCloseIconState());
    }

    public final void s() {
        InterfaceC0028a interfaceC0028a = this.r1.get();
        if (interfaceC0028a != null) {
            interfaceC0028a.onChipDrawableSizeChange();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.j1 != i) {
            this.j1 = i;
            invalidateSelf();
        }
    }

    public void setCheckable(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            float fN = n();
            if (!z && this.h1) {
                this.h1 = false;
            }
            float fN2 = n();
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    public void setCheckableResource(@BoolRes int i) {
        setCheckable(this.U0.getResources().getBoolean(i));
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        if (this.S != drawable) {
            float fN = n();
            this.S = drawable;
            float fN2 = n();
            x(this.S);
            l(this.S);
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(this.U0.getResources().getBoolean(i));
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        setCheckedIcon(AppCompatResources.getDrawable(this.U0, i));
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (this.R && (drawable = this.S) != null && this.Q) {
                p1.a.b.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i) {
        setCheckedIconTint(AppCompatResources.getColorStateList(this.U0, i));
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        setCheckedIconVisible(this.U0.getResources().getBoolean(i));
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            onStateChange(getState());
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        setChipBackgroundColor(AppCompatResources.getColorStateList(this.U0, i));
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        if (this.A != f) {
            this.A = f;
            setShapeAppearanceModel(getShapeAppearanceModel().g(f));
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i) {
        setChipCornerRadius(this.U0.getResources().getDimension(i));
    }

    public void setChipEndPadding(float f) {
        if (this.T0 != f) {
            this.T0 = f;
            invalidateSelf();
            s();
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        setChipEndPadding(this.U0.getResources().getDimension(i));
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        Drawable chipIcon = getChipIcon();
        if (chipIcon != drawable) {
            float fN = n();
            this.G = drawable != null ? p1.a.d(drawable).mutate() : null;
            float fN2 = n();
            x(chipIcon);
            if (v()) {
                l(this.G);
            }
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@DrawableRes int i) {
        setChipIcon(AppCompatResources.getDrawable(this.U0, i));
    }

    public void setChipIconSize(float f) {
        if (this.I != f) {
            float fN = n();
            this.I = f;
            float fN2 = n();
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        setChipIconSize(this.U0.getResources().getDimension(i));
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        this.J = true;
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (v()) {
                p1.a.b.h(this.G, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipIconTintResource(@ColorRes int i) {
        setChipIconTint(AppCompatResources.getColorStateList(this.U0, i));
    }

    public void setChipIconVisible(@BoolRes int i) {
        setChipIconVisible(this.U0.getResources().getBoolean(i));
    }

    public void setChipMinHeight(float f) {
        if (this.z != f) {
            this.z = f;
            invalidateSelf();
            s();
        }
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        setChipMinHeight(this.U0.getResources().getDimension(i));
    }

    public void setChipStartPadding(float f) {
        if (this.X != f) {
            this.X = f;
            invalidateSelf();
            s();
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        setChipStartPadding(this.U0.getResources().getDimension(i));
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.v1) {
                setStrokeColor(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        setChipStrokeColor(AppCompatResources.getColorStateList(this.U0, i));
    }

    public void setChipStrokeWidth(float f) {
        if (this.C != f) {
            this.C = f;
            this.V0.setStrokeWidth(f);
            if (this.v1) {
                super.setStrokeWidth(f);
            }
            invalidateSelf();
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        setChipStrokeWidth(this.U0.getResources().getDimension(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        Drawable closeIcon = getCloseIcon();
        if (closeIcon != drawable) {
            float fO = o();
            this.L = drawable != null ? p1.a.d(drawable).mutate() : null;
            this.M = new RippleDrawable(mj1.a.b(getRippleColor()), this.L, x1);
            float fO2 = o();
            x(closeIcon);
            if (w()) {
                l(this.L);
            }
            invalidateSelf();
            if (fO != fO2) {
                s();
            }
        }
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        if (this.P != charSequence) {
            u1.a aVarC = u1.a.c();
            aVarC.getClass();
            j.e eVar = j.a;
            this.P = aVarC.d(charSequence);
            invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        if (this.S0 != f) {
            this.S0 = f;
            invalidateSelf();
            if (w()) {
                s();
            }
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        setCloseIconEndPadding(this.U0.getResources().getDimension(i));
    }

    public void setCloseIconResource(@DrawableRes int i) {
        setCloseIcon(AppCompatResources.getDrawable(this.U0, i));
    }

    public void setCloseIconSize(float f) {
        if (this.O != f) {
            this.O = f;
            invalidateSelf();
            if (w()) {
                s();
            }
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        setCloseIconSize(this.U0.getResources().getDimension(i));
    }

    public void setCloseIconStartPadding(float f) {
        if (this.R0 != f) {
            this.R0 = f;
            invalidateSelf();
            if (w()) {
                s();
            }
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        setCloseIconStartPadding(this.U0.getResources().getDimension(i));
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (w()) {
                p1.a.b.h(this.L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        setCloseIconTint(AppCompatResources.getColorStateList(this.U0, i));
    }

    public void setCloseIconVisible(@BoolRes int i) {
        setCloseIconVisible(this.U0.getResources().getBoolean(i));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.k1 != colorFilter) {
            this.k1 = colorFilter;
            invalidateSelf();
        }
    }

    public void setDelegate(@Nullable InterfaceC0028a interfaceC0028a) {
        this.r1 = new WeakReference<>(interfaceC0028a);
    }

    public void setEllipsize(@Nullable TextUtils.TruncateAt truncateAt) {
        this.s1 = truncateAt;
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        this.W = hVar;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(h.b(i, this.U0));
    }

    public void setIconEndPadding(float f) {
        if (this.Z != f) {
            float fN = n();
            this.Z = f;
            float fN2 = n();
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        setIconEndPadding(this.U0.getResources().getDimension(i));
    }

    public void setIconStartPadding(float f) {
        if (this.Y != f) {
            float fN = n();
            this.Y = f;
            float fN2 = n();
            invalidateSelf();
            if (fN != fN2) {
                s();
            }
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        setIconStartPadding(this.U0.getResources().getDimension(i));
    }

    public void setMaxWidth(@Px int i) {
        this.u1 = i;
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.q1 = this.p1 ? mj1.a.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        setRippleColor(AppCompatResources.getColorStateList(this.U0, i));
    }

    public void setShouldDrawText(boolean z) {
        this.t1 = z;
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        this.V = hVar;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(h.b(i, this.U0));
    }

    public void setText(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.E, charSequence)) {
            return;
        }
        this.E = charSequence;
        this.a1.d = true;
        invalidateSelf();
        s();
    }

    public void setTextAppearance(@Nullable lj1.d dVar) {
        this.a1.b(dVar, this.U0);
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(new lj1.d(this.U0, i));
    }

    public void setTextEndPadding(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            invalidateSelf();
            s();
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        setTextEndPadding(this.U0.getResources().getDimension(i));
    }

    public void setTextResource(@StringRes int i) {
        setText(this.U0.getResources().getString(i));
    }

    public void setTextSize(@Dimension float f) {
        lj1.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.k = f;
            this.a1.a.setTextSize(f);
            a();
        }
    }

    public void setTextStartPadding(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            s();
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        setTextStartPadding(this.U0.getResources().getDimension(i));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.m1 != colorStateList) {
            this.m1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.n1 != mode) {
            this.n1 = mode;
            ColorStateList colorStateList = this.m1;
            this.l1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    public void setUseCompatRipple(boolean z) {
        if (this.p1 != z) {
            this.p1 = z;
            this.q1 = z ? mj1.a.b(this.D) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (v()) {
            visible |= this.G.setVisible(z, z2);
        }
        if (u()) {
            visible |= this.S.setVisible(z, z2);
        }
        if (w()) {
            visible |= this.L.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final boolean t(@NonNull int[] iArr, @NonNull int[] iArr2) {
        int colorForState;
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.x;
        int iD = d(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.b1) : 0);
        boolean state = true;
        if (this.b1 != iD) {
            this.b1 = iD;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.y;
        int iD2 = d(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.c1) : 0);
        if (this.c1 != iD2) {
            this.c1 = iD2;
            zOnStateChange = true;
        }
        int iC = o1.a.c(iD2, iD);
        if ((this.d1 != iC) | (getFillColor() == null)) {
            this.d1 = iC;
            setFillColor(ColorStateList.valueOf(iC));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.e1) : 0;
        if (this.e1 != colorForState2) {
            this.e1 = colorForState2;
            zOnStateChange = true;
        }
        if (this.q1 != null) {
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            for (int i : iArr) {
                if (i == 16842910) {
                    z4 = true;
                } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                    z5 = true;
                }
            }
            if (z4 && z5) {
                z3 = true;
            }
            if (z3) {
                colorForState = this.q1.getColorForState(iArr, this.f1);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.f1 != colorForState) {
            this.f1 = colorForState;
            if (this.p1) {
                zOnStateChange = true;
            }
        }
        lj1.d dVar = this.a1.f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.a) == null) ? 0 : colorStateList.getColorForState(iArr, this.g1);
        if (this.g1 != colorForState3) {
            this.g1 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
            break;
        }
        int length = state2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (state2[i2] == 16842912) {
                    if (this.Q) {
                        z = true;
                        break;
                    }
                } else {
                    i2++;
                }
            }
            z = false;
            break;
        }
        if (this.h1 == z || this.S == null) {
            z2 = false;
        } else {
            float fN = n();
            this.h1 = z;
            if (fN != n()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                zOnStateChange = true;
                z2 = false;
            }
        }
        ColorStateList colorStateList5 = this.m1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.i1) : 0;
        if (this.i1 != colorForState4) {
            this.i1 = colorForState4;
            ColorStateList colorStateList6 = this.m1;
            PorterDuff.Mode mode = this.n1;
            this.l1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (r(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (r(this.S)) {
            state |= this.S.setState(iArr);
        }
        if (r(this.L)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.L.setState(iArr3);
        }
        if (r(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            s();
        }
        return state;
    }

    public final boolean u() {
        return this.R && this.S != null && this.h1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final boolean v() {
        return this.F && this.G != null;
    }

    public final boolean w() {
        return this.K && this.L != null;
    }

    public void setCheckedIconVisible(boolean z) {
        if (this.R != z) {
            boolean zU = u();
            this.R = z;
            boolean zU2 = u();
            if (zU != zU2) {
                if (zU2) {
                    l(this.S);
                } else {
                    x(this.S);
                }
                invalidateSelf();
                s();
            }
        }
    }

    public void setChipIconVisible(boolean z) {
        if (this.F != z) {
            boolean zV = v();
            this.F = z;
            boolean zV2 = v();
            if (zV != zV2) {
                if (zV2) {
                    l(this.G);
                } else {
                    x(this.G);
                }
                invalidateSelf();
                s();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        if (this.K != z) {
            boolean zW = w();
            this.K = z;
            boolean zW2 = w();
            if (zW != zW2) {
                if (zW2) {
                    l(this.L);
                } else {
                    x(this.L);
                }
                invalidateSelf();
                s();
            }
        }
    }
}
