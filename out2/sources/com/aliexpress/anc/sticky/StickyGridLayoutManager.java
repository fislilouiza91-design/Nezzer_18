package com.aliexpress.anc.sticky;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class StickyGridLayoutManager extends GridLayoutManager implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a a;

    @Nullable
    public StickyHeaderHandler b;
    public final ArrayList c;
    public final SparseArray<dt.a> d;
    public dt.b e;
    public int f;
    public int g;
    public c h;

    public StickyGridLayoutManager(Context context, @NonNull ct.b bVar) {
        super(context, 2, 1, false);
        this.c = new ArrayList();
        this.d = new SparseArray<>();
        this.f = -1;
        this.g = 0;
        this.h = null;
        this.a = bVar;
    }

    @Override // vt.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355115293")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1355115293", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // vt.b
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606549659")) {
            iSurgeon.surgeon$dispatch("-1606549659", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.f = i;
            this.g = i2;
        }
    }

    @Override // vt.b
    public final int c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935980025")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1935980025", new Object[]{this, Integer.valueOf(i)})).intValue();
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
        if (InstrumentAPI.support(iSurgeon, "207239561")) {
            return ((Integer) iSurgeon.surgeon$dispatch("207239561", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // vt.b
    public final void e(@NonNull dt.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369738556")) {
            iSurgeon.surgeon$dispatch("1369738556", new Object[]{this, bVar});
        } else {
            this.e = bVar;
        }
    }

    @Override // vt.b
    public final void f(c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351800028")) {
            iSurgeon.surgeon$dispatch("-351800028", new Object[]{this, c0Var});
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
        if (InstrumentAPI.support(iSurgeon, "-786333129")) {
            iSurgeon.surgeon$dispatch("-786333129", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    @Override // vt.b
    @NonNull
    public final RecyclerView.LayoutManager get() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-364606674") ? (RecyclerView.LayoutManager) iSurgeon.surgeon$dispatch("-364606674", new Object[]{this}) : this;
    }

    @Override // vt.b
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468059941")) {
            iSurgeon.surgeon$dispatch("1468059941", new Object[]{this});
        } else {
            this.e = null;
        }
    }

    @Override // vt.b
    @Nullable
    public final RecyclerView.ViewHolder i(@NonNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828799989")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1828799989", new Object[]{this, iAncItemModel});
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
        if (InstrumentAPI.support(iSurgeon, "-1246793965")) {
            iSurgeon.surgeon$dispatch("-1246793965", new Object[]{this, aVar, stickyHeaderHandler});
            return;
        }
        this.b = stickyHeaderHandler;
        this.a = aVar;
        stickyHeaderHandler.w(aVar);
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680867398")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1680867398", new Object[]{this})).intValue();
        }
        if (this.b.k() == 0) {
            return findFirstVisibleItemPosition();
        }
        for (int i = 0; i <= getChildCount(); i++) {
            if (getChildAt(i).getBottom() > this.b.k()) {
                return getPosition(getChildAt(i));
            }
        }
        return -1;
    }

    public final Map<Integer, View> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100167463")) {
            return (Map) iSurgeon.surgeon$dispatch("1100167463", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1105214935")) {
            iSurgeon.surgeon$dispatch("1105214935", new Object[]{this, recyclerView});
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
        if (InstrumentAPI.support(iSurgeon, "1593849706")) {
            iSurgeon.surgeon$dispatch("1593849706", new Object[]{this, recyclerView, recycler});
            return;
        }
        StickyHeaderHandler stickyHeaderHandler = this.b;
        if (stickyHeaderHandler != null) {
            stickyHeaderHandler.j();
        }
        super/*androidx.recyclerview.widget.LinearLayoutManager*/.onDetachedFromWindow(recyclerView, recycler);
    }

    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327376270")) {
            iSurgeon.surgeon$dispatch("1327376270", new Object[]{this, recycler, state});
            return;
        }
        try {
            if (this.f != -1 && !state.isPreLayout()) {
                if (this.h == null) {
                    this.h = new c();
                }
                this.h.a(this, this.f, this.g);
            }
            super.onLayoutChildren(recycler, state);
            if (!state.isPreLayout()) {
                this.f = -1;
                this.g = 0;
                dt.b bVar = this.e;
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (IllegalArgumentException e) {
            e = e;
            e.printStackTrace();
            HashMap map = new HashMap();
            map.put("errorMessage", e.getMessage());
            map.put("errorStack", e.getLocalizedMessage());
            i.u("anc_error", map);
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
            e.printStackTrace();
            HashMap map2 = new HashMap();
            map2.put("errorMessage", e.getMessage());
            map2.put("errorStack", e.getLocalizedMessage());
            i.u("anc_error", map2);
        } catch (NullPointerException e3) {
            e = e3;
            e.printStackTrace();
            HashMap map3 = new HashMap();
            map3.put("errorMessage", e.getMessage());
            map3.put("errorStack", e.getLocalizedMessage());
            i.u("anc_error", map3);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1623320787")) {
            iSurgeon2.surgeon$dispatch("1623320787", new Object[]{this});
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
                for (int i = 0; i < itemCount; i++) {
                    if (this.a.a(i)) {
                        int iN = this.a.n();
                        dt.a aVarK = this.a.k(i);
                        if (aVarK != null) {
                            int i2 = iN + i;
                            arrayList.add(Integer.valueOf(i2));
                            sparseArray.put(i2, aVarK);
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
        if (InstrumentAPI.support(iSurgeon, "-78612009")) {
            iSurgeon.surgeon$dispatch("-78612009", new Object[]{this, recycler});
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
        if (InstrumentAPI.support(iSurgeon, "1184005501")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1184005501", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        if (Math.abs(iScrollHorizontallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(k(), l(), findFirstCompletelyVisibleItemPosition() == 0);
        }
        return iScrollHorizontallyBy;
    }

    public final void scrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246325254")) {
            iSurgeon.surgeon$dispatch("246325254", new Object[]{this, Integer.valueOf(i)});
        } else {
            super/*androidx.recyclerview.widget.LinearLayoutManager*/.scrollToPositionWithOffset(i, 0);
        }
    }

    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        StickyHeaderHandler stickyHeaderHandler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31742571")) {
            return ((Integer) iSurgeon.surgeon$dispatch("31742571", new Object[]{this, Integer.valueOf(i), recycler, state})).intValue();
        }
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        if (Math.abs(iScrollVerticallyBy) > 0 && (stickyHeaderHandler = this.b) != null) {
            stickyHeaderHandler.A(k(), l(), findFirstCompletelyVisibleItemPosition() == 0);
        }
        return iScrollVerticallyBy;
    }
}
