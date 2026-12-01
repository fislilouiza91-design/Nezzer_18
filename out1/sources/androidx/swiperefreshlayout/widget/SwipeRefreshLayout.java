package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.d0;
import androidx.core.view.d1;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.z;
import androidx.core.widget.k;
import com.alibaba.global.payment.ui.widgets.n0;
import com.aliexpress.adc.ui.impl.page.PullRefreshDelegate;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements d0, c0, z, e0, a0 {
    public static final int[] C = {R.attr.enabled};

    @VisibleForTesting
    static final int CIRCLE_DIAMETER = 40;

    @VisibleForTesting
    static final int CIRCLE_DIAMETER_LARGE = 56;
    public static final int DEFAULT = 1;
    public static final int DEFAULT_SLINGSHOT_DISTANCE = -1;
    public static final int LARGE = 0;
    public final d A;
    public final e B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f3424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f3428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f3429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f3431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f3432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3436m;
    androidx.swiperefreshlayout.widget.a mCircleView;
    int mCurrentTargetOffsetTop;
    int mCustomSlingshotDistance;
    protected int mFrom;
    g mListener;
    boolean mNotify;
    protected int mOriginalOffsetTop;
    CircularProgressDrawable mProgress;
    boolean mRefreshing;
    boolean mScale;
    int mSpinnerOffsetEnd;
    float mStartingScale;
    boolean mUsingCustomStart;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3437n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3438o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DecelerateInterpolator f3439p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3440q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.d f3441r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f3442s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.e f3443t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.e f3444u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.f f3445v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3446w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f f3447x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3448y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final a f3449z;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            g gVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.mRefreshing) {
                swipeRefreshLayout.reset();
                return;
            }
            swipeRefreshLayout.mProgress.setAlpha(255);
            swipeRefreshLayout.mProgress.start();
            if (swipeRefreshLayout.mNotify && (gVar = swipeRefreshLayout.mListener) != null) {
                gVar.onRefresh();
            }
            swipeRefreshLayout.mCurrentTargetOffsetTop = swipeRefreshLayout.mCircleView.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.mScale) {
                return;
            }
            swipeRefreshLayout.startScaleDownAnimation(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.mUsingCustomStart ? swipeRefreshLayout.mSpinnerOffsetEnd - Math.abs(swipeRefreshLayout.mOriginalOffsetTop) : swipeRefreshLayout.mSpinnerOffsetEnd;
            int i10 = swipeRefreshLayout.mFrom;
            swipeRefreshLayout.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout.mCircleView.getTop());
            swipeRefreshLayout.mProgress.setArrowScale(1.0f - f10);
        }
    }

    public class e extends Animation {
        public e() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.moveToStart(f10);
        }
    }

    public interface f {
    }

    public interface g {
        void onRefresh();
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    private void setColorViewAlpha(int i10) {
        this.mCircleView.getBackground().setAlpha(i10);
        this.mProgress.setAlpha(i10);
    }

    public final void a() {
        if (this.f3424a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.mCircleView)) {
                    this.f3424a = childAt;
                    return;
                }
            }
        }
    }

    public final void b(float f10) {
        if (f10 > this.f3426c) {
            d(true, true);
            return;
        }
        this.mRefreshing = false;
        CircularProgressDrawable circularProgressDrawable = this.mProgress;
        CircularProgressDrawable.a aVar = circularProgressDrawable.f3397a;
        aVar.f3407e = 0.0f;
        aVar.f3408f = 0.0f;
        circularProgressDrawable.invalidateSelf();
        boolean z10 = this.mScale;
        c cVar = !z10 ? new c() : null;
        int i10 = this.mCurrentTargetOffsetTop;
        if (z10) {
            this.mFrom = i10;
            this.mStartingScale = this.mCircleView.getScaleX();
            androidx.swiperefreshlayout.widget.f fVar = new androidx.swiperefreshlayout.widget.f(this);
            this.f3445v = fVar;
            fVar.setDuration(150L);
            if (cVar != null) {
                this.mCircleView.f3456a = cVar;
            }
            this.mCircleView.clearAnimation();
            this.mCircleView.startAnimation(this.f3445v);
        } else {
            this.mFrom = i10;
            e eVar = this.B;
            eVar.reset();
            eVar.setDuration(200L);
            eVar.setInterpolator(this.f3439p);
            if (cVar != null) {
                this.mCircleView.f3456a = cVar;
            }
            this.mCircleView.clearAnimation();
            this.mCircleView.startAnimation(eVar);
        }
        this.mProgress.setArrowEnabled(false);
    }

    public final void c(float f10) {
        androidx.swiperefreshlayout.widget.e eVar;
        androidx.swiperefreshlayout.widget.e eVar2;
        this.mProgress.setArrowEnabled(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f3426c));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f3426c;
        int i10 = this.mCustomSlingshotDistance;
        if (i10 <= 0) {
            i10 = this.mUsingCustomStart ? this.mSpinnerOffsetEnd - this.mOriginalOffsetTop : this.mSpinnerOffsetEnd;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.mOriginalOffsetTop + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.mCircleView.getVisibility() != 0) {
            this.mCircleView.setVisibility(0);
        }
        if (!this.mScale) {
            this.mCircleView.setScaleX(1.0f);
            this.mCircleView.setScaleY(1.0f);
        }
        if (this.mScale) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f3426c));
        }
        if (f10 < this.f3426c) {
            if (this.mProgress.getAlpha() > 76 && ((eVar2 = this.f3443t) == null || !eVar2.hasStarted() || eVar2.hasEnded())) {
                androidx.swiperefreshlayout.widget.e eVar3 = new androidx.swiperefreshlayout.widget.e(this, this.mProgress.getAlpha(), 76);
                eVar3.setDuration(300L);
                androidx.swiperefreshlayout.widget.a aVar = this.mCircleView;
                aVar.f3456a = null;
                aVar.clearAnimation();
                this.mCircleView.startAnimation(eVar3);
                this.f3443t = eVar3;
            }
        } else if (this.mProgress.getAlpha() < 255 && ((eVar = this.f3444u) == null || !eVar.hasStarted() || eVar.hasEnded())) {
            androidx.swiperefreshlayout.widget.e eVar4 = new androidx.swiperefreshlayout.widget.e(this, this.mProgress.getAlpha(), 255);
            eVar4.setDuration(300L);
            androidx.swiperefreshlayout.widget.a aVar2 = this.mCircleView;
            aVar2.f3456a = null;
            aVar2.clearAnimation();
            this.mCircleView.startAnimation(eVar4);
            this.f3444u = eVar4;
        }
        CircularProgressDrawable circularProgressDrawable = this.mProgress;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        CircularProgressDrawable.a aVar3 = circularProgressDrawable.f3397a;
        aVar3.f3407e = 0.0f;
        aVar3.f3408f = fMin2;
        circularProgressDrawable.invalidateSelf();
        this.mProgress.setArrowScale(Math.min(1.0f, fMax));
        this.mProgress.setProgressRotation(((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.mCurrentTargetOffsetTop);
    }

    public boolean canChildScrollUp() {
        f fVar = this.f3447x;
        if (fVar != null) {
            return com.aliexpress.adc.sdk.pullrefresh.a.d((PullRefreshDelegate.pullRefreshListener.2.a) ((n0) fVar).f12408a, this, this.f3424a);
        }
        View view = this.f3424a;
        return view instanceof ListView ? k.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    public final void d(boolean z10, boolean z11) {
        if (this.mRefreshing != z10) {
            this.mNotify = z11;
            a();
            this.mRefreshing = z10;
            a aVar = this.f3449z;
            if (!z10) {
                startScaleDownAnimation(aVar);
                return;
            }
            this.mFrom = this.mCurrentTargetOffsetTop;
            d dVar = this.A;
            dVar.reset();
            dVar.setDuration(200L);
            dVar.setInterpolator(this.f3439p);
            if (aVar != null) {
                this.mCircleView.f3456a = aVar;
            }
            this.mCircleView.clearAnimation();
            this.mCircleView.startAnimation(dVar);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f3429f.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f3429f.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f3429f.c(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f3429f.d(i10, i11, i12, i13, iArr, 0, null);
    }

    public final void e(float f10) {
        float f11 = this.f3436m;
        float f12 = f10 - f11;
        float f13 = this.f3425b;
        if (f12 <= f13 || this.f3437n) {
            return;
        }
        this.f3435l = f11 + f13;
        this.f3437n = true;
        this.mProgress.setAlpha(76);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f3440q;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3428e.a();
    }

    public int getProgressCircleDiameter() {
        return this.f3446w;
    }

    public int getProgressViewEndOffset() {
        return this.mSpinnerOffsetEnd;
    }

    public int getProgressViewStartOffset() {
        return this.mOriginalOffsetTop;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f3429f.f(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f3429f.f1946d;
    }

    public boolean isRefreshing() {
        return this.mRefreshing;
    }

    public void moveToStart(float f10) {
        int i10 = this.mFrom;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.mOriginalOffsetTop - i10) * f10))) - this.mCircleView.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        reset();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        a();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !canChildScrollUp() && !this.mRefreshing && !this.f3433j) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f3437n = false;
                    this.f3438o = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f3438o;
                    if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                        e(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.f3437n = false;
                    this.f3438o = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.f3438o) {
                        this.f3438o = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.f3437n;
            }
            setTargetOffsetTopAndBottom(this.mOriginalOffsetTop - this.mCircleView.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f3438o = pointerId;
            this.f3437n = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.f3436m = motionEvent.getY(iFindPointerIndex2);
                return this.f3437n;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f3424a == null) {
            a();
        }
        View view = this.f3424a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.mCircleView.getMeasuredWidth();
        int measuredHeight2 = this.mCircleView.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.mCurrentTargetOffsetTop;
        this.mCircleView.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f3424a == null) {
            a();
        }
        View view = this.f3424a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.mCircleView.measure(View.MeasureSpec.makeMeasureSpec(this.f3446w, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3446w, 1073741824));
        this.f3440q = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.mCircleView) {
                this.f3440q = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.c0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.d0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        dispatchNestedScroll(i10, i11, i12, i13, this.f3431h, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f3431h[1] : i16;
        if (i17 >= 0 || canChildScrollUp()) {
            return;
        }
        float fAbs = this.f3427d + Math.abs(i17);
        this.f3427d = fAbs;
        c(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f3428e.f1953a = i10;
        startNestedScroll(i10 & 2);
        this.f3427d = 0.0f;
        this.f3433j = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.f3450a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.mRefreshing);
    }

    @Override // androidx.core.view.c0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f3428e.f1953a = 0;
        this.f3433j = false;
        float f10 = this.f3427d;
        if (f10 > 0.0f) {
            b(f10);
            this.f3427d = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !canChildScrollUp() && !this.mRefreshing && !this.f3433j) {
            if (actionMasked == 0) {
                this.f3438o = motionEvent.getPointerId(0);
                this.f3437n = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3438o);
                if (iFindPointerIndex >= 0) {
                    if (this.f3437n) {
                        float y10 = (motionEvent.getY(iFindPointerIndex) - this.f3435l) * 0.5f;
                        this.f3437n = false;
                        b(y10);
                    }
                    this.f3438o = -1;
                    return false;
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f3438o);
                if (iFindPointerIndex2 >= 0) {
                    float y11 = motionEvent.getY(iFindPointerIndex2);
                    e(y11);
                    if (this.f3437n) {
                        float f10 = (y11 - this.f3435l) * 0.5f;
                        if (f10 > 0.0f) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            c(f10);
                        }
                    }
                    return true;
                }
            } else if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.f3438o) {
                            this.f3438o = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 >= 0) {
                    this.f3438o = motionEvent.getPointerId(actionIndex2);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f3424a;
        if (view != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            if (!ViewCompat.i.p(view)) {
                if (this.f3448y || (parent = getParent()) == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(z10);
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void reset() {
        this.mCircleView.clearAnimation();
        this.mProgress.stop();
        this.mCircleView.setVisibility(8);
        setColorViewAlpha(255);
        if (this.mScale) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.mOriginalOffsetTop - this.mCurrentTargetOffsetTop);
        }
        this.mCurrentTargetOffsetTop = this.mCircleView.getTop();
    }

    public void setAnimationProgress(float f10) {
        this.mCircleView.setScaleX(f10);
        this.mCircleView.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        a();
        this.mProgress.setColorSchemeColors(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = ContextCompat.b(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f3426c = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        reset();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f3448y = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f3429f.g(z10);
    }

    public void setOnChildScrollUpCallback(@Nullable f fVar) {
        this.f3447x = fVar;
    }

    public void setOnRefreshListener(@Nullable g gVar) {
        this.mListener = gVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i10) {
        this.mCircleView.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i10) {
        setProgressBackgroundColorSchemeColor(ContextCompat.b(getContext(), i10));
    }

    public void setProgressViewEndTarget(boolean z10, int i10) {
        this.mSpinnerOffsetEnd = i10;
        this.mScale = z10;
        this.mCircleView.invalidate();
    }

    public void setProgressViewOffset(boolean z10, int i10, int i11) {
        this.mScale = z10;
        this.mOriginalOffsetTop = i10;
        this.mSpinnerOffsetEnd = i11;
        this.mUsingCustomStart = true;
        reset();
        this.mRefreshing = false;
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.mRefreshing == z10) {
            d(z10, false);
            return;
        }
        this.mRefreshing = z10;
        setTargetOffsetTopAndBottom((!this.mUsingCustomStart ? this.mSpinnerOffsetEnd + this.mOriginalOffsetTop : this.mSpinnerOffsetEnd) - this.mCurrentTargetOffsetTop);
        this.mNotify = false;
        a aVar = this.f3449z;
        this.mCircleView.setVisibility(0);
        this.mProgress.setAlpha(255);
        androidx.swiperefreshlayout.widget.d dVar = new androidx.swiperefreshlayout.widget.d(this);
        this.f3441r = dVar;
        dVar.setDuration(this.f3434k);
        if (aVar != null) {
            this.mCircleView.f3456a = aVar;
        }
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.f3441r);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f3446w = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f3446w = (int) (displayMetrics.density * 40.0f);
            }
            this.mCircleView.setImageDrawable(null);
            this.mProgress.setStyle(i10);
            this.mCircleView.setImageDrawable(this.mProgress);
        }
    }

    public void setSlingshotDistance(@Px int i10) {
        this.mCustomSlingshotDistance = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.mCircleView.bringToFront();
        ViewCompat.j(i10, this.mCircleView);
        this.mCurrentTargetOffsetTop = this.mCircleView.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f3429f.h(i10, 0);
    }

    public void startScaleDownAnimation(Animation.AnimationListener animationListener) {
        b bVar = new b();
        this.f3442s = bVar;
        bVar.setDuration(150L);
        androidx.swiperefreshlayout.widget.a aVar = this.mCircleView;
        aVar.f3456a = animationListener;
        aVar.clearAnimation();
        this.mCircleView.startAnimation(this.f3442s);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f3429f.i(0);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3450a;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f3450a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f3450a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f3450a = parcel.readByte() != 0;
        }
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRefreshing = false;
        this.f3426c = -1.0f;
        this.f3430g = new int[2];
        this.f3431h = new int[2];
        this.f3432i = new int[2];
        this.f3438o = -1;
        this.f3440q = -1;
        this.f3449z = new a();
        this.A = new d();
        this.B = new e();
        this.f3425b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f3434k = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f3439p = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3446w = (int) (displayMetrics.density * 40.0f);
        androidx.swiperefreshlayout.widget.a aVar = new androidx.swiperefreshlayout.widget.a(getContext());
        float f10 = aVar.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = aVar.getContext().obtainStyledAttributes(com.aliexpress.app.d.z3);
        aVar.f3457b = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.i.s(aVar, f10 * 4.0f);
        shapeDrawable.getPaint().setColor(aVar.f3457b);
        ViewCompat.d.q(aVar, shapeDrawable);
        this.mCircleView = aVar;
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        this.mProgress = circularProgressDrawable;
        circularProgressDrawable.setStyle(1);
        this.mCircleView.setImageDrawable(this.mProgress);
        this.mCircleView.setVisibility(8);
        addView(this.mCircleView);
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.mSpinnerOffsetEnd = i10;
        this.f3426c = i10;
        this.f3428e = new f0();
        this.f3429f = new b0(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f3446w;
        this.mCurrentTargetOffsetTop = i11;
        this.mOriginalOffsetTop = i11;
        moveToStart(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return i12 == 0 && dispatchNestedPreScroll(i10, i11, iArr, iArr2);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return i14 == 0 && this.f3429f.d(i10, i11, i12, i13, iArr, i14, null);
    }

    public boolean hasNestedScrollingParent(int i10) {
        return i10 == 0 && hasNestedScrollingParent();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f3427d;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f3427d = 0.0f;
                } else {
                    this.f3427d = f10 - f11;
                    iArr[1] = i11;
                }
                c(this.f3427d);
            }
        }
        if (this.mUsingCustomStart && i11 > 0 && this.f3427d == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.mCircleView.setVisibility(8);
        }
        int i12 = i10 - iArr[0];
        int i13 = i11 - iArr[1];
        int[] iArr2 = this.f3430g;
        if (dispatchNestedPreScroll(i12, i13, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.mRefreshing || (i10 & 2) == 0) ? false : true;
    }

    public boolean startNestedScroll(int i10, int i11) {
        return i11 == 0 && startNestedScroll(i10);
    }

    @Override // androidx.core.view.z
    public void stopNestedScroll(int i10) {
        if (i10 == 0) {
            stopNestedScroll();
        }
    }

    public void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        if (i14 == 0) {
            this.f3429f.d(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.c0
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, i14, this.f3432i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f3432i);
    }
}
