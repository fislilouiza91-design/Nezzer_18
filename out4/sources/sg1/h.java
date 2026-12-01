package sg1;

import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.p;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h {
    public static SharedPreferences b;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final CopyOnWriteArraySet c = new CopyOnWriteArraySet();

    @NotNull
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    @JvmStatic
    public static final boolean d() {
        if (dh1.a.b(h.class)) {
            return false;
        }
        try {
            a.f();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.i.o("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
            if (j != 0 && jCurrentTimeMillis - j < RemoteMessageConst.DEFAULT_TTL) {
                return false;
            }
            SharedPreferences sharedPreferences2 = b;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", jCurrentTimeMillis).apply();
                return true;
            }
            kotlin.jvm.internal.i.o("sharedPreferences");
            throw null;
        } catch (Throwable th) {
            dh1.a.a(h.class, th);
            return false;
        }
    }

    @JvmStatic
    public static final void e(@NotNull ConcurrentHashMap concurrentHashMap, @NotNull ConcurrentHashMap concurrentHashMap2) {
        if (dh1.a.b(h.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(concurrentHashMap, "purchaseDetailsMap");
            kotlin.jvm.internal.i.f(concurrentHashMap2, "skuDetailsMap");
            h hVar = a;
            hVar.f();
            LinkedHashMap linkedHashMapC = hVar.c(hVar.a(concurrentHashMap), concurrentHashMap2);
            if (dh1.a.b(hVar)) {
                return;
            }
            try {
                for (Map.Entry entry : linkedHashMapC.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str != null && str2 != null) {
                        com.facebook.appevents.internal.h.a(str, str2, false);
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(hVar, th);
            }
        } catch (Throwable th2) {
            dh1.a.a(h.class, th2);
        }
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final HashMap a(@NotNull ConcurrentHashMap concurrentHashMap) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(concurrentHashMap, "purchaseDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = i0.q(concurrentHashMap).entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                copyOnWriteArraySet = c;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken")) {
                        String string = jSONObject.getString("purchaseToken");
                        if (d.containsKey(string)) {
                            concurrentHashMap.remove(str);
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) string);
                            sb.append(';');
                            sb.append(jCurrentTimeMillis);
                            copyOnWriteArraySet.add(sb.toString());
                        }
                    }
                } catch (Exception unused) {
                }
            }
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).apply();
                return new HashMap(concurrentHashMap);
            }
            kotlin.jvm.internal.i.o("sharedPreferences");
            throw null;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void b() {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.i.o("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j == 0) {
                SharedPreferences sharedPreferences2 = b;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    return;
                } else {
                    kotlin.jvm.internal.i.o("sharedPreferences");
                    throw null;
                }
            }
            if (jCurrentTimeMillis - j > 604800) {
                ConcurrentHashMap concurrentHashMap = d;
                Iterator it = i0.q(concurrentHashMap).entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    copyOnWriteArraySet = c;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    if (jCurrentTimeMillis - jLongValue > 86400) {
                        copyOnWriteArraySet.remove(str + ';' + jLongValue);
                        concurrentHashMap.remove(str);
                    }
                }
                SharedPreferences sharedPreferences3 = b;
                if (sharedPreferences3 != null) {
                    sharedPreferences3.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                } else {
                    kotlin.jvm.internal.i.o("sharedPreferences");
                    throw null;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final LinkedHashMap c(@NotNull HashMap map, @NotNull ConcurrentHashMap concurrentHashMap) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(map, "purchaseDetailsMap");
            kotlin.jvm.internal.i.f(concurrentHashMap, "skuDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) concurrentHashMap.get(str);
                if (jSONObject != null && jSONObject.has("purchaseTime")) {
                    try {
                        if (jCurrentTimeMillis - (jSONObject.getLong("purchaseTime") / 1000) <= 86400 && jSONObject2 != null) {
                            String string = jSONObject.toString();
                            kotlin.jvm.internal.i.e(string, "purchaseDetail.toString()");
                            String string2 = jSONObject2.toString();
                            kotlin.jvm.internal.i.e(string2, "skuDetail.toString()");
                            linkedHashMap.put(string, string2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final void f() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = p.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
                sharedPreferences.edit().clear().apply();
                sharedPreferences2.edit().clear().apply();
            }
            SharedPreferences sharedPreferences3 = p.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            kotlin.jvm.internal.i.e(sharedPreferences3, "getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)");
            b = sharedPreferences3;
            CopyOnWriteArraySet copyOnWriteArraySet = c;
            Set<String> stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
            if (stringSet == null) {
                stringSet = new HashSet<>();
            }
            copyOnWriteArraySet.addAll(stringSet);
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                List listM = w.M((String) it.next(), new String[]{";"}, 2, 2);
                d.put(listM.get(0), Long.valueOf(Long.parseLong((String) listM.get(1))));
            }
            b();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
