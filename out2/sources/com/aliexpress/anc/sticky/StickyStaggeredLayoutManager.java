package com.aliexpress.anc.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.module.home.kr.anc.tab.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.i;
import vt.a;
import vt.b;
import vt.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class StickyStaggeredLayoutManager extends StaggeredGridLayoutManager implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a a;

    @Nullable
    public StickyHeaderHandler b;
    public final ArrayList c;
    public final SparseArray<dt.a> d;
    public dt.b e;
    public final String f;
    public int g;
    public int h;
    public int i;
    public d j;

    public StickyStaggeredLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.c = new ArrayList();
        this.d = new SparseArray<>();
        this.f = "sticky_type_replace";
        this.g = -1;
        this.h = 0;
        this.i = 0;
        this.j = null;
    }

    @Override // vt.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782263365")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1782263365", new Object[]{this})).intValue();
        }
        int iMax = -1;
        for (int i : findLastVisibleItemPositions((int[]) null)) {
            if (i >= 0) {
                iMax = iMax == -1 ? i : Math.max(iMax, i);
            }
        }
        return iMax;
    }

    @Override // vt.b
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381245837")) {
            iSurgeon.surgeon$dispatch("381245837", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.g = i;
            this.h = i2;
        }
    }

    @Override // vt.b
    public final int c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821924143")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-821924143", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (i == 0) {
            return l();
        }
        for (int i2 = 0; i2 <= getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null) {
                int position = getPosition(childAt);
                if (childAt.getTop() <= i && childAt.getBottom() > i) {
                    return position;
                }
            }
        }
        return -1;
    }

    @Override // vt.b
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149448783") ? ((Integer) iSurgeon.surgeon$dispatch("-149448783", new Object[]{this})).intValue() : l();
    }

    @Override // vt.b
    public final void e(@NonNull dt.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238157668")) {
            iSurgeon.surgeon$dispatch("238157668", new Object[]{this, bVar});
        } else {
            this.e = bVar;
        }
    }

    @Override // vt.b
    public final void f(c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227991220")) {
            iSurgeon.surgeon$dispatch("-227991220", new Object[]{this, c0Var});
            return;
        }
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            stickyHeaderHandler.y(c0Var);
        }
    }

    @Override // vt.b
    public final void g(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143021473")) {
            iSurgeon.surgeon$dispatch("-1143021473", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            scrollToPositionWithOffset(i, i2);
        }
    }

    @Override // vt.b
    @NonNull
    public final RecyclerView.LayoutManager get() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402735274") ? (RecyclerView.LayoutManager) iSurgeon.surgeon$dispatch("-1402735274", new Object[]{this}) : this;
    }

    @Override // vt.b
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185942525")) {
            iSurgeon.surgeon$dispatch("1185942525", new Object[]{this});
        } else {
            this.e = null;
        }
    }

    @Override // vt.b
    @Nullable
    public final RecyclerView.ViewHolder i(@NonNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587638557")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-587638557", new Object[]{this, iAncItemModel});
        }
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            return stickyHeaderHandler.o(iAncItemModel);
        }
        return null;
    }

    @Override // vt.b
    public final void j(@NonNull a aVar, @NonNull StickyHeaderHandler stickyHeaderHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85125435")) {
            iSurgeon.surgeon$dispatch("85125435", new Object[]{this, aVar, stickyHeaderHandler});
            return;
        }
        this.b = stickyHeaderHandler;
        this.a = aVar;
        stickyHeaderHandler.w(aVar);
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435539768")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1435539768", new Object[]{this})).intValue();
        }
        int iMin = -1;
        for (int i : findFirstCompletelyVisibleItemPositions((int[]) null)) {
            if (i >= 0) {
                iMin = iMin == -1 ? i : Math.min(iMin, i);
            }
        }
        return iMin;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-710791006")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-710791006", new Object[]{this})).intValue();
        }
        int iMin = -1;
        for (int i : findFirstVisibleItemPositions((int[]) null)) {
            if (i >= 0) {
                iMin = iMin == -1 ? i : Math.min(iMin, i);
            }
        }
        return iMin;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628835614")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1628835614", new Object[]{this})).intValue();
        }
        if (this.b == null) {
            return -1;
        }
        if (this.f.equals("sticky_type_replace")) {
            return l();
        }
        if (this.b.k() == 0) {
            return l();
        }
        for (int i = 0; i <= getChildCount(); i++) {
            int position = getPosition(getChildAt(i));
            if (this.b.i(position, getChildAt(i))) {
                return position;
            }
        }
        return -1;
    }

    public final Map<Integer, View> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791225679")) {
            return (Map) iSurgeon.surgeon$dispatch("1791225679", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (this.c.contains(Integer.valueOf(position))) {
                linkedHashMap.put(Integer.valueOf(position), childAt);
            }
        }
        return linkedHashMap;
    }

    public final void onAttachedToWindow(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103956993")) {
            iSurgeon.surgeon$dispatch("-103956993", new Object[]{this, recyclerView});
            return;
        }
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            stickyHeaderHandler.x(getOrientation());
        }
        super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.onAttachedToWindow(recyclerView);
    }

    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660619154")) {
            iSurgeon.surgeon$dispatch("1660619154", new Object[]{this, recyclerView, recycler});
            return;
        }
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            stickyHeaderHandler.j();
        }
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068306358")) {
            iSurgeon.surgeon$dispatch("1068306358", new Object[]{this, recycler, state});
            return;
        }
        try {
            if (this.g != -1 && !state.isPreLayout()) {
                if (this.j == null) {
                    this.j = new d();
                }
                this.j.a(this, this.g, this.h);
            }
            super.onLayoutChildren(recycler, state);
            if (!state.isPreLayout()) {
                this.g = -1;
                this.h = 0;
                dt.b bVar = this.e;
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2068349814")) {
                iSurgeon2.surgeon$dispatch("2068349814", new Object[]{this, th, recycler, state});
            } else {
                th.printStackTrace();
                HashMap map = new HashMap();
                map.put("errorEvent", "onLayoutChildren");
                map.put("errorMessage", th.getMessage());
                map.put("errorStack", th.getLocalizedMessage());
                if (th instanceof IllegalStateException) {
                    map.put("errorTip", "MeasureError");
                    if (wt.d.a.j() && (i = this.i) < 3) {
                        this.i = i + 1;
                        try {
                            super.onLayoutChildren(recycler, state);
                            map.put("retry", "Retry SUCCESS");
                        } catch (Throwable unused) {
                            map.put("retry", "Retry ERROR");
                        }
                    }
                }
                i.u("anc_error", map);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "31816619")) {
            iSurgeon3.surgeon$dispatch("31816619", new Object[]{this});
        } else if (this.a != null) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            SparseArray<dt.a> sparseArray = this.d;
            sparseArray.clear();
            int itemCount = this.a.getItemCount();
            if (itemCount == 0) {
                StickyHeaderHandler stickyHeaderHandler = this.b;
                if (stickyHeaderHandler != null) {
                    stickyHeaderHandler.u(arrayList);
                }
            } else {
                for (int i2 = 0; i2 < itemCount; i2++) {
                    if (this.a.a(i2)) {
                        int iN = this.a.n();
                        dt.a aVarK = this.a.k(i2);
                        if (aVarK != null) {
                            int i3 = iN + i2;
                            arrayList.add(Integer.valueOf(i3));
                            sparseArray.put(i3, aVarK);
                        }
                    }
                }
                StickyHeaderHandler stickyHeaderHandler2 = this.b;
                if (stickyHeaderHandler2 != null) {
                    stickyHeaderHandler2.u(arrayList);
                    this.b.v(sparseArray);
                }
            }
        }
        StickyHeaderHandler stickyHeaderHandler3 = this.b;
        if (stickyHeaderHandler3 != null) {
            stickyHeaderHandler3.s(m(), n(), k() == 0);
        }
    }

    public final void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109206353")) {
            iSurgeon.surgeon$dispatch("-109206353", new Object[]{this, recycler});
            return;
        }
        super/*androidx.recyclerview.widget.RecyclerView.LayoutManager*/.removeAndRecycleAllViews(recycler);
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            stickyHeaderHandler.t(getOrientation());
        }
    }

    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        StickyHeaderHandler stickyHeaderHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487507883")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1487507883", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        if (Math.abs(iScrollHorizontallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(l(), n(), k() == 0);
        }
        return iScrollHorizontallyBy;
    }

    public final void scrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313358802")) {
            iSurgeon.surgeon$dispatch("-1313358802", new Object[]{this, Integer.valueOf(i)});
        } else {
            super.scrollToPositionWithOffset(i, 0);
        }
    }

    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollVerticallyBy;
        StickyHeaderHandler stickyHeaderHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136225091")) {
            return ((Integer) iSurgeon.surgeon$dispatch("136225091", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        try {
            iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        } catch (Throwable th) {
            HashMap mapB = k.b("errorEvent", "scrollVerticallyBy");
            mapB.put("errorMessage", th.getMessage());
            mapB.put("errorStack", th.getLocalizedMessage());
            i.u("anc_error", mapB);
            iScrollVerticallyBy = 0;
        }
        if (Math.abs(iScrollVerticallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(m(), n(), k() == 0);
        }
        return iScrollVerticallyBy;
    }

    public StickyStaggeredLayoutManager(String str) {
        super(2, 1);
        this.c = new ArrayList();
        this.d = new SparseArray<>();
        this.g = -1;
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.f = str;
    }
}
