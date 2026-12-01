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
import com.uc.webview.export.extension.UCCore;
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
    public View f8082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TBAbsRefreshHeader f8083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TBLoadMoreFooter f8084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f8087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f8088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8094m;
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
    public boolean f8095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8097p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8098q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8099r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8100s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f8101t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8102u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8103v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8104w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8105x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final DecelerateInterpolator f8106y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f8107z;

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
            if (tBSwipeRefreshLayout.f8083b != null) {
                if (tBSwipeRefreshLayout.f8094m) {
                    if (tBSwipeRefreshLayout.f8092k && tBSwipeRefreshLayout.f8087f != null) {
                        tBSwipeRefreshLayout.f8087f.onRefresh();
                    }
                    tBSwipeRefreshLayout.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
                } else {
                    tBSwipeRefreshLayout.i(tBSwipeRefreshLayout.mOriginalOffsetTop - tBSwipeRefreshLayout.mCurrentTargetOffsetTop);
                }
                tBSwipeRefreshLayout.mCurrentTargetOffsetTop = tBSwipeRefreshLayout.f8083b.getTop();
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
            new Handler(Looper.getMainLooper()).postDelayed(new a(), tBSwipeRefreshLayout.f8107z);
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
            tBSwipeRefreshLayout.i(iIntValue - tBSwipeRefreshLayout.f8083b.getTop());
        }
    }

    public interface d {
    }

    public interface e {
        void a(int i12);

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

    public final void a(int i12, Animator.AnimatorListener animatorListener) {
        int iAbs;
        int iAbs2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671299924")) {
            iSurgeon.surgeon$dispatch("-1671299924", new Object[]{this, Integer.valueOf(i12), animatorListener});
            return;
        }
        this.mFrom = i12;
        if (this.f8102u) {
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
        valueAnimatorOfInt.setInterpolator(this.f8106y);
        valueAnimatorOfInt.start();
    }

    public final void b(int i12, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643432948")) {
            iSurgeon.surgeon$dispatch("643432948", new Object[]{this, Integer.valueOf(i12), aVar});
            return;
        }
        this.mFrom = i12;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i12, this.mOriginalOffsetTop);
        valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.d(this));
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(this.f8106y);
        if (aVar != null) {
            valueAnimatorOfInt.addListener(aVar);
        }
        valueAnimatorOfInt.start();
    }

    @TargetApi(11)
    public final void c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795795127")) {
            iSurgeon.surgeon$dispatch("1795795127", new Object[]{this, Integer.valueOf(i12), 0});
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i12, 0);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.b(this));
        valueAnimatorOfInt.addListener(new com.ahe.android.hybridengine.widget.recycler.refresh.c(this));
        valueAnimatorOfInt.setInterpolator(this.f8106y);
        valueAnimatorOfInt.start();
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
    public void createFooterView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996886051")) {
            iSurgeon.surgeon$dispatch("996886051", new Object[]{this});
            return;
        }
        this.f8084c = new TBDefaultLoadMoreFooter(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.mFooterViewHeight);
        layoutParams.addRule(14);
        layoutParams.addRule(10);
        addView(this.f8084c, layoutParams);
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
    public void createHeaderView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650984177")) {
            iSurgeon.surgeon$dispatch("1650984177", new Object[]{this});
            return;
        }
        TBRefreshHeader tBRefreshHeader = new TBRefreshHeader(getContext());
        this.f8083b = tBRefreshHeader;
        e eVar = this.f8087f;
        if (eVar != null) {
            tBRefreshHeader.setPullRefreshListener(eVar);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        addView(this.f8083b, layoutParams);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368553936")) {
            iSurgeon.surgeon$dispatch("368553936", new Object[]{this});
            return;
        }
        if (this.f8082a == null) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (!childAt.equals(this.f8083b) && !childAt.equals(this.f8084c)) {
                    this.f8082a = childAt;
                    return;
                }
            }
        }
    }

    public final float e(MotionEvent motionEvent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083938078")) {
            return ((Float) iSurgeon.surgeon$dispatch("1083938078", new Object[]{this, motionEvent, Integer.valueOf(i12)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i12);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getY(iFindPointerIndex);
    }

    public void enableLoadMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023624339")) {
            iSurgeon.surgeon$dispatch("1023624339", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f8090i = z12;
        if (z12 && this.f8084c == null) {
            createFooterView();
        }
    }

    public void enablePullRefresh(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925596036")) {
            iSurgeon.surgeon$dispatch("-925596036", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f8089h = z12;
        if (z12 && this.f8083b == null) {
            createHeaderView();
        }
    }

    public void enableSecondFloor(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727652194")) {
            iSurgeon.surgeon$dispatch("-727652194", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f8091j = z12;
        }
    }

    public void enableTargetOffset(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109787580")) {
            iSurgeon.surgeon$dispatch("1109787580", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f8102u = z12;
        }
    }

    public final int f(MotionEvent motionEvent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548564639")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-548564639", new Object[]{this, motionEvent, Integer.valueOf(i12)})).intValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i12);
        if (iFindPointerIndex == -1) {
            this.f8097p = -1;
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
        if (motionEvent.getPointerId(actionIndex) == this.f8097p) {
            int i12 = actionIndex != 0 ? 0 : 1;
            this.B = motionEvent.getY(i12);
            this.f8097p = motionEvent.getPointerId(i12);
        }
        int iF = f(motionEvent, this.f8097p);
        if (this.f8097p == -1) {
            return;
        }
        this.B = motionEvent.getY(iF);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i12, int i13) {
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451514780")) {
            return ((Integer) iSurgeon.surgeon$dispatch("451514780", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        int i15 = this.f8085d;
        if (i15 < 0 && this.f8086e < 0) {
            return i13;
        }
        if (i15 < 0 || (i14 = this.f8086e) < 0) {
            if (i15 < 0) {
                i15 = this.f8086e;
            }
            if (i13 == i12 - 1) {
                return i15;
            }
            return i13 >= i15 ? i13 + 1 : i13;
        }
        if (i13 == i12 - 2) {
            return i15;
        }
        if (i13 == i12 - 1) {
            return i14;
        }
        int i16 = i14 > i15 ? i14 : i15;
        if (i14 < i15) {
            i15 = i14;
        }
        if (i13 < i15 || i13 >= i16 - 1) {
            return (i13 >= i16 || i13 == i16 - 1) ? i13 + 2 : i13;
        }
        return i13 + 1;
    }

    public float getDistanceToRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1949302970") ? ((Float) iSurgeon.surgeon$dispatch("1949302970", new Object[]{this})).floatValue() : this.f8099r;
    }

    public float getDistanceToSecondFloor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807515011") ? ((Float) iSurgeon.surgeon$dispatch("-1807515011", new Object[]{this})).floatValue() : this.f8100s;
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
        return InstrumentAPI.support(iSurgeon, "-1984320415") ? (TBLoadMoreFooter) iSurgeon.surgeon$dispatch("-1984320415", new Object[]{this}) : this.f8084c;
    }

    public TBAbsRefreshHeader getRefresHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160521853") ? (TBAbsRefreshHeader) iSurgeon.surgeon$dispatch("160521853", new Object[]{this}) : this.f8083b;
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
        this.f8084c.setVisibility(0);
        this.f8084c.bringToFront();
        this.f8084c.offsetTopAndBottom(-this.f8103v);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "10743815")) {
            iSurgeon2.surgeon$dispatch("10743815", new Object[]{this});
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156014141")) {
            iSurgeon.surgeon$dispatch("-1156014141", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f8083b.bringToFront();
        this.f8083b.offsetTopAndBottom(i12);
        this.f8082a.offsetTopAndBottom(i12);
        this.mCurrentTargetOffsetTop = this.f8083b.getTop();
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
        View view = this.f8082a;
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
        d dVar = this.f8088g;
        if (dVar != null) {
            return true ^ ((WaterfallLayout) dVar).a(this);
        }
        View view = this.f8082a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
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
        return InstrumentAPI.support(iSurgeon, "732749803") ? ((Boolean) iSurgeon.surgeon$dispatch("732749803", new Object[]{this})).booleanValue() : this.f8093l;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446720840")) {
            iSurgeon.surgeon$dispatch("-1446720840", new Object[]{this});
            return;
        }
        int i12 = this.mCurrentTargetOffsetTop - this.mOriginalOffsetTop;
        e eVar = this.f8087f;
        if (eVar != null) {
            eVar.a(i12);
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
        int i12 = displayMetrics.widthPixels;
        this.mHeaderViewHeight = i12;
        this.mFooterViewHeight = i12;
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
        boolean zIsChildScrollToTop = this.f8089h ? isChildScrollToTop() : false;
        if (!zIsChildScrollToTop && (tBAbsRefreshHeader = this.f8083b) != null && tBAbsRefreshHeader.getCurrentState() != TBAbsRefreshHeader.RefreshState.NONE) {
            zIsChildScrollToTop = true;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f8083b;
        if (tBAbsRefreshHeader2 == null || tBAbsRefreshHeader2.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START || this.f8083b.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            zIsChildScrollToTop = false;
        }
        boolean zIsChildScrollToBottom = (this.f8084c != null && this.f8090i) ? isChildScrollToBottom() : false;
        if (!zIsChildScrollToBottom && (tBLoadMoreFooter = this.f8084c) != null && tBLoadMoreFooter.getCurrentState() != TBLoadMoreFooter.LoadMoreState.NONE) {
            zIsChildScrollToBottom = true;
        }
        if (zIsChildScrollToTop || zIsChildScrollToBottom) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f8096o = false;
                    this.f8097p = -1;
                } else if (actionMasked == 2) {
                    int i12 = this.f8097p;
                    if (i12 != -1) {
                        float fE = e(motionEvent, i12);
                        if (fE != -1.0f) {
                            if (isChildScrollToBottom()) {
                                if (this.f8101t - fE > this.mTouchSlop && !this.f8096o) {
                                    this.f8096o = true;
                                }
                            } else if (isChildScrollToTop() && fE - this.f8101t > this.mTouchSlop && !this.f8096o) {
                                this.f8096o = true;
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    this.f8096o = false;
                    this.f8097p = -1;
                } else if (actionMasked == 6) {
                    g(motionEvent);
                }
                return this.f8096o;
            }
            this.C = (int) motionEvent.getY();
            int actionIndex = motionEvent.getActionIndex();
            if (this.f8097p == -1) {
                this.f8097p = motionEvent.getPointerId(actionIndex);
                this.B = motionEvent.getY();
                this.H = this.f8097p;
            }
            this.f8096o = false;
            float fE2 = e(motionEvent, this.f8097p);
            if (fE2 != -1.0f) {
                this.f8101t = fE2;
                TBAbsRefreshHeader tBAbsRefreshHeader3 = this.f8083b;
                if (tBAbsRefreshHeader3 != null && tBAbsRefreshHeader3.getCurrentState() == TBAbsRefreshHeader.RefreshState.REFRESHING) {
                    setRefreshing(false);
                }
                TBLoadMoreFooter tBLoadMoreFooter2 = this.f8084c;
                if (tBLoadMoreFooter2 != null && tBLoadMoreFooter2.getCurrentState() == TBLoadMoreFooter.LoadMoreState.LOADING) {
                    setLoadMore(false);
                }
                return this.f8096o;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        TBAbsRefreshHeader tBAbsRefreshHeader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170058558")) {
            iSurgeon.surgeon$dispatch("170058558", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f8082a == null) {
            d();
        }
        View view = this.f8082a;
        if (view == null) {
            return;
        }
        int i16 = this.mCurrentTargetOffsetTop;
        int i17 = this.I;
        int i18 = i16 + i17;
        if (!this.f8093l) {
            i18 = 0;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = (getPaddingTop() + i18) - this.f8103v;
        view.layout(paddingLeft, this.f8102u ? paddingTop : paddingTop - this.mRefreshOffset, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, (paddingTop + ((measuredHeight - getPaddingTop()) - getPaddingBottom())) - this.mRefreshOffset);
        int i19 = getResources().getDisplayMetrics().widthPixels;
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f8083b;
        if (tBAbsRefreshHeader2 != null) {
            this.mHeaderViewWidth = i19;
            int i22 = this.mCurrentTargetOffsetTop;
            tBAbsRefreshHeader2.layout(0, i22, i19, i17 + i22);
        }
        if (!this.f8091j && (tBAbsRefreshHeader = this.f8083b) != null) {
            tBAbsRefreshHeader.getSecondFloorView().setVisibility(8);
        }
        TBLoadMoreFooter tBLoadMoreFooter = this.f8084c;
        if (tBLoadMoreFooter != null) {
            this.mFooterViewWidth = i19;
            int i23 = this.f8103v;
            tBLoadMoreFooter.layout(0, measuredHeight - i23, i19, (measuredHeight + this.f8104w) - i23);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426886156")) {
            iSurgeon.surgeon$dispatch("426886156", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onMeasure(i12, i13);
        if (this.f8082a == null) {
            d();
        }
        View view = this.f8082a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
        this.f8085d = -1;
        int i14 = getResources().getDisplayMetrics().widthPixels;
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f8083b;
        if (tBAbsRefreshHeader != null) {
            this.mHeaderViewWidth = i14;
            tBAbsRefreshHeader.measure(View.MeasureSpec.makeMeasureSpec(i14, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.I, UCCore.VERIFY_POLICY_QUICK));
            for (int i15 = 0; i15 < getChildCount(); i15++) {
                if (getChildAt(i15) == this.f8083b) {
                    this.f8085d = i15;
                    break;
                }
            }
        }
        this.f8086e = -1;
        TBLoadMoreFooter tBLoadMoreFooter = this.f8084c;
        if (tBLoadMoreFooter != null) {
            this.mFooterViewWidth = i14;
            tBLoadMoreFooter.measure(View.MeasureSpec.makeMeasureSpec(i14, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.f8104w, UCCore.VERIFY_POLICY_QUICK));
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                if (getChildAt(i16) == this.f8084c) {
                    this.f8086e = i16;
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
        int i12;
        int iFindPointerIndex;
        int i13;
        TBLoadMoreFooter tBLoadMoreFooter;
        TBAbsRefreshHeader tBAbsRefreshHeader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916726622")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("916726622", new Object[]{this, motionEvent})).booleanValue();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean zIsChildScrollToTop = this.f8089h ? isChildScrollToTop() : false;
        if (!zIsChildScrollToTop && (tBAbsRefreshHeader = this.f8083b) != null && tBAbsRefreshHeader.getCurrentState() != TBAbsRefreshHeader.RefreshState.NONE) {
            zIsChildScrollToTop = true;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f8083b;
        if (tBAbsRefreshHeader2 == null || tBAbsRefreshHeader2.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START || this.f8083b.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            zIsChildScrollToTop = false;
        }
        boolean zIsChildScrollToBottom = (this.f8084c != null && this.f8090i) ? isChildScrollToBottom() : false;
        if (!zIsChildScrollToBottom && (tBLoadMoreFooter = this.f8084c) != null && tBLoadMoreFooter.getCurrentState() != TBLoadMoreFooter.LoadMoreState.NONE) {
            zIsChildScrollToBottom = true;
        }
        if (zIsChildScrollToTop || zIsChildScrollToBottom) {
            if (zIsChildScrollToTop) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1020056165")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("-1020056165", new Object[]{this, motionEvent, Integer.valueOf(actionMasked)})).booleanValue();
                }
                if (actionMasked == 1) {
                    if (this.f8097p != -1) {
                        this.f8096o = false;
                        if (this.f8083b.getCurrentState() != TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR && this.f8091j) {
                            this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START);
                            com.ahe.android.hybridengine.widget.recycler.refresh.a aVar = new com.ahe.android.hybridengine.widget.recycler.refresh.a(this);
                            int i14 = this.mCurrentTargetOffsetTop;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "120867193")) {
                                iSurgeon3.surgeon$dispatch("120867193", new Object[]{this, Integer.valueOf(i14), aVar});
                            } else {
                                this.mFrom = i14;
                                new ValueAnimator();
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mFrom, 0);
                                valueAnimatorOfInt.addUpdateListener(new com.ahe.android.hybridengine.widget.recycler.refresh.e(this, valueAnimatorOfInt));
                                valueAnimatorOfInt.setDuration(300L);
                                valueAnimatorOfInt.setInterpolator(this.f8106y);
                                valueAnimatorOfInt.addListener(aVar);
                                valueAnimatorOfInt.start();
                            }
                        } else if (this.f8083b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                            setRefreshing(true, true);
                        } else {
                            this.f8094m = false;
                            this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                            b(this.mCurrentTargetOffsetTop, null);
                        }
                        this.f8097p = -1;
                        this.A = false;
                        this.D = 0;
                        this.F = 0;
                        return false;
                    }
                } else {
                    if (actionMasked == 2) {
                        if (this.f8097p == -1) {
                            this.f8097p = motionEvent.getPointerId(motionEvent.getActionIndex());
                            this.B = motionEvent.getY();
                            this.H = this.f8097p;
                        }
                        try {
                            int y12 = (int) motionEvent.getY(f(motionEvent, this.f8097p));
                            if (this.A) {
                                int i15 = this.H;
                                int i16 = this.f8097p;
                                if (i15 == i16) {
                                    float f12 = this.D;
                                    float f13 = y12 - this.B;
                                    i13 = (int) (f12 + f13);
                                    int i17 = (int) (f13 + this.F);
                                    this.E = i13;
                                    this.G = i17;
                                } else {
                                    int i18 = this.E;
                                    int i19 = (int) ((y12 - this.B) + i18);
                                    int i22 = this.G;
                                    this.H = i16;
                                    this.D = i18;
                                    this.F = i22;
                                    i13 = i19;
                                }
                            } else {
                                i13 = y12 - this.C;
                                this.D = i13;
                                this.E = i13;
                                this.F = y12;
                                this.G = y12;
                            }
                            if (this.f8096o) {
                                int i23 = (int) (i13 * this.f8098q);
                                int i24 = this.mDisplayMetrics.heightPixels;
                                int iMin = Math.min(i24, (int) (i23 * ((float) (((double) (i24 / (i24 + i23))) / 1.1d))));
                                int i25 = this.f8105x;
                                if (i25 > 0) {
                                    iMin = Math.min(iMin, i25);
                                }
                                float f14 = (iMin * 1.0f) / this.f8099r;
                                if (f14 >= 0.0f) {
                                    float fMin = Math.min(1.0f, Math.abs(f14));
                                    if (iMin < this.f8099r) {
                                        this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.PULL_TO_REFRESH);
                                    } else if (!this.f8091j || iMin <= this.f8100s) {
                                        this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH);
                                    } else {
                                        this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR);
                                    }
                                    this.f8083b.setProgress(fMin);
                                    i(iMin - (this.mCurrentTargetOffsetTop - this.mOriginalOffsetTop));
                                    return true;
                                }
                            }
                        } catch (IllegalArgumentException e12) {
                            e12.printStackTrace();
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
                            this.f8097p = motionEvent.getPointerId(actionIndex);
                            this.A = true;
                            return true;
                        }
                    } else if (this.f8097p != -1) {
                        this.f8096o = false;
                        if (this.f8083b.getCurrentState() != TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR) {
                            if (this.f8083b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                                setRefreshing(true, true);
                            } else {
                                this.f8094m = false;
                                this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                                b(this.mCurrentTargetOffsetTop, null);
                            }
                        } else if (this.f8083b.getCurrentState() == TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH) {
                            setRefreshing(true, true);
                        } else {
                            this.f8094m = false;
                            this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                            b(this.mCurrentTargetOffsetTop, null);
                        }
                        this.f8097p = -1;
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
                    this.f8097p = motionEvent.getPointerId(0);
                    this.f8096o = false;
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 5) {
                                this.f8097p = motionEvent.getPointerId(motionEvent.getActionIndex());
                                return true;
                            }
                            if (actionMasked == 6) {
                                g(motionEvent);
                                return true;
                            }
                        }
                        i12 = this.f8097p;
                        if (i12 != -1) {
                            float fMin2 = Math.min((this.f8101t - motionEvent.getY(iFindPointerIndex)) * this.f8098q, this.f8104w);
                            this.f8096o = false;
                            this.f8097p = -1;
                            this.f8103v = 0;
                            c((int) fMin2);
                            return false;
                        }
                    } else {
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f8097p);
                        if (iFindPointerIndex2 >= 0) {
                            float y13 = (this.f8101t - motionEvent.getY(iFindPointerIndex2)) * this.f8098q;
                            if (this.f8096o) {
                                this.f8103v = Math.min((int) y13, this.f8104w);
                                h();
                            }
                        }
                    }
                    return true;
                }
                i12 = this.f8097p;
                if (i12 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i12)) >= 0) {
                    float fMin3 = Math.min((this.f8101t - motionEvent.getY(iFindPointerIndex)) * this.f8098q, this.f8104w);
                    this.f8096o = false;
                    this.f8097p = -1;
                    this.f8103v = 0;
                    c((int) fMin3);
                    return false;
                }
            }
        }
        return false;
    }

    public void setAutoRefreshing(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074372065")) {
            iSurgeon.surgeon$dispatch("2074372065", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (this.f8083b == null) {
            return;
        }
        this.f8092k = z12;
        d();
        this.f8094m = true;
        this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
        a(this.mCurrentTargetOffsetTop, new b());
    }

    public void setAutoRefreshingDuration(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947999867")) {
            iSurgeon.surgeon$dispatch("-1947999867", new Object[]{this, Long.valueOf(j12)});
        } else if (j12 > 0) {
            this.f8107z = j12;
        }
    }

    public void setCustomRefreshHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907099251")) {
            iSurgeon.surgeon$dispatch("1907099251", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = (int) (i12 * this.mDensity);
        this.mHeaderViewHeight = i13;
        this.f8099r = i13;
        if (this.f8100s < i13) {
            this.f8100s = i13 + N;
        }
    }

    public void setDistanceToRefresh(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505201171")) {
            iSurgeon.surgeon$dispatch("-505201171", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        float f12 = i12;
        float f13 = this.mDensity;
        if (((int) (f12 * f13)) < this.mHeaderViewHeight) {
            return;
        }
        int i13 = (int) (f12 * f13);
        this.f8099r = i13;
        int i14 = this.f8100s - i13;
        int i15 = N;
        if (i14 < i15) {
            this.f8100s = i13 + i15;
        }
    }

    public void setDistanceToSecondFloor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039768202")) {
            iSurgeon.surgeon$dispatch("1039768202", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        float f12 = i12;
        float f13 = this.mDensity;
        if (((int) (f12 * f13)) - this.f8099r < N) {
            return;
        }
        this.f8100s = (int) (f12 * f13);
    }

    public void setDragRate(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825070795")) {
            iSurgeon.surgeon$dispatch("825070795", new Object[]{this, Float.valueOf(f12)});
        } else {
            if (f12 <= 0.0f || f12 >= 1.0f) {
                return;
            }
            this.f8098q = f12;
        }
    }

    public void setFooterView(TBLoadMoreFooter tBLoadMoreFooter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925615593")) {
            iSurgeon.surgeon$dispatch("925615593", new Object[]{this, tBLoadMoreFooter});
            return;
        }
        if (tBLoadMoreFooter != null) {
            int iIndexOfChild = indexOfChild(this.f8084c);
            TBLoadMoreFooter tBLoadMoreFooter2 = this.f8084c;
            if (tBLoadMoreFooter2 != null && iIndexOfChild != -1) {
                removeView(tBLoadMoreFooter2);
            }
            this.f8084c = tBLoadMoreFooter;
            tBLoadMoreFooter.setPushLoadMoreListener(null);
            addView(this.f8084c, iIndexOfChild, new ViewGroup.LayoutParams(-1, this.mFooterViewHeight));
        }
    }

    public void setFooterViewHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121829505")) {
            iSurgeon.surgeon$dispatch("1121829505", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        float f12 = i12;
        float f13 = this.mDensity;
        if (((int) (f12 * f13)) > this.f8104w) {
            this.f8104w = (int) (f12 * f13);
        }
        this.mFooterViewHeight = (int) (f12 * f13);
    }

    public void setHeaderView(TBAbsRefreshHeader tBAbsRefreshHeader) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910852091")) {
            iSurgeon.surgeon$dispatch("1910852091", new Object[]{this, tBAbsRefreshHeader});
            return;
        }
        if (tBAbsRefreshHeader != null) {
            int iIndexOfChild = indexOfChild(this.f8083b);
            TBAbsRefreshHeader tBAbsRefreshHeader2 = this.f8083b;
            if (tBAbsRefreshHeader2 != null && iIndexOfChild != -1) {
                removeView(tBAbsRefreshHeader2);
            }
            this.f8083b = tBAbsRefreshHeader;
            tBAbsRefreshHeader.setPullRefreshListener(this.f8087f);
            addView(this.f8083b, iIndexOfChild, new ViewGroup.LayoutParams(-1, this.mHeaderViewHeight));
        }
    }

    public void setHeaderViewHeight(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054957555")) {
            iSurgeon.surgeon$dispatch("1054957555", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        float f12 = i12;
        float f13 = this.mDensity;
        if (((int) (f12 * f13)) < this.mRefreshOffset) {
            return;
        }
        int i13 = (int) (f12 * f13);
        this.mHeaderViewHeight = i13;
        if (this.f8099r < i13) {
            this.f8099r = i13;
        }
        int i14 = this.f8100s;
        int i15 = this.f8099r;
        if (i14 < i15) {
            this.f8100s = i15 + N;
        }
    }

    public void setLoadMore(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855158394")) {
            iSurgeon.surgeon$dispatch("-855158394", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            if (this.f8084c == null || z12 || !this.f8095n) {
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
        TBLoadMoreFooter tBLoadMoreFooter = this.f8084c;
        if (tBLoadMoreFooter != null) {
            tBLoadMoreFooter.setLoadMoreTips(strArr);
        }
    }

    public void setMaxPullDistance(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488367392")) {
            iSurgeon.surgeon$dispatch("-488367392", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8105x = (int) (i12 * this.mDensity);
        }
    }

    public void setMaxPushDistance(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441301557")) {
            iSurgeon.surgeon$dispatch("1441301557", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        float f12 = i12;
        float f13 = this.mDensity;
        if (((int) (f12 * f13)) < this.mFooterViewHeight) {
            return;
        }
        this.f8104w = (int) (f12 * f13);
    }

    public void setOnChildScrollUpCallback(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148856032")) {
            iSurgeon.surgeon$dispatch("-1148856032", new Object[]{this, dVar});
        } else {
            this.f8088g = dVar;
        }
    }

    public void setOnPullRefreshListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178914432")) {
            iSurgeon.surgeon$dispatch("1178914432", new Object[]{this, eVar});
            return;
        }
        this.f8087f = eVar;
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f8083b;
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
        TBLoadMoreFooter tBLoadMoreFooter = this.f8084c;
        if (tBLoadMoreFooter != null) {
            tBLoadMoreFooter.setPushLoadMoreListener(null);
        }
    }

    public void setRefreshOffset(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775013456")) {
            iSurgeon.surgeon$dispatch("1775013456", new Object[]{this, Integer.valueOf(i12)});
        } else {
            setRefreshOffset(i12, false);
        }
    }

    public void setRefreshTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750240721")) {
            iSurgeon.surgeon$dispatch("750240721", new Object[]{this, strArr});
            return;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f8083b;
        if (tBAbsRefreshHeader != null) {
            tBAbsRefreshHeader.setRefreshTips(strArr);
        }
    }

    public void setRefreshing(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651708498")) {
            iSurgeon.surgeon$dispatch("1651708498", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (this.f8083b == null) {
            return;
        }
        if (!z12 || this.f8094m == z12) {
            setRefreshing(z12, false);
            return;
        }
        this.f8094m = z12;
        i((this.mHeaderViewHeight + this.mOriginalOffsetTop) - this.mCurrentTargetOffsetTop);
        this.f8092k = false;
        a aVar = this.J;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1309115382")) {
            iSurgeon2.surgeon$dispatch("-1309115382", new Object[]{this, aVar});
            return;
        }
        this.f8083b.setVisibility(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(getResources().getInteger(R.integer.config_mediumAnimTime));
        if (aVar != null) {
            valueAnimatorOfInt.addListener(aVar);
        }
        valueAnimatorOfInt.start();
    }

    public void setTargetScrollWithLayout(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500489625")) {
            iSurgeon.surgeon$dispatch("1500489625", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f8093l = z12;
        }
    }

    public TBSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8085d = -1;
        this.f8086e = -1;
        this.f8093l = true;
        this.f8097p = -1;
        this.f8098q = 1.0f;
        this.f8099r = -1;
        this.f8100s = -1;
        this.f8102u = true;
        this.f8103v = 0;
        this.f8107z = 2000L;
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
        this.f8089h = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f8090i = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f8091j = typedArrayObtainStyledAttributes.getBoolean(2, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        if (!this.f8091j || this.f8089h) {
            this.mHeaderViewWidth = this.mDisplayMetrics.widthPixels;
            this.mHeaderViewHeight = (int) typedArrayObtainStyledAttributes.getDimension(3, K);
            this.mFooterViewWidth = this.mDisplayMetrics.widthPixels;
            this.mFooterViewHeight = (int) typedArrayObtainStyledAttributes.getDimension(4, L);
            typedArrayObtainStyledAttributes.recycle();
            o6.c.b((Activity) getContext());
            this.I = o6.c.a((Activity) getContext());
            this.f8106y = new DecelerateInterpolator(2.0f);
            this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            if (!z12) {
                createHeaderView();
            }
            if (!z13) {
                createFooterView();
            }
            ViewCompat.s(this);
            this.mRefreshOffset = 0;
            int i12 = K;
            this.f8099r = i12;
            this.f8100s = i12 + N;
            this.f8104w = M;
            int i13 = -this.I;
            this.mOriginalOffsetTop = i13;
            this.mCurrentTargetOffsetTop = i13;
        }
    }

    public void setRefreshOffset(int i12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809111932")) {
            iSurgeon.surgeon$dispatch("-809111932", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            int iC = o6.c.c(getContext());
            this.mRefreshOffset = ((int) (i12 * getResources().getDisplayMetrics().density)) + iC;
            this.mHeaderViewHeight += iC;
        } else {
            this.mRefreshOffset = (int) (i12 * getResources().getDisplayMetrics().density);
        }
        int i13 = -this.I;
        int i14 = this.mRefreshOffset;
        int i15 = i13 + i14;
        this.mOriginalOffsetTop = i15;
        this.mCurrentTargetOffsetTop = i15;
        if (this.mHeaderViewHeight < i14) {
            this.mHeaderViewHeight = i14 + ((int) (getResources().getDisplayMetrics().density * 24.0f));
        }
        int i16 = this.f8099r;
        int i17 = this.mHeaderViewHeight;
        if (i16 < i17) {
            this.f8099r = i17;
        }
        int i18 = this.f8100s;
        int i19 = this.f8099r;
        if (i18 < i19) {
            this.f8100s = i19 + N;
        }
    }

    public void setRefreshing(boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336598334")) {
            iSurgeon.surgeon$dispatch("-336598334", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f8083b;
        if (tBAbsRefreshHeader == null) {
            return;
        }
        boolean z14 = this.f8094m;
        a aVar = this.J;
        if (z14 != z12) {
            this.f8092k = z13;
            d();
            this.f8094m = z12;
            if (z12) {
                this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.REFRESHING);
                a(this.mCurrentTargetOffsetTop, aVar);
                return;
            } else {
                this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
                b(this.mCurrentTargetOffsetTop, aVar);
                return;
            }
        }
        if (tBAbsRefreshHeader.getCurrentState() == TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END) {
            this.f8094m = false;
            this.f8083b.changeToState(TBAbsRefreshHeader.RefreshState.NONE);
            b(this.mCurrentTargetOffsetTop, aVar);
        }
    }
}
