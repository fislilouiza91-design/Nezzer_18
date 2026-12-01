package com.alibaba.aliexpress.android.search.core.header.rapid;

import com.ahe.android.hybridengine.expression.parser.AHEArraySortDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 *2\u00020\u0001:\u0001+B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0011\u001a\u00020\u0010\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#¨\u0006,"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid/SrpRapidFilterBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", AHEScrollableLayout.MSG_PROPERTY_data, "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;", "getFilterResource", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "originData", "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "resource", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;", "getResource", "()Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;", "setResource", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;)V", "tItemType", "Ljava/lang/String;", "getTItemType", "setTItemType", "(Ljava/lang/String;)V", "trace", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "utLogMap", "getUtLogMap", "setUtLogMap", "searchUrlParams", "getSearchUrlParams", "setSearchUrlParams", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSrpRapidFilterBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrpRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid/SrpRapidFilterBean\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1855#2:347\n1855#2,2:348\n1856#2:350\n*S KotlinDebug\n*F\n+ 1 SrpRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid/SrpRapidFilterBean\n*L\n138#1:347\n153#1:348,2\n138#1:350\n*E\n"})
public final class SrpRapidFilterBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String TYPE_NAME = "nt_rapid_filters";

    @Nullable
    private FilterResource resource;

    @Nullable
    private JSONObject searchUrlParams;

    @Nullable
    private String tItemType;

    @Nullable
    private JSONObject trace;

    @Nullable
    private JSONObject utLogMap;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.header.rapid.SrpRapidFilterBean$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    private final FilterResource getFilterResource(JSONObject data) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115012022")) {
            return (FilterResource) iSurgeon.surgeon$dispatch("-115012022", new Object[]{this, data});
        }
        FilterResource filterResource = new FilterResource();
        filterResource.setPageInfo(data.getJSONObject("pageInfo"));
        filterResource.setTrace(data.getJSONObject("trace"));
        filterResource.setStyle(data.getJSONObject("style"));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = data.getJSONArray("content");
        if (jSONArray != null) {
            for (Object obj : jSONArray) {
                if (obj instanceof JSONObject) {
                    FilterDTO filterDTO = new FilterDTO();
                    JSONObject jSONObject2 = (JSONObject) obj;
                    filterDTO.setRapidTiling(jSONObject2.getString("rapidTiling"));
                    filterDTO.setRefineTiling(jSONObject2.getString("refineTiling"));
                    filterDTO.setMulti(jSONObject2.getString("isMulti"));
                    filterDTO.setExistSelectedValue(jSONObject2.getString("existSelectedValue"));
                    filterDTO.setTItemType(jSONObject2.getString("tItemType"));
                    filterDTO.setType(jSONObject2.getString("type"));
                    filterDTO.setParamName(jSONObject2.getString("paramName"));
                    filterDTO.setParamType(jSONObject2.getString("paramType"));
                    filterDTO.setTitle(jSONObject2.getString("title"));
                    filterDTO.setTrace(jSONObject2.getJSONObject("trace"));
                    filterDTO.setAttributeId(jSONObject2.getString("attributeId"));
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
                    if (jSONArray2 != null) {
                        for (Object obj2 : jSONArray2) {
                            if (obj2 instanceof JSONObject) {
                                FilterItemDTO filterItemDTO = new FilterItemDTO();
                                JSONObject jSONObject3 = (JSONObject) obj2;
                                filterItemDTO.setDisplayType(jSONObject3.getString("displayType"));
                                filterItemDTO.setSelectedValue(jSONObject3.getString("selectedValue"));
                                filterItemDTO.setSelected(jSONObject3.getString(AHETabItemWidgetNode.TYPE_SELECTED));
                                filterItemDTO.setText(jSONObject3.getString("text"));
                                filterItemDTO.setDesc(jSONObject3.getString(AHEArraySortDataParser.DESC));
                                filterItemDTO.setImageUrl(jSONObject3.getString("imageUrl"));
                                filterItemDTO.setImageHeight(jSONObject3.getString("imageHeight"));
                                filterItemDTO.setImageUrlSelected(jSONObject3.getString("imageUrlSelected"));
                                filterItemDTO.setImageWidth(jSONObject3.getString("imageWidth"));
                                filterItemDTO.setToastDisplayTimes(jSONObject3.getString("toastDisplayTimes"));
                                filterItemDTO.setFilterKey(jSONObject3.getString("filterKey"));
                                filterItemDTO.setDisplayTime(jSONObject3.getString("displayTime"));
                                filterItemDTO.setTrace(jSONObject3.getJSONObject("trace"));
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("trace");
                                filterItemDTO.setTermId((jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("utLogMap")) == null) ? null : jSONObject.getString("term_id"));
                                filterItemDTO.setSearchUrlParams(jSONObject3.getJSONObject("searchUrlParams"));
                                arrayList2.add(filterItemDTO);
                            }
                        }
                    }
                    filterDTO.setContent(arrayList2);
                    arrayList.add(filterDTO);
                }
            }
        }
        filterResource.setContent(arrayList);
        return filterResource;
    }

    @Nullable
    public final FilterResource getResource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-143165524") ? (FilterResource) iSurgeon.surgeon$dispatch("-143165524", new Object[]{this}) : this.resource;
    }

    @Nullable
    public final JSONObject getSearchUrlParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-978493652") ? (JSONObject) iSurgeon.surgeon$dispatch("-978493652", new Object[]{this}) : this.searchUrlParams;
    }

    @Nullable
    public final String getTItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "308846472") ? (String) iSurgeon.surgeon$dispatch("308846472", new Object[]{this}) : this.tItemType;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-622978316") ? (JSONObject) iSurgeon.surgeon$dispatch("-622978316", new Object[]{this}) : this.trace;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74462220") ? (String) iSurgeon.surgeon$dispatch("-74462220", new Object[]{this}) : "nt_rapid_filters";
    }

    @Nullable
    public final JSONObject getUtLogMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1327043078") ? (JSONObject) iSurgeon.surgeon$dispatch("-1327043078", new Object[]{this}) : this.utLogMap;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022856608")) {
            return (a) iSurgeon.surgeon$dispatch("1022856608", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        try {
            obj = Result.constructor-impl(getFilterResource(data));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        FilterResource filterResource = (FilterResource) obj;
        this.resource = filterResource;
        if (filterResource != null) {
            filterResource.setContentJSON(data.getJSONArray("content"));
        }
        JSONObject jSONObject = data.getJSONObject("style");
        String string = jSONObject != null ? jSONObject.getString("version") : null;
        JSONObject jSONObject2 = data.getJSONObject("style");
        this.tItemType = jSONObject2 != null ? jSONObject2.getString("tItemType") : null;
        JSONObject jSONObject3 = data.getJSONObject("trace");
        this.trace = jSONObject3;
        this.utLogMap = jSONObject3 != null ? jSONObject3.getJSONObject("utLogMap") : null;
        this.searchUrlParams = data.getJSONObject("searchUrlParams");
        if (i.a(string, "v2")) {
            com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar = new com.alibaba.aliexpress.android.search.core.header.rapid_v2.b();
            bVar.setOriginData(originData);
            bVar.setSearchResult(result);
            bVar.O0(this);
            return bVar;
        }
        f9.a aVar = new f9.a();
        aVar.setOriginData(originData);
        aVar.setSearchResult(result);
        aVar.N0(this);
        return aVar;
    }

    public final void setResource(@Nullable FilterResource filterResource) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482226672")) {
            iSurgeon.surgeon$dispatch("1482226672", new Object[]{this, filterResource});
        } else {
            this.resource = filterResource;
        }
    }

    public final void setSearchUrlParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006976552")) {
            iSurgeon.surgeon$dispatch("-2006976552", new Object[]{this, jSONObject});
        } else {
            this.searchUrlParams = jSONObject;
        }
    }

    public final void setTItemType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980898834")) {
            iSurgeon.surgeon$dispatch("-980898834", new Object[]{this, str});
        } else {
            this.tItemType = str;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51492368")) {
            iSurgeon.surgeon$dispatch("51492368", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }

    public final void setUtLogMap(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1288183394")) {
            iSurgeon.surgeon$dispatch("1288183394", new Object[]{this, jSONObject});
        } else {
            this.utLogMap = jSONObject;
        }
    }
}
