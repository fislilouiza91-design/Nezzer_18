package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static hx.c a(u uVar, JSONObject jSONObject) {
        EmptyList emptyList;
        EmptyList emptyList2;
        Object obj;
        uVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713510927")) {
            return (hx.c) iSurgeon.surgeon$dispatch("713510927", new Object[]{uVar, jSONObject, false});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return new hx.c(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
        }
        String string = jSONObject.getString("hasViewAll");
        String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
        JSONObject jSONObject3 = jSONObject.getJSONObject("trace");
        JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("utLogMap") : null;
        String string2 = jSONObject.getString("type");
        String str2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        String string3 = jSONObject.getString("selectedTab");
        String str3 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        JSONArray jSONArray = jSONObject.getJSONArray("items");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1888084597")) {
            if (jSONArray == null || jSONArray.isEmpty()) {
                emptyList = EmptyList.INSTANCE;
            } else {
                IntRange intRangeE = kotlin.ranges.h.e(0, jSONArray.size());
                EmptyList arrayList = new ArrayList();
                kotlin.collections.d0 it = intRangeE.iterator();
                while (it.hasNext()) {
                    try {
                        JSONObject jSONObject6 = jSONArray.getJSONObject(it.c());
                        kotlin.jvm.internal.i.e(jSONObject6, "items.getJSONObject(index)");
                        obj = Result.constructor-impl(uVar.b(jSONObject6));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    hx.d dVar = (hx.d) obj;
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                }
                emptyList2 = arrayList;
            }
            return new hx.c(str, jSONObject2, jSONObject3, jSONObject5, str2, str3, emptyList2, false);
        }
        emptyList = (List) iSurgeon2.surgeon$dispatch("1888084597", new Object[]{uVar, jSONArray});
        emptyList2 = emptyList;
        return new hx.c(str, jSONObject2, jSONObject3, jSONObject5, str2, str3, emptyList2, false);
    }

    public final hx.d b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153281544")) {
            return (hx.d) iSurgeon.surgeon$dispatch("-153281544", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("iconImage");
        String string = jSONObject.getString("id");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject.getString("title");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("titleType");
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        String string4 = jSONObject.getString("filterLabel");
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        String string5 = jSONObject.getString("selected");
        if (string5 == null) {
            string5 = InitSecurityBridge.BLANK_STRING;
        }
        String string6 = jSONObject.getString("priority");
        if (string6 == null) {
            string6 = InitSecurityBridge.BLANK_STRING;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("subFilters");
        JSONObject jSONObject3 = jSONObject.getJSONObject("trace");
        String string7 = jSONObject2 != null ? jSONObject2.getString("imageUrl") : null;
        if (string7 == null) {
            string7 = InitSecurityBridge.BLANK_STRING;
        }
        int intValue = jSONObject2 != null ? jSONObject2.getIntValue("width") : 0;
        int intValue2 = jSONObject2 != null ? jSONObject2.getIntValue("height") : 0;
        String string8 = jSONObject2 != null ? jSONObject2.getString("selectedImageUrl") : null;
        if (string8 == null) {
            string8 = InitSecurityBridge.BLANK_STRING;
        }
        String string9 = jSONObject.getString("existSelectedValue");
        if (string9 == null) {
            string9 = InitSecurityBridge.BLANK_STRING;
        }
        int i = intValue2;
        String string10 = jSONObject.getString("selectedTitle");
        if (string10 != null) {
            str = string10;
        }
        return new hx.d(string, string2, string3, string4, string5, string6, jSONArray, jSONObject3, string7, intValue, i, string8, string9, str, jSONObject.getJSONObject("appUrlParams"), jSONObject);
    }
}
