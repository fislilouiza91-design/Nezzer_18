package ry;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.Env;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.i0;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921247050")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-921247050", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : a.b().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    @NotNull
    public final Map<String, String> b() {
        Object obj;
        boolean zBooleanValue;
        Object obj2;
        boolean zBooleanValue2;
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845700819")) {
            return (Map) iSurgeon.surgeon$dispatch("-845700819", new Object[]{this});
        }
        Pair pair = new Pair("sversion", d());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1342552533")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1342552533", new Object[]{this})).booleanValue();
        } else {
            try {
                du.b bVarA = du.c.b.a();
                obj = Result.constructor-impl(Boolean.valueOf(bVarA != null && bVarA.isBXEnable()));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        Pair pair2 = new Pair("supportJarvis", String.valueOf(zBooleanValue));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1245787899")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("1245787899", new Object[]{this})).booleanValue();
        } else {
            try {
                String appLanguage = i.e().getAppLanguage();
                String strG = e.q().g();
                if (!kotlin.jvm.internal.i.a(appLanguage, "en_RU") && !kotlin.jvm.internal.i.a(appLanguage, "ru_RU")) {
                    z = false;
                } else if (kotlin.jvm.internal.i.a(strG, "RU")) {
                    z = true;
                } else {
                    z = false;
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.isFailure-impl(obj2)) {
                obj2 = bool2;
            }
            zBooleanValue2 = ((Boolean) obj2).booleanValue();
        }
        return i0.i(new Pair[]{pair, pair2, new Pair("plusFlag", String.valueOf(zBooleanValue2)), new Pair("supportMuise", "true")});
    }

    @NotNull
    public final Map<String, String> c() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        LoginInfo loginInfoC;
        Object obj6 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035595726")) {
            return (Map) iSurgeon.surgeon$dispatch("-1035595726", new Object[]{this});
        }
        MapBuilder mapBuilder = new MapBuilder();
        try {
            String strG = e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
            obj = Result.constructor-impl(strG);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("shipToCountry", obj);
        try {
            String strFindLocale = Env.findLocale();
            if (strFindLocale == null) {
                strFindLocale = InitSecurityBridge.BLANK_STRING;
            }
            obj2 = Result.constructor-impl(strFindLocale);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(g.a(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("locale", obj2);
        try {
            String strA = sc.a.a();
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            obj3 = Result.constructor-impl(strA);
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(g.a(th3));
        }
        if (Result.isFailure-impl(obj3)) {
            obj3 = InitSecurityBridge.BLANK_STRING;
        }
        mapBuilder.put("currency", obj3);
        mapBuilder.put("supportNJ", "true");
        try {
            String strC = ne.a.c(com.aidc.immortal.a.a);
            if (strC == null) {
                strC = InitSecurityBridge.BLANK_STRING;
            }
            obj4 = Result.constructor-impl(strC);
        } catch (Throwable th4) {
            obj4 = Result.constructor-impl(g.a(th4));
        }
        if (!Result.isFailure-impl(obj4)) {
            obj6 = obj4;
        }
        mapBuilder.put("visitorId", obj6);
        mapBuilder.put("clientType", "android");
        mapBuilder.put("appVersion", String.valueOf(wa0.b.b()));
        mapBuilder.put("sversion", a.d());
        try {
            j61.a aVarB = j61.a.b();
            if (!aVarB.k()) {
                aVarB = null;
            }
            obj5 = Result.constructor-impl((aVarB == null || (loginInfoC = aVarB.c()) == null) ? null : Long.valueOf(loginInfoC.memberSeq).toString());
        } catch (Throwable th5) {
            obj5 = Result.constructor-impl(g.a(th5));
        }
        String str = (String) (Result.isFailure-impl(obj5) ? null : obj5);
        if (str != null) {
            mapBuilder.put(InitSecurityBridge.ARGS_USER_ID, str);
        }
        return mapBuilder.build();
    }

    @NotNull
    public final String d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218198288")) {
            return (String) iSurgeon.surgeon$dispatch("-1218198288", new Object[]{this});
        }
        try {
            String strA = AEGlobalExperimentSDK.a.A("ae_search_sversion_config");
            if (strA == null) {
                strA = "4.7";
            }
            obj = Result.constructor-impl(strA);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "4.7" : obj);
    }
}
