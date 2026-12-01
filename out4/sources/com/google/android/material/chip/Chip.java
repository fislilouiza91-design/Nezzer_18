package com.google.android.material.chip;

import aj1.h;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.m0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.n;
import com.google.android.material.internal.s;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import lj1.c;
import lj1.d;
import lj1.f;
import oj1.j;
import oj1.p;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.a.InterfaceC0028a, p {
    public static final Rect q = new Rect();
    public static final int[] r = {R.attr.state_selected};
    public static final int[] s = {R.attr.state_checkable};

    @Nullable
    public com.google.android.material.chip.a a;

    @Nullable
    public InsetDrawable b;

    @Nullable
    public RippleDrawable c;

    @Nullable
    public View.OnClickListener d;

    @Nullable
    public CompoundButton.OnCheckedChangeListener e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;

    @Dimension(unit = 1)
    public int l;

    @NonNull
    public final b m;
    public final Rect n;
    public final RectF o;
    public final a p;

    public class a extends f {
        public a() {
        }

        @Override // lj1.f
        public final void a(int i) {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.widget.TextView, com.google.android.material.chip.Chip] */
        @Override // lj1.f
        public final void b(@NonNull Typeface typeface, boolean z) {
            ?? r1 = Chip.this;
            r1.setText(r1.a.t1 ? r1.a.getText() : r1.getText());
            r1.requestLayout();
            r1.invalidate();
        }
    }

    public class b extends c2.a {
        /* JADX WARN: Multi-variable type inference failed */
        public b(Chip chip) {
            super(chip);
        }

        public final int f(float f, float f2) {
            Chip chip = Chip.this;
            return (Chip.access$100(chip) && chip.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        public final void g(@NonNull ArrayList arrayList) {
            arrayList.add(0);
            Chip chip = Chip.this;
            if (Chip.access$100(chip) && chip.isCloseIconVisible() && chip.d != null) {
                arrayList.add(1);
            }
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.chip.Chip] */
        public final boolean l(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            ?? r2 = Chip.this;
            if (i == 0) {
                return r2.performClick();
            }
            if (i == 1) {
                return r2.performCloseIconClick();
            }
            return false;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, android.widget.TextView, com.google.android.material.chip.Chip] */
        public final void m(@NonNull w wVar) {
            ?? r0 = Chip.this;
            wVar.i(r0.isCheckable());
            wVar.k(r0.isClickable());
            if (r0.isCheckable() || r0.isClickable()) {
                wVar.j(r0.isCheckable() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                wVar.j("android.view.View");
            }
            CharSequence text = r0.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                wVar.r(text);
            } else {
                wVar.n(text);
            }
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, android.widget.TextView, com.google.android.material.chip.Chip] */
        public final void n(int i, @NonNull w wVar) {
            if (i != 1) {
                wVar.n("");
                wVar.h(Chip.q);
                return;
            }
            ?? r6 = Chip.this;
            CharSequence closeIconContentDescription = r6.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                wVar.n(closeIconContentDescription);
            } else {
                CharSequence text = r6.getText();
                wVar.n(r6.getContext().getString(2131889684, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            wVar.h(r6.getCloseIconTouchBoundsInt());
            wVar.b(w.a.g);
            wVar.o(r6.isEnabled());
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.chip.Chip] */
        public final void o(int i, boolean z) {
            if (i == 1) {
                ?? r2 = Chip.this;
                r2.i = z;
                r2.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public static boolean access$100(Chip chip) {
        com.google.android.material.chip.a aVar = chip.a;
        return (aVar == null || aVar.getCloseIcon() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.o;
        rectF.setEmpty();
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null && aVar.getCloseIcon() != null && this.d != null) {
            com.google.android.material.chip.a aVar2 = this.a;
            Rect bounds = aVar2.getBounds();
            rectF.setEmpty();
            if (aVar2.w()) {
                float f = aVar2.T0 + aVar2.S0 + aVar2.O + aVar2.R0 + aVar2.C0;
                if (p1.a.b(aVar2) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.n;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    @Nullable
    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getTextAppearance();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCloseIconHovered(boolean z) {
        if (this.h != z) {
            this.h = z;
            refreshDrawableState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCloseIconPressed(boolean z) {
        if (this.g != z) {
            this.g = z;
            refreshDrawableState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null || aVar.getCloseIcon() == null || !isCloseIconVisible() || this.d == null) {
            ViewCompat.p(this, (androidx.core.view.a) null);
        } else {
            ViewCompat.p(this, this.m);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.c = new RippleDrawable(mj1.a.b(this.a.getRippleColor()), getBackgroundDrawable(), null);
        this.a.setUseCompatRipple(false);
        RippleDrawable rippleDrawable = this.c;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.q(this, rippleDrawable);
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.a) == null) {
            return;
        }
        int iO = (int) (this.a.o() + this.a.getTextEndPadding() + aVar.getChipEndPadding());
        int iN = (int) (this.a.n() + this.a.getTextStartPadding() + this.a.getChipStartPadding());
        if (this.b != null) {
            Rect rect = new Rect();
            this.b.getPadding(rect);
            iN += rect.left;
            iO += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.e.k(this, iN, paddingTop, iO, paddingBottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0041  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        b bVar = this.m;
        if (action == 10) {
            try {
                Field declaredField = c2.a.class.getDeclaredField("j");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(bVar)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = c2.a.class.getDeclaredMethod("r", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(bVar, Integer.MIN_VALUE);
                } else if (bVar.d(motionEvent) && !super/*android.widget.CheckBox*/.dispatchHoverEvent(motionEvent)) {
                    return false;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } else if (bVar.d(motionEvent)) {
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.m;
        if (!bVar.e(keyEvent) || ((c2.a) bVar).i == Integer.MIN_VALUE) {
            return super/*android.widget.CheckBox*/.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    public void drawableStateChanged() {
        int i;
        int i2;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.a;
        boolean zT = false;
        if (aVar != null && com.google.android.material.chip.a.r(aVar.L)) {
            com.google.android.material.chip.a aVar2 = this.a;
            ?? IsEnabled = isEnabled();
            if (this.i) {
                i = IsEnabled;
                i = IsEnabled + 1;
            }
            i = IsEnabled;
            int i3 = i;
            if (this.h) {
                i3 = i + 1;
            }
            int i4 = i3;
            if (this.g) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (this.i) {
                iArr[i2] = 16842908;
                i2++;
            }
            if (this.h) {
                iArr[i2] = 16843623;
                i2++;
            }
            if (this.g) {
                iArr[i2] = 16842919;
                i2++;
            }
            if (isChecked()) {
                iArr[i2] = 16842913;
            }
            if (!Arrays.equals(aVar2.o1, iArr)) {
                aVar2.o1 = iArr;
                if (aVar2.w()) {
                    zT = aVar2.t(aVar2.getState(), iArr);
                }
            }
        }
        if (zT) {
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean ensureAccessibleTouchTarget(@Dimension int i) {
        this.l = i;
        if (shouldEnsureMinTouchTargetSize()) {
            int iMax = Math.max(0, i - this.a.getIntrinsicHeight());
            int iMax2 = Math.max(0, i - this.a.getIntrinsicWidth());
            if (iMax2 > 0 || iMax > 0) {
                int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
                int i3 = iMax > 0 ? iMax / 2 : 0;
                if (this.b != null) {
                    Rect rect = new Rect();
                    this.b.getPadding(rect);
                    if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                        b();
                        return true;
                    }
                }
                if (getMinHeight() != i) {
                    setMinHeight(i);
                }
                if (getMinWidth() != i) {
                    setMinWidth(i);
                }
                this.b = new InsetDrawable((Drawable) this.a, i2, i3, i2, i3);
                b();
                return true;
            }
            InsetDrawable insetDrawable = this.b;
            if (insetDrawable == null) {
                b();
                return false;
            }
            if (insetDrawable != null) {
                this.b = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                b();
            }
        } else {
            InsetDrawable insetDrawable2 = this.b;
            if (insetDrawable2 == null) {
                b();
                return false;
            }
            if (insetDrawable2 != null) {
                this.b = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                b();
                return false;
            }
        }
        return false;
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.b;
        return insetDrawable == null ? this.a : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getCheckedIcon();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getCheckedIconTint();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getChipBackgroundColor();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? Math.max(BitmapDescriptorFactory.HUE_RED, aVar.getChipCornerRadius()) : BitmapDescriptorFactory.HUE_RED;
    }

    public Drawable getChipDrawable() {
        return this.a;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getChipEndPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    @Nullable
    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getChipIcon();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getChipIconSize() : BitmapDescriptorFactory.HUE_RED;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getChipIconTint();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getChipMinHeight() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getChipStartPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getChipStrokeColor();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getChipStrokeWidth() : BitmapDescriptorFactory.HUE_RED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getCloseIcon();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getCloseIconContentDescription();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getCloseIconEndPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getCloseIconSize() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getCloseIconStartPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getCloseIconTint();
        }
        return null;
    }

    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getEllipsize();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getFocusedRect(@NonNull Rect rect) {
        b bVar = this.m;
        if (((c2.a) bVar).i == 1 || ((c2.a) bVar).h == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super/*android.widget.CheckBox*/.getFocusedRect(rect);
        }
    }

    @Nullable
    public h getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getHideMotionSpec();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getIconEndPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getIconStartPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getRippleColor();
        }
        return null;
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        return this.a.getShapeAppearanceModel();
    }

    @Nullable
    public h getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            return aVar.getShowMotionSpec();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getTextEndPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null ? aVar.getTextStartPadding() : BitmapDescriptorFactory.HUE_RED;
    }

    public boolean isCheckable() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.Q;
    }

    @Deprecated
    public boolean isCheckedIconEnabled() {
        return isCheckedIconVisible();
    }

    public boolean isCheckedIconVisible() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.R;
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.F;
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return isCloseIconVisible();
    }

    public boolean isCloseIconVisible() {
        com.google.android.material.chip.a aVar = this.a;
        return aVar != null && aVar.K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.CheckBox*/.onAttachedToWindow();
        j.c(this, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.chip.a.InterfaceC0028a
    public void onChipDrawableSizeChange() {
        ensureAccessibleTouchTarget(this.l);
        requestLayout();
        invalidateOutline();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.widget.CheckBox*/.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super/*android.widget.CheckBox*/.onFocusChanged(z, i, rect);
        this.m.k(z, i, rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super/*android.widget.CheckBox*/.onHoverEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.widget.CheckBox*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isCheckable() || isClickable()) {
            accessibilityNodeInfo.setClassName(isCheckable() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            accessibilityNodeInfo.setCollectionItemInfo(w.d.a(chipGroup.getRowIndex(this), 1, chipGroup.isSingleLine() ? chipGroup.getIndexOfChip(this) : -1, 1, isChecked()).a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return m0.a(getContext());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super/*android.widget.CheckBox*/.onRtlPropertiesChanged(i);
        if (this.k != i) {
            this.k = i;
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.g) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.g) {
                    performCloseIconClick();
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super/*android.widget.CheckBox*/.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CallSuper
    public boolean performCloseIconClick() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.d;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        this.m.q(1, 1);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super/*android.widget.CheckBox*/.setBackground(drawable);
        }
    }

    public void setBackgroundColor(int i) {
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.c) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundResource(int i) {
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckable(z);
        }
    }

    public void setCheckableResource(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckableResource(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            this.f = z;
            return;
        }
        if (aVar.Q) {
            boolean zIsChecked = isChecked();
            super/*android.widget.CheckBox*/.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.e) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIcon(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIconResource(i);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIconTint(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIconTintResource(i);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIconVisible(i);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipBackgroundColor(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipBackgroundColorResource(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipCornerRadius(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipCornerRadiusResource(i);
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.setDelegate(null);
            }
            this.a = aVar;
            aVar.setShouldDrawText(false);
            this.a.setDelegate(this);
            ensureAccessibleTouchTarget(this.l);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipEndPadding(f);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipEndPaddingResource(i);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIcon(drawable);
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
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconResource(i);
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconSize(f);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconSizeResource(i);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconTint(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconTintResource(i);
        }
    }

    public void setChipIconVisible(@BoolRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconVisible(i);
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipMinHeight(f);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipMinHeightResource(i);
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStartPadding(f);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStartPaddingResource(i);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStrokeColor(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStrokeColorResource(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStrokeWidth(f);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipStrokeWidthResource(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void setChipTextResource(@StringRes int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIcon(drawable);
        }
        a();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconContentDescription(charSequence);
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
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconEndPadding(f);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconEndPaddingResource(i);
        }
    }

    public void setCloseIconResource(@DrawableRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconResource(i);
        }
        a();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconSize(f);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconSizeResource(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconStartPadding(f);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconStartPaddingResource(i);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconTint(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconTintResource(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCloseIconVisible(@BoolRes int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super/*android.widget.CheckBox*/.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super/*android.widget.CheckBox*/.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(21)
    public void setElevation(float f) {
        super/*android.widget.CheckBox*/.setElevation(f);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setElevation(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.a == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super/*android.widget.CheckBox*/.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setEllipsize(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.j = z;
        ensureAccessibleTouchTarget(this.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super/*android.widget.CheckBox*/.setGravity(i);
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setHideMotionSpec(hVar);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setHideMotionSpecResource(i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setIconEndPadding(f);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setIconEndPaddingResource(i);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setIconStartPadding(f);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setIconStartPaddingResource(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLayoutDirection(int i) {
        if (this.a == null) {
            return;
        }
        super/*android.widget.CheckBox*/.setLayoutDirection(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.CheckBox*/.setLines(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.CheckBox*/.setMaxLines(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxWidth(@Px int i) {
        super/*android.widget.CheckBox*/.setMaxWidth(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setMaxWidth(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.CheckBox*/.setMinLines(i);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.e = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        a();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setRippleColor(colorStateList);
        }
        if (this.a.getUseCompatRipple()) {
            return;
        }
        b();
    }

    public void setRippleColorResource(@ColorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setRippleColorResource(i);
            if (this.a.getUseCompatRipple()) {
                return;
            }
            b();
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        this.a.setShapeAppearanceModel(aVar);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setShowMotionSpec(hVar);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setShowMotionSpecResource(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super/*android.widget.CheckBox*/.setSingleLine(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super/*android.widget.CheckBox*/.setText(aVar.t1 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.setText(charSequence);
        }
    }

    public void setTextAppearance(@Nullable d dVar) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextAppearance(dVar);
        }
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextEndPadding(f);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextEndPaddingResource(i);
        }
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextStartPadding(f);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextStartPaddingResource(i);
        }
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return this.j;
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130968905);
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCloseIconVisible(z);
        }
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952914), attributeSet, i);
        this.n = new Rect();
        this.o = new RectF();
        this.p = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        com.google.android.material.chip.a aVarP = com.google.android.material.chip.a.p(context2, attributeSet, i);
        int[] iArr = com.aliexpress.app.d.S;
        TypedArray typedArrayD = n.d(context2, attributeSet, iArr, i, 2131952914, new int[0]);
        this.j = typedArrayD.getBoolean(32, false);
        this.l = (int) Math.ceil(typedArrayD.getDimension(20, (float) Math.ceil(s.b(48, getContext()))));
        typedArrayD.recycle();
        setChipDrawable(aVarP);
        WeakHashMap weakHashMap = ViewCompat.a;
        aVarP.setElevation(ViewCompat.i.i(this));
        n.a(context2, attributeSet, i, 2131952914);
        n.b(context2, attributeSet, iArr, i, 2131952914, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131952914);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(c.a(context2, typedArrayObtainStyledAttributes, 2));
        }
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(37);
        typedArrayObtainStyledAttributes.recycle();
        this.m = new b(this);
        a();
        if (!zHasValue) {
            setOutlineProvider(new dj1.a(this));
        }
        setChecked(this.f);
        setText(aVarP.getText());
        setEllipsize(aVarP.getEllipsize());
        d();
        if (!this.a.t1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        c();
        if (shouldEnsureMinTouchTargetSize()) {
            setMinHeight(this.l);
        }
        this.k = ViewCompat.e.d(this);
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setCheckedIconVisible(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setChipIconVisible(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super/*android.widget.CheckBox*/.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super/*android.widget.CheckBox*/.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(Context context, int i) {
        super/*android.widget.CheckBox*/.setTextAppearance(context, i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextAppearanceResource(i);
        }
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i) {
        super/*android.widget.CheckBox*/.setTextAppearance(i);
        com.google.android.material.chip.a aVar = this.a;
        if (aVar != null) {
            aVar.setTextAppearanceResource(i);
        }
        d();
    }
}
