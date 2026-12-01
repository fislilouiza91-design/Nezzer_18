package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.internal.n;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements jj1.a, p, CoordinatorLayout.b {
    public static final int NO_CUSTOM_SIZE = 0;
    public static final int SIZE_AUTO = -1;
    public static final int SIZE_MINI = 1;
    public static final int SIZE_NORMAL = 0;

    @Nullable
    public ColorStateList b;

    @Nullable
    public PorterDuff.Mode c;
    boolean compatPadding;

    @Nullable
    public ColorStateList d;

    @Nullable
    public PorterDuff.Mode e;

    @Nullable
    public ColorStateList f;
    public int g;
    public int h;
    public int i;
    public final int j;
    public final Rect k;

    @NonNull
    public final AppCompatImageHelper l;

    @NonNull
    public final jj1.b m;
    public k n;
    final Rect shadowPadding;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Size {
    }

    public class b {
        public b() {
        }
    }

    public class c<T extends FloatingActionButton> implements h.e {

        @NonNull
        public final aj1.k<T> a;

        public c(aj1.k<T> kVar) {
            this.a = kVar;
        }

        @Override // com.google.android.material.floatingactionbutton.h.e
        public final void a() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.a;
            bVar.getClass();
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            float translationX = floatingActionButton.getTranslationX();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.getTopEdgeTreatment().e != translationX) {
                bottomAppBar.getTopEdgeTreatment().e = translationX;
                bottomAppBar.b.invalidateSelf();
            }
            float f = -floatingActionButton.getTranslationY();
            float scaleY = BitmapDescriptorFactory.HUE_RED;
            float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, f);
            if (bottomAppBar.getTopEdgeTreatment().d != fMax) {
                bottomAppBar.getTopEdgeTreatment().c(fMax);
                bottomAppBar.b.invalidateSelf();
            }
            MaterialShapeDrawable materialShapeDrawable = bottomAppBar.b;
            if (floatingActionButton.getVisibility() == 0) {
                scaleY = floatingActionButton.getScaleY();
            }
            materialShapeDrawable.setInterpolation(scaleY);
        }

        @Override // com.google.android.material.floatingactionbutton.h.e
        public final void b() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.a;
            bVar.getClass();
            MaterialShapeDrawable materialShapeDrawable = BottomAppBar.this.b;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            materialShapeDrawable.setInterpolation(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : BitmapDescriptorFactory.HUE_RED);
        }

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof c) && ((c) obj).a.equals(this.a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    private h getImpl() {
        if (this.n == null) {
            this.n = new k(this, new b());
        }
        return this.n;
    }

    public final int a(int i) {
        int i2 = this.h;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return i != 1 ? resources.getDimensionPixelSize(2131165551) : resources.getDimensionPixelSize(2131165550);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? a(1) : a(0);
    }

    public void addOnHideAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        h impl = getImpl();
        if (impl.v == null) {
            impl.v = new ArrayList<>();
        }
        impl.v.add(animatorListener);
    }

    public void addOnShowAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        h impl = getImpl();
        if (impl.u == null) {
            impl.u = new ArrayList<>();
        }
        impl.u.add(animatorListener);
    }

    public void addTransformationCallback(@NonNull aj1.k<? extends FloatingActionButton> kVar) {
        h impl = getImpl();
        c cVar = new c(kVar);
        if (impl.w == null) {
            impl.w = new ArrayList<>();
        }
        impl.w.add(cVar);
    }

    public final void b(@NonNull Rect rect) {
        int i = rect.left;
        Rect rect2 = this.shadowPadding;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void c() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.d;
        if (colorStateList == null) {
            p1.a.a(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(colorForState, mode));
    }

    public void clearCustomSize() {
        setCustomSize(0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().i(getDrawableState());
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.b;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.c;
    }

    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().d();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().j;
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().e;
    }

    @Deprecated
    public boolean getContentRect(@NonNull Rect rect) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (!ViewCompat.g.c(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        b(rect);
        return true;
    }

    @Px
    public int getCustomSize() {
        return this.h;
    }

    public int getExpandedComponentIdHint() {
        return this.m.c;
    }

    @Nullable
    public aj1.h getHideMotionSpec() {
        return getImpl().p;
    }

    public void getMeasuredContentRect(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        b(rect);
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f;
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        com.google.android.material.shape.a aVar = getImpl().a;
        aVar.getClass();
        return aVar;
    }

    @Nullable
    public aj1.h getShowMotionSpec() {
        return getImpl().o;
    }

    public int getSize() {
        return this.g;
    }

    public int getSizeDimension() {
        return a(this.g);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.d;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.e;
    }

    public boolean getUseCompatPadding() {
        return this.compatPadding;
    }

    public void hide() {
        hide(null);
    }

    @Override // jj1.a
    public boolean isExpanded() {
        return this.m.b;
    }

    public boolean isOrWillBeHidden() {
        h impl = getImpl();
        if (impl.x.getVisibility() == 0) {
            if (impl.t != 1) {
                return false;
            }
        } else if (impl.t == 2) {
            return false;
        }
        return true;
    }

    public boolean isOrWillBeShown() {
        h impl = getImpl();
        if (impl.x.getVisibility() != 0) {
            if (impl.t != 2) {
                return false;
            }
        } else if (impl.t == 1) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().g();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h impl = getImpl();
        MaterialShapeDrawable materialShapeDrawable = impl.b;
        FloatingActionButton floatingActionButton = impl.x;
        if (materialShapeDrawable != null) {
            oj1.j.c(floatingActionButton, materialShapeDrawable);
        }
        if (impl instanceof k) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.D == null) {
            impl.D = new j(impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.D);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.x.getViewTreeObserver();
        j jVar = impl.D;
        if (jVar != null) {
            viewTreeObserver.removeOnPreDrawListener(jVar);
            impl.D = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.i = (sizeDimension - this.j) / 2;
        getImpl().p();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(sizeDimension, size);
        } else if (mode == 0) {
            size = sizeDimension;
        } else if (mode != 1073741824) {
            throw new IllegalArgumentException();
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            sizeDimension = Math.min(sizeDimension, size2);
        } else if (mode2 != 0) {
            if (mode2 != 1073741824) {
                throw new IllegalArgumentException();
            }
            sizeDimension = size2;
        }
        int iMin = Math.min(size, sizeDimension);
        Rect rect = this.shadowPadding;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        Object obj = extendableSavedState.extendableStates.get("expandableWidgetHelper");
        obj.getClass();
        Bundle bundle = (Bundle) obj;
        jj1.b bVar = this.m;
        bVar.getClass();
        bVar.b = bundle.getBoolean("expanded", false);
        bVar.c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.b) {
            View view = bVar.a;
            CoordinatorLayout parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                parent.dispatchDependentViewsChanged(view);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.stateful.ExtendableSavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ?? extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        androidx.collection.h<String, Bundle> hVar = extendableSavedState.extendableStates;
        jj1.b bVar = this.m;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.b);
        bundle.putInt("expandedComponentIdHint", bVar.c);
        hVar.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = this.k;
            if (getContentRect(rect) && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnHideAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = getImpl().v;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void removeOnShowAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = getImpl().u;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void removeTransformationCallback(@NonNull aj1.k<? extends FloatingActionButton> kVar) {
        h impl = getImpl();
        c cVar = new c(kVar);
        ArrayList<h.e> arrayList = impl.w;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(cVar);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.b != colorStateList) {
            this.b = colorStateList;
            h impl = getImpl();
            MaterialShapeDrawable materialShapeDrawable = impl.b;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.setTintList(colorStateList);
            }
            com.google.android.material.floatingactionbutton.c cVar = impl.d;
            if (cVar != null) {
                if (colorStateList != null) {
                    cVar.m = colorStateList.getColorForState(cVar.getState(), cVar.m);
                }
                cVar.p = colorStateList;
                cVar.n = true;
                cVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.c != mode) {
            this.c = mode;
            MaterialShapeDrawable materialShapeDrawable = getImpl().b;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        h impl = getImpl();
        if (impl.h != f) {
            impl.h = f;
            impl.j(f, impl.i, impl.j);
        }
    }

    public void setCompatElevationResource(@DimenRes int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        h impl = getImpl();
        if (impl.i != f) {
            impl.i = f;
            impl.j(impl.h, f, impl.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        h impl = getImpl();
        if (impl.j != f) {
            impl.j = f;
            impl.j(impl.h, impl.i, f);
        }
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(@Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i != this.h) {
            this.h = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f) {
        super.setElevation(f);
        MaterialShapeDrawable materialShapeDrawable = getImpl().b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setElevation(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().f) {
            getImpl().f = z;
            requestLayout();
        }
    }

    public boolean setExpanded(boolean z) {
        jj1.b bVar = this.m;
        if (bVar.b == z) {
            return false;
        }
        bVar.b = z;
        View view = bVar.a;
        CoordinatorLayout parent = view.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return true;
        }
        parent.dispatchDependentViewsChanged(view);
        return true;
    }

    public void setExpandedComponentIdHint(@IdRes int i) {
        this.m.c = i;
    }

    public void setHideMotionSpec(@Nullable aj1.h hVar) {
        getImpl().p = hVar;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(aj1.h.b(i, getContext()));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            h impl = getImpl();
            float f = impl.r;
            impl.r = f;
            Matrix matrix = impl.C;
            impl.a(f, matrix);
            impl.x.setImageMatrix(matrix);
            if (this.d != null) {
                c();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        this.l.setImageResource(i);
        c();
    }

    public void setRippleColor(@ColorInt int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        ArrayList<h.e> arrayList = getImpl().w;
        if (arrayList != null) {
            Iterator<h.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        ArrayList<h.e> arrayList = getImpl().w;
        if (arrayList != null) {
            Iterator<h.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z) {
        h impl = getImpl();
        impl.g = z;
        impl.p();
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        getImpl().m(aVar);
    }

    public void setShowMotionSpec(@Nullable aj1.h hVar) {
        getImpl().o = hVar;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(aj1.h.b(i, getContext()));
    }

    public void setSize(int i) {
        this.h = 0;
        if (i != this.g) {
            this.g = i;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            c();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            c();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().k();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.compatPadding != z) {
            this.compatPadding = z;
            getImpl().h();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return getImpl().f;
    }

    public void show() {
        show(null);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public Rect a;
        public final boolean b;

        public BaseBehavior() {
            this.b = true;
        }

        public final boolean a(@NonNull View view, @NonNull Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.shadowPadding;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public final void c(@NonNull CoordinatorLayout.d dVar) {
            if (dVar.h == 0) {
                dVar.h = 80;
            }
        }

        public final boolean d(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                y(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                CoordinatorLayout.d layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.d ? layoutParams.a instanceof BottomSheetBehavior : false) {
                    z(view2, floatingActionButton);
                }
            }
            return false;
        }

        public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List dependencies = coordinatorLayout.getDependencies(floatingActionButton);
            int size = dependencies.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = (View) dependencies.get(i3);
                if (!(view2 instanceof AppBarLayout)) {
                    CoordinatorLayout.d layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.d ? layoutParams.a instanceof BottomSheetBehavior : false) && z(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (y(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(floatingActionButton, i);
            Rect rect = floatingActionButton.shadowPadding;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.d layoutParams2 = floatingActionButton.getLayoutParams();
            int i4 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) {
                i2 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) {
                i2 = -rect.top;
            }
            if (i2 != 0) {
                ViewCompat.j(i2, floatingActionButton);
            }
            if (i4 == 0) {
                return true;
            }
            ViewCompat.i(i4, floatingActionButton);
            return true;
        }

        public final boolean y(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!(this.b && floatingActionButton.getLayoutParams().f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            com.google.android.material.internal.b.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.hide(null, false);
            } else {
                floatingActionButton.show(null, false);
            }
            return true;
        }

        public final boolean z(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!(this.b && floatingActionButton.getLayoutParams().f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.hide(null, false);
            } else {
                floatingActionButton.show(null, false);
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f1);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969403);
    }

    public void hide(@Nullable a aVar) {
        hide(aVar, true);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f != colorStateList) {
            this.f = colorStateList;
            getImpl().l(this.f);
        }
    }

    public void show(@Nullable a aVar) {
        show(aVar, true);
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952861), attributeSet, i);
        this.shadowPadding = new Rect();
        this.k = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = n.d(context2, attributeSet, com.aliexpress.app.d.e1, i, 2131952861, new int[0]);
        this.b = lj1.c.a(context2, typedArrayD, 1);
        this.c = s.e(typedArrayD.getInt(2, -1), null);
        this.f = lj1.c.a(context2, typedArrayD, 32);
        this.g = typedArrayD.getInt(7, -1);
        this.h = typedArrayD.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, BitmapDescriptorFactory.HUE_RED);
        float dimension2 = typedArrayD.getDimension(29, BitmapDescriptorFactory.HUE_RED);
        float dimension3 = typedArrayD.getDimension(31, BitmapDescriptorFactory.HUE_RED);
        this.compatPadding = typedArrayD.getBoolean(36, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(2131166156);
        int dimensionPixelSize3 = typedArrayD.getDimensionPixelSize(30, 0);
        this.j = dimensionPixelSize3;
        aj1.h hVarA = aj1.h.a(context2, typedArrayD, 35);
        aj1.h hVarA2 = aj1.h.a(context2, typedArrayD, 28);
        com.google.android.material.shape.a aVarA = com.google.android.material.shape.a.c(context2, attributeSet, i, 2131952861, com.google.android.material.shape.a.m).a();
        boolean z = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        AppCompatImageHelper appCompatImageHelper = new AppCompatImageHelper(this);
        this.l = appCompatImageHelper;
        appCompatImageHelper.loadFromAttributes(attributeSet, i);
        this.m = new jj1.b(this);
        getImpl().m(aVarA);
        getImpl().f(this.b, this.c, this.f, dimensionPixelSize);
        getImpl().k = dimensionPixelSize2;
        h impl = getImpl();
        if (impl.h != dimension) {
            impl.h = dimension;
            impl.j(dimension, impl.i, impl.j);
        }
        h impl2 = getImpl();
        if (impl2.i != dimension2) {
            impl2.i = dimension2;
            impl2.j(impl2.h, dimension2, impl2.j);
        }
        h impl3 = getImpl();
        if (impl3.j != dimension3) {
            impl3.j = dimension3;
            impl3.j(impl3.h, impl3.i, dimension3);
        }
        h impl4 = getImpl();
        if (impl4.s != dimensionPixelSize3) {
            impl4.s = dimensionPixelSize3;
            float f = impl4.r;
            impl4.r = f;
            Matrix matrix = impl4.C;
            impl4.a(f, matrix);
            impl4.x.setImageMatrix(matrix);
        }
        getImpl().o = hVarA;
        getImpl().p = hVarA2;
        getImpl().f = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void hide(@Nullable a aVar, boolean z) {
        h impl = getImpl();
        e eVar = aVar == null ? null : new e(this, aVar);
        if (impl.x.getVisibility() == 0) {
            if (impl.t == 1) {
                return;
            }
        } else if (impl.t != 2) {
            return;
        }
        Animator animator = impl.n;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        FloatingActionButton floatingActionButton = impl.x;
        if (ViewCompat.g.c(floatingActionButton) && !floatingActionButton.isInEditMode()) {
            aj1.h hVar = impl.p;
            if (hVar == null) {
                if (impl.m == null) {
                    impl.m = aj1.h.b(2130837507, floatingActionButton.getContext());
                }
                hVar = impl.m;
                hVar.getClass();
            }
            AnimatorSet animatorSetB = impl.b(hVar, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            animatorSetB.addListener(new f(impl, z, eVar));
            ArrayList<Animator.AnimatorListener> arrayList = impl.v;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSetB.addListener(it.next());
                }
            }
            animatorSetB.start();
            return;
        }
        floatingActionButton.internalSetVisibility(z ? 8 : 4, z);
        if (eVar != null) {
            eVar.a.a(eVar.b);
        }
    }

    public void show(@Nullable a aVar, boolean z) {
        h impl = getImpl();
        e eVar = aVar == null ? null : new e(this, aVar);
        if (impl.x.getVisibility() != 0) {
            if (impl.t == 2) {
                return;
            }
        } else if (impl.t != 1) {
            return;
        }
        Animator animator = impl.n;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        FloatingActionButton floatingActionButton = impl.x;
        boolean z2 = ViewCompat.g.c(floatingActionButton) && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.C;
        if (z2) {
            if (floatingActionButton.getVisibility() != 0) {
                floatingActionButton.setAlpha(BitmapDescriptorFactory.HUE_RED);
                floatingActionButton.setScaleY(BitmapDescriptorFactory.HUE_RED);
                floatingActionButton.setScaleX(BitmapDescriptorFactory.HUE_RED);
                impl.r = BitmapDescriptorFactory.HUE_RED;
                impl.a(BitmapDescriptorFactory.HUE_RED, matrix);
                floatingActionButton.setImageMatrix(matrix);
            }
            aj1.h hVar = impl.o;
            if (hVar == null) {
                if (impl.l == null) {
                    impl.l = aj1.h.b(2130837508, floatingActionButton.getContext());
                }
                hVar = impl.l;
                hVar.getClass();
            }
            AnimatorSet animatorSetB = impl.b(hVar, 1.0f, 1.0f, 1.0f);
            animatorSetB.addListener(new g(impl, z, eVar));
            ArrayList<Animator.AnimatorListener> arrayList = impl.u;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSetB.addListener(it.next());
                }
            }
            animatorSetB.start();
            return;
        }
        floatingActionButton.internalSetVisibility(0, z);
        floatingActionButton.setAlpha(1.0f);
        floatingActionButton.setScaleY(1.0f);
        floatingActionButton.setScaleX(1.0f);
        impl.r = 1.0f;
        impl.a(1.0f, matrix);
        floatingActionButton.setImageMatrix(matrix);
        if (eVar != null) {
            eVar.a.b();
        }
    }

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b() {
        }
    }
}
