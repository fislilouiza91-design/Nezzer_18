package com.aliexpress.android.aesearch.srp.module.appbar.sortbar;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.pop.feedback.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.sortbar.types.PriceSortState;
import g00.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h00.a a;

    @NotNull
    public final SortBarHolder$bind$1$1 b;

    @NotNull
    public List<g00.c> c;

    @NotNull
    public final LinkedHashMap d;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0048a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PriceSortState.values().length];
                iArr[PriceSortState.ASC.ordinal()] = 1;
                iArr[PriceSortState.DESC.ordinal()] = 2;
                iArr[PriceSortState.NONE.ordinal()] = 3;
                a = iArr;
            }
        }

        public a(@NotNull View view) {
            super(view);
            this.a = new iy.a(view);
        }

        public static void S(SortBarItemAdapter$onBindViewHolder$1 sortBarItemAdapter$onBindViewHolder$1, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30112869")) {
                iSurgeon.surgeon$dispatch("-30112869", new Object[]{sortBarItemAdapter$onBindViewHolder$1, view});
            } else {
                sortBarItemAdapter$onBindViewHolder$1.invoke();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void T(@NotNull g00.c cVar, @NotNull PriceSortState priceSortState, @NotNull SortBarItemAdapter$onBindViewHolder$1 sortBarItemAdapter$onBindViewHolder$1) throws NoWhenBranchMatchedException {
            int i;
            String string;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-603066028")) {
                iSurgeon.surgeon$dispatch("-603066028", new Object[]{this, cVar, priceSortState, sortBarItemAdapter$onBindViewHolder$1});
                return;
            }
            i.f(priceSortState, "priceSortState");
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new m(sortBarItemAdapter$onBindViewHolder$1, 2));
            String strC = cVar.c();
            iy.a aVar = this.a;
            aVar.q(2131366469, strC);
            if (!cVar.f()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1613246284")) {
                    iSurgeon2.surgeon$dispatch("1613246284", new Object[]{this, cVar});
                    return;
                }
                d dVar = (d) y.I(cVar.d());
                if (dVar != null && dVar.c()) {
                    z = true;
                }
                aVar.s(2131366469, z ? "#D3031C" : "#191919");
                aVar.t(2131366467, !cVar.b());
                aVar.o(2131366467, z ? 2131232895 : 2131232894);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "860212805")) {
                iSurgeon3.surgeon$dispatch("860212805", new Object[]{this, cVar, priceSortState});
                return;
            }
            aVar.s(2131366469, priceSortState != PriceSortState.NONE ? "#D3031C" : "#191919");
            aVar.t(2131366467, true);
            int[] iArr = C0048a.a;
            int i2 = iArr[priceSortState.ordinal()];
            if (i2 == 1) {
                i = 2131232890;
            } else if (i2 == 2) {
                i = 2131232896;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = 2131232889;
            }
            aVar.o(2131366467, i);
            View view = ((RecyclerView.ViewHolder) this).itemView;
            int i3 = iArr[priceSortState.ordinal()];
            if (i3 == 1) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131886431);
            } else if (i3 == 2) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131886432);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                string = cVar.c();
            }
            view.setContentDescription(string);
        }
    }

    public c(@NotNull h00.a aVar, @NotNull SortBarHolder$bind$1$1 sortBarHolder$bind$1$1) {
        i.f(aVar, "useCase");
        this.a = aVar;
        this.b = sortBarHolder$bind$1$1;
        this.c = EmptyList.INSTANCE;
        this.d = new LinkedHashMap();
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "750982982") ? ((Integer) iSurgeon.surgeon$dispatch("750982982", new Object[]{this})).intValue() : this.c.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655243027")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1655243027", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        return i == 0 ? 0 : 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarItemAdapter$onBindViewHolder$1] */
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
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws NoWhenBranchMatchedException {
        PriceSortState priceSortState;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299050375")) {
            iSurgeon.surgeon$dispatch("1299050375", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(aVar, "holder");
        final g00.c cVar = this.c.get(i);
        if (!cVar.f() || (priceSortState = (PriceSortState) this.d.get(Integer.valueOf(i))) == null) {
            priceSortState = PriceSortState.NONE;
        }
        aVar.T(cVar, priceSortState, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarItemAdapter$onBindViewHolder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m514invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m514invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "451988825")) {
                    iSurgeon2.surgeon$dispatch("451988825", new Object[]{this});
                } else {
                    invoke(Integer.valueOf(i), Boolean.valueOf(cVar.f()));
                }
            }
        });
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448586609")) {
            return (a) iSurgeon.surgeon$dispatch("-1448586609", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559602, viewGroup, viewGroup, "parent", false);
        if (i != 0) {
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            iIntValue = InstrumentAPI.support(iSurgeon2, "1931621336") ? ((Integer) iSurgeon2.surgeon$dispatch("1931621336", new Object[]{this, context, 16})).intValue() : (int) (16 * context.getResources().getDisplayMetrics().density);
        }
        ViewGroup.LayoutParams layoutParams = viewB.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(iIntValue);
        }
        viewB.setLayoutParams(marginLayoutParams);
        return new a(viewB);
    }

    @NotNull
    public final PriceSortState p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109253779")) {
            return (PriceSortState) iSurgeon.surgeon$dispatch("-1109253779", new Object[]{this, Integer.valueOf(i)});
        }
        PriceSortState priceSortState = (PriceSortState) this.d.get(Integer.valueOf(i));
        return priceSortState == null ? PriceSortState.NONE : priceSortState;
    }

    public final void q(@NotNull List<g00.c> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888894743")) {
            iSurgeon.surgeon$dispatch("888894743", new Object[]{this, list});
            return;
        }
        i.f(list, "newItems");
        LinkedHashMap linkedHashMap = this.d;
        linkedHashMap.clear();
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            g00.c cVar = (g00.c) obj;
            if (cVar.f()) {
                linkedHashMap.put(Integer.valueOf(i), this.a.b(cVar));
            }
            i = i2;
        }
        this.c = list;
        notifyDataSetChanged();
    }

    public final void s(int i, @NotNull PriceSortState priceSortState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412816742")) {
            iSurgeon.surgeon$dispatch("412816742", new Object[]{this, Integer.valueOf(i), priceSortState});
            return;
        }
        i.f(priceSortState, "newState");
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.d;
        linkedHashMap.put(numValueOf, priceSortState);
        List<g00.c> list = this.c;
        ArrayList arrayList = new ArrayList(s.m(list));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            g00.c cVarA = (g00.c) obj;
            if (i2 != i) {
                List<d> listD = cVarA.d();
                ArrayList arrayList2 = new ArrayList(s.m(listD));
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList2.add(d.a((d) it.next(), false));
                }
                cVarA = g00.c.a(cVarA, arrayList2);
            }
            arrayList.add(cVarA);
            i2 = i3;
        }
        this.c = arrayList;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (((Number) obj2).intValue() != i) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((Number) it2.next()).intValue()), PriceSortState.NONE);
        }
        notifyDataSetChanged();
    }
}
