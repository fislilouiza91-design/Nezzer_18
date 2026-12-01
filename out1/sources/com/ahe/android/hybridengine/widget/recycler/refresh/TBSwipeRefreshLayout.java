package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.widget.recycler.WaterfallLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"ClickableViewAccessibility"})
public class TBSwipeRefreshLayout extends ViewGroup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int K = 72;
    public static int L = 50;
    public static int M = 100;
    public static int N = 20;
    public static final int[] O = {2130970587, 2130970588, 2130970589, 2130970584, 2130970583, 2130970585, 2130970586};
    public boolean A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public final int I;
    public final a J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f5979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TBAbsRefreshHeader f5980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TBLoadMoreFooter f5981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f5984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f5985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5991m;
    protected int mCurrentTargetOffsetTop;
    protected float mDensity;
    protected DisplayMetrics mDisplayMetrics;
    protected int mFooterViewHeight;
    protected int mFooterViewWidth;
    protected int mFrom;
    protected int mHeaderViewHeight;
    protected int mHeaderViewWidth;
    protected int mOriginalOffsetTop;
    protected int mRefreshOffset;
    protected int mTouchSlop;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f5998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5999u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6000v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6001w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6002x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final DecelerateInterpolator f6003y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f6004z;

    public class a implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-644849642")) {
                iSurgeon.surgeon$dispatch("-644849642", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "573883097")) {
                iSurgeon.surgeon$dispatch("573883097", new Object[]{this, animator});
                return;
            }
            TBSwipeRefreshLayout tBSwipeRefreshLayout = TBSwipeRefreshLayout.this;
            if (tBSwipeRefreshLayout.f5980b != null) {
                if (tBSwipeRefreshLayout.f5991m) {
                    if (tBSwipeRefreshLayout.f5989k && tBSwipeRefreshLayout.f5984f != null) {
                        tBSwipeRefreshLayout.f5984f.onRefresh();
                    }
                    tBSwipeRefreshLayout.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
                } else {
                    tBSwipeRefreshLayout.i(tBSwipeRefreshLayout.mOriginalOffsetTop - tBSwipeRefreshLayout.mCurrentTargetOffsetTop);
                }
                tBSwipeRefreshLayout.mCurrentTargetOffsetTop = tBSwipeRefreshLayout.f5980b.getTop();
                tBSwipeRefreshLayout.j();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1668725973")) {
                iSurgeon.surgeon$dispatch("1668725973", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "301440498")) {
                iSurgeon.surgeon$dispatch("301440498", new Object[]{this, animator});
            }
        }
    }

    public class b implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-240012676")) {
                    iSurgeon.surgeon$dispatch("-240012676", new Object[]{this});
                } else {
                    TBSwipeRefreshLayout.this.setRefreshing(false);
                }
            }
        }

        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1621531544")) {
                iSurgeon.surgeon$dispatch("1621531544", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1781922153")) {
                iSurgeon.surgeon$dispatch("-1781922153", new Object[]{this, animator});
                return;
            }
            TBSwipeRefreshLayout tBSwipeRefreshLayout = TBSwipeRefreshLayout.this;
            tBSwipeRefreshLayout.J.onAnimationEnd(animator);
            new Handler(Looper.getMainLooper()).postDelayed(new a(), tBSwipeRefreshLayout.f6004z);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-359860137")) {
                iSurgeon.surgeon$dispatch("-359860137", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-179639760")) {
                iSurgeon.surgeon$dispatch("-179639760", new Object[]{this, animator});
            }
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-71488251")) {
                iSurgeon.surgeon$dispatch("-71488251", new Object[]{this, valueAnimator});
                return;
            }
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            TBSwipeRefreshLayout tBSwipeRefreshLayout = TBSwipeRefreshLayout.this;
            tBSwipeRefreshLayout.i(iIntValue - tBSwipeRefreshLayout.f5980b.getTop());
        }
    }

    public interface d {
    }

    public interface e {
        void a(int i10);

        void b(TBAbsRefreshHeader.RefreshState refreshState, TBAbsRefreshHeader.RefreshState refreshState2);

        void onRefresh();
    }

    public interface f {
    }

    public TBSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ f access$1000(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        tBSwipeRefreshLayout.getClass();
        return null;
    }

    public final void a(int i10, Animator.AnimatorListener animatorListener) {
        int iAbs;
        int iAbs2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671299924")) {
            iSurgeon.surgeon$dispatch("-1671299924", new Object[]{this, Integer.valueOf(i10), animatorListener});
            return;
        }
        this.mFrom = i10;
        if (this.f5999u) {
            iAbs = this.mHeaderViewHeight - Math.abs(this.mOriginalOffsetTop);
            iAbs2 = this.mRefreshOffset;
        } else {
            iAbs = this.mHeaderViewHeight;
            iAbs2 = Math.abs(this.mOriginalOffsetTop);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mFrom, iAbs - iAbs2);
        if (animatorListener != null) {
            valueAnimatorOfInt.addListener(animatorListener);
        }
        valueAnimatorOfInt.addUpdateListener(new c());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(this.f6003y);
        valueAnimatorOfInt.start();
    }

    public final void b(int i10, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643432948")) {
            iSurgeon.surgeon$dispatch("643432948", new Object[]{this, Integer.valueOf(i10), aVar});
            return;
        }
        this.mFrom = i10;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, this.mOriginalOffsetTop);
        valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.d(this));
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(this.f6003y);
        if (aVar != null) {
            valueAnimatorOfInt.addListener(aVar);
        }
        valueAnimatorOfInt.start();
    }

    @TargetApi(11)
    public final void c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795795127")) {
            iSurgeon.surgeon$dispatch("1795795127", new Object[]{this, Integer.valueOf(i10), 0});
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, 0);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.b(this));
        valueAnimatorOfInt.addListener(new com.ahe.android.hybridengine.widget.recycler.refresh.c(this));
        valueAnimatorOfInt.setInterpolator(this.f6003y);
        valueAnimatorOfInt.start();
    }

    public void createFooterView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996886051")) {
            iSurgeon.surgeon$dispatch("996886051", new Object[]{this});
            return;
        }
        this.f5981c = new TBDefaultLoadMoreFooter(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.mFooterViewHeight);
        layoutParams.addRule(14);
        layoutParams.addRule(10);
        addView(this.f5981c, layoutParams);
    }

    public void createHeaderView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650984177")) {
            iSurgeon.surgeon$dispatch("1650984177", new Object[]{this});
            return;
        }
        TBRefreshHeader tBRefreshHeader = new TBRefreshHeader(getContext());
        this.f5980b = tBRefreshHeader;
        e eVar = this.f5984f;
        if (eVar != null) {
            tBRefreshHeader.setPullRefreshListener(eVar);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        addView(this.f5980b, layoutParams);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368553936")) {
            iSurgeon.surgeon$dispatch("368553936", new Object[]{this});
            return;
        }
        if (this.f5979a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f5980b) && !childAt.equals(this.f5981c)) {
                    this.f5979a = childAt;
                    return;
                }
            }
        }
    }

    public final float e(MotionEvent motionEvent, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083938078")) {
            return ((Float) iSurgeon.surgeon$dispatch("1083938078", new Object[]{this, motionEvent, Integer.valueOf(i10)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getY(iFindPointerIndex);
    }

    public void enableLoadMore(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023624339")) {
            iSurgeon.surgeon$dispatch("1023624339", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f5987i = z10;
        if (z10 && this.f5981c == null) {
            createFooterView();
        }
    }

    public void enablePullRefresh(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925596036")) {
            iSurgeon.surgeon$dispatch("-925596036", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f5986h = z10;
        if (z10 && this.f5980b == null) {
            createHeaderView();
        }
    }

    public void enableSecondFloor(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727652194")) {
            iSurgeon.surgeon$dispatch("-727652194", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5988j = z10;
        }
    }

    public void enableTargetOffset(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109787580")) {
            iSurgeon.surgeon$dispatch("1109787580", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5999u = z10;
        }
    }

    public final int f(MotionEvent motionEvent, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548564639")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-548564639", new Object[]{this, motionEvent, Integer.valueOf(i10)})).intValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex == -1) {
            this.f5994p = -1;
        }
        return iFindPointerIndex;
    }

    public final void g(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464354033")) {
            iSurgeon.surgeon$dispatch("1464354033", new Object[]{this, motionEvent});
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5994p) {
            int i10 = actionIndex != 0 ? 0 : 1;
            this.B = motionEvent.getY(i10);
            this.f5994p = motionEvent.getPointerId(i10);
        }
        int iF = f(motionEvent, this.f5994p);
        if (this.f5994p == -1) {
            return;
        }
        this.B = motionEvent.getY(iF);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451514780")) {
            return ((Integer) iSurgeon.surgeon$dispatch("451514780", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        int i13 = this.f5982d;
        if (i13 < 0 && this.f5983e < 0) {
            return i11;
        }
        if (i13 < 0 || (i12 = this.f5983e) < 0) {
            if (i13 < 0) {
                i13 = this.f5983e;
            }
            if (i11 == i10 - 1) {
                return i13;
            }
            return i11 >= i13 ? i11 + 1 : i11;
        }
        if (i11 == i10 - 2) {
            return i13;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        int i14 = i12 > i13 ? i12 : i13;
        if (i12 < i13) {
            i13 = i12;
        }
        if (i11 < i13 || i11 >= i14 - 1) {
            return (i11 >= i14 || i11 == i14 - 1) ? i11 + 2 : i11;
        }
        return i11 + 1;
    }

    public float getDistanceToRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1949302970") ? ((Float) iSurgeon.surgeon$dispatch("1949302970", new Object[]{this})).floatValue() : this.f5996r;
    }

    public float getDistanceToSecondFloor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807515011") ? ((Float) iSurgeon.surgeon$dispatch("-1807515011", new Object[]{this})).floatValue() : this.f5997s;
    }

    public int getFooterViewHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2108225215") ? ((Integer) iSurgeon.surgeon$dispatch("-2108225215", new Object[]{this})).intValue() : this.mFooterViewHeight;
    }

    public int getHeaderViewHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-309267057") ? ((Integer) iSurgeon.surgeon$dispatch("-309267057", new Object[]{this})).intValue() : this.mHeaderViewHeight;
    }

    public TBLoadMoreFooter getLoadMoreFooter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1984320415") ? (TBLoadMoreFooter) iSurgeon.surgeon$dispatch("-1984320415", new Object[]{this}) : this.f5981c;
    }

    public TBAbsRefreshHeader getRefresHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160521853") ? (TBAbsRefreshHeader) iSurgeon.surgeon$dispatch("160521853", new Object[]{this}) : this.f5980b;
    }

    public int getRefreshOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-338677254") ? ((Integer) iSurgeon.surgeon$dispatch("-338677254", new Object[]{this})).intValue() : this.mRefreshOffset;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426756466")) {
            iSurgeon.surgeon$dispatch("1426756466", new Object[]{this});
            return;
        }
        this.f5981c.setVisibility(0);
        this.f5981c.bringToFront();
        this.f5981c.offsetTopAndBottom(-this.f6000v);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "10743815")) {
            iSurgeon2.surgeon$dispatch("10743815", new Object[]{this});
        }
    }

    public final void i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156014141")) {
            iSurgeon.surgeon$dispatch("-1156014141", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f5980b.bringToFront();
        this.f5980b.offsetTopAndBottom(i10);
        this.f5979a.offsetTopAndBottom(i10);
        this.mCurrentTargetOffsetTop = this.f5980b.getTop();
        j();
    }

    public boolean isChildScrollToBottom() {
        int lastVisiblePosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904898890")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("904898890", new Object[]{this})).booleanValue();
        }
        if (isChildScrollToTop()) {
            return false;
        }
        View view = this.f5979a;
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int itemCount = recyclerView.getAdapter().getItemCount();
            if (!(layoutManager instanceof LinearLayoutManager) || itemCount <= 0) {
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    int[] iArr = new int[2];
                    ((StaggeredGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPositions(iArr);
                    if (Math.max(iArr[0], iArr[1]) == itemCount - 1) {
                        return true;
                    }
                }
            } else if (((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() == itemCount - 1) {
                return true;
            }
            return false;
        }
        if (view instanceof AbsListView) {
            AbsListView absListView = (AbsListView) view;
            int count = ((ListAdapter) absListView.getAdapter()).getCount();
            return (absListView.getFirstVisiblePosition() != 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop()) && (lastVisiblePosition = absListView.getLastVisiblePosition()) > 0 && count > 0 && lastVisiblePosition == count - 1;
        }
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            View childAt = scrollView.getChildAt(scrollView.getChildCount() - 1);
            if (childAt != null && childAt.getBottom() - (scrollView.getScrollY() + scrollView.getHeight()) == 0) {
                return true;
            }
        } else if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            View childAt2 = nestedScrollView.getChildAt(nestedScrollView.getChildCount() - 1);
            if (childAt2 != null && childAt2.getBottom() - (nestedScrollView.getScrollY() + nestedScrollView.getHeight()) == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isChildScrollToTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026592856")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1026592856", new Object[]{this})).booleanValue();
        }
        d dVar = this.f5985g;
        if (dVar != null) {
            return true ^ ((WaterfallLayout) dVar).a(this);
        }
        View view = this.f5979a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return true ^ view.canScrollVertically(-1);
    }

    public boolean isRefreshing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855854098")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("855854098", new Object[]{this})).booleanValue();
        }
        return (getRefresHeader() == null || getRefresHeader().getCurrentState() == TBAbsRefreshHeader.RefreshState.NONE) ? false : true;
    }

    public boolean isTargetScrollWithLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "732749803") ? ((Boolean) iSurgeon.surgeon$dispatch("732749803", new Object[]{this})).booleanValue() : this.f5990l;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446720840")) {
            iSurgeon.surgeon$dispatch("-1446720840", new Object[]{this});
            return;
        }
        int i10 = this.mCurrentTargetOffsetTop - this.mOriginalOffsetTop;
        e eVar = this.f5984f;
        if (eVar != null) {
            eVar.a(i10);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718233586")) {
            iSurgeon.surgeon$dispatch("-718233586", new Object[]{this, configuration});
            return;
        }
        super.onConfigurationChanged(configuration);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mDensity = displayMetrics.density;
        int i10 = displayMetrics.widthPixels;
        this.mHeaderViewHeight = i10;
        this.mFooterViewHeight = i10;
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        TBLoadMoreFooter tBLoadMoreFooter;
        TBAbsRefreshHeader tBAbsRefreshHeader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859421434")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1859421434", new Object[]{this, motionEvent})).booleanValue();
        }
        d();
        int actionMasked = motionEvent.getActionMasked();
        boolean zIsChildScrollToTop = this.f5986h ? isChildScrollToTop() : false;
        if (!zIsChildScrollToTop && (tBAbsRefreshHeader = this.f5980b) != null && tBAbsRefreshHeader.getCurrentState() != TBAbsRefreshHeader.RefreshState.NONE) {
            zIsChildScrollToTop = true;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f5980b;
        if (tBAbsRefreshHeader2 == null || tBAbsRefreshHeader2.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START || this.f5980b.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            zIsChildScrollToTop = false;
        }
        boolean zIsChildScrollToBottom = (this.f5981c != null && this.f5987i) ? isChildScrollToBottom() : false;
        if (!zIsChildScrollToBottom && (tBLoadMoreFooter = this.f5981c) != null && tBLoadMoreFooter.getCurrentState() != TBLoadMoreFooter.LoadMoreState.NONE) {
            zIsChildScrollToBottom = true;
        }
        if (zIsChildScrollToTop || zIsChildScrollToBottom) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f5993o = false;
                    this.f5994p = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f5994p;
                    if (i10 != -1) {
                        float fE = e(motionEvent, i10);
                        if (fE != -1.0f) {
                            if (isChildScrollToBottom()) {
                                if (this.f5998t - fE > this.mTouchSlop && !this.f5993o) {
                                    this.f5993o = true;
                                }
                            } else if (isChildScrollToTop() && fE - this.f5998t > this.mTouchSlop && !this.f5993o) {
                                this.f5993o = true;
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    this.f5993o = false;
                    this.f5994p = -1;
                } else if (actionMasked == 6) {
                    g(motionEvent);
                }
                return this.f5993o;
            }
            this.C = (int) motionEvent.getY();
            int actionIndex = motionEvent.getActionIndex();
            if (this.f5994p == -1) {
                this.f5994p = motionEvent.getPointerId(actionIndex);
                this.B = motionEvent.getY();
                this.H = this.f5994p;
            }
            this.f5993o = false;
            float fE2 = e(motionEvent, this.f5994p);
            if (fE2 != -1.0f) {
                this.f5998t = fE2;
                TBAbsRefreshHeader tBAbsRefreshHeader3 = this.f5980b;
                if (tBAbsRefreshHeader3 != null && tBAbsRefreshHeader3.getCurrentState() == TBAbsRefreshHeader.RefreshState.REFRESHING) {
                    setRefreshing(false);
                }
                TBLoadMoreFooter tBLoadMoreFooter2 = this.f5981c;
                if (tBLoadMoreFooter2 != null && tBLoadMoreFooter2.getCurrentState() == TBLoadMoreFooter.LoadMoreState.LOADING) {
                    setLoadMore(false);
                }
                return this.f5993o;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        TBAbsRefreshHeader tBAbsRefreshHeader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170058558")) {
            iSurgeon.surgeon$dispatch("170058558", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f5979a == null) {
            d();
        }
        View view = this.f5979a;
        if (view == null) {
            return;
        }
        int i14 = this.mCurrentTargetOffsetTop;
        int i15 = this.I;
        int i16 = i14 + i15;
        if (!this.f5990l) {
            i16 = 0;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = (getPaddingTop() + i16) - this.f6000v;
        view.layout(paddingLeft, this.f5999u ? paddingTop : paddingTop - this.mRefreshOffset, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, (paddingTop + ((measuredHeight - getPaddingTop()) - getPaddingBottom())) - this.mRefreshOffset);
        int i17 = getResources().getDisplayMetrics().widthPixels;
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f5980b;
        if (tBAbsRefreshHeader2 != null) {
            this.mHeaderViewWidth = i17;
            int i18 = this.mCurrentTargetOffsetTop;
            tBAbsRefreshHeader2.layout(0, i18, i17, i15 + i18);
        }
        if (!this.f5988j && (tBAbsRefreshHeader = this.f5980b) != null) {
            tBAbsRefreshHeader.getSecondFloorView().setVisibility(8);
        }
        TBLoadMoreFooter tBLoadMoreFooter = this.f5981c;
        if (tBLoadMoreFooter != null) {
            this.mFooterViewWidth = i17;
            int i19 = this.f6000v;
            tBLoadMoreFooter.layout(0, measuredHeight - i19, i17, (measuredHeight + this.f6001w) - i19);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426886156")) {
            iSurgeon.surgeon$dispatch("426886156", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.onMeasure(i10, i11);
        if (this.f5979a == null) {
            d();
        }
        View view = this.f5979a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f5982d = -1;
        int i12 = getResources().getDisplayMetrics().widthPixels;
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f5980b;
        if (tBAbsRefreshHeader != null) {
            this.mHeaderViewWidth = i12;
            tBAbsRefreshHeader.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                if (getChildAt(i13) == this.f5980b) {
                    this.f5982d = i13;
                    break;
                }
            }
        }
        this.f5983e = -1;
        TBLoadMoreFooter tBLoadMoreFooter = this.f5981c;
        if (tBLoadMoreFooter != null) {
            this.mFooterViewWidth = i12;
            tBLoadMoreFooter.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f6001w, 1073741824));
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                if (getChildAt(i14) == this.f5981c) {
                    this.f5983e = i14;
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0217  */
    /* JADX WARN: Code duplicated, block: B:104:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ab  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        int iFindPointerIndex;
        int i11;
        TBLoadMoreFooter tBLoadMoreFooter;
        TBAbsRefreshHeader tBAbsRefreshHeader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916726622")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("916726622", new Object[]{this, motionEvent})).booleanValue();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean zIsChildScrollToTop = this.f5986h ? isChildScrollToTop() : false;
        if (!zIsChildScrollToTop && (tBAbsRefreshHeader = this.f5980b) != null && tBAbsRefreshHeader.getCurrentState() != TBAbsRefreshHeader.RefreshState.NONE) {
            zIsChildScrollToTop = true;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f5980b;
        if (tBAbsRefreshHeader2 == null || tBAbsRefreshHeader2.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START || this.f5980b.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            zIsChildScrollToTop = false;
        }
        boolean zIsChildScrollToBottom = (this.f5981c != null && this.f5987i) ? isChildScrollToBottom() : false;
        if (!zIsChildScrollToBottom && (tBLoadMoreFooter = this.f5981c) != null && tBLoadMoreFooter.getCurrentState() != TBLoadMoreFooter.LoadMoreState.NONE) {
            zIsChildScrollToBottom = true;
        }
        if (zIsChildScrollToTop || zIsChildScrollToBottom) {
            if (zIsChildScrollToTop) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1020056165")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("-1020056165", new Object[]{this, motionEvent, Integer.valueOf(actionMasked)})).booleanValue();
                }
                if (actionMasked == 1) {
                    if (this.f5994p != -1) {
                        this.f5993o = false;
                        if (this.f5980b.getCurrentState() != TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR && this.f5988j) {
                            this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START);
                            com.ahe.android.hybridengine.widget.recycler.refresh.a aVar = new com.ahe.android.hybridengine.widget.recycler.refresh.a(this);
                            int i12 = this.mCurrentTargetOffsetTop;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "120867193")) {
                                iSurgeon3.surgeon$dispatch("120867193", new Object[]{this, Integer.valueOf(i12), aVar});
                            } else {
                                this.mFrom = i12;
                                new ValueAnimator();
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mFrom, 0);
                                valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.e(this, valueAnimatorOfInt));
                                valueAnimatorOfInt.setDuration(300L);
                                valueAnimatorOfInt.setInterpolator(this.f6003y);
                                valueAnimatorOfInt.addListener(aVar);
                                valueAnimatorOfInt.start();
                            }
                        } else if (this.f5980b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                            setRefreshing(true, true);
                        } else {
                            this.f5991m = false;
                            this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                            b(this.mCurrentTargetOffsetTop, null);
                        }
                        this.f5994p = -1;
                        this.A = false;
                        this.D = 0;
                        this.F = 0;
                        return false;
                    }
                } else {
                    if (actionMasked == 2) {
                        if (this.f5994p == -1) {
                            this.f5994p = motionEvent.getPointerId(motionEvent.getActionIndex());
                            this.B = motionEvent.getY();
                            this.H = this.f5994p;
                        }
                        try {
                            int y10 = (int) motionEvent.getY(f(motionEvent, this.f5994p));
                            if (this.A) {
                                int i13 = this.H;
                                int i14 = this.f5994p;
                                if (i13 == i14) {
                                    float f10 = this.D;
                                    float f11 = y10 - this.B;
                                    i11 = (int) (f10 + f11);
                                    int i15 = (int) (f11 + this.F);
                                    this.E = i11;
                                    this.G = i15;
                                } else {
                                    int i16 = this.E;
                                    int i17 = (int) ((y10 - this.B) + i16);
                                    int i18 = this.G;
                                    this.H = i14;
                                    this.D = i16;
                                    this.F = i18;
                                    i11 = i17;
                                }
                            } else {
                                i11 = y10 - this.C;
                                this.D = i11;
                                this.E = i11;
                                this.F = y10;
                                this.G = y10;
                            }
                            if (this.f5993o) {
                                int i19 = (int) (i11 * this.f5995q);
                                int i20 = this.mDisplayMetrics.heightPixels;
                                int iMin = Math.min(i20, (int) (i19 * ((float) (((double) (i20 / (i20 + i19))) / 1.1d))));
                                int i21 = this.f6002x;
                                if (i21 > 0) {
                                    iMin = Math.min(iMin, i21);
                                }
                                float f12 = (iMin * 1.0f) / this.f5996r;
                                if (f12 >= 0.0f) {
                                    float fMin = Math.min(1.0f, Math.abs(f12));
                                    if (iMin < this.f5996r) {
                                        this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.PULL_TO_REFRESH);
                                    } else if (!this.f5988j || iMin <= this.f5997s) {
                                        this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH);
                                    } else {
                                        this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR);
                                    }
                                    this.f5980b.setProgress(fMin);
                                    i(iMin - (this.mCurrentTargetOffsetTop - this.mOriginalOffsetTop));
                                    return true;
                                }
                            }
                        } catch (IllegalArgumentException e10) {
                            e10.printStackTrace();
                        }
                        return true;
                    }
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                g(motionEvent);
                                return true;
                            }
                            return true;
                        }
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex >= 0) {
                            this.B = motionEvent.getY(actionIndex);
                            this.f5994p = motionEvent.getPointerId(actionIndex);
                            this.A = true;
                            return true;
                        }
                    } else if (this.f5994p != -1) {
                        this.f5993o = false;
                        if (this.f5980b.getCurrentState() != TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR) {
                            if (this.f5980b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                                setRefreshing(true, true);
                            } else {
                                this.f5991m = false;
                                this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                                b(this.mCurrentTargetOffsetTop, null);
                            }
                        } else if (this.f5980b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                            setRefreshing(true, true);
                        } else {
                            this.f5991m = false;
                            this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                            b(this.mCurrentTargetOffsetTop, null);
                        }
                        this.f5994p = -1;
                        this.A = false;
                        this.D = 0;
                        this.F = 0;
                        return false;
                    }
                }
            } else if (zIsChildScrollToBottom) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-998836880")) {
                    return ((Boolean) iSurgeon4.surgeon$dispatch("-998836880", new Object[]{this, motionEvent, Integer.valueOf(actionMasked)})).booleanValue();
                }
                if (actionMasked == 0) {
                    this.f5994p = motionEvent.getPointerId(0);
                    this.f5993o = false;
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 5) {
                                this.f5994p = motionEvent.getPointerId(motionEvent.getActionIndex());
                                return true;
                            }
                            if (actionMasked == 6) {
                                g(motionEvent);
                                return true;
                            }
                        }
                        i10 = this.f5994p;
                        if (i10 != -1) {
                            float fMin2 = Math.min((this.f5998t - motionEvent.getY(iFindPointerIndex)) * this.f5995q, this.f6001w);
                            this.f5993o = false;
                            this.f5994p = -1;
                            this.f6000v = 0;
                            c((int) fMin2);
                            return false;
                        }
                    } else {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f5994p);
                        if (iFindPointerIndex2 >= 0) {
                            float y11 = (this.f5998t - motionEvent.getY(iFindPointerIndex2)) * this.f5995q;
                            if (this.f5993o) {
                                this.f6000v = Math.min((int) y11, this.f6001w);
                                h();
                            }
                        }
                    }
                    return true;
                }
                i10 = this.f5994p;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    float fMin3 = Math.min((this.f5998t - motionEvent.getY(iFindPointerIndex)) * this.f5995q, this.f6001w);
                    this.f5993o = false;
                    this.f5994p = -1;
                    this.f6000v = 0;
                    c((int) fMin3);
                    return false;
                }
            }
        }
        return false;
    }

    public void setAutoRefreshing(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074372065")) {
            iSurgeon.surgeon$dispatch("2074372065", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (this.f5980b == null) {
            return;
        }
        this.f5989k = z10;
        d();
        this.f5991m = true;
        this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
        a(this.mCurrentTargetOffsetTop, new b());
    }

    public void setAutoRefreshingDuration(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947999867")) {
            iSurgeon.surgeon$dispatch("-1947999867", new Object[]{this, Long.valueOf(j10)});
        } else if (j10 > 0) {
            this.f6004z = j10;
        }
    }

    public void setCustomRefreshHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907099251")) {
            iSurgeon.surgeon$dispatch("1907099251", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = (int) (i10 * this.mDensity);
        this.mHeaderViewHeight = i11;
        this.f5996r = i11;
        if (this.f5997s < i11) {
            this.f5997s = i11 + N;
        }
    }

    public void setDistanceToRefresh(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505201171")) {
            iSurgeon.surgeon$dispatch("-505201171", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        float f11 = this.mDensity;
        if (((int) (f10 * f11)) < this.mHeaderViewHeight) {
            return;
        }
        int i11 = (int) (f10 * f11);
        this.f5996r = i11;
        int i12 = this.f5997s - i11;
        int i13 = N;
        if (i12 < i13) {
            this.f5997s = i11 + i13;
        }
    }

    public void setDistanceToSecondFloor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039768202")) {
            iSurgeon.surgeon$dispatch("1039768202", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        float f11 = this.mDensity;
        if (((int) (f10 * f11)) - this.f5996r < N) {
            return;
        }
        this.f5997s = (int) (f10 * f11);
    }

    public void setDragRate(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825070795")) {
            iSurgeon.surgeon$dispatch("825070795", new Object[]{this, Float.valueOf(f10)});
        } else {
            if (f10 <= 0.0f || f10 >= 1.0f) {
                return;
            }
            this.f5995q = f10;
        }
    }

    public void setFooterView(TBLoadMoreFooter tBLoadMoreFooter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925615593")) {
            iSurgeon.surgeon$dispatch("925615593", new Object[]{this, tBLoadMoreFooter});
            return;
        }
        if (tBLoadMoreFooter != null) {
            int iIndexOfChild = indexOfChild(this.f5981c);
            TBLoadMoreFooter tBLoadMoreFooter2 = this.f5981c;
            if (tBLoadMoreFooter2 != null && iIndexOfChild != -1) {
                removeView(tBLoadMoreFooter2);
            }
            this.f5981c = tBLoadMoreFooter;
            tBLoadMoreFooter.setPushLoadMoreListener(null);
            addView(this.f5981c, iIndexOfChild, new ViewGroup.LayoutParams(-1, this.mFooterViewHeight));
        }
    }

    public void setFooterViewHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121829505")) {
            iSurgeon.surgeon$dispatch("1121829505", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        float f11 = this.mDensity;
        if (((int) (f10 * f11)) > this.f6001w) {
            this.f6001w = (int) (f10 * f11);
        }
        this.mFooterViewHeight = (int) (f10 * f11);
    }

    public void setHeaderView(TBAbsRefreshHeader tBAbsRefreshHeader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910852091")) {
            iSurgeon.surgeon$dispatch("1910852091", new Object[]{this, tBAbsRefreshHeader});
            return;
        }
        if (tBAbsRefreshHeader != null) {
            int iIndexOfChild = indexOfChild(this.f5980b);
            TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f5980b;
            if (tBAbsRefreshHeader2 != null && iIndexOfChild != -1) {
                removeView(tBAbsRefreshHeader2);
            }
            this.f5980b = tBAbsRefreshHeader;
            tBAbsRefreshHeader.setPullRefreshListener(this.f5984f);
            addView(this.f5980b, iIndexOfChild, new ViewGroup.LayoutParams(-1, this.mHeaderViewHeight));
        }
    }

    public void setHeaderViewHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054957555")) {
            iSurgeon.surgeon$dispatch("1054957555", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        float f11 = this.mDensity;
        if (((int) (f10 * f11)) < this.mRefreshOffset) {
            return;
        }
        int i11 = (int) (f10 * f11);
        this.mHeaderViewHeight = i11;
        if (this.f5996r < i11) {
            this.f5996r = i11;
        }
        int i12 = this.f5997s;
        int i13 = this.f5996r;
        if (i12 < i13) {
            this.f5997s = i13 + N;
        }
    }

    public void setLoadMore(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855158394")) {
            iSurgeon.surgeon$dispatch("-855158394", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            if (this.f5981c == null || z10 || !this.f5992n) {
                return;
            }
            c(this.mFooterViewHeight);
        }
    }

    public void setLoadMoreTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403540777")) {
            iSurgeon.surgeon$dispatch("1403540777", new Object[]{this, strArr});
            return;
        }
        TBLoadMoreFooter tBLoadMoreFooter = this.f5981c;
        if (tBLoadMoreFooter != null) {
            tBLoadMoreFooter.setLoadMoreTips(strArr);
        }
    }

    public void setMaxPullDistance(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488367392")) {
            iSurgeon.surgeon$dispatch("-488367392", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f6002x = (int) (i10 * this.mDensity);
        }
    }

    public void setMaxPushDistance(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441301557")) {
            iSurgeon.surgeon$dispatch("1441301557", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        float f11 = this.mDensity;
        if (((int) (f10 * f11)) < this.mFooterViewHeight) {
            return;
        }
        this.f6001w = (int) (f10 * f11);
    }

    public void setOnChildScrollUpCallback(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148856032")) {
            iSurgeon.surgeon$dispatch("-1148856032", new Object[]{this, dVar});
        } else {
            this.f5985g = dVar;
        }
    }

    public void setOnPullRefreshListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178914432")) {
            iSurgeon.surgeon$dispatch("1178914432", new Object[]{this, eVar});
            return;
        }
        this.f5984f = eVar;
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f5980b;
        if (tBAbsRefreshHeader != null) {
            tBAbsRefreshHeader.setPullRefreshListener(eVar);
        }
    }

    public void setOnPushLoadMoreListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397177608")) {
            iSurgeon.surgeon$dispatch("397177608", new Object[]{this, fVar});
            return;
        }
        TBLoadMoreFooter tBLoadMoreFooter = this.f5981c;
        if (tBLoadMoreFooter != null) {
            tBLoadMoreFooter.setPushLoadMoreListener(null);
        }
    }

    public void setRefreshOffset(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775013456")) {
            iSurgeon.surgeon$dispatch("1775013456", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRefreshOffset(i10, false);
        }
    }

    public void setRefreshTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750240721")) {
            iSurgeon.surgeon$dispatch("750240721", new Object[]{this, strArr});
            return;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f5980b;
        if (tBAbsRefreshHeader != null) {
            tBAbsRefreshHeader.setRefreshTips(strArr);
        }
    }

    public void setRefreshing(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651708498")) {
            iSurgeon.surgeon$dispatch("1651708498", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (this.f5980b == null) {
            return;
        }
        if (!z10 || this.f5991m == z10) {
            setRefreshing(z10, false);
            return;
        }
        this.f5991m = z10;
        i((this.mHeaderViewHeight + this.mOriginalOffsetTop) - this.mCurrentTargetOffsetTop);
        this.f5989k = false;
        a aVar = this.J;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1309115382")) {
            iSurgeon2.surgeon$dispatch("-1309115382", new Object[]{this, aVar});
            return;
        }
        this.f5980b.setVisibility(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(getResources().getInteger(R.integer.config_mediumAnimTime));
        if (aVar != null) {
            valueAnimatorOfInt.addListener(aVar);
        }
        valueAnimatorOfInt.start();
    }

    public void setTargetScrollWithLayout(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500489625")) {
            iSurgeon.surgeon$dispatch("1500489625", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5990l = z10;
        }
    }

    public TBSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5982d = -1;
        this.f5983e = -1;
        this.f5990l = true;
        this.f5994p = -1;
        this.f5995q = 1.0f;
        this.f5996r = -1;
        this.f5997s = -1;
        this.f5999u = true;
        this.f6000v = 0;
        this.f6004z = 2000L;
        this.A = false;
        this.F = 0;
        this.G = 0;
        this.H = -1;
        this.I = -1;
        this.J = new a();
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mDisplayMetrics = displayMetrics;
        this.mDensity = displayMetrics.density;
        K = (int) getResources().getDimension(2131166701);
        N = (int) getResources().getDimension(2131166702);
        L = (int) getResources().getDimension(2131166699);
        M = (int) getResources().getDimension(2131166700);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O);
        this.f5986h = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f5987i = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f5988j = typedArrayObtainStyledAttributes.getBoolean(2, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        if (!this.f5988j || this.f5986h) {
            this.mHeaderViewWidth = this.mDisplayMetrics.widthPixels;
            this.mHeaderViewHeight = (int) typedArrayObtainStyledAttributes.getDimension(3, K);
            this.mFooterViewWidth = this.mDisplayMetrics.widthPixels;
            this.mFooterViewHeight = (int) typedArrayObtainStyledAttributes.getDimension(4, L);
            typedArrayObtainStyledAttributes.recycle();
            o6.c.b((Activity) getContext());
            this.I = o6.c.a((Activity) getContext());
            this.f6003y = new DecelerateInterpolator(2.0f);
            this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            if (!z10) {
                createHeaderView();
            }
            if (!z11) {
                createFooterView();
            }
            ViewCompat.s(this);
            this.mRefreshOffset = 0;
            int i10 = K;
            this.f5996r = i10;
            this.f5997s = i10 + N;
            this.f6001w = M;
            int i11 = -this.I;
            this.mOriginalOffsetTop = i11;
            this.mCurrentTargetOffsetTop = i11;
        }
    }

    public void setRefreshOffset(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809111932")) {
            iSurgeon.surgeon$dispatch("-809111932", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            int iC = o6.c.c(getContext());
            this.mRefreshOffset = ((int) (i10 * getResources().getDisplayMetrics().density)) + iC;
            this.mHeaderViewHeight += iC;
        } else {
            this.mRefreshOffset = (int) (i10 * getResources().getDisplayMetrics().density);
        }
        int i11 = -this.I;
        int i12 = this.mRefreshOffset;
        int i13 = i11 + i12;
        this.mOriginalOffsetTop = i13;
        this.mCurrentTargetOffsetTop = i13;
        if (this.mHeaderViewHeight < i12) {
            this.mHeaderViewHeight = i12 + ((int) (getResources().getDisplayMetrics().density * 24.0f));
        }
        int i14 = this.f5996r;
        int i15 = this.mHeaderViewHeight;
        if (i14 < i15) {
            this.f5996r = i15;
        }
        int i16 = this.f5997s;
        int i17 = this.f5996r;
        if (i16 < i17) {
            this.f5997s = i17 + N;
        }
    }

    public void setRefreshing(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336598334")) {
            iSurgeon.surgeon$dispatch("-336598334", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f5980b;
        if (tBAbsRefreshHeader == null) {
            return;
        }
        boolean z12 = this.f5991m;
        a aVar = this.J;
        if (z12 != z10) {
            this.f5989k = z11;
            d();
            this.f5991m = z10;
            if (z10) {
                this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
                a(this.mCurrentTargetOffsetTop, aVar);
                return;
            } else {
                this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                b(this.mCurrentTargetOffsetTop, aVar);
                return;
            }
        }
        if (tBAbsRefreshHeader.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            this.f5991m = false;
            this.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
            b(this.mCurrentTargetOffsetTop, aVar);
        }
    }
}
