package com.aliexpress.android.aesearch.srp.share.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final String a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458714989")) {
            return (String) iSurgeon.surgeon$dispatch("458714989", new Object[]{this, str, str2});
        }
        return str2.length() > 0 ? com.aliexpress.framework.base.a.a(str, "_shop_", str2) : str;
    }

    public final void b(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503016173")) {
            iSurgeon.surgeon$dispatch("503016173", new Object[]{this, str, str2, str3});
            return;
        }
        i.f(str, "keyword");
        i.f(str2, "sellerId");
        i.f(str3, "osf");
        String strA = ky.c.a(str);
        if (w.E(strA)) {
            strA = null;
        }
        if (strA == null) {
            return;
        }
        String strA2 = a("CACHE_RECENTLY_SEARCH", str2);
        String strA3 = a("CACHE_RECENTLY_SEARCH_FOR_SEARCH", str2);
        ib0.a.c().y(strA2, strA, i0.g(new Pair[]{new Pair(strA, strA)}));
        HashMap mapG = i0.g(new Pair[]{new Pair(strA, strA), new Pair("query", strA)});
        if (str3.length() > 0) {
            mapG.put("osf", str3);
        }
        ib0.a.c().y(strA3, strA, mapG);
    }
}
