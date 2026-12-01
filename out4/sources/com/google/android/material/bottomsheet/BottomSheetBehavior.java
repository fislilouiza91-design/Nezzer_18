package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.internal.fido.d0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public int A;
    public final float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;

    @Nullable
    public c2.c G;
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;

    @Nullable
    public WeakReference<V> N;

    @Nullable
    public WeakReference<View> O;

    @NonNull
    public final ArrayList<d> P;

    @Nullable
    public VelocityTracker Q;
    public int R;
    public int S;
    public boolean T;

    @Nullable
    public HashMap U;
    public int V;
    public final c W;
    public final int a;
    public boolean b;
    public final float c;
    public int d;
    public boolean e;
    public int f;
    public final int g;
    public final boolean h;
    public MaterialShapeDrawable i;
    public final int j;
    public int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public int q;
    public int r;
    public com.google.android.material.shape.a s;
    public boolean t;
    public BottomSheetBehavior<V>.e u;

    @Nullable
    public final ValueAnimator v;
    public final int w;
    public int x;
    public int y;
    public final float z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface SaveFlags {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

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
                return new SavedState(parcel, (ClassLoader) null);
            }
        }

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.state = bottomSheetBehavior.F;
            this.peekHeight = bottomSheetBehavior.d;
            this.fitToContents = bottomSheetBehavior.b;
            this.hideable = bottomSheetBehavior.C;
            this.skipCollapsed = bottomSheetBehavior.D;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.state = i;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface State {
    }

    public class a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup.LayoutParams b;

        public a(View view, ViewGroup.LayoutParams layoutParams) {
            this.a = view;
            this.b = layoutParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setLayoutParams(this.b);
        }
    }

    public final class b implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;

        public b(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a;
            BottomSheetBehavior.this.J(this.b, view);
        }
    }

    public class c extends c2.c.c {
        public c() {
        }

        public final int a(int i, int i2, @NonNull View view) {
            return view.getLeft();
        }

        public final int b(int i, int i2, @NonNull View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return d0.a(i, bottomSheetBehavior.E(), bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A);
        }

        public final int d(@NonNull View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A;
        }

        public final void h(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.E) {
                    bottomSheetBehavior.I(1);
                }
            }
        }

        public final void i(int i, int i2, @NonNull View view) {
            BottomSheetBehavior.this.B(i2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004d  */
        public final void j(@NonNull View view, float f, float f2) {
            int iE;
            int i = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f2 < BitmapDescriptorFactory.HUE_RED) {
                if (bottomSheetBehavior.b) {
                    iE = bottomSheetBehavior.x;
                } else {
                    int top = view.getTop();
                    int i2 = bottomSheetBehavior.y;
                    if (top > i2) {
                        iE = i2;
                    } else {
                        iE = bottomSheetBehavior.E();
                    }
                }
                i = 3;
            } else if (bottomSheetBehavior.C && bottomSheetBehavior.K(view, f2)) {
                if (Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) {
                    if (view.getTop() > (bottomSheetBehavior.E() + bottomSheetBehavior.M) / 2) {
                        iE = bottomSheetBehavior.M;
                        i = 5;
                    } else {
                        if (bottomSheetBehavior.b) {
                            iE = bottomSheetBehavior.x;
                        } else if (Math.abs(view.getTop() - bottomSheetBehavior.E()) < Math.abs(view.getTop() - bottomSheetBehavior.y)) {
                            iE = bottomSheetBehavior.E();
                        } else {
                            iE = bottomSheetBehavior.y;
                        }
                        i = 3;
                    }
                } else {
                    iE = bottomSheetBehavior.M;
                    i = 5;
                }
            } else if (f2 == BitmapDescriptorFactory.HUE_RED || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior.b) {
                    int i3 = bottomSheetBehavior.y;
                    if (top2 < i3) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior.A)) {
                            iE = bottomSheetBehavior.E();
                            i = 3;
                        } else {
                            iE = bottomSheetBehavior.y;
                        }
                    } else if (Math.abs(top2 - i3) < Math.abs(top2 - bottomSheetBehavior.A)) {
                        iE = bottomSheetBehavior.y;
                    } else {
                        iE = bottomSheetBehavior.A;
                        i = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior.x) < Math.abs(top2 - bottomSheetBehavior.A)) {
                    iE = bottomSheetBehavior.x;
                    i = 3;
                } else {
                    iE = bottomSheetBehavior.A;
                    i = 4;
                }
            } else {
                if (bottomSheetBehavior.b) {
                    iE = bottomSheetBehavior.A;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.y) < Math.abs(top3 - bottomSheetBehavior.A)) {
                        iE = bottomSheetBehavior.y;
                    } else {
                        iE = bottomSheetBehavior.A;
                    }
                }
                i = 4;
            }
            bottomSheetBehavior.L(view, i, iE, true);
        }

        public final boolean k(int i, @NonNull View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.F;
            if (i2 == 1 || bottomSheetBehavior.T) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.R == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.O;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = bottomSheetBehavior.N;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class d {
        public abstract void a(@NonNull View view, float f);

        public abstract void b(@NonNull View view, int i);
    }

    public class e implements Runnable {
        public final View a;
        public boolean b;
        public int c;

        public e(View view, int i) {
            this.a = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            c2.c cVar = bottomSheetBehavior.G;
            if (cVar == null || !cVar.h()) {
                bottomSheetBehavior.I(this.c);
            } else {
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.d.m(this.a, this);
            }
            this.b = false;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.j = -1;
        this.u = null;
        this.z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
    }

    @Nullable
    @VisibleForTesting
    public static View C(View view) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.i.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewC = C(viewGroup.getChildAt(i));
            if (viewC != null) {
                return viewC;
            }
        }
        return null;
    }

    @NonNull
    public static <V extends View> BottomSheetBehavior<V> D(@NonNull V v) {
        CoordinatorLayout.d layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.d)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = layoutParams.a;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public final void A(@NonNull Context context, AttributeSet attributeSet, boolean z, @Nullable ColorStateList colorStateList) {
        if (this.h) {
            this.s = com.google.android.material.shape.a.b(context, attributeSet, 2130968762, 2131952859).a();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.s);
            this.i = materialShapeDrawable;
            materialShapeDrawable.h(context);
            if (z && colorStateList != null) {
                this.i.setFillColor(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.i.setTint(typedValue.data);
        }
    }

    public final void B(int i) {
        float f;
        float fE;
        V v = this.N.get();
        if (v != null) {
            ArrayList<d> arrayList = this.P;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.A;
            if (i > i2 || i2 == E()) {
                int i3 = this.A;
                f = i3 - i;
                fE = this.M - i3;
            } else {
                int i4 = this.A;
                f = i4 - i;
                fE = i4 - E();
            }
            float f2 = f / fE;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                arrayList.get(i5).a(v, f2);
            }
        }
    }

    public final int E() {
        if (this.b) {
            return this.x;
        }
        return Math.max(this.w, this.p ? 0 : this.r);
    }

    public final void F(boolean z) {
        if (this.C != z) {
            this.C = z;
            if (!z && this.F == 5) {
                H(4);
            }
            M();
        }
    }

    public final void G(int i) {
        if (i == -1) {
            if (this.e) {
                return;
            } else {
                this.e = true;
            }
        } else {
            if (!this.e && this.d == i) {
                return;
            }
            this.e = false;
            this.d = Math.max(0, i);
        }
        P();
    }

    public final void H(int i) {
        if (i == this.F) {
            return;
        }
        if (this.N == null) {
            if (i == 4 || i == 3 || i == 6 || (this.C && i == 5)) {
                this.F = i;
                return;
            }
            return;
        }
        V v = this.N.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = ViewCompat.a;
            if (ViewCompat.g.b(v)) {
                v.post(new b(v, i));
                return;
            }
        }
        J(i, v);
    }

    public final void I(int i) {
        V v;
        if (this.F == i) {
            return;
        }
        this.F = i;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            O(true);
        } else if (i == 6 || i == 5 || i == 4) {
            O(false);
        }
        N(i);
        while (true) {
            ArrayList<d> arrayList = this.P;
            if (i2 >= arrayList.size()) {
                M();
                return;
            } else {
                arrayList.get(i2).b(v, i);
                i2++;
            }
        }
    }

    public final void J(int i, @NonNull View view) {
        int iE;
        int i2;
        if (i == 4) {
            iE = this.A;
        } else if (i == 6) {
            iE = this.y;
            if (this.b && iE <= (i2 = this.x)) {
                iE = i2;
                i = 3;
            }
        } else if (i == 3) {
            iE = E();
        } else {
            if (!this.C || i != 5) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Illegal state argument: "));
            }
            iE = this.M;
        }
        L(view, i, iE, false);
    }

    public final boolean K(@NonNull View view, float f) {
        if (this.D) {
            return true;
        }
        if (view.getTop() < this.A) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.A)) / ((float) z()) > 0.5f;
    }

    public final void L(View view, int i, int i2, boolean z) {
        c2.c cVar = this.G;
        if (cVar == null || (!z ? cVar.u(view.getLeft(), i2, view) : cVar.s(view.getLeft(), i2))) {
            I(i);
            return;
        }
        I(2);
        N(i);
        if (this.u == null) {
            this.u = new e(view, i);
        }
        BottomSheetBehavior<V>.e eVar = this.u;
        if (eVar.b) {
            eVar.c = i;
            return;
        }
        eVar.c = i;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.m(view, eVar);
        this.u.b = true;
    }

    public final void M() {
        V v;
        int iA;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        ViewCompat.m(524288, v);
        ViewCompat.h(0, v);
        ViewCompat.m(262144, v);
        ViewCompat.h(0, v);
        ViewCompat.m(1048576, v);
        ViewCompat.h(0, v);
        int i = this.V;
        if (i != -1) {
            ViewCompat.m(i, v);
            ViewCompat.h(0, v);
        }
        if (!this.b && this.F != 6) {
            String string = v.getResources().getString(2131886960);
            com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(this, 6);
            ArrayList arrayListE = ViewCompat.e(v);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayListE.size()) {
                    int i3 = -1;
                    int i4 = 0;
                    while (true) {
                        int[] iArr = ViewCompat.f;
                        if (i4 >= iArr.length || i3 != -1) {
                            break;
                        }
                        int i5 = iArr[i4];
                        boolean z = true;
                        for (int i6 = 0; i6 < arrayListE.size(); i6++) {
                            z &= ((w.a) arrayListE.get(i6)).a() != i5;
                        }
                        if (z) {
                            i3 = i5;
                        }
                        i4++;
                    }
                    iA = i3;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((w.a) arrayListE.get(i2)).a).getLabel())) {
                    iA = ((w.a) arrayListE.get(i2)).a();
                    break;
                }
                i2++;
            }
            if (iA != -1) {
                w.a aVar = new w.a((Object) null, iA, string, cVar, (Class) null);
                androidx.core.view.a.a aVarD = ViewCompat.d(v);
                androidx.core.view.a aVar2 = aVarD == null ? null : aVarD instanceof androidx.core.view.a.a ? aVarD.a : new androidx.core.view.a(aVarD);
                if (aVar2 == null) {
                    aVar2 = new androidx.core.view.a();
                }
                ViewCompat.p(v, aVar2);
                ViewCompat.m(aVar.a(), v);
                ViewCompat.e(v).add(aVar);
                ViewCompat.h(0, v);
            }
            this.V = iA;
        }
        if (this.C && this.F != 5) {
            ViewCompat.n(v, w.a.l, new com.google.android.material.bottomsheet.c(this, 5));
        }
        int i7 = this.F;
        if (i7 == 3) {
            ViewCompat.n(v, w.a.k, new com.google.android.material.bottomsheet.c(this, this.b ? 4 : 6));
            return;
        }
        if (i7 == 4) {
            ViewCompat.n(v, w.a.j, new com.google.android.material.bottomsheet.c(this, this.b ? 3 : 6));
        } else {
            if (i7 != 6) {
                return;
            }
            ViewCompat.n(v, w.a.k, new com.google.android.material.bottomsheet.c(this, 4));
            ViewCompat.n(v, w.a.j, new com.google.android.material.bottomsheet.c(this, 3));
        }
    }

    public final void N(int i) {
        ValueAnimator valueAnimator = this.v;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.t != z) {
            this.t = z;
            if (this.i == null || valueAnimator == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            }
            float f = z ? BitmapDescriptorFactory.HUE_RED : 1.0f;
            valueAnimator.setFloatValues(1.0f - f, f);
            valueAnimator.start();
        }
    }

    public final void O(boolean z) {
        WeakReference<V> weakReference = this.N;
        if (weakReference == null) {
            return;
        }
        CoordinatorLayout parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.U != null) {
                    return;
                } else {
                    this.U = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.N.get() && z) {
                    this.U.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.U = null;
        }
    }

    public final void P() {
        V v;
        if (this.N != null) {
            y();
            if (this.F != 4 || (v = this.N.get()) == null) {
                return;
            }
            v.requestLayout();
        }
    }

    public final void c(@NonNull CoordinatorLayout.d dVar) {
        this.N = null;
        this.G = null;
    }

    public final void f() {
        this.N = null;
        this.G = null;
    }

    public final boolean g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        c2.c cVar;
        if (!v.isShown() || !this.E) {
            this.H = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.S = (int) motionEvent.getY();
            if (this.F != 2) {
                WeakReference<View> weakReference = this.O;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.isPointInChildBounds(view, x, this.S)) {
                    this.R = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.T = true;
                }
            }
            this.H = this.R == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.S);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.T = false;
            this.R = -1;
            if (this.H) {
                this.H = false;
                return false;
            }
        }
        if (this.H || (cVar = this.G) == null || !cVar.t(motionEvent)) {
            WeakReference<View> weakReference2 = this.O;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if (actionMasked != 2 || view2 == null || this.H || this.F == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.G == null || Math.abs(this.S - motionEvent.getY()) <= this.G.b) {
                return false;
            }
        }
        return true;
    }

    public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        MaterialShapeDrawable materialShapeDrawable;
        int i2 = this.j;
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.d.b(coordinatorLayout) && !ViewCompat.d.b(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.N == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(2131165546);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.l || this.e) ? false : true;
            if (this.m || this.n || this.o || z) {
                s.a(v, new com.google.android.material.bottomsheet.b(this, z));
            }
            this.N = new WeakReference<>(v);
            if (this.h && (materialShapeDrawable = this.i) != null) {
                ViewCompat.d.q(v, materialShapeDrawable);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.i;
            if (materialShapeDrawable2 != null) {
                float fI = this.B;
                if (fI == -1.0f) {
                    fI = ViewCompat.i.i(v);
                }
                materialShapeDrawable2.setElevation(fI);
                boolean z2 = this.F == 3;
                this.t = z2;
                this.i.setInterpolation(z2 ? BitmapDescriptorFactory.HUE_RED : 1.0f);
            }
            M();
            if (ViewCompat.d.c(v) == 0) {
                ViewCompat.d.s(v, 1);
            }
            if (v.getMeasuredWidth() > i2 && i2 != -1) {
                ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                layoutParams.width = i2;
                v.post(new a(v, layoutParams));
            }
        }
        if (this.G == null) {
            this.G = new c2.c(coordinatorLayout.getContext(), coordinatorLayout, this.W);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.L = coordinatorLayout.getWidth();
        this.M = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.K = height;
        int i3 = this.M;
        int i4 = i3 - height;
        int i5 = this.r;
        if (i4 < i5) {
            if (this.p) {
                this.K = i3;
            } else {
                this.K = i3 - i5;
            }
        }
        this.x = Math.max(0, i3 - this.K);
        this.y = (int) ((1.0f - this.z) * this.M);
        y();
        int i6 = this.F;
        if (i6 == 3) {
            ViewCompat.j(E(), v);
        } else if (i6 == 6) {
            ViewCompat.j(this.y, v);
        } else if (this.C && i6 == 5) {
            ViewCompat.j(this.M, v);
        } else if (i6 == 4) {
            ViewCompat.j(this.A, v);
        } else if (i6 == 1 || i6 == 2) {
            ViewCompat.j(top - v.getTop(), v);
        }
        this.O = new WeakReference<>(C(v));
        return true;
    }

    public final boolean k(@NonNull View view) {
        WeakReference<View> weakReference = this.O;
        return (weakReference == null || view != weakReference.get() || this.F == 3) ? false : true;
    }

    public final void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < E()) {
                int iE = top - E();
                iArr[1] = iE;
                ViewCompat.j(-iE, v);
                I(3);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.j(-i2, v);
                I(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.A;
            if (i4 > i5 && !this.C) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.j(-i6, v);
                I(4);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.j(-i2, v);
                I(1);
            }
        }
        B(v.getTop());
        this.I = i2;
        this.J = true;
    }

    public final void p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(@NonNull View view, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        savedState.getSuperState();
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.d = savedState.peekHeight;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = savedState.fitToContents;
            }
            if (i == -1 || (i & 4) == 4) {
                this.C = savedState.hideable;
            }
            if (i == -1 || (i & 8) == 8) {
                this.D = savedState.skipCollapsed;
            }
        }
        int i2 = savedState.state;
        if (i2 == 1 || i2 == 2) {
            this.F = 4;
        } else {
            this.F = i2;
        }
    }

    @NonNull
    public final Parcelable s(@NonNull View view) {
        return new SavedState((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    public final boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.I = 0;
        this.J = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    public final void w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int top;
        int iE;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (v.getTop() == E()) {
            I(3);
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (weakReference != null && view == weakReference.get() && this.J) {
            if (this.I > 0) {
                if (this.b) {
                    iE = this.x;
                } else {
                    int top3 = v.getTop();
                    int i4 = this.y;
                    if (top3 > i4) {
                        iE = i4;
                        i3 = 6;
                    } else {
                        iE = E();
                    }
                }
            } else if (this.C) {
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker == null) {
                    yVelocity = BitmapDescriptorFactory.HUE_RED;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.Q.getYVelocity(this.R);
                }
                if (K(v, yVelocity)) {
                    iE = this.M;
                    i3 = 5;
                } else if (this.I == 0) {
                    top2 = v.getTop();
                    if (this.b) {
                        i2 = this.y;
                        if (top2 < i2) {
                            if (top2 < Math.abs(top2 - this.A)) {
                                iE = E();
                            } else {
                                iE = this.y;
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.A)) {
                            iE = this.y;
                        } else {
                            iE = this.A;
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.x) < Math.abs(top2 - this.A)) {
                        iE = this.x;
                    } else {
                        iE = this.A;
                        i3 = 4;
                    }
                } else {
                    if (this.b) {
                        iE = this.A;
                    } else {
                        top = v.getTop();
                        if (Math.abs(top - this.y) < Math.abs(top - this.A)) {
                            iE = this.y;
                            i3 = 6;
                        } else {
                            iE = this.A;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.I == 0) {
                top2 = v.getTop();
                if (this.b) {
                    i2 = this.y;
                    if (top2 < i2) {
                        if (top2 < Math.abs(top2 - this.A)) {
                            iE = E();
                        } else {
                            iE = this.y;
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.A)) {
                        iE = this.y;
                    } else {
                        iE = this.A;
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.x) < Math.abs(top2 - this.A)) {
                    iE = this.x;
                } else {
                    iE = this.A;
                    i3 = 4;
                }
            } else {
                if (this.b) {
                    iE = this.A;
                } else {
                    top = v.getTop();
                    if (Math.abs(top - this.y) < Math.abs(top - this.A)) {
                        iE = this.y;
                        i3 = 6;
                    } else {
                        iE = this.A;
                    }
                }
                i3 = 4;
            }
            L(v, i3, iE, false);
            this.J = false;
        }
    }

    public final boolean x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.F == 1 && actionMasked == 0) {
            return true;
        }
        c2.c cVar = this.G;
        if (cVar != null) {
            cVar.m(motionEvent);
        }
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (this.G != null && actionMasked == 2 && !this.H) {
            float fAbs = Math.abs(this.S - motionEvent.getY());
            c2.c cVar2 = this.G;
            if (fAbs > cVar2.b) {
                cVar2.c(motionEvent.getPointerId(motionEvent.getActionIndex()), v);
            }
        }
        return !this.H;
    }

    public final void y() {
        int iZ = z();
        if (this.b) {
            this.A = Math.max(this.M - iZ, this.x);
        } else {
            this.A = this.M - iZ;
        }
    }

    public final int z() {
        int i;
        if (this.e) {
            return Math.min(Math.max(this.f, this.M - ((this.L * 9) / 16)), this.K) + this.q;
        }
        return (this.l || this.m || (i = this.k) <= 0) ? this.d + this.q : Math.max(this.d, i + this.g);
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = 0;
        this.b = true;
        this.j = -1;
        this.u = null;
        this.z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
        this.g = context.getResources().getDimensionPixelSize(2131166168);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.L);
        this.h = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(2);
        if (zHasValue) {
            A(context, attributeSet, zHasValue, lj1.c.a(context, typedArrayObtainStyledAttributes, 2));
        } else {
            A(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.v.addUpdateListener(new com.google.android.material.bottomsheet.a(this));
        this.B = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(8);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            G(i);
        } else {
            G(typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1));
        }
        F(typedArrayObtainStyledAttributes.getBoolean(7, false));
        this.l = typedArrayObtainStyledAttributes.getBoolean(11, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(5, true);
        if (this.b != z) {
            this.b = z;
            if (this.N != null) {
                y();
            }
            I((this.b && this.F == 6) ? 3 : this.F);
            M();
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.a = typedArrayObtainStyledAttributes.getInt(9, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(6, 0.5f);
        if (f > BitmapDescriptorFactory.HUE_RED && f < 1.0f) {
            this.z = f;
            if (this.N != null) {
                this.y = (int) ((1.0f - f) * this.M);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(4);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i2 = typedValuePeekValue2.data;
                if (i2 >= 0) {
                    this.w = i2;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
                if (dimensionPixelOffset >= 0) {
                    this.w = dimensionPixelOffset;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.m = typedArrayObtainStyledAttributes.getBoolean(12, false);
            this.n = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.o = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.p = typedArrayObtainStyledAttributes.getBoolean(15, true);
            typedArrayObtainStyledAttributes.recycle();
            this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
