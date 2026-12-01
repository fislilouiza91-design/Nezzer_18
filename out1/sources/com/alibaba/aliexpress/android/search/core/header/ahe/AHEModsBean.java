package com.alibaba.aliexpress.android.search.core.header.ahe;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/ahe/AHEModsBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Lcom/alibaba/fastjson/JSONObject;", "getData", "()Lcom/alibaba/fastjson/JSONObject;", "setData", "(Lcom/alibaba/fastjson/JSONObject;)V", "templateName", "Ljava/lang/String;", "getTemplateName", "setTemplateName", "(Ljava/lang/String;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEModsBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "ahe_mods";

    @Nullable
    private JSONObject data;

    @Nullable
    private String templateName;

    @Nullable
    public final JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185687737") ? (JSONObject) iSurgeon.surgeon$dispatch("185687737", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getTemplateName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "281330466") ? (String) iSurgeon.surgeon$dispatch("281330466", new Object[]{this}) : this.templateName;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1895821026") ? (String) iSurgeon.surgeon$dispatch("1895821026", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends w9.b> w9.a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599924494")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-1599924494", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", data);
        this.data = jSONObject;
        this.templateName = data.getString(AHEListBean.ORIGIN_ITEM_TYPE);
        d dVar = new d();
        dVar.P0(this);
        dVar.setOriginData(originData);
        dVar.setSearchResult(result);
        return dVar;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967336323")) {
            iSurgeon.surgeon$dispatch("1967336323", new Object[]{this, jSONObject});
        } else {
            this.data = jSONObject;
        }
    }

    public final void setTemplateName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529190908")) {
            iSurgeon.surgeon$dispatch("529190908", new Object[]{this, str});
        } else {
            this.templateName = str;
        }
    }
}
