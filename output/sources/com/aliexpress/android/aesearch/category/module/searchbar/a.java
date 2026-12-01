package com.aliexpress.android.aesearch.category.module.searchbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f18427a = new a();

    @NotNull
    public final Pair<Integer, Integer> a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927376916")) {
            return (Pair) iSurgeon.surgeon$dispatch("-927376916", new Object[]{this, Boolean.valueOf(z12)});
        }
        return z12 ? new Pair<>(8, 12) : new Pair<>(12, 8);
    }

    @NotNull
    public final SearchBarOptions b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439611208")) {
            return (SearchBarOptions) iSurgeon.surgeon$dispatch("-439611208", new Object[]{this, Boolean.valueOf(z12)});
        }
        return new SearchBarOptions(null, z12 ? "Page_Category_ViewMore" : "Page_Category", "a1z65.category.searchbar.0", "category_top", z12 ? "category_searchbar" : "category_searchbar_horizon", "categorySearch", z12, true, null, 59073);
    }
}
