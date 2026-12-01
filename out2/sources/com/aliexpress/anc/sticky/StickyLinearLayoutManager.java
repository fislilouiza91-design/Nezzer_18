package com.aliexpress.anc.sticky;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import vt.c;
import wt.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class StickyLinearLayoutManager extends LinearLayoutManager implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a a;

    @Nullable
    public StickyHeaderHandler b;
    public final ArrayList c;
    public final SparseArray<dt.a> d;
    public final String e;
    public dt.b f;
    public int g;
    public int h;
    public int i;
    public c j;

    public StickyLinearLayoutManager(Context context, String str) {
        super(context, 1, false);
        this.c = new ArrayList();
        this.d = new SparseArray<>();
        this.g = -1;
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.e = str;
    }

    @Override // vt.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1802747906") ? ((Integer) iSurgeon.surgeon$dispatch("1802747906", new Object[]{this})).intValue() : findLastVisibleItemPosition();
    }

    @Override // vt.b
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47148634")) {
            iSurgeon.surgeon$dispatch("-47148634", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.g = i;
            this.h = i2;
        }
    }

    @Override // vt.b
    public final int c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045564264")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2045564264", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (i == 0) {
            return findFirstVisibleItemPosition();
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
        return InstrumentAPI.support(iSurgeon, "-683249078") ? ((Integer) iSurgeon.surgeon$dispatch("-683249078", new Object[]{this})).intValue() : findFirstVisibleItemPosition();
    }

    @Override // vt.b
    public final void e(@NonNull dt.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616561789")) {
            iSurgeon.surgeon$dispatch("1616561789", new Object[]{this, bVar});
        } else {
            this.f = bVar;
        }
    }

    @Override // vt.b
    public final void f(c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971498149")) {
            iSurgeon.surgeon$dispatch("1971498149", new Object[]{this, c0Var});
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
        if (InstrumentAPI.support(iSurgeon, "-1676821768")) {
            iSurgeon.surgeon$dispatch("-1676821768", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            scrollToPositionWithOffset(i, i2);
        }
    }

    @Override // vt.b
    @NonNull
    public final RecyclerView.LayoutManager get() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "922433391") ? (RecyclerView.LayoutManager) iSurgeon.surgeon$dispatch("922433391", new Object[]{this}) : this;
    }

    @Override // vt.b
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489955076")) {
            iSurgeon.surgeon$dispatch("1489955076", new Object[]{this});
        } else {
            this.f = null;
        }
    }

    @Override // vt.b
    @Nullable
    public final RecyclerView.ViewHolder i(@NonNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434719638")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-434719638", new Object[]{this, iAncItemModel});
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
        if (InstrumentAPI.support(iSurgeon, "-741460652")) {
            iSurgeon.surgeon$dispatch("-741460652", new Object[]{this, aVar, stickyHeaderHandler});
            return;
        }
        this.b = stickyHeaderHandler;
        this.a = aVar;
        stickyHeaderHandler.w(aVar);
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591808165")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1591808165", new Object[]{this})).intValue();
        }
        if (this.b == null) {
            return -1;
        }
        if (this.e.equals("sticky_type_replace")) {
            return findFirstVisibleItemPosition();
        }
        if (this.b.k() == 0) {
            return findFirstVisibleItemPosition();
        }
        for (int i = 0; i <= getChildCount(); i++) {
            int position = getPosition(getChildAt(i));
            if (this.b.i(position, getChildAt(i))) {
                return position;
            }
        }
        return -1;
    }

    public final Map<Integer, View> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543105256")) {
            return (Map) iSurgeon.surgeon$dispatch("543105256", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1000136152")) {
            iSurgeon.surgeon$dispatch("1000136152", new Object[]{this, recyclerView});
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
        if (InstrumentAPI.support(iSurgeon, "307834027")) {
            iSurgeon.surgeon$dispatch("307834027", new Object[]{this, recyclerView, recycler});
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
        if (InstrumentAPI.support(iSurgeon, "-1878077297")) {
            iSurgeon.surgeon$dispatch("-1878077297", new Object[]{this, recycler, state});
            return;
        }
        try {
            if (this.g != -1 && !state.isPreLayout()) {
                if (this.j == null) {
                    this.j = new c();
                }
                this.j.a(this, this.g, this.h);
            }
            super.onLayoutChildren(recycler, state);
            if (!state.isPreLayout()) {
                this.g = -1;
                this.h = 0;
                dt.b bVar = this.f;
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "373350013")) {
                iSurgeon2.surgeon$dispatch("373350013", new Object[]{this, th, recycler, state});
            } else {
                th.printStackTrace();
                HashMap map = new HashMap();
                map.put("errorEvent", "onLayoutChildren");
                map.put("errorMessage", th.getMessage());
                map.put("errorStack", th.getLocalizedMessage());
                if (th instanceof IllegalStateException) {
                    map.put("errorTip", "MeasureError");
                    if (d.a.j() && (i = this.i) < 3) {
                        this.i = i + 1;
                        try {
                            super.onLayoutChildren(recycler, state);
                            map.put("retry", "OnLayoutChildren Retry SUCCESS");
                        } catch (Throwable unused) {
                            map.put("retry", "OnLayoutChildren Retry ERROR");
                        }
                    }
                }
                i.u("anc_error", map);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1564037042")) {
            iSurgeon3.surgeon$dispatch("1564037042", new Object[]{this});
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
            stickyHeaderHandler3.s(k(), l(), findFirstCompletelyVisibleItemPosition() == 0);
        }
    }

    public final void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565069898")) {
            iSurgeon.surgeon$dispatch("-565069898", new Object[]{this, recycler});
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
        if (InstrumentAPI.support(iSurgeon, "-2141696740")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2141696740", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        if (Math.abs(iScrollHorizontallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(k(), l(), findFirstCompletelyVisibleItemPosition() == 0);
        }
        return iScrollHorizontallyBy;
    }

    public final void scrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710983047")) {
            iSurgeon.surgeon$dispatch("710983047", new Object[]{this, Integer.valueOf(i)});
        } else {
            super.scrollToPositionWithOffset(i, 0);
        }
    }

    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        StickyHeaderHandler stickyHeaderHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "667387338")) {
            return ((Integer) iSurgeon.surgeon$dispatch("667387338", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        if (Math.abs(iScrollVerticallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(k(), l(), findFirstCompletelyVisibleItemPosition() == 0);
        }
        return iScrollVerticallyBy;
    }
}
