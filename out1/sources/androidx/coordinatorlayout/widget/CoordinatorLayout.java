package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.h;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.c0;
import androidx.core.view.d0;
import androidx.core.view.d1;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.o;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CoordinatorLayout extends ViewGroup implements c0, d0 {
    static final Class<?>[] CONSTRUCTOR_PARAMS;
    static final int EVENT_NESTED_SCROLL = 1;
    static final int EVENT_PRE_DRAW = 0;
    static final int EVENT_VIEW_REMOVED = 2;
    static final String TAG = "CoordinatorLayout";
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR;
    static final String WIDGET_PACKAGE_NAME;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final androidx.core.util.f f1617r;
    static final ThreadLocal<Map<String, Constructor<Behavior>>> sConstructors;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.coordinatorlayout.widget.a<View> f1619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f1625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f1626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f1628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WindowInsetsCompat f1630m;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1631n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f1632o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f1633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final f0 f1634q;

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        public boolean a(@NonNull View view, @NonNull Rect rect) {
            return false;
        }

        public boolean b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
            return false;
        }

        public void c(@NonNull d dVar) {
        }

        public boolean d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
            return false;
        }

        public void f() {
        }

        public boolean g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
            return false;
        }

        public boolean i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            return false;
        }

        public boolean j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, float f10, float f11, boolean z10) {
            return false;
        }

        public boolean k(@NonNull View view) {
            return false;
        }

        @Deprecated
        public void l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        }

        public void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
            if (i12 == 0) {
                l(coordinatorLayout, v10, view, i10, i11, iArr);
            }
        }

        @Deprecated
        public void n(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13) {
        }

        @Deprecated
        public void o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                n(coordinatorLayout, v10, view, i10, i11, i12, i13);
            }
        }

        public void p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            o(coordinatorLayout, v10, view, i10, i11, i12, i13, i14);
        }

        public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Rect rect, boolean z10) {
            return false;
        }

        @Nullable
        public Parcelable s(@NonNull View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10) {
            return false;
        }

        public boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
            if (i11 == 0) {
                return t(coordinatorLayout, v10, view, view2, i10);
            }
            return false;
        }

        @Deprecated
        public void v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
        }

        public void w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10) {
            if (i10 == 0) {
                v(coordinatorLayout, v10, view);
            }
        }

        public boolean x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        public void e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        }

        public void r(@NonNull View view, @NonNull Parcelable parcelable) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class<? extends Behavior> value();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface DispatchChangeEvent {
    }

    public class a implements g0 {
        public a() {
        }

        @Override // androidx.core.view.g0
        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.setWindowInsets(windowInsetsCompat);
        }
    }

    public interface b {
        @NonNull
        Behavior getBehavior();
    }

    public class c implements ViewGroup.OnHierarchyChangeListener {
        public c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.mOnHierarchyChangeListener;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.onChildViewsChanged(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.mOnHierarchyChangeListener;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public class e implements ViewTreeObserver.OnPreDrawListener {
        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.onChildViewsChanged(0);
            return true;
        }
    }

    public static class f implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            float fM = ViewCompat.i.m(view);
            float fM2 = ViewCompat.i.m(view2);
            if (fM > fM2) {
                return -1;
            }
            return fM < fM2 ? 1 : 0;
        }
    }

    static {
        Package r1 = CoordinatorLayout.class.getPackage();
        WIDGET_PACKAGE_NAME = r1 != null ? r1.getName() : null;
        TOP_SORTED_CHILDREN_COMPARATOR = new f();
        CONSTRUCTOR_PARAMS = new Class[]{Context.class, AttributeSet.class};
        sConstructors = new ThreadLocal<>();
        f1617r = new androidx.core.util.f(12);
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public static Rect a() {
        Rect rect = (Rect) f1617r.acquire();
        return rect == null ? new Rect() : rect;
    }

    public static void c(int i10, Rect rect, Rect rect2, d dVar, int i11, int i12) {
        int iWidth;
        int iHeight;
        int i13 = dVar.f1639c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = dVar.f1640d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        if (i17 != 1) {
            iWidth = i17 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i18 != 16) {
            iHeight = i18 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i15 == 1) {
            iWidth -= i11 / 2;
        } else if (i15 != 5) {
            iWidth -= i11;
        }
        if (i16 == 16) {
            iHeight -= i12 / 2;
        } else if (i16 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    public static void g(@NonNull Rect rect) {
        rect.setEmpty();
        f1617r.a(rect);
    }

    public static void i(int i10, View view) {
        d dVar = (d) view.getLayoutParams();
        int i11 = dVar.f1645i;
        if (i11 != i10) {
            ViewCompat.i(i10 - i11, view);
            dVar.f1645i = i10;
        }
    }

    public static void j(int i10, View view) {
        d dVar = (d) view.getLayoutParams();
        int i11 = dVar.f1646j;
        if (i11 != i10) {
            ViewCompat.j(i10 - i11, view);
            dVar.f1646j = i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Behavior parseBehavior(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = WIDGET_PACKAGE_NAME;
            if (!TextUtils.isEmpty(str2)) {
                str = ah1.e.a('.', str2, str);
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<Behavior>>> threadLocal = sConstructors;
            Map<String, Constructor<Behavior>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException(android.taobao.windvane.embed.a.c("Could not inflate Behavior subclass ", str), e10);
        }
    }

    public void addPreDrawListener() {
        if (this.f1624g) {
            if (this.f1628k == null) {
                this.f1628k = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1628k);
        }
        this.f1629l = true;
    }

    public final void b(d dVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    public final boolean d(Behavior behavior, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return behavior.g(this, view, motionEvent);
        }
        if (i10 == 1) {
            return behavior.x(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    public void dispatchDependentViewsChanged(@NonNull View view) {
        ArrayList<View> arrayList = this.f1619b.f1655b.get(view);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View view2 = arrayList.get(i10);
            Behavior behavior = ((d) view2.getLayoutParams()).f1637a;
            if (behavior != null) {
                behavior.d(this, view2, view);
            }
        }
    }

    public boolean doViewsOverlap(@NonNull View view, @NonNull View view2) {
        boolean z10 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect rectA = a();
        getChildRect(view, view.getParent() != this, rectA);
        Rect rectA2 = a();
        getChildRect(view2, view2.getParent() != this, rectA2);
        try {
            if (rectA.left <= rectA2.right && rectA.top <= rectA2.bottom && rectA.right >= rectA2.left && rectA.bottom >= rectA2.top) {
                z10 = true;
            }
            return z10;
        } finally {
            g(rectA);
            g(rectA2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Behavior behavior = ((d) view.getLayoutParams()).f1637a;
        if (behavior != null) {
            behavior.getClass();
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1632o;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final boolean e(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1620c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        Comparator<View> comparator = TOP_SORTED_CHILDREN_COMPARATOR;
        if (comparator != null) {
            Collections.sort(arrayList, comparator);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zD = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) arrayList.get(i12);
            Behavior behavior = ((d) view.getLayoutParams()).f1637a;
            if (zD && actionMasked != 0) {
                if (behavior != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    d(behavior, view, motionEventObtain, i10);
                }
            } else if (!zD && behavior != null && (zD = d(behavior, view, motionEvent, i10))) {
                this.f1626i = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i13 = 0; i13 < i12; i13++) {
                        View view2 = (View) arrayList.get(i13);
                        Behavior behavior2 = ((d) view2.getLayoutParams()).f1637a;
                        if (behavior2 != null) {
                            if (motionEventObtain == null) {
                                motionEventObtain = MotionEvent.obtain(motionEvent);
                                motionEventObtain.setAction(3);
                            }
                            d(behavior2, view2, motionEventObtain, i10);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zD;
    }

    public void ensurePreDrawListener() {
        int childCount = getChildCount();
        boolean z10 = false;
        loop0: for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            h<View, ArrayList<View>> hVar = this.f1619b.f1655b;
            int size = hVar.size();
            for (int i11 = 0; i11 < size; i11++) {
                ArrayList<View> arrayListValueAt = hVar.valueAt(i11);
                if (arrayListValueAt != null && arrayListValueAt.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
        }
        if (z10 != this.f1629l) {
            if (z10) {
                addPreDrawListener();
            } else {
                removePreDrawListener();
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v4 android.view.View
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final void f() {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.f():void");
    }

    public void getChildRect(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            getDescendantRect(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @NonNull
    public List<View> getDependencies(@NonNull View view) {
        h<View, ArrayList<View>> hVar = this.f1619b.f1655b;
        int size = hVar.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<View> arrayListValueAt = hVar.valueAt(i10);
            if (arrayListValueAt != null && arrayListValueAt.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(hVar.keyAt(i10));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @VisibleForTesting
    public final List<View> getDependencySortedChildren() {
        f();
        return Collections.unmodifiableList(this.f1618a);
    }

    @NonNull
    public List<View> getDependents(@NonNull View view) {
        ArrayList<View> arrayList = this.f1619b.f1655b.get(view);
        ArrayList arrayList2 = arrayList == null ? null : new ArrayList(arrayList);
        return arrayList2 == null ? Collections.EMPTY_LIST : arrayList2;
    }

    public void getDescendantRect(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = androidx.coordinatorlayout.widget.b.f1658a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = androidx.coordinatorlayout.widget.b.f1658a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        androidx.coordinatorlayout.widget.b.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = androidx.coordinatorlayout.widget.b.f1659b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public void getDesiredAnchoredChildRect(View view, int i10, Rect rect, Rect rect2) {
        d dVar = (d) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        c(i10, rect, rect2, dVar, measuredWidth, measuredHeight);
        b(dVar, rect2, measuredWidth, measuredHeight);
    }

    public void getLastChildRect(View view, Rect rect) {
        rect.set(((d) view.getLayoutParams()).f1652p);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f1630m;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1634q.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d getResolvedLayoutParams(View view) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.f1638b) {
            if (view instanceof b) {
                dVar.b(((b) view).getBehavior());
                dVar.f1638b = true;
                return dVar;
            }
            DefaultBehavior defaultBehavior = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                defaultBehavior = (DefaultBehavior) superclass.getAnnotation(DefaultBehavior.class);
                if (defaultBehavior != null) {
                    break;
                }
            }
            if (defaultBehavior != null) {
                try {
                    dVar.b(defaultBehavior.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    defaultBehavior.value().getName();
                }
            }
            dVar.f1638b = true;
        }
        return dVar;
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f1632o;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h() {
        View view = this.f1626i;
        if (view != null) {
            Behavior behavior = ((d) view.getLayoutParams()).f1637a;
            if (behavior != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                behavior.x(this, this.f1626i, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f1626i = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((d) getChildAt(i10).getLayoutParams()).getClass();
        }
        this.f1623f = false;
    }

    public boolean isPointInChildBounds(@NonNull View view, int i10, int i11) {
        Rect rectA = a();
        getDescendantRect(view, rectA);
        try {
            return rectA.contains(i10, i11);
        } finally {
            g(rectA);
        }
    }

    public final void k() {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (!ViewCompat.d.b(this)) {
            ViewCompat.i.u(this, null);
            return;
        }
        if (this.f1633p == null) {
            this.f1633p = new a();
        }
        ViewCompat.i.u(this, this.f1633p);
        setSystemUiVisibility(1280);
    }

    public void offsetChildToAnchor(View view, int i10) {
        Behavior behavior;
        d dVar = (d) view.getLayoutParams();
        if (dVar.f1647k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            getDescendantRect(dVar.f1647k, rectA);
            getChildRect(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            c(i10, rectA, rectA3, dVar, measuredWidth, measuredHeight);
            boolean z10 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            b(dVar, rectA3, measuredWidth, measuredHeight);
            int i11 = rectA3.left - rectA2.left;
            int i12 = rectA3.top - rectA2.top;
            if (i11 != 0) {
                ViewCompat.i(i11, view);
            }
            if (i12 != 0) {
                ViewCompat.j(i12, view);
            }
            if (z10 && (behavior = dVar.f1637a) != null) {
                behavior.d(this, view, dVar.f1647k);
            }
            rectA.setEmpty();
            androidx.core.util.f fVar = f1617r;
            fVar.a(rectA);
            rectA2.setEmpty();
            fVar.a(rectA2);
            rectA3.setEmpty();
            fVar.a(rectA3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
        if (this.f1629l) {
            if (this.f1628k == null) {
                this.f1628k = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1628k);
        }
        if (this.f1630m == null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (ViewCompat.d.b(this)) {
                ViewCompat.h.c(this);
            }
        }
        this.f1624g = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:117:0x022e  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ec A[EDGE_INSN: B:129:0x01ec->B:96:0x01ec BREAK  A[LOOP:2: B:99:0x01f6->B:118:0x0230], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v21 */
    public final void onChildViewsChanged(int i10) {
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList2;
        Behavior behavior;
        int i15;
        boolean zD;
        boolean z10;
        boolean z11;
        int width;
        int i16;
        int i17;
        int i18;
        int height;
        int i19;
        int i20;
        int i21;
        ?? r6 = 1;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int iD = ViewCompat.e.d(this);
        ArrayList arrayList3 = this.f1618a;
        int size = arrayList3.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i22 = 0;
        while (true) {
            androidx.core.util.f fVar = f1617r;
            if (i22 >= size) {
                rectA.setEmpty();
                fVar.a(rectA);
                rectA2.setEmpty();
                fVar.a(rectA2);
                rectA3.setEmpty();
                fVar.a(rectA3);
                return;
            }
            View view = (View) arrayList3.get(i22);
            d dVar = (d) view.getLayoutParams();
            if (i10 == 0 && view.getVisibility() == 8) {
                arrayList2 = arrayList3;
                i14 = size;
                i12 = i22;
            } else {
                for (int i23 = 0; i23 < i22; i23 += r6) {
                    if (dVar.f1648l == ((View) arrayList3.get(i23))) {
                        offsetChildToAnchor(view, iD);
                    }
                }
                getChildRect(view, r6, rectA2);
                if (dVar.f1643g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(dVar.f1643g, iD);
                    int i24 = absoluteGravity & 112;
                    if (i24 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i24 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i25 = absoluteGravity & 7;
                    if (i25 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i25 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (dVar.f1644h == 0 || view.getVisibility() != 0) {
                    arrayList = arrayList3;
                    i11 = size;
                    i12 = i22;
                } else {
                    WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                    if (ViewCompat.g.c(view) && view.getWidth() > 0 && view.getHeight() > 0) {
                        d dVar2 = (d) view.getLayoutParams();
                        Behavior behavior2 = dVar2.f1637a;
                        Rect rectA4 = a();
                        Rect rectA5 = a();
                        i12 = i22;
                        arrayList = arrayList3;
                        i11 = size;
                        rectA5.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (behavior2 == null || !behavior2.a(view, rectA4)) {
                            rectA4.set(rectA5);
                        } else if (!rectA5.contains(rectA4)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA4.toShortString() + " | Bounds:" + rectA5.toShortString());
                        }
                        rectA5.setEmpty();
                        fVar.a(rectA5);
                        if (rectA4.isEmpty()) {
                            rectA4.setEmpty();
                            fVar.a(rectA4);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(dVar2.f1644h, iD);
                            if ((absoluteGravity2 & 48) != 48 || (i20 = (rectA4.top - ((ViewGroup.MarginLayoutParams) dVar2).topMargin) - dVar2.f1646j) >= (i21 = rectA.top)) {
                                z10 = false;
                            } else {
                                j(i21 - i20, view);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA4.bottom) - ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin) + dVar2.f1646j) < (i19 = rectA.bottom)) {
                                j(height - i19, view);
                                z10 = true;
                            }
                            if (!z10) {
                                j(0, view);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i17 = (rectA4.left - ((ViewGroup.MarginLayoutParams) dVar2).leftMargin) - dVar2.f1645i) >= (i18 = rectA.left)) {
                                z11 = false;
                            } else {
                                i(i18 - i17, view);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA4.right) - ((ViewGroup.MarginLayoutParams) dVar2).rightMargin) + dVar2.f1645i) < (i16 = rectA.right)) {
                                i(width - i16, view);
                                z11 = true;
                            }
                            if (!z11) {
                                i(0, view);
                            }
                            rectA4.setEmpty();
                            fVar.a(rectA4);
                        }
                    } else {
                        arrayList = arrayList3;
                        i11 = size;
                        i12 = i22;
                    }
                }
                if (i10 == 2) {
                    i13 = i12 + 1;
                    i14 = i11;
                    while (true) {
                        arrayList2 = arrayList;
                        if (i13 < i14) {
                            break;
                            break;
                        }
                        View view2 = (View) arrayList2.get(i13);
                        d dVar3 = (d) view2.getLayoutParams();
                        behavior = dVar3.f1637a;
                        i15 = behavior == null ? 1 : 1;
                        i13 += i15;
                        arrayList = arrayList2;
                    }
                } else {
                    getLastChildRect(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        recordLastChildRect(view, rectA2);
                        i13 = i12 + 1;
                        i14 = i11;
                        while (true) {
                            arrayList2 = arrayList;
                            if (i13 < i14) {
                                break;
                            }
                            View view3 = (View) arrayList2.get(i13);
                            d dVar4 = (d) view3.getLayoutParams();
                            behavior = dVar4.f1637a;
                            if (behavior == null && behavior.b(this, view3, view)) {
                                if (i10 == 0 && dVar4.f1651o) {
                                    dVar4.f1651o = false;
                                } else {
                                    if (i10 != 2) {
                                        zD = behavior.d(this, view3, view);
                                    } else {
                                        behavior.e(this, view);
                                        zD = true;
                                    }
                                    i15 = 1;
                                    if (i10 == 1) {
                                        dVar4.f1651o = zD;
                                    }
                                }
                                i13 += i15;
                                arrayList = arrayList2;
                            }
                            i13 += i15;
                            arrayList = arrayList2;
                        }
                    } else {
                        arrayList2 = arrayList;
                        i14 = i11;
                    }
                }
            }
            i22 = i12 + 1;
            size = i14;
            arrayList3 = arrayList2;
            r6 = 1;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
        if (this.f1629l && this.f1628k != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1628k);
        }
        View view = this.f1627j;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1624g = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1631n || this.f1632o == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f1630m;
        int iD = windowInsetsCompat != null ? windowInsetsCompat.d() : 0;
        if (iD > 0) {
            this.f1632o.setBounds(0, 0, getWidth(), iD);
            this.f1632o.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            h();
        }
        boolean zE = e(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zE;
        }
        this.f1626i = null;
        h();
        return zE;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Behavior behavior;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int iD = ViewCompat.e.d(this);
        ArrayList arrayList = this.f1618a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((behavior = ((d) view.getLayoutParams()).f1637a) == null || !behavior.h(this, view, iD))) {
                onLayoutChild(view, iD);
            }
        }
    }

    public void onLayoutChild(@NonNull View view, int i10) {
        int i11;
        d dVar = (d) view.getLayoutParams();
        View view2 = dVar.f1647k;
        if (view2 == null && dVar.f1642f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        androidx.core.util.f fVar = f1617r;
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                getDescendantRect(view2, rectA);
                getDesiredAnchoredChildRect(view, i10, rectA, rectA2);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                fVar.a(rectA);
                rectA2.setEmpty();
                fVar.a(rectA2);
            }
        }
        int i12 = dVar.f1641e;
        if (i12 < 0) {
            d dVar2 = (d) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar2).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar2).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar2).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin);
            if (this.f1630m != null) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                if (ViewCompat.d.b(this) && !ViewCompat.d.b(view)) {
                    rectA3.left = this.f1630m.b() + rectA3.left;
                    rectA3.top = this.f1630m.d() + rectA3.top;
                    rectA3.right -= this.f1630m.c();
                    rectA3.bottom -= this.f1630m.a();
                }
            }
            Rect rectA4 = a();
            int i13 = dVar2.f1639c;
            if ((i13 & 7) == 0) {
                i13 |= 8388611;
            }
            if ((i13 & 112) == 0) {
                i13 |= 48;
            }
            o.b(i13, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i10);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            fVar.a(rectA3);
            rectA4.setEmpty();
            fVar.a(rectA4);
            return;
        }
        d dVar3 = (d) view.getLayoutParams();
        int i14 = dVar3.f1639c;
        if (i14 == 0) {
            i14 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i10 == 1) {
            i12 = width - i12;
        }
        int[] iArr = this.f1625h;
        int i17 = 0;
        if (iArr != null && i12 >= 0 && i12 < iArr.length) {
            i11 = iArr[i12];
        } else {
            toString();
            i11 = 0;
        }
        int i18 = i11 - measuredWidth;
        if (i15 == 1) {
            i18 += measuredWidth / 2;
        } else if (i15 == 5) {
            i18 += measuredWidth;
        }
        if (i16 == 16) {
            i17 = measuredHeight / 2;
        } else if (i16 == 80) {
            i17 = measuredHeight;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar3).leftMargin, Math.min(i18, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) dVar3).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar3).topMargin, Math.min(i17, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x013c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        ArrayList arrayList;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behavior;
        int i13;
        View view;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean zI;
        int i20;
        int i21;
        int absoluteGravity;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.f();
        coordinatorLayout.ensurePreDrawListener();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int iD = ViewCompat.e.d(coordinatorLayout);
        boolean z10 = iD == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i22 = paddingLeft + paddingRight;
        int i23 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f1630m != null && ViewCompat.d.b(coordinatorLayout);
        ArrayList arrayList2 = coordinatorLayout.f1618a;
        int size3 = arrayList2.size();
        int i24 = 0;
        int iCombineMeasuredStates = 0;
        while (i24 < size3) {
            View view2 = (View) arrayList2.get(i24);
            int i25 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList2;
                i14 = size3;
                i17 = paddingLeft;
                i15 = paddingRight;
                suggestedMinimumWidth = i25;
                i19 = i24;
            } else {
                d dVar = (d) view2.getLayoutParams();
                int i26 = dVar.f1641e;
                if (i26 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                    arrayList = arrayList2;
                } else {
                    i12 = suggestedMinimumHeight;
                    int[] iArr = coordinatorLayout.f1625h;
                    if (iArr == null) {
                        coordinatorLayout.toString();
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        if (i26 < 0 || i26 >= iArr.length) {
                            coordinatorLayout.toString();
                        } else {
                            i20 = iArr[i26];
                        }
                        i21 = dVar.f1639c;
                        if (i21 == 0) {
                            i21 = 8388661;
                        }
                        absoluteGravity = Gravity.getAbsoluteGravity(i21, iD) & 7;
                        if ((absoluteGravity != 3 && !z10) || (absoluteGravity == 5 && z10)) {
                            iMax = Math.max(0, (size - paddingRight) - i20);
                        } else if ((absoluteGravity != 5 && !z10) || (absoluteGravity == 3 && z10)) {
                            iMax = Math.max(0, i20 - paddingLeft);
                        }
                        if (z11 || ViewCompat.d.b(view2)) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iC = coordinatorLayout.f1630m.c() + coordinatorLayout.f1630m.b();
                            int iA = coordinatorLayout.f1630m.a() + coordinatorLayout.f1630m.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        behavior = dVar.f1637a;
                        if (behavior != null) {
                            int i27 = iMax;
                            int i28 = iMakeMeasureSpec;
                            i14 = size3;
                            i15 = paddingRight;
                            i16 = i12;
                            i17 = paddingLeft;
                            i18 = i25;
                            i19 = i24;
                            int i29 = iMakeMeasureSpec2;
                            zI = behavior.i(this, view2, i28, i27, i29);
                            view = view2;
                            iMakeMeasureSpec = i28;
                            iMax = i27;
                            i13 = i29;
                            if (zI) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                            int iMax3 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            int i30 = size3;
                            i13 = iMakeMeasureSpec2;
                            view = view2;
                            i14 = i30;
                            i15 = paddingRight;
                            i16 = i12;
                            i17 = paddingLeft;
                            i18 = i25;
                            i19 = i24;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.onMeasureChild(view, iMakeMeasureSpec, iMax, i13, 0);
                        int iMax4 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                        int iMax5 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    }
                    i20 = 0;
                    i21 = dVar.f1639c;
                    if (i21 == 0) {
                        i21 = 8388661;
                    }
                    absoluteGravity = Gravity.getAbsoluteGravity(i21, iD) & 7;
                    if (absoluteGravity != 3) {
                        if (absoluteGravity != 5) {
                        }
                    } else if (absoluteGravity != 5) {
                    }
                    if (z11) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    behavior = dVar.f1637a;
                    if (behavior != null) {
                        int i210 = iMax;
                        int i211 = iMakeMeasureSpec;
                        i14 = size3;
                        i15 = paddingRight;
                        i16 = i12;
                        i17 = paddingLeft;
                        i18 = i25;
                        i19 = i24;
                        int i212 = iMakeMeasureSpec2;
                        zI = behavior.i(this, view2, i211, i210, i212);
                        view = view2;
                        iMakeMeasureSpec = i211;
                        iMax = i210;
                        i13 = i212;
                        if (zI) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                        int iMax7 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        int i31 = size3;
                        i13 = iMakeMeasureSpec2;
                        view = view2;
                        i14 = i31;
                        i15 = paddingRight;
                        i16 = i12;
                        i17 = paddingLeft;
                        i18 = i25;
                        i19 = i24;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.onMeasureChild(view, iMakeMeasureSpec, iMax, i13, 0);
                    int iMax8 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int iMax9 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                iMax = 0;
                if (z11) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                behavior = dVar.f1637a;
                if (behavior != null) {
                    int i213 = iMax;
                    int i214 = iMakeMeasureSpec;
                    i14 = size3;
                    i15 = paddingRight;
                    i16 = i12;
                    i17 = paddingLeft;
                    i18 = i25;
                    i19 = i24;
                    int i215 = iMakeMeasureSpec2;
                    zI = behavior.i(this, view2, i214, i213, i215);
                    view = view2;
                    iMakeMeasureSpec = i214;
                    iMax = i213;
                    i13 = i215;
                    if (zI) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int iMax11 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    int i32 = size3;
                    i13 = iMakeMeasureSpec2;
                    view = view2;
                    i14 = i32;
                    i15 = paddingRight;
                    i16 = i12;
                    i17 = paddingLeft;
                    i18 = i25;
                    i19 = i24;
                }
                coordinatorLayout = this;
                coordinatorLayout.onMeasureChild(view, iMakeMeasureSpec, iMax, i13, 0);
                int iMax12 = Math.max(i18, view.getMeasuredWidth() + i22 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                int iMax13 = Math.max(i16, view.getMeasuredHeight() + i23 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i24 = i19 + 1;
            size3 = i14;
            paddingLeft = i17;
            arrayList2 = arrayList;
            paddingRight = i15;
        }
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(suggestedMinimumHeight, i11, iCombineMeasuredStates << 16));
    }

    public void onMeasureChild(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        Behavior behavior;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zJ = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(0) && (behavior = dVar.f1637a) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zJ |= behavior.j(this, childAt, view2, f12, f13, z11);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        if (zJ) {
            onChildViewsChanged(1);
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean zK = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(0) && (behavior = dVar.f1637a) != null) {
                    zK |= behavior.k(view);
                }
            }
        }
        return zK;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    @Override // androidx.core.view.c0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        f0 f0Var = this.f1634q;
        if (i11 == 1) {
            f0Var.f1954b = i10;
        } else {
            f0Var.f1953a = i10;
        }
        this.f1627j = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((d) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        SparseArray<Parcelable> sparseArray = savedState.behaviorStates;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            Behavior behavior = getResolvedLayoutParams(childAt).f1637a;
            if (id != -1 && behavior != null && (parcelable2 = sparseArray.get(id)) != null) {
                behavior.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            Behavior behavior = ((d) childAt.getLayoutParams()).f1637a;
            if (id != -1 && behavior != null && (parcelableS = behavior.s(childAt)) != null) {
                sparseArray.append(id, parcelableS);
            }
        }
        savedState.behaviorStates = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // androidx.core.view.c0
    public void onStopNestedScroll(View view, int i10) {
        f0 f0Var = this.f1634q;
        if (i10 == 1) {
            f0Var.f1954b = 0;
        } else {
            f0Var.f1953a = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.a(i10)) {
                Behavior behavior = dVar.f1637a;
                if (behavior != null) {
                    behavior.w(this, childAt, view, i10);
                }
                if (i10 == 0) {
                    dVar.f1649m = false;
                } else if (i10 == 1) {
                    dVar.f1650n = false;
                }
                dVar.f1651o = false;
            }
        }
        this.f1627j = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zE;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f1626i;
        boolean z10 = false;
        if (view != null) {
            Behavior behavior = ((d) view.getLayoutParams()).f1637a;
            zE = behavior != null ? behavior.x(this, this.f1626i, motionEvent) : false;
        } else {
            zE = e(motionEvent, 1);
            if (actionMasked != 0 && zE) {
                z10 = true;
            }
        }
        if (this.f1626i == null || actionMasked == 3) {
            zE |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zE;
        }
        this.f1626i = null;
        h();
        return zE;
    }

    public void recordLastChildRect(View view, Rect rect) {
        ((d) view.getLayoutParams()).f1652p.set(rect);
    }

    public void removePreDrawListener() {
        if (this.f1624g && this.f1628k != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1628k);
        }
        this.f1629l = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        Behavior behavior = ((d) view.getLayoutParams()).f1637a;
        if (behavior == null || !behavior.q(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f1623f) {
            return;
        }
        if (this.f1626i == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                Behavior behavior = ((d) childAt.getLayoutParams()).f1637a;
                if (behavior != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    behavior.g(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        h();
        this.f1623f = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        k();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mOnHierarchyChangeListener = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1632o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1632o = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1632o.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1632o;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                p1.a.c(drawable3, ViewCompat.e.d(this));
                this.f1632o.setVisible(getVisibility() == 0, false);
                this.f1632o.setCallback(this);
            }
            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
            ViewCompat.d.k(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i10) {
        setStatusBarBackground(i10 != 0 ? ContextCompat.c.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1632o;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f1632o.setVisible(z10, false);
    }

    public final WindowInsetsCompat setWindowInsets(WindowInsetsCompat windowInsetsCompat) {
        if (!androidx.core.util.b.a(this.f1630m, windowInsetsCompat)) {
            this.f1630m = windowInsetsCompat;
            boolean z10 = windowInsetsCompat != null && windowInsetsCompat.d() > 0;
            this.f1631n = z10;
            setWillNotDraw(!z10 && getBackground() == null);
            if (!windowInsetsCompat.f1911a.m()) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                    if (ViewCompat.d.b(childAt) && ((d) childAt.getLayoutParams()).f1637a != null && windowInsetsCompat.f1911a.m()) {
                        break;
                    }
                }
            }
            requestLayout();
        }
        return windowInsetsCompat;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1632o;
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969013);
    }

    @Override // android.view.ViewGroup
    public d generateDefaultLayoutParams() {
        return new d();
    }

    @Override // androidx.core.view.c0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(i12) && (behavior = dVar.f1637a) != null) {
                    int[] iArr2 = this.f1621d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.m(this, childAt, view, i10, i11, iArr2, i12);
                    iMax = i10 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            onChildViewsChanged(1);
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f1622e);
    }

    @Override // androidx.core.view.c0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                Behavior behavior = dVar.f1637a;
                if (behavior != null) {
                    boolean zU = behavior.u(this, childAt, view, view2, i10, i11);
                    z10 |= zU;
                    if (i11 == 0) {
                        dVar.f1649m = zU;
                    } else if (i11 == 1) {
                        dVar.f1650n = zU;
                    }
                } else if (i11 == 0) {
                    dVar.f1649m = false;
                } else if (i11 == 1) {
                    dVar.f1650n = false;
                }
            }
        }
        return z10;
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        Context context2;
        CoordinatorLayout coordinatorLayout;
        super(context, attributeSet, i10);
        this.f1618a = new ArrayList();
        this.f1619b = new androidx.coordinatorlayout.widget.a<>();
        this.f1620c = new ArrayList();
        this.f1621d = new int[2];
        this.f1622e = new int[2];
        this.f1634q = new f0();
        int[] iArr = com.aliexpress.app.d.m0;
        if (i10 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 2131953007);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            ViewCompat.o(coordinatorLayout, context2, iArr, attributeSet, typedArray, 0, 2131953007);
        } else {
            context2 = context;
            coordinatorLayout = this;
            ViewCompat.o(coordinatorLayout, context2, iArr, attributeSet, typedArray, i10, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f1625h = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = coordinatorLayout.f1625h;
                iArr2[i11] = (int) (iArr2[i11] * f10);
            }
        }
        coordinatorLayout.f1632o = typedArray.getDrawable(1);
        typedArray.recycle();
        k();
        super.setOnHierarchyChangeListener(new c());
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.d.c(this) == 0) {
            ViewCompat.d.s(this, 1);
        }
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // androidx.core.view.d0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        Behavior behavior;
        int iMin;
        int iMin2;
        int childCount = getChildCount();
        boolean z10 = false;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(i14) && (behavior = dVar.f1637a) != null) {
                    int[] iArr2 = this.f1621d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behavior.p(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    if (i12 > 0) {
                        iMin = Math.max(i15, iArr2[0]);
                    } else {
                        iMin = Math.min(i15, iArr2[0]);
                    }
                    i15 = iMin;
                    if (i13 > 0) {
                        iMin2 = Math.max(i16, iArr2[1]);
                    } else {
                        iMin2 = Math.min(i16, iArr2[1]);
                    }
                    i16 = iMin2;
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i15;
        iArr[1] = iArr[1] + i16;
        if (z10) {
            onChildViewsChanged(1);
        }
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof d) {
            return new d((d) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new d(layoutParams);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        SparseArray<Parcelable> behaviorStates;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.behaviorStates = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.behaviorStates.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.behaviorStates;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.behaviorStates.keyAt(i11);
                parcelableArr[i11] = this.behaviorStates.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class d extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Behavior f1637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f1642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1643g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1645i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1646j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f1647k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View f1648l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f1649m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1650n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f1651o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final Rect f1652p;

        public d() {
            super(-2, -2);
            this.f1638b = false;
            this.f1639c = 0;
            this.f1640d = 0;
            this.f1641e = -1;
            this.f1642f = -1;
            this.f1643g = 0;
            this.f1644h = 0;
            this.f1652p = new Rect();
        }

        public final boolean a(int i10) {
            if (i10 == 0) {
                return this.f1649m;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f1650n;
        }

        public final void b(@Nullable Behavior behavior) {
            Behavior behavior2 = this.f1637a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.f();
                }
                this.f1637a = behavior;
                this.f1638b = true;
                if (behavior != null) {
                    behavior.c(this);
                }
            }
        }

        public d(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1638b = false;
            this.f1639c = 0;
            this.f1640d = 0;
            this.f1641e = -1;
            this.f1642f = -1;
            this.f1643g = 0;
            this.f1644h = 0;
            this.f1652p = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.n0);
            this.f1639c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f1642f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f1640d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f1641e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f1643g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f1644h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f1638b = zHasValue;
            if (zHasValue) {
                this.f1637a = CoordinatorLayout.parseBehavior(context, attributeSet, typedArrayObtainStyledAttributes.getString(3));
            }
            typedArrayObtainStyledAttributes.recycle();
            Behavior behavior = this.f1637a;
            if (behavior != null) {
                behavior.c(this);
            }
        }

        public d(d dVar) {
            super((ViewGroup.MarginLayoutParams) dVar);
            this.f1638b = false;
            this.f1639c = 0;
            this.f1640d = 0;
            this.f1641e = -1;
            this.f1642f = -1;
            this.f1643g = 0;
            this.f1644h = 0;
            this.f1652p = new Rect();
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1638b = false;
            this.f1639c = 0;
            this.f1640d = 0;
            this.f1641e = -1;
            this.f1642f = -1;
            this.f1643g = 0;
            this.f1644h = 0;
            this.f1652p = new Rect();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1638b = false;
            this.f1639c = 0;
            this.f1640d = 0;
            this.f1641e = -1;
            this.f1642f = -1;
            this.f1643g = 0;
            this.f1644h = 0;
            this.f1652p = new Rect();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }
}
