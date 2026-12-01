package w50;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.config.IAppConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // w50.f
    public final void a(@Nullable String str, @NotNull String str2, long j, @Nullable String str3, @NotNull String str4, @Nullable Map<String, String> map, @NotNull b61.b bVar, @Nullable String str5, @Nullable String str6, @Nullable Activity activity) {
        String str7;
        String str8;
        IAppConfig iAppConfigA;
        String str9;
        String str10;
        Map<String, String> map2 = map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402625595")) {
            iSurgeon.surgeon$dispatch("1402625595", new Object[]{this, str, str2, Long.valueOf(j), str3, str4, map2, bVar, str5, str6, activity});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "productCount");
        kotlin.jvm.internal.i.f(str4, "carrierId");
        kotlin.jvm.internal.i.f(bVar, "callback");
        String c = tg0.e.q().u().getC();
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMapD = ag0.i.d("spm-pre", str5, "spm-url", str6);
        linkedHashMapD.put("sourceChannel", map2 != null ? map2.get("sourceChannel") : null);
        linkedHashMapD.put("sourceType", map2 != null ? map2.get("sourceType") : null);
        String jSONString = JSON.toJSONString(linkedHashMapD);
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(addSourceChannel)");
        linkedHashMap.put("addSourceChannel", jSONString);
        String str11 = map2 != null ? map2.get("siteType") : null;
        String str12 = map2 != null ? map2.get("business") : null;
        String str13 = str11;
        if (kotlin.jvm.internal.i.a(str11, "choiceTab")) {
            kotlin.jvm.internal.i.e(c, "buyerCountry");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "16280725")) {
                iSurgeon2.surgeon$dispatch("16280725", new Object[]{this, linkedHashMap, str, str2, Long.valueOf(j), str3, map2, c});
            } else {
                linkedHashMap.put("siteType", "choiceTab");
                linkedHashMap.put("shipToCountry", c);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("itemId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                linkedHashMap2.put("quantity", str2);
                linkedHashMap2.put("skuId", String.valueOf(j));
                linkedHashMap2.put("skuAttr", str3 == null ? InitSecurityBridge.BLANK_STRING : str3);
                if (map2 == null || (str9 = map2.get("fulfillmentservice")) == null) {
                    str9 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap2.put("fulfillmentservice", str9);
                if (map2 == null || (str10 = map2.get("carAdditionalInfo")) == null) {
                    str10 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap2.put("carAdditionalInfo", str10);
                String jSONString2 = JSON.toJSONString(q.b(linkedHashMap2));
                kotlin.jvm.internal.i.e(jSONString2, "toJSONString(listOf(itemData))");
                linkedHashMap.put("addItems", jSONString2);
            }
        } else if (TextUtils.isEmpty(str12)) {
            if (kotlin.jvm.internal.i.a(str13, "island")) {
                kotlin.jvm.internal.i.e(c, "buyerCountry");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-786354358")) {
                    iSurgeon3.surgeon$dispatch("-786354358", new Object[]{this, linkedHashMap, str, str2, Long.valueOf(j), str3, map2, c});
                } else {
                    linkedHashMap.put("eventId", "add");
                    linkedHashMap.put("siteType", "island");
                    linkedHashMap.put("shipToCountry", c);
                    String jSONString3 = JSON.toJSONString(q.b(d(str, str2, str3, j, map2)));
                    kotlin.jvm.internal.i.e(jSONString3, "toJSONString(listOf(itemData))");
                    linkedHashMap.put("addItems", jSONString3);
                }
            } else if (kotlin.jvm.internal.i.a(str13, "islandPdp")) {
                kotlin.jvm.internal.i.e(c, "buyerCountry");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1895558392")) {
                    iSurgeon4.surgeon$dispatch("-1895558392", new Object[]{this, linkedHashMap, str, str2, Long.valueOf(j), str3, map, c});
                } else {
                    linkedHashMap.put("eventId", "add");
                    linkedHashMap.put("siteType", "islandPdp");
                    linkedHashMap.put("shipToCountry", c);
                    String jSONString4 = JSON.toJSONString(q.b(d(str, str2, str3, j, map)));
                    kotlin.jvm.internal.i.e(jSONString4, "toJSONString(listOf(itemData))");
                    linkedHashMap.put("addItems", jSONString4);
                }
            } else {
                kotlin.jvm.internal.i.e(c, "buyerCountry");
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-280031002")) {
                    iSurgeon5.surgeon$dispatch("-280031002", new Object[]{this, linkedHashMap, str, str2, Long.valueOf(j), str3, map, c, str13});
                } else {
                    linkedHashMap.put("siteType", str13 == null ? InitSecurityBridge.BLANK_STRING : str13);
                    linkedHashMap.put("shipToCountry", c);
                    linkedHashMap.put("eventId", "add");
                    map2 = map;
                    String jSONString5 = JSON.toJSONString(q.b(d(str, str2, str3, j, map2)));
                    kotlin.jvm.internal.i.e(jSONString5, "toJSONString(listOf(itemData))");
                    linkedHashMap.put("addItems", jSONString5);
                }
            }
            map2 = map;
        } else {
            kotlin.jvm.internal.i.e(c, "buyerCountry");
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1700449233")) {
                iSurgeon6.surgeon$dispatch("-1700449233", new Object[]{this, linkedHashMap, str, str2, Long.valueOf(j), str3, map2, c});
            } else {
                linkedHashMap.put("business", String.valueOf(map2 != null ? map2.get("business") : null));
                linkedHashMap.put("shipToCountry", c);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("itemId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                linkedHashMap3.put("quantity", str2);
                linkedHashMap3.put("skuId", String.valueOf(j));
                linkedHashMap3.put("skuAttr", str3 == null ? InitSecurityBridge.BLANK_STRING : str3);
                if (map2 == null || (str7 = map2.get("fulfillmentservice")) == null) {
                    str7 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap3.put("fulfillmentservice", str7);
                String jSONString6 = JSON.toJSONString(q.b(linkedHashMap3));
                kotlin.jvm.internal.i.e(jSONString6, "toJSONString(listOf(itemData))");
                linkedHashMap.put("addItems", jSONString6);
            }
        }
        if (map2 == null || (str8 = map2.get("detailDealToast")) == null) {
            str8 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("detailDealToast", str8);
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
            JSON.toJSONString(linkedHashMap);
        }
        if (activity != null) {
            serviceInstance.addToShopCart(linkedHashMap, activity, new com.aliexpress.service.task.task.async.a(), bVar);
        } else {
            serviceInstance.addToShopCart(linkedHashMap, new com.aliexpress.service.task.task.async.a(), bVar);
        }
    }

    @Override // w50.f
    public final void b(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581057811")) {
            iSurgeon.surgeon$dispatch("1581057811", new Object[]{this, jSONObject});
            return;
        }
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        if (serviceInstance == null) {
            return;
        }
        try {
            serviceInstance.asyncCart(jSONObject, (b61.b) null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // w50.f
    @Nullable
    public final JSONObject c(@NotNull JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810321535")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1810321535", new Object[]{this, jSONObject});
        }
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        if (serviceInstance == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(serviceInstance.queryCart(jSONObject));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final Map d(String str, String str2, String str3, long j, Map map) {
        String str4;
        JSONObject object;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706940431")) {
            return (Map) iSurgeon.surgeon$dispatch("-1706940431", new Object[]{this, str, str2, Long.valueOf(j), str3, map});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str6 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("itemId", str);
        linkedHashMap.put("quantity", str2);
        linkedHashMap.put("skuId", String.valueOf(j));
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("skuAttr", str3);
        if (map == null || (str4 = (String) map.get("fulfillmentservice")) == null) {
            str4 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("fulfillmentservice", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map != null && (str5 = (String) map.get("carAdditionalInfo")) != null) {
            str6 = str5;
        }
        linkedHashMap2.put("carAdditionalInfo", str6);
        String str7 = map != null ? (String) map.get("pdpCartParams") : null;
        if (str7 != null && str7.length() > 0 && (object = JSON.parseObject(str7)) != null) {
            for (Map.Entry entry : object.entrySet()) {
                Object key = entry.getKey();
                kotlin.jvm.internal.i.e(key, "it.key");
                linkedHashMap2.put(key, entry.getValue().toString());
            }
        }
        linkedHashMap.put("attributes", linkedHashMap2);
        return linkedHashMap;
    }
}
