package com.alibaba.aliexpress.android.search.image.rapid;

import com.ahe.android.hybridengine.expression.parser.AHEArraySortDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0011\u001a\u00020\u0010\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u0006'"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", AHEScrollableLayout.MSG_PROPERTY_data, "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;", "parseFilterResource", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "originData", "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "resource", "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;", "getResource", "()Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;", "setResource", "(Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;)V", "trace", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "utLogMap", "getUtLogMap", "setUtLogMap", "searchUrlParams", "getSearchUrlParams", "setSearchUrlParams", "Companion", "a", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchRapidFilterBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterBean\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1855#2:180\n1855#2,2:181\n1856#2:183\n*S KotlinDebug\n*F\n+ 1 ImageSearchRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterBean\n*L\n73#1:180\n89#1:181,2\n73#1:183\n*E\n"})
public final class ImageSearchRapidFilterBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String TYPE_NAME = "nt_rapid_filters";

    @Nullable
    private ImageSearchRapidFilterResource resource;

    @Nullable
    private JSONObject searchUrlParams;

    @Nullable
    private JSONObject trace;

    @Nullable
    private JSONObject utLogMap;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidFilterBean$a, reason: from kotlin metadata */
    @SourceDebugExtension({"SMAP\nImageSearchRapidFilterBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterBean$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final JSONObject a(@Nullable ImageSearchRapidFilterBean imageSearchRapidFilterBean, @Nullable ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "203863000")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("203863000", new Object[]{this, imageSearchRapidFilterBean, imageSearchRapidFilterItemDTO});
            }
            JSONObject jSONObject = null;
            if (imageSearchRapidFilterBean != null) {
                JSONObject utLogMap = imageSearchRapidFilterBean.getUtLogMap();
                String string = utLogMap != null ? utLogMap.getString("type") : null;
                if (i.a(string, Constants.DefType.DEF_TYPE_ATTR) || i.a(string, "cate")) {
                    JSONObject utLogMap2 = imageSearchRapidFilterBean.getUtLogMap();
                    String string2 = utLogMap2 != null ? utLogMap2.getString("mod_name") : null;
                    String termId = imageSearchRapidFilterItemDTO.getTermId();
                    if (string2 != null && string2.length() != 0 && termId != null && termId.length() != 0) {
                        jSONObject = new JSONObject();
                        jSONObject.put("last_term_id", string2 + ':' + termId);
                        JSONObject searchUrlParams = imageSearchRapidFilterBean.getSearchUrlParams();
                        if (searchUrlParams != null) {
                            for (String str : searchUrlParams.keySet()) {
                                String string3 = searchUrlParams.getString(str);
                                if (string3 != null) {
                                    jSONObject.put(str, string3);
                                }
                            }
                        }
                        JSONObject searchUrlParams2 = imageSearchRapidFilterItemDTO.getSearchUrlParams();
                        if (searchUrlParams2 != null) {
                            for (String str2 : searchUrlParams2.keySet()) {
                                String string4 = searchUrlParams2.getString(str2);
                                if (string4 != null) {
                                    jSONObject.put(str2, string4);
                                }
                            }
                        }
                    }
                }
            }
            return jSONObject;
        }
    }

    private final ImageSearchRapidFilterResource parseFilterResource(JSONObject data) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593378975")) {
            return (ImageSearchRapidFilterResource) iSurgeon.surgeon$dispatch("-1593378975", new Object[]{this, data});
        }
        ImageSearchRapidFilterResource imageSearchRapidFilterResource = new ImageSearchRapidFilterResource();
        imageSearchRapidFilterResource.setPageInfo(data.getJSONObject("pageInfo"));
        imageSearchRapidFilterResource.setTrace(data.getJSONObject("trace"));
        imageSearchRapidFilterResource.setStyle(data.getJSONObject("style"));
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = data.getJSONArray("content");
        if (jSONArray != null) {
            for (Object obj : jSONArray) {
                if (obj instanceof JSONObject) {
                    ImageSearchRapidFilterDTO imageSearchRapidFilterDTO = new ImageSearchRapidFilterDTO();
                    JSONObject jSONObject2 = (JSONObject) obj;
                    imageSearchRapidFilterDTO.setRapidTiling(jSONObject2.getString("rapidTiling"));
                    imageSearchRapidFilterDTO.setRefineTiling(jSONObject2.getString("refineTiling"));
                    imageSearchRapidFilterDTO.setMulti(jSONObject2.getString("isMulti"));
                    imageSearchRapidFilterDTO.setExistSelectedValue(jSONObject2.getString("existSelectedValue"));
                    imageSearchRapidFilterDTO.setTItemType(jSONObject2.getString("tItemType"));
                    imageSearchRapidFilterDTO.setType(jSONObject2.getString("type"));
                    imageSearchRapidFilterDTO.setParamName(jSONObject2.getString("paramName"));
                    imageSearchRapidFilterDTO.setParamType(jSONObject2.getString("paramType"));
                    imageSearchRapidFilterDTO.setTitle(jSONObject2.getString("title"));
                    imageSearchRapidFilterDTO.setTrace(jSONObject2.getJSONObject("trace"));
                    imageSearchRapidFilterDTO.setAttributeId(jSONObject2.getString("attributeId"));
                    imageSearchRapidFilterDTO.setMultiValSep(jSONObject2.getString("multiValSep"));
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
                    if (jSONArray2 != null) {
                        for (Object obj2 : jSONArray2) {
                            if (obj2 instanceof JSONObject) {
                                ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO = new ImageSearchRapidFilterItemDTO();
                                JSONObject jSONObject3 = (JSONObject) obj2;
                                imageSearchRapidFilterItemDTO.setDisplayType(jSONObject3.getString("displayType"));
                                imageSearchRapidFilterItemDTO.setSelectedValue(jSONObject3.getString("selectedValue"));
                                imageSearchRapidFilterItemDTO.setSelected(jSONObject3.getString(AHETabItemWidgetNode.TYPE_SELECTED));
                                imageSearchRapidFilterItemDTO.setText(jSONObject3.getString("text"));
                                imageSearchRapidFilterItemDTO.setDesc(jSONObject3.getString(AHEArraySortDataParser.DESC));
                                imageSearchRapidFilterItemDTO.setImageUrl(jSONObject3.getString("imageUrl"));
                                imageSearchRapidFilterItemDTO.setImageHeight(jSONObject3.getString("imageHeight"));
                                imageSearchRapidFilterItemDTO.setImageUrlSelected(jSONObject3.getString("imageUrlSelected"));
                                imageSearchRapidFilterItemDTO.setImageWidth(jSONObject3.getString("imageWidth"));
                                imageSearchRapidFilterItemDTO.setToastDisplayTimes(jSONObject3.getString("toastDisplayTimes"));
                                imageSearchRapidFilterItemDTO.setFilterKey(jSONObject3.getString("filterKey"));
                                imageSearchRapidFilterItemDTO.setDisplayTime(jSONObject3.getString("displayTime"));
                                imageSearchRapidFilterItemDTO.setTrace(jSONObject3.getJSONObject("trace"));
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("trace");
                                imageSearchRapidFilterItemDTO.setTermId((jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("utLogMap")) == null) ? null : jSONObject.getString("term_id"));
                                imageSearchRapidFilterItemDTO.setSearchUrlParams(jSONObject3.getJSONObject("searchUrlParams"));
                                arrayList2.add(imageSearchRapidFilterItemDTO);
                            }
                        }
                    }
                    imageSearchRapidFilterDTO.setContent(arrayList2);
                    arrayList.add(imageSearchRapidFilterDTO);
                }
            }
        }
        imageSearchRapidFilterResource.setContent(arrayList);
        return imageSearchRapidFilterResource;
    }

    @Nullable
    public final ImageSearchRapidFilterResource getResource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264580414") ? (ImageSearchRapidFilterResource) iSurgeon.surgeon$dispatch("-264580414", new Object[]{this}) : this.resource;
    }

    @Nullable
    public final JSONObject getSearchUrlParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142894659") ? (JSONObject) iSurgeon.surgeon$dispatch("-142894659", new Object[]{this}) : this.searchUrlParams;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "113780421") ? (JSONObject) iSurgeon.surgeon$dispatch("113780421", new Object[]{this}) : this.trace;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505919163") ? (String) iSurgeon.surgeon$dispatch("-505919163", new Object[]{this}) : "nt_rapid_filters";
    }

    @Nullable
    public final JSONObject getUtLogMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "169608329") ? (JSONObject) iSurgeon.surgeon$dispatch("169608329", new Object[]{this}) : this.utLogMap;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends w9.b> w9.a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961460527")) {
            return (w9.a) iSurgeon.surgeon$dispatch("961460527", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        ImageSearchRapidFilterResource filterResource = parseFilterResource(data);
        this.resource = filterResource;
        if (filterResource != null) {
            filterResource.setContentJSON(data.getJSONArray("content"));
        }
        JSONObject jSONObject = data.getJSONObject("trace");
        this.trace = jSONObject;
        this.utLogMap = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        this.searchUrlParams = data.getJSONObject("searchUrlParams");
        d dVar = new d();
        dVar.setOriginData(originData);
        dVar.setSearchResult(result);
        dVar.O0(this);
        return dVar;
    }

    public final void setResource(@Nullable ImageSearchRapidFilterResource imageSearchRapidFilterResource) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054011524")) {
            iSurgeon.surgeon$dispatch("1054011524", new Object[]{this, imageSearchRapidFilterResource});
        } else {
            this.resource = imageSearchRapidFilterResource;
        }
    }

    public final void setSearchUrlParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873211545")) {
            iSurgeon.surgeon$dispatch("-1873211545", new Object[]{this, jSONObject});
        } else {
            this.searchUrlParams = jSONObject;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416176735")) {
            iSurgeon.surgeon$dispatch("1416176735", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }

    public final void setUtLogMap(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439736755")) {
            iSurgeon.surgeon$dispatch("439736755", new Object[]{this, jSONObject});
        } else {
            this.utLogMap = jSONObject;
        }
    }
}
