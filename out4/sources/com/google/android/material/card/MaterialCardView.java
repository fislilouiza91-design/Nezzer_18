package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import cj1.c;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;
import oj1.j;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MaterialCardView extends CardView implements Checkable, p {
    public static final int[] j = {R.attr.state_checkable};
    public static final int[] k = {R.attr.state_checked};
    public static final int[] l = {2130970313};

    @NonNull
    public final c f;
    public final boolean g;
    public boolean h;
    public boolean i;

    public interface a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f.c.getBounds());
        return rectF;
    }

    public final void a() {
        c cVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (cVar = this.f).n) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i = bounds.bottom;
        cVar.n.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        cVar.n.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f.c.getFillColor();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f.d.getFillColor();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f.i;
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f.e;
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f.f;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f.k;
    }

    public int getContentPaddingBottom() {
        return this.f.b.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f.b.left;
    }

    public int getContentPaddingRight() {
        return this.f.b.right;
    }

    public int getContentPaddingTop() {
        return this.f.b.top;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f.c.getInterpolation();
    }

    public float getRadius() {
        return this.f.c.getTopLeftCornerResolvedSize();
    }

    public ColorStateList getRippleColor() {
        return this.f.j;
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        return this.f.l;
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f.m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f.m;
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f.g;
    }

    public boolean isCheckable() {
        c cVar = this.f;
        return cVar != null && cVar.r;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.h;
    }

    public boolean isDragged() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.FrameLayout*/.onAttachedToWindow();
        j.c(this, this.f.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.widget.FrameLayout*/.onCreateDrawableState(i + 3);
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, j);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (isDragged()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super/*android.widget.FrameLayout*/.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.widget.FrameLayout*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        c cVar = this.f;
        if (cVar.o != null) {
            int i5 = cVar.e;
            int i6 = cVar.f;
            int iCeil = (measuredWidth - i5) - i6;
            int iCeil2 = (measuredHeight - i5) - i6;
            CardView cardView = cVar.a;
            if (cardView.getUseCompatPadding()) {
                float maxCardElevation = cardView.getMaxCardElevation() * 1.5f;
                boolean zG = cVar.g();
                float fA = BitmapDescriptorFactory.HUE_RED;
                iCeil2 -= (int) Math.ceil((maxCardElevation + (zG ? cVar.a() : BitmapDescriptorFactory.HUE_RED)) * 2.0f);
                float maxCardElevation2 = cardView.getMaxCardElevation();
                if (cVar.g()) {
                    fA = cVar.a();
                }
                iCeil -= (int) Math.ceil((maxCardElevation2 + fA) * 2.0f);
            }
            int i7 = iCeil2;
            int i8 = cVar.e;
            WeakHashMap weakHashMap = ViewCompat.a;
            if (ViewCompat.e.d(cardView) == 1) {
                i4 = iCeil;
                i3 = i8;
            } else {
                i3 = iCeil;
                i4 = i8;
            }
            cVar.o.setLayerInset(2, i3, cVar.e, i4, i7);
        }
    }

    public void setAncestorContentPadding(int i, int i2, int i3, int i4) {
        super.setContentPadding(i, i2, i3, i4);
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.g) {
            c cVar = this.f;
            if (!cVar.q) {
                cVar.q = true;
            }
            super/*android.widget.FrameLayout*/.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundInternal(Drawable drawable) {
        super/*android.widget.FrameLayout*/.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f.c.setFillColor(colorStateList);
    }

    public void setCardElevation(float f) {
        super.setCardElevation(f);
        c cVar = this.f;
        cVar.c.setElevation(cVar.a.getCardElevation());
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.setFillColor(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f.r = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.h != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f.e(drawable);
    }

    public void setCheckedIconMargin(@Dimension int i) {
        this.f.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconMarginResource(@DimenRes int i) {
        if (i != -1) {
            this.f.e = getResources().getDimensionPixelSize(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconResource(@DrawableRes int i) {
        this.f.e(AppCompatResources.getDrawable(getContext(), i));
    }

    public void setCheckedIconSize(@Dimension int i) {
        this.f.f = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedIconSizeResource(@DimenRes int i) {
        if (i != 0) {
            this.f.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        c cVar = this.f;
        cVar.k = colorStateList;
        Drawable drawable = cVar.i;
        if (drawable != null) {
            p1.a.b.h(drawable, colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClickable(boolean z) {
        super/*android.widget.FrameLayout*/.setClickable(z);
        c cVar = this.f;
        if (cVar != null) {
            Drawable drawable = cVar.h;
            CardView cardView = cVar.a;
            Drawable drawableC = cardView.isClickable() ? cVar.c() : cVar.d;
            cVar.h = drawableC;
            if (drawable != drawableC) {
                if (Build.VERSION.SDK_INT < 23 || !(cardView.getForeground() instanceof InsetDrawable)) {
                    cardView.setForeground(cVar.d(drawableC));
                } else {
                    ((InsetDrawable) cardView.getForeground()).setDrawable(drawableC);
                }
            }
        }
    }

    public void setContentPadding(int i, int i2, int i3, int i4) {
        c cVar = this.f;
        cVar.b.set(i, i2, i3, i4);
        cVar.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDragged(boolean z) {
        if (this.i != z) {
            this.i = z;
            refreshDrawableState();
            a();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f.i();
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
    }

    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        c cVar = this.f;
        cVar.i();
        cVar.h();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        c cVar = this.f;
        cVar.c.setInterpolation(f);
        MaterialShapeDrawable materialShapeDrawable = cVar.d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setInterpolation(f);
        }
        MaterialShapeDrawable materialShapeDrawable2 = cVar.p;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setInterpolation(f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    public void setRadius(float f) {
        super.setRadius(f);
        c cVar = this.f;
        cVar.f(cVar.l.g(f));
        cVar.h.invalidateSelf();
        if (cVar.g()) {
            cVar.h();
        } else if (cVar.a.getPreventCornerOverlap()) {
            MaterialShapeDrawable materialShapeDrawable = cVar.c;
            if (!materialShapeDrawable.a.a.e(materialShapeDrawable.getBoundsAsRectF())) {
                cVar.h();
            }
        }
        if (cVar.g()) {
            cVar.i();
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        c cVar = this.f;
        cVar.j = colorStateList;
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(@ColorRes int i) {
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), i);
        c cVar = this.f;
        cVar.j = colorStateList;
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        setClipToOutline(aVar.e(getBoundsAsRectF()));
        this.f.f(aVar);
    }

    public void setStrokeColor(@ColorInt int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        c cVar = this.f;
        if (cVar.m == colorStateListValueOf) {
            return;
        }
        cVar.m = colorStateListValueOf;
        MaterialShapeDrawable materialShapeDrawable = cVar.d;
        materialShapeDrawable.setStrokeWidth(cVar.g);
        materialShapeDrawable.setStrokeColor(colorStateListValueOf);
    }

    public void setStrokeWidth(@Dimension int i) {
        c cVar = this.f;
        if (i == cVar.g) {
            return;
        }
        cVar.g = i;
        MaterialShapeDrawable materialShapeDrawable = cVar.d;
        ColorStateList colorStateList = cVar.m;
        materialShapeDrawable.setStrokeWidth(i);
        materialShapeDrawable.setStrokeColor(colorStateList);
    }

    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        c cVar = this.f;
        cVar.i();
        cVar.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void toggle() {
        if (isCheckable() && isEnabled()) {
            this.h = !this.h;
            refreshDrawableState();
            a();
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969816);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.widget.FrameLayout, androidx.cardview.widget.CardView, com.google.android.material.card.MaterialCardView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952912), attributeSet, i);
        this.h = false;
        this.i = false;
        this.g = true;
        TypedArray typedArrayD = n.d(getContext(), attributeSet, d.k2, i, 2131952912, new int[0]);
        c cVar = new c(this, attributeSet, i);
        this.f = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        MaterialShapeDrawable materialShapeDrawable = cVar.c;
        materialShapeDrawable.setFillColor(cardBackgroundColor);
        cVar.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.h();
        ?? r1 = cVar.a;
        ColorStateList colorStateListA = lj1.c.a(r1.getContext(), typedArrayD, 10);
        cVar.m = colorStateListA;
        if (colorStateListA == null) {
            cVar.m = ColorStateList.valueOf(-1);
        }
        cVar.g = typedArrayD.getDimensionPixelSize(11, 0);
        boolean z = typedArrayD.getBoolean(0, false);
        cVar.r = z;
        r1.setLongClickable(z);
        cVar.k = lj1.c.a(r1.getContext(), typedArrayD, 5);
        cVar.e(lj1.c.d(r1.getContext(), typedArrayD, 2));
        cVar.f = typedArrayD.getDimensionPixelSize(4, 0);
        cVar.e = typedArrayD.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListA2 = lj1.c.a(r1.getContext(), typedArrayD, 6);
        cVar.j = colorStateListA2;
        if (colorStateListA2 == null) {
            cVar.j = ColorStateList.valueOf(fj1.a.b(2130968946, r1));
        }
        ColorStateList colorStateListA3 = lj1.c.a(r1.getContext(), typedArrayD, 1);
        MaterialShapeDrawable materialShapeDrawable2 = cVar.d;
        materialShapeDrawable2.setFillColor(colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3);
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.j);
        }
        materialShapeDrawable.setElevation(r1.getCardElevation());
        float f = cVar.g;
        ColorStateList colorStateList = cVar.m;
        materialShapeDrawable2.setStrokeWidth(f);
        materialShapeDrawable2.setStrokeColor(colorStateList);
        r1.setBackgroundInternal(cVar.d(materialShapeDrawable));
        Drawable drawableC = r1.isClickable() ? cVar.c() : materialShapeDrawable2;
        cVar.h = drawableC;
        r1.setForeground(cVar.d(drawableC));
        typedArrayD.recycle();
    }

    public void setCardBackgroundColor(@ColorInt int i) {
        this.f.c.setFillColor(ColorStateList.valueOf(i));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f;
        if (cVar.m == colorStateList) {
            return;
        }
        cVar.m = colorStateList;
        MaterialShapeDrawable materialShapeDrawable = cVar.d;
        materialShapeDrawable.setStrokeWidth(cVar.g);
        materialShapeDrawable.setStrokeColor(colorStateList);
    }
}
