package p50;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.taobao.tao.log.TLog;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final String a(@Nullable JSONObject jSONObject, @Nullable SelectedShippingInfo selectedShippingInfo, @Nullable String str, @NotNull HashMap map) {
        String string;
        String utParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555875094")) {
            return (String) iSurgeon.surgeon$dispatch("1555875094", new Object[]{this, str, map, selectedShippingInfo, jSONObject});
        }
        i.f(map, "shippingInfo");
        HashMap map2 = new HashMap();
        map2.put("productId", str);
        if (!map.isEmpty()) {
            map2.putAll(map);
        }
        if (selectedShippingInfo != null && (utParams = selectedShippingInfo.getUtParams()) != null) {
            try {
                map2.putAll(JSON.parseObject(utParams));
            } catch (Throwable th) {
                TLog.loge("ShippingTrackUtil", "parse utParams error", th);
            }
        }
        if (jSONObject != null && (string = jSONObject.getString("buriedData")) != null) {
            map2.put("buriedData", string);
        }
        map2.put("fromPage", "pdp");
        String jSONString = JSON.toJSONString(map2);
        i.e(jSONString, "toJSONString(detailShippingInfo)");
        return jSONString;
    }

    @NotNull
    public final String b(@Nullable JSONObject jSONObject, @Nullable SelectedShippingInfo selectedShippingInfo, @Nullable String str, @Nullable HashMap map) {
        String string;
        String utParams;
        JSONObject jSONObject2;
        String string2;
        JSONObject jSONObject3;
        String string3;
        JSONObject jSONObject4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034363963")) {
            return (String) iSurgeon.surgeon$dispatch("1034363963", new Object[]{this, map, jSONObject, selectedShippingInfo, str});
        }
        HashMap map2 = new HashMap();
        String string4 = null;
        map2.put("productId", (jSONObject == null || (jSONObject4 = jSONObject.getJSONObject("itemInfo")) == null) ? null : jSONObject4.getString("itemId"));
        map2.put("currentPageType", "pdp");
        map2.put("itemStatus", (jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("itemInfo")) == null || (string3 = jSONObject3.getString("itemStatus")) == null) ? null : string3.toString());
        if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("categoryTagInfo")) != null && (string2 = jSONObject2.getString("virtualItem")) != null) {
            string4 = Boolean.valueOf(Boolean.parseBoolean(string2)).toString();
        }
        map2.put("isVirtualProduct", string4);
        if (selectedShippingInfo != null && (utParams = selectedShippingInfo.getUtParams()) != null && utParams.length() > 0) {
            try {
                map2.putAll(JSON.parseObject(selectedShippingInfo.getUtParams()));
            } catch (Throwable th) {
                TLog.loge("ShippingTrackUtil", "parse utParams error", th);
            }
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (jSONObject != null && (string = jSONObject.getString("buriedData")) != null) {
            map2.put("buriedData", string);
        }
        HashMap map3 = new HashMap();
        map3.put("curPageLogisticsInfo", map2);
        if (str != null) {
            try {
                if (str.length() > 0) {
                    map3.put("lastPageLogisticsInfo", JSON.parseObject(URLDecoder.decode(URLDecoder.decode(str, "UTF-8"), "UTF-8")));
                }
            } catch (Exception e) {
                TLog.loge("ShippingTrackUtil", "parse lastPageLogisticsInfo error", e);
            }
        }
        map3.put("shipTo", e.q().g());
        String jSONString = JSON.toJSONString(map3);
        i.e(jSONString, "toJSONString(logisticsConsistencyInfo)");
        return jSONString;
    }
}
