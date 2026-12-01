package com.alibaba.aliexpress.android.search.core.header.sortbar;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h9.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0001%B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/sortbar/SortBarBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "resourceV2", "Lcom/alibaba/fastjson/JSONObject;", "getResourceV2", "()Lcom/alibaba/fastjson/JSONObject;", "setResourceV2", "(Lcom/alibaba/fastjson/JSONObject;)V", CodeInputView.EMPTY_TEXT, "hasRapidFilter", "Z", "getHasRapidFilter", "()Z", "setHasRapidFilter", "(Z)V", CodeInputView.EMPTY_TEXT, "aiIconWidth", "I", "getAiIconWidth", "()I", "setAiIconWidth", "(I)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SortBarBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "nt_mainsearch_sortbar_v2";
    private int aiIconWidth;
    private boolean hasRapidFilter;

    @Nullable
    private JSONObject resourceV2;

    public final int getAiIconWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-66194920") ? ((Integer) iSurgeon.surgeon$dispatch("-66194920", new Object[]{this})).intValue() : this.aiIconWidth;
    }

    public final boolean getHasRapidFilter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-99533270") ? ((Boolean) iSurgeon.surgeon$dispatch("-99533270", new Object[]{this})).booleanValue() : this.hasRapidFilter;
    }

    @Nullable
    public final JSONObject getResourceV2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1652040138") ? (JSONObject) iSurgeon.surgeon$dispatch("-1652040138", new Object[]{this}) : this.resourceV2;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1419121723") ? (String) iSurgeon.surgeon$dispatch("-1419121723", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243593041")) {
            return (a) iSurgeon.surgeon$dispatch("-1243593041", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        this.resourceV2 = data;
        JSONObject jSONObject = originData.getJSONObject("mods");
        if ((jSONObject != null ? jSONObject.getJSONObject("searchRapidFilters") : null) != null) {
            this.hasRapidFilter = true;
        }
        la.a aVar2 = result instanceof la.a ? (la.a) result : null;
        if (aVar2 == null || !aVar2.c()) {
            d dVar = new d();
            dVar.N0(this);
            aVar = dVar;
        } else {
            i9.a aVar3 = new i9.a();
            aVar3.N0(this);
            aVar = aVar3;
        }
        aVar.setOriginData(originData);
        aVar.setSearchResult(result);
        return aVar;
    }

    public final void setAiIconWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131979022")) {
            iSurgeon.surgeon$dispatch("-1131979022", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.aiIconWidth = i10;
        }
    }

    public final void setHasRapidFilter(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549274758")) {
            iSurgeon.surgeon$dispatch("-549274758", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.hasRapidFilter = z10;
        }
    }

    public final void setResourceV2(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828627110")) {
            iSurgeon.surgeon$dispatch("1828627110", new Object[]{this, jSONObject});
        } else {
            this.resourceV2 = jSONObject;
        }
    }
}
