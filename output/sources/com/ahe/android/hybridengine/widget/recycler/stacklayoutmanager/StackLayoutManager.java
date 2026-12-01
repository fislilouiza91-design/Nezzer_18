package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEStackCardLayoutWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StackLayoutManager extends RecyclerView.LayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollOrientation f8118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b f8119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.a f8120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ScrollOrientation f8125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AHEStackCardLayoutWidgetNode.a f8128k;

    public enum ScrollOrientation {
        RIGHT,
        LEFT,
        BOTTOM,
        TOP,
        NONE
    }

    public class a extends RecyclerView.OnFlingListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f8129a;

        public a(RecyclerView recyclerView) {
            this.f8129a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
        public final boolean onFling(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1771324113")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1771324113", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
            }
            StackLayoutManager stackLayoutManager = StackLayoutManager.this;
            if (stackLayoutManager.f8124g) {
                int i14 = c.f8133a[stackLayoutManager.f8118a.ordinal()];
                if (i14 == 1 || i14 == 3) {
                    if (i12 > 0) {
                        stackLayoutManager.f8125h = ScrollOrientation.LEFT;
                    } else if (i12 < 0) {
                        stackLayoutManager.f8125h = ScrollOrientation.RIGHT;
                    } else {
                        stackLayoutManager.f8125h = ScrollOrientation.NONE;
                    }
                    int i15 = stackLayoutManager.f8122e;
                    if (i15 >= 1 && i15 < (stackLayoutManager.getItemCount() - 1) * stackLayoutManager.getWidth()) {
                        stackLayoutManager.f8123f = true;
                    }
                } else {
                    if (i13 > 0) {
                        stackLayoutManager.f8125h = ScrollOrientation.TOP;
                    } else if (i13 < 0) {
                        stackLayoutManager.f8125h = ScrollOrientation.BOTTOM;
                    } else {
                        stackLayoutManager.f8125h = ScrollOrientation.NONE;
                    }
                    int i16 = stackLayoutManager.f8122e;
                    if (i16 >= 1 && i16 < (stackLayoutManager.getItemCount() - 1) * stackLayoutManager.getHeight()) {
                        stackLayoutManager.f8123f = true;
                    }
                }
                StackLayoutManager.k(stackLayoutManager, this.f8129a);
            }
            return stackLayoutManager.f8124g;
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f8131a;

        public b(RecyclerView recyclerView) {
            this.f8131a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1564939010")) {
                iSurgeon.surgeon$dispatch("-1564939010", new Object[]{this, recyclerView, Integer.valueOf(i12)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i12);
            StackLayoutManager stackLayoutManager = StackLayoutManager.this;
            if (i12 != 0) {
                if (i12 == 1) {
                    stackLayoutManager.f8123f = false;
                }
            } else {
                stackLayoutManager.w(stackLayoutManager.getItemCount() > 0 ? stackLayoutManager.m() % stackLayoutManager.getItemCount() : stackLayoutManager.m());
                if (stackLayoutManager.f8123f) {
                    stackLayoutManager.f8123f = false;
                } else {
                    stackLayoutManager.f8123f = true;
                    StackLayoutManager.k(stackLayoutManager, this.f8131a);
                }
            }
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8133a;

        static {
            int[] iArr = new int[ScrollOrientation.values().length];
            f8133a = iArr;
            try {
                iArr[ScrollOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8133a[ScrollOrientation.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8133a[ScrollOrientation.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8133a[ScrollOrientation.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public StackLayoutManager(com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.c cVar) {
        ScrollOrientation scrollOrientation = cVar.f8148a;
        int i12 = cVar.f8149b;
        float f12 = cVar.f8150c;
        boolean z12 = cVar.f8151d;
        boolean z13 = cVar.f8152e;
        float f13 = cVar.f8153f;
        float f14 = cVar.f8154g;
        this.f8123f = false;
        this.f8127j = -1;
        this.f8118a = scrollOrientation;
        this.f8121d = i12;
        this.f8126i = z13 && (scrollOrientation == ScrollOrientation.LEFT || scrollOrientation == ScrollOrientation.TOP);
        this.f8124g = z12;
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = new com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b();
        bVar.f8140d = false;
        bVar.f8141e = 0;
        bVar.f8142f = 0;
        bVar.f8143g = 0;
        bVar.f8144h = 0;
        bVar.f8145i = 0;
        bVar.f8146j = 0;
        bVar.f8137a = scrollOrientation;
        bVar.f8138b = i12;
        bVar.f8139c = f12;
        this.f8119b = bVar;
        this.f8120c = new com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.a(f13, f14, i12);
        int i13 = c.f8133a[scrollOrientation.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.f8122e = 0;
        } else {
            this.f8122e = Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    public static void k(StackLayoutManager stackLayoutManager, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351910702")) {
            iSurgeon.surgeon$dispatch("-1351910702", new Object[]{stackLayoutManager, recyclerView});
            return;
        }
        if (!stackLayoutManager.f8124g || stackLayoutManager.l() == 0.0f) {
            return;
        }
        stackLayoutManager.f8123f = true;
        int iM = stackLayoutManager.m();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-916537761")) {
            iM = ((Integer) iSurgeon2.surgeon$dispatch("-916537761", new Object[]{stackLayoutManager, Integer.valueOf(iM)})).intValue();
        } else {
            ScrollOrientation scrollOrientation = stackLayoutManager.f8125h;
            int i12 = c.f8133a[stackLayoutManager.f8118a.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    if (scrollOrientation != ScrollOrientation.TOP) {
                        iM++;
                    } else if (scrollOrientation != ScrollOrientation.BOTTOM) {
                    }
                } else if (i12 != 3) {
                    if (i12 != 4) {
                        if (stackLayoutManager.l() >= 0.5d) {
                            iM++;
                        }
                    }
                }
                if (scrollOrientation != ScrollOrientation.BOTTOM) {
                    iM++;
                } else if (scrollOrientation != ScrollOrientation.TOP) {
                    if (stackLayoutManager.l() >= 0.5d) {
                        iM++;
                    }
                }
            } else if (scrollOrientation == ScrollOrientation.LEFT) {
                iM++;
            } else if (scrollOrientation != ScrollOrientation.RIGHT) {
            }
            if (scrollOrientation == ScrollOrientation.RIGHT) {
                iM++;
            } else if (scrollOrientation != ScrollOrientation.LEFT) {
                if (scrollOrientation != ScrollOrientation.TOP) {
                    iM++;
                } else if (scrollOrientation != ScrollOrientation.BOTTOM) {
                    if (scrollOrientation != ScrollOrientation.BOTTOM) {
                        iM++;
                    } else if (scrollOrientation != ScrollOrientation.TOP) {
                        if (stackLayoutManager.l() >= 0.5d) {
                            iM++;
                        }
                    }
                }
            }
        }
        stackLayoutManager.u(recyclerView, iM);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598065071")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1598065071", new Object[]{this})).booleanValue();
        }
        ScrollOrientation scrollOrientation = ScrollOrientation.RIGHT;
        ScrollOrientation scrollOrientation2 = this.f8118a;
        return scrollOrientation2 == scrollOrientation || scrollOrientation2 == ScrollOrientation.LEFT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981986177")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-981986177", new Object[]{this})).booleanValue();
        }
        ScrollOrientation scrollOrientation = ScrollOrientation.BOTTOM;
        ScrollOrientation scrollOrientation2 = this.f8118a;
        return scrollOrientation2 == scrollOrientation || scrollOrientation2 == ScrollOrientation.TOP;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2025730756") ? (RecyclerView.LayoutParams) iSurgeon.surgeon$dispatch("-2025730756", new Object[]{this}) : new RecyclerView.LayoutParams(-2, -2);
    }

    public final float l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317704438")) {
            return ((Float) iSurgeon.surgeon$dispatch("1317704438", new Object[]{this})).floatValue();
        }
        if (getWidth() == 0 || getHeight() == 0) {
            return 0.0f;
        }
        int i12 = c.f8133a[this.f8118a.ordinal()];
        if (i12 == 1) {
            return ((this.f8122e % getWidth()) * 1.0f) / getWidth();
        }
        if (i12 == 2) {
            return ((this.f8122e % getHeight()) * 1.0f) / getHeight();
        }
        if (i12 != 3) {
            float height = 1.0f - (((this.f8122e % getHeight()) * 1.0f) / getHeight());
            if (height == 1.0f) {
                return 0.0f;
            }
            return height;
        }
        float width = 1.0f - (((this.f8122e % getWidth()) * 1.0f) / getWidth());
        if (width == 1.0f) {
            return 0.0f;
        }
        return width;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355703174")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1355703174", new Object[]{this})).intValue();
        }
        if (getWidth() == 0 || getHeight() == 0) {
            return 0;
        }
        int i12 = c.f8133a[this.f8118a.ordinal()];
        if (i12 == 1) {
            return (int) Math.floor((((double) this.f8122e) * 1.0d) / ((double) getWidth()));
        }
        if (i12 != 2) {
            return i12 != 3 ? (int) (((double) (getItemCount() - 1)) - Math.ceil((((double) this.f8122e) * 1.0d) / ((double) getHeight()))) : (int) (((double) (getItemCount() - 1)) - Math.ceil((((double) this.f8122e) * 1.0d) / ((double) getWidth())));
        }
        return (int) Math.floor((((double) this.f8122e) * 1.0d) / ((double) getHeight()));
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123640320")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-123640320", new Object[]{this})).intValue();
        }
        int iM = m();
        boolean z12 = this.f8126i;
        int i12 = this.f8121d;
        return z12 ? iM + i12 : Math.min(iM + i12, getItemCount() - 1);
    }

    public final int o(int i12) {
        int width;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806779059")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1806779059", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        int i13 = c.f8133a[this.f8118a.ordinal()];
        if (i13 == 1) {
            width = getWidth();
        } else {
            if (i13 != 2) {
                return i13 != 3 ? getHeight() * ((getItemCount() - 1) - i12) : getWidth() * ((getItemCount() - 1) - i12);
            }
            width = getHeight();
        }
        return width * i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1541529878")) {
            iSurgeon.surgeon$dispatch("1541529878", new Object[]{this, recyclerView});
            return;
        }
        super.onAttachedToWindow(recyclerView);
        recyclerView.setOnFlingListener(new a(recyclerView));
        recyclerView.addOnScrollListener(new b(recyclerView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213319219")) {
            iSurgeon.surgeon$dispatch("-213319219", new Object[]{this, recycler, state});
            return;
        }
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = this.f8119b;
        if (bVar == null) {
            return;
        }
        bVar.b();
        removeAndRecycleAllViews(recycler);
        if (getItemCount() > 0) {
            this.f8122e = p(this.f8122e);
            if (this.f8126i) {
                s(recycler);
            } else {
                r(recycler);
            }
        }
        w(getItemCount() > 0 ? m() % getItemCount() : m());
    }

    public final int p(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347752000")) {
            return ((Integer) iSurgeon.surgeon$dispatch("347752000", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        int i13 = c.f8133a[this.f8118a.ordinal()];
        boolean z12 = this.f8126i;
        if (i13 == 1 || i13 == 3) {
            return Math.max(Math.min((getItemCount() - 1) * getWidth() * (z12 ? 500 : 1), i12), 0);
        }
        return Math.max(Math.min((getItemCount() - 1) * getHeight() * (z12 ? 500 : 1), i12), 0);
    }

    public final int q(int i12, RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879664855")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1879664855", new Object[]{this, Integer.valueOf(i12), recycler})).intValue();
        }
        int i13 = this.f8122e + i12;
        int iP = p(i13);
        this.f8122e = iP;
        int i14 = (iP - i13) + i12;
        if (i14 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f8126i) {
            s(recycler);
            return i14;
        }
        r(recycler);
        return i14;
    }

    public final void r(RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059348231")) {
            iSurgeon.surgeon$dispatch("1059348231", new Object[]{this, recycler});
            return;
        }
        int iM = m();
        int iMin = Math.min(n(), getItemCount() - 1);
        float fL = l();
        for (int i12 = iMin; i12 >= iM; i12--) {
            View viewForPosition = recycler.getViewForPosition(i12);
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i13 = i12 - iM;
                this.f8119b.a(this, this.f8122e, fL, viewForPosition, i13, this.f8120c);
                this.f8120c.a(i13, viewForPosition, fL);
            }
        }
        int i14 = iM - 1;
        if (i14 >= 0) {
            t(recycler.getViewForPosition(i14), recycler);
        }
        int i15 = iMin + 1;
        if (i15 < getItemCount()) {
            t(recycler.getViewForPosition(i15), recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770870814")) {
            iSurgeon.surgeon$dispatch("-770870814", new Object[]{this});
            return;
        }
        super.requestLayout();
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = this.f8119b;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final void s(RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423269805")) {
            iSurgeon.surgeon$dispatch("-423269805", new Object[]{this, recycler});
            return;
        }
        int iM = m();
        int iN = n();
        float fL = l();
        for (int i12 = iN; i12 >= iM; i12--) {
            View viewForPosition = recycler.getViewForPosition(i12 % getItemCount());
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i13 = i12 - iM;
                this.f8119b.a(this, this.f8122e, fL, viewForPosition, i13, this.f8120c);
                this.f8120c.a(i13, viewForPosition, fL);
            }
        }
        int i14 = iM - 1;
        if (i14 >= 0) {
            t(recycler.getViewForPosition(i14 % getItemCount()), recycler);
        }
        int i15 = iN + 1;
        if (i15 < getItemCount()) {
            t(recycler.getViewForPosition(i15 % getItemCount()), recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i12, RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413217438") ? ((Integer) iSurgeon.surgeon$dispatch("413217438", new Object[]{this, Integer.valueOf(i12), recycler, state})).intValue() : q(i12, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51206715")) {
            iSurgeon.surgeon$dispatch("-51206715", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (i12 < 0 || i12 >= getItemCount()) {
                throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
            }
            this.f8123f = true;
            this.f8122e = o(i12);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i12, RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1487922124") ? ((Integer) iSurgeon.surgeon$dispatch("1487922124", new Object[]{this, Integer.valueOf(i12), recycler, state})).intValue() : q(i12, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046768832")) {
            iSurgeon.surgeon$dispatch("2046768832", new Object[]{this, recyclerView, state, Integer.valueOf(i12)});
            return;
        }
        super.smoothScrollToPosition(recyclerView, state, i12);
        if (i12 < 0 || i12 >= getItemCount()) {
            throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
        }
        this.f8123f = true;
        u(recyclerView, i12);
    }

    public final void t(View view, RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305600825")) {
            iSurgeon.surgeon$dispatch("305600825", new Object[]{this, recycler, view});
            return;
        }
        if (view != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1124252549")) {
                iSurgeon2.surgeon$dispatch("1124252549", new Object[]{this, view});
            } else {
                view.setRotationY(0.0f);
                view.setRotationX(0.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
            }
            removeAndRecycleView(view, recycler);
        }
    }

    public final void u(RecyclerView recyclerView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780511193")) {
            iSurgeon.surgeon$dispatch("-780511193", new Object[]{this, Integer.valueOf(i12), recyclerView, Boolean.TRUE});
            return;
        }
        int iO = o(i12);
        int i13 = c.f8133a[this.f8118a.ordinal()];
        if (i13 == 1 || i13 == 3) {
            recyclerView.smoothScrollBy(iO - this.f8122e, 0);
        } else {
            recyclerView.smoothScrollBy(0, iO - this.f8122e);
        }
    }

    public final void v(AHEStackCardLayoutWidgetNode.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531050018")) {
            iSurgeon.surgeon$dispatch("1531050018", new Object[]{this, aVar});
        } else {
            this.f8128k = aVar;
        }
    }

    public final void w(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832944133")) {
            iSurgeon.surgeon$dispatch("832944133", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        AHEStackCardLayoutWidgetNode.a aVar = this.f8128k;
        if (aVar == null || !this.f8124g || i12 == this.f8127j) {
            return;
        }
        this.f8127j = i12;
        aVar.a(i12);
    }
}
