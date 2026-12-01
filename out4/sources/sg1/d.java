package sg1;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.d0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @Nullable
    public static Boolean c;

    @Nullable
    public static Boolean d;
    public static a e;
    public static c f;
    public static Intent g;

    @Nullable
    public static Object h;

    public static final void a(d dVar, Context context, ArrayList arrayList, boolean z) {
        dVar.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String string = new JSONObject(str).getString("productId");
                kotlin.jvm.internal.i.e(string, "sku");
                kotlin.jvm.internal.i.e(str, FirebaseAnalytics.Event.PURCHASE);
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException unused) {
            }
        }
        g gVar = g.a;
        Object obj = h;
        g gVar2 = g.a;
        LinkedHashMap linkedHashMap = null;
        if (!dh1.a.b(g.class)) {
            try {
                LinkedHashMap linkedHashMapJ = gVar2.j(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList2) {
                    if (!linkedHashMapJ.containsKey(str2)) {
                        arrayList3.add(str2);
                    }
                }
                linkedHashMapJ.putAll(gVar2.g(context, arrayList3, obj, z));
                linkedHashMap = linkedHashMapJ;
            } catch (Throwable th) {
                dh1.a.a(g.class, th);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 != null) {
                com.facebook.appevents.internal.h.a(str5, str4, z);
            }
        }
    }

    @JvmStatic
    public static final void b() {
        a.getClass();
        if (c == null) {
            Boolean boolValueOf = Boolean.valueOf(k.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
            c = boolValueOf;
            if (!boolValueOf.equals(Boolean.FALSE)) {
                d = Boolean.valueOf(k.a("com.android.billingclient.api.ProxyBillingActivity") != null);
                g gVar = g.a;
                if (!dh1.a.b(g.class)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = g.e;
                        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        } else if (jCurrentTimeMillis - j > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        dh1.a.a(g.class, th);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                kotlin.jvm.internal.i.e(intent, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
                g = intent;
                e = new a();
                f = new c();
            }
        }
        if (kotlin.jvm.internal.i.a(c, Boolean.FALSE)) {
            return;
        }
        com.facebook.appevents.internal.h hVar = com.facebook.appevents.internal.h.a;
        o oVarB = FetchedAppSettingsManager.b(p.b());
        if (oVarB != null && d0.c() && oVarB.i && b.compareAndSet(false, true)) {
            Context contextA = p.a();
            if (contextA instanceof Application) {
                Application application = (Application) contextA;
                c cVar = f;
                if (cVar == null) {
                    kotlin.jvm.internal.i.o("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(cVar);
                Intent intent2 = g;
                if (intent2 == null) {
                    kotlin.jvm.internal.i.o(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                    throw null;
                }
                a aVar = e;
                if (aVar != null) {
                    contextA.bindService(intent2, aVar, 1);
                } else {
                    kotlin.jvm.internal.i.o("serviceConnection");
                    throw null;
                }
            }
        }
    }
}
