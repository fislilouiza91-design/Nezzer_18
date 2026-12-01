package com.alibaba.aliexpress.android.search.core.ahe.rcmd;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.holder.f;
import com.alibaba.aliexpress.android.search.core.ahe.holder.p;
import com.alibaba.aliexpress.android.search.core.ahe.holder.q;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.service.utils.a;
import com.taobao.orange.OrangeConfig;
import ia.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import nt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v8.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/rcmd/RcmdAHEViewHolder;", "Lcom/alibaba/aliexpress/android/search/core/ahe/holder/BaseAHEViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class RcmdAHEViewHolder extends BaseAHEViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final p f6935t;

    public RcmdAHEViewHolder(@NotNull FrameLayout frameLayout, @Nullable c cVar) {
        super(frameLayout);
        a.a(h0(), 3.0f);
        this.f6935t = new p();
        E0(cVar);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public void A0(@NotNull JSONObject jSONObject) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82884084")) {
            iSurgeon.surgeon$dispatch("-82884084", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "extraStatus");
        super.A0(jSONObject);
        try {
            PageFlashCenter.a aVar = PageFlashCenter.j;
            if (aVar.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, "rec", false)) {
                aVar.a().w(jSONObject);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void L0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54291031")) {
            iSurgeon.surgeon$dispatch("-54291031", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObjectU0 = u0(this, d0(), getSectionPosition(), false, ListStyle.WATERFALL);
        if (jSONObjectU0 != null) {
            Context contextH0 = h0();
            x0 x0VarA0 = a0();
            ViewGroup viewGroupL0 = l0();
            AHEListBean aHEListBeanD0 = d0();
            w8.a<?> aVarK0 = k0();
            this.f6935t.k(contextH0, jSONObject, jSONObjectU0, x0VarA0, viewGroupL0, aHEListBeanD0, aVarK0 != null ? aVarK0.getUserContext() : null);
        }
    }

    public final void M0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108866989")) {
            iSurgeon.surgeon$dispatch("-2108866989", new Object[]{this});
        } else {
            this.f6935t.j(l0());
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void W(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921083664")) {
            iSurgeon.surgeon$dispatch("-921083664", new Object[]{this, qVar, jSONObject, jSONObject2});
            return;
        }
        b bVar = b.f16656a;
        w8.a<?> aVarK0 = k0();
        w9.b bVarO0 = aVarK0 != null ? aVarK0.O0() : null;
        bVar.f(jSONObject, jSONObject2, bVarO0 instanceof d ? (d) bVarO0 : null);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    @Nullable
    public final Float b0(@Nullable JSONObject jSONObject) {
        w9.b bVarO0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969563513")) {
            return (Float) iSurgeon.surgeon$dispatch("1969563513", new Object[]{this, jSONObject});
        }
        ka.c cVar = ka.c.f14400a;
        w8.a<?> aVarK0 = k0();
        return cVar.i((aVarK0 == null || (bVarO0 = aVarK0.O0()) == null) ? null : bVarO0.getBizType()) ? Float.valueOf(cVar.c()) : super.b0(jSONObject);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final int c0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable RecyclerView recyclerView, @Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357601063")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1357601063", new Object[]{this, baseAHEViewHolder, recyclerView, aHEListBean})).intValue();
        }
        f fVar = f.f6870a;
        Context context = l0().getContext();
        w8.a<?> aVarK0 = k0();
        return fVar.b(context, aVarK0 != null ? aVarK0.O0() : null, recyclerView, baseAHEViewHolder.itemView, n0(aHEListBean));
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void onVisibleChanged(boolean z10) {
        w8.a<?> aVarK0;
        l<rb.d, kotlin.l> format;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525890233")) {
            iSurgeon.surgeon$dispatch("-525890233", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.onVisibleChanged(z10);
        if (!z10 || (aVarK0 = k0()) == null || (format = aVarK0.getFormat()) == null) {
            return;
        }
        format.invoke(new rb.d(SearchEventType.RCMD_AHE_VIEW_SHOW, null, null, new Object[0], 6));
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean r0() {
        w9.b bVarO0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758553200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-758553200", new Object[]{this})).booleanValue();
        }
        za.a aVar = za.a.f17434a;
        w8.a<?> aVarK0 = k0();
        if (aVar.l((aVarK0 == null || (bVarO0 = aVarK0.O0()) == null) ? null : bVarO0.getBizType())) {
            return true;
        }
        return super.r0();
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public void t0(@NotNull Context context, int i10, @NotNull w8.a<?> aVar) {
        RcmdAHEViewHolder rcmdAHEViewHolder;
        w8.a<?> aVarK0;
        l<rb.d, kotlin.l> format;
        w9.b bVarO0;
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534994116")) {
            iSurgeon.surgeon$dispatch("-534994116", new Object[]{this, context, Integer.valueOf(i10), aVar});
            return;
        }
        i.f(context, "context");
        i.f(aVar, "item");
        try {
            super.t0(context, i10, aVar);
            AHEListBean aHEListBeanN0 = aVar.N0();
            String bizType = null;
            Object obj = (aHEListBeanN0 == null || (mExtraObj = aHEListBeanN0.getMExtraObj()) == null) ? null : mExtraObj.get("i2qInfo");
            try {
                if (obj instanceof JSONObject) {
                    rcmdAHEViewHolder = this;
                    JSONObject jSONObjectU0 = rcmdAHEViewHolder.u0(this, aVar.N0(), getSectionPosition(), false, ListStyle.WATERFALL);
                    p pVar = rcmdAHEViewHolder.f6935t;
                    Context contextH0 = rcmdAHEViewHolder.h0();
                    JSONObject jSONObject = (JSONObject) obj;
                    i.c(jSONObjectU0);
                    x0 x0VarA0 = rcmdAHEViewHolder.a0();
                    ViewGroup viewGroupL0 = rcmdAHEViewHolder.l0();
                    AHEListBean aHEListBeanD0 = rcmdAHEViewHolder.d0();
                    w8.a<?> aVarK1 = rcmdAHEViewHolder.k0();
                    pVar.k(contextH0, jSONObject, jSONObjectU0, x0VarA0, viewGroupL0, aHEListBeanD0, aVarK1 != null ? aVarK1.getUserContext() : null);
                } else {
                    rcmdAHEViewHolder = this;
                    rcmdAHEViewHolder.f6935t.j(rcmdAHEViewHolder.l0());
                }
                ka.c cVar = ka.c.f14400a;
                w8.a<?> aVarK2 = rcmdAHEViewHolder.k0();
                if (aVarK2 != null && (bVarO0 = aVarK2.O0()) != null) {
                    bizType = bVarO0.getBizType();
                }
                if (!cVar.i(bizType) || (aVarK0 = rcmdAHEViewHolder.k0()) == null || (format = aVarK0.getFormat()) == null) {
                    return;
                }
                format.invoke(new rb.d(SearchEventType.RCMD_REQUEST_NEXT_PAGE_FOR_KR, Integer.valueOf(i10), null, new Object[0], 4));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    @Nullable
    public JSONObject u0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable AHEListBean aHEListBean, int i10, boolean z10, @NotNull ListStyle listStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480815465")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-480815465", new Object[]{this, baseAHEViewHolder, aHEListBean, Integer.valueOf(i10), Boolean.valueOf(z10), listStyle});
        }
        i.f(listStyle, "listStyle");
        return super.u0(baseAHEViewHolder, aHEListBean, i10, z10, listStyle);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public void w0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956001623")) {
            iSurgeon.surgeon$dispatch("-1956001623", new Object[]{this, jSONObject});
        } else {
            super.w0(jSONObject);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void z0(@Nullable HashMap map) {
        r8.a aVarH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137742306")) {
            iSurgeon.surgeon$dispatch("-1137742306", new Object[]{this, map});
            return;
        }
        super.z0(map);
        w8.a<?> aVarK0 = k0();
        w9.b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
        d dVar = searchResult instanceof d ? (d) searchResult : null;
        if (dVar == null || (aVarH = dVar.h()) == null) {
            return;
        }
        aVarH.b(l0());
    }
}
