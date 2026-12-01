package q60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final y50.a a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559782823")) {
            return (y50.a) iSurgeon.surgeon$dispatch("-559782823", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("bizContext") : null;
        y50.a aVar = y50.a.I;
        if (jSONObject2 != null) {
            try {
                return new y50.a(jSONObject2.getString("chunkType"), jSONObject2.getString("chunkCost"), jSONObject2.getJSONObject("itemInfo"), jSONObject2.getJSONObject("productInfo"), jSONObject2.getJSONObject("selectSKUPriceInfo"), jSONObject2.getJSONObject("localSyncInfo"), jSONObject2.getJSONObject("priceInfo"), jSONObject2.getJSONObject("curPagePriceInfo"), jSONObject2.getJSONObject("pdpBuyParams"), jSONObject2.getJSONObject("pdpCartParams"), jSONObject2.getJSONArray("simplePromotionInfo"), jSONObject2.getJSONObject("sellerInfo"), jSONObject2.getJSONObject("bottomBarExtraInfo"), jSONObject2.getString("bottomBarType"), jSONObject2.getString("selectedSkuId"), jSONObject2.getJSONObject("buyerInfo"), jSONObject2.getJSONObject("appSwitchInfo"), jSONObject2.getJSONObject("categoryTagInfo"), jSONObject2.getJSONObject("itemTagInfo"), jSONObject2.getString("cacheable"), jSONObject2.getString("hideShipFrom"), jSONObject2.getString("rtl"), jSONObject2.getString("stealthSelection"), jSONObject2.getString("buriedData"), jSONObject2.getJSONObject("buriedLogInfo"), jSONObject2.getJSONObject("extraInfo"), jSONObject2.getJSONObject("i18n"), jSONObject2.getString("pageScene"), jSONObject2.getString("minPurchaseCount"), jSONObject2.getJSONObject("packageInfo"), jSONObject2.getString("defaultImageUrl"), jSONObject2.getString("complaintUrl"), jSONObject2.getJSONObject("recommendInfo"), jSONObject.getJSONObject("_extend_"));
            } catch (Exception unused) {
            }
        }
        return aVar;
    }
}
