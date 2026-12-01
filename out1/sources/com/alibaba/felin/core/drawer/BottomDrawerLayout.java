package com.alibaba.felin.core.drawer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.aliexpress.app.d;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BottomDrawerLayout extends ViewGroup {
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f9510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c2.c f9511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f9520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9521q;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f9522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f9523b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public class a extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f9524a = new Rect();

        public a() {
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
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
            Rect rect = this.f9524a;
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
            BottomDrawerLayout bottomDrawerLayout = BottomDrawerLayout.this;
            int childCount = bottomDrawerLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = bottomDrawerLayout.getChildAt(i10);
                View viewFindOpenDrawer = bottomDrawerLayout.findOpenDrawer();
                if (viewFindOpenDrawer == null || viewFindOpenDrawer == childAt) {
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            View viewFindOpenDrawer = BottomDrawerLayout.this.findOpenDrawer();
            if (viewFindOpenDrawer == null || viewFindOpenDrawer == view) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    public interface b {
    }

    public class c extends c2.c.AbstractC0048c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c2.c f9526a;

        public c() {
        }

        @Override // c2.c.AbstractC0048c
        public final int a(int i10, int i11, View view) {
            return view.getLeft();
        }

        @Override // c2.c.AbstractC0048c
        public final int b(int i10, int i11, View view) {
            int height = view.getHeight();
            BottomDrawerLayout bottomDrawerLayout = BottomDrawerLayout.this;
            int height2 = bottomDrawerLayout.getHeight() - bottomDrawerLayout.f9515k;
            int height3 = bottomDrawerLayout.getHeight() - height;
            if (i10 > height2) {
                return height2;
            }
            return i10 < height3 ? height3 : i10;
        }

        @Override // c2.c.AbstractC0048c
        public final int d(View view) {
            return view.getHeight() - BottomDrawerLayout.this.f9515k;
        }

        @Override // c2.c.AbstractC0048c
        public final void h(int i10) {
            BottomDrawerLayout.this.updateDrawerState(i10, this.f9526a.f4630s);
        }

        @Override // c2.c.AbstractC0048c
        public final void i(int i10, int i11, View view) {
            int height = view.getHeight();
            BottomDrawerLayout bottomDrawerLayout = BottomDrawerLayout.this;
            float height2 = 1.0f - ((i11 - (bottomDrawerLayout.getHeight() - height)) / (height - bottomDrawerLayout.f9515k));
            bottomDrawerLayout.setDrawerViewOffset(view, height2);
            bottomDrawerLayout.findContent().setVisibility((height2 == 1.0f && view.getMeasuredHeight() == bottomDrawerLayout.getMeasuredHeight()) ? 4 : 0);
            bottomDrawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final void j(View view, float f10, float f11) {
            BottomDrawerLayout bottomDrawerLayout = BottomDrawerLayout.this;
            float drawerViewOffset = bottomDrawerLayout.getDrawerViewOffset(view);
            int height = view.getHeight();
            int height2 = bottomDrawerLayout.getHeight();
            int i10 = (f11 < 0.0f || (f11 == 0.0f && drawerViewOffset > (BottomDrawerLayout.access$300(bottomDrawerLayout, view) ? 0.9f : 0.1f))) ? height2 - height : height2 - bottomDrawerLayout.f9515k;
            if (drawerViewOffset < 0.0f) {
                i10 = height2 - bottomDrawerLayout.f9515k;
                bottomDrawerLayout.setDrawerViewOffset(view, 0.0f);
            }
            this.f9526a.s(view.getLeft(), i10);
            bottomDrawerLayout.invalidate();
        }

        @Override // c2.c.AbstractC0048c
        public final boolean k(int i10, View view) {
            return !BottomDrawerLayout.access$100(BottomDrawerLayout.this, view);
        }
    }

    public BottomDrawerLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean access$100(BottomDrawerLayout bottomDrawerLayout, View view) {
        bottomDrawerLayout.getClass();
        return b(view);
    }

    public static /* synthetic */ boolean access$300(BottomDrawerLayout bottomDrawerLayout, View view) {
        bottomDrawerLayout.getClass();
        return c(view);
    }

    public static boolean b(View view) {
        return view.getId() == 16908290;
    }

    public static boolean c(View view) {
        if (!b(view)) {
            return ((LayoutParams) view.getLayoutParams()).f9523b;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean d(View view) {
        if (!b(view)) {
            return ((LayoutParams) view.getLayoutParams()).f9522a > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final void a(View view) {
        if (b(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f9514j) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f9522a = 0.0f;
            layoutParams.f9523b = false;
        } else {
            this.f9511g.u(view.getLeft(), getHeight() - this.f9515k, view);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void closeDrawer() {
        View viewFindDrawer = findDrawer();
        if (viewFindDrawer != null) {
            a(viewFindDrawer);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i10).getLayoutParams()).f9522a);
        }
        this.f9506b = fMax;
        this.f9509e = 1.0f - fMax;
        if (this.f9511g.h()) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.k(this);
        }
    }

    public void dispatchOnDrawerClosed(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.f9523b) {
            layoutParams.f9523b = false;
            sendAccessibilityEvent(32);
        }
    }

    public void dispatchOnDrawerOpened(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.f9523b) {
            return;
        }
        layoutParams.f9523b = true;
        view.sendAccessibilityEvent(32);
    }

    public void dispatchOnDrawerSlide(View view, float f10) {
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Drawable background;
        int top;
        int width = getWidth();
        boolean zB = b(view);
        int height = getHeight();
        int iSave = canvas.save();
        if (zB) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && !b(childAt) && childAt.getWidth() >= width && (top = childAt.getTop()) < height) {
                    height = top;
                }
            }
            canvas.clipRect(0, 0, getWidth(), height);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f9506b;
        if (f10 <= 0.0f || !zB) {
            Drawable drawable = this.f9520p;
            if (drawable != null) {
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int top2 = view.getTop();
                float fMax = Math.max(0.0f, Math.min((getHeight() - top2) / this.f9511g.f4626o, 1.0f));
                this.f9520p.setBounds(view.getLeft(), top2 - intrinsicHeight, view.getRight(), top2);
                this.f9520p.setAlpha((int) (fMax * 255.0f));
                this.f9520p.draw(canvas);
            }
        } else {
            int i11 = this.f9505a;
            int i12 = (((int) (((i11 & (-16777216)) >>> 24) * f10)) << 24) | (i11 & AHEWidgetNode.MEASURED_SIZE_MASK);
            Paint paint = this.f9507c;
            paint.setColor(i12);
            canvas.drawRect(0.0f, 0, getWidth(), height, paint);
        }
        boolean zB2 = b(view);
        float f11 = this.f9509e;
        if (f11 > 0.0f && !zB2) {
            int i13 = this.f9508d;
            int i14 = (i13 & AHEWidgetNode.MEASURED_SIZE_MASK) | (((int) (((i13 & (-16777216)) >>> 24) * f11)) << 24);
            Paint paint2 = this.f9510f;
            paint2.setColor(i14);
            canvas.drawRect(0.0f, view.getTop() + this.f9515k, getWidth(), view.getBottom(), paint2);
        }
        return zDrawChild;
    }

    public View findContent() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (b(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public View findDrawer() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (!b(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((LayoutParams) childAt.getLayoutParams()).f9523b) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerViewOffset(View view) {
        return ((LayoutParams) view.getLayoutParams()).f9522a;
    }

    public boolean isDrawerOpen() {
        View viewFindDrawer = findDrawer();
        return viewFindDrawer != null && c(viewFindDrawer);
    }

    public boolean isDrawerVisible() {
        View viewFindDrawer = findDrawer();
        return viewFindDrawer != null && d(viewFindDrawer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9514j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9514j = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        c2.c cVar = this.f9511g;
        boolean zT = cVar.t(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f9518n = x10;
            this.f9519o = y10;
            View viewJ = cVar.j((int) x10, (int) y10);
            if (b(viewJ)) {
                z10 = this.f9506b > 0.0f;
            } else {
                if (b(viewJ)) {
                    throw new IllegalArgumentException("View " + viewJ + " is not a Drawer view.");
                }
                if (motionEvent.getY() - viewJ.getTop() < this.f9515k) {
                    this.f9521q = true;
                }
            }
        }
        if (zT && !this.f9521q) {
            zT = false;
        }
        return zT || z10;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        View childAt;
        if (i10 == 4) {
            int childCount = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = getChildAt(i11);
                if (!b(childAt) && d(childAt)) {
                    break;
                }
                i11++;
            }
            if (childAt != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        View childAt;
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i11);
            if (!b(childAt) && d(childAt)) {
                break;
            }
            i11++;
        }
        if (childAt != null) {
            a(childAt);
        }
        return childAt != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f9513i = true;
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (b(childAt)) {
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                childAt.layout(i15, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                View viewFindDrawer = findDrawer();
                if (viewFindDrawer != null && ((LayoutParams) viewFindDrawer.getLayoutParams()).f9522a == 1.0f && viewFindDrawer.getMeasuredHeight() == getMeasuredHeight()) {
                    childAt.setVisibility(4);
                }
            } else {
                float f10 = layoutParams.f9522a;
                int i16 = this.f9515k;
                if (f10 == 0.0f) {
                    int measuredHeight = getMeasuredHeight() - i16;
                    int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i17, measuredHeight, childAt.getMeasuredWidth() + i17, childAt.getMeasuredHeight() + measuredHeight);
                } else {
                    int measuredHeight2 = (getMeasuredHeight() - i16) - ((int) ((childAt.getMeasuredHeight() - i16) * layoutParams.f9522a));
                    int i18 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i18, measuredHeight2, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + measuredHeight2);
                }
            }
        }
        this.f9513i = false;
        this.f9514j = false;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            throw new IllegalArgumentException("BottomBarDrawerLayout must be measured with MeasureSpec.EXACTLY.");
        }
        setMeasuredDimension(size, size2);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (b(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - this.f9515k, 1073741824));
                } else {
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewFindDrawer;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.drawerOpen || (viewFindDrawer = findDrawer()) == null) {
            return;
        }
        openDrawerView(viewFindDrawer);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (!b(childAt) && ((LayoutParams) childAt.getLayoutParams()).f9523b) {
                savedState.drawerOpen = true;
                return savedState;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c2.c cVar = this.f9511g;
        cVar.m(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f9518n = x10;
            this.f9519o = y10;
            this.f9516l = true;
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    this.f9521q = false;
                    return true;
                }
                return true;
            }
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            int i10 = (int) (x11 - this.f9518n);
            int i11 = (int) (y11 - this.f9519o);
            if ((i11 * i11) + (i10 * i10) > this.f9517m) {
                this.f9516l = false;
                return false;
            }
            return false;
        }
        View viewJ = cVar.j((int) motionEvent.getX(), (int) motionEvent.getY());
        if (viewJ != null) {
            if (b(viewJ)) {
                if (this.f9506b > 0.0f) {
                    closeDrawer();
                }
                return true;
            }
            if (this.f9521q) {
                this.f9521q = false;
                if (this.f9516l) {
                    if (((LayoutParams) viewJ.getLayoutParams()).f9523b) {
                        a(viewJ);
                        return true;
                    }
                    openDrawerView(viewJ);
                    return true;
                }
            }
        }
        return false;
    }

    public void openDrawerView(View view) {
        if (b(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        if (this.f9514j) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f9522a = 1.0f;
            layoutParams.f9523b = true;
        } else {
            this.f9511g.u(view.getLeft(), getHeight() - view.getHeight(), view);
        }
        invalidate();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f9513i) {
            return;
        }
        super.requestLayout();
    }

    public void setContentScrimColor(int i10) {
        this.f9505a = i10;
        invalidate();
    }

    public void setDrawerListener(b bVar) {
    }

    public void setDrawerScrimColor(int i10) {
        this.f9508d = i10;
        invalidate();
    }

    public void setDrawerShadow(Drawable drawable) {
        this.f9520p = drawable;
        invalidate();
    }

    public void setDrawerViewOffset(View view, float f10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f10 == layoutParams.f9522a) {
            return;
        }
        layoutParams.f9522a = f10;
        dispatchOnDrawerSlide(view, f10);
    }

    public void updateDrawerState(int i10, View view) {
        int i11 = this.f9511g.f4612a;
        if (view != null && i10 == 0) {
            float f10 = ((LayoutParams) view.getLayoutParams()).f9522a;
            if (f10 == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f10 == 1.0f) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i11 != this.f9512h) {
            this.f9512h = i11;
        }
    }

    public BottomDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean drawerOpen;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.drawerOpen = false;
            this.drawerOpen = parcel.readByte() == 1;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.drawerOpen ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.drawerOpen = false;
        }
    }

    public BottomDrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9505a = -1728053248;
        this.f9507c = new Paint();
        this.f9508d = -1711276033;
        this.f9510f = new Paint();
        this.f9514j = true;
        float f10 = getResources().getDisplayMetrics().density * 400.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.J, i10, 0);
        this.f9515k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        c cVar = new c();
        c2.c cVarI = c2.c.i(this, 0.5f, cVar);
        this.f9511g = cVarI;
        cVarI.f4627p = 2;
        cVarI.f4625n = f10;
        cVar.f9526a = cVarI;
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f9517m = scaledTouchSlop * scaledTouchSlop;
        setFocusableInTouchMode(true);
        ViewCompat.p(this, new a());
    }

    public void setDrawerShadow(int i10) {
        setDrawerShadow(getResources().getDrawable(i10));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
