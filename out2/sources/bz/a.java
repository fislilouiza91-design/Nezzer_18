package bz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.Env;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final Map<String, String> a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384001332")) {
            return (Map) iSurgeon.surgeon$dispatch("-384001332", new Object[]{this, str});
        }
        LinkedHashMap linkedHashMapD = ag0.i.d("categoryRequest", "homePageThemeTab", "categoryThemeTab", str);
        linkedHashMapD.put("appId", "35917");
        linkedHashMapD.put("osf", "category_navigate_newTab2");
        linkedHashMapD.put("supportNJ", "true");
        linkedHashMapD.put("isAENSearch", "true");
        linkedHashMapD.put("clientType", "android");
        linkedHashMapD.put("appVersion", String.valueOf(wa0.b.b()));
        String strC = wa0.b.c();
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapD.put("app_client_v", strC);
        linkedHashMapD.put("sversion", "4.7");
        linkedHashMapD.putAll(b());
        String strC2 = ne.a.c(com.aidc.immortal.a.a);
        if (strC2 != null) {
            str2 = strC2;
        }
        linkedHashMapD.put(InitSecurityBridge.ARGS_UTDID, str2);
        try {
            if (j61.a.b().k()) {
                linkedHashMapD.put("userMemberSeq", String.valueOf(j61.a.b().c().memberSeq));
            }
        } catch (Throwable unused) {
        }
        return linkedHashMapD;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0073 -> B:25:0x0074). Please report as a decompilation issue!!! */
    @NotNull
    public final Map<String, String> b() {
        String strA;
        String strG;
        String strU;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944329242")) {
            return (Map) iSurgeon.surgeon$dispatch("1944329242", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            strA = sc.a.a();
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused) {
        }
        linkedHashMap.put("currency", strA);
        try {
            strG = tg0.e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
        } catch (Throwable unused2) {
        }
        linkedHashMap.put("shipTo", strG);
        linkedHashMap.put("shpt_co", strG);
        try {
            String appLanguage = tg0.i.e().getAppLanguage();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1373208496")) {
                strU = (String) iSurgeon2.surgeon$dispatch("-1373208496", new Object[]{this, appLanguage});
            } else {
                strU = (appLanguage == null || appLanguage.length() == 0) ? InitSecurityBridge.BLANK_STRING : w.U(appLanguage, "_");
            }
        } catch (Throwable unused3) {
        }
        linkedHashMap.put("language", strU);
        linkedHashMap.put("lang", strU);
        try {
            String strFindLocale = Env.findLocale();
            if (strFindLocale != null) {
                str = strFindLocale;
            }
        } catch (Throwable unused4) {
        }
        linkedHashMap.put("locale", str);
        return linkedHashMap;
    }
}
