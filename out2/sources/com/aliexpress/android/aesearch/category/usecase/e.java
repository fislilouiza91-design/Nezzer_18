package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.CategoryContentModule;
import com.aliexpress.android.aesearch.srp.module.buildin.FilterSearchRapidProperty;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Deprecated
    @NotNull
    public static final Set<String> b = kotlin.collections.o.A(new String[]{"category_tab_click", "category_filter_show_panel", FilterSearchRapidProperty.ACTION_REFRESH, FilterSearchRapidProperty.ACTION_CLOSE, FilterSearchRapidProperty.ACTION_JUMP_LINK, "search_show_pop_window", "search_close_pop_window", "search_dsa_refresh_list", "refreshWhenNextPageAppear"});

    @NotNull
    public final com.aliexpress.android.aesearch.category.module.content.c a;

    public e(@NotNull com.aliexpress.android.aesearch.category.module.content.c cVar) {
        this.a = cVar;
    }

    public final boolean a(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082110531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2082110531", new Object[]{this, str, jSONObject})).booleanValue();
        }
        if (str == null || str.length() == 0 || !b.contains(str)) {
            return false;
        }
        CategoryContentModule.m((CategoryContentModule) this.a.a, str, jSONObject);
        return true;
    }
}
