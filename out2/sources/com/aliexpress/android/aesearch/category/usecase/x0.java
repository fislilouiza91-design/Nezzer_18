package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<hx.m> a(@Nullable JSONArray jSONArray) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627793946")) {
            return (List) iSurgeon.surgeon$dispatch("-1627793946", new Object[]{this, jSONArray});
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        IntRange intRangeE = kotlin.ranges.h.e(0, jSONArray.size());
        ArrayList arrayList = new ArrayList();
        kotlin.collections.d0 it = intRangeE.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(it.c());
                kotlin.jvm.internal.i.e(jSONObject, "items.getJSONObject(index)");
                obj = Result.constructor-impl(b(jSONObject));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            hx.m mVar = (hx.m) obj;
            if (mVar != null) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    public final hx.m b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485034044")) {
            return (hx.m) iSurgeon.surgeon$dispatch("-485034044", new Object[]{this, jSONObject});
        }
        String string = jSONObject.getString("id");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject.getString("title");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("subTitle");
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("image");
        String string4 = jSONObject2 != null ? jSONObject2.getString("cornerIcon") : null;
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        String string5 = jSONObject.getString("titleType");
        if (string5 == null) {
            string5 = InitSecurityBridge.BLANK_STRING;
        }
        String string6 = jSONObject.getString("titleColor");
        if (string6 == null) {
            string6 = InitSecurityBridge.BLANK_STRING;
        }
        String string7 = jSONObject.getString("bgdColor");
        if (string7 == null) {
            string7 = InitSecurityBridge.BLANK_STRING;
        }
        String string8 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
        if (string8 == null) {
            string8 = InitSecurityBridge.BLANK_STRING;
        }
        String string9 = jSONObject.getString("feedsSwitch668");
        if (string9 != null) {
            str = string9;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("appUrlParams");
        JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
        return new hx.m(string, string2, string3, string4, string5, string6, string7, string8, str, jSONObject3, jSONObject4 != null ? jSONObject4.getJSONObject("utLogMap") : null);
    }
}
