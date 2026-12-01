package com.aliexpress.android.placeorder.usecase;

import com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.BuyItem;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Boolean a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397386292")) {
            return (Boolean) iSurgeon.surgeon$dispatch("397386292", new Object[]{this, map, str});
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return w.W((String) obj);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:166:0x035d  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    @NotNull
    public final RenderParams b(@Nullable String str, @NotNull Map map) {
        String str2;
        char c;
        Object obj;
        Object obj2;
        RenderParams renderParams;
        String strC;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308213748")) {
            return (RenderParams) iSurgeon.surgeon$dispatch("308213748", new Object[]{this, map, str});
        }
        i.f(map, "extras");
        String strC2 = c("shippingAddressId", map);
        String str3 = null;
        if (strC2 == null) {
            strC2 = "0";
        } else {
            if (strC2.length() <= 0) {
                strC2 = null;
            }
            if (strC2 == null) {
                strC2 = "0";
            }
        }
        String str4 = strC2;
        String strC3 = c("shopcartIds", map);
        Object obj4 = map.get("splitOrderCartIdAndSkus");
        List list = obj4 instanceof List ? (List) obj4 : null;
        List list2 = (list == null || list.isEmpty()) ? null : list;
        String strC4 = c(PlaceOrderActivity.STEP_MODE_KEY, map);
        if (i.a(strC4, PlaceOrderStepsView.StepMode.STEP_MODE_THREE.name())) {
            str2 = "3";
        } else {
            str2 = i.a(strC4, PlaceOrderStepsView.StepMode.STEP_MODE_TWO.name()) ? "2" : InitSecurityBridge.BLANK_STRING;
        }
        String str5 = str2;
        Boolean boolA = a("streamRenderEnable", map);
        boolean zBooleanValue = boolA != null ? boolA.booleanValue() : b80.e.a.a();
        Boolean boolA2 = a("supportSemiDisplay", map);
        boolean zBooleanValue2 = boolA2 != null ? boolA2.booleanValue() : false;
        Boolean boolA3 = a("needSemiDisplay", map);
        boolean zBooleanValue3 = boolA3 != null ? boolA3.booleanValue() : zBooleanValue2;
        boolean z = (zBooleanValue3 || str5.length() > 0) ? false : zBooleanValue;
        String strC5 = c("logistic_service_group_type", map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("intentionalPayMethod", c("businessKey", map));
        String strC6 = c("channelInfo", map);
        if (strC6 == null) {
            c = 4;
        } else {
            if (strC6.length() <= 0) {
                strC6 = null;
            }
            if (strC6 != null) {
                c = 4;
                try {
                    linkedHashMap.put("channelInfo", URLDecoder.decode(strC6, "UTF-8"));
                    obj3 = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    obj3 = Result.constructor-impl(g.a(th));
                }
                Result.box-impl(obj3);
            } else {
                c = 4;
            }
        }
        String strC7 = c("pageFrom", map);
        linkedHashMap.put("siteType", strC7);
        if ("pdp".equals(strC7) && (strC = c("channel", map)) != null && strC.length() > 0) {
            linkedHashMap.put("siteType", c("channel", map));
        }
        String strC8 = c("shareGroup", map);
        if (strC8 != null) {
            if (strC8.length() <= 0) {
                strC8 = null;
            }
            if (strC8 != null) {
                linkedHashMap.put("shareGroup", strC8);
            }
        }
        String strC9 = c("shareGroupCode", map);
        if (strC9 != null) {
            if (strC9.length() <= 0) {
                strC9 = null;
            }
            if (strC9 != null) {
                linkedHashMap.put("shareGroupCode", strC9);
            }
        }
        String strC10 = c("checkoutMode", map);
        if (strC10 != null) {
            if (strC10.length() <= 0) {
                strC10 = null;
            }
            if (strC10 != null) {
                linkedHashMap.put("checkoutMode", strC10);
            }
        }
        String strC11 = c("fastPaymentData", map);
        if (strC11 != null) {
            if (strC11.length() <= 0) {
                strC11 = null;
            }
            if (strC11 != null) {
                linkedHashMap.put("fastPaymentData", strC11);
            }
        }
        String strC12 = c("paymentSdkSubmitData", map);
        if (strC12 != null) {
            if (strC12.length() <= 0) {
                strC12 = null;
            }
            if (strC12 != null) {
                linkedHashMap.put("paymentSdkSubmitData", strC12);
            }
        }
        String strC13 = c("fromFastPay", map);
        if (strC13 != null) {
            if (strC13.length() <= 0) {
                strC13 = null;
            }
            if (strC13 != null) {
                linkedHashMap.put("fromFastPay", strC13);
            }
        }
        String strC14 = c("totalFee", map);
        if (strC14 != null) {
            if (strC14.length() <= 0) {
                strC14 = null;
            }
            if (strC14 != null) {
                linkedHashMap.put("fastPayAmount", strC14);
            }
        }
        if (strC3 != null && strC3.length() != 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "40576318")) {
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue3);
                Boolean boolValueOf2 = Boolean.valueOf(z);
                Object[] objArr = new Object[10];
                objArr[0] = this;
                objArr[1] = strC3;
                objArr[2] = str4;
                objArr[3] = strC5;
                objArr[c] = str;
                objArr[5] = str5;
                objArr[6] = boolValueOf;
                objArr[7] = boolValueOf2;
                objArr[8] = linkedHashMap;
                objArr[9] = map;
                return (RenderParams) iSurgeon2.surgeon$dispatch("40576318", objArr);
            }
            List listM = w.M(strC3, new String[]{","}, 0, 6);
            ArrayList arrayList = new ArrayList(s.m(listM));
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                arrayList.add(new BuyItem(w.X((String) it.next()).toString(), null, null, null, null, null, 62, null));
            }
            renderParams = new RenderParams(str4, "SELECTIVE_CARTS", arrayList, zBooleanValue3, z, strC5, str, str5, null, null, false, i.a(a("enablePreloadFromCart", map), Boolean.TRUE), false, false, linkedHashMap, 14080, null);
        } else if (list2 != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "627595464")) {
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
                Boolean boolValueOf4 = Boolean.valueOf(z);
                Object[] objArr2 = new Object[9];
                objArr2[0] = this;
                objArr2[1] = list2;
                objArr2[2] = str4;
                objArr2[3] = strC5;
                objArr2[c] = str;
                objArr2[5] = str5;
                objArr2[6] = boolValueOf3;
                objArr2[7] = boolValueOf4;
                objArr2[8] = linkedHashMap;
                return (RenderParams) iSurgeon3.surgeon$dispatch("627595464", objArr2);
            }
            renderParams = new RenderParams(str4, "SELECTIVE_CARTS", list2, zBooleanValue3, z, strC5, str, str5, null, null, false, false, false, false, linkedHashMap, 16128, null);
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1926125012")) {
                Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue3);
                Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue2);
                Boolean boolValueOf7 = Boolean.valueOf(z);
                Object[] objArr3 = new Object[10];
                objArr3[0] = this;
                objArr3[1] = map;
                objArr3[2] = str4;
                objArr3[3] = strC5;
                objArr3[c] = str;
                objArr3[5] = str5;
                objArr3[6] = boolValueOf5;
                objArr3[7] = boolValueOf6;
                objArr3[8] = boolValueOf7;
                objArr3[9] = linkedHashMap;
                return (RenderParams) iSurgeon4.surgeon$dispatch("1926125012", objArr3);
            }
            String strC15 = c("productId", map);
            String strC16 = c("quantity", map);
            if (strC16 == null) {
                strC16 = c("q", map);
            }
            if (strC16 == null) {
                str3 = "1";
            } else {
                if (strC16.length() > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= strC16.length()) {
                            str3 = strC16;
                            break;
                        }
                        if (!Character.isDigit(strC16.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
                if (str3 == null) {
                    str3 = "1";
                }
            }
            String str6 = str3;
            String strC17 = c("skuId", map);
            String strC18 = c("logisticService", map);
            Pair pair = new Pair("skuAttr", c("skuAttr", map));
            Pair pair2 = new Pair("selectPromiseInstance", c("INTENTEXTRA_SELECT_PROMISE_INSTANCE", map));
            Pair pair3 = new Pair("itemCondition", c("INTENTEXTRA_ITEM_CONDITION", map));
            Pair pair4 = new Pair("carAdditionalInfo", c("carAdditionalInfo", map));
            Pair pair5 = new Pair("customizeInfoId", c("customizeInfoId", map));
            Pair[] pairArr = new Pair[5];
            pairArr[0] = pair;
            pairArr[1] = pair2;
            pairArr[2] = pair3;
            pairArr[3] = pair4;
            pairArr[c] = pair5;
            LinkedHashMap linkedHashMapK = i0.k(pairArr);
            String strC19 = c("pdpBuyParams", map);
            if (strC19 != null) {
                try {
                    JSONObject object = JSON.parseObject(strC19);
                    if (object != null && (obj2 = object.get("pdpItemAttrs")) != null) {
                        linkedHashMapK.put("pdpItemAttrs", obj2);
                    }
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(g.a(th2));
                }
                Result.box-impl(obj);
            }
            linkedHashMap.put("promotionId", c("promotionId", map));
            linkedHashMap.put("promotionType", c("promotionType", map));
            linkedHashMap.put("promotionMode", c("promotionMode", map));
            Boolean boolA4 = a("isVirtualTypeProduct", map);
            linkedHashMap.put("isVirtualProduct", Boolean.valueOf(boolA4 != null ? boolA4.booleanValue() : false));
            linkedHashMap.put("interactionInfo", c("interactionStr", map));
            String strC20 = c("addSourceChannel", map);
            if (strC20 != null) {
                linkedHashMap.put("pdp-spm", strC20);
            }
            String strC21 = c("pdpBuyParams", map);
            if (strC21 != null) {
                linkedHashMap.put("pdpBuyParams", strC21);
            }
            String strC22 = c("bundleId", map);
            String strC23 = c("bundleItemsJsonStr", map);
            Boolean boolA5 = a("enablePreload", map);
            Boolean bool = Boolean.TRUE;
            renderParams = new RenderParams(str4, "BUY_NOW", q.b(new BuyItem(null, strC15, str6, strC17, strC18, linkedHashMapK, 1, null)), zBooleanValue3, z, strC5, str, str5, strC22, strC23, zBooleanValue2, false, i.a(boolA5, bool), i.a(a("enablePreloadSemi", map), bool), linkedHashMap, 2048, null);
        }
        return renderParams;
    }

    public final String c(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822445950")) {
            return (String) iSurgeon.surgeon$dispatch("1822445950", new Object[]{this, map, str});
        }
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        String str2 = obj instanceof String ? (String) obj : null;
        return str2 == null ? obj.toString() : str2;
    }
}
