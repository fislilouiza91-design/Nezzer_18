package com.ahe.android.hybridengine.widget.recycler.nested;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.view.ViewCompat;
import androidx.core.view.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERecyclerEmptyLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.recycler.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENestedScrollerView extends FrameLayout implements c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView f5945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f5946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5948g;
    public boolean isDraggingToRefresh;

    public class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1809856930")) {
                iSurgeon.surgeon$dispatch("-1809856930", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            } else {
                super.onScrollStateChanged(recyclerView, i10);
                AHENestedScrollerView.access$000(AHENestedScrollerView.this, i10);
            }
        }
    }

    public interface b {
    }

    public AHENestedScrollerView(@NonNull Context context) {
        super(context);
        this.f5943b = true;
        this.isDraggingToRefresh = false;
        this.f5947f = -1;
        new SparseIntArray();
        this.f5948g = 0;
    }

    public static void access$000(AHENestedScrollerView aHENestedScrollerView, int i10) {
        aHENestedScrollerView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835535616")) {
            iSurgeon.surgeon$dispatch("-1835535616", new Object[]{aHENestedScrollerView, Integer.valueOf(i10)});
        }
    }

    public final int a(View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340051001")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1340051001", new Object[]{this, view, view2})).intValue();
        }
        if (view2 == null) {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        if (view2.getParent() == view) {
            return view2.getTop();
        }
        return view2.getParent() instanceof View ? a(view, (View) view2.getParent()) : a(view, null);
    }

    public final boolean b(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518613927")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-518613927", new Object[]{this, recyclerView})).booleanValue();
        }
        if (recyclerView == null) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (adapter instanceof h)) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
            staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
            int i10 = iArr[0];
            int i11 = 0;
            while (i11 < layoutManager.getChildCount()) {
                View viewFindViewByPosition = layoutManager.findViewByPosition(i11);
                AHEWidgetNode aHEWidgetNodeW = ((h) adapter).w(i11);
                if (viewFindViewByPosition != null && !(aHEWidgetNodeW instanceof AHERecyclerEmptyLayout)) {
                    return i10 <= i11 && viewFindViewByPosition.getTop() == 0;
                }
                i11++;
            }
            if (iArr[0] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void c(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361932902")) {
            iSurgeon.surgeon$dispatch("-1361932902", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            return;
        }
        viewGroup.scrollBy(0, i10);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "355837987")) {
            iSurgeon2.surgeon$dispatch("355837987", new Object[]{this});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2116265493")) {
            iSurgeon3.surgeon$dispatch("-2116265493", new Object[]{this});
        }
    }

    public void clearChildList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315634463")) {
            iSurgeon.surgeon$dispatch("-315634463", new Object[]{this});
        } else {
            this.f5946e = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258524562")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("258524562", new Object[]{this, motionEvent})).booleanValue();
        }
        motionEvent.getAction();
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getChildIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1096714019") ? ((Integer) iSurgeon.surgeon$dispatch("1096714019", new Object[]{this})).intValue() : this.f5947f;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453199024") ? ((Integer) iSurgeon.surgeon$dispatch("1453199024", new Object[]{this})).intValue() : this.f5944c;
    }

    public int getStickyHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1387489609") ? ((Integer) iSurgeon.surgeon$dispatch("1387489609", new Object[]{this})).intValue() : this.f5948g;
    }

    public RecyclerView getmChildList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1572231680") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1572231680", new Object[]{this}) : this.f5946e;
    }

    public RecyclerView getmRootList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1544715966") ? (RecyclerView) iSurgeon.surgeon$dispatch("1544715966", new Object[]{this}) : this.f5945d;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731125239")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1731125239", new Object[]{this, motionEvent})).booleanValue();
        }
        if (this.f5943b) {
            float y10 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f5942a = y10;
            } else if (action == 2) {
                requestDisallowInterceptTouchEvent(this.f5945d.canScrollVertically(((int) (y10 - this.f5942a)) * (-1)));
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151718511")) {
            iSurgeon.surgeon$dispatch("1151718511", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.isDraggingToRefresh) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2116265493")) {
            iSurgeon2.surgeon$dispatch("-2116265493", new Object[]{this});
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188948228") ? ((Boolean) iSurgeon.surgeon$dispatch("-1188948228", new Object[]{this, view, Float.valueOf(f10), Float.valueOf(f11), Boolean.valueOf(z10)})).booleanValue() : super.onNestedFling(view, f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-86772585") ? ((Boolean) iSurgeon.surgeon$dispatch("-86772585", new Object[]{this, view, Float.valueOf(f10), Float.valueOf(f11)})).booleanValue() : super.onNestedPreFling(view, f10, f11);
    }

    @Override // androidx.core.view.c0
    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        int iA;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879231365")) {
            iSurgeon.surgeon$dispatch("1879231365", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), iArr, Integer.valueOf(i12)});
            return;
        }
        RecyclerView recyclerView2 = this.f5946e;
        if (recyclerView2 == null || (iA = a(this.f5945d, recyclerView2)) == Integer.MAX_VALUE || view != this.f5945d) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1290125410")) {
            iSurgeon2.surgeon$dispatch("-1290125410", new Object[]{this, Integer.valueOf(iA), Integer.valueOf(i11), iArr});
            return;
        }
        int i13 = this.f5948g;
        if (iA != i13) {
            if (iA < i13) {
                iArr[1] = i11;
                this.f5945d.scrollBy(0, iA - i13);
                return;
            }
            if (i11 > 0) {
                int i14 = iA - i13;
                if (i14 >= i11) {
                    return;
                }
                iArr[1] = i11 - i14;
                return;
            }
            if (i11 >= 0 || b(this.f5946e)) {
                return;
            }
            this.f5945d.scrollBy(0, iA - this.f5948g);
            c(this.f5946e, i11);
            iArr[1] = i11;
            return;
        }
        if (i11 > 0 && (recyclerView = this.f5946e) != null) {
            if (recyclerView.canScrollVertically(i11)) {
                c(this.f5946e, i11);
                iArr[1] = i11;
                return;
            }
            RecyclerView recyclerView3 = this.f5945d;
            if (recyclerView3 != null) {
                recyclerView3.stopScroll();
            }
            this.f5946e.stopScroll();
            iArr[1] = i11;
            return;
        }
        if (i11 >= 0) {
            RecyclerView recyclerView4 = this.f5946e;
            if (recyclerView4 != null) {
                ViewCompat.u(recyclerView4);
            }
            ViewCompat.u(this.f5945d);
            return;
        }
        RecyclerView recyclerView5 = this.f5946e;
        if (recyclerView5 != null && !b(recyclerView5)) {
            iArr[1] = i11;
            c(this.f5946e, i11);
        } else {
            RecyclerView recyclerView6 = this.f5946e;
            if (recyclerView6 != null) {
                ViewCompat.u(recyclerView6);
            }
            ViewCompat.u(this.f5945d);
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945643708")) {
            iSurgeon.surgeon$dispatch("1945643708", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            if (i11 != 0 || i13 == 0) {
                return;
            }
            ViewCompat.u(view);
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386345220")) {
            iSurgeon.surgeon$dispatch("1386345220", new Object[]{this, view, view2, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            this.f5944c = i10;
        }
    }

    @Override // androidx.core.view.c0
    public boolean onStartNestedScroll(@Nullable View view, @NonNull View view2, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1288695609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1288695609", new Object[]{this, view, view2, Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        return (i10 != 2 || this.f5945d == null || this.f5946e == null) ? false : true;
    }

    @Override // androidx.core.view.c0
    public void onStopNestedScroll(@NonNull View view, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640246682")) {
            iSurgeon.surgeon$dispatch("640246682", new Object[]{this, view, Integer.valueOf(i10)});
            return;
        }
        this.f5944c = 0;
        if (i10 == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1115804838")) {
                iSurgeon2.surgeon$dispatch("1115804838", new Object[]{this});
            }
        }
        if (1 == i10) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1115804838")) {
                iSurgeon3.surgeon$dispatch("1115804838", new Object[]{this});
            }
        }
    }

    public void setChildIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301726753")) {
            iSurgeon.surgeon$dispatch("-1301726753", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5947f = i10;
        }
    }

    public void setCurrentChild(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378071670")) {
            iSurgeon.surgeon$dispatch("378071670", new Object[]{this, viewGroup});
        } else if (viewGroup != null) {
            this.f5946e = (RecyclerView) viewGroup;
        }
    }

    public void setFixVerticalScrollConflict(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286671026")) {
            iSurgeon.surgeon$dispatch("-286671026", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5943b = z10;
        }
    }

    public void setOnScrollListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467166952")) {
            iSurgeon.surgeon$dispatch("-1467166952", new Object[]{this, bVar});
        }
    }

    public void setRoot(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225301929")) {
            iSurgeon.surgeon$dispatch("-225301929", new Object[]{this, viewGroup});
            return;
        }
        RecyclerView recyclerView = (RecyclerView) viewGroup;
        this.f5945d = recyclerView;
        recyclerView.addOnScrollListener(new a());
    }

    public void setStickyHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481193095")) {
            iSurgeon.surgeon$dispatch("-1481193095", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5948g = i10;
        }
    }

    public void stopAllScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915415472")) {
            iSurgeon.surgeon$dispatch("-915415472", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.f5946e;
        if (recyclerView != null) {
            recyclerView.stopScroll();
        }
        RecyclerView recyclerView2 = this.f5945d;
        if (recyclerView2 != null) {
            recyclerView2.stopScroll();
        }
    }

    public AHENestedScrollerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5943b = true;
        this.isDraggingToRefresh = false;
        this.f5947f = -1;
        new SparseIntArray();
        this.f5948g = 0;
    }

    public AHENestedScrollerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5943b = true;
        this.isDraggingToRefresh = false;
        this.f5947f = -1;
        new SparseIntArray();
        this.f5948g = 0;
    }
}
