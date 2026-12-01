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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.crashsdk.export.LogType;
import com.uc.webview.export.extension.UCCore;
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
    public final c f2788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f2793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c2.c f2794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2.c f2795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f2796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2804q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2805r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public d f2806s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f2807t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2808u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f2809v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f2810w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f2811x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f2812y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Object f2813z;
    public static final int[] E = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    static final boolean CAN_HIDE_DESCENDANTS = true;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2817d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2814a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.LAYOUT_ATTRS);
            this.f2814a = typedArrayObtainStyledAttributes.getInt(0, 0);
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
        public final Rect f2818a = new Rect();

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
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(wVar.f71184a);
                w wVar2 = new w(accessibilityNodeInfoObtain);
                super.onInitializeAccessibilityNodeInfo(view, wVar2);
                wVar.f71185b = -1;
                AccessibilityNodeInfo accessibilityNodeInfo = wVar.f71184a;
                accessibilityNodeInfo.setSource(view);
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                Object objF = ViewCompat.d.f(view);
                if (objF instanceof View) {
                    accessibilityNodeInfo.setParent((View) objF);
                }
                Rect rect = this.f2818a;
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
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    if (DrawerLayout.includeChildForAccessibility(childAt)) {
                        accessibilityNodeInfo.addChild(childAt);
                    }
                }
            }
            wVar.j(DrawerLayout.class.getName());
            wVar.p(false);
            AccessibilityNodeInfo accessibilityNodeInfo2 = wVar.f71184a;
            accessibilityNodeInfo2.setFocused(false);
            accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) w.a.f71186e.f71197a);
            accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) w.a.f71187f.f71197a);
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
            wVar.f71184a.setParent(null);
        }
    }

    public interface d {
        void onDrawerClosed(@NonNull View view);

        void onDrawerOpened(@NonNull View view);

        void onDrawerSlide(@NonNull View view, float f12);

        void onDrawerStateChanged(int i12);
    }

    public class e extends c2.c.AbstractC0081c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c2.c f2821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f2822c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindDrawerWithGravity;
                int width;
                e eVar = e.this;
                int i12 = eVar.f2821b.f6320o;
                int i13 = eVar.f2820a;
                boolean z12 = i13 == 3;
                DrawerLayout drawerLayout = DrawerLayout.this;
                if (z12) {
                    viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(3);
                    width = (viewFindDrawerWithGravity != null ? -viewFindDrawerWithGravity.getWidth() : 0) + i12;
                } else {
                    viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(5);
                    width = drawerLayout.getWidth() - i12;
                }
                if (viewFindDrawerWithGravity != null) {
                    if (((!z12 || viewFindDrawerWithGravity.getLeft() >= width) && (z12 || viewFindDrawerWithGravity.getLeft() <= width)) || drawerLayout.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                        return;
                    }
                    LayoutParams layoutParams = (LayoutParams) viewFindDrawerWithGravity.getLayoutParams();
                    eVar.f2821b.u(width, viewFindDrawerWithGravity.getTop(), viewFindDrawerWithGravity);
                    layoutParams.f2816c = true;
                    drawerLayout.invalidate();
                    View viewFindDrawerWithGravity2 = drawerLayout.findDrawerWithGravity(i13 == 3 ? 5 : 3);
                    if (viewFindDrawerWithGravity2 != null) {
                        drawerLayout.closeDrawer(viewFindDrawerWithGravity2);
                    }
                    drawerLayout.cancelChildViewTouch();
                }
            }
        }

        public e(int i12) {
            this.f2820a = i12;
        }

        @Override // c2.c.AbstractC0081c
        public final int a(int i12, int i13, View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i12, 0));
            }
            int width = drawerLayout.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i12, width));
        }

        @Override // c2.c.AbstractC0081c
        public final int b(int i12, int i13, View view) {
            return view.getTop();
        }

        @Override // c2.c.AbstractC0081c
        public final int c(View view) {
            if (DrawerLayout.this.isDrawerView(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // c2.c.AbstractC0081c
        public final void e(int i12, int i13) {
            int i14 = i12 & 1;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewFindDrawerWithGravity = i14 == 1 ? drawerLayout.findDrawerWithGravity(3) : drawerLayout.findDrawerWithGravity(5);
            if (viewFindDrawerWithGravity == null || drawerLayout.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                return;
            }
            this.f2821b.c(i13, viewFindDrawerWithGravity);
        }

        @Override // c2.c.AbstractC0081c
        public final void f() {
            DrawerLayout.this.postDelayed(this.f2822c, 160L);
        }

        @Override // c2.c.AbstractC0081c
        public final void g(int i12, View view) {
            ((LayoutParams) view.getLayoutParams()).f2816c = false;
            int i13 = this.f2820a == 3 ? 5 : 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewFindDrawerWithGravity = drawerLayout.findDrawerWithGravity(i13);
            if (viewFindDrawerWithGravity != null) {
                drawerLayout.closeDrawer(viewFindDrawerWithGravity);
            }
        }

        @Override // c2.c.AbstractC0081c
        public final void h(int i12) {
            DrawerLayout.this.updateDrawerState(this.f2820a, i12, this.f2821b.f6324s);
        }

        @Override // c2.c.AbstractC0081c
        public final void i(int i12, int i13, View view) {
            int width = view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            float width2 = (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3) ? i12 + width : drawerLayout.getWidth() - i12) / width;
            drawerLayout.setDrawerViewOffset(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            drawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0081c
        public final void j(View view, float f12, float f13) {
            int i12;
            DrawerLayout drawerLayout = DrawerLayout.this;
            float drawerViewOffset = drawerLayout.getDrawerViewOffset(view);
            int width = view.getWidth();
            if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
                i12 = (f12 > 0.0f || (f12 == 0.0f && drawerViewOffset > 0.5f)) ? 0 : -width;
            } else {
                int width2 = drawerLayout.getWidth();
                if (f12 < 0.0f || (f12 == 0.0f && drawerViewOffset > 0.5f)) {
                    width2 -= width;
                }
                i12 = width2;
            }
            this.f2821b.s(i12, view.getTop());
            drawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0081c
        public final boolean k(int i12, View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            return drawerLayout.isDrawerView(view) && drawerLayout.checkDrawerViewAbsoluteGravity(view, this.f2820a) && drawerLayout.getDrawerLockMode(view) == 0;
        }
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    public static String gravityToString(int i12) {
        if ((i12 & 3) == 3) {
            return "LEFT";
        }
        return (i12 & 5) == 5 ? "RIGHT" : Integer.toHexString(i12);
    }

    public static boolean includeChildForAccessibility(View view) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return (ViewCompat.d.c(view) == 4 || ViewCompat.d.c(view) == 2) ? false : true;
    }

    public final void a(View view, boolean z12) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if ((z12 || isDrawerView(childAt)) && !(z12 && childAt == view)) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.s(childAt, 4);
            } else {
                WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                ViewCompat.d.s(childAt, 1);
            }
        }
    }

    public void addDrawerListener(@NonNull d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.f2807t == null) {
            this.f2807t = new ArrayList();
        }
        this.f2807t.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i12, int i13) {
        ArrayList<View> arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i14 = 0;
        boolean z12 = false;
        while (true) {
            arrayList2 = this.B;
            if (i14 >= childCount) {
                break;
            }
            View childAt = getChildAt(i14);
            if (!isDrawerView(childAt)) {
                arrayList2.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i12, i13);
                z12 = true;
            }
            i14++;
        }
        if (!z12) {
            int size = arrayList2.size();
            for (int i15 = 0; i15 < size; i15++) {
                View view = arrayList2.get(i15);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i12, i13);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i12, layoutParams);
        if (findOpenDrawer() != null || isDrawerView(view)) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.s(view, 4);
        } else {
            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
            ViewCompat.d.s(view, 1);
        }
        if (CAN_HIDE_DESCENDANTS) {
            return;
        }
        ViewCompat.p(view, this.f2788a);
    }

    public void cancelChildViewTouch() {
        if (this.f2805r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f2805r = true;
    }

    public boolean checkDrawerViewAbsoluteGravity(View view, int i12) {
        return (getDrawerViewAbsoluteGravity(view) & i12) == i12;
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
        for (int i12 = 0; i12 < childCount; i12++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i12).getLayoutParams()).f2815b);
        }
        this.f2792e = fMax;
        boolean zH = this.f2794g.h();
        boolean zH2 = this.f2795h.h();
        if (zH || zH2) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f2792e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x12 = motionEvent.getX();
        float y12 = motionEvent.getY();
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt = getChildAt(i12);
            if (this.C == null) {
                this.C = new Rect();
            }
            childAt.getHitRect(this.C);
            if (this.C.contains((int) x12, (int) y12) && !isContentView(childAt)) {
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
        if ((layoutParams.f2817d & 1) == 1) {
            layoutParams.f2817d = 0;
            ArrayList arrayList = this.f2807t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2807t.get(size)).onDrawerClosed(view);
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
        if ((layoutParams.f2817d & 1) == 0) {
            layoutParams.f2817d = 1;
            ArrayList arrayList = this.f2807t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2807t.get(size)).onDrawerOpened(view);
                }
            }
            a(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerSlide(View view, float f12) {
        ArrayList arrayList = this.f2807t;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((d) this.f2807t.get(size)).onDrawerSlide(view, f12);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j12) {
        Drawable background;
        int height = getHeight();
        boolean zIsContentView = isContentView(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i12 = 0;
        if (zIsContentView) {
            int childCount = getChildCount();
            int i13 = 0;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i13) {
                            i13 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i13, 0, width, getHeight());
            i12 = i13;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j12);
        canvas.restoreToCount(iSave);
        float f12 = this.f2792e;
        if (f12 > 0.0f && zIsContentView) {
            int i15 = this.f2791d;
            int i16 = (((int) ((((-16777216) & i15) >>> 24) * f12)) << 24) | (i15 & AHEWidgetNode.MEASURED_SIZE_MASK);
            Paint paint = this.f2793f;
            paint.setColor(i16);
            canvas.drawRect(i12, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public View findDrawerWithGravity(int i12) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, ViewCompat.e.d(this)) & 7;
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if ((((LayoutParams) childAt.getLayoutParams()).f2817d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.f2814a = 0;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            layoutParams3.f2814a = 0;
            layoutParams3.f2814a = layoutParams2.f2814a;
            return layoutParams3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams4.f2814a = 0;
            return layoutParams4;
        }
        LayoutParams layoutParams5 = new LayoutParams(layoutParams);
        layoutParams5.f2814a = 0;
        return layoutParams5;
    }

    public float getDrawerElevation() {
        return this.f2789b;
    }

    public int getDrawerLockMode(int i12) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int iD = ViewCompat.e.d(this);
        if (i12 == 3) {
            int i13 = this.f2801n;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iD == 0 ? this.f2803p : this.f2804q;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i12 == 5) {
            int i15 = this.f2802o;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iD == 0 ? this.f2804q : this.f2803p;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i12 == 8388611) {
            int i17 = this.f2803p;
            if (i17 != 3) {
                return i17;
            }
            int i18 = iD == 0 ? this.f2801n : this.f2802o;
            if (i18 != 3) {
                return i18;
            }
            return 0;
        }
        if (i12 != 8388613) {
            return 0;
        }
        int i19 = this.f2804q;
        if (i19 != 3) {
            return i19;
        }
        int i22 = iD == 0 ? this.f2802o : this.f2801n;
        if (i22 != 3) {
            return i22;
        }
        return 0;
    }

    @Nullable
    public CharSequence getDrawerTitle(int i12) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, ViewCompat.e.d(this));
        if (absoluteGravity == 3) {
            return this.f2811x;
        }
        if (absoluteGravity == 5) {
            return this.f2812y;
        }
        return null;
    }

    public int getDrawerViewAbsoluteGravity(View view) {
        int i12 = ((LayoutParams) view.getLayoutParams()).f2814a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return Gravity.getAbsoluteGravity(i12, ViewCompat.e.d(this));
    }

    public float getDrawerViewOffset(View view) {
        return ((LayoutParams) view.getLayoutParams()).f2815b;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f2810w;
    }

    public boolean isContentView(View view) {
        return ((LayoutParams) view.getLayoutParams()).f2814a == 0;
    }

    public boolean isDrawerOpen(@NonNull View view) {
        if (isDrawerView(view)) {
            return (((LayoutParams) view.getLayoutParams()).f2817d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerView(View view) {
        int i12 = ((LayoutParams) view.getLayoutParams()).f2814a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, ViewCompat.e.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public boolean isDrawerVisible(@NonNull View view) {
        if (isDrawerView(view)) {
            return ((LayoutParams) view.getLayoutParams()).f2815b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void moveDrawerToOffset(View view, float f12) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i12 = ((int) (width * f12)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i12 = -i12;
        }
        view.offsetLeftAndRight(i12);
        setDrawerViewOffset(view, f12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2800m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2800m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.A || this.f2810w == null) {
            return;
        }
        Object obj = this.f2813z;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f2810w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f2810w.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z12;
        View viewJ;
        int actionMasked = motionEvent.getActionMasked();
        c2.c cVar = this.f2794g;
        boolean zT = cVar.t(motionEvent) | this.f2795h.t(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                closeDrawers(true);
                this.f2805r = false;
            } else if (actionMasked == 2) {
                int length = cVar.f6309d.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if ((cVar.f6316k & (1 << i12)) != 0) {
                        float f12 = cVar.f6311f[i12] - cVar.f6309d[i12];
                        float f13 = cVar.f6312g[i12] - cVar.f6310e[i12];
                        float f14 = (f13 * f13) + (f12 * f12);
                        int i13 = cVar.f6307b;
                        if (f14 > i13 * i13) {
                            e eVar = this.f2796i;
                            DrawerLayout.this.removeCallbacks(eVar.f2822c);
                            e eVar2 = this.f2797j;
                            DrawerLayout.this.removeCallbacks(eVar2.f2822c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                closeDrawers(true);
                this.f2805r = false;
            }
            z12 = false;
        } else {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            this.f2808u = x12;
            this.f2809v = y12;
            z12 = this.f2792e > 0.0f && (viewJ = cVar.j((int) x12, (int) y12)) != null && isContentView(viewJ);
            this.f2805r = false;
        }
        if (!zT && !z12) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (!((LayoutParams) getChildAt(i14).getLayoutParams()).f2816c) {
                }
            }
            if (!this.f2805r) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i12, KeyEvent keyEvent) {
        if (i12 != 4 || findVisibleDrawer() == null) {
            return super.onKeyDown(i12, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i12, KeyEvent keyEvent) {
        if (i12 != 4) {
            return super.onKeyUp(i12, keyEvent);
        }
        View viewFindVisibleDrawer = findVisibleDrawer();
        if (viewFindVisibleDrawer != null && getDrawerLockMode(viewFindVisibleDrawer) == 0) {
            closeDrawers();
        }
        return viewFindVisibleDrawer != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        float f12;
        int i16;
        this.f2799l = true;
        int i17 = i14 - i12;
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i19 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i19, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f13 = measuredWidth;
                        i16 = (-measuredWidth) + ((int) (layoutParams.f2815b * f13));
                        f12 = (measuredWidth + i16) / f13;
                    } else {
                        float f14 = measuredWidth;
                        int i22 = i17 - ((int) (layoutParams.f2815b * f14));
                        f12 = (i17 - i22) / f14;
                        i16 = i22;
                    }
                    boolean z13 = f12 != layoutParams.f2815b;
                    int i23 = layoutParams.f2814a & 112;
                    if (i23 == 16) {
                        int i24 = i15 - i13;
                        int i25 = (i24 - measuredHeight) / 2;
                        int i26 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i25 < i26) {
                            i25 = i26;
                        } else {
                            int i27 = i25 + measuredHeight;
                            int i28 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i27 > i24 - i28) {
                                i25 = (i24 - i28) - measuredHeight;
                            }
                        }
                        childAt.layout(i16, i25, measuredWidth + i16, measuredHeight + i25);
                    } else if (i23 != 80) {
                        int i29 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i16, i29, measuredWidth + i16, measuredHeight + i29);
                    } else {
                        int i32 = i15 - i13;
                        childAt.layout(i16, (i32 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i16, i32 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z13) {
                        setDrawerViewOffset(childAt, f12);
                    }
                    int i33 = layoutParams.f2815b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i33) {
                        childAt.setVisibility(i33);
                    }
                }
            }
        }
        this.f2799l = false;
        this.f2800m = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i12, int i13) {
        boolean z12;
        int mode = View.MeasureSpec.getMode(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i13);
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
        int i14 = 0;
        if (this.f2813z != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            if (ViewCompat.d.b(this)) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
        int iD = ViewCompat.e.d(this);
        int childCount = getChildCount();
        int i15 = 0;
        boolean z13 = false;
        boolean z14 = false;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z12) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.f2814a, iD);
                    if (ViewCompat.d.b(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f2813z;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i14, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i14, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f2813z;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i14, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i14, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (isContentView(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, UCCore.VERIFY_POLICY_QUICK));
                } else {
                    if (!isDrawerView(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i15 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fI = ViewCompat.i.i(childAt);
                    float f12 = this.f2789b;
                    if (fI != f12) {
                        ViewCompat.i.s(childAt, f12);
                    }
                    int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                    boolean z15 = drawerViewAbsoluteGravity == 3;
                    if ((z15 && z13) || (!z15 && z14)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(drawerViewAbsoluteGravity) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z15) {
                        z13 = true;
                    } else {
                        z14 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i12, this.f2790c + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i13, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
                i15++;
                i14 = 0;
            }
            i15++;
            i14 = 0;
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
        int i12 = savedState.openDrawerGravity;
        if (i12 != 0 && (viewFindDrawerWithGravity = findDrawerWithGravity(i12)) != null) {
            openDrawer(viewFindDrawerWithGravity);
        }
        int i13 = savedState.lockModeLeft;
        if (i13 != 3) {
            setDrawerLockMode(i13, 3);
        }
        int i14 = savedState.lockModeRight;
        if (i14 != 3) {
            setDrawerLockMode(i14, 5);
        }
        int i15 = savedState.lockModeStart;
        if (i15 != 3) {
            setDrawerLockMode(i15, 8388611);
        }
        int i16 = savedState.lockModeEnd;
        if (i16 != 3) {
            setDrawerLockMode(i16, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i12) {
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i12).getLayoutParams();
            int i13 = layoutParams.f2817d;
            boolean z12 = i13 == 1;
            boolean z13 = i13 == 2;
            if (z12 || z13) {
                savedState.openDrawerGravity = layoutParams.f2814a;
                break;
            }
        }
        savedState.lockModeLeft = this.f2801n;
        savedState.lockModeRight = this.f2802o;
        savedState.lockModeStart = this.f2803p;
        savedState.lockModeEnd = this.f2804q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z12;
        View viewFindOpenDrawer;
        c2.c cVar = this.f2794g;
        cVar.m(motionEvent);
        this.f2795h.m(motionEvent);
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (action == 0) {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            this.f2808u = x12;
            this.f2809v = y12;
            this.f2805r = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            closeDrawers(true);
            this.f2805r = false;
            return true;
        }
        float x13 = motionEvent.getX();
        float y13 = motionEvent.getY();
        View viewJ = cVar.j((int) x13, (int) y13);
        if (viewJ != null && isContentView(viewJ)) {
            float f12 = x13 - this.f2808u;
            float f13 = y13 - this.f2809v;
            int i12 = cVar.f6307b;
            z12 = (f13 * f13) + (f12 * f12) >= ((float) (i12 * i12)) || (viewFindOpenDrawer = findOpenDrawer()) == null || getDrawerLockMode(viewFindOpenDrawer) == 2;
        }
        closeDrawers(z12);
        return true;
    }

    public void openDrawer(@NonNull View view) {
        openDrawer(view, true);
    }

    public void removeDrawerListener(@NonNull d dVar) {
        ArrayList arrayList;
        if (dVar == null || (arrayList = this.f2807t) == null) {
            return;
        }
        arrayList.remove(dVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z12) {
        super.requestDisallowInterceptTouchEvent(z12);
        if (z12) {
            closeDrawers(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f2799l) {
            return;
        }
        super.requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setChildInsets(Object obj, boolean z12) {
        this.f2813z = obj;
        this.A = z12;
        setWillNotDraw(!z12 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f12) {
        this.f2789b = f12;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (isDrawerView(childAt)) {
                float f13 = this.f2789b;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.i.s(childAt, f13);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.f2806s;
        if (dVar2 != null) {
            removeDrawerListener(dVar2);
        }
        if (dVar != null) {
            addDrawerListener(dVar);
        }
        this.f2806s = dVar;
    }

    public void setDrawerLockMode(int i12) {
        setDrawerLockMode(i12, 3);
        setDrawerLockMode(i12, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i12) {
    }

    public void setDrawerTitle(int i12, @Nullable CharSequence charSequence) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, ViewCompat.e.d(this));
        if (absoluteGravity == 3) {
            this.f2811x = charSequence;
        } else if (absoluteGravity == 5) {
            this.f2812y = charSequence;
        }
    }

    public void setDrawerViewOffset(View view, float f12) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f12 == layoutParams.f2815b) {
            return;
        }
        layoutParams.f2815b = f12;
        dispatchOnDrawerSlide(view, f12);
    }

    public void setScrimColor(@ColorInt int i12) {
        this.f2791d = i12;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f2810w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i12) {
        this.f2810w = new ColorDrawable(i12);
        invalidate();
    }

    public void updateDrawerState(int i12, int i13, View view) {
        int i14;
        int i15 = this.f2794g.f6306a;
        int i16 = this.f2795h.f6306a;
        if (i15 == 1 || i16 == 1) {
            i14 = 1;
        } else {
            i14 = 2;
            if (i15 != 2 && i16 != 2) {
                i14 = 0;
            }
        }
        if (view != null && i13 == 0) {
            float f12 = ((LayoutParams) view.getLayoutParams()).f2815b;
            if (f12 == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f12 == 1.0f) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i14 != this.f2798k) {
            this.f2798k = i14;
            ArrayList arrayList = this.f2807t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((d) this.f2807t.get(size)).onDrawerStateChanged(i14);
                }
            }
        }
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void closeDrawer(@NonNull View view, boolean z12) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f2800m) {
            layoutParams.f2815b = 0.0f;
            layoutParams.f2817d = 0;
        } else if (z12) {
            layoutParams.f2817d |= 4;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.f2794g.u(-view.getWidth(), view.getTop(), view);
            } else {
                this.f2795h.u(getWidth(), view.getTop(), view);
            }
        } else {
            moveDrawerToOffset(view, 0.0f);
            updateDrawerState(layoutParams.f2814a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void closeDrawers(boolean z12) {
        boolean zU;
        int childCount = getChildCount();
        boolean z13 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z12 || layoutParams.f2816c)) {
                int width = childAt.getWidth();
                if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                    int top = childAt.getTop();
                    zU = this.f2794g.u(-width, top, childAt);
                } else {
                    zU = this.f2795h.u(getWidth(), childAt.getTop(), childAt);
                }
                z13 |= zU;
                layoutParams.f2816c = false;
            }
        }
        e eVar = this.f2796i;
        DrawerLayout.this.removeCallbacks(eVar.f2822c);
        e eVar2 = this.f2797j;
        DrawerLayout.this.removeCallbacks(eVar2.f2822c);
        if (z13) {
            invalidate();
        }
    }

    public void openDrawer(@NonNull View view, boolean z12) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f2800m) {
            layoutParams.f2815b = 1.0f;
            layoutParams.f2817d = 1;
            a(view, true);
        } else if (z12) {
            layoutParams.f2817d |= 2;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.f2794g.u(0, view.getTop(), view);
            } else {
                this.f2795h.u(getWidth() - view.getWidth(), view.getTop(), view);
            }
        } else {
            moveDrawerToOffset(view, 1.0f);
            updateDrawerState(layoutParams.f2814a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void setDrawerShadow(@DrawableRes int i12, int i13) {
        setDrawerShadow(ContextCompat.c.b(getContext(), i12), i13);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f2788a = new c();
        this.f2791d = -1728053248;
        this.f2793f = new Paint();
        this.f2800m = true;
        this.f2801n = 3;
        this.f2802o = 3;
        this.f2803p = 3;
        this.f2804q = 3;
        setDescendantFocusability(262144);
        float f12 = getResources().getDisplayMetrics().density;
        this.f2790c = (int) ((64.0f * f12) + 0.5f);
        float f13 = 400.0f * f12;
        e eVar = new e(3);
        this.f2796i = eVar;
        e eVar2 = new e(5);
        this.f2797j = eVar2;
        c2.c cVarI = c2.c.i(this, 1.0f, eVar);
        this.f2794g = cVarI;
        cVarI.f6321p = 1;
        cVarI.f6319n = f13;
        eVar.f2821b = cVarI;
        c2.c cVarI2 = c2.c.i(this, 1.0f, eVar2);
        this.f2795h = cVarI2;
        cVarI2.f6321p = 2;
        cVarI2.f6319n = f13;
        eVar2.f2821b = cVarI2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.s(this, 1);
        ViewCompat.p(this, new b());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.d.b(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(LogType.UNEXP_ANR);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(E);
            try {
                this.f2810w = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f2789b = f12 * 10.0f;
        this.B = new ArrayList<>();
    }

    public void setDrawerLockMode(int i12, int i13) {
        View viewFindDrawerWithGravity;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, ViewCompat.e.d(this));
        if (i13 == 3) {
            this.f2801n = i12;
        } else if (i13 == 5) {
            this.f2802o = i12;
        } else if (i13 == 8388611) {
            this.f2803p = i12;
        } else if (i13 == 8388613) {
            this.f2804q = i12;
        }
        if (i12 != 0) {
            (absoluteGravity == 3 ? this.f2794g : this.f2795h).b();
        }
        if (i12 != 1) {
            if (i12 == 2 && (viewFindDrawerWithGravity = findDrawerWithGravity(absoluteGravity)) != null) {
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

    public void setStatusBarBackground(int i12) {
        this.f2810w = i12 != 0 ? ContextCompat.c.b(getContext(), i12) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i12) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i12);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerVisible(viewFindDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerOpen(int i12) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i12);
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
            public final Object[] newArray(int i12) {
                return new SavedState[i12];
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
        public void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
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
            return getDrawerLockMode(((LayoutParams) view.getLayoutParams()).f2814a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i12, @NonNull View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i12, ((LayoutParams) view.getLayoutParams()).f2814a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i12) {
        closeDrawer(i12, true);
    }

    public void closeDrawer(int i12, boolean z12) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i12);
        if (viewFindDrawerWithGravity != null) {
            closeDrawer(viewFindDrawerWithGravity, z12);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i12));
        }
    }

    public void openDrawer(int i12) {
        openDrawer(i12, true);
    }

    public void openDrawer(int i12, boolean z12) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i12);
        if (viewFindDrawerWithGravity != null) {
            openDrawer(viewFindDrawerWithGravity, z12);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i12));
        }
    }
}
