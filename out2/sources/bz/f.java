package bz;

import android.os.Build;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.ut.device.UTDevice;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @Nullable
    public static volatile String b;

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "448755842") ? (JSONObject) iSurgeon.surgeon$dispatch("448755842", new Object[]{this}) : ry.b.a.a();
    }

    @NotNull
    public final Map<String, String> b() {
        String strFindLocale;
        String strA;
        String strA2;
        String strG;
        String str;
        String str2 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590283291")) {
            return (Map) iSurgeon.surgeon$dispatch("-1590283291", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            strFindLocale = Env.findLocale();
            if (strFindLocale == null) {
                strFindLocale = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused) {
        }
        linkedHashMap.put("locale", strFindLocale);
        try {
            strA = sc.c.a();
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused2) {
        }
        linkedHashMap.put("_lang", strA);
        try {
            strA2 = sc.a.a();
            if (strA2 == null) {
                strA2 = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused3) {
        }
        linkedHashMap.put("currency", strA2);
        try {
            strG = tg0.e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused4) {
        }
        linkedHashMap.put("shipToCountry", strG);
        try {
            City cityA = tg0.b.c().a();
            str = cityA != null ? cityA.code : null;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused5) {
        }
        linkedHashMap.put("_city", str);
        try {
            Province provinceB = k.a().b();
            String str3 = provinceB != null ? provinceB.code : null;
            if (str3 != null) {
                str2 = str3;
            }
        } catch (Throwable unused6) {
        }
        linkedHashMap.put("_state", str2);
        return linkedHashMap;
    }

    @NotNull
    public final Map c(@NotNull String str) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655210327")) {
            return (Map) iSurgeon.surgeon$dispatch("655210327", new Object[]{this, 1, str});
        }
        kotlin.jvm.internal.i.f(str, "scenario");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("scenario", str);
        linkedHashMap.put("page", String.valueOf(1));
        linkedHashMap.put("pageSize", "20");
        linkedHashMap.put("isAENSearch", "true");
        linkedHashMap.put("rmd_page_type", "theme_page");
        linkedHashMap.put("supportNJ", "true");
        linkedHashMap.put("clientType", "android");
        linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
        String strB = wa0.a.b();
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("ttid", strB);
        String strC = wa0.b.c();
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("app_client_v", strC);
        String str3 = Build.VERSION.RELEASE;
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("os_version", str3);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        String strC2 = ne.a.c(baseInitApplication);
        if (strC2 == null) {
            strC2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("visitorId", strC2);
        String utdid = UTDevice.getUtdid(baseInitApplication);
        if (utdid == null) {
            utdid = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("utd_id", utdid);
        String strC3 = ne.a.c(baseInitApplication);
        if (strC3 == null) {
            strC3 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("deviceId", strC3);
        linkedHashMap.putAll(b());
        try {
            String strC4 = jy.a.a.c();
            if (strC4.length() > 0) {
                linkedHashMap.put("userid_algo", strC4);
            }
        } catch (Throwable unused) {
        }
        try {
            if (y51.c.b().a().isDebug()) {
                linkedHashMap.put("debug", "true");
            }
        } catch (Throwable unused2) {
        }
        String str4 = "0";
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "884042902")) {
            str4 = (String) iSurgeon2.surgeon$dispatch("884042902", new Object[]{this});
        } else {
            String str5 = b;
            if (str5 != null) {
                str4 = str5;
            } else {
                try {
                    du.b bVarA = du.c.b.a();
                    if (bVarA != null) {
                        String strC5 = ne.a.c(com.aidc.immortal.a.a);
                        if (strC5 != null) {
                            str2 = strC5;
                        }
                        if (str2.length() != 0) {
                            String strValueOf = String.valueOf(bVarA.getHyperspaceBucketIdForPercentageMode(str2, "ae_edge_compute_layer", "20"));
                            b = strValueOf;
                            str4 = strValueOf;
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        }
        linkedHashMap.put("hyperspaceBucketId", str4);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "943706059")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("943706059", new Object[]{this})).booleanValue();
        } else {
            try {
                du.b bVarA2 = du.c.b.a();
                if (bVarA2 != null && bVarA2.isMNNEnable() && bVarA2.isDaiEnable()) {
                    zBooleanValue = true;
                }
            } catch (Throwable unused4) {
            }
        }
        if (zBooleanValue) {
            linkedHashMap.put("hasEdgeCache", "true");
        }
        String jSONString = a().toJSONString();
        kotlin.jvm.internal.i.e(jSONString, "buildBaseExtraConfig().toJSONString()");
        linkedHashMap.put("extraConfig", jSONString);
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2118771738") ? (Map) iSurgeon.surgeon$dispatch("-2118771738", new Object[]{this}) : ry.b.a.c();
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555730756") ? (String) iSurgeon.surgeon$dispatch("-555730756", new Object[]{this}) : ry.b.a.d();
    }
}
