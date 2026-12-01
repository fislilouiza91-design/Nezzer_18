package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.GraphRequest;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class n {

    @NotNull
    public static final n a = new n();

    @NotNull
    public static final AtomicBoolean b;

    @NotNull
    public static final ConcurrentLinkedQueue<a> c;

    @NotNull
    public static final ConcurrentHashMap d;

    @Nullable
    public static Long e;

    @Nullable
    public static zg1.b f;

    public interface a {
        void onCompleted();
    }

    static {
        kotlin.jvm.internal.l.a.getOrCreateKotlinClass(n.class).getSimpleName();
        b = new AtomicBoolean(false);
        c = new ConcurrentLinkedQueue<>();
        d = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundleA = androidx.recyclerview.widget.c.a("platform", "android");
        com.facebook.p pVar = com.facebook.p.a;
        bundleA.putString(HianalyticsBaseData.SDK_VERSION, "17.0.2");
        bundleA.putString(ProtocolConst.KEY_FIELDS, "gatekeepers");
        String str = GraphRequest.j;
        GraphRequest graphRequestG = GraphRequest.c.g(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        graphRequestG.d = bundleA;
        JSONObject jSONObject = graphRequestG.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @JvmStatic
    public static final boolean b(@NotNull String str, @Nullable String str2, boolean z) {
        HashMap map;
        ConcurrentHashMap<String, zg1.a> concurrentHashMap;
        Boolean bool;
        kotlin.jvm.internal.i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        a.getClass();
        ArrayList<zg1.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = d;
        if (concurrentHashMap2.containsKey(str2)) {
            zg1.b bVar = f;
            if (bVar != null && (concurrentHashMap = bVar.a.get(str2)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator<Map.Entry<String, zg1.a>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue());
                }
            }
            if (arrayList != null) {
                map = new HashMap();
                for (zg1.a aVar : arrayList) {
                    map.put(aVar.a, Boolean.valueOf(aVar.b));
                }
            } else {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str2);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    kotlin.jvm.internal.i.e(next, "key");
                    map2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                zg1.b bVar2 = f;
                if (bVar2 == null) {
                    bVar2 = new zg1.b();
                }
                ArrayList<zg1.a> arrayList2 = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    arrayList2.add(new zg1.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap<String, zg1.a> concurrentHashMap3 = new ConcurrentHashMap<>();
                for (zg1.a aVar2 : arrayList2) {
                    concurrentHashMap3.put(aVar2.a, aVar2);
                }
                bVar2.a.put(str2, concurrentHashMap3);
                f = bVar2;
                map = map2;
            }
        } else {
            map = new HashMap();
        }
        return (map.containsKey(str) && (bool = (Boolean) map.get(str)) != null) ? bool.booleanValue() : z;
    }

    @JvmStatic
    public static final synchronized void c(@Nullable FeatureManager.c cVar) {
        if (cVar != null) {
            try {
                c.add(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strB = com.facebook.p.b();
        n nVar = a;
        Long l = e;
        nVar.getClass();
        if (l != null && System.currentTimeMillis() - l.longValue() < 3600000 && d.containsKey(strB)) {
            e();
            return;
        }
        Context contextA = com.facebook.p.a();
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strB}, 1));
        JSONObject jSONObject = null;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!p0.A(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                com.facebook.p pVar = com.facebook.p.a;
            }
            if (jSONObject != null) {
                d(strB, jSONObject);
            }
        }
        Executor executorD = com.facebook.p.d();
        if (b.compareAndSet(false, true)) {
            executorD.execute(new com.aliexpress.module.launcher.biz.task.e(contextA, strB, str));
        }
    }

    @JvmStatic
    @VisibleForTesting(otherwise = 2)
    @NotNull
    public static final synchronized JSONObject d(@NotNull String str, @Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = (JSONObject) d.get(str);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            int i = 0;
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray == null ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                    } catch (JSONException unused) {
                        p0 p0Var = p0.a;
                        com.facebook.p pVar = com.facebook.p.a;
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            d.put(str, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<a> concurrentLinkedQueue = c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            a aVarPoll = concurrentLinkedQueue.poll();
            if (aVarPoll != null) {
                handler.post(new com.aliexpress.android.placeorder.ui.popup.k(aVarPoll, 1));
            }
        }
    }
}
