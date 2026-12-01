package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.FilterSearchRapidProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements com.aliexpress.android.aesearch.category.module.content.floor.filter.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CategoryContentModule a;

    public d(CategoryContentModule categoryContentModule) {
        this.a = categoryContentModule;
    }

    @Override // com.aliexpress.android.aesearch.category.module.content.floor.filter.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794307293")) {
            iSurgeon.surgeon$dispatch("794307293", new Object[]{this});
        } else {
            this.a.i(null, FilterSearchRapidProperty.ACTION_CLOSE);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.module.content.floor.filter.c
    public final void b(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832227466")) {
            iSurgeon.surgeon$dispatch("-1832227466", new Object[]{this, jSONObject});
        } else {
            this.a.i(jSONObject, "category_filter_show_panel");
        }
    }
}
