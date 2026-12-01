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
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.view.t0;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyScrollableLayout extends FrameLayout {
    public static final String STICKY_TAG = "sticky";
    public static final String TAP_STOP_FLING_TAG = "tap_stop_fling";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f10126y = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StickyLinearlayout f10127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f10128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f10129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f10131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scroller f10132f;
    boolean forStopFling;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Scroller f10133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Scroller f10134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10137k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10138l;
    Integer lastViewTop;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f10139m;
    ArrayList<com.alibaba.felin.core.sticky.a> mScrollListeners;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10140n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10142p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10143q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.alibaba.felin.core.sticky.b f10144r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10145s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10146t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SavedState f10147u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10148v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10149w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList<StickyTapToStopFlingLinearLayout> f10150x;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10151a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f10151a = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ScrollableLayout.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return com.alibaba.fastjson.serializer.b.c(this.f10151a, "}", sb2);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10151a);
        }
    }

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public interface b {
        void a(StickyScrollableLayout stickyScrollableLayout);

        void b(StickyScrollableLayout stickyScrollableLayout);
    }

    @SuppressLint({"NewApi"})
    public StickyScrollableLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10143q = -1;
        this.f10146t = 0;
        this.f10149w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f10150x = new ArrayList<>();
        c(context);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    public final void a() {
        int iMin;
        float fIntValue;
        float f10;
        View view = this.f10128b;
        if (view == null) {
            return;
        }
        int paddingTop = getPaddingTop() + (getTopForViewRelativeOnlyChild(view) - getScrollY());
        if (this.lastViewTop == null) {
            this.lastViewTop = Integer.valueOf(paddingTop);
        }
        int i10 = this.f10149w;
        if (paddingTop <= i10) {
            this.f10129c = this.f10128b;
        } else {
            this.f10129c = null;
        }
        this.f10127a.setStickView(this.f10128b, i10);
        if (this.f10129c == null) {
            iMin = this.f10149w;
        } else {
            iMin = Math.min(this.f10149w, getPaddingTop() + (getTopForViewRelativeOnlyChild(this.f10128b) - getScrollY()));
        }
        if (iMin <= this.f10149w) {
            float f11 = iMin;
            if (this.f10130d != f11) {
                if (this.f10131e != null) {
                    boolean z10 = paddingTop < this.lastViewTop.intValue();
                    boolean z11 = paddingTop > this.lastViewTop.intValue();
                    if (z10) {
                        float f12 = this.f10149w;
                        float fIntValue2 = this.lastViewTop.intValue();
                        float f13 = paddingTop;
                        if (fIntValue2 >= f13 ? !(f12 < f13 || f12 > fIntValue2) : !(f12 < fIntValue2 || f12 > f13)) {
                            this.f10131e.b(this);
                        } else if (z11) {
                            float f14 = this.f10149w;
                            fIntValue = this.lastViewTop.intValue();
                            f10 = paddingTop;
                            if (fIntValue < f10 ? !(f14 < f10 || f14 > fIntValue) : !(f14 < fIntValue || f14 > f10)) {
                                this.f10131e.a(this);
                            }
                        }
                    } else if (z11) {
                        float f15 = this.f10149w;
                        fIntValue = this.lastViewTop.intValue();
                        f10 = paddingTop;
                        if (fIntValue < f10) {
                        }
                    }
                }
                this.f10130d = f11;
                this.f10128b.setTranslationY(this.f10149w - iMin);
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
            this.f10127a = (StickyLinearlayout) view;
            for (int i10 = 0; i10 < this.f10127a.getChildCount(); i10++) {
                String strValueOf = String.valueOf(this.f10127a.getChildAt(i10).getTag());
                if (strValueOf.contains(STICKY_TAG)) {
                    this.f10128b = this.f10127a.getChildAt(i10);
                }
                if (strValueOf.contains(TAP_STOP_FLING_TAG) && (this.f10127a.getChildAt(i10) instanceof StickyTapToStopFlingLinearLayout)) {
                    this.f10150x.add((StickyTapToStopFlingLinearLayout) this.f10127a.getChildAt(i10));
                }
            }
        }
    }

    public final void c(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        a aVar = f10126y;
        this.f10132f = new Scroller(context, aVar);
        this.f10133g = new Scroller(context, aVar);
        this.f10134h = new Scroller(context, aVar);
        Method method = t0.f1977a;
        this.f10136j = viewConfiguration.getScaledPagingTouchSlop();
        this.f10138l = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10137k = viewConfiguration.getScaledMaximumFlingVelocity();
        setMotionEventSplittingEnabled(false);
        this.f10150x.clear();
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return getScrollY() > 0 && i10 < 0;
    }

    public void clearOnScrollListeners() {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList = this.mScrollListeners;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        boolean z10;
        boolean z11 = true;
        if (this.f10133g.computeScrollOffset()) {
            if (getScrollY() >= getScrollRange()) {
                this.f10133g.forceFinished(true);
                if (this.f10144r != null) {
                    reportScrollStateChange(0, false);
                    this.f10144r.A0(0, (int) this.f10133g.getCurrVelocity());
                } else {
                    reportScrollStateChange(0, true);
                }
            } else {
                int currY = this.f10133g.getCurrY();
                getScrollY();
                if (currY < 0) {
                    currY = 0;
                } else if (currY > getScrollRange()) {
                    currY = getScrollRange();
                }
                if (this.f10133g.getFinalY() - currY >= 20) {
                    reportScrollStateChange(0, true);
                }
                scrollTo(0, currY);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f10134h.computeScrollOffset()) {
            if (d() && getScrollY() > 0) {
                this.f10135i -= this.f10134h.getCurrY();
                float currVelocity = this.f10134h.getCurrVelocity();
                this.f10134h.forceFinished(true);
                if (this.f10135i > 0) {
                    reportScrollStateChange(2, true);
                    this.f10132f.fling(0, getScrollY(), 0, -((int) currVelocity), 0, 0, (-getScrollRange()) * 2, getScrollRange());
                }
            }
            z10 = true;
        }
        if (this.f10132f.computeScrollOffset()) {
            int scrollY = getScrollY();
            int currY2 = this.f10132f.getCurrY();
            int finalY = this.f10132f.getFinalY();
            if (finalY < 0) {
                finalY = 0;
            }
            if (scrollY != currY2) {
                if (currY2 <= 0) {
                    this.f10132f.forceFinished(true);
                    currY2 = 0;
                } else if (currY2 > getScrollRange()) {
                    this.f10132f.forceFinished(true);
                    currY2 = getScrollRange();
                }
                scrollTo(0, currY2);
                if (currY2 - finalY <= 20) {
                    reportScrollStateChange(0, true);
                }
            }
        } else {
            z11 = z10;
        }
        if (z11) {
            postInvalidate();
        }
    }

    public final boolean d() {
        com.alibaba.felin.core.sticky.b bVar = this.f10144r;
        if (bVar == null) {
            return true;
        }
        return bVar.J(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        int i10 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    VelocityTracker velocityTracker = this.f10139m;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    int i11 = this.f10143q;
                    if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                        int y10 = (int) motionEvent.getY(iFindPointerIndex);
                        int x10 = (int) motionEvent.getX(iFindPointerIndex);
                        int i12 = this.f10140n - y10;
                        int i13 = this.f10141o - x10;
                        if (!this.f10142p && Math.abs(i12) < Math.abs(i13)) {
                            super.dispatchTouchEvent(motionEvent);
                            requestDisallowInterceptTouchEvent(true);
                            this.f10140n = y10;
                            this.f10141o = x10;
                            return true;
                        }
                        if (!this.f10142p && Math.abs(i12) > this.f10136j) {
                            this.f10140n = y10;
                            this.f10141o = x10;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f10142p = true;
                            i12 = i12 > 0 ? i12 - this.f10136j : i12 + this.f10136j;
                        }
                        if (this.f10142p) {
                            this.f10140n = y10;
                            this.f10141o = x10;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            if (i12 < 0 && !d()) {
                                super.dispatchTouchEvent(motionEvent);
                                return true;
                            }
                            this.f10142p = true;
                            if (getScrollY() + i12 > getScrollRange()) {
                                super.dispatchTouchEvent(motionEvent);
                                return true;
                            }
                            if (d()) {
                                int action2 = motionEvent.getAction();
                                motionEvent.setAction(3);
                                super.dispatchTouchEvent(motionEvent);
                                motionEvent.setAction(action2);
                            }
                            scrollBy(0, i12);
                            if (d()) {
                                reportScrollStateChange(1, true);
                                return true;
                            }
                        }
                    }
                } else if (action == 3) {
                    VelocityTracker velocityTracker2 = this.f10139m;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f10139m = null;
                    }
                    this.f10142p = false;
                    this.f10143q = -1;
                } else if (action == 5) {
                    VelocityTracker velocityTracker3 = this.f10139m;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    this.f10140n = (int) motionEvent.getY(actionIndex);
                    this.f10143q = motionEvent.getPointerId(actionIndex);
                } else if (action != 6) {
                    VelocityTracker velocityTracker4 = this.f10139m;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                } else {
                    VelocityTracker velocityTracker5 = this.f10139m;
                    if (velocityTracker5 != null) {
                        velocityTracker5.addMovement(motionEvent);
                    }
                    int action3 = (motionEvent.getAction() & 65280) >> 8;
                    if (motionEvent.getPointerId(action3) == this.f10143q) {
                        i10 = action3 == 0 ? 1 : 0;
                        this.f10140n = (int) motionEvent.getY(i10);
                        this.f10143q = motionEvent.getPointerId(i10);
                        VelocityTracker velocityTracker6 = this.f10139m;
                        if (velocityTracker6 != null) {
                            velocityTracker6.clear();
                        }
                    }
                    this.f10140n = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f10143q));
                }
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            VelocityTracker velocityTracker7 = this.f10139m;
            if (velocityTracker7 != null) {
                velocityTracker7.addMovement(motionEvent);
            }
            if (this.f10142p) {
                VelocityTracker velocityTracker8 = this.f10139m;
                velocityTracker8.computeCurrentVelocity(1000, this.f10137k);
                int yVelocity = (int) velocityTracker8.getYVelocity(this.f10143q);
                int i14 = -yVelocity;
                if (Math.abs(yVelocity) >= this.f10138l) {
                    if (i14 <= 0) {
                        if (!d()) {
                            super.dispatchTouchEvent(motionEvent);
                        }
                        this.f10134h.fling(0, getScrollY(), 0, -i14, 0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, 0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
                        this.f10135i = this.f10134h.getFinalY();
                    } else if (d()) {
                        int action4 = motionEvent.getAction();
                        motionEvent.setAction(3);
                        super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(action4);
                        this.f10133g.fling(0, getScrollY(), 0, i14, 0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, 0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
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
            this.f10142p = false;
            this.f10143q = -1;
            VelocityTracker velocityTracker9 = this.f10139m;
            if (velocityTracker9 != null) {
                velocityTracker9.recycle();
                this.f10139m = null;
            }
            return true;
        }
        this.forStopFling = (this.f10132f.isFinished() && this.f10133g.isFinished() && this.f10134h.isFinished()) ? false : true;
        this.f10133g.abortAnimation();
        this.f10134h.abortAnimation();
        this.f10132f.abortAnimation();
        this.f10132f.forceFinished(true);
        this.f10133g.forceFinished(true);
        this.f10134h.forceFinished(true);
        com.alibaba.felin.core.sticky.b bVar = this.f10144r;
        if (bVar != null) {
            bVar.m();
        }
        VelocityTracker velocityTracker10 = this.f10139m;
        if (velocityTracker10 != null) {
            velocityTracker10.recycle();
            this.f10139m = null;
        }
        this.f10143q = motionEvent.getPointerId(0);
        this.f10140n = (int) motionEvent.getY();
        this.f10141o = (int) motionEvent.getX();
        if (this.f10139m == null) {
            this.f10139m = VelocityTracker.obtain();
        }
        this.f10139m.addMovement(motionEvent);
        this.f10142p = !this.f10132f.isFinished();
        if (d()) {
            reportScrollStateChange(0, true);
        }
        while (true) {
            ArrayList<StickyTapToStopFlingLinearLayout> arrayList = this.f10150x;
            if (i10 >= arrayList.size()) {
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            StickyTapToStopFlingLinearLayout stickyTapToStopFlingLinearLayout = arrayList.get(i10);
            if (stickyTapToStopFlingLinearLayout != null) {
                stickyTapToStopFlingLinearLayout.forStopFlip = this.forStopFling;
            }
            i10++;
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
        return this.f10145s;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public void notifyStickyAttributeChanged() {
        b(getChildAt(0));
        a();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        SavedState savedState = this.f10147u;
        if (savedState != null) {
            this.f10148v = savedState.f10151a;
            this.f10147u = null;
        }
        int scrollRange = getScrollRange();
        int i14 = this.f10148v;
        if (i14 > scrollRange) {
            this.f10148v = scrollRange;
        } else if (i14 < 0) {
            this.f10148v = 0;
        }
        b(getChildAt(0));
        a();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            this.f10145s = View.MeasureSpec.getSize(i11);
        } else {
            this.f10145s = -1;
        }
        if (View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            int measuredHeight = getMeasuredHeight();
            if (childAt.getMeasuredHeight() < measuredHeight) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec((measuredHeight - getPaddingTop()) - getPaddingBottom(), 1073741824));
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
        this.f10147u = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        if (getContext().getApplicationInfo().targetSdkVersion <= 18) {
            return super.onSaveInstanceState();
        }
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10151a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList;
        if (i11 == i13 || (arrayList = this.mScrollListeners) == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.mScrollListeners.get(size).a(i11, i13, getScrollRange());
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.f10128b = null;
        this.f10150x.clear();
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
        if (view == this.f10128b) {
            this.f10128b = null;
        }
        this.f10150x.remove(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i10) {
        super.removeViewAt(i10);
        if (getChildAt(i10) == this.f10128b) {
            this.f10128b = null;
        }
        this.f10150x.remove(getChildAt(i10));
    }

    public void reportScrollStateChange(int i10, boolean z10) {
        ArrayList<com.alibaba.felin.core.sticky.a> arrayList;
        if (i10 == this.f10146t || (arrayList = this.mScrollListeners) == null) {
            return;
        }
        this.f10146t = i10;
        if (z10) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).b(this, i10);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        int scrollY = getScrollY();
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 > getScrollRange()) {
            i11 = getScrollRange();
        }
        if (scrollY != i11) {
            onScrollChanged(0, getScrollY(), 0, scrollY);
            super.scrollTo(i10, i11);
            this.f10148v = getScrollY();
            a();
        }
    }

    public void setCanScrollVerticallyDelegate(com.alibaba.felin.core.sticky.b bVar) {
        this.f10144r = bVar;
    }

    public void setStickyPositionY(int i10) {
        this.f10149w = i10;
    }

    public void setStickyViewCallback(b bVar) {
        this.f10131e = bVar;
    }

    public void smoothScrollTo(int i10, int i11) {
        smoothScrollTo(i10, i11, 200);
    }

    public void smoothScrollTo(int i10, int i11, int i12) {
        com.alibaba.felin.core.sticky.b bVar;
        if (!d() && (bVar = this.f10144r) != null) {
            bVar.n();
        }
        this.f10132f.startScroll(0, getScrollY(), 0, i11 - getScrollY(), i12);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            if (view instanceof StickyLinearlayout) {
                super.addView(view, i10);
                b(view);
                return;
            }
            throw new IllegalStateException("Child must be StickyLinearLayout");
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @SuppressLint({"NewApi"})
    public StickyScrollableLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10143q = -1;
        this.f10146t = 0;
        this.f10149w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f10150x = new ArrayList<>();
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
        this.f10143q = -1;
        this.f10146t = 0;
        this.f10149w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f10150x = new ArrayList<>();
        c(context);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            b(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public StickyScrollableLayout(Context context) {
        super(context);
        this.f10143q = -1;
        this.f10146t = 0;
        this.f10149w = 0;
        this.lastViewTop = null;
        this.forStopFling = false;
        this.f10150x = new ArrayList<>();
        c(context);
    }
}
