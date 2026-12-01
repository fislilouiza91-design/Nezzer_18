package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hx.h a(@Nullable JSONObject jSONObject) {
        Object obj;
        Object obj2;
        Object obj3;
        Set<String> setKeySet;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543431249")) {
            return (hx.h) iSurgeon.surgeon$dispatch("543431249", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return new hx.h(0);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            obj = Result.constructor-impl(jSONObject.getJSONObject("models"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 != null && (setKeySet = jSONObject2.keySet()) != null) {
            for (String str : setKeySet) {
                try {
                    obj4 = Result.constructor-impl(jSONObject2.getJSONObject(str));
                } catch (Throwable th2) {
                    obj4 = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj4)) {
                    obj4 = null;
                }
                JSONObject jSONObject3 = (JSONObject) obj4;
                if (jSONObject3 != null) {
                    kotlin.jvm.internal.i.e(str, "key");
                    hx.e eVar = new hx.e(str, jSONObject3);
                    if (str.equals("topStickyHeader")) {
                        arrayList.add(eVar);
                    } else {
                        arrayList2.add(eVar);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        try {
            obj2 = Result.constructor-impl(jSONObject.getJSONObject("filterModel"));
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(kotlin.g.a(th3));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject jSONObject4 = (JSONObject) obj2;
        if (jSONObject4 != null) {
            arrayList3.add(new hx.e("filterModel", jSONObject4));
        }
        arrayList3.addAll(arrayList2);
        try {
            obj3 = Result.constructor-impl(jSONObject.getJSONObject("tab"));
        } catch (Throwable th4) {
            obj3 = Result.constructor-impl(kotlin.g.a(th4));
        }
        JSONObject jSONObject5 = (JSONObject) (Result.isFailure-impl(obj3) ? null : obj3);
        if (jSONObject5 != null) {
            arrayList3.add(new hx.e("tab", jSONObject5));
        }
        return new hx.h(arrayList, arrayList3);
    }
}
