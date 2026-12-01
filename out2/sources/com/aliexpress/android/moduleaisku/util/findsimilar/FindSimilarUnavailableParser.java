package com.aliexpress.android.moduleaisku.util.findsimilar;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.d0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kotlin.sequences.e;
import kotlin.sequences.v;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FindSimilarUnavailableParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final FindSimilarUnavailableParser a = new FindSimilarUnavailableParser();

    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    public final boolean a(JSONObject jSONObject) {
        boolean zBooleanValue;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975819896")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-975819896", new Object[]{this, jSONObject})).booleanValue();
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        Object obj = null;
        JSONArray jSONArray = (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("right")) == null) ? null : jSONObject2.getJSONArray("buttons");
        if (jSONArray == null) {
            return false;
        }
        IntRange intRangeE = h.e(0, jSONArray.size());
        ArrayList arrayList = new ArrayList();
        d0 it = intRangeE.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(it.c());
            if (jSONObject4 != null) {
                arrayList.add(jSONObject4);
            }
        }
        for (Object obj2 : arrayList) {
            JSONObject jSONObject5 = (JSONObject) obj2;
            String string = jSONObject5.getString("type");
            if (string == null) {
                string = jSONObject5.getString("buttonType");
            }
            if ("findSimilar".equalsIgnoreCase(string)) {
                obj = obj2;
                break;
            }
        }
        JSONObject jSONObject6 = (JSONObject) obj;
        if (jSONObject6 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "656868033")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("656868033", new Object[]{this, jSONObject6})).booleanValue();
            } else {
                Object obj3 = jSONObject6.get("show");
                if (obj3 == null) {
                    zBooleanValue = true;
                } else if (obj3 instanceof Boolean) {
                    zBooleanValue = ((Boolean) obj3).booleanValue();
                } else if (!(obj3 instanceof Number) ? !(obj3 instanceof String) || ((String) obj3).equalsIgnoreCase("true") || obj3.equals("1") : ((Number) obj3).intValue() != 0) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        Set setEntrySet;
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1552249826")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1552249826", new Object[]{this, jSONObject})).booleanValue();
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && (setEntrySet = jSONObject2.entrySet()) != null) {
            e.a aVar = new e.a(v.f(v.k(y.y(setEntrySet), new l<Map.Entry<String, Object>, JSONObject>() { // from class: com.aliexpress.android.moduleaisku.util.findsimilar.FindSimilarUnavailableParser$isUnavailable$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Nullable
                public final JSONObject invoke(@NotNull Map.Entry<String, Object> entry) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-296751559")) {
                        return (JSONObject) iSurgeon2.surgeon$dispatch("-296751559", new Object[]{this, entry});
                    }
                    i.f(entry, "it");
                    Object value = entry.getValue();
                    if (value instanceof JSONObject) {
                        return (JSONObject) value;
                    }
                    return null;
                }
            }), new l<JSONObject, Boolean>() { // from class: com.aliexpress.android.moduleaisku.util.findsimilar.FindSimilarUnavailableParser$isUnavailable$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Boolean invoke(@NotNull JSONObject jSONObject3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-850610192")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("-850610192", new Object[]{this, jSONObject3});
                    }
                    i.f(jSONObject3, "it");
                    return Boolean.valueOf(i.a(jSONObject3.getString("compName"), "galaxy_bottom_bar"));
                }
            }));
            do {
                if (!aVar.hasNext()) {
                    z = false;
                    break;
                }
            } while (!a((JSONObject) aVar.next()));
            z2 = z;
        }
        obj = Result.constructor-impl(Boolean.valueOf(z2));
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
