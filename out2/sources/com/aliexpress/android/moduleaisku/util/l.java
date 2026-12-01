package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.dto.GalaxySkuDTO;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.track.TrackHelper;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable BusinessResult businessResult) {
        JSONObject jSONObjectOptJSONObject;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441011948")) {
            iSurgeon.surgeon$dispatch("441011948", new Object[]{businessResult});
            return;
        }
        try {
            if (businessResult == null) {
                TrackHelper.j((ArrayList) null);
                return;
            }
            Object data = businessResult.getData();
            if (data instanceof GalaxySkuDTO) {
                Object data2 = businessResult.getData();
                kotlin.jvm.internal.i.d(data2, "null cannot be cast to non-null type com.aliexpress.android.moduleaisku.legacy.detail.data.sku.dto.GalaxySkuDTO");
                ArrayList<GalaxySKUPrice> arrayList = ((GalaxySkuDTO) data2).priceList;
                ArrayList arrayList2 = new ArrayList();
                if (arrayList != null) {
                    for (Object obj : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            kotlin.collections.r.l();
                            throw null;
                        }
                        GalaxySKUPrice galaxySKUPrice = (GalaxySKUPrice) obj;
                        if (galaxySKUPrice != null) {
                            String strValueOf = String.valueOf(galaxySKUPrice.itemId);
                            String strValueOf2 = String.valueOf(galaxySKUPrice.skuId);
                            GalaxyAmount galaxyAmount = galaxySKUPrice.skuAmount;
                            arrayList2.add(new TrackHelper.FirebaseItem(strValueOf, InitSecurityBridge.BLANK_STRING, galaxyAmount != null ? galaxyAmount.currencyCode : null, galaxyAmount != null ? galaxyAmount.value : 0.0d, 0L, strValueOf2));
                        }
                        i = i2;
                    }
                }
                TrackHelper.j(arrayList2);
                return;
            }
            if (data instanceof com.alibaba.fastjson.JSONObject) {
                Object data3 = businessResult.getData();
                kotlin.jvm.internal.i.d(data3, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                com.alibaba.fastjson.JSONObject jSONObject = ((com.alibaba.fastjson.JSONObject) data3).getJSONObject("localSyncInfo");
                JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("priceList") : null;
                if (jSONArray != null) {
                    ArrayList arrayList3 = new ArrayList();
                    int size = jSONArray.size();
                    while (i < size) {
                        com.alibaba.fastjson.JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2 != null) {
                            String string = jSONObject2.getString("itemId");
                            String string2 = jSONObject2.getString("skuId");
                            com.alibaba.fastjson.JSONObject jSONObject3 = jSONObject2.getJSONObject("skuAmount");
                            String string3 = jSONObject3 != null ? jSONObject3.getString("currency") : null;
                            String string4 = jSONObject3 != null ? jSONObject3.getString("value") : null;
                            arrayList3.add(new TrackHelper.FirebaseItem(string, InitSecurityBridge.BLANK_STRING, string3, string4 != null ? Double.parseDouble(string4) : 0.0d, 0L, string2));
                        }
                        i++;
                    }
                    TrackHelper.j(arrayList3);
                    return;
                }
                return;
            }
            if (data instanceof String) {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(businessResult.getData().toString()).optJSONObject("result");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("global") : null;
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("context") : null;
                org.json.JSONArray jSONArrayOptJSONArray = (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("localSyncInfo")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("priceList");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList4 = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    while (i < length) {
                        JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject5 != null) {
                            String strOptString = jSONObjectOptJSONObject5.optString("itemId");
                            String strOptString2 = jSONObjectOptJSONObject5.optString("skuId");
                            JSONObject jSONObject4 = jSONObjectOptJSONObject5.getJSONObject("skuAmount");
                            String strOptString3 = jSONObject4 != null ? jSONObject4.optString("currency") : null;
                            String strOptString4 = jSONObject4 != null ? jSONObject4.optString("value") : null;
                            arrayList4.add(new TrackHelper.FirebaseItem(strOptString, InitSecurityBridge.BLANK_STRING, strOptString3, strOptString4 != null ? Double.parseDouble(strOptString4) : 0.0d, 0L, strOptString2));
                        }
                        i++;
                    }
                    TrackHelper.j(arrayList4);
                }
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    @JvmStatic
    public static final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577693284")) {
            iSurgeon.surgeon$dispatch("-1577693284", new Object[]{null});
            return;
        }
        try {
            TrackHelper.j((ArrayList) null);
        } catch (Exception e) {
            e.toString();
        }
    }
}
