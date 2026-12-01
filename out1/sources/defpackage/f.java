package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Stack;
import java.util.UUID;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f13235a = new f();

    public static void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable JSONObject jSONObject) {
        Object obj;
        i.f(str, "pageName");
        i.f(str2, "actionName");
        i.f(str3, "errorCode");
        if (w.E(str)) {
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("actionPage", str);
            linkedHashMap.put("actionName", str2);
            linkedHashMap.put("code", str3);
            linkedHashMap.put("message", str4);
            linkedHashMap.put("traceId", str5);
            f(jSONObject, linkedHashMap);
            e(linkedHashMap);
            ke.i.t("Page_GeneralUserAction", "Page_GeneralUserAction_Failure", linkedHashMap);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            i.l(th3.getMessage(), "Error committing failure: ");
        }
    }

    public static /* synthetic */ void b(f fVar, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, int i10) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            jSONObject = null;
        }
        fVar.getClass();
        a(str, str2, str3, str4, str5, jSONObject);
    }

    public static void c(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject, long j10) {
        Object obj;
        i.f(str, "pageName");
        i.f(str2, "actionName");
        if (w.E(str)) {
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("actionPage", str);
            linkedHashMap.put("actionName", str2);
            if (j10 == 0) {
                j10 = 1;
            }
            linkedHashMap.put("costTime", String.valueOf(j10));
            linkedHashMap.put("traceId", str4);
            f(jSONObject, linkedHashMap);
            linkedHashMap.put("message", str3);
            e(linkedHashMap);
            ke.i.t("Page_GeneralUserAction", "Page_GeneralUserAction_Success", linkedHashMap);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            i.l(th3.getMessage(), "Error committing success: ");
        }
    }

    public static /* synthetic */ void d(f fVar, String str, String str2, long j10, String str3, String str4, JSONObject jSONObject, int i10) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            jSONObject = null;
        }
        fVar.getClass();
        c(str, str2, str3, str4, jSONObject, j10);
    }

    public static void e(LinkedHashMap linkedHashMap) {
        Object obj;
        try {
            Stack<String> stack = ke.i.f14427b;
            linkedHashMap.put("pageId", stack.isEmpty() ? null : stack.peek());
            linkedHashMap.put("actionId", UUID.randomUUID().toString());
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            i.l(th3.getMessage(), "Error injecting default params: ");
        }
    }

    public static void f(JSONObject jSONObject, LinkedHashMap linkedHashMap) {
        if (jSONObject == null) {
            return;
        }
        try {
            com.alibaba.fastjson.JSONObject jSONObject2 = new com.alibaba.fastjson.JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            i.e(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.optString(next));
            }
            linkedHashMap.put("extraInfo", jSONObject2.toJSONString());
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
