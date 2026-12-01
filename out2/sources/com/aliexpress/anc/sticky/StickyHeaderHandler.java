package com.aliexpress.anc.sticky;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.BaseRecyclerView;
import com.aliexpress.anc.sticky.StickyHeaderHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.bottombar.s0;
import com.aliexpress.android.moduleaisku.util.g0;
import com.aliexpress.module.home.kr.anc.tab.c0;
import dt.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vt.e;
import vt.f;
import vt.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StickyHeaderHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseRecyclerView a;

    @NotNull
    public String b;

    @NotNull
    public final g c;

    @Nullable
    public vt.a d;

    @Nullable
    public c0 e;

    @Nullable
    public RecyclerView.ViewHolder f;

    @Nullable
    public View g;
    public final boolean h;

    @Nullable
    public List<Integer> i;

    @Nullable
    public SparseArray<dt.a> j;
    public int k;
    public boolean l;
    public int m;

    @NotNull
    public final String n;

    @NotNull
    public final StickyHeaderManger o;

    @NotNull
    public final e p;

    @NotNull
    public final ArrayList q;

    @NotNull
    public final f r;

    public final class StickyHeaderManger {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final kotlin.e a;

        @NotNull
        public final LinkedHashMap b;
        public final /* synthetic */ StickyHeaderHandler c;

        public StickyHeaderManger(StickyHeaderHandler stickyHeaderHandler) {
            i.f(stickyHeaderHandler, "this$0");
            this.c = stickyHeaderHandler;
            this.a = kotlin.f.b(new kv1.a<j<a>>() { // from class: com.aliexpress.anc.sticky.StickyHeaderHandler$StickyHeaderManger$headerQueue$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final j<StickyHeaderHandler.a> invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "215561378") ? (j) iSurgeon.surgeon$dispatch("215561378", new Object[]{this}) : new j<>();
                }
            });
            this.b = new LinkedHashMap();
        }

        @Nullable
        public final RecyclerView.ViewHolder a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "400028363")) {
                return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("400028363", new Object[]{this, Integer.valueOf(i)});
            }
            StickyHeaderHandler stickyHeaderHandler = this.c;
            RecyclerView.ViewHolder viewHolderB = stickyHeaderHandler.c.b(i);
            if (viewHolderB != null) {
                SparseArray<dt.a> sparseArray = stickyHeaderHandler.j;
                dt.a aVar = sparseArray == null ? null : sparseArray.get(i);
                if (aVar != null) {
                    stickyHeaderHandler.f = viewHolderB;
                    StickyHeaderHandler.d(stickyHeaderHandler, viewHolderB, i);
                    RecyclerView.ViewHolder viewHolder = stickyHeaderHandler.f;
                    i.c(viewHolder);
                    stickyHeaderHandler.g = viewHolder.itemView;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-186230780")) {
                        iSurgeon2.surgeon$dispatch("-186230780", new Object[]{this, Integer.valueOf(i), viewHolderB});
                    } else {
                        c0 c0Var = stickyHeaderHandler.e;
                        if (c0Var != null) {
                            c0Var.a(stickyHeaderHandler.g, i, viewHolderB);
                        }
                        vt.a aVarM = stickyHeaderHandler.m();
                        if (aVarM != null) {
                            aVarM.i(viewHolderB);
                        }
                        viewHolderB.getItemViewType();
                    }
                    View view = stickyHeaderHandler.g;
                    i.c(view);
                    Context context = view.getContext();
                    i.e(context, "currentHeader!!.context");
                    StickyHeaderHandler.e(stickyHeaderHandler, context);
                    stickyHeaderHandler.p().addView(stickyHeaderHandler.g);
                    f().addLast(new a(i, viewHolderB, aVar));
                    this.b.put(aVar, viewHolderB);
                    if (stickyHeaderHandler.h) {
                        View view2 = stickyHeaderHandler.g;
                        i.c(view2);
                        StickyHeaderHandler.f(stickyHeaderHandler, view2);
                    }
                    stickyHeaderHandler.l = false;
                    return viewHolderB;
                }
            }
            return null;
        }

        public final void b(RecyclerView.ViewHolder viewHolder, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "715170770")) {
                iSurgeon.surgeon$dispatch("715170770", new Object[]{this, Integer.valueOf(i), viewHolder});
                return;
            }
            if (viewHolder == null) {
                return;
            }
            StickyHeaderHandler stickyHeaderHandler = this.c;
            c0 c0Var = stickyHeaderHandler.e;
            if (c0Var != null) {
                c0Var.b(stickyHeaderHandler.g, i, viewHolder);
            }
            vt.a aVarM = stickyHeaderHandler.m();
            if (aVarM != null) {
                aVarM.b(viewHolder);
            }
            stickyHeaderHandler.c.c(viewHolder, i);
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1254664854")) {
                iSurgeon.surgeon$dispatch("-1254664854", new Object[]{this});
            } else {
                while (f().e() != null) {
                    d(this.c.m);
                }
            }
        }

        public final void d(int i) {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1016030685")) {
                iSurgeon.surgeon$dispatch("1016030685", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            StickyHeaderHandler stickyHeaderHandler = this.c;
            if (stickyHeaderHandler.g != null) {
                b(stickyHeaderHandler.f, stickyHeaderHandler.m);
                stickyHeaderHandler.p().removeView(stickyHeaderHandler.g);
                stickyHeaderHandler.j();
                a aVar = (a) f().e();
                if (aVar == null) {
                    lVar = null;
                } else {
                    stickyHeaderHandler.f = aVar.a();
                    RecyclerView.ViewHolder viewHolderA = aVar.a();
                    stickyHeaderHandler.g = viewHolderA == null ? null : viewHolderA.itemView;
                    stickyHeaderHandler.m = aVar.c();
                    lVar = l.a;
                }
                if (lVar == null) {
                    stickyHeaderHandler.g = null;
                    stickyHeaderHandler.f = null;
                    stickyHeaderHandler.m = -1;
                }
            }
        }

        public final void e(@NotNull List<Integer> list) {
            char c;
            int i;
            List list2;
            ArrayList arrayList;
            RecyclerView.ViewHolder viewHolderA;
            int i2;
            dt.a aVar;
            Object next;
            char c2 = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "925497947")) {
                iSurgeon.surgeon$dispatch("925497947", new Object[]{this, list});
                return;
            }
            StickyHeaderHandler stickyHeaderHandler = this.c;
            if (stickyHeaderHandler.r()) {
                int iIntValue = list.get(0).intValue();
                SparseArray<dt.a> sparseArray = stickyHeaderHandler.j;
                dt.a aVar2 = sparseArray == null ? null : sparseArray.get(iIntValue);
                if (aVar2 == null || f().isEmpty()) {
                    return;
                }
                j<a> jVarF = f();
                if (jVarF.isEmpty()) {
                    throw new NoSuchElementException("ArrayDeque is empty.");
                }
                a aVar3 = (a) jVarF.b[jVarF.a];
                if (!aVar3.b().sameItem(aVar2)) {
                    c();
                    a(iIntValue);
                    return;
                }
                if (!aVar3.b().sameContent(aVar2)) {
                    RecyclerView.ViewHolder viewHolder = stickyHeaderHandler.f;
                    i.c(viewHolder);
                    StickyHeaderHandler.d(stickyHeaderHandler, viewHolder, iIntValue);
                }
                f().remove(0);
                f().addFirst(new a(iIntValue, aVar3.a(), aVar2));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = list.size() - 1;
            LinkedHashMap linkedHashMap = this.b;
            if (size >= 0) {
                while (true) {
                    int i3 = size - 1;
                    int iIntValue2 = list.get(size).intValue();
                    SparseArray<dt.a> sparseArray2 = stickyHeaderHandler.j;
                    if (sparseArray2 == null || (aVar = sparseArray2.get(iIntValue2)) == null) {
                        c = 3;
                    } else {
                        Iterator it = f().iterator();
                        do {
                            if (!it.hasNext()) {
                                c = 3;
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                c = 3;
                            }
                        } while (!((a) next).b().sameItem(aVar));
                        a aVar4 = (a) next;
                        RecyclerView.ViewHolder viewHolderA2 = aVar4 == null ? null : aVar4.a();
                        if (viewHolderA2 == null) {
                            viewHolderA2 = (RecyclerView.ViewHolder) linkedHashMap.get(aVar);
                        }
                        arrayList2.add(new a(iIntValue2, viewHolderA2, aVar));
                    }
                    if (i3 < 0) {
                        break;
                    } else {
                        size = i3;
                    }
                }
            } else {
                c = 3;
            }
            List listF = f();
            ViewGroup viewGroupP = stickyHeaderHandler.p();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1013499400")) {
                Object[] objArr = new Object[4];
                objArr[0] = this;
                objArr[1] = arrayList2;
                objArr[2] = listF;
                objArr[c] = viewGroupP;
                return;
            }
            int size2 = arrayList2.size();
            int size3 = listF.size();
            ArrayList arrayList3 = size2 > 0 ? new ArrayList() : null;
            int iMax = Math.max(size2, size3);
            if (iMax > 0) {
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    a aVar5 = (a) y.J(i5, arrayList2);
                    a aVar6 = (a) y.J(i5, listF);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-611881076")) {
                        Integer numValueOf = Integer.valueOf(i4);
                        Object[] objArr2 = new Object[5];
                        objArr2[0] = this;
                        objArr2[c2] = aVar5;
                        objArr2[2] = aVar6;
                        objArr2[c] = viewGroupP;
                        objArr2[4] = numValueOf;
                        viewHolderA = (RecyclerView.ViewHolder) iSurgeon3.surgeon$dispatch("-611881076", objArr2);
                        i = i4;
                        list2 = listF;
                        arrayList = arrayList2;
                    } else {
                        dt.a aVarB = aVar5 == null ? null : aVar5.b();
                        dt.a aVarB2 = aVar6 == null ? null : aVar6.b();
                        if (aVarB == null) {
                            if (aVarB2 == null || ((RecyclerView.ViewHolder) linkedHashMap.get(aVarB2)) == null) {
                                i = i4;
                            } else {
                                linkedHashMap.remove(aVarB2);
                                i = i4;
                                viewGroupP.removeViewAt(i);
                                f().remove(aVar6);
                                b(aVar6.a(), aVar6.c());
                            }
                            list2 = listF;
                            arrayList = arrayList2;
                        } else {
                            i = i4;
                            if (linkedHashMap == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                            }
                            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) p.c(linkedHashMap).remove(aVarB2);
                            if (viewHolder2 == null) {
                                list2 = listF;
                                arrayList = arrayList2;
                            } else {
                                list2 = listF;
                                if (aVarB2 == null) {
                                    arrayList = arrayList2;
                                } else {
                                    arrayList = arrayList2;
                                    if (aVarB2.sameItem(aVarB)) {
                                        if (!aVarB2.sameContent(aVarB)) {
                                            RecyclerView.ViewHolder viewHolderA3 = aVar5.a();
                                            i.c(viewHolderA3);
                                            StickyHeaderHandler.d(stickyHeaderHandler, viewHolderA3, aVar5.c());
                                        }
                                        linkedHashMap.put(aVarB, viewHolder2);
                                        viewHolderA = viewHolder2;
                                    }
                                }
                                viewGroupP.removeViewAt(i);
                                j<a> jVarF2 = f();
                                if (jVarF2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
                                }
                                p.a(jVarF2).remove(aVar6);
                                i.c(aVar6);
                                b(viewHolder2, aVar6.c());
                            }
                            viewHolderA = a(aVar5.c());
                            if (viewHolderA != null) {
                                linkedHashMap.put(aVarB, viewHolderA);
                            }
                        }
                        viewHolderA = null;
                    }
                    if (viewHolderA == null) {
                        i2 = i;
                        viewHolderA = null;
                    } else {
                        i2 = i + 1;
                    }
                    if (i5 < size2 && arrayList3 != null) {
                        arrayList3.add(viewHolderA);
                    }
                    if (i6 >= iMax) {
                        break;
                    }
                    int i7 = i2;
                    listF = list2;
                    i4 = i7;
                    i5 = i6;
                    arrayList2 = arrayList;
                    c2 = 1;
                }
            }
            a aVar7 = (a) f().e();
            stickyHeaderHandler.m = aVar7 == null ? -1 : aVar7.c();
            a aVar8 = (a) f().e();
            RecyclerView.ViewHolder viewHolderA4 = aVar8 == null ? null : aVar8.a();
            stickyHeaderHandler.f = viewHolderA4;
            stickyHeaderHandler.g = viewHolderA4 == null ? null : viewHolderA4.itemView;
        }

        public final j<a> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1427749306") ? (j) iSurgeon.surgeon$dispatch("1427749306", new Object[]{this}) : (j) this.a.getValue();
        }

        @Nullable
        public final RecyclerView.ViewHolder g(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1831895101")) {
                return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1831895101", new Object[]{this, iAncItemModel});
            }
            i.f(iAncItemModel, "model");
            for (a aVar : f()) {
                if (aVar.b().sameItem(iAncItemModel)) {
                    return aVar.a();
                }
            }
            return null;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @Nullable
        public final RecyclerView.ViewHolder b;

        @NotNull
        public final dt.a c;

        public a(int i, RecyclerView.ViewHolder viewHolder, dt.a aVar) {
            this.a = i;
            this.b = viewHolder;
            this.c = aVar;
        }

        @Nullable
        public final RecyclerView.ViewHolder a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2143243430") ? (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-2143243430", new Object[]{this}) : this.b;
        }

        @NotNull
        public final dt.a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1349227903") ? (dt.a) iSurgeon.surgeon$dispatch("1349227903", new Object[]{this}) : this.c;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1724302410") ? ((Integer) iSurgeon.surgeon$dispatch("-1724302410", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1799181431")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1799181431", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a == aVar.a && i.a(this.b, aVar.b) && this.c.equals(aVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "968937792")) {
                return ((Integer) iSurgeon.surgeon$dispatch("968937792", new Object[]{this})).intValue();
            }
            int i = this.a * 31;
            RecyclerView.ViewHolder viewHolder = this.b;
            return ((this.c.hashCode() + ((i + (viewHolder != null ? viewHolder.hashCode() : 0)) * 31)) * 31) - 1;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1171626692")) {
                return (String) iSurgeon.surgeon$dispatch("1171626692", new Object[]{this});
            }
            return "StickyWrapper(position=" + this.a + ", holder=" + this.b + ", model=" + this.c + ", viewTypeId=-1)";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [vt.e] */
    public StickyHeaderHandler(@NotNull BaseRecyclerView baseRecyclerView, @NotNull String str, @NotNull g gVar) {
        boolean zBooleanValue = false;
        i.f(str, "stickyType");
        this.a = baseRecyclerView;
        this.b = str;
        this.c = gVar;
        this.d = null;
        this.m = -1;
        this.o = new StickyHeaderManger(this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732572503")) {
            zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("732572503", new Object[]{this})).booleanValue();
        } else if (baseRecyclerView.getPaddingLeft() > 0 || baseRecyclerView.getPaddingRight() > 0 || baseRecyclerView.getPaddingTop() > 0) {
            zBooleanValue = true;
        }
        this.h = zBooleanValue;
        this.n = i.l(Integer.valueOf(hashCode()), "TopStickyContainer_");
        this.p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: vt.e
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                StickyHeaderHandler.b(this.a);
            }
        };
        this.q = new ArrayList();
        this.r = new f(this);
    }

    public static void a(StickyHeaderHandler stickyHeaderHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140197722")) {
            iSurgeon.surgeon$dispatch("-2140197722", new Object[]{stickyHeaderHandler});
        } else {
            i.f(stickyHeaderHandler, "this$0");
            stickyHeaderHandler.g();
        }
    }

    public static void b(StickyHeaderHandler stickyHeaderHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009392266")) {
            iSurgeon.surgeon$dispatch("-1009392266", new Object[]{stickyHeaderHandler});
            return;
        }
        i.f(stickyHeaderHandler, "this$0");
        int visibility = stickyHeaderHandler.a.getVisibility();
        View view = stickyHeaderHandler.g;
        if (view == null) {
            return;
        }
        view.setVisibility(visibility);
    }

    public static void c(StickyHeaderHandler stickyHeaderHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005756206")) {
            iSurgeon.surgeon$dispatch("-2005756206", new Object[]{stickyHeaderHandler});
        } else {
            i.f(stickyHeaderHandler, "this$0");
            stickyHeaderHandler.g();
        }
    }

    public static final void d(StickyHeaderHandler stickyHeaderHandler, RecyclerView.ViewHolder viewHolder, int i) {
        stickyHeaderHandler.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929760329")) {
            iSurgeon.surgeon$dispatch("-1929760329", new Object[]{stickyHeaderHandler, viewHolder, Integer.valueOf(i)});
            return;
        }
        RecyclerView.Adapter adapter = stickyHeaderHandler.a.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.onBindViewHolder(viewHolder, i, r.i(new String[]{"sticky"}));
    }

    public static final void e(StickyHeaderHandler stickyHeaderHandler, Context context) {
        stickyHeaderHandler.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954042642")) {
            iSurgeon.surgeon$dispatch("-1954042642", new Object[]{stickyHeaderHandler, context});
        }
    }

    public static final void f(StickyHeaderHandler stickyHeaderHandler, View view) {
        stickyHeaderHandler.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330681443")) {
            iSurgeon.surgeon$dispatch("-1330681443", new Object[]{stickyHeaderHandler, view});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "297969001")) {
            iSurgeon2.surgeon$dispatch("297969001", new Object[]{stickyHeaderHandler, marginLayoutParams});
            return;
        }
        int i = stickyHeaderHandler.k;
        RecyclerView recyclerView = stickyHeaderHandler.a;
        marginLayoutParams.setMargins(i == 1 ? recyclerView.getPaddingLeft() : 0, stickyHeaderHandler.k == 1 ? 0 : recyclerView.getPaddingTop(), stickyHeaderHandler.k == 1 ? recyclerView.getPaddingRight() : 0, 0);
    }

    public final void A(int i, @NotNull Map<Integer, ? extends View> map, boolean z) {
        int i2 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825905391")) {
            iSurgeon.surgeon$dispatch("-825905391", new Object[]{this, Integer.valueOf(i), map, Boolean.valueOf(z)});
            return;
        }
        i.f(map, "visibleHeaders");
        List<Integer> listL = l(i, map.get(Integer.valueOf(i)));
        int iIntValue = (z || listL.isEmpty()) ? -1 : listL.get(0).intValue();
        View view = map.get(Integer.valueOf(iIntValue));
        int i3 = this.m;
        boolean z2 = this.h;
        StickyHeaderManger stickyHeaderManger = this.o;
        if (iIntValue != i3) {
            if (iIntValue == -1 || (z2 && q(view))) {
                this.l = true;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "193967969")) {
                    iSurgeon2.surgeon$dispatch("193967969", new Object[]{this});
                } else if (this.l) {
                    stickyHeaderManger.c();
                }
                this.m = -1;
            } else if (this.m != -1 || listL.size() <= 1) {
                int i4 = this.m;
                if (iIntValue > i4) {
                    if (r()) {
                        stickyHeaderManger.d(this.m);
                    }
                    if (stickyHeaderManger.a(iIntValue - n()) == null) {
                        return;
                    }
                } else {
                    stickyHeaderManger.d(i4);
                    if (r() && stickyHeaderManger.a(iIntValue - n()) == null) {
                        return;
                    }
                }
                this.m = iIntValue;
            } else {
                int size = listL.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        this.m = listL.get(size).intValue();
                        if (stickyHeaderManger.a(listL.get(size).intValue() - n()) == null) {
                            return;
                        }
                        if (i5 < 0) {
                            break;
                        } else {
                            size = i5;
                        }
                    }
                }
            }
        } else if (z2 && q(view)) {
            stickyHeaderManger.d(this.m);
        }
        if (r()) {
            h(map);
        }
        this.a.post(new g0(this, i2));
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078365337")) {
            iSurgeon.surgeon$dispatch("2078365337", new Object[]{this});
        }
    }

    public final void h(Map<Integer, ? extends View> map) {
        boolean z;
        boolean zBooleanValue;
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795006836")) {
            iSurgeon.surgeon$dispatch("-1795006836", new Object[]{this, map});
            return;
        }
        View view = this.g;
        if (view == null) {
            return;
        }
        if (view.getHeight() == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1167970040")) {
                iSurgeon2.surgeon$dispatch("1167970040", new Object[]{this, map});
                return;
            }
            View view2 = this.g;
            if (view2 == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            f fVar = this.r;
            viewTreeObserver.removeOnGlobalLayoutListener(fVar);
            fVar.a(map);
            view2.getViewTreeObserver().addOnGlobalLayoutListener(fVar);
            return;
        }
        Iterator<Map.Entry<Integer, ? extends View>> it = map.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<Integer, ? extends View> next = it.next();
                if (next.getKey().intValue() > this.m) {
                    View value = next.getValue();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1530610732")) {
                        fFloatValue = ((Float) iSurgeon3.surgeon$dispatch("-1530610732", new Object[]{this, value})).floatValue();
                    } else {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1690077115")) {
                            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1690077115", new Object[]{this, value})).booleanValue();
                        } else {
                            zBooleanValue = this.k != 1 ? value.getX() < ((float) p().getWidth()) : value.getY() < ((float) p().getHeight());
                        }
                        if (!zBooleanValue) {
                            fFloatValue = -1.0f;
                        } else if (this.k == 1) {
                            fFloatValue = -(p().getHeight() - value.getY());
                            p().setTranslationY(fFloatValue);
                        } else {
                            fFloatValue = -(p().getWidth() - value.getX());
                            p().setTranslationX(fFloatValue);
                        }
                    }
                    if (fFloatValue != -1.0f) {
                        z = false;
                        break;
                    }
                    break;
                }
            }
            z = true;
            break;
        }
        if (z) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "2054213004")) {
                iSurgeon5.surgeon$dispatch("2054213004", new Object[]{this});
            } else {
                ViewGroup viewGroupP = p();
                if (this.k == 1) {
                    viewGroupP.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                } else {
                    viewGroupP.setTranslationX(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                }
            }
        }
        view.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068 A[RETURN] */
    public final boolean i(int i, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885337048")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-885337048", new Object[]{this, Integer.valueOf(i), view})).booleanValue();
        }
        i.f(view, "view");
        if (i == -1 || i != this.m) {
            if (i < this.m) {
                int top = view.getTop();
                View view2 = this.g;
                if (top < (view2 == null ? 0 : view2.getTop())) {
                    int bottom = view.getBottom();
                    View view3 = this.g;
                    if (bottom > (view3 == null ? 0 : view3.getTop())) {
                        return true;
                    }
                }
            } else {
                int bottom2 = view.getBottom();
                View view4 = this.g;
                if (bottom2 > (view4 == null ? 0 : view4.getBottom())) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946186951")) {
            iSurgeon.surgeon$dispatch("1946186951", new Object[]{this});
        } else {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
        }
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-313187135") ? ((Integer) iSurgeon.surgeon$dispatch("-313187135", new Object[]{this})).intValue() : p().getBottom();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[LOOP:0: B:12:0x003a->B:36:0x0086, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[EDGE_INSN: B:41:0x0088->B:37:0x0088 BREAK  A[LOOP:0: B:12:0x003a->B:36:0x0086], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[EDGE_INSN: B:42:0x0088->B:37:0x0088 BREAK  A[LOOP:0: B:12:0x003a->B:36:0x0086], SYNTHETIC] */
    public final List<Integer> l(int i, View view) {
        dt.a aVar;
        d stickyInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585066217")) {
            return (List) iSurgeon.surgeon$dispatch("585066217", new Object[]{this, Integer.valueOf(i), view});
        }
        ArrayList arrayList = this.q;
        arrayList.clear();
        List<Integer> list = this.i;
        if (list == null) {
            arrayList.add(-1);
            return arrayList;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue > i) {
                    if (i2 < 0) {
                        break;
                    }
                    size = i2;
                } else if (iIntValue != i || view == null) {
                    arrayList.add(Integer.valueOf(iIntValue));
                    if (r()) {
                        break;
                    }
                    if (i2 < 0) {
                        break;
                        break;
                    }
                    size = i2;
                } else {
                    SparseArray<dt.a> sparseArray = this.j;
                    int iA = (sparseArray == null || (aVar = sparseArray.get(iIntValue)) == null || (stickyInfo = aVar.getStickyInfo()) == null) ? 0 : stickyInfo.a();
                    if (iA != -1 && (iA == 0 || (-view.getY()) >= iA)) {
                        arrayList.add(Integer.valueOf(iIntValue));
                        if (r()) {
                            break;
                            break;
                        }
                        if (i2 < 0) {
                            break;
                            break;
                        }
                        size = i2;
                    } else {
                        if (i2 < 0) {
                            break;
                            break;
                        }
                        size = i2;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(-1);
        }
        return arrayList;
    }

    @Nullable
    public final vt.a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "793452833") ? (vt.a) iSurgeon.surgeon$dispatch("793452833", new Object[]{this}) : this.d;
    }

    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956863554")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1956863554", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Nullable
    public final RecyclerView.ViewHolder o(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594220811")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1594220811", new Object[]{this, iAncItemModel});
        }
        i.f(iAncItemModel, "model");
        return this.o.g(iAncItemModel);
    }

    public final ViewGroup p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473569806")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-473569806", new Object[]{this});
        }
        RecyclerView recyclerView = this.a;
        ViewParent parent = recyclerView.getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        String str = this.n;
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) parent).findViewWithTag(str);
        if (viewGroup != null) {
            return viewGroup;
        }
        LinearLayout linearLayout = new LinearLayout(recyclerView.getContext());
        linearLayout.setTag(str);
        linearLayout.setOrientation(this.k == 1 ? 1 : 0);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        ViewParent parent2 = recyclerView.getParent();
        if (parent2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) parent2).addView(linearLayout, 1, layoutParams);
        return linearLayout;
    }

    public final boolean q(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127018218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("127018218", new Object[]{this, view})).booleanValue();
        }
        return view != null && (this.k != 1 ? view.getX() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT : view.getY() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "227621852") ? ((Boolean) iSurgeon.surgeon$dispatch("227621852", new Object[]{this})).booleanValue() : i.a(this.b, "sticky_type_replace");
    }

    public final void s(int i, @NotNull Map<Integer, ? extends View> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253225890")) {
            iSurgeon.surgeon$dispatch("-1253225890", new Object[]{this, Integer.valueOf(i), map, Boolean.valueOf(z)});
            return;
        }
        i.f(map, "visibleHeaders");
        if (this.m == -1) {
            A(i, map, z);
            return;
        }
        List<Integer> listL = l(i, map.get(Integer.valueOf(i)));
        map.get(Integer.valueOf((z || listL.isEmpty()) ? -1 : listL.get(0).intValue()));
        StickyHeaderManger stickyHeaderManger = this.o;
        if (z || listL.get(0).intValue() == -1) {
            stickyHeaderManger.c();
            return;
        }
        stickyHeaderManger.e(listL);
        if (r()) {
            h(map);
        }
        this.a.post(new s0(this, 3));
    }

    public final void t(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155801718")) {
            iSurgeon.surgeon$dispatch("1155801718", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.k = i;
        this.l = true;
        this.o.c();
    }

    public final void u(@Nullable List<Integer> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986855964")) {
            iSurgeon.surgeon$dispatch("-986855964", new Object[]{this, list});
        } else {
            this.i = list;
        }
    }

    public final void v(@Nullable SparseArray<dt.a> sparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412040674")) {
            iSurgeon.surgeon$dispatch("-1412040674", new Object[]{this, sparseArray});
        } else {
            this.j = sparseArray;
        }
    }

    public final void w(@Nullable vt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910221549")) {
            iSurgeon.surgeon$dispatch("-1910221549", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592490211")) {
            iSurgeon.surgeon$dispatch("1592490211", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.k = i;
        }
    }

    public final void y(@Nullable c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046761948")) {
            iSurgeon.surgeon$dispatch("-1046761948", new Object[]{this, c0Var});
        } else {
            this.e = c0Var;
        }
    }

    public final void z(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238814207")) {
            iSurgeon.surgeon$dispatch("-238814207", new Object[]{this, str});
            return;
        }
        i.f(str, "stickyType");
        if (i.a(this.b, str)) {
            return;
        }
        this.b = str;
        this.l = true;
        this.o.c();
    }
}
