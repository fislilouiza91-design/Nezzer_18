package com.aliexpress.android.placeorder.repo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public final JSONObject a(@Nullable JSONObject jSONObject, @Nullable Map<String, ? extends JSONObject> map) {
        JSONObject jSONObject2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299591141")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1299591141", new Object[]{this, jSONObject, map});
        }
        if (map == null || map.isEmpty()) {
            return null;
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            return null;
        }
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            JSONObject jSONObject3 = jSONObject2.getJSONObject((String) entry.getKey());
            if (jSONObject3 != null) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                if (jSONObject4 != null) {
                    jSONObject4.putAll((Map) entry.getValue());
                } else {
                    jSONObject3.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, entry.getValue());
                }
            }
        }
        obj = Result.constructor-impl(jSONObject);
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final Map<String, JSONObject> b(@NotNull JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964543408")) {
            return (Map) iSurgeon.surgeon$dispatch("964543408", new Object[]{this, jSONObject});
        }
        kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArray = jSONObject.getJSONArray("components");
            if (jSONArray != null) {
                for (Object obj2 : jSONArray) {
                    kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    String string = jSONObject2.getString("componentId");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEWrapperView.DATA);
                    if (string != null && jSONObject3 != null) {
                        linkedHashMap.put(string, jSONObject3);
                    }
                }
            }
            obj = Result.constructor-impl(linkedHashMap);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Map) obj;
    }
}
