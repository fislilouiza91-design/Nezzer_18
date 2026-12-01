package z10;

import android.os.Build;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.ut.device.UTDevice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    @NotNull
    public final Map<String, String> a(@NotNull String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1758309003")) {
            return (Map) iSurgeon.surgeon$dispatch("-1758309003", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "searchBizScene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("clientType", "android");
        linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
        String strB = wa0.a.b();
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("ttid", strB);
        String strFindLocale = Env.findLocale();
        if (strFindLocale == null) {
            strFindLocale = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("locale", strFindLocale);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        String utdid = UTDevice.getUtdid(baseInitApplication);
        if (utdid == null) {
            utdid = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("utd_id", utdid);
        String strC = ne.a.c(baseInitApplication);
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("deviceId", strC);
        try {
            linkedHashMap.put("deviceLevel", String.valueOf(DeviceEvaluateManager.a.d()));
        } catch (Throwable unused) {
        }
        String appLanguage = tg0.i.e().getAppLanguage();
        if (appLanguage == null || (str2 = (String) y.I(w.M(appLanguage, new String[]{"_"}, 0, 6))) == null) {
            str2 = "en";
        }
        linkedHashMap.put("lang", str2);
        String strA = sc.c.a();
        if (strA == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("_lang", strA);
        try {
            City cityA = tg0.b.c().a();
            str3 = cityA != null ? cityA.code : null;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused2) {
        }
        linkedHashMap.put("_city", str3);
        String strA2 = sc.a.a();
        if (strA2 == null) {
            strA2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("_currency", strA2);
        String strG = tg0.e.q().g();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("shpt_co", strG);
        Province provinceB = tg0.k.a().b();
        String str5 = provinceB != null ? provinceB.code : null;
        if (str5 == null) {
            str5 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("_state", str5);
        String str6 = Build.VERSION.RELEASE;
        if (str6 == null) {
            str6 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("os_version", str6);
        String strC2 = wa0.b.c();
        if (strC2 != null) {
            str4 = strC2;
        }
        linkedHashMap.put("app_client_v", str4);
        linkedHashMap.put("apiversion", "103");
        try {
            String strA3 = AEGlobalExperimentSDK.a.A("ae_search_sversion_config");
            if (strA3 == null) {
                strA3 = "4.7";
            }
            linkedHashMap.put("sversion", strA3);
        } catch (Throwable unused3) {
            linkedHashMap.put("sversion", "4.7");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2128037084")) {
            iSurgeon2.surgeon$dispatch("2128037084", new Object[]{this, linkedHashMap});
        } else {
            linkedHashMap.put("abBucket", "unifiedRapidFilter,aeDelivery");
        }
        if (str.length() <= 0) {
            str = null;
        }
        if (str == null) {
            str = "mainSearch";
        }
        linkedHashMap.put("searchBizScene", str);
        linkedHashMap.put("supportNJ", "true");
        linkedHashMap.put("supportNewFeedback", "true");
        linkedHashMap.put("isAENSearch", "true");
        linkedHashMap.put("n", "20");
        linkedHashMap.put("harnessSearch", "true");
        try {
            if (j61.a.b().k()) {
                linkedHashMap.put(InitSecurityBridge.ARGS_USER_ID, String.valueOf(j61.a.b().c().memberSeq));
            }
        } catch (Throwable unused4) {
        }
        try {
            String strC3 = jy.a.a.c();
            if (strC3.length() > 0) {
                linkedHashMap.put("userid_algo", strC3);
            }
        } catch (Throwable unused5) {
        }
        try {
            if (y51.c.b().a().isDebug()) {
                linkedHashMap.put("debug", "true");
            }
        } catch (Throwable unused6) {
        }
        return linkedHashMap;
    }

    @NotNull
    public final String b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017094176")) {
            return (String) iSurgeon.surgeon$dispatch("-1017094176", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        String str = map.get("searchBizScene");
        String str2 = map.get("sellerId");
        return (!kotlin.jvm.internal.i.a(str, "shopSearch") || str2 == null || str2.length() == 0) ? "999" : "16881";
    }

    @NotNull
    public final String c(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825615555")) {
            return (String) iSurgeon.surgeon$dispatch("1825615555", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        String str = map.get("searchBizScene");
        if (str == null) {
            return "mainSearch";
        }
        if (str.length() <= 0) {
            str = null;
        }
        return str == null ? "mainSearch" : str;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47107484")) {
            return (String) iSurgeon.surgeon$dispatch("47107484", new Object[]{this});
        }
        try {
            String strA = AEGlobalExperimentSDK.a.A("ae_search_sversion_config");
            return strA == null ? "4.7" : strA;
        } catch (Throwable unused) {
            return "4.7";
        }
    }

    public final void e(@Nullable String str, @Nullable String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881865088")) {
            iSurgeon.surgeon$dispatch("-881865088", new Object[]{this, map, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        List listG = r.g(new String[]{"q", "osf"});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            CharSequence charSequence = (CharSequence) map.get((String) obj);
            if (charSequence == null || charSequence.length() == 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.toString();
        Objects.toString(map.keySet());
        Pair pair = new Pair("missingParams", JSON.toJSONString(arrayList));
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        HashMap mapG = i0.g(new Pair[]{pair, new Pair("appId", str2), new Pair("requestParams", JSON.toJSONString(map))});
        qx.a.a.a(str, "20001", "missing params: " + arrayList, mapG);
    }
}
