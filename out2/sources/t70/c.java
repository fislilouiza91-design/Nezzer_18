package t70;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final Bundle a(@NotNull FindSimilarRouteParams findSimilarRouteParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216226747")) {
            return (Bundle) iSurgeon.surgeon$dispatch("1216226747", new Object[]{this, findSimilarRouteParams});
        }
        i.f(findSimilarRouteParams, "params");
        Integer skuStock = findSimilarRouteParams.getSkuStock();
        int iIntValue = skuStock != null ? skuStock.intValue() : 0;
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : (iIntValue < 1 ? findSimilarRouteParams.getRecommendParam4SoldOut() : findSimilarRouteParams.getRecommendParam4PurchaseLimitation()).entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    @NotNull
    public final FindSimilarRouteParams b(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable String str2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226436819")) {
            return (FindSimilarRouteParams) iSurgeon.surgeon$dispatch("226436819", new Object[]{this, jSONObject, str, str2});
        }
        if (jSONObject == null) {
            return new FindSimilarRouteParams(null, null, str2, null, str, i0.e(), i0.e());
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("selectSkuPriceCo");
        String string2 = jSONObject2 != null ? jSONObject2.getString("skuId") : null;
        Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getIntValue("skuStock")) : null;
        String str3 = (jSONObject2 == null || (string = jSONObject2.getString("previewImgUrl")) == null) ? str2 : string;
        String string3 = jSONObject.getString("defaultImageUrl");
        JSONObject jSONObject3 = jSONObject.getJSONObject("recommendInfo");
        return new FindSimilarRouteParams(string2, numValueOf, str3, string3, str, d(jSONObject3 != null ? jSONObject3.getJSONObject("recommendParam4SoldOut") : null), d(jSONObject3 != null ? jSONObject3.getJSONObject("recommendParam4PurchaseLimitation") : null));
    }

    @NotNull
    public final String c(@NotNull FindSimilarRouteParams findSimilarRouteParams) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257350056")) {
            return (String) iSurgeon.surgeon$dispatch("-257350056", new Object[]{this, findSimilarRouteParams});
        }
        i.f(findSimilarRouteParams, "params");
        Integer skuStock = findSimilarRouteParams.getSkuStock();
        String str = (skuStock != null ? skuStock.intValue() : 0) < 1 ? "app_pdp_sold_out" : "app_pdp_buy_limit";
        String previewImgUrl = findSimilarRouteParams.getPreviewImgUrl();
        if (previewImgUrl == null) {
            previewImgUrl = findSimilarRouteParams.getDefaultImageUrl();
        }
        String str2 = "https://m.aliexpress.com/imagesearch/similarpop.html?isSimilarPage=true&subScenario=skuOutOfStock&skuId=" + findSimilarRouteParams.getSkuId() + "&osf=" + str + "&image=" + previewImgUrl;
        String sourceType = findSimilarRouteParams.getSourceType();
        if (sourceType != null && sourceType.length() != 0) {
            z = false;
        }
        return !z ? com.aliexpress.framework.base.a.a(str2, "&sourceType=", sourceType) : str2;
    }

    public final Map<String, String> d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229257176")) {
            return (Map) iSurgeon.surgeon$dispatch("229257176", new Object[]{this, jSONObject});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(jSONObject.size());
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && value != null) {
                linkedHashMap.put(str, value.toString());
            }
        }
        return linkedHashMap;
    }
}
