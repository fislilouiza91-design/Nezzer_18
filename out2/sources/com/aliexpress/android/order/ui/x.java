package com.aliexpress.android.order.ui;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final x a = new x();

    public final String a(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305800394")) {
            return (String) iSurgeon.surgeon$dispatch("-305800394", new Object[]{this, strArr});
        }
        for (String str : strArr) {
            if (str != null && !kotlin.text.w.E(str)) {
                return str;
            }
        }
        return null;
    }

    @NotNull
    public final x70.g b(@NotNull OrderListActivity$onCreate$params$1 orderListActivity$onCreate$params$1) {
        Map mapE;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289643405")) {
            return (x70.g) iSurgeon.surgeon$dispatch("-1289643405", new Object[]{this, orderListActivity$onCreate$params$1});
        }
        String str = (String) orderListActivity$onCreate$params$1.invoke("orderSearchClientParams");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1835424260")) {
            mapE = (Map) iSurgeon2.surgeon$dispatch("1835424260", new Object[]{this, str});
        } else if (str == null || kotlin.text.w.E(str)) {
            mapE = kotlin.collections.i0.e();
        } else {
            try {
                obj = Result.constructor-impl(JSON.parseObject(str));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null) {
                mapE = kotlin.collections.i0.e();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String string = jSONObject.getString("filterTime");
                if (string != null) {
                    String str2 = kotlin.text.w.E(string) ? null : string;
                    if (str2 != null) {
                        linkedHashMap.put("filterTime", str2);
                    }
                }
                String string2 = jSONObject.getString("BAR_ONLY_TITLE");
                if (string2 != null) {
                    linkedHashMap.put("BAR_ONLY_TITLE", string2);
                }
                mapE = linkedHashMap;
            }
        }
        String strA = a((String) orderListActivity$onCreate$params$1.invoke("orderStatus"), (String) orderListActivity$onCreate$params$1.invoke("currentOrderStatus"));
        if (strA == null) {
            strA = "aeAllOrders";
        }
        return new x70.g(40, strA, a((String) orderListActivity$onCreate$params$1.invoke("searchKeywords"), (String) orderListActivity$onCreate$params$1.invoke("searchWord")), a((String) mapE.get("filterTime"), (String) orderListActivity$onCreate$params$1.invoke("filterTime"), (String) orderListActivity$onCreate$params$1.invoke("timeOption")), null, "true".equalsIgnoreCase(a((String) mapE.get("BAR_ONLY_TITLE"), (String) orderListActivity$onCreate$params$1.invoke("BAR_ONLY_TITLE"))));
    }
}
