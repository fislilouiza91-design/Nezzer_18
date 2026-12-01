package androidx.core.view;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class ViewCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, d1> f1889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f1890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f1891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f1892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ThreadLocal<Rect> f1893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f1894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n0 f1895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1896h;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusRealDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface FocusRelativeDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface NestedScrollType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollAxis {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollIndicators {
    }

    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakHashMap<View, Boolean> f1897a = new WeakHashMap<>();

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi(19)
        public final void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                WeakHashMap<View, Boolean> weakHashMap = this.f1897a;
                for (Map.Entry<View, Boolean> entry : weakHashMap.entrySet()) {
                    View key = entry.getKey();
                    boolean zBooleanValue = entry.getValue().booleanValue();
                    boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
                    if (zBooleanValue != z10) {
                        ViewCompat.h(z10 ? 16 : 32, key);
                        weakHashMap.put(key, Boolean.valueOf(z10));
                    }
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @RequiresApi(19)
        public final void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f1899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1901d;

        public b(int i10, Class<T> cls, int i11, int i12) {
            this.f1898a = i10;
            this.f1899b = cls;
            this.f1901d = i11;
            this.f1900c = i12;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t7);

        /* JADX WARN: Multi-variable type inference failed */
        public final void c(View view, T t7) {
            Object tag;
            androidx.core.view.a aVar;
            if (Build.VERSION.SDK_INT >= this.f1900c) {
                b(view, t7);
                return;
            }
            if (Build.VERSION.SDK_INT >= this.f1900c) {
                tag = a(view);
            } else {
                tag = view.getTag(this.f1898a);
                if (!this.f1899b.isInstance(tag)) {
                    tag = null;
                }
            }
            if (d(tag, t7)) {
                View.AccessibilityDelegate accessibilityDelegateD = ViewCompat.d(view);
                if (accessibilityDelegateD == null) {
                    aVar = null;
                } else {
                    aVar = accessibilityDelegateD instanceof androidx.core.view.a.C0016a ? ((androidx.core.view.a.C0016a) accessibilityDelegateD).f1942a : new androidx.core.view.a(accessibilityDelegateD);
                }
                if (aVar == null) {
                    aVar = new androidx.core.view.a();
                }
                ViewCompat.p(view, aVar);
                view.setTag(this.f1898a, t7);
                ViewCompat.h(this.f1901d, view);
            }
        }

        public abstract boolean d(T t7, T t10);
    }

    @RequiresApi(15)
    public static class c {
        @DoNotInline
        public static boolean a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    @RequiresApi(16)
    public static class d {
        @DoNotInline
        public static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        @DoNotInline
        public static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        @DoNotInline
        public static int c(View view) {
            return view.getImportantForAccessibility();
        }

        @DoNotInline
        public static int d(View view) {
            return view.getMinimumHeight();
        }

        @DoNotInline
        public static int e(View view) {
            return view.getMinimumWidth();
        }

        @DoNotInline
        public static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        @DoNotInline
        public static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        @DoNotInline
        public static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        @DoNotInline
        public static boolean i(View view) {
            return view.hasTransientState();
        }

        @DoNotInline
        public static boolean j(View view, int i10, Bundle bundle) {
            return view.performAccessibilityAction(i10, bundle);
        }

        @DoNotInline
        public static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        @DoNotInline
        public static void l(View view, int i10, int i11, int i12, int i13) {
            view.postInvalidateOnAnimation(i10, i11, i12, i13);
        }

        @DoNotInline
        public static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        @DoNotInline
        public static void n(View view, Runnable runnable, long j10) {
            view.postOnAnimationDelayed(runnable, j10);
        }

        @DoNotInline
        public static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        @DoNotInline
        public static void p(View view) {
            view.requestFitSystemWindows();
        }

        @DoNotInline
        public static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        @DoNotInline
        public static void r(View view, boolean z10) {
            view.setHasTransientState(z10);
        }

        @DoNotInline
        public static void s(View view, int i10) {
            view.setImportantForAccessibility(i10);
        }
    }

    @RequiresApi(JSONToken.COLON)
    public static class e {
        @DoNotInline
        public static int a() {
            return View.generateViewId();
        }

        @DoNotInline
        public static Display b(@NonNull View view) {
            return view.getDisplay();
        }

        @DoNotInline
        public static int c(View view) {
            return view.getLabelFor();
        }

        @DoNotInline
        public static int d(View view) {
            return view.getLayoutDirection();
        }

        @DoNotInline
        public static int e(View view) {
            return view.getPaddingEnd();
        }

        @DoNotInline
        public static int f(View view) {
            return view.getPaddingStart();
        }

        @DoNotInline
        public static boolean g(View view) {
            return view.isPaddingRelative();
        }

        @DoNotInline
        public static void h(View view, int i10) {
            view.setLabelFor(i10);
        }

        @DoNotInline
        public static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        @DoNotInline
        public static void j(View view, int i10) {
            view.setLayoutDirection(i10);
        }

        @DoNotInline
        public static void k(View view, int i10, int i11, int i12, int i13) {
            view.setPaddingRelative(i10, i11, i12, i13);
        }
    }

    @RequiresApi(18)
    public static class f {
        @DoNotInline
        public static Rect a(@NonNull View view) {
            return view.getClipBounds();
        }

        @DoNotInline
        public static boolean b(@NonNull View view) {
            return view.isInLayout();
        }

        @DoNotInline
        public static void c(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    @RequiresApi(19)
    public static class g {
        @DoNotInline
        public static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        @DoNotInline
        public static boolean b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        @DoNotInline
        public static boolean c(@NonNull View view) {
            return view.isLaidOut();
        }

        @DoNotInline
        public static boolean d(@NonNull View view) {
            return view.isLayoutDirectionResolved();
        }

        @DoNotInline
        public static void e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i10);
        }

        @DoNotInline
        public static void f(View view, int i10) {
            view.setAccessibilityLiveRegion(i10);
        }

        @DoNotInline
        public static void g(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setContentChangeTypes(i10);
        }
    }

    @RequiresApi(20)
    public static class h {
        @DoNotInline
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        public static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        public static void c(View view) {
            view.requestApplyInsets();
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class i {

        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public WindowInsetsCompat f1902a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f1903b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g0 f1904c;

            public a(View view, g0 g0Var) {
                this.f1903b = view;
                this.f1904c = g0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat windowInsetsCompatH = WindowInsetsCompat.h(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                g0 g0Var = this.f1904c;
                if (i10 < 30) {
                    i.a(windowInsets, this.f1903b);
                    if (windowInsetsCompatH.equals(this.f1902a)) {
                        return g0Var.onApplyWindowInsets(view, windowInsetsCompatH).g();
                    }
                }
                this.f1902a = windowInsetsCompatH;
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = g0Var.onApplyWindowInsets(view, windowInsetsCompatH);
                if (i10 >= 30) {
                    return windowInsetsCompatOnApplyWindowInsets.g();
                }
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                h.c(view);
                return windowInsetsCompatOnApplyWindowInsets.g();
            }
        }

        @DoNotInline
        public static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131366725);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @DoNotInline
        public static WindowInsetsCompat b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets windowInsetsG = windowInsetsCompat.g();
            if (windowInsetsG != null) {
                return WindowInsetsCompat.h(view.computeSystemWindowInsets(windowInsetsG, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        @DoNotInline
        public static boolean c(@NonNull View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        @DoNotInline
        public static boolean d(@NonNull View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        @DoNotInline
        public static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        @DoNotInline
        public static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        @DoNotInline
        public static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        @DoNotInline
        public static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        @DoNotInline
        public static float i(View view) {
            return view.getElevation();
        }

        @Nullable
        @DoNotInline
        public static WindowInsetsCompat j(@NonNull View view) {
            WindowInsetsCompat.e cVar;
            if (!WindowInsetsCompat.a.f1915d || !view.isAttachedToWindow()) {
                return null;
            }
            try {
                Object obj = WindowInsetsCompat.a.f1912a.get(view.getRootView());
                if (obj == null) {
                    return null;
                }
                Rect rect = (Rect) WindowInsetsCompat.a.f1913b.get(obj);
                Rect rect2 = (Rect) WindowInsetsCompat.a.f1914c.get(obj);
                if (rect == null || rect2 == null) {
                    return null;
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    cVar = new WindowInsetsCompat.d();
                } else {
                    cVar = i10 >= 29 ? new WindowInsetsCompat.c() : new WindowInsetsCompat.b();
                }
                cVar.e(o1.b.b(rect.left, rect.top, rect.right, rect.bottom));
                cVar.g(o1.b.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                WindowInsetsCompat windowInsetsCompatB = cVar.b();
                windowInsetsCompatB.f1911a.p(windowInsetsCompatB);
                windowInsetsCompatB.f1911a.d(view.getRootView());
                return windowInsetsCompatB;
            } catch (IllegalAccessException e10) {
                e10.getMessage();
                return null;
            }
        }

        @DoNotInline
        public static String k(View view) {
            return view.getTransitionName();
        }

        @DoNotInline
        public static float l(View view) {
            return view.getTranslationZ();
        }

        @DoNotInline
        public static float m(@NonNull View view) {
            return view.getZ();
        }

        @DoNotInline
        public static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        @DoNotInline
        public static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        @DoNotInline
        public static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        @DoNotInline
        public static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @DoNotInline
        public static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @DoNotInline
        public static void s(View view, float f10) {
            view.setElevation(f10);
        }

        @DoNotInline
        public static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        @DoNotInline
        public static void u(@NonNull View view, @Nullable g0 g0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(2131366707, g0Var);
            }
            if (g0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131366725));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, g0Var));
            }
        }

        @DoNotInline
        public static void v(View view, String str) {
            view.setTransitionName(str);
        }

        @DoNotInline
        public static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        @DoNotInline
        public static void x(@NonNull View view, float f10) {
            view.setZ(f10);
        }

        @DoNotInline
        public static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        @DoNotInline
        public static void z(View view) {
            view.stopNestedScroll();
        }
    }

    @RequiresApi(23)
    public static class j {
        @Nullable
        public static WindowInsetsCompat a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompatH = WindowInsetsCompat.h(rootWindowInsets, null);
            WindowInsetsCompat.k kVar = windowInsetsCompatH.f1911a;
            kVar.p(windowInsetsCompatH);
            kVar.d(view.getRootView());
            return windowInsetsCompatH;
        }

        @DoNotInline
        public static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        @DoNotInline
        public static void c(@NonNull View view, int i10) {
            view.setScrollIndicators(i10);
        }

        @DoNotInline
        public static void d(@NonNull View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    @RequiresApi(24)
    public static class k {
        @DoNotInline
        public static void a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        @DoNotInline
        public static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        @DoNotInline
        public static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        @DoNotInline
        public static void d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        @DoNotInline
        public static boolean e(@NonNull View view, @Nullable ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, @Nullable Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        @DoNotInline
        public static void f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    @RequiresApi(26)
    public static class l {
        @DoNotInline
        public static void a(@NonNull View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        @DoNotInline
        public static int b(View view) {
            return view.getImportantForAutofill();
        }

        @DoNotInline
        public static int c(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        @DoNotInline
        public static boolean d(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        @DoNotInline
        public static boolean e(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        @DoNotInline
        public static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        @DoNotInline
        public static boolean g(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        @DoNotInline
        public static View h(@NonNull View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        @DoNotInline
        public static boolean i(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        @DoNotInline
        public static void j(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        @DoNotInline
        public static void k(@NonNull View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        @DoNotInline
        public static void l(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        @DoNotInline
        public static void m(@NonNull View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        @DoNotInline
        public static void n(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        @DoNotInline
        public static void o(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    @RequiresApi(28)
    public static class m {
        @DoNotInline
        public static void a(@NonNull View view, @NonNull final r rVar) {
            androidx.collection.h hVar = (androidx.collection.h) view.getTag(2131366721);
            if (hVar == null) {
                hVar = new androidx.collection.h();
                view.setTag(2131366721, hVar);
            }
            Objects.requireNonNull(rVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.s0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return rVar.a();
                }
            };
            hVar.put(rVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @DoNotInline
        public static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @DoNotInline
        public static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        @DoNotInline
        public static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        @DoNotInline
        public static void e(@NonNull View view, @NonNull r rVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            androidx.collection.h hVar = (androidx.collection.h) view.getTag(2131366721);
            if (hVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) hVar.get(rVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @DoNotInline
        public static <T> T f(View view, int i10) {
            return (T) view.requireViewById(i10);
        }

        @DoNotInline
        public static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        @DoNotInline
        public static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @DoNotInline
        public static void i(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    @RequiresApi(29)
    public static class n {
        @DoNotInline
        public static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        @DoNotInline
        public static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        @DoNotInline
        public static void c(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        @DoNotInline
        public static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static class o {
        @DoNotInline
        public static CharSequence a(View view) {
            return view.getStateDescription();
        }

        @DoNotInline
        public static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    @RequiresApi(31)
    public static final class p {
        @Nullable
        @DoNotInline
        public static String[] a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @Nullable
        @DoNotInline
        public static ContentInfoCompat b(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
            ContentInfo contentInfoG = contentInfoCompat.f1876a.g();
            Objects.requireNonNull(contentInfoG);
            ContentInfo contentInfoA = androidx.core.view.c.a(contentInfoG);
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoA);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoA ? contentInfoCompat : new ContentInfoCompat(new ContentInfoCompat.d(contentInfoPerformReceiveContent));
        }

        @DoNotInline
        public static void c(@NonNull View view, @Nullable String[] strArr, @Nullable h0 h0Var) {
            if (h0Var == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new q(h0Var));
            }
        }
    }

    @RequiresApi(31)
    public static final class q implements OnReceiveContentListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final h0 f1905a;

        public q(@NonNull h0 h0Var) {
            this.f1905a = h0Var;
        }

        @Override // android.view.OnReceiveContentListener
        @Nullable
        public final ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            ContentInfoCompat contentInfoCompat = new ContentInfoCompat(new ContentInfoCompat.d(contentInfo));
            ContentInfoCompat contentInfoCompatA = this.f1905a.a(view, contentInfoCompat);
            if (contentInfoCompatA == null) {
                return null;
            }
            if (contentInfoCompatA == contentInfoCompat) {
                return contentInfo;
            }
            ContentInfo contentInfoG = contentInfoCompatA.f1876a.g();
            Objects.requireNonNull(contentInfoG);
            return androidx.core.view.c.a(contentInfoG);
        }
    }

    public interface r {
        boolean a();
    }

    public static class s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f1906d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public WeakHashMap<View, Boolean> f1907a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f1908b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<KeyEvent> f1909c = null;

        public static boolean b(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(2131366721);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((r) arrayList.get(size)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f1907a;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
            if (b(view, keyEvent)) {
                return view;
            }
            return null;
        }
    }

    static {
        new AtomicInteger(1);
        f1889a = null;
        f1892d = false;
        f1894f = new int[]{2131361868, 2131361869, 2131361880, 2131361891, 2131361894, 2131361895, 2131361896, 2131361897, 2131361898, 2131361899, 2131361870, 2131361871, 2131361872, 2131361873, 2131361874, 2131361875, 2131361876, 2131361877, 2131361878, 2131361879, 2131361881, 2131361882, 2131361883, 2131361884, 2131361885, 2131361886, 2131361887, 2131361888, 2131361889, 2131361890, 2131361892, 2131361893};
        f1895g = new n0();
        f1896h = new a();
    }

    @NonNull
    public static d1 a(@NonNull View view) {
        if (f1889a == null) {
            f1889a = new WeakHashMap<>();
        }
        d1 d1Var = f1889a.get(view);
        if (d1Var != null) {
            return d1Var;
        }
        d1 d1Var2 = new d1(view);
        f1889a.put(view, d1Var2);
        return d1Var2;
    }

    @NonNull
    public static WindowInsetsCompat b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsG = windowInsetsCompat.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = h.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return WindowInsetsCompat.h(windowInsetsA, view);
            }
        }
        return windowInsetsCompat;
    }

    @UiThread
    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = s.f1906d;
        s sVar = (s) view.getTag(2131366720);
        if (sVar == null) {
            sVar = new s();
            view.setTag(2131366720, sVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = sVar.f1907a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = s.f1906d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (sVar.f1907a == null) {
                            sVar.f1907a = new WeakHashMap<>();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList<WeakReference<View>> arrayList3 = s.f1906d;
                            View view2 = arrayList3.get(size).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                sVar.f1907a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    sVar.f1907a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        View viewA = sVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (sVar.f1908b == null) {
                    sVar.f1908b = new SparseArray<>();
                }
                sVar.f1908b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    @Nullable
    public static View.AccessibilityDelegate d(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return n.a(view);
        }
        if (f1892d) {
            return null;
        }
        if (f1891c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1891c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1892d = true;
                return null;
            }
        }
        try {
            Object obj = f1891c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f1892d = true;
            return null;
        }
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(2131366686);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(2131366686, arrayList2);
        return arrayList2;
    }

    public static Rect f() {
        if (f1893e == null) {
            f1893e = new ThreadLocal<>();
        }
        Rect rect = f1893e.get();
        if (rect == null) {
            rect = new Rect();
            f1893e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @Nullable
    public static String[] g(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 31 ? p.a(view) : (String[]) view.getTag(2131366709);
    }

    @RequiresApi(19)
    public static void h(int i10, View view) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i11 = Build.VERSION.SDK_INT;
            Object objB = null;
            if (i11 >= 28) {
                tag = m.b(view);
            } else {
                tag = view.getTag(2131366689);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z10 = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (g.a(view) != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                g.g(accessibilityEventObtain, i10);
                if (z10) {
                    List<CharSequence> text = accessibilityEventObtain.getText();
                    if (i11 >= 28) {
                        objB = m.b(view);
                    } else {
                        Object tag2 = view.getTag(2131366689);
                        if (CharSequence.class.isInstance(tag2)) {
                            objB = tag2;
                        }
                    }
                    text.add((CharSequence) objB);
                    if (d.c(view) == 0) {
                        d.s(view, 1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (d.c((View) parent) == 4) {
                            d.s(view, 2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        g.e(view.getParent(), view, view, i10);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            g.g(accessibilityEventObtain2, i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            List<CharSequence> text2 = accessibilityEventObtain2.getText();
            if (i11 >= 28) {
                objB = m.b(view);
            } else {
                Object tag3 = view.getTag(2131366689);
                if (CharSequence.class.isInstance(tag3)) {
                    objB = tag3;
                }
            }
            text2.add((CharSequence) objB);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void i(int i10, @NonNull View view) {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i10);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z10 = false;
        }
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            v(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                v((View) parent2);
            }
        }
        if (z10 && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    public static void j(int i10, @NonNull View view) {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i10);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z10 = false;
        }
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            v(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                v((View) parent2);
            }
        }
        if (z10 && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    @NonNull
    public static WindowInsetsCompat k(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsG = windowInsetsCompat.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = h.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return WindowInsetsCompat.h(windowInsetsB, view);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static ContentInfoCompat l(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(contentInfoCompat);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return p.b(view, contentInfoCompat);
        }
        h0 h0Var = (h0) view.getTag(2131366708);
        i0 i0Var = f1895g;
        if (h0Var == null) {
            if (view instanceof i0) {
                i0Var = (i0) view;
            }
            return i0Var.onReceiveContent(contentInfoCompat);
        }
        ContentInfoCompat contentInfoCompatA = h0Var.a(view, contentInfoCompat);
        if (contentInfoCompatA == null) {
            return null;
        }
        if (view instanceof i0) {
            i0Var = (i0) view;
        }
        return i0Var.onReceiveContent(contentInfoCompatA);
    }

    public static void m(int i10, View view) {
        ArrayList arrayListE = e(view);
        for (int i11 = 0; i11 < arrayListE.size(); i11++) {
            if (((v1.w.a) arrayListE.get(i11)).a() == i10) {
                arrayListE.remove(i11);
                return;
            }
        }
    }

    public static void n(@NonNull View view, @NonNull v1.w.a aVar, @Nullable v1.a0 a0Var) {
        androidx.core.view.a aVar2;
        v1.w.a aVar3 = new v1.w.a(null, aVar.f16562b, null, a0Var, aVar.f16563c);
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        if (accessibilityDelegateD == null) {
            aVar2 = null;
        } else {
            aVar2 = accessibilityDelegateD instanceof androidx.core.view.a.C0016a ? ((androidx.core.view.a.C0016a) accessibilityDelegateD).f1942a : new androidx.core.view.a(accessibilityDelegateD);
        }
        if (aVar2 == null) {
            aVar2 = new androidx.core.view.a();
        }
        p(view, aVar2);
        m(aVar3.a(), view);
        e(view).add(aVar3);
        h(0, view);
    }

    public static void o(@NonNull View view, @NonNull @SuppressLint({"ContextFirst"}) Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.c(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    public static void p(@NonNull View view, @Nullable androidx.core.view.a aVar) {
        if (aVar == null && (d(view) instanceof androidx.core.view.a.C0016a)) {
            aVar = new androidx.core.view.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    @UiThread
    public static void q(@NonNull View view, @Nullable CharSequence charSequence) {
        new p0(2131366689, CharSequence.class, 8, 28).c(view, charSequence);
        a aVar = f1896h;
        if (charSequence == null) {
            aVar.f1897a.remove(view);
            view.removeOnAttachStateChangeListener(aVar);
            d.o(view.getViewTreeObserver(), aVar);
        } else {
            aVar.f1897a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(aVar);
            if (g.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
            }
        }
    }

    public static void r(@NonNull View view, @Nullable ColorStateList colorStateList) {
        int i10 = Build.VERSION.SDK_INT;
        i.q(view, colorStateList);
        if (i10 == 21) {
            Drawable background = view.getBackground();
            boolean z10 = (i.g(view) == null && i.h(view) == null) ? false : true;
            if (background == null || !z10) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            d.q(view, background);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void s(ViewGroup viewGroup) {
        if (f1890b == null) {
            try {
                f1890b = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            f1890b.setAccessible(true);
        }
        try {
            f1890b.invoke(viewGroup, Boolean.TRUE);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
        }
    }

    public static void t(@NonNull ViewGroup viewGroup, @Nullable k0 k0Var) {
        if (Build.VERSION.SDK_INT >= 24) {
            k.d(viewGroup, m0.b(k0Var != null ? k0Var.f1963a : null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void u(@NonNull View view) {
        if (view instanceof z) {
            ((z) view).stopNestedScroll(1);
        }
    }

    public static void v(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }
}
