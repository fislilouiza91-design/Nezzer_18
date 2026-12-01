package l71;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.debug.a0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.taobao.orange.util.MD5Util;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import o71.c;
import o71.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xi1.g;
import xk1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAEGTFirebaseMgr.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEGTFirebaseMgr.kt\ncom/aliexpress/traffic/sdk/event/firebase/AEGTFirebaseMgr\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,332:1\n215#2:333\n216#2:336\n37#3,2:334\n*S KotlinDebug\n*F\n+ 1 AEGTFirebaseMgr.kt\ncom/aliexpress/traffic/sdk/event/firebase/AEGTFirebaseMgr\n*L\n188#1:333\n188#1:336\n220#1:334,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0096a c = new C0096a();

    @Nullable
    public static volatile a d;
    public boolean a;

    @Nullable
    public String b = "";

    /* JADX INFO: renamed from: l71.a$a, reason: collision with other inner class name */
    public static final class C0096a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-406765230")) {
                return (a) iSurgeon.surgeon$dispatch("-406765230", new Object[]{this});
            }
            if (a.d == null) {
                synchronized (a.class) {
                    try {
                        if (a.d == null) {
                            a.d = new a();
                        }
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            a aVar = a.d;
            i.c(aVar);
            return aVar;
        }
    }

    public static void a(a aVar, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453404554")) {
            iSurgeon.surgeon$dispatch("453404554", new Object[]{aVar, gVar});
            return;
        }
        i.f(aVar, "this$0");
        i.f(gVar, "task");
        if (gVar.o()) {
            aVar.b = (String) gVar.k();
        }
        c.c("AEFirebase", "init,firebaseId:" + aVar.b);
    }

    public static void b(Context context, String str, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096396735")) {
            iSurgeon.surgeon$dispatch("2096396735", new Object[]{context, str, gVar});
            return;
        }
        i.f(gVar, "task");
        if (gVar.o()) {
            FirebaseAnalytics.getInstance(context).setUserProperty("c_id", (String) gVar.k());
            HashMap map = new HashMap();
            map.put("c_id", gVar.k());
            e.b(map);
        } else {
            HashMap map2 = new HashMap();
            map2.put("c_id", "");
            e.b(map2);
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("setUserId,userId:", str, ",c_id:");
        sbA.append((String) gVar.k());
        c.c("AEFirebase", sbA.toString());
    }

    @JvmStatic
    @NotNull
    public static final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1796781386") ? (a) iSurgeon.surgeon$dispatch("1796781386", new Object[0]) : c.a();
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311031840")) {
            return (String) iSurgeon.surgeon$dispatch("1311031840", new Object[]{this});
        }
        String strK = FirebaseMessaging.getInstance().getToken().k();
        if (strK == null) {
            strK = "";
        }
        c.a("AEFirebase", "getToken() return ".concat(strK));
        return strK;
    }

    public final void e(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898851477")) {
            iSurgeon.surgeon$dispatch("898851477", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        try {
            c.c("AEFirebase", "initialize start,threadName:" + Thread.currentThread().getName());
            if (this.a) {
                return;
            }
            mk1.e.g(context);
            this.a = true;
            if (o71.a.a()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1813921420")) {
                    iSurgeon2.surgeon$dispatch("1813921420", new Object[]{this, context});
                } else {
                    FirebaseAnalytics.getInstance(context).getAppInstanceId().c(new androidx.credentials.playservices.g(this));
                }
                boolean zA = o71.a.a();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1110062775")) {
                    iSurgeon3.surgeon$dispatch("1110062775", new Object[]{this, Boolean.valueOf(zA)});
                } else {
                    b.a(zA);
                }
                c.c("AEFirebase", "initialize end,threadName:" + Thread.currentThread().getName());
            }
        } catch (Exception e) {
            c.b("AEFirebase", "initialize,error:" + e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(@Nullable String str, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938366994")) {
            iSurgeon.surgeon$dispatch("-1938366994", new Object[]{this, str, map});
            return;
        }
        if (o71.a.a() && !TextUtils.isEmpty(str)) {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                k71.b bVar = (k71.b) entry.getKey();
                Object value = entry.getValue();
                c.c("AEFirebase", "Processing logEvent key: " + bVar.a() + " with value: " + value);
                if (bVar.equals(k71.b.b)) {
                    bundle.putString("transaction_id", value instanceof String ? (String) value : null);
                } else if (bVar.equals(k71.b.c)) {
                    bundle.putString(FirebaseAnalytics.Param.CURRENCY, value instanceof String ? (String) value : null);
                } else if (bVar.equals(k71.b.d)) {
                    Double d2 = value instanceof Double ? (Double) value : null;
                    if (d2 != null) {
                        bundle.putDouble("value", d2.doubleValue());
                    }
                } else if (bVar.equals(k71.b.e)) {
                    bundle.putString("method", value instanceof String ? (String) value : null);
                } else if (bVar.equals(k71.b.f)) {
                    try {
                        if (value instanceof JSONArray) {
                            List<Bundle> listH = h((JSONArray) value);
                            c.c("AEFirebase", "parse firebase_items: " + listH);
                            bundle.putParcelableArray(FirebaseAnalytics.Param.ITEMS, (Parcelable[]) listH.toArray(new Bundle[0]));
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("FirebaseItems type invalid: ");
                            sb.append(value != null ? value.getClass().getSimpleName() : null);
                            c.b("AEFirebase", sb.toString());
                        }
                    } catch (Exception e) {
                        c.b("AEFirebase", "Parse FirebaseItems error: " + e.getMessage());
                    }
                } else {
                    c.b("AEFirebase", "logEvent unsupported key: " + bVar.a());
                }
            }
            switch (str.hashCode()) {
                case -1326621389:
                    if (str.equals("AEGTEventAddToCart")) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1792827926")) {
                            iSurgeon2.surgeon$dispatch("1792827926", new Object[]{this, bundle});
                            return;
                        }
                        c.c("AEFirebase", "trackAddToCartEvent,firebaseParams:" + bundle);
                        j(bundle, FirebaseAnalytics.Event.ADD_TO_CART);
                        return;
                    }
                    break;
                case -456669492:
                    if (str.equals("AEGTEventRegister")) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1248304376")) {
                            iSurgeon3.surgeon$dispatch("-1248304376", new Object[]{this, bundle});
                            return;
                        }
                        c.c("AEFirebase", "trackSignUpEvent,firebaseParams:" + bundle);
                        j(bundle, FirebaseAnalytics.Event.SIGN_UP);
                        return;
                    }
                    break;
                case 432638598:
                    if (str.equals("AEGTEventBeginCheckout")) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1298509670")) {
                            iSurgeon4.surgeon$dispatch("-1298509670", new Object[]{this, bundle});
                            return;
                        }
                        c.c("AEFirebase", "trackCheckOutEvent,firebaseParams:" + bundle);
                        j(bundle, FirebaseAnalytics.Event.BEGIN_CHECKOUT);
                        return;
                    }
                    break;
                case 1348497376:
                    if (str.equals("AEGTEventLogin")) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "13763401")) {
                            iSurgeon5.surgeon$dispatch("13763401", new Object[]{this, bundle});
                            return;
                        }
                        c.c("AEFirebase", "trackLoginEvent,firebaseParams:" + bundle);
                        j(bundle, "login");
                        return;
                    }
                    break;
                case 1976868138:
                    if (str.equals("AEGTEventPurchase")) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-927461409")) {
                            iSurgeon6.surgeon$dispatch("-927461409", new Object[]{this, bundle});
                            return;
                        }
                        c.c("AEFirebase", "trackPurchaseEvent,firebaseParams:" + bundle);
                        j(bundle, FirebaseAnalytics.Event.PURCHASE);
                        return;
                    }
                    break;
            }
            c.b("AEFirebase", "logEvent error ,unsupported eventName:".concat(str));
        }
    }

    public final String g(JSONObject jSONObject, k71.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494999400")) {
            return (String) iSurgeon.surgeon$dispatch("494999400", new Object[]{this, jSONObject, bVar});
        }
        try {
            if (jSONObject.has(bVar.a())) {
                return jSONObject.getString(bVar.a());
            }
            return null;
        } catch (JSONException e) {
            c.b("AEFirebase", "optString error: " + e.getMessage());
            return null;
        }
    }

    public final List<Bundle> h(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729635958")) {
            return (List) iSurgeon.surgeon$dispatch("-1729635958", new Object[]{this, jSONArray});
        }
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    Bundle bundle = new Bundle();
                    String strG = g(jSONObjectOptJSONObject, k71.b.g);
                    if (strG != null) {
                        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, strG);
                    }
                    String strG2 = g(jSONObjectOptJSONObject, k71.b.h);
                    if (strG2 != null) {
                        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, strG2);
                    }
                    if (bundle.containsKey(FirebaseAnalytics.Param.ITEM_ID)) {
                        arrayList.add(bundle);
                    }
                }
            }
        } catch (Exception e) {
            c.b("AEFirebase", "parseItemsJsonArray error: " + e.getMessage());
        }
        return arrayList;
    }

    public final void i(@Nullable String str) {
        Context contextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357645513")) {
            iSurgeon.surgeon$dispatch("357645513", new Object[]{this, str});
            return;
        }
        if (o71.a.a() && str != null) {
            try {
                if (str.length() == 0 || (contextB = g71.a.e.a().b()) == null) {
                    return;
                }
                String strMd5 = MD5Util.md5(str);
                FirebaseAnalytics.getInstance(contextB).setUserId(strMd5);
                FirebaseAnalytics.getInstance(contextB).setUserProperty("u_id", strMd5);
                Object obj = com.google.firebase.installations.a.m;
                ((com.google.firebase.installations.a) mk1.e.c().b(d.class)).getId().c(new a0(contextB, str));
            } catch (Exception e) {
                c.b("AEFirebase", "setUserId,error:" + e);
            }
        }
    }

    public final void j(Bundle bundle, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385906218")) {
            iSurgeon.surgeon$dispatch("385906218", new Object[]{this, str, bundle});
            return;
        }
        try {
            Context contextB = g71.a.e.a().b();
            if (contextB != null) {
                FirebaseAnalytics.getInstance(contextB).logEvent(str, bundle);
            }
        } catch (Exception e) {
            c.b("AEFirebase", "trackEventInner error: " + e.getMessage());
        }
    }
}
