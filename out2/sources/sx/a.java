package sx;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final rx.a a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1563353576") ? (rx.a) iSurgeon.surgeon$dispatch("1563353576", new Object[]{this, "[\"scenario\"]", "668", str, InitSecurityBridge.BLANK_STRING}) : new rx.a("20006", InitSecurityBridge.BLANK_STRING, i0.i(new Pair[]{new Pair("missingParams", "[\"scenario\"]"), new Pair("appId", "668"), new Pair("requestParams", str), new Pair("scenario", InitSecurityBridge.BLANK_STRING)}));
    }

    @NotNull
    public final rx.a b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621892077")) {
            return (rx.a) iSurgeon.surgeon$dispatch("-621892077", new Object[]{this, str, str2, str3, str4});
        }
        i.f(str3, "traceId");
        i.f(str4, "scenario");
        return new rx.a(str, str2, i0.i(new Pair[]{new Pair("traceId", str3), new Pair("scenario", str4)}));
    }

    @NotNull
    public final HashMap<String, String> c(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811873474")) {
            return (HashMap) iSurgeon.surgeon$dispatch("811873474", new Object[]{this, str, str2, map});
        }
        i.f(str, "code");
        i.f(str2, "message");
        HashMap<String, String> map2 = new HashMap<>();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("code", str);
        map2.put("message", str2);
        map2.put("harnessSearch", "true");
        return map2;
    }

    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473476470")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1473476470", new Object[]{this, str})).booleanValue();
        }
        return !(str == null || w.E(str));
    }

    @NotNull
    public final List e(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @Nullable List list, @Nullable List list2, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038414585")) {
            return (List) iSurgeon.surgeon$dispatch("-1038414585", new Object[]{this, jSONObject, jSONObject2, jSONObject3, list, list2, str, str2});
        }
        i.f(str, "traceId");
        i.f(str2, "scenario");
        if (jSONObject == null) {
            return q.b(b("10000", "originData is null", str, str2));
        }
        if (jSONObject2 == null) {
            return q.b(b("10002", "mods is null", str, str2));
        }
        if (jSONObject3 == null) {
            return q.b(b("10004", "pageInfo is null", str, str2));
        }
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            arrayList.add(b("10001", "templates is null or empty", str, str2));
        }
        if (list2 != null && !list2.isEmpty()) {
            return arrayList;
        }
        arrayList.add(b("10005", "listItems is null or empty", str, str2));
        return arrayList;
    }

    @NotNull
    public final List f(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject4, boolean z, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872231554")) {
            return (List) iSurgeon.surgeon$dispatch("1872231554", new Object[]{this, jSONObject, jSONObject2, jSONObject3, jSONArray, jSONObject4, Boolean.valueOf(z), str, "productList"});
        }
        if (jSONObject == null) {
            return q.b(b("10000", "originData is null", str, "productList"));
        }
        if (jSONObject2 == null) {
            return q.b(b("10002", "mods is null", str, "productList"));
        }
        if (!z && jSONObject3 == null) {
            return q.b(b("10004", "pageInfo is null", str, "productList"));
        }
        ArrayList arrayList = new ArrayList();
        if (!z && (jSONArray == null || jSONArray.isEmpty())) {
            arrayList.add(b("10001", "templates is null or empty", str, "productList"));
        }
        if (jSONObject4 == null) {
            arrayList.add(b("10003", "layoutInfo is null", str, "productList"));
        }
        return arrayList;
    }
}
