package com.aliexpress.android.aesearch.category.usecase;

import android.os.Build;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.Env;
import com.ut.device.UTDevice;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public final Map<String, String> a() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505723919")) {
            return (Map) iSurgeon.surgeon$dispatch("1505723919", new Object[]{this});
        }
        LinkedHashMap linkedHashMapC = androidx.credentials.d1.c("clientType", "android");
        linkedHashMapC.put("appVersion", String.valueOf(wa0.b.b()));
        String strC = wa0.b.c();
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("app_client_v", strC);
        String strB = wa0.a.b();
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("ttid", strB);
        String strFindLocale = Env.findLocale();
        if (strFindLocale == null) {
            strFindLocale = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("locale", strFindLocale);
        String utdid = UTDevice.getUtdid(com.aidc.immortal.a.a);
        if (utdid == null) {
            utdid = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put(InitSecurityBridge.ARGS_UTDID, utdid);
        String appLanguage = tg0.i.e().getAppLanguage();
        if (appLanguage == null || (str = (String) kotlin.collections.y.I(kotlin.text.w.M(appLanguage, new String[]{"_"}, 0, 6))) == null) {
            str = "en";
        }
        linkedHashMapC.put("lang", str);
        String strA = sc.c.a();
        if (strA == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("language", strA);
        String strA2 = sc.a.a();
        if (strA2 == null) {
            strA2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("currency", strA2);
        String strG = tg0.e.q().g();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("shipTo", strG);
        String strG2 = tg0.e.q().g();
        if (strG2 == null) {
            strG2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("shpt_co", strG2);
        String str3 = Build.VERSION.RELEASE;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMapC.put("os_version", str2);
        try {
            String strA3 = AEGlobalExperimentSDK.a.A("ae_search_sversion_config");
            if (strA3 == null) {
                strA3 = "4.7";
            }
            linkedHashMapC.put("sversion", strA3);
        } catch (Throwable unused) {
            linkedHashMapC.put("sversion", "4.7");
        }
        linkedHashMapC.put("supportNJ", "true");
        linkedHashMapC.put("isAENSearch", "true");
        return linkedHashMapC;
    }

    @Nullable
    public final String b() {
        Object obj;
        LoginInfo loginInfoC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469012612")) {
            return (String) iSurgeon.surgeon$dispatch("-469012612", new Object[]{this});
        }
        try {
            j61.a aVarB = j61.a.b();
            if (!aVarB.k()) {
                aVarB = null;
            }
            obj = Result.constructor-impl((aVarB == null || (loginInfoC = aVarB.c()) == null) ? null : Long.valueOf(loginInfoC.memberSeq).toString());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
