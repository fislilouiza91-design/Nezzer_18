package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<Map<String, String>> a;

    public l(int i) {
        CategoryFeedPagingParamUseCase$1 categoryFeedPagingParamUseCase$1 = new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryFeedPagingParamUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2045225327") ? (Map) iSurgeon.surgeon$dispatch("2045225327", new Object[]{this}) : f.a.a();
            }
        };
        kotlin.jvm.internal.i.f(categoryFeedPagingParamUseCase$1, "commonParamsProvider");
        this.a = categoryFeedPagingParamUseCase$1;
    }

    @NotNull
    public final Map<String, String> a(@NotNull hx.m mVar, @NotNull Map<String, String> map, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953930285")) {
            return (Map) iSurgeon.surgeon$dispatch("-1953930285", new Object[]{this, mVar, map, str});
        }
        kotlin.jvm.internal.i.f(map, "passThrough");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.a.invoke());
        linkedHashMap.putAll(kotlin.collections.i0.j("dayFloorFatigue", map));
        if (str != null) {
            linkedHashMap.put("dayFloorFatigue", str);
        }
        JSON jsonA = mVar.a();
        if (jsonA != null) {
            if (jsonA.isEmpty()) {
                jsonA = null;
            }
            if (jsonA != null) {
                String jSONString = jsonA.toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "it.toJSONString()");
                linkedHashMap.put("categoryRecommendInfo", jSONString);
            }
        }
        linkedHashMap.put("appId", "668");
        linkedHashMap.put("scenario", "appCategoryFeedsRecommend");
        linkedHashMap.put("categoryRequest", "categoryPageFountain");
        linkedHashMap.put("searchBizScene", "openSearch");
        linkedHashMap.put("pageSize", "20");
        linkedHashMap.put("supportNJ", "true");
        linkedHashMap.put("style", "gallery");
        linkedHashMap.put("osf", "category_navigate_newTab2");
        return linkedHashMap;
    }
}
