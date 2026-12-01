package com.aliexpress.android.moduleaisku.usecase.p001bottombar;

import android.app.Activity;
import android.text.TextUtils;
import b61.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.w.library.page.bonus.source.c;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q70.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuBottomBarRepo implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = kotlin.f.b(new a<com.aliexpress.service.task.task.async.a>() { // from class: com.aliexpress.android.moduleaisku.usecase.bottombar.AISkuBottomBarRepo$taskManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.service.task.task.async.a m810invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1381863826") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("-1381863826", new Object[]{this}) : new com.aliexpress.service.task.task.async.a();
        }
    });

    @Override // q70.f
    public final void a(@Nullable String str, @NotNull ProductUltronDetail.AppRemindMeInfo appRemindMeInfo, @NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055976359")) {
            iSurgeon.surgeon$dispatch("1055976359", new Object[]{this, str, appRemindMeInfo, cVar});
            return;
        }
        i.f(appRemindMeInfo, "remindMeInfo");
        Long l = appRemindMeInfo.activityId;
        String strValueOf = l != null ? String.valueOf(l) : null;
        Long l2 = appRemindMeInfo.startTime;
        String strValueOf2 = l2 != null ? String.valueOf(l2) : null;
        Long l3 = appRemindMeInfo.endTime;
        String strValueOf3 = l3 != null ? String.valueOf(l3) : null;
        String str2 = appRemindMeInfo.ext;
        String str3 = appRemindMeInfo.type;
        f70.e eVar = new f70.e(f70.e.a);
        if (str3 != null) {
            eVar.putRequest("subCode", str3);
        }
        if (str != null) {
            eVar.putRequest("productId", str);
        }
        if (strValueOf != null) {
            eVar.putRequest("groupCode", strValueOf);
        }
        if (strValueOf2 != null) {
            eVar.putRequest("startTime", strValueOf2);
        }
        if (strValueOf3 != null) {
            eVar.putRequest("endTime", strValueOf3);
        }
        if (str2 != null) {
            eVar.putRequest("context", str2);
        }
        fb0.a aVarA = fb0.a.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVarA.executeRequest(232, InstrumentAPI.support(iSurgeon2, "332168006") ? (com.aliexpress.service.task.task.async.a) iSurgeon2.surgeon$dispatch("332168006", new Object[]{this}) : (com.aliexpress.service.task.task.async.a) this.a.getValue(), eVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:193:0x049b  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d9  */
    @Override // q70.f
    public final void b(@Nullable String str, @NotNull String str2, @Nullable GalaxySKUInfo galaxySKUInfo, @Nullable String str3, @Nullable Map map, @NotNull b bVar, @Nullable Activity activity, @Nullable Map map2) {
        String str4;
        IShopCartService iShopCartService;
        String str5;
        String str6;
        JSONObject object;
        String str7;
        String str8;
        String str9;
        JSONObject object2;
        String str10;
        String str11;
        JSONObject object3;
        List listD;
        String str12;
        String str13;
        y51.c cVarB;
        IAppConfig iAppConfigA;
        List listD2;
        Map map3 = map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375253748")) {
            iSurgeon.surgeon$dispatch("-1375253748", new Object[]{this, str, str2, null, galaxySKUInfo, str3, map3, bVar, activity, map2});
            return;
        }
        i.f(str2, "productCount");
        i.f(bVar, "callback");
        String c = tg0.e.q().u().getC();
        String skuAttr = galaxySKUInfo != null ? galaxySKUInfo.getSkuAttr() : null;
        long skuId = galaxySKUInfo != null ? galaxySKUInfo.getSkuId() : 0L;
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        String pageSpmPre = defaultTracker != null ? defaultTracker.getPageSpmPre(activity) : null;
        UTTracker defaultTracker2 = UTAnalytics.getInstance().getDefaultTracker();
        String pageSpmUrl = defaultTracker2 != null ? defaultTracker2.getPageSpmUrl(activity) : null;
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMapD = ag0.i.d("spm-pre", pageSpmPre, "spm-url", pageSpmUrl);
        linkedHashMapD.put("sourceChannel", map3 != null ? (String) map3.get("sourceChannel") : null);
        linkedHashMapD.put("sourceType", map3 != null ? (String) map3.get("sourceType") : null);
        String jSONString = JSON.toJSONString(linkedHashMapD);
        i.e(jSONString, "addSourceChannelStr");
        linkedHashMap.put("addSourceChannel", jSONString);
        if (map3 == null || (str4 = (String) map3.get("addCartMutely")) == null) {
            str4 = "false";
        }
        linkedHashMap.put("addCartMutely", str4);
        String str14 = skuAttr;
        if (!i.a(map3 != null ? (String) map3.get("siteType") : null, "choiceTab")) {
            if (TextUtils.isEmpty(map3 != null ? (String) map3.get("business") : null)) {
                long j = skuId;
                iShopCartService = serviceInstance;
                if (i.a(map3 != null ? (String) map3.get("siteType") : null, "island")) {
                    linkedHashMap.put("eventId", "add");
                    linkedHashMap.put("siteType", "island");
                    i.e(c, "buyerCountry");
                    linkedHashMap.put("shipToCountry", c);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("itemId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                    linkedHashMap2.put("quantity", str2);
                    linkedHashMap2.put("skuId", String.valueOf(j));
                    linkedHashMap2.put("skuAttr", str14 == null ? InitSecurityBridge.BLANK_STRING : str14);
                    if (map3 == null || (str10 = (String) map3.get("fulfillmentservice")) == null) {
                        str10 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap2.put("fulfillmentservice", str10);
                    if (map3 == null || (str11 = (String) map3.get("carAdditionalInfo")) == null) {
                        str11 = InitSecurityBridge.BLANK_STRING;
                    }
                    Map mapA = d.a("carAdditionalInfo", str11);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.putAll(mapA);
                    String str15 = map3 != null ? (String) map3.get("pdpCartParams") : null;
                    if (str15 != null && str15.length() > 0 && (object3 = JSON.parseObject(str15)) != null) {
                        for (Map.Entry entry : object3.entrySet()) {
                            Object key = entry.getKey();
                            i.e(key, "it.key");
                            linkedHashMap3.put(key, entry.getValue().toString());
                        }
                        l lVar = l.a;
                    }
                    linkedHashMap2.put("attributes", linkedHashMap3);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(linkedHashMap2);
                    if (map2 != null) {
                        arrayList.addAll(e(map2));
                        l lVar2 = l.a;
                    }
                    String jSONString2 = JSON.toJSONString(arrayList);
                    i.e(jSONString2, "addItemsStr");
                    linkedHashMap.put("addItems", jSONString2);
                } else if (i.a(map3 != null ? (String) map3.get("siteType") : null, "islandPdp")) {
                    linkedHashMap.put("eventId", "add");
                    linkedHashMap.put("siteType", "islandPdp");
                    i.e(c, "buyerCountry");
                    linkedHashMap.put("shipToCountry", c);
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    linkedHashMap4.put("itemId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                    linkedHashMap4.put("quantity", str2);
                    linkedHashMap4.put("skuId", String.valueOf(j));
                    linkedHashMap4.put("skuAttr", str14 == null ? InitSecurityBridge.BLANK_STRING : str14);
                    if (map3 == null || (str8 = (String) map3.get("fulfillmentservice")) == null) {
                        str8 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap4.put("fulfillmentservice", str8);
                    if (map3 == null || (str9 = (String) map3.get("carAdditionalInfo")) == null) {
                        str9 = InitSecurityBridge.BLANK_STRING;
                    }
                    Map mapA2 = d.a("carAdditionalInfo", str9);
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap5.putAll(mapA2);
                    String str16 = map3 != null ? (String) map3.get("pdpCartParams") : null;
                    if (str16 != null && str16.length() > 0 && (object2 = JSON.parseObject(str16)) != null) {
                        for (Map.Entry entry2 : object2.entrySet()) {
                            Object key2 = entry2.getKey();
                            i.e(key2, "it.key");
                            linkedHashMap5.put(key2, entry2.getValue().toString());
                        }
                        l lVar3 = l.a;
                    }
                    linkedHashMap4.put("attributes", linkedHashMap5);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(linkedHashMap4);
                    if (map2 != null) {
                        arrayList2.addAll(e(map2));
                        l lVar4 = l.a;
                    }
                    String jSONString3 = JSON.toJSONString(arrayList2);
                    i.e(jSONString3, "addItemsStr");
                    linkedHashMap.put("addItems", jSONString3);
                } else {
                    linkedHashMap.put("siteType", (map3 == null || (str7 = (String) map3.get("siteType")) == null) ? InitSecurityBridge.BLANK_STRING : str7);
                    i.e(c, "buyerCountry");
                    linkedHashMap.put("shipToCountry", c);
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap6.put("itemId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                    linkedHashMap6.put("quantity", str2);
                    linkedHashMap6.put("skuId", String.valueOf(j));
                    linkedHashMap6.put("skuAttr", str14 == null ? InitSecurityBridge.BLANK_STRING : str14);
                    if (map3 == null || (str5 = (String) map3.get("fulfillmentservice")) == null) {
                        str5 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap6.put("fulfillmentservice", str5);
                    if (map3 == null || (str6 = (String) map3.get("carAdditionalInfo")) == null) {
                        str6 = InitSecurityBridge.BLANK_STRING;
                    }
                    Map mapA3 = d.a("carAdditionalInfo", str6);
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                    linkedHashMap7.putAll(mapA3);
                    String str17 = map3 != null ? (String) map3.get(r10) : null;
                    if (str17 != null && str17.length() > 0 && (object = JSON.parseObject(str17)) != null) {
                        for (Map.Entry entry3 : object.entrySet()) {
                            Object key3 = entry3.getKey();
                            i.e(key3, "it.key");
                            linkedHashMap7.put(key3, entry3.getValue().toString());
                        }
                        l lVar5 = l.a;
                    }
                    linkedHashMap6.put("attributes", linkedHashMap7);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(linkedHashMap6);
                    if (map2 != null) {
                        arrayList3.addAll(e(map2));
                        l lVar6 = l.a;
                    }
                    String jSONString4 = JSON.toJSONString(arrayList3);
                    i.e(jSONString4, "addItemsStr");
                    linkedHashMap.put("addItems", jSONString4);
                    linkedHashMap.put("eventId", "add");
                }
            } else {
                linkedHashMap.put("business", String.valueOf(map3 != null ? (String) map3.get("business") : null));
                i.e(c, "buyerCountry");
                linkedHashMap.put("shipToCountry", c);
                if (z.a.G()) {
                    listD = c(str, str2, str14, skuId, map3);
                    map3 = map;
                } else {
                    listD = d(str, str2, str14, skuId, map3);
                }
                String jSONString5 = JSON.toJSONString(listD);
                i.e(jSONString5, "addItemsStr");
                linkedHashMap.put("addItems", jSONString5);
            }
            if (map3 != null || (str12 = (String) map3.get("detailDealToast")) == null) {
                str12 = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put("detailDealToast", str12);
            if (map3 != null || (str13 = (String) map3.get("fromMergeOrder")) == null) {
                str13 = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap.put("fromMergeOrder", str13);
            cVarB = y51.c.b();
            if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
                JSON.toJSONString(linkedHashMap);
            }
            if (activity != null) {
                iShopCartService.addToShopCart(linkedHashMap, activity, new com.aliexpress.service.task.task.async.a(), bVar);
            } else {
                iShopCartService.addToShopCart(linkedHashMap, new com.aliexpress.service.task.task.async.a(), bVar);
            }
        }
        linkedHashMap.put("siteType", "choiceTab");
        i.e(c, "buyerCountry");
        linkedHashMap.put("shipToCountry", c);
        if (z.a.G()) {
            listD2 = c(str, str2, str14, skuId, map3);
            map3 = map;
        } else {
            listD2 = d(str, str2, str14, skuId, map3);
        }
        String jSONString6 = JSON.toJSONString(listD2);
        i.e(jSONString6, "addItemsStr");
        linkedHashMap.put("addItems", jSONString6);
        iShopCartService = serviceInstance;
        if (map3 != null) {
            str12 = InitSecurityBridge.BLANK_STRING;
        } else {
            str12 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("detailDealToast", str12);
        if (map3 != null) {
            str13 = InitSecurityBridge.BLANK_STRING;
        } else {
            str13 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("fromMergeOrder", str13);
        cVarB = y51.c.b();
        if (cVarB != null) {
            JSON.toJSONString(linkedHashMap);
        }
        if (activity != null) {
            iShopCartService.addToShopCart(linkedHashMap, activity, new com.aliexpress.service.task.task.async.a(), bVar);
        } else {
            iShopCartService.addToShopCart(linkedHashMap, new com.aliexpress.service.task.task.async.a(), bVar);
        }
    }

    public final List c(String str, String str2, String str3, long j, Map map) {
        String str4;
        JSONObject object;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347236983")) {
            return (List) iSurgeon.surgeon$dispatch("-1347236983", new Object[]{this, str, str2, Long.valueOf(j), str3, map});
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
        if (map != null && (str5 = (String) map.get("carAdditionalInfo")) != null) {
            str6 = str5;
        }
        linkedHashMap.put("carAdditionalInfo", str6);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str7 = map != null ? (String) map.get("pdpCartParams") : null;
        if (str7 != null && str7.length() > 0 && (object = JSON.parseObject(str7)) != null) {
            for (Map.Entry entry : object.entrySet()) {
                Object key = entry.getKey();
                i.e(key, "it.key");
                linkedHashMap2.put(key, entry.getValue().toString());
            }
        }
        linkedHashMap.put("attributes", linkedHashMap2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(linkedHashMap);
        return arrayList;
    }

    public final List d(String str, String str2, String str3, long j, Map map) {
        String str4;
        JSONObject object;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196806964")) {
            return (List) iSurgeon.surgeon$dispatch("-196806964", new Object[]{this, str, str2, Long.valueOf(j), str3, map});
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
        if (map != null && (str5 = (String) map.get("carAdditionalInfo")) != null) {
            str6 = str5;
        }
        linkedHashMap.put("carAdditionalInfo", str6);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str7 = map != null ? (String) map.get("pdpCartParams") : null;
        if (str7 != null && str7.length() > 0 && (object = JSON.parseObject(str7)) != null) {
            for (Map.Entry entry : object.entrySet()) {
                Object key = entry.getKey();
                i.e(key, "it.key");
                linkedHashMap2.put(key, entry.getValue().toString());
            }
        }
        String jSONString = JSON.toJSONString(linkedHashMap2);
        i.e(jSONString, "toJSONString(attributes)");
        linkedHashMap.put("attributes", jSONString);
        ArrayList arrayList = new ArrayList();
        arrayList.add(linkedHashMap);
        return arrayList;
    }

    public final List<Map<String, Object>> e(Map<String, i70.a.C0141a> map) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096445960")) {
            return (List) iSurgeon.surgeon$dispatch("-1096445960", new Object[]{this, map});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strA = ((i70.a.C0141a) entry.getValue()).a();
            if (strA != null && strA.length() != 0 && (strB = ((i70.a.C0141a) entry.getValue()).b()) != null && strB.length() != 0) {
                arrayList.add(i0.i(new Pair[]{new Pair("itemId", ((i70.a.C0141a) entry.getValue()).a()), new Pair("skuId", ((i70.a.C0141a) entry.getValue()).b()), new Pair("quantity", "1")}));
            }
        }
        return arrayList;
    }
}
