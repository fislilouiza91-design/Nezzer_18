package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> b = kotlin.collections.r.g(new String[]{"osf", "sversion"});

    @NotNull
    public final kv1.a<Map<String, String>> a;

    public c0(int i) {
        CategoryPageRequestParamUseCase$1 categoryPageRequestParamUseCase$1 = new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryPageRequestParamUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1130423813") ? (Map) iSurgeon.surgeon$dispatch("-1130423813", new Object[]{this}) : f.a.a();
            }
        };
        kotlin.jvm.internal.i.f(categoryPageRequestParamUseCase$1, "commonParamsProvider");
        this.a = categoryPageRequestParamUseCase$1;
    }

    public static /* synthetic */ d0 b(c0 c0Var, String str, String str2, String str3, String str4, int i) {
        Map mapE = kotlin.collections.i0.e();
        if ((i & 32) != 0) {
            str4 = null;
        }
        return c0Var.a(str, str2, null, str3, str4, mapE);
    }

    @NotNull
    public final d0 a(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382149647")) {
            return (d0) iSurgeon.surgeon$dispatch("-1382149647", new Object[]{this, str, str2, str3, str4, map, str5});
        }
        kotlin.jvm.internal.i.f(str, "categoryRequest");
        kotlin.jvm.internal.i.f(map, "extraParams");
        LinkedHashMap linkedHashMapM = kotlin.collections.i0.m(g.a.a(str, str2, str3, str4), map);
        Map mapA = str5 != null ? com.alibaba.global.payment.cards.d.a("dayFloorFatigue", str5) : null;
        if (mapA == null) {
            mapA = kotlin.collections.i0.e();
        }
        return d(kotlin.collections.i0.m(linkedHashMapM, mapA));
    }

    @NotNull
    public final d0 c(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636074254")) {
            return (d0) iSurgeon.surgeon$dispatch("1636074254", new Object[]{this, Boolean.FALSE, str, str2});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map<String, String> mapA = m.a.a(InstrumentAPI.support(iSurgeon2, "288371746") ? ((Integer) iSurgeon2.surgeon$dispatch("288371746", new Object[]{this, Boolean.FALSE})).intValue() : 20, str);
        Map mapA2 = str2 != null ? com.alibaba.global.payment.cards.d.a("dayFloorFatigue", str2) : null;
        if (mapA2 == null) {
            mapA2 = kotlin.collections.i0.e();
        }
        return d(kotlin.collections.i0.m(mapA, mapA2));
    }

    public final d0 d(LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689685040")) {
            return (d0) iSurgeon.surgeon$dispatch("1689685040", new Object[]{this, linkedHashMap});
        }
        LinkedHashMap linkedHashMapM = kotlin.collections.i0.m((Map) this.a.invoke(), linkedHashMap);
        List<String> list = b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CharSequence charSequence = (CharSequence) linkedHashMapM.get((String) obj);
            if (charSequence == null || charSequence.length() == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ? new d0.b(linkedHashMapM) : new d0.a(arrayList);
    }
}
