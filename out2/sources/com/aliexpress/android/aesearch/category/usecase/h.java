package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    @NotNull
    public final hx.b a(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject object = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645881414")) {
            return (hx.b) iSurgeon.surgeon$dispatch("-645881414", new Object[]{this, object});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1661196874")) {
            object = (JSONObject) iSurgeon2.surgeon$dispatch("-1661196874", new Object[]{this, object});
        } else if (object == null) {
            object = null;
        } else {
            JSONObject jSONObject5 = object.getJSONObject("body");
            if (jSONObject5 != null) {
                object = jSONObject5;
            }
            Object obj = object.get(AHEWrapperView.DATA);
            if (obj instanceof JSONObject) {
                object = (JSONObject) obj;
            } else if (obj instanceof String) {
                try {
                    object = JSON.parseObject((String) obj);
                } catch (Exception unused) {
                    object = null;
                }
            }
        }
        if (object == null) {
            return new hx.b(null, null, null, false, null, null, true, null, 8127);
        }
        boolean booleanValue = object.getBooleanValue("themeStyle");
        JSONObject jSONObject6 = booleanValue ? object.getJSONObject("themeTabs") : object.getJSONObject("categoryTabs");
        String string = jSONObject6 != null ? jSONObject6.getString("selectedTab") : null;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String str = string;
        JSONArray jSONArray = jSONObject6 != null ? jSONObject6.getJSONArray("items") : null;
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        JSONArray jSONArray2 = jSONArray;
        boolean zIsEmpty = jSONArray2.isEmpty();
        JSONObject jSONObject7 = object.getJSONObject("themeTabs");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "1342810790")) {
            JSONObject jSONObject8 = object.getJSONObject("fountainTabs");
            JSONArray jSONArray3 = jSONObject8 != null ? jSONObject8.getJSONArray("items") : null;
            if (jSONArray3 == null || jSONArray3.isEmpty() || (jSONObject3 = jSONArray3.getJSONObject(0)) == null) {
                jSONObject2 = null;
            } else {
                jSONObject4 = jSONObject3.getJSONObject("appUrlParams");
            }
            JSONObject jSONObject9 = object.getJSONObject("trace");
            return new hx.b(str, jSONArray2, jSONObject7, booleanValue, jSONObject2, jSONObject9 != null ? jSONObject9.getJSONObject("utLogMap") : null, zIsEmpty, object, 7936);
        }
        jSONObject4 = (JSONObject) iSurgeon3.surgeon$dispatch("1342810790", new Object[]{this, object});
        jSONObject2 = jSONObject4;
        JSONObject jSONObject10 = object.getJSONObject("trace");
        return new hx.b(str, jSONArray2, jSONObject7, booleanValue, jSONObject2, jSONObject10 != null ? jSONObject10.getJSONObject("utLogMap") : null, zIsEmpty, object, 7936);
    }
}
