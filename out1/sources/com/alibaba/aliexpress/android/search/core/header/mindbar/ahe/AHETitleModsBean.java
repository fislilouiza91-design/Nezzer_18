package com.alibaba.aliexpress.android.search.core.header.mindbar.ahe;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\u001fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHETitleModsBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Ll8/a;", "searchAdapter", "Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;", "templateItem", "onCacheParse", "(Lcom/alibaba/fastjson/JSONObject;Ll8/a;Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;)Lw9/a;", "Lcom/alibaba/fastjson/JSONObject;", "getData", "()Lcom/alibaba/fastjson/JSONObject;", "setData", "(Lcom/alibaba/fastjson/JSONObject;)V", "dataString", "Ljava/lang/String;", "getDataString", "setDataString", "(Ljava/lang/String;)V", "templateName", "getTemplateName", "setTemplateName", "Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;", "getTemplateItem", "()Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;", "setTemplateItem", "(Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHETitleModsBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "ahe_title_mods";

    @Nullable
    private JSONObject data;

    @Nullable
    private String dataString;

    @Nullable
    private AHECustomTemplateItem templateItem;

    @Nullable
    private String templateName;

    @Nullable
    public final JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337965466") ? (JSONObject) iSurgeon.surgeon$dispatch("337965466", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getDataString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1312378153") ? (String) iSurgeon.surgeon$dispatch("-1312378153", new Object[]{this}) : this.dataString;
    }

    @Nullable
    public final AHECustomTemplateItem getTemplateItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1694424664") ? (AHECustomTemplateItem) iSurgeon.surgeon$dispatch("-1694424664", new Object[]{this}) : this.templateItem;
    }

    @Nullable
    public final String getTemplateName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2008794271") ? (String) iSurgeon.surgeon$dispatch("-2008794271", new Object[]{this}) : this.templateName;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548708703") ? (String) iSurgeon.surgeon$dispatch("-548708703", new Object[]{this}) : TYPE_NAME;
    }

    @NotNull
    public final a onCacheParse(@NotNull JSONObject data, @Nullable l8.a searchAdapter, @Nullable AHECustomTemplateItem templateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291249054")) {
            return (a) iSurgeon.surgeon$dispatch("-1291249054", new Object[]{this, data, searchAdapter, templateItem});
        }
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        this.data = data;
        this.dataString = data.toJSONString();
        this.templateName = templateItem != null ? templateItem.getTemplateName() : null;
        e9.a aVar = new e9.a();
        aVar.O0(this);
        aVar.setViewAdapter(searchAdapter);
        if (templateItem != null) {
            this.templateItem = templateItem;
        }
        return aVar;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42496941")) {
            return (a) iSurgeon.surgeon$dispatch("-42496941", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", data);
        this.data = jSONObject;
        this.templateName = data.getString(AHEListBean.ORIGIN_ITEM_TYPE);
        e9.a aVar = new e9.a();
        aVar.O0(this);
        aVar.setOriginData(originData);
        aVar.setSearchResult(result);
        b searchResult = aVar.getSearchResult();
        AHETemplateItem aHETemplateItem = (searchResult == null || (aheTemplateMap = searchResult.getAheTemplateMap()) == null) ? null : aheTemplateMap.get(this.templateName);
        if (aHETemplateItem != null) {
            this.templateItem = new AHECustomTemplateItem(this.templateName, aHETemplateItem.version, aHETemplateItem.templateUrl, null, 8, null);
        }
        return aVar;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1901988670")) {
            iSurgeon.surgeon$dispatch("-1901988670", new Object[]{this, jSONObject});
        } else {
            this.data = jSONObject;
        }
    }

    public final void setDataString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156066791")) {
            iSurgeon.surgeon$dispatch("156066791", new Object[]{this, str});
        } else {
            this.dataString = str;
        }
    }

    public final void setTemplateItem(@Nullable AHECustomTemplateItem aHECustomTemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989814922")) {
            iSurgeon.surgeon$dispatch("-989814922", new Object[]{this, aHECustomTemplateItem});
        } else {
            this.templateItem = aHECustomTemplateItem;
        }
    }

    public final void setTemplateName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745199203")) {
            iSurgeon.surgeon$dispatch("-1745199203", new Object[]{this, str});
        } else {
            this.templateName = str;
        }
    }
}
