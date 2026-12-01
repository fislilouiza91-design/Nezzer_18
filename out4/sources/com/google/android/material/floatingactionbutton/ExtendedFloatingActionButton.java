package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.n;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    public boolean A;

    @NonNull
    protected ColorStateList originalTextCsl;
    public int p;

    @NonNull
    public final g q;

    @NonNull
    public final g r;
    public final j s;
    public final h t;
    public final int u;
    public int v;
    public int w;

    @NonNull
    public final ExtendedFloatingActionButtonBehavior x;
    public boolean y;
    public boolean z;
    static final Property<View, Float> WIDTH = new c(Float.class, "width");
    static final Property<View, Float> HEIGHT = new d(Float.class, "height");
    static final Property<View, Float> PADDING_START = new e(Float.class, "paddingStart");
    static final Property<View, Float> PADDING_END = new f(Float.class, "paddingEnd");

    public class a implements k {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final ViewGroup.LayoutParams a() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.w;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getPaddingStart() {
            return ExtendedFloatingActionButton.this.v;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getWidth() {
            ?? r0 = ExtendedFloatingActionButton.this;
            return r0.w + r0.v + (r0.getMeasuredWidth() - (r0.getCollapsedPadding() * 2));
        }
    }

    public class b implements k {
        public b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final ViewGroup.LayoutParams a() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.k
        public final int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    public static class c extends Property<View, Float> {
        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f) {
            View view2 = view;
            view2.getLayoutParams().width = f.intValue();
            view2.requestLayout();
        }
    }

    public static class d extends Property<View, Float> {
        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f) {
            View view2 = view;
            view2.getLayoutParams().height = f.intValue();
            view2.requestLayout();
        }
    }

    public static class e extends Property<View, Float> {
        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            WeakHashMap weakHashMap = ViewCompat.a;
            return Float.valueOf(ViewCompat.e.f(view));
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f) {
            View view2 = view;
            int iIntValue = f.intValue();
            int paddingTop = view2.getPaddingTop();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.e.k(view2, iIntValue, paddingTop, ViewCompat.e.e(view2), view2.getPaddingBottom());
        }
    }

    public static class f extends Property<View, Float> {
        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            WeakHashMap weakHashMap = ViewCompat.a;
            return Float.valueOf(ViewCompat.e.e(view));
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f) {
            View view2 = view;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.e.k(view2, ViewCompat.e.f(view2), view2.getPaddingTop(), f.intValue(), view2.getPaddingBottom());
        }
    }

    public class g extends com.google.android.material.floatingactionbutton.b {
        public final k g;
        public final boolean h;

        public g(com.google.android.material.floatingactionbutton.a aVar, k kVar, boolean z) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.g = kVar;
            this.h = z;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, android.widget.TextView, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void a() {
            this.d.a = null;
            ?? r0 = ExtendedFloatingActionButton.this;
            r0.z = false;
            r0.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = r0.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            k kVar = this.g;
            layoutParams.width = kVar.a().width;
            layoutParams.height = kVar.a().height;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void b() {
            ?? r0 = ExtendedFloatingActionButton.this;
            r0.y = this.h;
            ViewGroup.LayoutParams layoutParams = r0.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            k kVar = this.g;
            layoutParams.width = kVar.a().width;
            layoutParams.height = kVar.a().height;
            int paddingStart = kVar.getPaddingStart();
            int paddingTop = r0.getPaddingTop();
            int paddingEnd = kVar.getPaddingEnd();
            int paddingBottom = r0.getPaddingBottom();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.e.k((View) r0, paddingStart, paddingTop, paddingEnd, paddingBottom);
            r0.requestLayout();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.TextView, com.google.android.material.button.MaterialButton, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final boolean c() {
            ?? r0 = ExtendedFloatingActionButton.this;
            return this.h == r0.y || r0.getIcon() == null || TextUtils.isEmpty(r0.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final int e() {
            return this.h ? 2130837527 : 2130837526;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.l
        @NonNull
        public final AnimatorSet f() {
            aj1.h hVar = this.f;
            if (hVar == null) {
                if (this.e == null) {
                    this.e = aj1.h.b(e(), this.a);
                }
                hVar = this.e;
                hVar.getClass();
            }
            boolean zG = hVar.g("width");
            CoordinatorLayout.b bVar = ExtendedFloatingActionButton.this;
            k kVar = this.g;
            if (zG) {
                PropertyValuesHolder[] propertyValuesHolderArrE = hVar.e("width");
                propertyValuesHolderArrE[0].setFloatValues(bVar.getWidth(), kVar.getWidth());
                hVar.h("width", propertyValuesHolderArrE);
            }
            if (hVar.g("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrE2 = hVar.e("height");
                propertyValuesHolderArrE2[0].setFloatValues(bVar.getHeight(), kVar.getHeight());
                hVar.h("height", propertyValuesHolderArrE2);
            }
            if (hVar.g("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrE3 = hVar.e("paddingStart");
                PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
                WeakHashMap weakHashMap = ViewCompat.a;
                propertyValuesHolder.setFloatValues(ViewCompat.e.f(bVar), kVar.getPaddingStart());
                hVar.h("paddingStart", propertyValuesHolderArrE3);
            }
            if (hVar.g("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrE4 = hVar.e("paddingEnd");
                PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
                WeakHashMap weakHashMap2 = ViewCompat.a;
                propertyValuesHolder2.setFloatValues(ViewCompat.e.e(bVar), kVar.getPaddingEnd());
                hVar.h("paddingEnd", propertyValuesHolderArrE4);
            }
            if (hVar.g("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrE5 = hVar.e("labelOpacity");
                boolean z = this.h;
                propertyValuesHolderArrE5[0].setFloatValues(z ? BitmapDescriptorFactory.HUE_RED : 1.0f, z ? 1.0f : BitmapDescriptorFactory.HUE_RED);
                hVar.h("labelOpacity", propertyValuesHolderArrE5);
            }
            return g(hVar);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.widget.TextView, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void onAnimationStart(Animator animator) {
            com.google.android.material.floatingactionbutton.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            ?? r3 = ExtendedFloatingActionButton.this;
            r3.y = this.h;
            r3.z = true;
            r3.setHorizontallyScrolling(true);
        }
    }

    public class h extends com.google.android.material.floatingactionbutton.b {
        public boolean g;

        public h(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void a() {
            this.d.a = null;
            ?? r0 = ExtendedFloatingActionButton.this;
            r0.p = 0;
            if (this.g) {
                return;
            }
            r0.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final void b() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final boolean c() {
            return ExtendedFloatingActionButton.access$1100(ExtendedFloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.l
        public final void d() {
            super.d();
            this.g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final int e() {
            return 2130837528;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void onAnimationStart(Animator animator) {
            com.google.android.material.floatingactionbutton.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            this.g = false;
            ?? r0 = ExtendedFloatingActionButton.this;
            r0.setVisibility(0);
            r0.p = 1;
        }
    }

    public static abstract class i {
    }

    public class j extends com.google.android.material.floatingactionbutton.b {
        public j(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final void a() {
            this.d.a = null;
            ExtendedFloatingActionButton.this.p = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final void b() {
            CoordinatorLayout.b bVar = ExtendedFloatingActionButton.this;
            bVar.setVisibility(0);
            bVar.setAlpha(1.0f);
            bVar.setScaleY(1.0f);
            bVar.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final boolean c() {
            return ExtendedFloatingActionButton.access$1000(ExtendedFloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.l
        public final int e() {
            return 2130837529;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        @Override // com.google.android.material.floatingactionbutton.l
        public final void onAnimationStart(Animator animator) {
            com.google.android.material.floatingactionbutton.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            ?? r3 = ExtendedFloatingActionButton.this;
            r3.setVisibility(0);
            r3.p = 2;
        }
    }

    public interface k {
        ViewGroup.LayoutParams a();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();

        int getWidth();
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean access$1000(ExtendedFloatingActionButton extendedFloatingActionButton) {
        if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.p != 2) {
                return false;
            }
        } else if (extendedFloatingActionButton.p == 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean access$1100(ExtendedFloatingActionButton extendedFloatingActionButton) {
        if (extendedFloatingActionButton.getVisibility() == 0) {
            if (extendedFloatingActionButton.p != 1) {
                return false;
            }
        } else if (extendedFloatingActionButton.p == 2) {
            return false;
        }
        return true;
    }

    public void addOnExtendAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.r.c.add(animatorListener);
    }

    public void addOnHideAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.t.c.add(animatorListener);
    }

    public void addOnShowAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.s.c.add(animatorListener);
    }

    public void addOnShrinkAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.q.c.add(animatorListener);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[LOOP:0: B:20:0x0043->B:22:0x0049, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(@NonNull l lVar) {
        AnimatorSet animatorSetF;
        Iterator<Animator.AnimatorListener> it;
        if (lVar.c()) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.g.c(this)) {
            if (!isInEditMode()) {
                measure(0, 0);
                animatorSetF = lVar.f();
                animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(lVar));
                it = ((com.google.android.material.floatingactionbutton.b) lVar).c.iterator();
                while (it.hasNext()) {
                    animatorSetF.addListener(it.next());
                }
                animatorSetF.start();
                return;
            }
        } else if (getVisibility() != 0) {
            if (this.A) {
                if (!isInEditMode()) {
                    measure(0, 0);
                    animatorSetF = lVar.f();
                    animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(lVar));
                    it = ((com.google.android.material.floatingactionbutton.b) lVar).c.iterator();
                    while (it.hasNext()) {
                        animatorSetF.addListener(it.next());
                    }
                    animatorSetF.start();
                    return;
                }
            }
        } else if (this.A) {
            if (!isInEditMode()) {
                measure(0, 0);
                animatorSetF = lVar.f();
                animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(lVar));
                it = ((com.google.android.material.floatingactionbutton.b) lVar).c.iterator();
                while (it.hasNext()) {
                    animatorSetF.addListener(it.next());
                }
                animatorSetF.start();
                return;
            }
        }
        lVar.b();
    }

    public void extend() {
        e(this.r);
    }

    @NonNull
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.x;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public int getCollapsedSize() {
        int i2 = this.u;
        if (i2 >= 0) {
            return i2;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        return getIconSize() + (Math.min(ViewCompat.e.f(this), ViewCompat.e.e(this)) * 2);
    }

    @Nullable
    public aj1.h getExtendMotionSpec() {
        return this.r.f;
    }

    @Nullable
    public aj1.h getHideMotionSpec() {
        return this.t.f;
    }

    @Nullable
    public aj1.h getShowMotionSpec() {
        return this.s.f;
    }

    @Nullable
    public aj1.h getShrinkMotionSpec() {
        return this.q.f;
    }

    public void hide() {
        e(this.t);
    }

    public final boolean isExtended() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.button.MaterialButton
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.y = false;
            this.q.b();
        }
    }

    public void removeOnExtendAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.r.c.remove(animatorListener);
    }

    public void removeOnHideAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.t.c.remove(animatorListener);
    }

    public void removeOnShowAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.s.c.remove(animatorListener);
    }

    public void removeOnShrinkAnimationListener(@NonNull Animator.AnimatorListener animatorListener) {
        this.q.c.remove(animatorListener);
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.A = z;
    }

    public void setExtendMotionSpec(@Nullable aj1.h hVar) {
        this.r.f = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setExtendMotionSpecResource(@AnimatorRes int i2) {
        setExtendMotionSpec(aj1.h.b(i2, getContext()));
    }

    public void setExtended(boolean z) {
        if (this.y == z) {
            return;
        }
        g gVar = z ? this.r : this.q;
        if (gVar.c()) {
            return;
        }
        gVar.b();
    }

    public void setHideMotionSpec(@Nullable aj1.h hVar) {
        this.t.f = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHideMotionSpecResource(@AnimatorRes int i2) {
        setHideMotionSpec(aj1.h.b(i2, getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPadding(int i2, int i3, int i4, int i5) {
        super/*android.widget.Button*/.setPadding(i2, i3, i4, i5);
        if (!this.y || this.z) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        this.v = ViewCompat.e.f(this);
        this.w = ViewCompat.e.e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super/*android.widget.Button*/.setPaddingRelative(i2, i3, i4, i5);
        if (!this.y || this.z) {
            return;
        }
        this.v = i2;
        this.w = i4;
    }

    public void setShowMotionSpec(@Nullable aj1.h hVar) {
        this.s.f = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShowMotionSpecResource(@AnimatorRes int i2) {
        setShowMotionSpec(aj1.h.b(i2, getContext()));
    }

    public void setShrinkMotionSpec(@Nullable aj1.h hVar) {
        this.q.f = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShrinkMotionSpecResource(@AnimatorRes int i2) {
        setShrinkMotionSpec(aj1.h.b(i2, getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int i2) {
        super/*android.widget.Button*/.setTextColor(i2);
        this.originalTextCsl = getTextColors();
    }

    public void show() {
        e(this.s);
    }

    public void shrink() {
        e(this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void silentlyUpdateTextColor(@NonNull ColorStateList colorStateList) {
        super/*android.widget.Button*/.setTextColor(colorStateList);
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969301);
    }

    public void extend(@NonNull i iVar) {
        e(this.r);
    }

    public void hide(@NonNull i iVar) {
        e(this.t);
    }

    public void show(@NonNull i iVar) {
        e(this.s);
    }

    public void shrink(@NonNull i iVar) {
        e(this.q);
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public Rect a;
        public final boolean b;
        public final boolean c;

        public ExtendedFloatingActionButtonBehavior() {
            this.b = false;
            this.c = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* bridge */ /* synthetic */ boolean a(@NonNull View view, @NonNull Rect rect) {
            return false;
        }

        public final void c(@NonNull CoordinatorLayout.d dVar) {
            if (dVar.h == 0) {
                dVar.h = 80;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean d(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                y(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                CoordinatorLayout.d layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.d ? layoutParams.a instanceof BottomSheetBehavior : false) {
                    z(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v1, types: [android.view.View, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton] */
        public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
            ?? r9 = (ExtendedFloatingActionButton) view;
            List dependencies = coordinatorLayout.getDependencies((View) r9);
            int size = dependencies.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = (View) dependencies.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    CoordinatorLayout.d layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.d ? layoutParams.a instanceof BottomSheetBehavior : false) && z(view2, r9)) {
                        break;
                    }
                } else {
                    if (y(coordinatorLayout, (AppBarLayout) view2, r9)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild((View) r9, i);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean y(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.d layoutParams = extendedFloatingActionButton.getLayoutParams();
            if ((!this.b && !this.c) || layoutParams.f != appBarLayout.getId()) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            com.google.android.material.internal.b.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                extendedFloatingActionButton.e(this.c ? extendedFloatingActionButton.q : extendedFloatingActionButton.t);
                return true;
            }
            extendedFloatingActionButton.e(this.c ? extendedFloatingActionButton.r : extendedFloatingActionButton.s);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean z(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.d layoutParams = extendedFloatingActionButton.getLayoutParams();
            if ((!this.b && !this.c) || layoutParams.f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) extendedFloatingActionButton.getLayoutParams()).topMargin) {
                extendedFloatingActionButton.e(this.c ? extendedFloatingActionButton.q : extendedFloatingActionButton.t);
                return true;
            }
            extendedFloatingActionButton.e(this.c ? extendedFloatingActionButton.r : extendedFloatingActionButton.s);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.F0);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(qj1.a.a(context, attributeSet, i2, 2131952928), attributeSet, i2);
        this.p = 0;
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a();
        j jVar = new j(aVar);
        this.s = jVar;
        h hVar = new h(aVar);
        this.t = hVar;
        this.y = true;
        this.z = false;
        this.A = false;
        Context context2 = getContext();
        this.x = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayD = n.d(context2, attributeSet, com.aliexpress.app.d.E0, i2, 2131952928, new int[0]);
        aj1.h hVarA = aj1.h.a(context2, typedArrayD, 4);
        aj1.h hVarA2 = aj1.h.a(context2, typedArrayD, 3);
        aj1.h hVarA3 = aj1.h.a(context2, typedArrayD, 2);
        aj1.h hVarA4 = aj1.h.a(context2, typedArrayD, 5);
        this.u = typedArrayD.getDimensionPixelSize(0, -1);
        WeakHashMap weakHashMap = ViewCompat.a;
        this.v = ViewCompat.e.f(this);
        this.w = ViewCompat.e.e(this);
        com.google.android.material.floatingactionbutton.a aVar2 = new com.google.android.material.floatingactionbutton.a();
        g gVar = new g(aVar2, new a(), true);
        this.r = gVar;
        g gVar2 = new g(aVar2, new b(), false);
        this.q = gVar2;
        jVar.f = hVarA;
        hVar.f = hVarA2;
        gVar.f = hVarA3;
        gVar2.f = hVarA4;
        typedArrayD.recycle();
        setShapeAppearanceModel(com.google.android.material.shape.a.c(context2, attributeSet, i2, 2131952928, com.google.android.material.shape.a.m).a());
        this.originalTextCsl = getTextColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super/*android.widget.Button*/.setTextColor(colorStateList);
        this.originalTextCsl = getTextColors();
    }
}
