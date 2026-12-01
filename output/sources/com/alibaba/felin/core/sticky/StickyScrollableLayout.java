package com.alibaba.felin.core.sticky;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.view.t0;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.webview.export.extension.UCCore;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyScrollableLayout extends FrameLayout {
    public static final String STICKY_TAG = "sticky";
    public static final String TAP_STOP_FLING_TAG = "tap_stop_fling";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f12235y = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StickyLinearlayout f12236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f12237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f12238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f12240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scroller f12241f;
    boolean forStopFling;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Scroller f12242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Scroller f12243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12247l;
    Integer lastViewTop;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f12248m;
    ArrayList<com.alibaba.felin.core.sticky.a> mScrollListeners;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.alibaba.felin.core.sticky.b f12253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SavedState f12256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12257v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12258w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList<StickyTapToStopFlingLinearLayout> f12259x;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12260a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f12260a = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ScrollableLayout.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return com.alibaba.fastjson.serializer.b.c(this.f12260a, "}", sb2);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f12260a);
        }
    }

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            float f13 = f12 - 1.0f;
            return (f13 * f13 * f13 * f13 * f13) + 1.0f;
        }
    }

    public interface b {
        void a(StickyScrollableLayout stickyScrollableLayout);

        void b(StickyScrollableLayout stickyScrollableLayout);
    }

    @SuppressLint({"NewApi"})
    public StickyScrollableLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f12252q = -1;
        this.f12255t = 0;
        this.f12258w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f12259x = new ArrayList<>();
        c(context);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    public final void a() {
        int iMin;
        float fIntValue;
        float f12;
        View view = this.f12237b;
        if (view == null) {
            return;
        }
        int paddingTop = getPaddingTop() + (getTopForViewRelativeOnlyChild(view) - getScrollY());
        if (this.lastViewTop == null) {
            this.lastViewTop = Integer.valueOf(paddingTop);
        }
        int i12 = this.f12258w;
        if (paddingTop <= i12) {
            this.f12238c = this.f12237b;
        } else {
            this.f12238c = null;
        }
        this.f12236a.setStickView(this.f12237b, i12);
        if (this.f12238c == null) {
            iMin = this.f12258w;
        } else {
            iMin = Math.min(this.f12258w, getPaddingTop() + (getTopForViewRelativeOnlyChild(this.f12237b) - getScrollY()));
        }
        if (iMin <= this.f12258w) {
            float f13 = iMin;
            if (this.f12239d != f13) {
                if (this.f12240e != null) {
                    boolean z12 = paddingTop < this.lastViewTop.intValue();
                    boolean z13 = paddingTop > this.lastViewTop.intValue();
                    if (z12) {
                        float f14 = this.f12258w;
                        float fIntValue2 = this.lastViewTop.intValue();
                        float f15 = paddingTop;
                        if (fIntValue2 >= f15 ? !(f14 < f15 || f14 > fIntValue2) : !(f14 < fIntValue2 || f14 > f15)) {
                            this.f12240e.b(this);
                        } else if (z13) {
                            float f16 = this.f12258w;
                            fIntValue = this.lastViewTop.intValue();
                            f12 = paddingTop;
                            if (fIntValue < f12 ? !(f16 < f12 || f16 > fIntValue) : !(f16 < fIntValue || f16 > f12)) {
                                this.f12240e.a(this);
                            }
                        }
                    } else if (z13) {
                        float f17 = this.f12258w;
                        fIntValue = this.lastViewTop.intValue();
                        f12 = paddingTop;
                        if (fIntValue < f12) {
                        }
                    }
                }
                this.f12239d = f13;
                this.f12237b.setTranslationY(this.f12258w - iMin);
            }
        }
        this.lastViewTop = Integer.valueOf(paddingTop);
    }

    public void addOnScrollListener(com.alibaba.felin.core.sticky.a aVar) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList<>();
        }
        this.mScrollListeners.add(aVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        if (!(view instanceof StickyLinearlayout)) {
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        super.addView(view);
        b(view);
    }

    public final void b(View view) {
        if (view instanceof StickyLinearlayout) {
            this.f12236a = (StickyLinearlayout) view;
            for (int i12 = 0; i12 < this.f12236a.getChildCount(); i12++) {
                String strValueOf = String.valueOf(this.f12236a.getChildAt(i12).getTag());
                if (strValueOf.contains("sticky")) {
                    this.f12237b = this.f12236a.getChildAt(i12);
                }
                if (strValueOf.contains(TAP_STOP_FLING_TAG) && (this.f12236a.getChildAt(i12) instanceof StickyTapToStopFlingLinearLayout)) {
                    this.f12259x.add((StickyTapToStopFlingLinearLayout) this.f12236a.getChildAt(i12));
                }
            }
        }
    }

    public final void c(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        a aVar = f12235y;
        this.f12241f = new Scroller(context, aVar);
        this.f12242g = new Scroller(context, aVar);
        this.f12243h = new Scroller(context, aVar);
        Method method = t0.f2505a;
        this.f12245j = viewConfiguration.getScaledPagingTouchSlop();
        this.f12247l = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12246k = viewConfiguration.getScaledMaximumFlingVelocity();
        setMotionEventSplittingEnabled(false);
        this.f12259x.clear();
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i12) {
        return getScrollY() > 0 && i12 < 0;
    }

    public void clearOnScrollListeners() {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList = this.mScrollListeners;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        boolean z12;
        boolean z13 = true;
        if (this.f12242g.computeScrollOffset()) {
            if (getScrollY() >= getScrollRange()) {
                this.f12242g.forceFinished(true);
                if (this.f12253r != null) {
                    reportScrollStateChange(0, false);
                    this.f12253r.A0(0, (int) this.f12242g.getCurrVelocity());
                } else {
                    reportScrollStateChange(0, true);
                }
            } else {
                int currY = this.f12242g.getCurrY();
                getScrollY();
                if (currY < 0) {
                    currY = 0;
                } else if (currY > getScrollRange()) {
                    currY = getScrollRange();
                }
                if (this.f12242g.getFinalY() - currY >= 20) {
                    reportScrollStateChange(0, true);
                }
                scrollTo(0, currY);
            }
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f12243h.computeScrollOffset()) {
            if (d() && getScrollY() > 0) {
                this.f12244i -= this.f12243h.getCurrY();
                float currVelocity = this.f12243h.getCurrVelocity();
                this.f12243h.forceFinished(true);
                if (this.f12244i > 0) {
                    reportScrollStateChange(2, true);
                    this.f12241f.fling(0, getScrollY(), 0, -((int) currVelocity), 0, 0, (-getScrollRange()) * 2, getScrollRange());
                }
            }
            z12 = true;
        }
        if (this.f12241f.computeScrollOffset()) {
            int scrollY = getScrollY();
            int currY2 = this.f12241f.getCurrY();
            int finalY = this.f12241f.getFinalY();
            if (finalY < 0) {
                finalY = 0;
            }
            if (scrollY != currY2) {
                if (currY2 <= 0) {
                    this.f12241f.forceFinished(true);
                    currY2 = 0;
                } else if (currY2 > getScrollRange()) {
                    this.f12241f.forceFinished(true);
                    currY2 = getScrollRange();
                }
                scrollTo(0, currY2);
                if (currY2 - finalY <= 20) {
                    reportScrollStateChange(0, true);
                }
            }
        } else {
            z13 = z12;
        }
        if (z13) {
            postInvalidate();
        }
    }

    public final boolean d() {
        com.alibaba.felin.core.sticky.b bVar = this.f12253r;
        if (bVar == null) {
            return true;
        }
        return bVar.J(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        int i12 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    VelocityTracker velocityTracker = this.f12248m;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    int i13 = this.f12252q;
                    if (i13 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i13)) != -1) {
                        int y12 = (int) motionEvent.getY(iFindPointerIndex);
                        int x12 = (int) motionEvent.getX(iFindPointerIndex);
                        int i14 = this.f12249n - y12;
                        int i15 = this.f12250o - x12;
                        if (!this.f12251p && Math.abs(i14) < Math.abs(i15)) {
                            super.dispatchTouchEvent(motionEvent);
                            requestDisallowInterceptTouchEvent(true);
                            this.f12249n = y12;
                            this.f12250o = x12;
                            return true;
                        }
                        if (!this.f12251p && Math.abs(i14) > this.f12245j) {
                            this.f12249n = y12;
                            this.f12250o = x12;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f12251p = true;
                            i14 = i14 > 0 ? i14 - this.f12245j : i14 + this.f12245j;
                        }
                        if (this.f12251p) {
                            this.f12249n = y12;
                            this.f12250o = x12;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            if (i14 < 0 && !d()) {
                                super.dispatchTouchEvent(motionEvent);
                                return true;
                            }
                            this.f12251p = true;
                            if (getScrollY() + i14 > getScrollRange()) {
                                super.dispatchTouchEvent(motionEvent);
                                return true;
                            }
                            if (d()) {
                                int action2 = motionEvent.getAction();
                                motionEvent.setAction(3);
                                super.dispatchTouchEvent(motionEvent);
                                motionEvent.setAction(action2);
                            }
                            scrollBy(0, i14);
                            if (d()) {
                                reportScrollStateChange(1, true);
                                return true;
                            }
                        }
                    }
                } else if (action == 3) {
                    VelocityTracker velocityTracker2 = this.f12248m;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f12248m = null;
                    }
                    this.f12251p = false;
                    this.f12252q = -1;
                } else if (action == 5) {
                    VelocityTracker velocityTracker3 = this.f12248m;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    this.f12249n = (int) motionEvent.getY(actionIndex);
                    this.f12252q = motionEvent.getPointerId(actionIndex);
                } else if (action != 6) {
                    VelocityTracker velocityTracker4 = this.f12248m;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                } else {
                    VelocityTracker velocityTracker5 = this.f12248m;
                    if (velocityTracker5 != null) {
                        velocityTracker5.addMovement(motionEvent);
                    }
                    int action3 = (motionEvent.getAction() & 65280) >> 8;
                    if (motionEvent.getPointerId(action3) == this.f12252q) {
                        i12 = action3 == 0 ? 1 : 0;
                        this.f12249n = (int) motionEvent.getY(i12);
                        this.f12252q = motionEvent.getPointerId(i12);
                        VelocityTracker velocityTracker6 = this.f12248m;
                        if (velocityTracker6 != null) {
                            velocityTracker6.clear();
                        }
                    }
                    this.f12249n = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f12252q));
                }
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            VelocityTracker velocityTracker7 = this.f12248m;
            if (velocityTracker7 != null) {
                velocityTracker7.addMovement(motionEvent);
            }
            if (this.f12251p) {
                VelocityTracker velocityTracker8 = this.f12248m;
                velocityTracker8.computeCurrentVelocity(1000, this.f12246k);
                int yVelocity = (int) velocityTracker8.getYVelocity(this.f12252q);
                int i16 = -yVelocity;
                if (Math.abs(yVelocity) >= this.f12247l) {
                    if (i16 <= 0) {
                        if (!d()) {
                            super.dispatchTouchEvent(motionEvent);
                        }
                        this.f12243h.fling(0, getScrollY(), 0, -i16, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                        this.f12244i = this.f12243h.getFinalY();
                    } else if (d()) {
                        int action4 = motionEvent.getAction();
                        motionEvent.setAction(3);
                        super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(action4);
                        this.f12242g.fling(0, getScrollY(), 0, i16, 0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                    } else {
                        super.dispatchTouchEvent(motionEvent);
                    }
                    invalidate();
                } else if (d()) {
                    reportScrollStateChange(0, true);
                }
            } else {
                super.dispatchTouchEvent(motionEvent);
            }
            this.f12251p = false;
            this.f12252q = -1;
            VelocityTracker velocityTracker9 = this.f12248m;
            if (velocityTracker9 != null) {
                velocityTracker9.recycle();
                this.f12248m = null;
            }
            return true;
        }
        this.forStopFling = (this.f12241f.isFinished() && this.f12242g.isFinished() && this.f12243h.isFinished()) ? false : true;
        this.f12242g.abortAnimation();
        this.f12243h.abortAnimation();
        this.f12241f.abortAnimation();
        this.f12241f.forceFinished(true);
        this.f12242g.forceFinished(true);
        this.f12243h.forceFinished(true);
        com.alibaba.felin.core.sticky.b bVar = this.f12253r;
        if (bVar != null) {
            bVar.m();
        }
        VelocityTracker velocityTracker10 = this.f12248m;
        if (velocityTracker10 != null) {
            velocityTracker10.recycle();
            this.f12248m = null;
        }
        this.f12252q = motionEvent.getPointerId(0);
        this.f12249n = (int) motionEvent.getY();
        this.f12250o = (int) motionEvent.getX();
        if (this.f12248m == null) {
            this.f12248m = VelocityTracker.obtain();
        }
        this.f12248m.addMovement(motionEvent);
        this.f12251p = !this.f12241f.isFinished();
        if (d()) {
            reportScrollStateChange(0, true);
        }
        while (true) {
            ArrayList<StickyTapToStopFlingLinearLayout> arrayList = this.f12259x;
            if (i12 >= arrayList.size()) {
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            StickyTapToStopFlingLinearLayout stickyTapToStopFlingLinearLayout = arrayList.get(i12);
            if (stickyTapToStopFlingLinearLayout != null) {
                stickyTapToStopFlingLinearLayout.forStopFlip = this.forStopFling;
            }
            i12++;
        }
    }

    public int getBottomForViewRelativeOnlyChild(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    public int getLeftForViewRelativeOnlyChild(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    public int getRightForViewRelativeOnlyChild(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    public int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }
        return 0;
    }

    public int getScrolledBottom() {
        return Math.max(getMeasuredHeight() + getScrollY(), 0);
    }

    public int getScrolledTop() {
        return Math.max(getScrollY(), 0);
    }

    public int getTopForViewRelativeOnlyChild(View view) {
        int top = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    public int getViewRectHeight() {
        return this.f12254s;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i12, int i13) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i12, int i13, int i14, int i15) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i13, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public void notifyStickyAttributeChanged() {
        b(getChildAt(0));
        a();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        SavedState savedState = this.f12256u;
        if (savedState != null) {
            this.f12257v = savedState.f12260a;
            this.f12256u = null;
        }
        int scrollRange = getScrollRange();
        int i16 = this.f12257v;
        if (i16 > scrollRange) {
            this.f12257v = scrollRange;
        } else if (i16 < 0) {
            this.f12257v = 0;
        }
        b(getChildAt(0));
        a();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        if (View.MeasureSpec.getMode(i13) == 1073741824) {
            this.f12254s = View.MeasureSpec.getSize(i13);
        } else {
            this.f12254s = -1;
        }
        if (View.MeasureSpec.getMode(i13) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            int measuredHeight = getMeasuredHeight();
            if (childAt.getMeasuredHeight() < measuredHeight) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec((measuredHeight - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (getContext().getApplicationInfo().targetSdkVersion <= 18) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f12256u = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        if (getContext().getApplicationInfo().targetSdkVersion <= 18) {
            return super.onSaveInstanceState();
        }
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12260a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i12, int i13, int i14, int i15) {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList;
        if (i13 == i15 || (arrayList = this.mScrollListeners) == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.mScrollListeners.get(size).a(i13, i15, getScrollRange());
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.f12237b = null;
        this.f12259x.clear();
    }

    public void removeOnScrollListener(com.alibaba.felin.core.sticky.a aVar) {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList = this.mScrollListeners;
        if (arrayList != null) {
            arrayList.remove(aVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (view == this.f12237b) {
            this.f12237b = null;
        }
        this.f12259x.remove(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i12) {
        super.removeViewAt(i12);
        if (getChildAt(i12) == this.f12237b) {
            this.f12237b = null;
        }
        this.f12259x.remove(getChildAt(i12));
    }

    public void reportScrollStateChange(int i12, boolean z12) {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList;
        if (i12 == this.f12255t || (arrayList = this.mScrollListeners) == null) {
            return;
        }
        this.f12255t = i12;
        if (z12) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).b(this, i12);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i12, int i13) {
        int scrollY = getScrollY();
        if (i13 < 0) {
            i13 = 0;
        }
        if (i13 > getScrollRange()) {
            i13 = getScrollRange();
        }
        if (scrollY != i13) {
            onScrollChanged(0, getScrollY(), 0, scrollY);
            super.scrollTo(i12, i13);
            this.f12257v = getScrollY();
            a();
        }
    }

    public void setCanScrollVerticallyDelegate(com.alibaba.felin.core.sticky.b bVar) {
        this.f12253r = bVar;
    }

    public void setStickyPositionY(int i12) {
        this.f12258w = i12;
    }

    public void setStickyViewCallback(b bVar) {
        this.f12240e = bVar;
    }

    public void smoothScrollTo(int i12, int i13) {
        smoothScrollTo(i12, i13, 200);
    }

    public void smoothScrollTo(int i12, int i13, int i14) {
        com.alibaba.felin.core.sticky.b bVar;
        if (!d() && (bVar = this.f12253r) != null) {
            bVar.n();
        }
        this.f12241f.startScroll(0, getScrollY(), 0, i13 - getScrollY(), i14);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12) {
        if (getChildCount() <= 0) {
            if (view instanceof StickyLinearlayout) {
                super.addView(view, i12);
                b(view);
                return;
            }
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @SuppressLint({"NewApi"})
    public StickyScrollableLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12252q = -1;
        this.f12255t = 0;
        this.f12258w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f12259x = new ArrayList<>();
        c(context);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            if (view instanceof StickyLinearlayout) {
                super.addView(view, layoutParams);
                b(view);
                return;
            }
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public StickyScrollableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12252q = -1;
        this.f12255t = 0;
        this.f12258w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f12259x = new ArrayList<>();
        c(context);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i12, layoutParams);
            b(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public StickyScrollableLayout(Context context) {
        super(context);
        this.f12252q = -1;
        this.f12255t = 0;
        this.f12258w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f12259x = new ArrayList<>();
        c(context);
    }
}
