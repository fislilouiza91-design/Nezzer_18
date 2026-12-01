package ge0;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.ut.device.UTDevice;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import tg0.k;
import xa.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nSearchRequestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchRequestUtils.kt\ncom/aliexpress/component/searchframework/util/SearchRequestUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,76:1\n37#2,2:77\n*S KotlinDebug\n*F\n+ 1 SearchRequestUtils.kt\ncom/aliexpress/component/searchframework/util/SearchRequestUtils\n*L\n63#1:77,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final Map<String, String> a() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140533034")) {
            return (Map) iSurgeon.surgeon$dispatch("2140533034", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(zd0.a.a.a());
        boolean zK = j61.a.b().k();
        String str = InitSecurityBridge.BLANK_STRING;
        if (zK) {
            try {
                LoginInfo loginInfoC = j61.a.b().c();
                if (loginInfoC == null || (string = Long.valueOf(loginInfoC.memberSeq).toString()) == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                Result.constructor-impl((String) linkedHashMap.put(InitSecurityBridge.ARGS_USER_ID, string));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        String utdid = UTDevice.getUtdid(com.aidc.immortal.a.a);
        i.e(utdid, "getUtdid(ApplicationContext.getContext())");
        linkedHashMap.put("utd_id", utdid);
        String strB = wa0.a.b();
        i.e(strB, "getTTID()");
        linkedHashMap.put("ttid", strB);
        String strC = ne.a.c(com.aidc.immortal.a.a);
        i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
        linkedHashMap.put("deviceId", strC);
        linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
        linkedHashMap.put("clientType", "android");
        String appLanguage = tg0.i.e().getAppLanguage();
        if (appLanguage == null) {
            appLanguage = "en_US";
        }
        linkedHashMap.put("locale", appLanguage);
        String strA = e.a();
        i.e(strA, "getSVersion()");
        linkedHashMap.put("sversion", strA);
        String strG = tg0.e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("shpt_co", strG);
        String strG2 = tg0.e.q().g();
        i.e(strG2, "getInstance().countryCode");
        linkedHashMap.put("shipToCountry", strG2);
        Province provinceB = k.a().b();
        String str2 = provinceB != null ? provinceB.code : InitSecurityBridge.BLANK_STRING;
        i.e(str2, "provinceCode");
        linkedHashMap.put("_state", str2);
        City cityA = tg0.b.c().a();
        String str3 = cityA != null ? cityA.code : null;
        if (str3 != null) {
            str = str3;
        }
        linkedHashMap.put("_city", str);
        String strA2 = sc.c.a();
        i.e(strA2, "getAppLanguage()");
        linkedHashMap.put("_lang", strA2);
        String strA3 = sc.a.a();
        i.e(strA3, "getAppCurrencyCode()");
        linkedHashMap.put("_currency", strA3);
        String strA4 = sc.a.a();
        i.e(strA4, "getAppCurrencyCode()");
        linkedHashMap.put("currency", strA4);
        String appLanguage2 = tg0.i.e().getAppLanguage();
        if (appLanguage2 != null) {
            String[] strArr = (String[]) w.M(appLanguage2, new String[]{"_"}, 0, 6).toArray(new String[0]);
            if (strArr.length == 0) {
                linkedHashMap.put("lang", "en");
            } else {
                linkedHashMap.put("lang", strArr[0]);
            }
        } else {
            linkedHashMap.put("lang", "en");
        }
        return linkedHashMap;
    }
}
