package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final m a = new m();

    @NotNull
    public final Map<String, String> a(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480541481")) {
            return (Map) iSurgeon.surgeon$dispatch("-1480541481", new Object[]{this, Integer.valueOf(i), str});
        }
        LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{new Pair("categoryRequest", "categoryPageFountain"), new Pair("searchBizScene", "openSearch"), new Pair("pageSize", String.valueOf(i)), new Pair("supportNJ", "true"), new Pair("style", "gallery")});
        if (str != null && str.length() != 0) {
            linkedHashMapK.put("osf", str);
        }
        return linkedHashMapK;
    }
}
