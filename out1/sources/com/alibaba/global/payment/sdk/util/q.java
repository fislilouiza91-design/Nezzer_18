package com.alibaba.global.payment.sdk.util;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703875663")) {
            return (String) iSurgeon.surgeon$dispatch("703875663", new Object[]{str, str2});
        }
        return b(str, str2) + "_Error";
    }

    @Nullable
    public static final String b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43514685")) {
            return (String) iSurgeon.surgeon$dispatch("43514685", new Object[]{str, str2});
        }
        if (str.length() == 0 || str2 == null || str2.length() == 0) {
            return str.length() == 0 ? str2 : str;
        }
        return ah1.e.a('_', str, str2);
    }

    public static final void c(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable Map map) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229826639")) {
            iSurgeon.surgeon$dispatch("-1229826639", new Object[]{jSONObject, map, str});
            return;
        }
        if ((str == null || str.length() == 0) && (jSONObject == null || jSONObject.isEmpty())) {
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("logKey") : null;
        String str3 = CodeInputView.EMPTY_TEXT;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-67174961")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-67174961", new Object[]{string, str});
        } else {
            str2 = b(string, str) + "_Click";
        }
        String string2 = jSONObject != null ? jSONObject.getString("spmC") : null;
        if (string2 != null) {
            str3 = string2;
        }
        p.c(str2, g(jSONObject, map), str3);
    }

    public static void d(JSONObject jSONObject, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534814234")) {
            iSurgeon.surgeon$dispatch("534814234", new Object[]{jSONObject, map, null});
            return;
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("logKey") : null;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        p.e(a(string, null), g(jSONObject, map));
    }

    public static final void e(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450379215")) {
            iSurgeon.surgeon$dispatch("-450379215", new Object[]{jSONObject, linkedHashMap, str});
            return;
        }
        if ((str == null || str.length() == 0) && (jSONObject == null || jSONObject.isEmpty())) {
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("logKey") : null;
        String str2 = CodeInputView.EMPTY_TEXT;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        String strA = a(string, str);
        String string2 = jSONObject != null ? jSONObject.getString("spmC") : null;
        if (string2 != null) {
            str2 = string2;
        }
        p.h(strA, g(jSONObject, linkedHashMap), str2);
    }

    public static final void f(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable Map map) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103472080")) {
            iSurgeon.surgeon$dispatch("-103472080", new Object[]{jSONObject, map, str});
            return;
        }
        if ((str == null || str.length() == 0) && (jSONObject == null || jSONObject.isEmpty())) {
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("logKey") : null;
        String str3 = CodeInputView.EMPTY_TEXT;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1000457444")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("1000457444", new Object[]{string, str});
        } else {
            str2 = b(string, str) + "_Exposure";
        }
        String string2 = jSONObject != null ? jSONObject.getString("spmC") : null;
        if (string2 != null) {
            str3 = string2;
        }
        p.h(str2, g(jSONObject, map), str3);
    }

    @NotNull
    public static final Map<String, String> g(@Nullable JSONObject jSONObject, @Nullable Map<String, String> map) {
        String strK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068364719")) {
            return (Map) iSurgeon.surgeon$dispatch("2068364719", new Object[]{jSONObject, map});
        }
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            jSONObject2.putAll(map);
        }
        jSONObject2.put(Log.FIELD_NAME_TIME, Long.valueOf(System.currentTimeMillis()));
        if (jSONObject == null || (strK = jSONObject.getString("sessionId")) == null) {
            strK = p.f11171a.k();
        }
        jSONObject2.put("sessionId", strK);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("clientBizAttribute", jSONObject2.toJSONString());
        linkedHashMap.put("serverBizAttribute", jSONObject != null ? jSONObject.getString("serverBizAttribute") : null);
        return linkedHashMap;
    }
}
