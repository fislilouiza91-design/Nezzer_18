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

    @NotNull
    public final RapidFilterBarView$setData$newAdapter$1 a;

    @NotNull
    public final RapidFilterBarView$setData$newAdapter$2 b;

    @NotNull
    public final RapidFilterBarView$setData$newAdapter$3 c;

    @Nullable
    public final RapidFilterBarView$setData$newAdapter$4 d;

    @Nullable
    public final RapidFilterBarView$setData$newAdapter$5 e;
    public boolean f;
    public int g;
    public int h = -1;

    @NotNull
    public final LinkedHashSet i = new LinkedHashSet();

    @NotNull
    public final ArrayList j = new ArrayList();

    @NotNull
    public List<d00.a> k = EmptyList.INSTANCE;

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$a$a, reason: collision with other inner class name */
        public static final class C0046a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final int a;

            public C0046a(int i) {
                this.a = i;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1283854223") ? ((Integer) iSurgeon.surgeon$dispatch("1283854223", new Object[]{this})).intValue() : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1248976289")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1248976289", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0046a) && this.a == ((C0046a) obj).a;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1534643368") ? ((Integer) iSurgeon.surgeon$dispatch("-1534643368", new Object[]{this})).intValue() : this.a;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1175235500") ? (String) iSurgeon.surgeon$dispatch("1175235500", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("DropdownItem(filterIndex="), this.a, ')');
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b a = new b();
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final int a;
            public final int b;

            public c(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            public final int a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-47241735") ? ((Integer) iSurgeon.surgeon$dispatch("-47241735", new Object[]{this})).intValue() : this.a;
            }

            public final int b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "606851412") ? ((Integer) iSurgeon.surgeon$dispatch("606851412", new Object[]{this})).intValue() : this.b;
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
                return this.a == cVar.a && this.b == cVar.b;
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-172760766") ? ((Integer) iSurgeon.surgeon$dispatch("-172760766", new Object[]{this})).intValue() : (this.a * 31) + this.b;
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "898125570")) {
                    return (String) iSurgeon.surgeon$dispatch("898125570", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("NormalItem(filterIndex=");
                sb.append(this.a);
                sb.append(", itemIndex=");
                return android.taobao.windvane.webview.c.a(sb, this.b, ')');
            }
        }
    }

    public RapidFilterAdapter(@NotNull RapidFilterBarView$setData$newAdapter$1 rapidFilterBarView$setData$newAdapter$1, @NotNull RapidFilterBarView$setData$newAdapter$2 rapidFilterBarView$setData$newAdapter$2, @NotNull RapidFilterBarView$setData$newAdapter$3 rapidFilterBarView$setData$newAdapter$3, @Nullable RapidFilterBarView$setData$newAdapter$4 rapidFilterBarView$setData$newAdapter$4, @Nullable RapidFilterBarView$setData$newAdapter$5 rapidFilterBarView$setData$newAdapter$5) {
        this.a = rapidFilterBarView$setData$newAdapter$1;
        this.b = rapidFilterBarView$setData$newAdapter$2;
        this.c = rapidFilterBarView$setData$newAdapter$3;
        this.d = rapidFilterBarView$setData$newAdapter$4;
        this.e = rapidFilterBarView$setData$newAdapter$5;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830465419") ? ((Integer) iSurgeon.surgeon$dispatch("1830465419", new Object[]{this})).intValue() : this.j.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int getItemViewType(int i) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005513906")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1005513906", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        a aVar = (a) this.j.get(i);
        if (aVar instanceof a.b) {
            return 0;
        }
        if (aVar instanceof a.c) {
            return 1;
        }
        if (aVar instanceof a.C0046a) {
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
    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        List<d00.b> listB;
        d00.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559414642")) {
            iSurgeon.surgeon$dispatch("-559414642", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        View view = viewHolder.itemView;
        i.e(view, "holder.itemView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1085542187")) {
            iSurgeon2.surgeon$dispatch("1085542187", new Object[]{this, view, Integer.valueOf(i)});
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                float f = com.alibaba.felin.core.popup.a.c(view).density;
                marginLayoutParams.setMarginStart(i == 0 ? (int) (12 * f) : 0);
                marginLayoutParams.setMarginEnd((int) (6 * f));
                view.setLayoutParams(marginLayoutParams);
            }
        }
        final a aVar = (a) this.j.get(i);
        if ((viewHolder instanceof FilterEntranceViewHolder) && (aVar instanceof a.b)) {
            FilterEntranceViewHolder filterEntranceViewHolder = (FilterEntranceViewHolder) viewHolder;
            int i2 = this.g;
            filterEntranceViewHolder.T(i2 > 0, this.f, i2, this.a);
        } else if ((viewHolder instanceof NormalFilterItemViewHolder) && (aVar instanceof a.c)) {
            a.c cVar = (a.c) aVar;
            d00.a aVar2 = (d00.a) y.J(cVar.a(), this.k);
            if (aVar2 != null && (listB = aVar2.b()) != null && (bVar = (d00.b) y.J(cVar.b(), listB)) != null) {
                ((NormalFilterItemViewHolder) viewHolder).T(bVar, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m506invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m506invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1574024057")) {
                            iSurgeon3.surgeon$dispatch("-1574024057", new Object[]{this});
                        } else {
                            invoke(Integer.valueOf(((RapidFilterAdapter.a.c) aVar).a()), Integer.valueOf(((RapidFilterAdapter.a.c) aVar).b()));
                        }
                    }
                });
            }
        } else if ((viewHolder instanceof DropdownFilterItemViewHolder) && (aVar instanceof a.C0046a)) {
            a.C0046a c0046a = (a.C0046a) aVar;
            d00.a aVar3 = (d00.a) y.J(c0046a.a(), this.k);
            if (aVar3 != null) {
                ((DropdownFilterItemViewHolder) viewHolder).T(aVar3, this.h == c0046a.a(), new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$2$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m507invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m507invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2079582682")) {
                            iSurgeon3.surgeon$dispatch("-2079582682", new Object[]{this});
                        } else {
                            invoke(Integer.valueOf(((RapidFilterAdapter.a.C0046a) aVar).a()));
                        }
                    }
                });
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "751266155")) {
            iSurgeon3.surgeon$dispatch("751266155", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        LinkedHashSet linkedHashSet = this.i;
        if (linkedHashSet.contains(Integer.valueOf(i))) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(i));
        if (aVar instanceof a.b) {
            RapidFilterBarView$setData$newAdapter$4 rapidFilterBarView$setData$newAdapter$4 = this.d;
            if (rapidFilterBarView$setData$newAdapter$4 != null) {
                rapidFilterBarView$setData$newAdapter$4.invoke();
                return;
            }
            return;
        }
        boolean z = aVar instanceof a.c;
        RapidFilterBarView$setData$newAdapter$5 rapidFilterBarView$setData$newAdapter$5 = this.e;
        if (z) {
            if (rapidFilterBarView$setData$newAdapter$5 != null) {
                a.c cVar2 = (a.c) aVar;
                rapidFilterBarView$setData$newAdapter$5.invoke(Integer.valueOf(cVar2.a()), Integer.valueOf(cVar2.b()), Boolean.FALSE);
                return;
            }
            return;
        }
        if (!(aVar instanceof a.C0046a) || rapidFilterBarView$setData$newAdapter$5 == null) {
            return;
        }
        rapidFilterBarView$setData$newAdapter$5.invoke(Integer.valueOf(((a.C0046a) aVar).a()), 0, Boolean.TRUE);
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194306264")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1194306264", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(2131559588, viewGroup, false);
            i.e(viewInflate, "inflater.inflate(R.layou…_entrance, parent, false)");
            return new FilterEntranceViewHolder(viewInflate);
        }
        if (i != 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(2131559587, viewGroup, false);
            i.e(viewInflate2, "inflater.inflate(R.layou…_dropdown, parent, false)");
            return new DropdownFilterItemViewHolder(viewInflate2);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(2131559589, viewGroup, false);
        i.e(viewInflate3, "inflater.inflate(R.layou…er_normal, parent, false)");
        return new NormalFilterItemViewHolder(viewInflate3);
    }

    public final int p(int i) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390515544")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1390515544", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        for (a aVar : this.j) {
            if ((aVar instanceof a.C0046a) && ((a.C0046a) aVar).a() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final void q(@NotNull List<d00.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693351174")) {
            iSurgeon.surgeon$dispatch("-1693351174", new Object[]{this, list});
            return;
        }
        i.f(list, "filters");
        this.k = list;
        ArrayList arrayList = this.j;
        arrayList.clear();
        this.i.clear();
        arrayList.add(a.b.a);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            d00.a aVar = (d00.a) obj;
            if (aVar.d()) {
                int i3 = 0;
                for (Object obj2 : aVar.b()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        r.l();
                        throw null;
                    }
                    arrayList.add(new a.c(i, i3));
                    i3 = i4;
                }
            } else {
                arrayList.add(new a.C0046a(i));
            }
            i = i2;
        }
        notifyDataSetChanged();
    }

    public final void s(int i, int i2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480608538")) {
            iSurgeon.surgeon$dispatch("480608538", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        this.f = z;
        this.g = i;
        this.h = i2;
    }
}
