package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RapidFilterAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RapidFilterBarView$setData$newAdapter$1 f19615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final RapidFilterBarView$setData$newAdapter$2 f19616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final RapidFilterBarView$setData$newAdapter$3 f19617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final RapidFilterBarView$setData$newAdapter$4 f19618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final RapidFilterBarView$setData$newAdapter$5 f19619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19622h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f19623i = new LinkedHashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final ArrayList f19624j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public List<d00.a> f19625k = EmptyList.INSTANCE;

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$a$a, reason: collision with other inner class name */
        public static final class C0178a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f19626a;

            public C0178a(int i12) {
                this.f19626a = i12;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1283854223") ? ((Integer) iSurgeon.surgeon$dispatch("1283854223", new Object[]{this})).intValue() : this.f19626a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1248976289")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1248976289", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0178a) && this.f19626a == ((C0178a) obj).f19626a;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1534643368") ? ((Integer) iSurgeon.surgeon$dispatch("-1534643368", new Object[]{this})).intValue() : this.f19626a;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1175235500") ? (String) iSurgeon.surgeon$dispatch("1175235500", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("DropdownItem(filterIndex="), this.f19626a, ')');
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f19627a = new b();
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f19628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f19629b;

            public c(int i12, int i13) {
                this.f19628a = i12;
                this.f19629b = i13;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-47241735") ? ((Integer) iSurgeon.surgeon$dispatch("-47241735", new Object[]{this})).intValue() : this.f19628a;
            }

            public final int b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "606851412") ? ((Integer) iSurgeon.surgeon$dispatch("606851412", new Object[]{this})).intValue() : this.f19629b;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1240037259")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1240037259", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.f19628a == cVar.f19628a && this.f19629b == cVar.f19629b;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-172760766") ? ((Integer) iSurgeon.surgeon$dispatch("-172760766", new Object[]{this})).intValue() : (this.f19628a * 31) + this.f19629b;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "898125570")) {
                    return (String) iSurgeon.surgeon$dispatch("898125570", new Object[]{this});
                }
                StringBuilder sb2 = new StringBuilder("NormalItem(filterIndex=");
                sb2.append(this.f19628a);
                sb2.append(", itemIndex=");
                return android.taobao.windvane.webview.c.a(sb2, this.f19629b, ')');
            }
        }
    }

    public RapidFilterAdapter(@NotNull RapidFilterBarView$setData$newAdapter$1 rapidFilterBarView$setData$newAdapter$1, @NotNull RapidFilterBarView$setData$newAdapter$2 rapidFilterBarView$setData$newAdapter$2, @NotNull RapidFilterBarView$setData$newAdapter$3 rapidFilterBarView$setData$newAdapter$3, @Nullable RapidFilterBarView$setData$newAdapter$4 rapidFilterBarView$setData$newAdapter$4, @Nullable RapidFilterBarView$setData$newAdapter$5 rapidFilterBarView$setData$newAdapter$5) {
        this.f19615a = rapidFilterBarView$setData$newAdapter$1;
        this.f19616b = rapidFilterBarView$setData$newAdapter$2;
        this.f19617c = rapidFilterBarView$setData$newAdapter$3;
        this.f19618d = rapidFilterBarView$setData$newAdapter$4;
        this.f19619e = rapidFilterBarView$setData$newAdapter$5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830465419") ? ((Integer) iSurgeon.surgeon$dispatch("1830465419", new Object[]{this})).intValue() : this.f19624j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005513906")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1005513906", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        a aVar = (a) this.f19624j.get(i12);
        if (aVar instanceof a.b) {
            return 0;
        }
        if (aVar instanceof a.c) {
            return 1;
        }
        if (aVar instanceof a.C0178a) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$1$1] */
    /* JADX WARN: Type inference failed for: r7v12, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$2$1] */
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
    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int i12) {
        List<d00.b> listB;
        d00.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559414642")) {
            iSurgeon.surgeon$dispatch("-559414642", new Object[]{this, holder, Integer.valueOf(i12)});
            return;
        }
        i.f(holder, "holder");
        View view = holder.itemView;
        i.e(view, "holder.itemView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1085542187")) {
            iSurgeon2.surgeon$dispatch("1085542187", new Object[]{this, view, Integer.valueOf(i12)});
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                float f12 = com.alibaba.felin.core.popup.a.c(view).density;
                marginLayoutParams.setMarginStart(i12 == 0 ? (int) (12 * f12) : 0);
                marginLayoutParams.setMarginEnd((int) (6 * f12));
                view.setLayoutParams(marginLayoutParams);
            }
        }
        final a aVar = (a) this.f19624j.get(i12);
        if ((holder instanceof FilterEntranceViewHolder) && (aVar instanceof a.b)) {
            FilterEntranceViewHolder filterEntranceViewHolder = (FilterEntranceViewHolder) holder;
            int i13 = this.f19621g;
            filterEntranceViewHolder.T(i13 > 0, this.f19620f, i13, this.f19615a);
        } else if ((holder instanceof NormalFilterItemViewHolder) && (aVar instanceof a.c)) {
            a.c cVar = (a.c) aVar;
            d00.a aVar2 = (d00.a) y.J(cVar.a(), this.f19625k);
            if (aVar2 != null && (listB = aVar2.b()) != null && (bVar = (d00.b) y.J(cVar.b(), listB)) != null) {
                ((NormalFilterItemViewHolder) holder).T(bVar, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$1$1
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
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1574024057")) {
                            iSurgeon3.surgeon$dispatch("-1574024057", new Object[]{this});
                        } else {
                            mo0invoke(Integer.valueOf(((RapidFilterAdapter.a.c) aVar).a()), Integer.valueOf(((RapidFilterAdapter.a.c) aVar).b()));
                        }
                    }
                });
            }
        } else if ((holder instanceof DropdownFilterItemViewHolder) && (aVar instanceof a.C0178a)) {
            a.C0178a c0178a = (a.C0178a) aVar;
            d00.a aVar3 = (d00.a) y.J(c0178a.a(), this.f19625k);
            if (aVar3 != null) {
                ((DropdownFilterItemViewHolder) holder).T(aVar3, this.f19622h == c0178a.a(), new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$2$1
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
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2079582682")) {
                            iSurgeon3.surgeon$dispatch("-2079582682", new Object[]{this});
                        } else {
                            invoke(Integer.valueOf(((RapidFilterAdapter.a.C0178a) aVar).a()));
                        }
                    }
                });
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "751266155")) {
            iSurgeon3.surgeon$dispatch("751266155", new Object[]{this, Integer.valueOf(i12), aVar});
            return;
        }
        LinkedHashSet linkedHashSet = this.f19623i;
        if (linkedHashSet.contains(Integer.valueOf(i12))) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(i12));
        if (aVar instanceof a.b) {
            RapidFilterBarView$setData$newAdapter$4 rapidFilterBarView$setData$newAdapter$4 = this.f19618d;
            if (rapidFilterBarView$setData$newAdapter$4 != null) {
                rapidFilterBarView$setData$newAdapter$4.invoke();
                return;
            }
            return;
        }
        boolean z12 = aVar instanceof a.c;
        RapidFilterBarView$setData$newAdapter$5 rapidFilterBarView$setData$newAdapter$5 = this.f19619e;
        if (z12) {
            if (rapidFilterBarView$setData$newAdapter$5 != null) {
                a.c cVar2 = (a.c) aVar;
                rapidFilterBarView$setData$newAdapter$5.invoke(Integer.valueOf(cVar2.a()), Integer.valueOf(cVar2.b()), Boolean.FALSE);
                return;
            }
            return;
        }
        if (!(aVar instanceof a.C0178a) || rapidFilterBarView$setData$newAdapter$5 == null) {
            return;
        }
        rapidFilterBarView$setData$newAdapter$5.invoke(Integer.valueOf(((a.C0178a) aVar).a()), 0, Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194306264")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1194306264", new Object[]{this, parent, Integer.valueOf(i12)});
        }
        i.f(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i12 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(2131559588, parent, false);
            i.e(viewInflate, "inflater.inflate(R.layou…_entrance, parent, false)");
            return new FilterEntranceViewHolder(viewInflate);
        }
        if (i12 != 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(2131559587, parent, false);
            i.e(viewInflate2, "inflater.inflate(R.layou…_dropdown, parent, false)");
            return new DropdownFilterItemViewHolder(viewInflate2);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(2131559589, parent, false);
        i.e(viewInflate3, "inflater.inflate(R.layou…er_normal, parent, false)");
        return new NormalFilterItemViewHolder(viewInflate3);
    }

    public final int p(int i12) {
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390515544")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1390515544", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        for (a aVar : this.f19624j) {
            if ((aVar instanceof a.C0178a) && ((a.C0178a) aVar).a() == i12) {
                return i13;
            }
            i13++;
        }
        return -1;
    }

    public final void q(@NotNull List<d00.a> filters) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693351174")) {
            iSurgeon.surgeon$dispatch("-1693351174", new Object[]{this, filters});
            return;
        }
        i.f(filters, "filters");
        this.f19625k = filters;
        ArrayList arrayList = this.f19624j;
        arrayList.clear();
        this.f19623i.clear();
        arrayList.add(a.b.f19627a);
        int i12 = 0;
        for (Object obj : filters) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.l();
                throw null;
            }
            d00.a aVar = (d00.a) obj;
            if (aVar.d()) {
                int i14 = 0;
                for (Object obj2 : aVar.b()) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        r.l();
                        throw null;
                    }
                    arrayList.add(new a.c(i12, i14));
                    i14 = i15;
                }
            } else {
                arrayList.add(new a.C0178a(i12));
            }
            i12 = i13;
        }
        notifyDataSetChanged();
    }

    public final void s(int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480608538")) {
            iSurgeon.surgeon$dispatch("480608538", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f19620f = z12;
        this.f19621g = i12;
        this.f19622h = i13;
    }
}
