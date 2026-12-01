package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.b0;
import androidx.core.view.d0;
import androidx.core.view.d1;
import androidx.core.view.f0;
import androidx.core.view.l0;
import androidx.core.view.z;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v1.w;
import v1.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NestedScrollView extends FrameLayout implements d0, z, l0 {
    static final int ANIMATED_SCROLL_GAP = 250;
    static final float MAX_SCROLL_FACTOR = 0.5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f2521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f2525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VelocityTracker f2527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2530m;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public EdgeEffect mEdgeGlowBottom;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public EdgeEffect mEdgeGlowTop;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int[] f2534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f2535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2537t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SavedState f2538u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f0 f2539v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b0 f2540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f2541x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f2542y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final float f2517z = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final a A = new a();
    public static final int[] B = {R.attr.fillViewport};

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2543a;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f2543a = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return com.alibaba.fastjson.serializer.b.c(this.f2543a, "}", sb2);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f2543a);
        }
    }

    public static class a extends androidx.core.view.a {
        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            y.c(accessibilityEvent, nestedScrollView.getScrollX());
            y.d(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            wVar.j(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            wVar.f71184a.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                wVar.b(w.a.f71190i);
                wVar.b(w.a.f71194m);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                wVar.b(w.a.f71189h);
                wVar.b(w.a.f71195n);
            }
        }

        @Override // androidx.core.view.a
        public final boolean performAccessibilityAction(View view, int i12, Bundle bundle) {
            if (super.performAccessibilityAction(view, i12, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i12 != 4096) {
                if (i12 == 8192 || i12 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.smoothScrollTo(0, iMax, true);
                    return true;
                }
                if (i12 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.smoothScrollTo(0, iMin, true);
            return true;
        }
    }

    @RequiresApi(21)
    public static class b {
        @DoNotInline
        public static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public interface c {
        void onScrollChange(@NonNull NestedScrollView nestedScrollView, int i12, int i13, int i14, int i15);
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    public static boolean a(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && a((View) parent, nestedScrollView);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f2541x == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f2541x = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f2541x;
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean arrowScroll(int i12) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i12);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !b(maxScrollAmount, getHeight(), viewFindNextFocus)) {
            if (i12 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i12 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i12 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            f(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f2520c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            f(computeScrollDeltaToGetChildRectOnScreen(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i12);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !b(0, getHeight(), viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final boolean b(int i12, int i13, View view) {
        Rect rect = this.f2520c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i12 >= getScrollY() && rect.top - i12 <= getScrollY() + i13;
    }

    public final void c(int i12, int i13, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i12);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f2540w.d(0, scrollY2, 0, i12 - scrollY2, null, i13, iArr);
    }

    @Override // android.view.View
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        OverScroller overScroller = this.f2521d;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int iConsumeFlingInVerticalStretch = consumeFlingInVerticalStretch(currY - this.f2537t);
        this.f2537t = currY;
        int[] iArr = this.f2535r;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, iConsumeFlingInVerticalStretch, iArr, null, 1);
        int i12 = iConsumeFlingInVerticalStretch - iArr[1];
        int scrollRange = getScrollRange();
        if (i12 != 0) {
            int scrollY = getScrollY();
            overScrollByCompat(0, i12, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i13 = i12 - scrollY2;
            iArr[1] = 0;
            dispatchNestedScroll(0, scrollY2, 0, i13, this.f2534q, 1, iArr);
            i12 = i13 - iArr[1];
        }
        if (i12 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i12 < 0) {
                    if (this.mEdgeGlowTop.isFinished()) {
                        this.mEdgeGlowTop.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onAbsorb((int) overScroller.getCurrVelocity());
                }
            }
            overScroller.abortAnimation();
            stopNestedScroll(1);
        }
        if (overScroller.isFinished()) {
            stopNestedScroll(1);
        } else {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
    }

    public int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i13 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i12 - verticalFadingEdgeLength : i12;
        int i14 = rect.bottom;
        if (i14 > i13 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i13, (childAt.getBottom() + layoutParams.bottomMargin) - i12);
        }
        if (rect.top >= scrollY || i14 >= i13) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i13 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View, androidx.core.view.l0
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.l0
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.l0
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public int consumeFlingInVerticalStretch(int i12) {
        int height = getHeight();
        if (i12 > 0 && h.a(this.mEdgeGlowTop) != 0.0f) {
            int iRound = Math.round(h.b(this.mEdgeGlowTop, ((-i12) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (iRound != i12) {
                this.mEdgeGlowTop.finish();
            }
            return i12 - iRound;
        }
        if (i12 >= 0 || h.a(this.mEdgeGlowBottom) == 0.0f) {
            return i12;
        }
        float f12 = height;
        int iRound2 = Math.round(h.b(this.mEdgeGlowBottom, (i12 * 4.0f) / f12, 0.5f) * (f12 / 4.0f));
        if (iRound2 != i12) {
            this.mEdgeGlowBottom.finish();
        }
        return i12 - iRound2;
    }

    public final void d(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2533p) {
            int i12 = actionIndex == 0 ? 1 : 0;
            this.f2522e = (int) motionEvent.getY(i12);
            this.f2533p = motionEvent.getPointerId(i12);
            VelocityTracker velocityTracker = this.f2527j;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f12, float f13, boolean z12) {
        return this.f2540w.a(f12, f13, z12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f12, float f13) {
        return this.f2540w.b(f12, f13);
    }

    public boolean dispatchNestedPreScroll(int i12, int i13, @Nullable int[] iArr, @Nullable int[] iArr2, int i14) {
        return this.f2540w.c(i12, i13, iArr, iArr2, i14);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i12, int i13, int i14, int i15, @Nullable int[] iArr) {
        return this.f2540w.d(i12, i13, i14, i15, iArr, 0, null);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.mEdgeGlowTop.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (b.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.mEdgeGlowTop.setSize(width, height);
            if (this.mEdgeGlowTop.draw(canvas)) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        if (this.mEdgeGlowBottom.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.mEdgeGlowBottom.setSize(width2, height2);
        if (this.mEdgeGlowBottom.draw(canvas)) {
            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean e(int i12, int i13, int i14) {
        boolean z12;
        int height = getHeight();
        int scrollY = getScrollY();
        int i15 = height + scrollY;
        boolean z13 = i12 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z14 = false;
        for (int i16 = 0; i16 < size; i16++) {
            View view2 = focusables.get(i16);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i13 < bottom && top < i14) {
                boolean z15 = i13 < top && bottom < i14;
                if (view == null) {
                    view = view2;
                    z14 = z15;
                } else {
                    boolean z16 = (z13 && top < view.getTop()) || (!z13 && bottom > view.getBottom());
                    if (z14) {
                        if (z15 && z16) {
                            view = view2;
                        }
                    } else if (z15) {
                        view = view2;
                        z14 = true;
                    } else if (z16) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i13 < scrollY || i14 > i15) {
            f(z13 ? i13 - scrollY : i14 - i15, 0, 1, true);
            z12 = true;
        } else {
            z12 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i12);
        }
        return z12;
    }

    public boolean executeKeyEvent(@NonNull KeyEvent keyEvent) {
        this.f2520c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return !keyEvent.isAltPressed() ? arrowScroll(33) : fullScroll(33);
                    }
                    if (keyCode == 20) {
                        return !keyEvent.isAltPressed() ? arrowScroll(130) : fullScroll(130);
                    }
                    if (keyCode == 62) {
                        pageScroll(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i12, int i13, int i14, boolean z12) {
        int i15;
        int i16;
        if (i14 == 1) {
            startNestedScroll(2, i14);
        }
        boolean zDispatchNestedPreScroll = dispatchNestedPreScroll(0, i12, this.f2535r, this.f2534q, i14);
        int[] iArr = this.f2535r;
        int[] iArr2 = this.f2534q;
        boolean z13 = false;
        if (zDispatchNestedPreScroll) {
            int i17 = i12 - iArr[1];
            i16 = iArr2[1];
            i15 = i17;
        } else {
            i15 = i12;
            i16 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z14 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z12;
        int i18 = i15;
        boolean z15 = overScrollByCompat(0, i15, 0, scrollY, 0, scrollRange, 0, 0, true) && !hasNestedScrollingParent(i14);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        dispatchNestedScroll(0, scrollY2, 0, i18 - scrollY2, this.f2534q, i14, iArr);
        int i19 = i16 + iArr2[1];
        int i22 = i18 - iArr[1];
        int i23 = scrollY + i22;
        if (i23 < 0) {
            if (z14) {
                h.b(this.mEdgeGlowTop, (-i22) / getHeight(), i13 / getWidth());
                if (!this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onRelease();
                }
            }
        } else if (i23 > scrollRange && z14) {
            h.b(this.mEdgeGlowBottom, i22 / getHeight(), 1.0f - (i13 / getWidth()));
            if (!this.mEdgeGlowTop.isFinished()) {
                this.mEdgeGlowTop.onRelease();
            }
        }
        if (this.mEdgeGlowTop.isFinished() && this.mEdgeGlowBottom.isFinished()) {
            z13 = z15;
        } else {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
        if (z13 && i14 == 0) {
            this.f2527j.clear();
        }
        if (i14 == 1) {
            stopNestedScroll(i14);
            this.mEdgeGlowTop.onRelease();
            this.mEdgeGlowBottom.onRelease();
        }
        return i19;
    }

    public void fling(int i12) {
        if (getChildCount() > 0) {
            this.f2521d.fling(getScrollX(), getScrollY(), 0, i12, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            startNestedScroll(2, 1);
            this.f2537t = getScrollY();
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
    }

    public boolean fullScroll(int i12) {
        int childCount;
        boolean z12 = i12 == 130;
        int height = getHeight();
        Rect rect = this.f2520c;
        rect.top = 0;
        rect.bottom = height;
        if (z12 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return e(i12, rect.top, rect.bottom);
    }

    public final boolean g(@NonNull EdgeEffect edgeEffect, int i12) {
        if (i12 > 0) {
            return true;
        }
        float fA = h.a(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i12) * 0.35f;
        float f12 = this.f2518a * 0.015f;
        double dLog = Math.log(fAbs / f12);
        double d12 = f2517z;
        return ((float) (Math.exp((d12 / (d12 - 1.0d)) * dLog) * ((double) f12))) < fA;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2539v.a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final void h(int i12, int i13, int i14, boolean z12) {
        OverScroller overScroller = this.f2521d;
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f2519b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f2521d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i13 + scrollY, Math.max(0, height - height2))) - scrollY, i14);
            if (z12) {
                startNestedScroll(2, 1);
            } else {
                stopNestedScroll(1);
            }
            this.f2537t = getScrollY();
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        } else {
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                stopNestedScroll(1);
            }
            scrollBy(i12, i13);
        }
        this.f2519b = AnimationUtils.currentAnimationTimeMillis();
    }

    public boolean hasNestedScrollingParent(int i12) {
        return this.f2540w.f(i12);
    }

    public final boolean i(MotionEvent motionEvent) {
        boolean z12;
        if (h.a(this.mEdgeGlowTop) != 0.0f) {
            h.b(this.mEdgeGlowTop, 0.0f, motionEvent.getX() / getWidth());
            z12 = true;
        } else {
            z12 = false;
        }
        if (h.a(this.mEdgeGlowBottom) == 0.0f) {
            return z12;
        }
        h.b(this.mEdgeGlowBottom, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public boolean isFillViewport() {
        return this.f2528k;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f2540w.f2474d;
    }

    public boolean isSmoothScrollingEnabled() {
        return this.f2529l;
    }

    @Override // android.view.ViewGroup
    public void measureChild(@NonNull View view, int i12, int i13) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i12, int i13, int i14, int i15) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i13, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2524g = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(@NonNull MotionEvent motionEvent) {
        float axisValue;
        int width;
        if (motionEvent.getAction() == 8 && !this.f2526i) {
            if ((motionEvent.getSource() & 2) == 2) {
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                axisValue = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
            } else {
                axisValue = 0.0f;
                width = 0;
            }
            if (axisValue != 0.0f) {
                f(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, (motionEvent.getSource() & 8194) == 8194);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int iFindPointerIndex;
        OverScroller overScroller = this.f2521d;
        int action = motionEvent.getAction();
        boolean z12 = true;
        if (action == 2 && this.f2526i) {
            return true;
        }
        int i12 = action & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (i12 == 0) {
            int y12 = (int) motionEvent.getY();
            int x12 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y12 < childAt.getTop() - scrollY || y12 >= childAt.getBottom() - scrollY || x12 < childAt.getLeft() || x12 >= childAt.getRight()) {
                    if (!i(motionEvent) && overScroller.isFinished()) {
                        z12 = false;
                    }
                    this.f2526i = z12;
                    velocityTracker = this.f2527j;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f2527j = null;
                    }
                } else {
                    this.f2522e = y12;
                    this.f2533p = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f2527j;
                    if (velocityTracker3 == null) {
                        this.f2527j = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f2527j.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!i(motionEvent) && overScroller.isFinished()) {
                        z12 = false;
                    }
                    this.f2526i = z12;
                    startNestedScroll(2, 0);
                }
            } else {
                if (!i(motionEvent)) {
                    z12 = false;
                }
                this.f2526i = z12;
                velocityTracker = this.f2527j;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f2527j = null;
                }
            }
        } else if (i12 == 1) {
            this.f2526i = false;
            this.f2533p = -1;
            velocityTracker2 = this.f2527j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f2527j = null;
            }
            if (this.f2521d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
            stopNestedScroll(0);
        } else if (i12 == 2) {
            int i13 = this.f2533p;
            if (i13 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i13)) != -1) {
                int y13 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y13 - this.f2522e) > this.f2530m && (getNestedScrollAxes() & 2) == 0) {
                    this.f2526i = true;
                    this.f2522e = y13;
                    if (this.f2527j == null) {
                        this.f2527j = VelocityTracker.obtain();
                    }
                    this.f2527j.addMovement(motionEvent);
                    this.f2536s = 0;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (i12 == 3) {
            this.f2526i = false;
            this.f2533p = -1;
            velocityTracker2 = this.f2527j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f2527j = null;
            }
            if (this.f2521d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
            stopNestedScroll(0);
        } else if (i12 == 6) {
            d(motionEvent);
        }
        return this.f2526i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int measuredHeight;
        super.onLayout(z12, i12, i13, i14, i15);
        int i16 = 0;
        this.f2523f = false;
        View view = this.f2525h;
        if (view != null && a(view, this)) {
            View view2 = this.f2525h;
            Rect rect = this.f2520c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        this.f2525h = null;
        if (!this.f2524g) {
            if (this.f2538u != null) {
                scrollTo(getScrollX(), this.f2538u.f2543a);
                this.f2538u = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i15 - i13) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i16 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i16 != scrollY) {
                scrollTo(getScrollX(), i16);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f2524g = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        if (this.f2528k && View.MeasureSpec.getMode(i13) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, UCCore.VERIFY_POLICY_QUICK));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f12, float f13, boolean z12) {
        if (z12) {
            return false;
        }
        dispatchNestedFling(0.0f, f13, true);
        fling((int) f13);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f12, float f13) {
        return dispatchNestedPreFling(f12, f13);
    }

    @Override // androidx.core.view.c0
    public void onNestedPreScroll(@NonNull View view, int i12, int i13, @NonNull int[] iArr, int i14) {
        dispatchNestedPreScroll(i12, i13, iArr, null, i14);
    }

    @Override // androidx.core.view.d0
    public void onNestedScroll(@NonNull View view, int i12, int i13, int i14, int i15, int i16, @NonNull int[] iArr) {
        c(i15, i16, iArr);
    }

    @Override // androidx.core.view.c0
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i12, int i13) {
        f0 f0Var = this.f2539v;
        if (i13 == 1) {
            f0Var.f2482b = i12;
        } else {
            f0Var.f2481a = i12;
        }
        startNestedScroll(2, i13);
    }

    @Override // android.view.View
    public void onOverScrolled(int i12, int i13, boolean z12, boolean z13) {
        super.scrollTo(i12, i13);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i12, Rect rect) {
        if (i12 == 2) {
            i12 = 130;
        } else if (i12 == 1) {
            i12 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i12) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i12);
        if (viewFindNextFocus != null && b(0, getHeight(), viewFindNextFocus)) {
            return viewFindNextFocus.requestFocus(i12, rect);
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2538u = savedState;
        requestLayout();
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2543a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i12, int i13, int i14, int i15) {
        super.onScrollChanged(i12, i13, i14, i15);
        c cVar = this.f2542y;
        if (cVar != null) {
            cVar.onScrollChange(this, i12, i13, i14, i15);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !b(0, i15, viewFindFocus)) {
            return;
        }
        Rect rect = this.f2520c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            if (this.f2529l) {
                smoothScrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            } else {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
    }

    @Override // androidx.core.view.c0
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i12, int i13) {
        return (i12 & 2) != 0;
    }

    @Override // androidx.core.view.c0
    public void onStopNestedScroll(@NonNull View view, int i12) {
        f0 f0Var = this.f2539v;
        if (i12 == 1) {
            f0Var.f2482b = 0;
        } else {
            f0Var.f2481a = 0;
        }
        stopNestedScroll(i12);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:63:0x013b  */
    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        ViewParent parent;
        float fB;
        int iRound;
        int i12;
        ViewParent parent2;
        OverScroller overScroller = this.f2521d;
        int i13 = this.f2530m;
        if (this.f2527j == null) {
            this.f2527j = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2536s = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f12 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f2536s);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f2527j;
                velocityTracker.computeCurrentVelocity(1000, this.f2532o);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f2533p);
                if (Math.abs(yVelocity) >= this.f2531n) {
                    if (h.a(this.mEdgeGlowTop) != 0.0f) {
                        if (g(this.mEdgeGlowTop, yVelocity)) {
                            this.mEdgeGlowTop.onAbsorb(yVelocity);
                        } else {
                            fling(-yVelocity);
                        }
                    } else if (h.a(this.mEdgeGlowBottom) != 0.0f) {
                        int i14 = -yVelocity;
                        if (g(this.mEdgeGlowBottom, i14)) {
                            this.mEdgeGlowBottom.onAbsorb(i14);
                        } else {
                            fling(i14);
                        }
                    } else {
                        int i15 = -yVelocity;
                        float f13 = i15;
                        if (!dispatchNestedPreFling(0.0f, f13)) {
                            dispatchNestedFling(0.0f, f13, true);
                            fling(i15);
                        }
                    }
                } else if (this.f2521d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                    ViewCompat.d.k(this);
                }
                this.f2533p = -1;
                this.f2526i = false;
                VelocityTracker velocityTracker2 = this.f2527j;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f2527j = null;
                }
                stopNestedScroll(0);
                this.mEdgeGlowTop.onRelease();
                this.mEdgeGlowBottom.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f2533p);
                if (iFindPointerIndex != -1) {
                    int y12 = (int) motionEvent.getY(iFindPointerIndex);
                    int i16 = this.f2522e - y12;
                    float x12 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i16 / getHeight();
                    if (h.a(this.mEdgeGlowTop) != 0.0f) {
                        fB = -h.b(this.mEdgeGlowTop, -height, x12);
                        if (h.a(this.mEdgeGlowTop) == 0.0f) {
                            this.mEdgeGlowTop.onRelease();
                        }
                    } else if (h.a(this.mEdgeGlowBottom) != 0.0f) {
                        fB = h.b(this.mEdgeGlowBottom, height, 1.0f - x12);
                        if (h.a(this.mEdgeGlowBottom) == 0.0f) {
                            this.mEdgeGlowBottom.onRelease();
                        }
                    } else {
                        iRound = Math.round(f12 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i12 = i16 - iRound;
                        if (!this.f2526i && Math.abs(i12) > i13) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f2526i = true;
                            if (i12 > 0) {
                                i12 -= i13;
                            } else {
                                i12 += i13;
                            }
                        }
                        if (this.f2526i) {
                            int iF = f(i12, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f2522e = y12 - iF;
                            this.f2536s += iF;
                        }
                    }
                    f12 = fB;
                    iRound = Math.round(f12 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i12 = i16 - iRound;
                    if (!this.f2526i) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f2526i = true;
                        if (i12 > 0) {
                            i12 -= i13;
                        } else {
                            i12 += i13;
                        }
                    }
                    if (this.f2526i) {
                        int iF2 = f(i12, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f2522e = y12 - iF2;
                        this.f2536s += iF2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f2526i && getChildCount() > 0 && this.f2521d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                    ViewCompat.d.k(this);
                }
                this.f2533p = -1;
                this.f2526i = false;
                VelocityTracker velocityTracker3 = this.f2527j;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f2527j = null;
                }
                stopNestedScroll(0);
                this.mEdgeGlowTop.onRelease();
                this.mEdgeGlowBottom.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f2522e = (int) motionEvent.getY(actionIndex);
                this.f2533p = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                d(motionEvent);
                this.f2522e = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f2533p));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f2526i && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                stopNestedScroll(1);
            }
            int y13 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f2522e = y13;
            this.f2533p = pointerId;
            startNestedScroll(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f2527j;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0056  */
    /* JADX WARN: Code duplicated, block: B:40:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x005b  */
    /* JADX WARN: Code duplicated, block: B:42:0x005d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084 A[ADDED_TO_REGION] */
    public boolean overScrollByCompat(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z12) {
        boolean z13;
        boolean z14;
        int i22;
        int overScrollMode = getOverScrollMode();
        boolean z15 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z16 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z17 = overScrollMode == 0 || (overScrollMode == 1 && z15);
        boolean z18 = overScrollMode == 0 || (overScrollMode == 1 && z16);
        int i23 = i14 + i12;
        int i24 = !z17 ? 0 : i18;
        int i25 = i15 + i13;
        int i26 = !z18 ? 0 : i19;
        int i27 = -i24;
        int i28 = i24 + i16;
        int i29 = -i26;
        int i32 = i26 + i17;
        if (i23 <= i28) {
            if (i23 < i27) {
                i23 = i27;
            } else {
                z13 = false;
            }
            if (i25 > i32) {
                if (i25 < i29) {
                    i25 = i29;
                } else {
                    z14 = false;
                }
                if (z14 || hasNestedScrollingParent(1)) {
                    i22 = i23;
                } else {
                    int i33 = i23;
                    this.f2521d.springBack(i33, i25, 0, 0, 0, getScrollRange());
                    i22 = i33;
                }
                onOverScrolled(i22, i25, z13, z14);
                return !z13 || z14;
            }
            i25 = i32;
            z14 = true;
            if (z14) {
                i22 = i23;
            } else {
                i22 = i23;
            }
            onOverScrolled(i22, i25, z13, z14);
            if (z13) {
            }
        }
        i23 = i28;
        z13 = true;
        if (i25 > i32) {
            if (i25 < i29) {
                i25 = i29;
            } else {
                z14 = false;
            }
            if (z14) {
                i22 = i23;
            } else {
                i22 = i23;
            }
            onOverScrolled(i22, i25, z13, z14);
            if (z13) {
            }
        }
        i25 = i32;
        z14 = true;
        if (z14) {
            i22 = i23;
        } else {
            i22 = i23;
        }
        onOverScrolled(i22, i25, z13, z14);
        if (z13) {
        }
    }

    public boolean pageScroll(int i12) {
        boolean z12 = i12 == 130;
        int height = getHeight();
        Rect rect = this.f2520c;
        if (z12) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            rect.top = getScrollY() - height;
            if (rect.top < 0) {
                rect.top = 0;
            }
        }
        int i13 = rect.top;
        int i14 = height + i13;
        rect.bottom = i14;
        return e(i12, i13, i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f2523f) {
            this.f2525h = view2;
        } else {
            Rect rect = this.f2520c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(@NonNull View view, Rect rect, boolean z12) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z13 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z13) {
            if (z12) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
                return z13;
            }
            smoothScrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z13;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z12) {
        VelocityTracker velocityTracker;
        if (z12 && (velocityTracker = this.f2527j) != null) {
            velocityTracker.recycle();
            this.f2527j = null;
        }
        super.requestDisallowInterceptTouchEvent(z12);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f2523f = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i12, int i13) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i12 < 0) {
                i12 = 0;
            } else if (width + i12 > width2) {
                i12 = width2 - width;
            }
            if (height >= height2 || i13 < 0) {
                i13 = 0;
            } else if (height + i13 > height2) {
                i13 = height2 - height;
            }
            if (i12 == getScrollX() && i13 == getScrollY()) {
                return;
            }
            super.scrollTo(i12, i13);
        }
    }

    public void setFillViewport(boolean z12) {
        if (z12 != this.f2528k) {
            this.f2528k = z12;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z12) {
        this.f2540w.g(z12);
    }

    public void setOnScrollChangeListener(@Nullable c cVar) {
        this.f2542y = cVar;
    }

    public void setSmoothScrollingEnabled(boolean z12) {
        this.f2529l = z12;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void smoothScrollBy(int i12, int i13) {
        h(i12, i13, 250, false);
    }

    public final void smoothScrollTo(int i12, int i13) {
        smoothScrollTo(i12, i13, 250, false);
    }

    public boolean startNestedScroll(int i12, int i13) {
        return this.f2540w.h(i12, i13);
    }

    @Override // androidx.core.view.z
    public void stopNestedScroll(int i12) {
        this.f2540w.i(i12);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969971);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i12, int i13, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return dispatchNestedPreScroll(i12, i13, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i12, int i13, int i14, int i15, @Nullable int[] iArr, int i16) {
        return this.f2540w.d(i12, i13, i14, i15, iArr, i16, null);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NonNull View view, int i12, int i13, @NonNull int[] iArr) {
        onNestedPreScroll(view, i12, i13, iArr, 0);
    }

    @Override // androidx.core.view.c0
    public void onNestedScroll(@NonNull View view, int i12, int i13, int i14, int i15, int i16) {
        c(i15, i16, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i12) {
        return onStartNestedScroll(view, view2, i12, 0);
    }

    public final void smoothScrollBy(int i12, int i13, int i14) {
        h(i12, i13, i14, false);
    }

    public final void smoothScrollTo(int i12, int i13, int i14) {
        smoothScrollTo(i12, i13, i14, false);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i12) {
        return startNestedScroll(i12, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        super(context, attributeSet, i12);
        this.f2520c = new Rect();
        this.f2523f = true;
        this.f2524g = false;
        this.f2525h = null;
        this.f2526i = false;
        this.f2529l = true;
        this.f2533p = -1;
        this.f2534q = new int[2];
        this.f2535r = new int[2];
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 31) {
            edgeEffect = h.b.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.mEdgeGlowTop = edgeEffect;
        if (i13 >= 31) {
            edgeEffect2 = h.b.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.mEdgeGlowBottom = edgeEffect2;
        this.f2518a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f2521d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f2530m = viewConfiguration.getScaledTouchSlop();
        this.f2531n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2532o = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B, i12, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f2539v = new f0();
        this.f2540w = new b0(this);
        setNestedScrollingEnabled(true);
        ViewCompat.p(this, A);
    }

    public void dispatchNestedScroll(int i12, int i13, int i14, int i15, @Nullable int[] iArr, int i16, @NonNull int[] iArr2) {
        this.f2540w.d(i12, i13, i14, i15, iArr, i16, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NonNull View view, int i12, int i13, int i14, int i15) {
        c(i15, 0, null);
    }

    public void smoothScrollTo(int i12, int i13, boolean z12) {
        smoothScrollTo(i12, i13, 250, z12);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12) {
        if (getChildCount() <= 0) {
            super.addView(view, i12);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void smoothScrollTo(int i12, int i13, int i14, boolean z12) {
        h(i12 - getScrollX(), i13 - getScrollY(), i14, z12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i12) {
        onNestedScrollAccepted(view, view2, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NonNull View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i12, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
