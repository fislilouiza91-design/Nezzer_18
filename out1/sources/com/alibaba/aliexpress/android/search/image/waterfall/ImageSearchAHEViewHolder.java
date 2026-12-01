package com.alibaba.aliexpress.android.search.image.waterfall;

import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.holder.q;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v8.c;
import w8.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/waterfall/ImageSearchAHEViewHolder;", "Lcom/alibaba/aliexpress/android/search/core/ahe/holder/BaseAHEViewHolder;", "Lkotlin/l;", "destroy", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSearchAHEViewHolder extends BaseAHEViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7346t;

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void A0(@NotNull JSONObject jSONObject) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614968995")) {
            iSurgeon.surgeon$dispatch("-1614968995", new Object[]{this, jSONObject});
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
        y9.b<?> dataSource;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121454914")) {
            iSurgeon.surgeon$dispatch("1121454914", new Object[]{this, aHEListBean});
            return;
        }
        if (aHEListBean == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            a<?> aVarK0 = k0();
            if (aVarK0 != null && (searchResult = aVarK0.getSearchResult()) != null && (dataSource = searchResult.getDataSource()) != null) {
                String strK = dataSource.k(SearchPageParams.KEY_QUERY);
                i.e(strK, "query");
                map.put(SearchPageParams.KEY_QUERY, strK);
                String string = aHEListBean.getModel().getString("productId");
                JSONObject jSONObject2 = aHEListBean.getModel().getJSONObject("trace");
                if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("click")) != null) {
                    String string2 = jSONObject.getString("algo_pvid");
                    i.e(string2, "pvid");
                    map.put("pvid", string2);
                }
                if (aHEListBean.getModel().getJSONObject("p4p") != null) {
                    map.put("isAd", "true");
                }
                l9.a.a().b(n9.a.f14875c.a(CodeInputView.EMPTY_TEXT + string, map));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void W(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529027585")) {
            iSurgeon.surgeon$dispatch("-1529027585", new Object[]{this, qVar, jSONObject, jSONObject2});
            return;
        }
        v8.b bVar = v8.b.f16656a;
        a<?> aVarK0 = k0();
        bVar.e(qVar, jSONObject, jSONObject2, aVarK0 != null ? aVarK0.getSearchResult() : null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472920049")) {
            iSurgeon.surgeon$dispatch("472920049", new Object[]{this});
        } else {
            c.f16657a.b(g0());
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean m0(@NotNull a<?> aVar) {
        Boolean showFeedback;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406446116")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-406446116", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "item");
        b searchResult = aVar.getSearchResult();
        if ((searchResult != null ? searchResult.getShowFeedback() : null) == null) {
            this.f7346t = false;
        }
        b searchResult2 = aVar.getSearchResult();
        boolean zBooleanValue = (searchResult2 == null || (showFeedback = searchResult2.getShowFeedback()) == null) ? false : showFeedback.booleanValue();
        boolean z10 = this.f7346t != zBooleanValue;
        if (z10) {
            this.f7346t = zBooleanValue;
        }
        return z10;
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    @Nullable
    public final JSONObject u0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable AHEListBean aHEListBean, int i10, boolean z10, @NotNull ListStyle listStyle) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1934072872")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1934072872", new Object[]{this, baseAHEViewHolder, aHEListBean, Integer.valueOf(i10), Boolean.valueOf(z10), listStyle});
        }
        i.f(listStyle, "listStyle");
        System.currentTimeMillis();
        if (Z(aHEListBean)) {
            this.f7346t = false;
        }
        JSONObject jSONObjectU0 = super.u0(baseAHEViewHolder, aHEListBean, i10, z10, listStyle);
        if ((aHEListBean == null || aHEListBean.getImageSearchRealPos() != -1) && jSONObjectU0 != null && (jSONObject = jSONObjectU0.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) != null) {
            jSONObject.put("index", (Object) (aHEListBean != null ? Integer.valueOf(aHEListBean.getImageSearchRealPos()) : null));
        }
        return jSONObjectU0;
    }
}
