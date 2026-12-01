package com.google.android.material.bottomappbar;

import aj1.k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.n;
import com.google.android.material.internal.r;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import oj1.j;
import oj1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    public static final int FAB_ALIGNMENT_MODE_CENTER = 0;
    public static final int FAB_ALIGNMENT_MODE_END = 1;
    public static final int FAB_ANIMATION_MODE_SCALE = 0;
    public static final int FAB_ANIMATION_MODE_SLIDE = 1;
    public final int a;
    public final MaterialShapeDrawable b;

    @Nullable
    public Animator c;

    @Nullable
    public Animator d;
    public int e;
    public int f;

    @NonNull
    AnimatorListenerAdapter fabAnimationListener;

    @NonNull
    k<FloatingActionButton> fabTransformationCallback;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public int k;
    public ArrayList<g> l;

    @MenuRes
    public int m;
    public boolean n;
    public boolean o;
    public Behavior p;
    public int q;
    public int r;
    public int s;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAlignmentMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAnimationMode {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public boolean b;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt() != 0;
        }

        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b ? 1 : 0);
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.n) {
                return;
            }
            bottomAppBar.d(bottomAppBar.e, bottomAppBar.o);
        }
    }

    public class b implements k<FloatingActionButton> {
        public b() {
        }
    }

    public class c implements s.b {
        public c() {
        }

        @Override // com.google.android.material.internal.s.b
        @NonNull
        public final WindowInsetsCompat b(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull s.c cVar) {
            boolean z;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.h) {
                bottomAppBar.q = windowInsetsCompat.a();
            }
            boolean z2 = false;
            if (bottomAppBar.i) {
                z = bottomAppBar.s != windowInsetsCompat.b();
                bottomAppBar.s = windowInsetsCompat.b();
            } else {
                z = false;
            }
            if (bottomAppBar.j) {
                boolean z3 = bottomAppBar.r != windowInsetsCompat.c();
                bottomAppBar.r = windowInsetsCompat.c();
                z2 = z3;
            }
            if (!z && !z2) {
                return windowInsetsCompat;
            }
            BottomAppBar.access$1200(bottomAppBar);
            bottomAppBar.f();
            bottomAppBar.e();
            return windowInsetsCompat;
        }
    }

    public class d extends FloatingActionButton.a {
        public final /* synthetic */ int a;

        public class a extends FloatingActionButton.a {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
            public final void b() {
                BottomAppBar.access$1600(BottomAppBar.this);
            }
        }

        public d(int i) {
            this.a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public final void a(@NonNull FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.c(this.a));
            floatingActionButton.show(new a());
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            BottomAppBar.access$1600(bottomAppBar);
            bottomAppBar.n = false;
            bottomAppBar.d = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar.this.a();
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ ActionMenuView a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public f(ActionMenuView actionMenuView, int i, boolean z) {
            this.a = actionMenuView;
            this.b = i;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.b;
            boolean z = this.c;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            ActionMenuView actionMenuView = this.a;
            actionMenuView.setTranslationX(bottomAppBar.getActionMenuViewTranslationX(actionMenuView, i, z));
        }
    }

    public interface g {
        void a();

        void b();
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null, 0);
    }

    public static void access$1200(BottomAppBar bottomAppBar) {
        Animator animator = bottomAppBar.d;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = bottomAppBar.c;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    public static void access$1600(BottomAppBar bottomAppBar) {
        ArrayList<g> arrayList;
        int i = bottomAppBar.k - 1;
        bottomAppBar.k = i;
        if (i != 0 || (arrayList = bottomAppBar.l) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static FloatingActionButton access$2200(BottomAppBar bottomAppBar) {
        View viewB = bottomAppBar.b();
        if (viewB instanceof FloatingActionButton) {
            return (FloatingActionButton) viewB;
        }
        return null;
    }

    public static void access$3200(BottomAppBar bottomAppBar, FloatingActionButton floatingActionButton) {
        floatingActionButton.addOnHideAnimationListener(bottomAppBar.fabAnimationListener);
        floatingActionButton.addOnShowAnimationListener(new com.google.android.material.bottomappbar.b(bottomAppBar));
        floatingActionButton.addTransformationCallback(bottomAppBar.fabTransformationCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            ActionMenuView childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return c(this.e);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public com.google.android.material.bottomappbar.c getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.c) this.b.getShapeAppearanceModel().i;
    }

    public final void a() {
        ArrayList<g> arrayList;
        int i = this.k;
        this.k = i + 1;
        if (i != 0 || (arrayList = this.l) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void addAnimationListener(@NonNull g gVar) {
        if (this.l == null) {
            this.l = new ArrayList<>();
        }
        this.l.add(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final View b() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : getParent().getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float c(int i) {
        boolean zD = s.d(this);
        if (i == 1) {
            return ((getMeasuredWidth() / 2) - (this.a + (zD ? this.s : this.r))) * (zD ? -1 : 1);
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    public void createFabDefaultXAnimation(int i, List<Animator> list) {
        View viewB = b();
        FloatingActionButton floatingActionButton = viewB instanceof FloatingActionButton ? (FloatingActionButton) viewB : null;
        if (floatingActionButton == null || floatingActionButton.isOrWillBeHidden()) {
            return;
        }
        a();
        floatingActionButton.hide(new d(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, boolean z) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (!ViewCompat.g.c(this)) {
            this.n = false;
            replaceMenu(this.m);
            return;
        }
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        View viewB = b();
        FloatingActionButton floatingActionButton = viewB instanceof FloatingActionButton ? (FloatingActionButton) viewB : null;
        if (floatingActionButton == null || !floatingActionButton.isOrWillBeShown()) {
            i = 0;
            z = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - getActionMenuViewTranslationX(actionMenuView, i, z)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", BitmapDescriptorFactory.HUE_RED);
                objectAnimatorOfFloat2.addListener(new com.google.android.material.bottomappbar.a(this, actionMenuView, i, z));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        this.d = animatorSet2;
        animatorSet2.addListener(new e());
        this.d.start();
    }

    public final void e() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.d != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        View viewB = b();
        FloatingActionButton floatingActionButton = viewB instanceof FloatingActionButton ? (FloatingActionButton) viewB : null;
        if (floatingActionButton != null && floatingActionButton.isOrWillBeShown()) {
            g(actionMenuView, this.e, this.o, false);
        } else {
            g(actionMenuView, 0, false, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void f() {
        float f2;
        getTopEdgeTreatment().e = getFabTranslationX();
        View viewB = b();
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (this.o) {
            View viewB2 = b();
            FloatingActionButton floatingActionButton = viewB2 instanceof FloatingActionButton ? (FloatingActionButton) viewB2 : null;
            if (floatingActionButton == null || !floatingActionButton.isOrWillBeShown()) {
                f2 = BitmapDescriptorFactory.HUE_RED;
            } else {
                f2 = 1.0f;
            }
        } else {
            f2 = BitmapDescriptorFactory.HUE_RED;
        }
        materialShapeDrawable.setInterpolation(f2);
        if (viewB != null) {
            viewB.setTranslationY(getFabTranslationY());
            viewB.setTranslationX(getFabTranslationX());
        }
    }

    public final void g(@NonNull ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        f fVar = new f(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(fVar);
        } else {
            fVar.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getActionMenuViewTranslationX(@NonNull ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean zD = s.d(this);
        int measuredWidth = zD ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((ActionBar.LayoutParams) childAt.getLayoutParams()).gravity & 8388615) == 8388611) {
                measuredWidth = zD ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zD ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zD ? this.r : -this.s));
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.b.getTintList();
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().d;
    }

    public int getFabAlignmentMode() {
        return this.e;
    }

    public int getFabAnimationMode() {
        return this.f;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().b;
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().a;
    }

    public boolean getHideOnScroll() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.c(this, this.b);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Animator animator = this.d;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.cancel();
            }
            f();
        }
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.e = savedState.a;
        this.o = savedState.b;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, com.google.android.material.bottomappbar.BottomAppBar$SavedState] */
    @NonNull
    public Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.e;
        savedState.b = this.o;
        return savedState;
    }

    public void performHide() {
        getBehavior().y(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void performShow() {
        Behavior behavior = getBehavior();
        if (behavior.b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = behavior.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            clearAnimation();
        }
        behavior.b = 2;
        behavior.d = animate().translationY(0).setInterpolator(aj1.a.d).setDuration(225L).setListener(new bj1.a(behavior));
    }

    public void removeAnimationListener(@NonNull g gVar) {
        ArrayList<g> arrayList = this.l;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(gVar);
    }

    public void replaceMenu(@MenuRes int i) {
        if (i != 0) {
            this.m = 0;
            getMenu().clear();
            inflateMenu(i);
        }
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        p1.a.b.h(this.b, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().c(f2);
            this.b.invalidateSelf();
            f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f2) {
        MaterialShapeDrawable materialShapeDrawable = this.b;
        materialShapeDrawable.setElevation(f2);
        int shadowRadius = materialShapeDrawable.getShadowRadius() - materialShapeDrawable.getShadowOffsetY();
        Behavior behavior = getBehavior();
        behavior.c = shadowRadius;
        if (behavior.b == 1) {
            setTranslationY(behavior.a + shadowRadius);
        }
    }

    public void setFabAlignmentMode(int i) {
        setFabAlignmentModeAndReplaceMenu(i, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFabAlignmentModeAndReplaceMenu(int i, @MenuRes int i2) {
        this.m = i2;
        this.n = true;
        d(i, this.o);
        if (this.e != i) {
            WeakHashMap weakHashMap = ViewCompat.a;
            if (ViewCompat.g.c(this)) {
                Animator animator = this.c;
                if (animator != null) {
                    animator.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f == 1) {
                    View viewB = b();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewB instanceof FloatingActionButton ? (FloatingActionButton) viewB : null, "translationX", c(i));
                    objectAnimatorOfFloat.setDuration(300L);
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    createFabDefaultXAnimation(i, arrayList);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                this.c = animatorSet;
                animatorSet.addListener(new com.alibaba.felin.core.pager.b(this, 1));
                this.c.start();
            }
        }
        this.e = i;
    }

    public void setFabAnimationMode(int i) {
        this.f = i;
    }

    public void setFabCornerSize(@Dimension float f2) {
        if (f2 != getTopEdgeTreatment().f) {
            getTopEdgeTreatment().f = f2;
            this.b.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().b = f2;
            this.b.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().a = f2;
            this.b.invalidateSelf();
        }
    }

    public boolean setFabDiameter(@Px int i) {
        float f2 = i;
        if (f2 == getTopEdgeTreatment().c) {
            return false;
        }
        getTopEdgeTreatment().c = f2;
        this.b.invalidateSelf();
        return true;
    }

    public void setHideOnScroll(boolean z) {
        this.g = z;
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130968754);
    }

    @NonNull
    public Behavior getBehavior() {
        if (this.p == null) {
            this.p = new Behavior();
        }
        return this.p;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        @NonNull
        public final Rect e;
        public WeakReference<BottomAppBar> f;
        public int g;
        public final a h;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, com.google.android.material.bottomappbar.BottomAppBar] */
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f.get();
                if (bottomAppBar == 0 || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.getMeasuredContentRect(behavior.e);
                int iHeight = behavior.e.height();
                bottomAppBar.setFabDiameter(iHeight);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().e.a(new RectF(behavior.e)));
                CoordinatorLayout.d layoutParams = view.getLayoutParams();
                if (behavior.g == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(2131166055) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                    if (s.d(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.a + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.a + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                }
            }
        }

        public Behavior() {
            this.h = new a();
            this.e = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, com.google.android.material.bottomappbar.BottomAppBar, java.lang.Object] */
        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
            ?? r5 = (BottomAppBar) view;
            this.f = new WeakReference<>(r5);
            View viewB = r5.b();
            if (viewB != null) {
                WeakHashMap weakHashMap = ViewCompat.a;
                if (!ViewCompat.g.c(viewB)) {
                    CoordinatorLayout.d layoutParams = viewB.getLayoutParams();
                    layoutParams.d = 49;
                    this.g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    if (viewB instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewB;
                        floatingActionButton.addOnLayoutChangeListener(this.h);
                        BottomAppBar.access$3200(r5, floatingActionButton);
                    }
                    r5.f();
                }
            }
            coordinatorLayout.onLayoutChild((View) r5, i);
            super.h(coordinatorLayout, r5, i);
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public final boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i, int i2) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.u(coordinatorLayout, bottomAppBar, view2, view3, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.h = new a();
            this.e = new Rect();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952892), attributeSet, i);
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.b = materialShapeDrawable;
        this.k = 0;
        this.m = 0;
        this.n = false;
        this.o = true;
        this.fabAnimationListener = new a();
        this.fabTransformationCallback = new b();
        Context context2 = getContext();
        TypedArray typedArrayD = n.d(context2, attributeSet, com.aliexpress.app.d.I, i, 2131952892, new int[0]);
        ColorStateList colorStateListA = lj1.c.a(context2, typedArrayD, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(1, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(4, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(5, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(6, 0);
        this.e = typedArrayD.getInt(2, 0);
        this.f = typedArrayD.getInt(3, 0);
        this.g = typedArrayD.getBoolean(7, false);
        this.h = typedArrayD.getBoolean(8, false);
        this.i = typedArrayD.getBoolean(9, false);
        this.j = typedArrayD.getBoolean(10, false);
        typedArrayD.recycle();
        this.a = getResources().getDimensionPixelOffset(2131166054);
        com.google.android.material.bottomappbar.c cVar = new com.google.android.material.bottomappbar.c();
        cVar.f = -1.0f;
        cVar.b = dimensionPixelOffset;
        cVar.a = dimensionPixelOffset2;
        cVar.c(dimensionPixelOffset3);
        cVar.e = BitmapDescriptorFactory.HUE_RED;
        m mVar = new m();
        m mVar2 = new m();
        m mVar3 = new m();
        m mVar4 = new m();
        oj1.a aVar = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        oj1.a aVar2 = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        oj1.a aVar3 = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        oj1.a aVar4 = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        new oj1.f();
        oj1.f fVar = new oj1.f();
        oj1.f fVar2 = new oj1.f();
        oj1.f fVar3 = new oj1.f();
        com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a();
        aVar5.a = mVar;
        aVar5.b = mVar2;
        aVar5.c = mVar3;
        aVar5.d = mVar4;
        aVar5.e = aVar;
        aVar5.f = aVar2;
        aVar5.g = aVar3;
        aVar5.h = aVar4;
        aVar5.i = cVar;
        aVar5.j = fVar;
        aVar5.k = fVar2;
        aVar5.l = fVar3;
        materialShapeDrawable.setShapeAppearanceModel(aVar5);
        materialShapeDrawable.setShadowCompatibilityMode(2);
        materialShapeDrawable.setPaintStyle(Paint.Style.FILL);
        materialShapeDrawable.h(context2);
        setElevation(dimensionPixelSize);
        p1.a.b.h(materialShapeDrawable, colorStateListA);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.q(this, materialShapeDrawable);
        c cVar2 = new c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.M1, i, 2131952892);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        s.a(this, new r(z, z2, z3, cVar2));
    }
}
