package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShadingParamProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final ShadingParamProvider a = new ShadingParamProvider();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187508002")) {
            return (String) iSurgeon.surgeon$dispatch("1187508002", new Object[]{this});
        }
        String jSONString = JSON.toJSONString(i0.h(new Pair[]{new Pair("searchHistoryEntry", r.g(new String[]{"aeActivationSearchHistory", "nt_activation_search_history", "activationDiscoverMore"})), new Pair("searchDiscoveryEntry", kotlin.collections.q.b("nt_activation_search_discovery")), new Pair("searchHotEntry", r.g(new String[]{"aeActivationHotSearchRanking", "nt_activation_search_ranking"})), new Pair("dx", kotlin.collections.q.b("dx"))}));
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(\n        li…Of(\"dx\"),\n        )\n    )");
        return jSONString;
    }

    @NotNull
    public final Map<String, String> b() {
        Object objInvoke;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888462507")) {
            return (Map) iSurgeon.surgeon$dispatch("1888462507", new Object[]{this});
        }
        LinkedHashMap linkedHashMapD = ag0.i.d("clientType", "android", "aggrement_version", "1");
        linkedHashMapD.put("isAENSearch", "true");
        linkedHashMapD.put("sversion", "4.7");
        linkedHashMapD.put("before_page", "index");
        c(linkedHashMapD, "locale", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1908990345") ? (String) iSurgeon2.surgeon$dispatch("1908990345", new Object[]{this}) : Env.findLocale();
            }
        });
        c(linkedHashMapD, "language", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1692875254")) {
                    return (String) iSurgeon2.surgeon$dispatch("-1692875254", new Object[]{this});
                }
                return com.alibaba.aliexpress.painter.util.c.b() == null ? "en" : com.alibaba.aliexpress.painter.util.c.b();
            }
        });
        c(linkedHashMapD, "currency", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-999773557") ? (String) iSurgeon2.surgeon$dispatch("-999773557", new Object[]{this}) : sc.a.a();
            }
        });
        c(linkedHashMapD, "shipToCountry", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-306671860") ? (String) iSurgeon2.surgeon$dispatch("-306671860", new Object[]{this}) : tg0.e.q().g();
            }
        });
        c(linkedHashMapD, "shipToCity", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "386429837")) {
                    return (String) iSurgeon2.surgeon$dispatch("386429837", new Object[]{this});
                }
                City cityA = tg0.b.c().a();
                if (cityA != null) {
                    return cityA.code;
                }
                return null;
            }
        });
        c(linkedHashMapD, "appVersion", new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1079531534") ? (String) iSurgeon2.surgeon$dispatch("1079531534", new Object[]{this}) : String.valueOf(wa0.b.b());
            }
        });
        ShadingParamProvider$build$deviceId$1 shadingParamProvider$build$deviceId$1 = new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$deviceId$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "803660398") ? (String) iSurgeon2.surgeon$dispatch("803660398", new Object[]{this}) : ne.a.c(com.aidc.immortal.a.a);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-847384193")) {
            objInvoke = iSurgeon2.surgeon$dispatch("-847384193", new Object[]{this, shadingParamProvider$build$deviceId$1});
        } else {
            try {
                objInvoke = shadingParamProvider$build$deviceId$1.invoke();
            } catch (Throwable unused) {
                objInvoke = null;
            }
        }
        String str = (String) objInvoke;
        if (str != null && str.length() != 0) {
            linkedHashMapD.put(InitSecurityBridge.ARGS_UTDID, str);
            linkedHashMapD.put("deviceId", str);
        }
        c(linkedHashMapD, InitSecurityBridge.ARGS_USER_ID, new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingParamProvider$build$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke() {
                LoginInfo loginInfoC;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1772633231")) {
                    return (String) iSurgeon3.surgeon$dispatch("1772633231", new Object[]{this});
                }
                j61.a aVarB = j61.a.b();
                if (!aVarB.k()) {
                    aVarB = null;
                }
                if (aVarB == null || (loginInfoC = aVarB.c()) == null) {
                    return null;
                }
                return Long.valueOf(loginInfoC.memberSeq).toString();
            }
        });
        return linkedHashMapD;
    }

    public final void c(LinkedHashMap linkedHashMap, String str, kv1.a aVar) {
        Object objInvoke;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519357746")) {
            iSurgeon.surgeon$dispatch("-1519357746", new Object[]{this, linkedHashMap, str, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-847384193")) {
            objInvoke = iSurgeon2.surgeon$dispatch("-847384193", new Object[]{this, aVar});
        } else {
            try {
                objInvoke = aVar.invoke();
            } catch (Throwable unused) {
                objInvoke = null;
            }
        }
        String str2 = (String) objInvoke;
        if (str2 != null) {
            String str3 = str2.length() > 0 ? str2 : null;
            if (str3 != null) {
                linkedHashMap.put(str, str3);
            }
        }
    }
}
