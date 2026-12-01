package i70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Stack;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();

    public static void a(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, int i) {
        k kVar = a;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            jSONObject = null;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1631524891")) {
            iSurgeon.surgeon$dispatch("1631524891", new Object[]{kVar, str, str2, str3, str4, str5, jSONObject});
            return;
        }
        if (w.E(str)) {
            return;
        }
        try {
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("actionPage", str), new Pair("actionName", str2), new Pair("code", str3), new Pair("message", str4), new Pair("traceId", str5)});
            kVar.d(jSONObject, linkedHashMapK);
            kVar.c(linkedHashMapK);
            ke.i.t("Page_GeneralUserAction", "Page_GeneralUserAction_Failure", linkedHashMapK);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void b(String str, String str2, long j, String str3, String str4, JSONObject jSONObject, int i) {
        k kVar = a;
        String str5 = (i & 8) != 0 ? null : str3;
        String str6 = (i & 16) != 0 ? null : str4;
        JSONObject jSONObject2 = (i & 32) == 0 ? jSONObject : null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476163762")) {
            iSurgeon.surgeon$dispatch("1476163762", new Object[]{kVar, str, str2, Long.valueOf(j), str5, str6, jSONObject2});
            return;
        }
        if (w.E(str)) {
            return;
        }
        try {
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("actionPage", str), new Pair("actionName", str2), new Pair("costTime", String.valueOf(j == 0 ? 1L : j)), new Pair("traceId", str6), new Pair("message", str5)});
            kVar.d(jSONObject2, linkedHashMapK);
            kVar.c(linkedHashMapK);
            ke.i.t("Page_GeneralUserAction", "Page_GeneralUserAction_Success", linkedHashMapK);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881292329")) {
            iSurgeon.surgeon$dispatch("-881292329", new Object[]{this, linkedHashMap});
            return;
        }
        try {
            Stack stack = ke.i.b;
            linkedHashMap.put("pageId", stack.isEmpty() ? null : (String) stack.peek());
            linkedHashMap.put("actionId", UUID.randomUUID().toString());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void d(JSONObject jSONObject, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736455550")) {
            iSurgeon.surgeon$dispatch("736455550", new Object[]{this, jSONObject, linkedHashMap});
            return;
        }
        if (jSONObject != null) {
            try {
                com.alibaba.fastjson.JSONObject jSONObject2 = new com.alibaba.fastjson.JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.i.e(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.optString(next));
                }
                linkedHashMap.put("extraInfo", jSONObject2.toJSONString());
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
