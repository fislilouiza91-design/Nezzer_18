package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.customview.view.AbsSavedState;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public boolean A;
    public final ArrayList<View> B;
    public Rect C;
    public Matrix D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f2265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c2.c f2266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2.c f2267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f2268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public d f2278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f2279t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2280u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f2281v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f2282w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f2283x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f2284y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Object f2285z;
    public static final int[] E = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    static final boolean CAN_HIDE_DESCENDANTS = true;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2289d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2286a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.LAYOUT_ATTRS);
            this.f2286a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class a implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class b extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f2290a = new Rect();

        public b() {
        }

        @Override // androidx.core.view.a
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            CharSequence drawerTitle;
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewFindVisibleDrawer = drawerLayout.findVisibleDrawer();
            if (viewFindVisibleDrawer == null || (drawerTitle = drawerLayout.getDrawerTitle(drawerLayout.getDrawerViewAbsoluteGravity(viewFindVisibleDrawer))) == null) {
                return true;
            }
            text.add(drawerTitle);
            return true;
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS) {
                super.onInitializeAccessibilityNodeInfo(view, wVar);
            } else {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(wVar.f16548a);
                w wVar2 = new w(accessibilityNodeInfoObtain);
                super.onInitializeAccessibilityNodeInfo(view, wVar2);
                wVar.f16549b = -1;
                AccessibilityNodeInfo accessibilityNodeInfo = wVar.f16548a;
                accessibilityNodeInfo.setSource(view);
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                Object objF = ViewCompat.d.f(view);
                if (objF instanceof View) {
                    accessibilityNodeInfo.setParent((View) objF);
                }
                Rect rect = this.f2290a;
                wVar2.e(rect);
                wVar.h(rect);
                accessibilityNodeInfoObtain.getBoundsInScreen(rect);
                accessibilityNodeInfo.setBoundsInScreen(rect);
                accessibilityNodeInfo.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
                accessibilityNodeInfo.setPackageName(accessibilityNodeInfoObtain.getPackageName());
                wVar.j(accessibilityNodeInfoObtain.getClassName());
                wVar.n(accessibilityNodeInfoObtain.getContentDescription());
                wVar.o(accessibilityNodeInfoObtain.isEnabled());
                wVar.k(accessibilityNodeInfoObtain.isClickable());
                wVar.p(accessibilityNodeInfoObtain.isFocusable());
                accessibilityNodeInfo.setFocused(accessibilityNodeInfoObtain.isFocused());
                accessibilityNodeInfo.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
                accessibilityNodeInfo.setSelected(accessibilityNodeInfoObtain.isSelected());
                accessibilityNodeInfo.setLongClickable(accessibilityNodeInfoObtain.isLongClickable());
                wVar.a(accessibilityNodeInfoObtain.getActions());
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (DrawerLayout.includeChildForAccessibility(childAt)) {
                        accessibilityNodeInfo.addChild(childAt);
                    }
                }
            }
            wVar.j(DrawerLayout.class.getName());
            wVar.p(false);
            AccessibilityNodeInfo accessibilityNodeInfo2 = wVar.f16548a;
            accessibilityNodeInfo2.setFocused(false);
            accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) w.a.f16550e.f16561a);
            accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) w.a.f16551f.f16561a);
        }

        @Override // androidx.core.view.a
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS || DrawerLayout.includeChildForAccessibility(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    public static final class c extends androidx.core.view.a {
        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            if (DrawerLayout.includeChildForAccessibility(view)) {
                return;
            }
            wVar.f16548a.setParent(null);
        }
    }

    public interface d {
        void onDrawerClosed(@NonNull View view);

        void onDrawerOpened(@NonNull View view);

        void onDrawerSlide(@NonNull View view, float f10);

        void onDrawerStateChanged(int i10);
    }

    public class e extends c2.c.AbstractC0048c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c2.c f2293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f2294c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindDrawerWithGravity;
                int width;
                e eVar = e.this;
                int i10 = eVar.f2293b.f4626o;
                int i11 = eVar.f2292a;
                boolean z10 = i11 == 3;
                DrawerLayout drawerLayout = DrawerLayout.this;
                if (z10) {
                    viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(3);
                    width = (viewFindDrawerWithGravity != null ? -viewFindDrawerWithGravity.getWidth() : 0) + i10;
                } else {
                    viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(5);
                    width = drawerLayout.getWidth() - i10;
                }
                if (viewFindDrawerWithGravity != null) {
                    if (((!z10 || viewFindDrawerWithGravity.getLeft() >= width) && (z10 || viewFindDrawerWithGravity.getLeft() <= width)) || drawerLayout.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                        return;
                    }
                    LayoutParams layoutParams = (LayoutParams) viewFindDrawerWithGravity.getLayoutParams();
                    eVar.f2293b.u(width, viewFindDrawerWithGravity.getTop(), viewFindDrawerWithGravity);
                    layoutParams.f2288c = true;
                    drawerLayout.invalidate();
                    View viewFindDrawerWithGravity2 = drawerLayout.findDrawerWithGravity(i11 == 3 ? 5 : 3);
                    if (viewFindDrawerWithGravity2 != null) {
                        drawerLayout.closeDrawer(viewFindDrawerWithGravity2);
                    }
                    drawerLayout.cancelChildViewTouch();
                }
            }
        }

        public e(int i10) {
            this.f2292a = i10;
        }

        @Override // c2.c.AbstractC0048c
        public final int a(int i10, int i11, View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = drawerLayout.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // c2.c.AbstractC0048c
        public final int b(int i10, int i11, View view) {
            return view.getTop();
        }

        @Override // c2.c.AbstractC0048c
        public final int c(View view) {
            if (DrawerLayout.this.isDrawerView(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // c2.c.AbstractC0048c
        public final void e(int i10, int i11) {
            int i12 = i10 & 1;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewFindDrawerWithGravity = i12 == 1 ? drawerLayout.findDrawerWithGravity(3) : drawerLayout.findDrawerWithGravity(5);
            if (viewFindDrawerWithGravity == null || drawerLayout.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                return;
            }
            this.f2293b.c(i11, viewFindDrawerWithGravity);
        }

        @Override // c2.c.AbstractC0048c
        public final void f() {
            DrawerLayout.this.postDelayed(this.f2294c, 160L);
        }

        @Override // c2.c.AbstractC0048c
        public final void g(int i10, View view) {
            ((LayoutParams) view.getLayoutParams()).f2288c = false;
            int i11 = this.f2292a == 3 ? 5 : 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(i11);
            if (viewFindDrawerWithGravity != null) {
                drawerLayout.closeDrawer(viewFindDrawerWithGravity);
            }
        }

        @Override // c2.c.AbstractC0048c
        public final void h(int i10) {
            DrawerLayout.this.updateDrawerState(this.f2292a, i10, this.f2293b.f4630s);
        }

        @Override // c2.c.AbstractC0048c
        public final void i(int i10, int i11, View view) {
            int width = view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            float width2 = (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3) ? i10 + width : drawerLayout.getWidth() - i10) / width;
            drawerLayout.setDrawerViewOffset(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            drawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final void j(View view, float f10, float f11) {
            int i10;
            DrawerLayout drawerLayout = DrawerLayout.this;
            float drawerViewOffset = drawerLayout.getDrawerViewOffset(view);
            int width = view.getWidth();
            if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && drawerViewOffset > 0.5f)) ? 0 : -width;
            } else {
                int width2 = drawerLayout.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && drawerViewOffset > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f2293b.s(i10, view.getTop());
            drawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final boolean k(int i10, View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            return drawerLayout.isDrawerView(view) && drawerLayout.checkDrawerViewAbsoluteGravity(view, this.f2292a) && drawerLayout.getDrawerLockMode(view) == 0;
        }
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    public static String gravityToString(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    public static boolean includeChildForAccessibility(View view) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return (ViewCompat.d.c(view) == 4 || ViewCompat.d.c(view) == 2) ? false : true;
    }

    public final void a(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || isDrawerView(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.s(childAt, 4);
            } else {
                WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                ViewCompat.d.s(childAt, 1);
            }
        }
    }

    public void addDrawerListener(@NonNull d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.f2279t == null) {
            this.f2279t = new ArrayList();
        }
        this.f2279t.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        ArrayList<View> arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        boolean z10 = false;
        while (true) {
            arrayList2 = this.B;
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (!isDrawerView(childAt)) {
                arrayList2.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
            i12++;
        }
        if (!z10) {
            int size = arrayList2.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = arrayList2.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (findOpenDrawer() != null || isDrawerView(view)) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.s(view, 4);
        } else {
            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
            ViewCompat.d.s(view, 1);
        }
        if (CAN_HIDE_DESCENDANTS) {
            return;
        }
        ViewCompat.p(view, this.f2260a);
    }

    public void cancelChildViewTouch() {
        if (this.f2277r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f2277r = true;
    }

    public boolean checkDrawerViewAbsoluteGravity(View view, int i10) {
        return (getDrawerViewAbsoluteGravity(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void closeDrawer(@NonNull View view) {
        closeDrawer(view, true);
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i10).getLayoutParams()).f2287b);
        }
        this.f2264e = fMax;
        boolean zH = this.f2266g.h();
        boolean zH2 = this.f2267h.h();
        if (zH || zH2) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.k(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f2264e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (this.C == null) {
                this.C = new Rect();
            }
            childAt.getHitRect(this.C);
            if (this.C.contains((int) x10, (int) y10) && !isContentView(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.D == null) {
                            this.D = new Matrix();
                        }
                        matrix.invert(this.D);
                        motionEventObtain.transform(this.D);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    public void dispatchOnDrawerClosed(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f2289d & 1) == 1) {
            layoutParams.f2289d = 0;
            ArrayList arrayList = this.f2279t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2279t.get(size)).onDrawerClosed(view);
                }
            }
            a(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    public void dispatchOnDrawerOpened(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f2289d & 1) == 0) {
            layoutParams.f2289d = 1;
            ArrayList arrayList = this.f2279t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2279t.get(size)).onDrawerOpened(view);
                }
            }
            a(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerSlide(View view, float f10) {
        ArrayList arrayList = this.f2279t;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((d) this.f2279t.get(size)).onDrawerSlide(view, f10);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Drawable background;
        int height = getHeight();
        boolean zIsContentView = isContentView(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zIsContentView) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f2264e;
        if (f10 > 0.0f && zIsContentView) {
            int i13 = this.f2263d;
            int i14 = (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24) | (i13 & AHEWidgetNode.MEASURED_SIZE_MASK);
            Paint paint = this.f2265f;
            paint.setColor(i14);
            canvas.drawRect(i10, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public View findDrawerWithGravity(int i10) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, ViewCompat.e.d(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((LayoutParams) childAt.getLayoutParams()).f2289d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.f2286a = 0;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            layoutParams3.f2286a = 0;
            layoutParams3.f2286a = layoutParams2.f2286a;
            return layoutParams3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams4.f2286a = 0;
            return layoutParams4;
        }
        LayoutParams layoutParams5 = new LayoutParams(layoutParams);
        layoutParams5.f2286a = 0;
        return layoutParams5;
    }

    public float getDrawerElevation() {
        return this.f2261b;
    }

    public int getDrawerLockMode(int i10) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int iD = ViewCompat.e.d(this);
        if (i10 == 3) {
            int i11 = this.f2273n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iD == 0 ? this.f2275p : this.f2276q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f2274o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iD == 0 ? this.f2276q : this.f2275p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f2275p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iD == 0 ? this.f2273n : this.f2274o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f2276q;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iD == 0 ? this.f2274o : this.f2273n;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    @Nullable
    public CharSequence getDrawerTitle(int i10) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, ViewCompat.e.d(this));
        if (absoluteGravity == 3) {
            return this.f2283x;
        }
        if (absoluteGravity == 5) {
            return this.f2284y;
        }
        return null;
    }

    public int getDrawerViewAbsoluteGravity(View view) {
        int i10 = ((LayoutParams) view.getLayoutParams()).f2286a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return Gravity.getAbsoluteGravity(i10, ViewCompat.e.d(this));
    }

    public float getDrawerViewOffset(View view) {
        return ((LayoutParams) view.getLayoutParams()).f2287b;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f2282w;
    }

    public boolean isContentView(View view) {
        return ((LayoutParams) view.getLayoutParams()).f2286a == 0;
    }

    public boolean isDrawerOpen(@NonNull View view) {
        if (isDrawerView(view)) {
            return (((LayoutParams) view.getLayoutParams()).f2289d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerView(View view) {
        int i10 = ((LayoutParams) view.getLayoutParams()).f2286a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, ViewCompat.e.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public boolean isDrawerVisible(@NonNull View view) {
        if (isDrawerView(view)) {
            return ((LayoutParams) view.getLayoutParams()).f2287b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void moveDrawerToOffset(View view, float f10) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        setDrawerViewOffset(view, f10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2272m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2272m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.A || this.f2282w == null) {
            return;
        }
        Object obj = this.f2285z;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f2282w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f2282w.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewJ;
        int actionMasked = motionEvent.getActionMasked();
        c2.c cVar = this.f2266g;
        boolean zT = cVar.t(motionEvent) | this.f2267h.t(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                closeDrawers(true);
                this.f2277r = false;
            } else if (actionMasked == 2) {
                int length = cVar.f4615d.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if ((cVar.f4622k & (1 << i10)) != 0) {
                        float f10 = cVar.f4617f[i10] - cVar.f4615d[i10];
                        float f11 = cVar.f4618g[i10] - cVar.f4616e[i10];
                        float f12 = (f11 * f11) + (f10 * f10);
                        int i11 = cVar.f4613b;
                        if (f12 > i11 * i11) {
                            e eVar = this.f2268i;
                            DrawerLayout.this.removeCallbacks(eVar.f2294c);
                            e eVar2 = this.f2269j;
                            DrawerLayout.this.removeCallbacks(eVar2.f2294c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                closeDrawers(true);
                this.f2277r = false;
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f2280u = x10;
            this.f2281v = y10;
            z10 = this.f2264e > 0.0f && (viewJ = cVar.j((int) x10, (int) y10)) != null && isContentView(viewJ);
            this.f2277r = false;
        }
        if (!zT && !z10) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (!((LayoutParams) getChildAt(i12).getLayoutParams()).f2288c) {
                }
            }
            if (!this.f2277r) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || findVisibleDrawer() == null) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewFindVisibleDrawer = findVisibleDrawer();
        if (viewFindVisibleDrawer != null && getDrawerLockMode(viewFindVisibleDrawer) == 0) {
            closeDrawers();
        }
        return viewFindVisibleDrawer != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        int i14;
        this.f2271l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (layoutParams.f2287b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (layoutParams.f2287b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z11 = f10 != layoutParams.f2287b;
                    int i19 = layoutParams.f2286a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z11) {
                        setDrawerViewOffset(childAt, f10);
                    }
                    int i27 = layoutParams.f2287b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
        }
        this.f2271l = false;
        this.f2272m = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i10, int i11) {
        boolean z10;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        int i12 = 0;
        if (this.f2285z != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (ViewCompat.d.b(this)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
        int iD = ViewCompat.e.d(this);
        int childCount = getChildCount();
        int i13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.f2286a, iD);
                    if (ViewCompat.d.b(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f2285z;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i12, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i12, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f2285z;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i12, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i12, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (isContentView(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!isDrawerView(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i13 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fI = ViewCompat.i.i(childAt);
                    float f10 = this.f2261b;
                    if (fI != f10) {
                        ViewCompat.i.s(childAt, f10);
                    }
                    int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                    boolean z13 = drawerViewAbsoluteGravity == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(drawerViewAbsoluteGravity) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f2262c + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
                i13++;
                i12 = 0;
            }
            i13++;
            i12 = 0;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewFindDrawerWithGravity;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.openDrawerGravity;
        if (i10 != 0 && (viewFindDrawerWithGravity = findDrawerWithGravity(i10)) != null) {
            openDrawer(viewFindDrawerWithGravity);
        }
        int i11 = savedState.lockModeLeft;
        if (i11 != 3) {
            setDrawerLockMode(i11, 3);
        }
        int i12 = savedState.lockModeRight;
        if (i12 != 3) {
            setDrawerLockMode(i12, 5);
        }
        int i13 = savedState.lockModeStart;
        if (i13 != 3) {
            setDrawerLockMode(i13, 8388611);
        }
        int i14 = savedState.lockModeEnd;
        if (i14 != 3) {
            setDrawerLockMode(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
            int i11 = layoutParams.f2289d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                savedState.openDrawerGravity = layoutParams.f2286a;
                break;
            }
        }
        savedState.lockModeLeft = this.f2273n;
        savedState.lockModeRight = this.f2274o;
        savedState.lockModeStart = this.f2275p;
        savedState.lockModeEnd = this.f2276q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewFindOpenDrawer;
        c2.c cVar = this.f2266g;
        cVar.m(motionEvent);
        this.f2267h.m(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f2280u = x10;
            this.f2281v = y10;
            this.f2277r = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            closeDrawers(true);
            this.f2277r = false;
            return true;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        View viewJ = cVar.j((int) x11, (int) y11);
        if (viewJ != null && isContentView(viewJ)) {
            float f10 = x11 - this.f2280u;
            float f11 = y11 - this.f2281v;
            int i10 = cVar.f4613b;
            z10 = (f11 * f11) + (f10 * f10) >= ((float) (i10 * i10)) || (viewFindOpenDrawer = findOpenDrawer()) == null || getDrawerLockMode(viewFindOpenDrawer) == 2;
        }
        closeDrawers(z10);
        return true;
    }

    public void openDrawer(@NonNull View view) {
        openDrawer(view, true);
    }

    public void removeDrawerListener(@NonNull d dVar) {
        ArrayList arrayList;
        if (dVar == null || (arrayList = this.f2279t) == null) {
            return;
        }
        arrayList.remove(dVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            closeDrawers(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f2271l) {
            return;
        }
        super.requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setChildInsets(Object obj, boolean z10) {
        this.f2285z = obj;
        this.A = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.f2261b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (isDrawerView(childAt)) {
                float f11 = this.f2261b;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.i.s(childAt, f11);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.f2278s;
        if (dVar2 != null) {
            removeDrawerListener(dVar2);
        }
        if (dVar != null) {
            addDrawerListener(dVar);
        }
        this.f2278s = dVar;
    }

    public void setDrawerLockMode(int i10) {
        setDrawerLockMode(i10, 3);
        setDrawerLockMode(i10, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i10) {
    }

    public void setDrawerTitle(int i10, @Nullable CharSequence charSequence) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, ViewCompat.e.d(this));
        if (absoluteGravity == 3) {
            this.f2283x = charSequence;
        } else if (absoluteGravity == 5) {
            this.f2284y = charSequence;
        }
    }

    public void setDrawerViewOffset(View view, float f10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f10 == layoutParams.f2287b) {
            return;
        }
        layoutParams.f2287b = f10;
        dispatchOnDrawerSlide(view, f10);
    }

    public void setScrimColor(@ColorInt int i10) {
        this.f2263d = i10;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f2282w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i10) {
        this.f2282w = new ColorDrawable(i10);
        invalidate();
    }

    public void updateDrawerState(int i10, int i11, View view) {
        int i12;
        int i13 = this.f2266g.f4612a;
        int i14 = this.f2267h.f4612a;
        if (i13 == 1 || i14 == 1) {
            i12 = 1;
        } else {
            i12 = 2;
            if (i13 != 2 && i14 != 2) {
                i12 = 0;
            }
        }
        if (view != null && i11 == 0) {
            float f10 = ((LayoutParams) view.getLayoutParams()).f2287b;
            if (f10 == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f10 == 1.0f) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i12 != this.f2270k) {
            this.f2270k = i12;
            ArrayList arrayList = this.f2279t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2279t.get(size)).onDrawerStateChanged(i12);
                }
            }
        }
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void closeDrawer(@NonNull View view, boolean z10) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f2272m) {
            layoutParams.f2287b = 0.0f;
            layoutParams.f2289d = 0;
        } else if (z10) {
            layoutParams.f2289d |= 4;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.f2266g.u(-view.getWidth(), view.getTop(), view);
            } else {
                this.f2267h.u(getWidth(), view.getTop(), view);
            }
        } else {
            moveDrawerToOffset(view, 0.0f);
            updateDrawerState(layoutParams.f2286a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void closeDrawers(boolean z10) {
        boolean zU;
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z10 || layoutParams.f2288c)) {
                int width = childAt.getWidth();
                if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                    int top = childAt.getTop();
                    zU = this.f2266g.u(-width, top, childAt);
                } else {
                    zU = this.f2267h.u(getWidth(), childAt.getTop(), childAt);
                }
                z11 |= zU;
                layoutParams.f2288c = false;
            }
        }
        e eVar = this.f2268i;
        DrawerLayout.this.removeCallbacks(eVar.f2294c);
        e eVar2 = this.f2269j;
        DrawerLayout.this.removeCallbacks(eVar2.f2294c);
        if (z11) {
            invalidate();
        }
    }

    public void openDrawer(@NonNull View view, boolean z10) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f2272m) {
            layoutParams.f2287b = 1.0f;
            layoutParams.f2289d = 1;
            a(view, true);
        } else if (z10) {
            layoutParams.f2289d |= 2;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.f2266g.u(0, view.getTop(), view);
            } else {
                this.f2267h.u(getWidth() - view.getWidth(), view.getTop(), view);
            }
        } else {
            moveDrawerToOffset(view, 1.0f);
            updateDrawerState(layoutParams.f2286a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void setDrawerShadow(@DrawableRes int i10, int i11) {
        setDrawerShadow(ContextCompat.c.b(getContext(), i10), i11);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2260a = new c();
        this.f2263d = -1728053248;
        this.f2265f = new Paint();
        this.f2272m = true;
        this.f2273n = 3;
        this.f2274o = 3;
        this.f2275p = 3;
        this.f2276q = 3;
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f2262c = (int) ((64.0f * f10) + 0.5f);
        float f11 = 400.0f * f10;
        e eVar = new e(3);
        this.f2268i = eVar;
        e eVar2 = new e(5);
        this.f2269j = eVar2;
        c2.c cVarI = c2.c.i(this, 1.0f, eVar);
        this.f2266g = cVarI;
        cVarI.f4627p = 1;
        cVarI.f4625n = f11;
        eVar.f2293b = cVarI;
        c2.c cVarI2 = c2.c.i(this, 1.0f, eVar2);
        this.f2267h = cVarI2;
        cVarI2.f4627p = 2;
        cVarI2.f4625n = f11;
        eVar2.f2293b = cVarI2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.s(this, 1);
        ViewCompat.p(this, new b());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.d.b(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(E);
            try {
                this.f2282w = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f2261b = f10 * 10.0f;
        this.B = new ArrayList<>();
    }

    public void setDrawerLockMode(int i10, int i11) {
        View viewFindDrawerWithGravity;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, ViewCompat.e.d(this));
        if (i11 == 3) {
            this.f2273n = i10;
        } else if (i11 == 5) {
            this.f2274o = i10;
        } else if (i11 == 8388611) {
            this.f2275p = i10;
        } else if (i11 == 8388613) {
            this.f2276q = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f2266g : this.f2267h).b();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewFindDrawerWithGravity = findDrawerWithGravity(absoluteGravity)) != null) {
                openDrawer(viewFindDrawerWithGravity);
                return;
            }
            return;
        }
        View viewFindDrawerWithGravity2 = findDrawerWithGravity(absoluteGravity);
        if (viewFindDrawerWithGravity2 != null) {
            closeDrawer(viewFindDrawerWithGravity2);
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f2282w = i10 != 0 ? ContextCompat.c.b(getContext(), i10) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i10);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerVisible(viewFindDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerOpen(int i10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i10);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerOpen(viewFindDrawerWithGravity);
        }
        return false;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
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

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.openDrawerGravity = 0;
            this.openDrawerGravity = parcel.readInt();
            this.lockModeLeft = parcel.readInt();
            this.lockModeRight = parcel.readInt();
            this.lockModeStart = parcel.readInt();
            this.lockModeEnd = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.openDrawerGravity);
            parcel.writeInt(this.lockModeLeft);
            parcel.writeInt(this.lockModeRight);
            parcel.writeInt(this.lockModeStart);
            parcel.writeInt(this.lockModeEnd);
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.openDrawerGravity = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getDrawerLockMode(@NonNull View view) {
        if (isDrawerView(view)) {
            return getDrawerLockMode(((LayoutParams) view.getLayoutParams()).f2286a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i10, @NonNull View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i10, ((LayoutParams) view.getLayoutParams()).f2286a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i10) {
        closeDrawer(i10, true);
    }

    public void closeDrawer(int i10, boolean z10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i10);
        if (viewFindDrawerWithGravity != null) {
            closeDrawer(viewFindDrawerWithGravity, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i10));
        }
    }

    public void openDrawer(int i10) {
        openDrawer(i10, true);
    }

    public void openDrawer(int i10, boolean z10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i10);
        if (viewFindDrawerWithGravity != null) {
            openDrawer(viewFindDrawerWithGravity, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i10));
        }
    }
}
