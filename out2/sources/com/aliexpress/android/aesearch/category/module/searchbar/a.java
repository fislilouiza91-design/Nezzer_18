package com.aliexpress.android.aesearch.category.module.searchbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final Pair<Integer, Integer> a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927376916")) {
            return (Pair) iSurgeon.surgeon$dispatch("-927376916", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? new Pair<>(8, 12) : new Pair<>(12, 8);
    }

    @NotNull
    public final SearchBarOptions b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439611208")) {
            return (SearchBarOptions) iSurgeon.surgeon$dispatch("-439611208", new Object[]{this, Boolean.valueOf(z)});
        }
        return new SearchBarOptions(null, z ? "Page_Category_ViewMore" : "Page_Category", "a1z65.category.searchbar.0", "category_top", z ? "category_searchbar" : "category_searchbar_horizon", "categorySearch", z, true, null, 59073);
    }
}
