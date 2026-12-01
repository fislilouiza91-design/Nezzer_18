package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953317494")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("953317494", new Object[]{this, jSONObject, str})).booleanValue();
        }
        if (jSONObject.containsKey(str)) {
            return jSONObject.getBooleanValue(str);
        }
        return true;
    }

    @NotNull
    public final hx.f b(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        EmptyList emptyList;
        EmptyList emptyList2;
        Iterator it;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500554705")) {
            return (hx.f) iSurgeon.surgeon$dispatch("-500554705", new Object[]{this, jSONObject});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return new hx.f(0);
        }
        String string = jSONObject.getString("title");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject.getString("id");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("selectedTab");
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        boolean booleanValue = jSONObject.getBooleanValue("hasMore");
        boolean booleanValue2 = jSONObject.getBooleanValue("hasViewAll");
        boolean zA = a(jSONObject, "enableFold");
        boolean zA2 = a(jSONObject, "enableExpand");
        String string4 = jSONObject.getString("expandContent");
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        int intValue = jSONObject.getIntValue("initialCount");
        String string5 = jSONObject.getString("expInfo");
        if (string5 == null) {
            string5 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("titleImageParam");
        String string6 = jSONObject3 != null ? jSONObject3.getString("cornerIcon") : null;
        if (string6 != null) {
            str = string6;
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("utLogMap") : null;
        JSONArray jSONArray = jSONObject.getJSONArray("items");
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str2 = string5;
        if (!InstrumentAPI.support(iSurgeon2, "-1563068060")) {
            jSONObject2 = jSONObject5;
            if (jSONArray == null || jSONArray.isEmpty()) {
                emptyList = EmptyList.INSTANCE;
            } else {
                IntRange intRangeE = kotlin.ranges.h.e(0, jSONArray.size());
                EmptyList arrayList = new ArrayList();
                for (Iterator it2 = intRangeE.iterator(); it2.hasNext(); it2 = it) {
                    try {
                        JSONObject jSONObject6 = jSONArray.getJSONObject(((kotlin.collections.d0) it2).c());
                        it = it2;
                        try {
                            kotlin.jvm.internal.i.e(jSONObject6, "items.getJSONObject(index)");
                            obj = Result.constructor-impl(c(jSONObject6));
                        } catch (Throwable th) {
                            th = th;
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        it = it2;
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    hx.g gVar = (hx.g) obj;
                    if (gVar != null) {
                        arrayList.add(gVar);
                    }
                }
                emptyList2 = arrayList;
            }
            return new hx.f(string, string2, string3, booleanValue, booleanValue2, zA, zA2, string4, intValue, str2, str, jSONObject2, emptyList2);
        }
        jSONObject2 = jSONObject5;
        emptyList = (List) iSurgeon2.surgeon$dispatch("-1563068060", new Object[]{this, jSONArray});
        emptyList2 = emptyList;
        return new hx.f(string, string2, string3, booleanValue, booleanValue2, zA, zA2, string4, intValue, str2, str, jSONObject2, emptyList2);
    }

    public final hx.g c(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091749894")) {
            return (hx.g) iSurgeon.surgeon$dispatch("2091749894", new Object[]{this, jSONObject});
        }
        String string2 = jSONObject.getString("id");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("title");
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        String string4 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        String string5 = jSONObject.getString("selectedIcon");
        if (string5 == null) {
            string5 = InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "184794680")) {
            string = (String) iSurgeon2.surgeon$dispatch("184794680", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("image");
            string = jSONObject2 != null ? jSONObject2.getString("cornerIcon") : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (string.length() <= 0) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("imageTagV2");
                string = jSONObject3 != null ? jSONObject3.getString("cornerIcon") : null;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
            }
        }
        String string6 = jSONObject.getString("titleType");
        if (string6 == null) {
            string6 = InitSecurityBridge.BLANK_STRING;
        }
        String string7 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
        if (string7 == null) {
            string7 = InitSecurityBridge.BLANK_STRING;
        }
        String string8 = jSONObject.getString("titleColor");
        if (string8 == null) {
            string8 = InitSecurityBridge.BLANK_STRING;
        }
        String string9 = jSONObject.getString("bgdColor");
        if (string9 == null) {
            string9 = InitSecurityBridge.BLANK_STRING;
        }
        String string10 = jSONObject.getString("subTitle");
        if (string10 == null) {
            string10 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
        String string11 = jSONObject.getString("feedsSwitch668");
        if (string11 != null) {
            str = string11;
        }
        return new hx.g(string2, string3, string4, string5, string, string6, string7, string8, string9, string10, jSONObject4, str, jSONObject.getJSONObject("appUrlParams"));
    }
}
