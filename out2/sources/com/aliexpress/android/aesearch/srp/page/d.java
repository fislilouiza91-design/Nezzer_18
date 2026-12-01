package com.aliexpress.android.aesearch.srp.page;

import android.view.View;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.direct.DirectJumpModule;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, kv1.a<j00.c>> a = new LinkedHashMap<>();

    @NotNull
    public final LinkedHashMap<String, j00.c> b = new LinkedHashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538610834")) {
            iSurgeon.surgeon$dispatch("538610834", new Object[]{this});
            return;
        }
        LinkedHashMap<String, j00.c> linkedHashMap = this.b;
        Collection<j00.c> collectionValues = linkedHashMap.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((j00.c) it.next()).b();
        }
        linkedHashMap.clear();
    }

    @Nullable
    public final <T extends j00.c> T b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740244026")) {
            return (T) iSurgeon.surgeon$dispatch("1740244026", new Object[]{this, str});
        }
        j00.c cVar = this.b.get(str);
        if (cVar instanceof j00.c) {
            return (T) cVar;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(@NotNull k kVar) throws NoWhenBranchMatchedException {
        ItemListModule itemListModule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599324837")) {
            iSurgeon.surgeon$dispatch("599324837", new Object[]{this, kVar});
            return;
        }
        kotlin.jvm.internal.i.f(kVar, "action");
        if (kVar instanceof k.c) {
            k.c cVar = (k.c) kVar;
            if (cVar.h()) {
                LinkedHashMap<String, wx.b> linkedHashMapC = cVar.c();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "938438099")) {
                    iSurgeon2.surgeon$dispatch("938438099", new Object[]{this, linkedHashMapC});
                } else {
                    for (j00.c cVar2 : this.b.values()) {
                        cVar2.m(linkedHashMapC.get(cVar2.e()));
                    }
                }
                com.aliexpress.android.aesearch.srp.module.appbar.b bVar = (com.aliexpress.android.aesearch.srp.module.appbar.b) b("__appBar__");
                if (bVar != null) {
                    bVar.t(cVar.d());
                }
            }
            com.aliexpress.android.aesearch.srp.module.waterfall.error.a aVar = (com.aliexpress.android.aesearch.srp.module.waterfall.error.a) b("pageError");
            if (aVar != null) {
                aVar.q();
            }
            r10.a aVar2 = (r10.a) b("__skeleton__");
            if (aVar2 != null) {
                aVar2.p();
            }
            ItemListModule itemListModule2 = (ItemListModule) b("itemList");
            if (itemListModule2 != null) {
                itemListModule2.D(cVar.b(), cVar.e(), cVar.f(), cVar.h(), cVar.i());
                return;
            }
            return;
        }
        if (kVar instanceof k.d) {
            com.aliexpress.android.aesearch.srp.module.waterfall.error.a aVar3 = (com.aliexpress.android.aesearch.srp.module.waterfall.error.a) b("pageError");
            if (aVar3 != null) {
                aVar3.r();
                return;
            }
            return;
        }
        if (kVar instanceof k.b) {
            DirectJumpModule directJumpModule = (DirectJumpModule) b("direct");
            if (directJumpModule != null) {
                k.b bVar2 = (k.b) kVar;
                directJumpModule.p(bVar2.b(), bVar2.c());
                return;
            }
            return;
        }
        if (kVar instanceof k.a) {
            ItemListModule itemListModule3 = (ItemListModule) b("itemList");
            if (itemListModule3 != null) {
                itemListModule3.C(((k.a) kVar).a());
                return;
            }
            return;
        }
        if (!(kVar instanceof k.e) || (itemListModule = (ItemListModule) b("itemList")) == null) {
            return;
        }
        itemListModule.F();
    }

    public final void d(@NotNull View view, @NotNull SearchResultFragment searchResultFragment, @Nullable x0 x0Var, @NotNull SearchEventBus searchEventBus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298522515")) {
            iSurgeon.surgeon$dispatch("-298522515", new Object[]{this, view, searchResultFragment, x0Var, searchEventBus});
            return;
        }
        kotlin.jvm.internal.i.f(searchEventBus, "eventBus");
        j00.d dVar = new j00.d(view, searchResultFragment, x0Var, searchEventBus);
        for (Map.Entry<String, kv1.a<j00.c>> entry : this.a.entrySet()) {
            String key = entry.getKey();
            j00.c cVar = (j00.c) entry.getValue().invoke();
            cVar.a(dVar);
            this.b.put(key, cVar);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127401338")) {
            iSurgeon.surgeon$dispatch("2127401338", new Object[]{this});
            return;
        }
        Collection<j00.c> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((j00.c) it.next()).j();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122248755")) {
            iSurgeon.surgeon$dispatch("-1122248755", new Object[]{this});
            return;
        }
        Collection<j00.c> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((j00.c) it.next()).l();
        }
    }

    public final void g(@NotNull String str, @NotNull kv1.a<? extends j00.c> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892227687")) {
            iSurgeon.surgeon$dispatch("1892227687", new Object[]{this, str, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "factory");
            this.a.put(str, aVar);
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311136613")) {
            iSurgeon.surgeon$dispatch("311136613", new Object[]{this});
            return;
        }
        ItemListModule itemListModule = (ItemListModule) b("itemList");
        if (itemListModule != null) {
            itemListModule.G();
        }
        com.aliexpress.android.aesearch.srp.module.appbar.b bVar = (com.aliexpress.android.aesearch.srp.module.appbar.b) b("__appBar__");
        if (bVar != null) {
            bVar.r();
        }
    }
}
