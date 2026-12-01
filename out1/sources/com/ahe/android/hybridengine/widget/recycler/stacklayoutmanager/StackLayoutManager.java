package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import android.view.View;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEStackCardLayoutWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StackLayoutManager extends RecyclerView.LayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollOrientation f6015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b f6016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.a f6017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ScrollOrientation f6022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AHEStackCardLayoutWidgetNode.a f6025k;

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
        public final /* synthetic */ RecyclerView f6026a;

        public a(RecyclerView recyclerView) {
            this.f6026a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
        public final boolean onFling(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1771324113")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1771324113", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
            }
            StackLayoutManager stackLayoutManager = StackLayoutManager.this;
            if (stackLayoutManager.f6021g) {
                int i12 = c.f6030a[stackLayoutManager.f6015a.ordinal()];
                if (i12 == 1 || i12 == 3) {
                    if (i10 > 0) {
                        stackLayoutManager.f6022h = ScrollOrientation.LEFT;
                    } else if (i10 < 0) {
                        stackLayoutManager.f6022h = ScrollOrientation.RIGHT;
                    } else {
                        stackLayoutManager.f6022h = ScrollOrientation.NONE;
                    }
                    int i13 = stackLayoutManager.f6019e;
                    if (i13 >= 1 && i13 < (stackLayoutManager.getItemCount() - 1) * stackLayoutManager.getWidth()) {
                        stackLayoutManager.f6020f = true;
                    }
                } else {
                    if (i11 > 0) {
                        stackLayoutManager.f6022h = ScrollOrientation.TOP;
                    } else if (i11 < 0) {
                        stackLayoutManager.f6022h = ScrollOrientation.BOTTOM;
                    } else {
                        stackLayoutManager.f6022h = ScrollOrientation.NONE;
                    }
                    int i14 = stackLayoutManager.f6019e;
                    if (i14 >= 1 && i14 < (stackLayoutManager.getItemCount() - 1) * stackLayoutManager.getHeight()) {
                        stackLayoutManager.f6020f = true;
                    }
                }
                StackLayoutManager.k(stackLayoutManager, this.f6026a);
            }
            return stackLayoutManager.f6021g;
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f6028a;

        public b(RecyclerView recyclerView) {
            this.f6028a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1564939010")) {
                iSurgeon.surgeon$dispatch("-1564939010", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i10);
            StackLayoutManager stackLayoutManager = StackLayoutManager.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    stackLayoutManager.f6020f = false;
                }
            } else {
                stackLayoutManager.w(stackLayoutManager.getItemCount() > 0 ? stackLayoutManager.m() % stackLayoutManager.getItemCount() : stackLayoutManager.m());
                if (stackLayoutManager.f6020f) {
                    stackLayoutManager.f6020f = false;
                } else {
                    stackLayoutManager.f6020f = true;
                    StackLayoutManager.k(stackLayoutManager, this.f6028a);
                }
            }
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6030a;

        static {
            int[] iArr = new int[ScrollOrientation.values().length];
            f6030a = iArr;
            try {
                iArr[ScrollOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6030a[ScrollOrientation.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6030a[ScrollOrientation.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6030a[ScrollOrientation.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public StackLayoutManager(com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.c cVar) {
        ScrollOrientation scrollOrientation = cVar.f6045a;
        int i10 = cVar.f6046b;
        float f10 = cVar.f6047c;
        boolean z10 = cVar.f6048d;
        boolean z11 = cVar.f6049e;
        float f11 = cVar.f6050f;
        float f12 = cVar.f6051g;
        this.f6020f = false;
        this.f6024j = -1;
        this.f6015a = scrollOrientation;
        this.f6018d = i10;
        this.f6023i = z11 && (scrollOrientation == ScrollOrientation.LEFT || scrollOrientation == ScrollOrientation.TOP);
        this.f6021g = z10;
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = new com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b();
        bVar.f6037d = false;
        bVar.f6038e = 0;
        bVar.f6039f = 0;
        bVar.f6040g = 0;
        bVar.f6041h = 0;
        bVar.f6042i = 0;
        bVar.f6043j = 0;
        bVar.f6034a = scrollOrientation;
        bVar.f6035b = i10;
        bVar.f6036c = f10;
        this.f6016b = bVar;
        this.f6017c = new com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.a(f11, f12, i10);
        int i11 = c.f6030a[scrollOrientation.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.f6019e = 0;
        } else {
            this.f6019e = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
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
        if (!stackLayoutManager.f6021g || stackLayoutManager.l() == 0.0f) {
            return;
        }
        stackLayoutManager.f6020f = true;
        int iM = stackLayoutManager.m();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-916537761")) {
            iM = ((Integer) iSurgeon2.surgeon$dispatch("-916537761", new Object[]{stackLayoutManager, Integer.valueOf(iM)})).intValue();
        } else {
            ScrollOrientation scrollOrientation = stackLayoutManager.f6022h;
            int i10 = c.f6030a[stackLayoutManager.f6015a.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (scrollOrientation != ScrollOrientation.TOP) {
                        iM++;
                    } else if (scrollOrientation != ScrollOrientation.BOTTOM) {
                    }
                } else if (i10 != 3) {
                    if (i10 != 4) {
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
        ScrollOrientation scrollOrientation2 = this.f6015a;
        return scrollOrientation2 == scrollOrientation || scrollOrientation2 == ScrollOrientation.LEFT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981986177")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-981986177", new Object[]{this})).booleanValue();
        }
        ScrollOrientation scrollOrientation = ScrollOrientation.BOTTOM;
        ScrollOrientation scrollOrientation2 = this.f6015a;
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
        int i10 = c.f6030a[this.f6015a.ordinal()];
        if (i10 == 1) {
            return ((this.f6019e % getWidth()) * 1.0f) / getWidth();
        }
        if (i10 == 2) {
            return ((this.f6019e % getHeight()) * 1.0f) / getHeight();
        }
        if (i10 != 3) {
            float height = 1.0f - (((this.f6019e % getHeight()) * 1.0f) / getHeight());
            if (height == 1.0f) {
                return 0.0f;
            }
            return height;
        }
        float width = 1.0f - (((this.f6019e % getWidth()) * 1.0f) / getWidth());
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
        int i10 = c.f6030a[this.f6015a.ordinal()];
        if (i10 == 1) {
            return (int) Math.floor((((double) this.f6019e) * 1.0d) / ((double) getWidth()));
        }
        if (i10 != 2) {
            return i10 != 3 ? (int) (((double) (getItemCount() - 1)) - Math.ceil((((double) this.f6019e) * 1.0d) / ((double) getHeight()))) : (int) (((double) (getItemCount() - 1)) - Math.ceil((((double) this.f6019e) * 1.0d) / ((double) getWidth())));
        }
        return (int) Math.floor((((double) this.f6019e) * 1.0d) / ((double) getHeight()));
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123640320")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-123640320", new Object[]{this})).intValue();
        }
        int iM = m();
        boolean z10 = this.f6023i;
        int i10 = this.f6018d;
        return z10 ? iM + i10 : Math.min(iM + i10, getItemCount() - 1);
    }

    public final int o(int i10) {
        int width;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806779059")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1806779059", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        int i11 = c.f6030a[this.f6015a.ordinal()];
        if (i11 == 1) {
            width = getWidth();
        } else {
            if (i11 != 2) {
                return i11 != 3 ? getHeight() * ((getItemCount() - 1) - i10) : getWidth() * ((getItemCount() - 1) - i10);
            }
            width = getHeight();
        }
        return width * i10;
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
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = this.f6016b;
        if (bVar == null) {
            return;
        }
        bVar.b();
        removeAndRecycleAllViews(recycler);
        if (getItemCount() > 0) {
            this.f6019e = p(this.f6019e);
            if (this.f6023i) {
                s(recycler);
            } else {
                r(recycler);
            }
        }
        w(getItemCount() > 0 ? m() % getItemCount() : m());
    }

    public final int p(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347752000")) {
            return ((Integer) iSurgeon.surgeon$dispatch("347752000", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        int i11 = c.f6030a[this.f6015a.ordinal()];
        boolean z10 = this.f6023i;
        if (i11 == 1 || i11 == 3) {
            return Math.max(Math.min((getItemCount() - 1) * getWidth() * (z10 ? 500 : 1), i10), 0);
        }
        return Math.max(Math.min((getItemCount() - 1) * getHeight() * (z10 ? 500 : 1), i10), 0);
    }

    public final int q(int i10, RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879664855")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1879664855", new Object[]{this, Integer.valueOf(i10), recycler})).intValue();
        }
        int i11 = this.f6019e + i10;
        int iP = p(i11);
        this.f6019e = iP;
        int i12 = (iP - i11) + i10;
        if (i12 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f6023i) {
            s(recycler);
            return i12;
        }
        r(recycler);
        return i12;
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
        for (int i10 = iMin; i10 >= iM; i10--) {
            View viewForPosition = recycler.getViewForPosition(i10);
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i11 = i10 - iM;
                this.f6016b.a(this, this.f6019e, fL, viewForPosition, i11, this.f6017c);
                this.f6017c.a(i11, viewForPosition, fL);
            }
        }
        int i12 = iM - 1;
        if (i12 >= 0) {
            t(recycler.getViewForPosition(i12), recycler);
        }
        int i13 = iMin + 1;
        if (i13 < getItemCount()) {
            t(recycler.getViewForPosition(i13), recycler);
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
        com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.b bVar = this.f6016b;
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
        for (int i10 = iN; i10 >= iM; i10--) {
            View viewForPosition = recycler.getViewForPosition(i10 % getItemCount());
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i11 = i10 - iM;
                this.f6016b.a(this, this.f6019e, fL, viewForPosition, i11, this.f6017c);
                this.f6017c.a(i11, viewForPosition, fL);
            }
        }
        int i12 = iM - 1;
        if (i12 >= 0) {
            t(recycler.getViewForPosition(i12 % getItemCount()), recycler);
        }
        int i13 = iN + 1;
        if (i13 < getItemCount()) {
            t(recycler.getViewForPosition(i13 % getItemCount()), recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413217438") ? ((Integer) iSurgeon.surgeon$dispatch("413217438", new Object[]{this, Integer.valueOf(i10), recycler, state})).intValue() : q(i10, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51206715")) {
            iSurgeon.surgeon$dispatch("-51206715", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (i10 < 0 || i10 >= getItemCount()) {
                throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
            }
            this.f6020f = true;
            this.f6019e = o(i10);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i10, RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1487922124") ? ((Integer) iSurgeon.surgeon$dispatch("1487922124", new Object[]{this, Integer.valueOf(i10), recycler, state})).intValue() : q(i10, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046768832")) {
            iSurgeon.surgeon$dispatch("2046768832", new Object[]{this, recyclerView, state, Integer.valueOf(i10)});
            return;
        }
        super.smoothScrollToPosition(recyclerView, state, i10);
        if (i10 < 0 || i10 >= getItemCount()) {
            throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
        }
        this.f6020f = true;
        u(recyclerView, i10);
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

    public final void u(RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780511193")) {
            iSurgeon.surgeon$dispatch("-780511193", new Object[]{this, Integer.valueOf(i10), recyclerView, Boolean.TRUE});
            return;
        }
        int iO = o(i10);
        int i11 = c.f6030a[this.f6015a.ordinal()];
        if (i11 == 1 || i11 == 3) {
            recyclerView.smoothScrollBy(iO - this.f6019e, 0);
        } else {
            recyclerView.smoothScrollBy(0, iO - this.f6019e);
        }
    }

    public final void v(AHEStackCardLayoutWidgetNode.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531050018")) {
            iSurgeon.surgeon$dispatch("1531050018", new Object[]{this, aVar});
        } else {
            this.f6025k = aVar;
        }
    }

    public final void w(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832944133")) {
            iSurgeon.surgeon$dispatch("832944133", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHEStackCardLayoutWidgetNode.a aVar = this.f6025k;
        if (aVar == null || !this.f6021g || i10 == this.f6024j) {
            return;
        }
        this.f6024j = i10;
        aVar.a(i10);
    }
}
