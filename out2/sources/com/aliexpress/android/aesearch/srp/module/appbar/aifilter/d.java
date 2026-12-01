package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final Map a(String str, String str2, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1869123848") ? (Map) iSurgeon.surgeon$dispatch("1869123848", new Object[]{str, str2, map}) : i0.i(new Pair[]{new Pair("source", str), new Pair("style", "0"), new Pair("search_guide", str2), new Pair("utLogMap", JSON.toJSONString(map))});
    }

    public static final Map b(String str, int i, Map map, boolean z, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691391459")) {
            return (Map) iSurgeon.surgeon$dispatch("-1691391459", new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z), str2, map});
        }
        return i0.i(new Pair[]{new Pair("search_guide", str2), new Pair("display_keyword", str), new Pair("position", String.valueOf(i)), new Pair("style", "0"), new Pair("utLogMap", JSON.toJSONString(map)), new Pair("selectedStatus", z ? "0" : "1")});
    }

    public static final Map c(String str, int i, Map map, boolean z, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266197669")) {
            return (Map) iSurgeon.surgeon$dispatch("-1266197669", new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z), str2, map});
        }
        return i0.i(new Pair[]{new Pair("search_guide", str2), new Pair("display_keyword", str), new Pair("position", String.valueOf(i)), new Pair("style", "0"), new Pair("utLogMap", JSON.toJSONString(map)), new Pair("selectedStatus", z ? "0" : "1")});
    }

    public static final Map d(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384562332")) {
            return (Map) iSurgeon.surgeon$dispatch("-384562332", new Object[]{map, map2});
        }
        return (map2 == null || map2.isEmpty()) ? map : i0.m(map, map2);
    }
}
