package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final DeepInsightBarHolder$bindViewModel$1 b;

    @NotNull
    public Object c;

    @NotNull
    public final LinkedHashSet d;

    public a(@NotNull b bVar, @NotNull DeepInsightBarHolder$bindViewModel$1 deepInsightBarHolder$bindViewModel$1) {
        kotlin.jvm.internal.i.f(bVar, "callbacks");
        this.a = bVar;
        this.b = deepInsightBarHolder$bindViewModel$1;
        this.c = EmptyList.INSTANCE;
        this.d = new LinkedHashSet();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910607124") ? ((Integer) iSurgeon.surgeon$dispatch("-910607124", new Object[]{this})).intValue() : this.c.size();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-506076781") ? ((Integer) iSurgeon.surgeon$dispatch("-506076781", new Object[]{this, Integer.valueOf(i)})).intValue() : this.c.get(i) instanceof i.b ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440572787")) {
            iSurgeon.surgeon$dispatch("-440572787", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(viewHolder, "holder");
        i iVar = (i) this.c.get(i);
        boolean z = iVar instanceof i.a;
        LinkedHashSet linkedHashSet = this.d;
        DeepInsightBarHolder$bindViewModel$1 deepInsightBarHolder$bindViewModel$1 = this.b;
        if (!z) {
            if (!(iVar instanceof i.b) || linkedHashSet.contains(Integer.valueOf(i))) {
                return;
            }
            linkedHashSet.add(Integer.valueOf(i));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-17801718")) {
                iSurgeon2.surgeon$dispatch("-17801718", new Object[]{this});
                return;
            }
            e eVar = (e) deepInsightBarHolder$bindViewModel$1.invoke();
            if (eVar == null) {
                return;
            }
            ke.i.e("Page_ProductList", "Page_DeepInsight_entry_exp", "a1z65.productlist.aifilter.entry", d.a("viewall", eVar.U0(), eVar.V0()));
            return;
        }
        h hVar = viewHolder instanceof h ? (h) viewHolder : null;
        if (hVar != null) {
            hVar.T(i, ((i.a) iVar).a());
        }
        if (linkedHashSet.contains(Integer.valueOf(i))) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(i));
        String strA = ((i.a) iVar).a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1409077353")) {
            iSurgeon3.surgeon$dispatch("1409077353", new Object[]{this, strA, Integer.valueOf(i)});
            return;
        }
        e eVar2 = (e) deepInsightBarHolder$bindViewModel$1.invoke();
        if (eVar2 == null) {
            return;
        }
        ke.i.e("Page_ProductList", "Page_ProductList_Page_Barrage_exp", "a1z65.productlist.aifilter.filter", d.c(strA, i, d.d(eVar2.V0(), eVar2.Z0(strA)), kotlin.jvm.internal.i.a(eVar2.b1(), strA), eVar2.U0()));
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823219703")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1823219703", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        b bVar = this.a;
        if (i == 1) {
            View viewInflate = layoutInflaterFrom.inflate(2131559585, viewGroup, false);
            kotlin.jvm.internal.i.e(viewInflate, "view");
            return new j(viewInflate, bVar.c());
        }
        View viewInflate2 = layoutInflaterFrom.inflate(2131559584, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate2, "view");
        return new h(viewInflate2, bVar.b(), bVar.a());
    }

    public final void p(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434913219")) {
            iSurgeon.surgeon$dispatch("-434913219", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "terms");
        this.d.clear();
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(s.m(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new i.a((String) it.next()));
        }
        this.c = y.V(arrayList, q.b(i.b.a));
        notifyDataSetChanged();
    }
}
