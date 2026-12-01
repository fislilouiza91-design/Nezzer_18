package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aliexpress.w.counter.signup.model.StateEvent;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.GraphRequest;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class FetchedAppSettingsManager {

    @NotNull
    public static final FetchedAppSettingsManager a = new FetchedAppSettingsManager();

    @NotNull
    public static final List<String> b = kotlin.collections.r.g(new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled"});

    @NotNull
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    @NotNull
    public static final AtomicReference<FetchAppSettingState> d = new AtomicReference<>(FetchAppSettingState.NOT_LOADED);

    @NotNull
    public static final ConcurrentLinkedQueue<a> e = new ConcurrentLinkedQueue<>();
    public static boolean f;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/internal/FetchedAppSettingsManager$FetchAppSettingState;", "", "(Ljava/lang/String;I)V", "NOT_LOADED", StateEvent.LOADING, "SUCCESS", "ERROR", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum FetchAppSettingState {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static FetchAppSettingState[] valuesCustom() {
            FetchAppSettingState[] fetchAppSettingStateArrValuesCustom = values();
            return (FetchAppSettingState[]) Arrays.copyOf(fetchAppSettingStateArrValuesCustom, fetchAppSettingStateArrValuesCustom.length);
        }
    }

    public interface a {
        void onSuccess();
    }

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b);
        bundle.putString(ProtocolConst.KEY_FIELDS, TextUtils.join(Constants.Symbol.COMMA, arrayList));
        String str = GraphRequest.j;
        GraphRequest graphRequestG = GraphRequest.c.g(null, "app", null);
        graphRequestG.i = true;
        graphRequestG.d = bundle;
        JSONObject jSONObject = graphRequestG.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @JvmStatic
    @Nullable
    public static final o b(@Nullable String str) {
        return (o) c.get(str);
    }

    @JvmStatic
    @Nullable
    public static final HashMap c() {
        JSONObject jSONObject;
        String string = com.facebook.p.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{com.facebook.p.b()}, 1)), null);
        if (!p0.A(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                com.facebook.p pVar = com.facebook.p.a;
                jSONObject = null;
            }
            if (jSONObject != null) {
                a.getClass();
                return f(jSONObject);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void d() {
        Context contextA = com.facebook.p.a();
        String strB = com.facebook.p.b();
        boolean zA = p0.A(strB);
        AtomicReference<FetchAppSettingState> atomicReference = d;
        FetchedAppSettingsManager fetchedAppSettingsManager = a;
        if (zA) {
            atomicReference.set(FetchAppSettingState.ERROR);
            fetchedAppSettingsManager.g();
            return;
        }
        if (c.containsKey(strB)) {
            atomicReference.set(FetchAppSettingState.SUCCESS);
            fetchedAppSettingsManager.g();
            return;
        }
        FetchAppSettingState fetchAppSettingState = FetchAppSettingState.NOT_LOADED;
        FetchAppSettingState fetchAppSettingState2 = FetchAppSettingState.LOADING;
        while (!atomicReference.compareAndSet(fetchAppSettingState, fetchAppSettingState2)) {
            if (atomicReference.get() != fetchAppSettingState) {
                FetchAppSettingState fetchAppSettingState3 = FetchAppSettingState.ERROR;
                FetchAppSettingState fetchAppSettingState4 = FetchAppSettingState.LOADING;
                while (!atomicReference.compareAndSet(fetchAppSettingState3, fetchAppSettingState4)) {
                    if (atomicReference.get() != fetchAppSettingState3) {
                        fetchedAppSettingsManager.g();
                        return;
                    }
                }
                break;
            }
        }
        com.facebook.p.d().execute(new com.aliexpress.component.webview.whitescreen.c(1, contextA, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strB}, 1)), strB));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    @NotNull
    public static o e(@NotNull String str, @NotNull JSONObject jSONObject) {
        HashMap map;
        HashMap map2;
        HashMap map3;
        String str2;
        String str3;
        String str4;
        k kVar;
        String strOptString;
        JSONArray jSONArray;
        o.a aVar;
        String str5;
        JSONArray jSONArrayOptJSONArray;
        int length;
        int[] iArr;
        int i;
        kotlin.jvm.internal.i.f(str, "applicationId");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        k.a aVar2 = k.g;
        if (jSONArrayOptJSONArray2 == null) {
            kVar = null;
        } else {
            int length2 = jSONArrayOptJSONArray2.length();
            if (length2 > 0) {
                int i2 = 0;
                HashMap mapC = null;
                HashMap mapC2 = null;
                HashMap mapC3 = null;
                String strOptString2 = null;
                String strOptString3 = null;
                String strOptString4 = null;
                while (true) {
                    int i3 = i2 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString(AuthenticationTokenClaims.JSON_KEY_NAME)) == null) {
                        jSONArray = jSONArrayOptJSONArray2;
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        if (strOptString.equalsIgnoreCase("other")) {
                            strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapC = k.a.c(jSONObjectOptJSONObject);
                        } else if (strOptString.equalsIgnoreCase("transient")) {
                            strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapC2 = k.a.c(jSONObjectOptJSONObject);
                        } else if (strOptString.equalsIgnoreCase("login_recoverable")) {
                            strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapC3 = k.a.c(jSONObjectOptJSONObject);
                        }
                    }
                    if (i3 >= length2) {
                        break;
                    }
                    i2 = i3;
                    jSONArrayOptJSONArray2 = jSONArray;
                }
                map = mapC;
                map2 = mapC2;
                map3 = mapC3;
                str2 = strOptString2;
                str3 = strOptString3;
                str4 = strOptString4;
            } else {
                map = null;
                map2 = null;
                map3 = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            kVar = new k(map, map2, map3, str2, str3, str4);
        }
        if (kVar == null) {
            kVar = aVar2.a();
        }
        k kVar2 = kVar;
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        if (jSONArrayOptJSONArray3 != null) {
            aVar = null;
            if (kotlin.jvm.internal.i.a((Object) null, Boolean.TRUE)) {
                qg1.c cVar = qg1.c.a;
                qg1.c.a("OnReceiveMapping", jSONArrayOptJSONArray3.toString());
            }
        } else {
            aVar = null;
        }
        boolean zOptBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString5 = jSONObject.optString("gdpv4_nux_content", "");
        kotlin.jvm.internal.i.e(strOptString5, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        SmartLoginOption.Companion companion = SmartLoginOption.INSTANCE;
        long jOptLong = jSONObject.optLong("seamless_login");
        companion.getClass();
        EnumSet enumSetA = SmartLoginOption.Companion.a(jOptLong);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap map4 = new HashMap();
        if (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("data")) == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            str5 = strOptString5;
        } else {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
                kotlin.jvm.internal.i.e(jSONObjectOptJSONObject3, "dialogConfigData.optJSONObject(i)");
                String strOptString6 = jSONObjectOptJSONObject3.optString(AuthenticationTokenClaims.JSON_KEY_NAME);
                if (p0.A(strOptString6)) {
                    str5 = strOptString5;
                } else {
                    kotlin.jvm.internal.i.e(strOptString6, "dialogNameWithFeature");
                    List listM = kotlin.text.w.M(strOptString6, new String[]{"|"}, 0, 6);
                    if (listM.size() != 2) {
                        str5 = strOptString5;
                    } else {
                        String str6 = (String) kotlin.collections.y.G(listM);
                        String str7 = (String) kotlin.collections.y.P(listM);
                        if (p0.A(str6) || p0.A(str7)) {
                            str5 = strOptString5;
                            aVar = null;
                        } else {
                            String strOptString7 = jSONObjectOptJSONObject3.optString("url");
                            if (!p0.A(strOptString7)) {
                                Uri.parse(strOptString7);
                            }
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray("versions");
                            if (jSONArrayOptJSONArray4 != null) {
                                int length3 = jSONArrayOptJSONArray4.length();
                                int[] iArr2 = new int[length3];
                                if (length3 > 0) {
                                    int i6 = 0;
                                    while (true) {
                                        int i7 = i6 + 1;
                                        str5 = strOptString5;
                                        int iOptInt3 = jSONArrayOptJSONArray4.optInt(i6, -1);
                                        if (iOptInt3 == -1) {
                                            String strOptString8 = jSONArrayOptJSONArray4.optString(i6);
                                            if (!p0.A(strOptString8)) {
                                                try {
                                                    kotlin.jvm.internal.i.e(strOptString8, "versionString");
                                                    i = Integer.parseInt(strOptString8);
                                                } catch (NumberFormatException unused) {
                                                    p0 p0Var = p0.a;
                                                    com.facebook.p pVar = com.facebook.p.a;
                                                    i = -1;
                                                }
                                                iOptInt3 = i;
                                            }
                                        }
                                        iArr2[i6] = iOptInt3;
                                        if (i7 >= length3) {
                                            break;
                                        }
                                        i6 = i7;
                                        strOptString5 = str5;
                                    }
                                } else {
                                    str5 = strOptString5;
                                }
                                iArr = iArr2;
                            } else {
                                str5 = strOptString5;
                                iArr = null;
                            }
                            aVar = new o.a(str6, str7, iArr);
                        }
                    }
                }
                if (aVar != null) {
                    String str8 = aVar.a;
                    Map map5 = (Map) map4.get(str8);
                    if (map5 == null) {
                        map5 = new HashMap();
                        map4.put(str8, map5);
                    }
                    map5.put(aVar.b, aVar);
                }
                if (i5 >= length) {
                    break;
                }
                i4 = i5;
                strOptString5 = str5;
                aVar = null;
            }
        }
        String strOptString9 = jSONObject.optString("smart_login_bookmark_icon_url");
        kotlin.jvm.internal.i.e(strOptString9, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString10 = jSONObject.optString("smart_login_menu_icon_url");
        kotlin.jvm.internal.i.e(strOptString10, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString11 = jSONObject.optString("sdk_update_message");
        kotlin.jvm.internal.i.e(strOptString11, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        String strOptString12 = jSONObject.optString("aam_rules");
        String strOptString13 = jSONObject.optString("suggested_events_setting");
        String strOptString14 = jSONObject.optString("restrictive_data_filter_params");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("protected_mode_rules");
        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONArray("standard_params") : null;
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("protected_mode_rules");
        JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONArray("maca_rules") : null;
        HashMap mapF = f(jSONObject);
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("protected_mode_rules");
        JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optJSONArray("blocklist_events") : null;
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("protected_mode_rules");
        JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("redacted_events") : null;
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("protected_mode_rules");
        o oVar = new o(zOptBoolean, str5, zOptBoolean2, iOptInt2, enumSetA, map4, z, kVar2, strOptString9, strOptString10, z2, z3, jSONArrayOptJSONArray3, strOptString11, strOptString12, strOptString13, strOptString14, jSONArrayOptJSONArray5, jSONArrayOptJSONArray6, mapF, jSONArrayOptJSONArray7, jSONArrayOptJSONArray8, jSONObjectOptJSONObject8 != null ? jSONObjectOptJSONObject8.optJSONArray("sensitive_params") : null);
        c.put(str, oVar);
        return oVar;
    }

    public static HashMap f(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                com.facebook.p pVar = com.facebook.p.a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                p0 p0Var2 = p0.a;
                com.facebook.p pVar2 = com.facebook.p.a;
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    @JvmStatic
    @Nullable
    public static final o h(@NotNull String str, boolean z) {
        kotlin.jvm.internal.i.f(str, "applicationId");
        if (!z) {
            ConcurrentHashMap concurrentHashMap = c;
            if (concurrentHashMap.containsKey(str)) {
                return (o) concurrentHashMap.get(str);
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = a;
        fetchedAppSettingsManager.getClass();
        o oVarE = e(str, a());
        if (str.equals(com.facebook.p.b())) {
            d.set(FetchAppSettingState.SUCCESS);
            fetchedAppSettingsManager.g();
        }
        return oVarE;
    }

    public final synchronized void g() {
        FetchAppSettingState fetchAppSettingState = d.get();
        if (FetchAppSettingState.NOT_LOADED != fetchAppSettingState && FetchAppSettingState.LOADING != fetchAppSettingState) {
            o oVar = (o) c.get(com.facebook.p.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (FetchAppSettingState.ERROR == fetchAppSettingState) {
                while (true) {
                    ConcurrentLinkedQueue<a> concurrentLinkedQueue = e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new com.alibaba.aliexpress.android.search.core.ahe.holder.o(concurrentLinkedQueue.poll(), 5));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue<a> concurrentLinkedQueue2 = e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new androidx.lifecycle.d(concurrentLinkedQueue2.poll(), oVar));
                    }
                }
            }
        }
    }
}
