package com.aliexpress.android.placeorder.repo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.BuyItem;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final p a = new p();

    @NotNull
    public final Map<String, String> a(@NotNull RenderParams renderParams) {
        String jSONString;
        String jSONString2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501154640")) {
            return (Map) iSurgeon.surgeon$dispatch("501154640", new Object[]{this, renderParams});
        }
        kotlin.jvm.internal.i.f(renderParams, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pageType", "Shipping");
        linkedHashMap.put("shippingAddressId", renderParams.getShippingAddressId());
        linkedHashMap.put("shippingMethodType", renderParams.getShippingMethodType());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1115747118")) {
            jSONString = (String) iSurgeon2.surgeon$dispatch("-1115747118", new Object[]{this, renderParams});
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orderFrom", renderParams.getOrderFrom());
            JSONArray jSONArray = new JSONArray();
            for (BuyItem buyItem : renderParams.getItems()) {
                JSONObject jSONObject2 = new JSONObject();
                String cartId = buyItem.getCartId();
                if (cartId != null) {
                    jSONObject2.put("cartId", cartId);
                }
                String itemId = buyItem.getItemId();
                if (itemId != null) {
                    jSONObject2.put("itemId", itemId);
                }
                String quantity = buyItem.getQuantity();
                if (quantity != null) {
                    jSONObject2.put("quantity", quantity);
                }
                String skuId = buyItem.getSkuId();
                if (skuId != null) {
                    jSONObject2.put("skuId", skuId);
                }
                String deliveryOption = buyItem.getDeliveryOption();
                if (deliveryOption != null) {
                    jSONObject2.put("deliveryOption", deliveryOption);
                }
                Map<String, Object> attrs = buyItem.getAttrs();
                if (attrs != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : attrs.entrySet()) {
                        if (entry.getValue() != null) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        jSONObject2.put("attrs", new JSONObject(linkedHashMap2));
                    }
                }
                jSONArray.add(jSONObject2);
            }
            jSONObject.put("items", jSONArray);
            jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "json.toJSONString()");
        }
        linkedHashMap.put("buyParams", jSONString);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1382271259")) {
            jSONString2 = (String) iSurgeon3.surgeon$dispatch("-1382271259", new Object[]{this, renderParams});
        } else {
            JSONObject jSONObject3 = new JSONObject();
            if (!renderParams.getExt().isEmpty()) {
                jSONObject3.putAll(renderParams.getExt());
            }
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication != null) {
                jSONObject3.put("timeZone", qj.a.a.a.c(baseInitApplication));
            }
            jSONObject3.put("buyerCountry", tg0.e.q().g());
            String stepMode = renderParams.getStepMode();
            if (stepMode == null || stepMode.length() <= 0) {
                stepMode = null;
            }
            jSONObject3.put("step_guide", stepMode);
            jSONObject3.put("bundleId", renderParams.getBundleId());
            jSONObject3.put("bundleItemsJsonStr", renderParams.getBundleItemsJsonStr());
            jSONObject3.put("protocolStd", "1");
            if (!renderParams.getSemiDisplay()) {
                b80.b bVar = b80.b.a;
                if (bVar.c()) {
                    jSONObject3.put("useDelta", "1");
                }
                if (bVar.b()) {
                    jSONObject3.put("compCache", "1");
                    String strG = r20.d.g("PlaceOrder", "PlaceOrderActivity");
                    if (strG == null) {
                        strG = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject3.put("compHash", strG);
                }
                if (bVar.a()) {
                    jSONObject3.put("asyncCache", "1");
                }
            }
            jSONString2 = jSONObject3.toJSONString();
            kotlin.jvm.internal.i.e(jSONString2, "json.toJSONString()");
        }
        linkedHashMap.put("extraParam", jSONString2);
        linkedHashMap.put("contextID", renderParams.getPageId());
        if (renderParams.getNeedSemiDisplay()) {
            linkedHashMap.put("needSemiDisplay", "true");
        }
        return linkedHashMap;
    }
}
