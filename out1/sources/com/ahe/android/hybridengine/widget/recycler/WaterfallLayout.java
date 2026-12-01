package com.ahe.android.hybridengine.widget.recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.recycler.nested.AHENestedScrollerView;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout;
import com.ahe.android.hybridengine.widget.recycler.view.AHERecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WaterfallLayout implements d, TBSwipeRefreshLayout.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public com.ahe.android.hybridengine.widget.recycler.a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f5856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TBSwipeRefreshLayout.e f5857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RecyclerView.OnScrollListener f5858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WaterfallLayoutRelativeLayout f5859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public StickyLayout f5860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k f5861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f5862s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RecyclerView.LayoutManager f5863t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RecyclerView f5864u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TBSwipeRefreshLayout f5865v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5866w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TBAbsRefreshHeader f5867x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AHENestedScrollerView f5868y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5869z;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5871a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5876f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f5877g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String[] f5878h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5879i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public TBAbsRefreshHeader f5880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public AHENestedScrollerView f5881k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f5882l;

        public final a a(AHENestedScrollerView aHENestedScrollerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2061491207")) {
                return (a) iSurgeon.surgeon$dispatch("2061491207", new Object[]{this, aHENestedScrollerView});
            }
            this.f5881k = aHENestedScrollerView;
            return this;
        }

        public final WaterfallLayout b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1272734002")) {
                return (WaterfallLayout) iSurgeon.surgeon$dispatch("-1272734002", new Object[]{this});
            }
            int i10 = this.f5871a;
            int i11 = this.f5872b;
            int i12 = this.f5873c;
            int i13 = this.f5874d;
            int i14 = this.f5875e;
            int i15 = this.f5876f;
            boolean z10 = this.f5877g;
            String[] strArr = this.f5878h;
            boolean z11 = this.f5879i;
            TBAbsRefreshHeader tBAbsRefreshHeader = this.f5880j;
            AHENestedScrollerView aHENestedScrollerView = this.f5881k;
            boolean z12 = this.f5882l;
            WaterfallLayout waterfallLayout = new WaterfallLayout();
            waterfallLayout.f5866w = true;
            waterfallLayout.f5844a = i10;
            waterfallLayout.f5845b = i11;
            waterfallLayout.f5846c = i12;
            waterfallLayout.f5847d = i13;
            waterfallLayout.f5848e = 0;
            waterfallLayout.f5849f = 0;
            waterfallLayout.f5850g = 0;
            waterfallLayout.f5851h = 0;
            waterfallLayout.f5852i = i14;
            waterfallLayout.f5853j = i15;
            waterfallLayout.f5854k = z10;
            waterfallLayout.f5856m = strArr;
            waterfallLayout.f5855l = z11;
            waterfallLayout.f5867x = tBAbsRefreshHeader;
            waterfallLayout.f5868y = aHENestedScrollerView;
            waterfallLayout.f5869z = z12;
            return waterfallLayout;
        }

        public final a c(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1910792909")) {
                return (a) iSurgeon.surgeon$dispatch("1910792909", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5871a = i10;
            return this;
        }

        public final a d(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "523155750")) {
                return (a) iSurgeon.surgeon$dispatch("523155750", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5872b = i10;
            return this;
        }

        public final a e(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1529481564")) {
                return (a) iSurgeon.surgeon$dispatch("1529481564", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f5879i = z10;
            return this;
        }

        public final a f(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "47563793")) {
                return (a) iSurgeon.surgeon$dispatch("47563793", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f5882l = z10;
            return this;
        }

        public final a g(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "821622434")) {
                return (a) iSurgeon.surgeon$dispatch("821622434", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f5877g = z10;
            return this;
        }

        public final a h(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1605317399")) {
                return (a) iSurgeon.surgeon$dispatch("1605317399", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5873c = i10;
            return this;
        }

        public final a i(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "59138395")) {
                return (a) iSurgeon.surgeon$dispatch("59138395", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5875e = i10;
            return this;
        }

        public final a j(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "296988856")) {
                return (a) iSurgeon.surgeon$dispatch("296988856", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5876f = i10;
            return this;
        }

        public final a k(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1145908678") ? (a) iSurgeon.surgeon$dispatch("-1145908678", new Object[]{this, Boolean.valueOf(z10)}) : this;
        }

        public final a l(String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15824087")) {
                return (a) iSurgeon.surgeon$dispatch("15824087", new Object[]{this, strArr});
            }
            this.f5878h = strArr;
            return this;
        }

        public final a m(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1580067830")) {
                return (a) iSurgeon.surgeon$dispatch("1580067830", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f5874d = i10;
            return this;
        }

        public final a n(TBAbsRefreshHeader tBAbsRefreshHeader) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1459136355")) {
                return (a) iSurgeon.surgeon$dispatch("-1459136355", new Object[]{this, tBAbsRefreshHeader});
            }
            this.f5880j = tBAbsRefreshHeader;
            return this;
        }
    }

    public static class b extends com.ahe.android.hybridengine.view.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.view.i
        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-772005810")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-772005810", new Object[]{this})).booleanValue();
            }
            return super.c() && !"VTR-AL00".equals(Build.MODEL);
        }
    }

    public final boolean a(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1687030572") ? ((Boolean) iSurgeon.surgeon$dispatch("-1687030572", new Object[]{this, tBSwipeRefreshLayout})).booleanValue() : !this.f5866w;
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
    public final View b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61934826")) {
            return (View) iSurgeon.surgeon$dispatch("61934826", new Object[]{this, context});
        }
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = new WaterfallLayoutRelativeLayout(context);
        this.f5859p = waterfallLayoutRelativeLayout;
        waterfallLayoutRelativeLayout.setTranslationY(-1.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.leftMargin = this.f5852i;
        marginLayoutParams.rightMargin = this.f5853j;
        this.f5859p.setLayoutParams(marginLayoutParams);
        this.f5859p.setPadding(this.f5848e, this.f5850g, this.f5849f, this.f5851h);
        TBSwipeRefreshLayout tBSwipeRefreshLayout = new TBSwipeRefreshLayout(context);
        this.f5865v = tBSwipeRefreshLayout;
        tBSwipeRefreshLayout.setOnChildScrollUpCallback(this);
        TBAbsRefreshHeader tBAbsRefreshHeader = this.f5867x;
        if (tBAbsRefreshHeader != null) {
            this.f5865v.setHeaderView(tBAbsRefreshHeader);
        }
        if (this.f5854k) {
            this.f5865v.enablePullRefresh(true);
        }
        TBSwipeRefreshLayout.e eVar = this.f5857n;
        if (eVar != null) {
            this.f5865v.setOnPullRefreshListener(eVar);
        }
        this.f5865v.setLoadMoreTips(null);
        this.f5865v.setRefreshTips(this.f5856m);
        AHERecyclerView aHERecyclerView = new AHERecyclerView(context);
        k kVar = new k();
        this.f5861r = kVar;
        aHERecyclerView.addItemDecoration(kVar);
        j jVar = new j(this.f5845b, this.f5846c, this.f5847d, this.f5844a, this.f5869z);
        this.f5862s = jVar;
        aHERecyclerView.addItemDecoration(jVar);
        this.f5864u = aHERecyclerView;
        RecyclerView.OnScrollListener onScrollListener = this.f5858o;
        if (onScrollListener != null) {
            aHERecyclerView.addOnScrollListener(onScrollListener);
        }
        i(aHERecyclerView, context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(aHERecyclerView);
        this.f5865v.addView(frameLayout);
        this.f5859p.addView(this.f5865v, -1, -1);
        StickyLayout stickyLayout = new StickyLayout(context);
        this.f5860q = stickyLayout;
        stickyLayout.setRecyclerView(this.f5864u);
        frameLayout.addView(this.f5860q, -1, -1);
        this.f5861r.f(this.f5860q);
        this.f5860q.setHeightUpdateListener(this);
        AHENestedScrollerView aHENestedScrollerView = this.f5868y;
        if (aHENestedScrollerView == null || aHENestedScrollerView.getmRootList() == null) {
            aHENestedScrollerView.addView(this.f5859p);
            aHENestedScrollerView.setRoot(aHERecyclerView);
            return aHENestedScrollerView;
        }
        if (aHENestedScrollerView.getmChildList() == null) {
            aHENestedScrollerView.setCurrentChild(aHERecyclerView);
        }
        return this.f5859p;
    }

    public final com.ahe.android.hybridengine.view.i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271247536")) {
            return (com.ahe.android.hybridengine.view.i) iSurgeon.surgeon$dispatch("-1271247536", new Object[]{this});
        }
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = this.f5859p;
        if (waterfallLayoutRelativeLayout != null) {
            return waterfallLayoutRelativeLayout.getCLipRadiusHandler();
        }
        return null;
    }

    public final RecyclerView.OnScrollListener d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-561713800") ? (RecyclerView.OnScrollListener) iSurgeon.surgeon$dispatch("-561713800", new Object[]{this}) : this.f5858o;
    }

    public final com.ahe.android.hybridengine.widget.recycler.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-272738224") ? (com.ahe.android.hybridengine.widget.recycler.a) iSurgeon.surgeon$dispatch("-272738224", new Object[]{this}) : this.A;
    }

    public final RecyclerView f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "201037115") ? (RecyclerView) iSurgeon.surgeon$dispatch("201037115", new Object[]{this}) : this.f5864u;
    }

    public final RecyclerView.LayoutManager g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922228887")) {
            return (RecyclerView.LayoutManager) iSurgeon.surgeon$dispatch("-1922228887", new Object[]{this});
        }
        ScrollStaggeredGridLayoutManager scrollStaggeredGridLayoutManager = new ScrollStaggeredGridLayoutManager(this.f5844a, 1);
        scrollStaggeredGridLayoutManager.f5841a = this;
        return scrollStaggeredGridLayoutManager;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065491603")) {
            iSurgeon.surgeon$dispatch("2065491603", new Object[]{this});
        } else {
            this.f5864u.removeItemDecoration(this.f5861r);
            this.f5864u.addItemDecoration(this.f5861r);
        }
    }

    public final void i(RecyclerView recyclerView, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198387060")) {
            iSurgeon.surgeon$dispatch("198387060", new Object[]{this, recyclerView, context});
            return;
        }
        this.f5864u = recyclerView;
        recyclerView.setItemAnimator(null);
        recyclerView.setHasFixedSize(true);
        if (this.f5855l) {
            recyclerView.setOverScrollMode(2);
        }
        this.f5863t = g();
        recyclerView.setDescendantFocusability(131072);
        recyclerView.setLayoutManager(this.f5863t);
        recyclerView.setClipToPadding(false);
        recyclerView.setSaveEnabled(false);
    }

    public final void j(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z10, String[] strArr, boolean z11, boolean z12) {
        int i20;
        boolean z13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193344107")) {
            iSurgeon.surgeon$dispatch("-193344107", new Object[]{this, Integer.valueOf(i10), -1, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Boolean.valueOf(z10), Boolean.FALSE, strArr, null, Boolean.valueOf(z11), Boolean.valueOf(z12)});
            return;
        }
        if (this.f5859p != null) {
            if (this.f5852i != i18 || this.f5853j != i19) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                marginLayoutParams.leftMargin = i18;
                marginLayoutParams.rightMargin = i19;
                this.f5859p.setLayoutParams(marginLayoutParams);
            }
            if (this.f5848e != i14 || this.f5851h != i17 || this.f5849f != i15 || this.f5850g != i16) {
                this.f5859p.setPadding(i14, i16, i15, i17);
            }
        }
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f5865v;
        if (tBSwipeRefreshLayout != null) {
            if (z10) {
                tBSwipeRefreshLayout.enablePullRefresh(true);
                z13 = false;
            } else {
                z13 = false;
                tBSwipeRefreshLayout.enablePullRefresh(false);
            }
            this.f5865v.enableLoadMore(z13);
            this.f5865v.setLoadMoreTips(null);
            this.f5865v.setRefreshTips(strArr);
        }
        if (this.f5864u != null) {
            k kVar = this.f5861r;
            if (kVar != null) {
                kVar.a();
            }
            if (this.f5845b == i11 && this.f5846c == i12 && this.f5847d == i13 && this.f5844a == i10) {
                i20 = 2;
            } else {
                this.f5864u.removeItemDecoration(this.f5862s);
                i20 = 2;
                j jVar = new j(i11, i12, i13, i10, z12);
                this.f5862s = jVar;
                this.f5864u.addItemDecoration(jVar);
            }
            if (z11) {
                this.f5864u.setOverScrollMode(i20);
            } else {
                this.f5864u.setOverScrollMode(0);
            }
            if (this.f5844a != i10) {
                this.f5844a = i10;
                RecyclerView.LayoutManager layoutManagerG = g();
                this.f5863t = layoutManagerG;
                this.f5864u.setLayoutManager(layoutManagerG);
            }
        }
        this.f5844a = i10;
        this.f5845b = i11;
        this.f5846c = i12;
        this.f5847d = i13;
        this.f5848e = i14;
        this.f5849f = i15;
        this.f5850g = i16;
        this.f5851h = i17;
        this.f5852i = i18;
        this.f5853j = i19;
        this.f5854k = z10;
        this.f5856m = strArr;
        this.f5855l = z11;
    }

    public final void k(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559006149")) {
            iSurgeon.surgeon$dispatch("1559006149", new Object[]{this, hVar});
        } else {
            this.f5864u.setAdapter(hVar);
            this.f5861r.e(hVar);
        }
    }

    public final void l(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13937765")) {
            iSurgeon.surgeon$dispatch("-13937765", new Object[]{this, bVar});
            return;
        }
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = this.f5859p;
        if (waterfallLayoutRelativeLayout != null) {
            waterfallLayoutRelativeLayout.setClipRadiusHandler(bVar);
        }
    }

    public final void m(TBSwipeRefreshLayout.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296317923")) {
            iSurgeon.surgeon$dispatch("296317923", new Object[]{this, eVar});
            return;
        }
        this.f5857n = eVar;
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f5865v;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setOnPullRefreshListener(eVar);
        }
    }

    public final void n(RecyclerView.OnScrollListener onScrollListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697197340")) {
            iSurgeon.surgeon$dispatch("697197340", new Object[]{this, onScrollListener});
            return;
        }
        this.f5858o = onScrollListener;
        RecyclerView recyclerView = this.f5864u;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
            this.f5864u.addOnScrollListener(onScrollListener);
        }
    }

    public final void o(com.ahe.android.hybridengine.widget.recycler.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619561490")) {
            iSurgeon.surgeon$dispatch("-619561490", new Object[]{this, aVar});
            return;
        }
        this.A = aVar;
        RecyclerView recyclerView = this.f5864u;
        if (recyclerView != null) {
            recyclerView.setOnTouchListener(aVar);
        }
    }

    public final void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821731444")) {
            iSurgeon.surgeon$dispatch("-821731444", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public final void q(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513604300")) {
            iSurgeon.surgeon$dispatch("1513604300", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5866w = z10;
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50148152")) {
            iSurgeon.surgeon$dispatch("-50148152", new Object[]{this});
            return;
        }
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f5865v;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setAutoRefreshing(true);
        }
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687553744")) {
            iSurgeon.surgeon$dispatch("1687553744", new Object[]{this});
            return;
        }
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f5865v;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setRefreshing(false);
        }
    }

    public class WaterfallLayoutRelativeLayout extends RelativeLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.ahe.android.hybridengine.view.i f5870a;

        public WaterfallLayoutRelativeLayout(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-823881360")) {
                iSurgeon.surgeon$dispatch("-823881360", new Object[]{this, canvas});
                return;
            }
            com.ahe.android.hybridengine.view.i iVar = this.f5870a;
            if (iVar == null) {
                super.dispatchDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.f5870a.b(this, canvas);
                super.dispatchDraw(canvas);
                this.f5870a.a(this, canvas);
            }
        }

        public com.ahe.android.hybridengine.view.i getCLipRadiusHandler() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1243429378") ? (com.ahe.android.hybridengine.view.i) iSurgeon.surgeon$dispatch("1243429378", new Object[]{this}) : this.f5870a;
        }

        public void setClipRadiusHandler(com.ahe.android.hybridengine.view.i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-113654716")) {
                iSurgeon.surgeon$dispatch("-113654716", new Object[]{this, iVar});
            } else {
                this.f5870a = iVar;
            }
        }

        public WaterfallLayoutRelativeLayout(@Nullable Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public WaterfallLayoutRelativeLayout(@Nullable Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
        }
    }
}
