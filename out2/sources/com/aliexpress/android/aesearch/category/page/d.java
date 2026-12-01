package com.aliexpress.android.aesearch.category.page;

import android.view.View;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, kv1.a<ey.b>> a = new LinkedHashMap<>();

    @NotNull
    public final LinkedHashMap<String, ey.b> b = new LinkedHashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431979997")) {
            iSurgeon.surgeon$dispatch("431979997", new Object[]{this});
            return;
        }
        LinkedHashMap<String, ey.b> linkedHashMap = this.b;
        Collection<ey.b> collectionValues = linkedHashMap.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ey.b) it.next()).b();
        }
        linkedHashMap.clear();
    }

    @Nullable
    public final ey.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038005295")) {
            return (ey.b) iSurgeon.surgeon$dispatch("2038005295", new Object[]{this, "category_searchbar"});
        }
        ey.b bVar = this.b.get("category_searchbar");
        if (bVar instanceof ey.b) {
            return bVar;
        }
        return null;
    }

    public final void c(@NotNull View view, @NotNull CategoryFragment categoryFragment, @Nullable x0 x0Var, @NotNull SearchEventBus searchEventBus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923392376")) {
            iSurgeon.surgeon$dispatch("923392376", new Object[]{this, view, categoryFragment, x0Var, searchEventBus});
            return;
        }
        kotlin.jvm.internal.i.f(searchEventBus, "eventBus");
        ey.c cVar = new ey.c(view, categoryFragment, x0Var, searchEventBus);
        for (Map.Entry<String, kv1.a<ey.b>> entry : this.a.entrySet()) {
            String key = entry.getKey();
            ey.b bVar = (ey.b) entry.getValue().invoke();
            bVar.a(cVar);
            this.b.put(key, bVar);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904403983")) {
            iSurgeon.surgeon$dispatch("904403983", new Object[]{this});
            return;
        }
        Collection<ey.b> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ey.b) it.next()).h();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380461096")) {
            iSurgeon.surgeon$dispatch("-380461096", new Object[]{this});
            return;
        }
        Collection<ey.b> collectionValues = this.b.values();
        kotlin.jvm.internal.i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ey.b) it.next()).j();
        }
    }

    public final void f(@NotNull String str, @NotNull kv1.a<? extends ey.b> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042112434")) {
            iSurgeon.surgeon$dispatch("2042112434", new Object[]{this, str, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "factory");
            this.a.put(str, aVar);
        }
    }
}
