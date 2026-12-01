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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h00.a f19721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SortBarHolder$bind$1$1 f19722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public List<g00.c> f19723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f19724d;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final iy.a f19725a;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0180a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f19726a;

            static {
                int[] iArr = new int[PriceSortState.values().length];
                iArr[PriceSortState.ASC.ordinal()] = 1;
                iArr[PriceSortState.DESC.ordinal()] = 2;
                iArr[PriceSortState.NONE.ordinal()] = 3;
                f19726a = iArr;
            }
        }

        public a(@NotNull View view) {
            super(view);
            this.f19725a = new iy.a(view);
        }

        public static void S(SortBarItemAdapter$onBindViewHolder$1 sortBarItemAdapter$onBindViewHolder$1, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30112869")) {
                iSurgeon.surgeon$dispatch("-30112869", new Object[]{sortBarItemAdapter$onBindViewHolder$1, view});
            } else {
                sortBarItemAdapter$onBindViewHolder$1.invoke();
            }
        }

        public final void T(@NotNull g00.c cVar, @NotNull PriceSortState priceSortState, @NotNull SortBarItemAdapter$onBindViewHolder$1 sortBarItemAdapter$onBindViewHolder$1) {
            int i12;
            String string;
            boolean z12 = false;
            int i13 = 2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-603066028")) {
                iSurgeon.surgeon$dispatch("-603066028", new Object[]{this, cVar, priceSortState, sortBarItemAdapter$onBindViewHolder$1});
                return;
            }
            i.f(priceSortState, "priceSortState");
            this.itemView.setOnClickListener(new m(sortBarItemAdapter$onBindViewHolder$1, i13));
            String strC = cVar.c();
            iy.a aVar = this.f19725a;
            aVar.q(2131366469, strC);
            if (!cVar.f()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1613246284")) {
                    iSurgeon2.surgeon$dispatch("1613246284", new Object[]{this, cVar});
                    return;
                }
                d dVar = (d) y.I(cVar.d());
                if (dVar != null && dVar.c()) {
                    z12 = true;
                }
                aVar.s(2131366469, z12 ? "#D3031C" : "#191919");
                aVar.t(2131366467, !cVar.b());
                aVar.o(2131366467, z12 ? 2131232895 : 2131232894);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "860212805")) {
                iSurgeon3.surgeon$dispatch("860212805", new Object[]{this, cVar, priceSortState});
                return;
            }
            aVar.s(2131366469, priceSortState != PriceSortState.NONE ? "#D3031C" : "#191919");
            aVar.t(2131366467, true);
            int[] iArr = C0180a.f19726a;
            int i14 = iArr[priceSortState.ordinal()];
            if (i14 == 1) {
                i12 = 2131232890;
            } else if (i14 == 2) {
                i12 = 2131232896;
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = 2131232889;
            }
            aVar.o(2131366467, i12);
            View view = this.itemView;
            int i15 = iArr[priceSortState.ordinal()];
            if (i15 == 1) {
                string = this.itemView.getContext().getString(2131886431);
            } else if (i15 == 2) {
                string = this.itemView.getContext().getString(2131886432);
            } else {
                if (i15 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                string = cVar.c();
            }
            view.setContentDescription(string);
        }
    }

    public c(@NotNull h00.a useCase, @NotNull SortBarHolder$bind$1$1 sortBarHolder$bind$1$1) {
        i.f(useCase, "useCase");
        this.f19721a = useCase;
        this.f19722b = sortBarHolder$bind$1$1;
        this.f19723c = EmptyList.INSTANCE;
        this.f19724d = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "750982982") ? ((Integer) iSurgeon.surgeon$dispatch("750982982", new Object[]{this})).intValue() : this.f19723c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655243027")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1655243027", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        return i12 == 0 ? 0 : 1;
    }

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
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i12) {
        PriceSortState priceSortState;
        a holder = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299050375")) {
            iSurgeon.surgeon$dispatch("1299050375", new Object[]{this, holder, Integer.valueOf(i12)});
            return;
        }
        i.f(holder, "holder");
        final g00.c cVar = this.f19723c.get(i12);
        if (!cVar.f() || (priceSortState = (PriceSortState) this.f19724d.get(Integer.valueOf(i12))) == null) {
            priceSortState = PriceSortState.NONE;
        }
        holder.T(cVar, priceSortState, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarItemAdapter$onBindViewHolder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "451988825")) {
                    iSurgeon2.surgeon$dispatch("451988825", new Object[]{this});
                } else {
                    mo0invoke(Integer.valueOf(i12), Boolean.valueOf(cVar.f()));
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448586609")) {
            return (a) iSurgeon.surgeon$dispatch("-1448586609", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewB = c8.a.b(2131559602, viewGroup, viewGroup, "parent", false);
        if (i12 != 0) {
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
    public final PriceSortState p(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109253779")) {
            return (PriceSortState) iSurgeon.surgeon$dispatch("-1109253779", new Object[]{this, Integer.valueOf(i12)});
        }
        PriceSortState priceSortState = (PriceSortState) this.f19724d.get(Integer.valueOf(i12));
        return priceSortState == null ? PriceSortState.NONE : priceSortState;
    }

    public final void q(@NotNull List<g00.c> newItems) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888894743")) {
            iSurgeon.surgeon$dispatch("888894743", new Object[]{this, newItems});
            return;
        }
        i.f(newItems, "newItems");
        LinkedHashMap linkedHashMap = this.f19724d;
        linkedHashMap.clear();
        for (Object obj : newItems) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.l();
                throw null;
            }
            g00.c cVar = (g00.c) obj;
            if (cVar.f()) {
                linkedHashMap.put(Integer.valueOf(i12), this.f19721a.b(cVar));
            }
            i12 = i13;
        }
        this.f19723c = newItems;
        notifyDataSetChanged();
    }

    public final void s(int i12, @NotNull PriceSortState newState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412816742")) {
            iSurgeon.surgeon$dispatch("412816742", new Object[]{this, Integer.valueOf(i12), newState});
            return;
        }
        i.f(newState, "newState");
        Integer numValueOf = Integer.valueOf(i12);
        LinkedHashMap linkedHashMap = this.f19724d;
        linkedHashMap.put(numValueOf, newState);
        List<g00.c> list = this.f19723c;
        ArrayList arrayList = new ArrayList(s.m(list));
        int i13 = 0;
        for (Object obj : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                r.l();
                throw null;
            }
            g00.c cVarA = (g00.c) obj;
            if (i13 != i12) {
                List<d> listD = cVarA.d();
                ArrayList arrayList2 = new ArrayList(s.m(listD));
                Iterator<T> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList2.add(d.a((d) it.next(), false));
                }
                cVarA = g00.c.a(cVarA, arrayList2);
            }
            arrayList.add(cVarA);
            i13 = i14;
        }
        this.f19723c = arrayList;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (((Number) obj2).intValue() != i12) {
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
