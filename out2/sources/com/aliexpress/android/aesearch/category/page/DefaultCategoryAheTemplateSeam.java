package com.aliexpress.android.aesearch.category.page;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.sequences.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DefaultCategoryAheTemplateSeam implements fx.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.l<Map<String, ? extends AHETemplateItem>, kotlin.l> a;

    public DefaultCategoryAheTemplateSeam(final x0 x0Var) {
        this.a = new kv1.l<Map<String, ? extends AHETemplateItem>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.DefaultCategoryAheTemplateSeam.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends AHETemplateItem>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Map<String, ? extends AHETemplateItem> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-726504864")) {
                    iSurgeon.surgeon$dispatch("-726504864", new Object[]{this, map});
                } else {
                    kotlin.jvm.internal.i.f(map, "templateMap");
                    new kx.b(x0Var).a(EmptyList.INSTANCE, map);
                }
            }
        };
    }

    @Override // fx.c
    public final void a(@NotNull List<fx.a.C0118a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483880877")) {
            iSurgeon.surgeon$dispatch("-483880877", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "templates");
        kotlin.sequences.e eVarK = v.k(v.f(y.y(list), new kv1.l<fx.a.C0118a, Boolean>() { // from class: com.aliexpress.android.aesearch.category.page.DefaultCategoryAheTemplateSeam$download$templateMap$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Boolean invoke(@NotNull fx.a.C0118a c0118a) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1302205207")) {
                    return (Boolean) iSurgeon2.surgeon$dispatch("1302205207", new Object[]{this, c0118a});
                }
                kotlin.jvm.internal.i.f(c0118a, "it");
                return Boolean.valueOf(kotlin.jvm.internal.i.a(c0118a.b(), "AHE"));
            }
        }), new kv1.l<fx.a.C0118a, Pair<? extends String, ? extends AHETemplateItem>>() { // from class: com.aliexpress.android.aesearch.category.page.DefaultCategoryAheTemplateSeam$download$templateMap$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Pair<String, AHETemplateItem> invoke(@NotNull fx.a.C0118a c0118a) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1754910562")) {
                    return (Pair) iSurgeon2.surgeon$dispatch("1754910562", new Object[]{this, c0118a});
                }
                kotlin.jvm.internal.i.f(c0118a, AHEWrapperView.TEMPLATE);
                String str = c0118a.a().name;
                if (str != null) {
                    return new Pair<>(str, c0118a.a());
                }
                return null;
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(eVarK);
        while (aVar.hasNext()) {
            Pair pair = (Pair) aVar.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
        Map mapL = i0.l(linkedHashMap);
        if (mapL.isEmpty()) {
            return;
        }
        this.a.invoke(mapL);
    }
}
