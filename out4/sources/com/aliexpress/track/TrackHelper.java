package com.aliexpress.track;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.app.a0;
import androidx.core.app.q;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.utl.UTMini;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.TLog;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import e71.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import mk1.e;
import org.json.JSONArray;
import tg0.i;
import vg0.d;
import za0.g;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TrackHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String a;
    public static ArrayList b;
    public static boolean c = "true".equals(OrangeConfig.getInstance().getConfig("app_config", "firebase_event_switch", "false"));

    public static String a(String str, HashMap map, boolean z) {
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182952384")) {
            return (String) iSurgeon.surgeon$dispatch("-182952384", new Object[]{str, Boolean.valueOf(z), map});
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkName", "Firebase");
            jSONObject.put("eventName", str);
            jSONObject.put("isRegister", "false");
            if (d.i().f() == 1) {
                z2 = false;
            }
            String strValueOf = String.valueOf(z2);
            jSONObject.put("isHidden", strValueOf);
            jSONObject.put("isSuccess", Boolean.valueOf(z));
            jSONObject.put("isGDPRAllowed", strValueOf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putAll(map);
            jSONObject.put("params", jSONObject2.toJSONString());
            return jSONObject.toJSONString();
        } catch (Exception e) {
            TLog.loge("TrackHelper", "buildEventExportParams error:" + e);
            g("buildEventExportParams_error", e);
            return "";
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519383297")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1519383297", new Object[0])).booleanValue();
        }
        try {
            return (c() == null || d.i().f() == 1 || !c) ? false : true;
        } catch (Exception e) {
            TLog.loge("TrackHelper", "enableFirebaseLogEvent error:" + e);
            g("enableFirebaseLogEvent_error", e);
            return false;
        }
    }

    public static FirebaseAnalytics c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "188855791") ? (FirebaseAnalytics) iSurgeon.surgeon$dispatch("188855791", new Object[0]) : FirebaseAnalytics.getInstance(a.a);
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652632671")) {
            return (String) iSurgeon.surgeon$dispatch("-652632671", new Object[0]);
        }
        try {
            return i.e().c().getLanguage();
        } catch (Exception e) {
            l.c("TrackHelper", "TrackHelper", new Object[0]);
            g("getLanguage_error", e);
            return "";
        }
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394495469")) {
            iSurgeon.surgeon$dispatch("394495469", new Object[0]);
        } else {
            c = "true".equals(OrangeConfig.getInstance().getConfig("app_config", "firebase_event_switch", "false"));
            OrangeConfig.getInstance().registerListener(new String[]{"app_config"}, new b(), true);
        }
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2047067272") ? ((Boolean) iSurgeon.surgeon$dispatch("2047067272", new Object[0])).booleanValue() : k.d(g.class).v();
    }

    public static void g(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609733901")) {
            iSurgeon.surgeon$dispatch("-609733901", new Object[]{str, exc});
            return;
        }
        HashMap map = new HashMap();
        q.d(exc, new StringBuilder(), "", map, "errorMsg");
        e71.a.a(str, map);
    }

    public static void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1224964360")) {
            iSurgeon.surgeon$dispatch("1224964360", new Object[]{str});
            return;
        }
        a = "";
        ArrayList arrayList = b;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (f()) {
            l.a("TrackHelper", "TrackHelper", new Object[]{str.concat(" reset")});
        }
    }

    public static void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980129212")) {
            iSurgeon.surgeon$dispatch("-1980129212", new Object[]{str});
        } else {
            a = str;
        }
    }

    public static void j(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376011017")) {
            iSurgeon.surgeon$dispatch("376011017", new Object[]{arrayList});
            return;
        }
        b = arrayList;
        if (f()) {
            l.a("TrackHelper", "TrackHelper", new Object[]{"setPriceList," + arrayList});
        }
    }

    public static void k(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953456724")) {
            iSurgeon.surgeon$dispatch("-953456724", new Object[]{Double.valueOf(d)});
        }
    }

    public static void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50611537")) {
            iSurgeon.surgeon$dispatch("-50611537", new Object[]{str});
            return;
        }
        try {
            c = "true".equals(OrangeConfig.getInstance().getConfig("app_config", "firebase_event_switch", "false"));
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(str)) {
                map.put("u_id", str);
                s("u_id", map);
            }
            s("setUserId", map);
            if (!b() || TextUtils.isEmpty(str)) {
                return;
            }
            l71.a.c().i(str);
        } catch (Exception e) {
            TLog.loge("TrackHelper", "setUserId error:" + e);
            g("setUserId_error", e);
        }
    }

    public static void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945057479")) {
            iSurgeon.surgeon$dispatch("1945057479", new Object[0]);
            return;
        }
        try {
            Object obj = com.google.firebase.installations.a.m;
            ((com.google.firebase.installations.a) e.c().b(xk1.d.class)).getId().c(new a0());
        } catch (Exception e) {
            TLog.loge("TrackHelper", "setUserPseudoId error:" + e);
            g("setUserPseudoId_error", e);
        }
    }

    public static void n(String str, double d, ArrayList arrayList) {
        FirebaseItem firebaseItem;
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478608263")) {
            iSurgeon.surgeon$dispatch("-1478608263", new Object[]{str2, Double.valueOf(d), arrayList});
            return;
        }
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put(k71.b.c, str2);
            if (TextUtils.isEmpty(str2)) {
                str2 = a;
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, str2);
            double d2 = 0.0d;
            int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
            boolean z = i == 0;
            StringBuilder sb = new StringBuilder();
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FirebaseItem firebaseItem2 = (FirebaseItem) it.next();
                String str3 = d() + firebaseItem2.itemId;
                sb.append(FirebaseAnalytics.Param.ITEM_ID);
                sb.append(Constants.Symbol.COLON);
                sb.append(str3);
                sb.append(Constants.Symbol.COMMA);
                sb.append(FirebaseAnalytics.Param.ITEM_NAME);
                sb.append(firebaseItem2.itemName);
                sb.append(Constants.Symbol.COMMA);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                int i2 = i;
                jSONObject.put(k71.b.g.a(), str3);
                jSONObject.put(k71.b.h.a(), firebaseItem2.itemName);
                jSONArray.put(jSONObject);
                if (i2 == 0) {
                    if (f()) {
                        l.a("TrackHelper", "TrackHelper", new Object[]{"trackAddToCart,priceList:" + b});
                    }
                    ArrayList arrayList2 = b;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        Iterator it2 = b.iterator();
                        while (it2.hasNext()) {
                            FirebaseItem firebaseItem3 = (FirebaseItem) it2.next();
                            Iterator it3 = it2;
                            if (firebaseItem2.itemId.equals(firebaseItem3.itemId) && firebaseItem2.skuId.equals(firebaseItem3.skuId)) {
                                if (f()) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("hit itemId:");
                                    sb2.append(firebaseItem2.itemId);
                                    sb2.append(",skuId:");
                                    sb2.append(firebaseItem2.skuId);
                                    sb2.append(",quantity:");
                                    firebaseItem = firebaseItem3;
                                    sb2.append(firebaseItem2.quantity);
                                    sb2.append(",value:");
                                    sb2.append(firebaseItem.value);
                                    l.a("TrackHelper", "TrackHelper", new Object[]{sb2.toString()});
                                } else {
                                    firebaseItem = firebaseItem3;
                                }
                                d2 = (firebaseItem2.quantity * firebaseItem.value) + d2;
                                break;
                            }
                            it2 = it3;
                        }
                    }
                }
                i = i2;
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            k71.b bVar = k71.b.d;
            if (z) {
                map2.put(bVar, Double.valueOf(d2));
                map.put("value", d2 + "");
            } else {
                map2.put(bVar, Double.valueOf(d));
                map.put("value", d + "");
            }
            map2.put(k71.b.f, jSONArray);
            map.put(FirebaseAnalytics.Param.ITEMS, sb.toString());
            s(FirebaseAnalytics.Event.ADD_TO_CART, map);
            if (b()) {
                k71.a.a("AEGTEventAddToCart", map2);
                if (f()) {
                    l.a("TrackHelper", "TrackHelper", new Object[]{"trackAddToCart success"});
                }
            }
            h("trackAddToCart");
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackAddToCart error:" + e);
            g("trackAddToCart_error", e);
        }
    }

    public static void o(String str, double d, ArrayList<FirebaseItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143739119")) {
            iSurgeon.surgeon$dispatch("143739119", new Object[]{str, Double.valueOf(d), arrayList});
            return;
        }
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put(k71.b.c, str);
            map2.put(k71.b.d, 0);
            map.put(FirebaseAnalytics.Param.CURRENCY, str);
            map.put("value", ConnectionServiceManager.TYPE_NONE);
            StringBuilder sb = new StringBuilder();
            JSONArray jSONArray = new JSONArray();
            for (FirebaseItem firebaseItem : arrayList) {
                String str2 = d() + firebaseItem.itemId;
                sb.append(FirebaseAnalytics.Param.ITEM_ID);
                sb.append(Constants.Symbol.COLON);
                sb.append(str2);
                sb.append(Constants.Symbol.COMMA);
                sb.append(FirebaseAnalytics.Param.ITEM_NAME);
                sb.append(firebaseItem.itemName);
                sb.append(Constants.Symbol.COMMA);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put(k71.b.g.a(), str2);
                jSONObject.put(k71.b.h.a(), firebaseItem.itemName);
                jSONArray.put(jSONObject);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            map2.put(k71.b.f, jSONArray);
            map.put(FirebaseAnalytics.Param.ITEMS, sb.toString());
            s(FirebaseAnalytics.Event.BEGIN_CHECKOUT, map);
            if (b()) {
                k71.a.a("AEGTEventBeginCheckout", map2);
                if (f()) {
                    l.a("TrackHelper", "TrackHelper", new Object[]{"trackBeginCheckout success"});
                }
            }
            h("trackBeginCheckout");
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackBeginCheckout error:" + e);
            g("trackBeginCheckout_error", e);
        }
    }

    public static void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755897911")) {
            iSurgeon.surgeon$dispatch("-755897911", new Object[]{str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("method", str);
            s("login", map);
            if (b()) {
                HashMap map2 = new HashMap();
                map2.put(k71.b.e, str);
                k71.a.a("AEGTEventLogin", map2);
            }
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackLogIn error:" + e);
            g("trackLogIn_error", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b5  */
    public static void q(String str, String str2, double d, ArrayList<FirebaseItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020032129")) {
            iSurgeon.surgeon$dispatch("2020032129", new Object[]{str, str2, Double.valueOf(d), arrayList});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(FirebaseAnalytics.Param.CURRENCY, str2);
            map.put("transaction_id", str);
            map.put("value", String.valueOf(d));
            StringBuilder sb = new StringBuilder();
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            for (FirebaseItem firebaseItem : arrayList) {
                String str3 = d() + firebaseItem.itemId;
                if (firebaseItem.feature != null && firebaseItem.feature.containsKey("superLinkItemId")) {
                    String string = firebaseItem.feature.getString("superLinkItemId");
                    if (!TextUtils.isEmpty(string)) {
                        str3 = d() + string;
                    }
                }
                sb.append(FirebaseAnalytics.Param.ITEM_ID);
                sb.append(Constants.Symbol.COLON);
                sb.append(str3);
                sb.append(Constants.Symbol.COMMA);
                sb.append(FirebaseAnalytics.Param.ITEM_NAME);
                sb.append(firebaseItem.itemName);
                sb.append(Constants.Symbol.COMMA);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put(k71.b.g.a(), str3);
                jSONObject.put(k71.b.h.a(), firebaseItem.itemName);
                jSONArray.put(jSONObject);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            map2.put(k71.b.f, jSONArray);
            map.put(FirebaseAnalytics.Param.ITEMS, sb.toString());
            s(FirebaseAnalytics.Event.PURCHASE, map);
            if (b()) {
                map2.put(k71.b.c, str2);
                map2.put(k71.b.b, str);
                map2.put(k71.b.d, Double.valueOf(d));
                k71.a.a("AEGTEventPurchase", map2);
                if (f()) {
                    l.a("TrackHelper", "TrackHelper", new Object[]{"trackPurchase success"});
                }
            }
            h("trackPurchase");
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackPurchase error:" + e);
            g("trackPurchase_error", e);
        }
    }

    public static void r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927240150")) {
            iSurgeon.surgeon$dispatch("-1927240150", new Object[]{str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("method", str);
            s("AEGTEventRegister", map);
            if (b()) {
                HashMap map2 = new HashMap();
                map2.put(k71.b.e, str);
                k71.a.a("AEGTEventRegister", map2);
            }
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackSignIn error:" + e);
            g("trackSignIn_error", e);
        }
    }

    public static void s(String str, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641157156")) {
            iSurgeon.surgeon$dispatch("-641157156", new Object[]{str, map});
        } else {
            t(str, map, true);
        }
    }

    public static void t(String str, HashMap<String, String> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599010424")) {
            iSurgeon.surgeon$dispatch("1599010424", new Object[]{str, map, Boolean.valueOf(z)});
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("eventExportParams", a(str, map, z));
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("event_export", UTMini.EVENTID_AGOO, "Firebase_".concat(str), "", "", map2);
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTOriginalCustomHitBuilder.build());
            }
        } catch (Exception e) {
            TLog.loge("TrackHelper", "trackUTEvent error:" + e);
            g("trackUTEvent_error", e);
        }
    }

    public static class FirebaseItem implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<FirebaseItem> CREATOR = new a();
        private String currency;
        private JSONObject feature;
        private String itemId;
        private String itemName;
        private long quantity;
        private String skuAttr;
        private String skuId;
        private double value;

        public static final class a implements Parcelable.Creator<FirebaseItem> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final FirebaseItem createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2047819925") ? (FirebaseItem) iSurgeon.surgeon$dispatch("2047819925", new Object[]{this, parcel}) : new FirebaseItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final FirebaseItem[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1921851150") ? (FirebaseItem[]) iSurgeon.surgeon$dispatch("1921851150", new Object[]{this, Integer.valueOf(i)}) : new FirebaseItem[i];
            }
        }

        public FirebaseItem(String str) {
            this.itemId = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1563455739")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1563455739", new Object[]{this})).intValue();
            }
            return 0;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "846502527")) {
                return (String) iSurgeon.surgeon$dispatch("846502527", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FirebaseItem{itemId='");
            sb.append(this.itemId);
            sb.append("', itemName='");
            sb.append(this.itemName);
            sb.append("', currency='");
            sb.append(this.currency);
            sb.append("', value=");
            sb.append(this.value);
            sb.append(", quantity=");
            sb.append(this.quantity);
            sb.append(", skuId='");
            sb.append(this.skuId);
            sb.append("', skuAttr='");
            return aq0.a0.b(sb, this.skuAttr, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1012042032")) {
                iSurgeon.surgeon$dispatch("1012042032", new Object[]{this, parcel, Integer.valueOf(i)});
                return;
            }
            parcel.writeString(this.itemId);
            parcel.writeString(this.itemName);
            parcel.writeString(this.currency);
            parcel.writeLong(this.quantity);
            parcel.writeDouble(this.value);
            parcel.writeString(this.skuId);
            parcel.writeString(this.skuAttr);
        }

        public FirebaseItem(String str, String str2) {
            this.itemId = str;
            this.itemName = str2;
        }

        public FirebaseItem(String str, String str2, JSONObject jSONObject) {
            this.itemId = str;
            this.itemName = str2;
            this.feature = jSONObject;
        }

        public FirebaseItem(String str, String str2, String str3, double d) {
            this.itemId = str;
            this.itemName = str2;
            this.currency = str3;
            this.value = d;
        }

        public FirebaseItem(String str, String str2, String str3, double d, long j) {
            this.itemId = str;
            this.itemName = str2;
            this.currency = str3;
            this.value = d;
            this.quantity = j;
        }

        public FirebaseItem(String str, String str2, String str3, double d, long j, String str4) {
            this.itemId = str;
            this.itemName = str2;
            this.currency = str3;
            this.value = d;
            this.quantity = j;
            this.skuId = str4;
        }

        public FirebaseItem(String str, String str2, String str3, double d, long j, String str4, String str5) {
            this.itemId = str;
            this.itemName = str2;
            this.currency = str3;
            this.value = d;
            this.quantity = j;
            this.skuId = str4;
            this.skuAttr = str5;
        }

        public FirebaseItem(Parcel parcel) {
            this.itemId = parcel.readString();
            this.itemName = parcel.readString();
            this.currency = parcel.readString();
            this.value = parcel.readDouble();
            this.quantity = parcel.readLong();
            this.skuId = parcel.readString();
            this.skuAttr = parcel.readString();
        }
    }
}
