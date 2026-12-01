package com.alibaba.aliexpress.android.search.core.ahe.category;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.taobao.orange.OrangeConfig;
import ia.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w8.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/category/CategoryAHEViewHolder;", "Lcom/alibaba/aliexpress/android/search/core/ahe/rcmd/RcmdAHEViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CategoryAHEViewHolder extends RcmdAHEViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder, com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void A0(@NotNull JSONObject jSONObject) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331325236")) {
            iSurgeon.surgeon$dispatch("-331325236", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "extraStatus");
        super.A0(jSONObject);
        try {
            PageFlashCenter.a aVar = PageFlashCenter.j;
            if (aVar.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, "rec", false)) {
                aVar.a().w(jSONObject);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void F0(@Nullable AHEListBean aHEListBean) {
        b searchResult;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        int itemCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173240883")) {
            iSurgeon.surgeon$dispatch("1173240883", new Object[]{this, aHEListBean});
            return;
        }
        super.F0(aHEListBean);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "893536498")) {
            iSurgeon2.surgeon$dispatch("893536498", new Object[]{this});
            return;
        }
        try {
            int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            a<?> aVarK0 = k0();
            if (aVarK0 != null && (searchResult = aVarK0.getSearchResult()) != null && (recyclerView = searchResult.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                itemCount = adapter.getItemCount();
            }
            if (absoluteAdapterPosition == itemCount - 2) {
                r9.b.f15631a.c();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder, com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void t0(@NotNull Context context, int i10, @NotNull a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029454460")) {
            iSurgeon.surgeon$dispatch("2029454460", new Object[]{this, context, Integer.valueOf(i10), aVar});
            return;
        }
        i.f(context, "context");
        i.f(aVar, "item");
        if (i10 < 4) {
            a<?> aVarK0 = k0();
            b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
            d dVar = searchResult instanceof d ? (d) searchResult : null;
            if (dVar != null && dVar.j()) {
                za.b.f17439a.f();
            }
        }
        super.t0(context, i10, aVar);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder, com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    @Nullable
    public final JSONObject u0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable AHEListBean aHEListBean, int i10, boolean z10, @NotNull ListStyle listStyle) {
        b bVarO0;
        y9.b<?> dataSource;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761455273")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-761455273", new Object[]{this, baseAHEViewHolder, aHEListBean, Integer.valueOf(i10), Boolean.valueOf(z10), listStyle});
        }
        i.f(listStyle, "listStyle");
        JSONObject jSONObjectU0 = super.u0(baseAHEViewHolder, aHEListBean, i10, z10, listStyle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-628563689")) {
            iSurgeon2.surgeon$dispatch("-628563689", new Object[]{this, jSONObjectU0});
            return jSONObjectU0;
        }
        a<?> aVarK0 = k0();
        if (aVarK0 != null && (bVarO0 = aVarK0.O0()) != null && (dataSource = bVarO0.getDataSource()) != null) {
            if (dataSource.f17261l) {
                JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("performanceStrategy4APM", "1");
                if (jSONObjectU0 != null && (jSONObject2 = jSONObjectU0.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) != null) {
                    jSONObject2.put("transform", (Object) jSONObjectA);
                    return jSONObjectU0;
                }
            } else if (jSONObjectU0 != null && (jSONObject = jSONObjectU0.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) != null) {
                jSONObject.remove("transform");
            }
        }
        return jSONObjectU0;
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder, com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void w0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257257449")) {
            iSurgeon.surgeon$dispatch("1257257449", new Object[]{this, jSONObject});
            return;
        }
        super.w0(jSONObject);
        r9.a.f15626a.b();
        r9.b.a();
    }
}
