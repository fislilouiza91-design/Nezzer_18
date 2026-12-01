package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$3;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends st.a<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    @NotNull
    public final kv1.a<String> b;

    @NotNull
    public final q<String, String, JSONObject, l> c;

    @Nullable
    public CategoryFilterFloorHolder d;

    public d(c cVar, CategoryFeedFragment$registerDelegates$3 categoryFeedFragment$registerDelegates$3) {
        CategoryFilterFloorDelegate$1 categoryFilterFloorDelegate$1 = new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.filter.CategoryFilterFloorDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "898181059") ? (String) iSurgeon.surgeon$dispatch("898181059", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
            }
        };
        i.f(categoryFilterFloorDelegate$1, "categoryIdProvider");
        this.a = cVar;
        this.b = categoryFilterFloorDelegate$1;
        this.c = categoryFeedFragment$registerDelegates$3;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<e> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457370459")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-457370459", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559260, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        CategoryFilterFloorHolder categoryFilterFloorHolder = new CategoryFilterFloorHolder(viewB, this.a, this.b, this.c);
        this.d = categoryFilterFloorHolder;
        return categoryFilterFloorHolder;
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362662046")) {
            iSurgeon.surgeon$dispatch("1362662046", new Object[]{this});
            return;
        }
        CategoryFilterFloorHolder categoryFilterFloorHolder = this.d;
        if (categoryFilterFloorHolder != null) {
            categoryFilterFloorHolder.S();
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616354099")) {
            iSurgeon.surgeon$dispatch("1616354099", new Object[]{this});
            return;
        }
        CategoryFilterFloorHolder categoryFilterFloorHolder = this.d;
        if (categoryFilterFloorHolder != null) {
            categoryFilterFloorHolder.T();
        }
    }
}
