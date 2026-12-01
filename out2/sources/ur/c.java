package ur;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-479343948")) {
                return (String) iSurgeon.surgeon$dispatch("-479343948", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder(20);
            try {
                HashMap map = new HashMap();
                ic.a.c().d().a(map);
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        sb.append((String) entry.getKey());
                        sb.append(":");
                        sb.append((String) entry.getValue());
                        sb.append(";");
                    }
                }
                String strEncode = Uri.encode(sb.toString());
                i.e(strEncode, "encode(sb.toString())");
                return strEncode;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return InitSecurityBridge.BLANK_STRING;
            }
        }

        @NotNull
        public final Map<String, String> b(@Nullable String str) {
            Object obj;
            Province provinceB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2113791169")) {
                return (Map) iSurgeon.surgeon$dispatch("2113791169", new Object[]{this, str});
            }
            if (str == null) {
                return i0.e();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                String cookie = CookieManager.getInstance().getCookie(str);
                String str2 = InitSecurityBridge.BLANK_STRING;
                if (cookie == null) {
                    cookie = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("Cookie", cookie);
                Uri uri = Uri.parse(str);
                a aVar = c.a;
                i.e(uri, "uri");
                String strC = aVar.c(uri);
                if (er.a.a.H(uri)) {
                    linkedHashMap.put("f-refer", "adc_prerender");
                }
                if (!TextUtils.isEmpty(strC)) {
                    String strEncode = URLEncoder.encode(strC, "utf-8");
                    i.e(strEncode, "encodeBiz");
                    linkedHashMap.put("x-reqbiz-ext", strEncode);
                    linkedHashMap.put("x-reqbiz-ext-ssr", "true");
                }
                if (er.a.B(uri)) {
                    linkedHashMap.put("x-force-bottom", "1");
                }
                if (StreamingSsrConfig.a.a()) {
                    linkedHashMap.put("x-bext", aVar.a());
                }
                j.a aVar2 = j.a;
                int iD = aVar2.d();
                int iE = aVar2.e();
                com.aliexpress.adc.utils.d.z("bugfix:current height: " + iD + ", width: " + iE);
                if (iD < iE) {
                    linkedHashMap.put("Viewport-Width", String.valueOf(iD));
                    linkedHashMap.put("Viewport-Height", String.valueOf(iE));
                } else {
                    linkedHashMap.put("Viewport-Width", String.valueOf(iE));
                    linkedHashMap.put("Viewport-Height", String.valueOf(iD));
                }
                AdcConfigManager adcConfigManager = AdcConfigManager.a;
                if (adcConfigManager.e("enable_add_header_region_params", true)) {
                    String strA = ag0.j.a();
                    if (strA == null) {
                        strA = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put("x-locale", strA);
                    String appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
                    if (appCurrencyCode == null) {
                        appCurrencyCode = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put("x-currency", appCurrencyCode);
                    String strG = tg0.e.q().g();
                    if (strG == null) {
                        strG = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put("x-region", strG);
                    k kVarA = k.a();
                    String str3 = (kVarA == null || (provinceB = kVarA.b()) == null) ? null : provinceB.code;
                    if (str3 == null) {
                        str3 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put("x-province", str3);
                    City cityA = tg0.b.c().a();
                    String str4 = cityA != null ? cityA.code : null;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    linkedHashMap.put("x-city", str2);
                }
                if (adcConfigManager.e("enable_add_header_userid_algo", true)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strE = j61.a.b().e();
                        com.aliexpress.adc.utils.d.z("getReloginUserId cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, result: " + strE);
                        if (!TextUtils.isEmpty(strE)) {
                            i.e(strE, "userIdAlgo");
                            linkedHashMap.put("userid-algo", strE);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
                linkedHashMap.put("_isDarkMode", com.aliexpress.adc.utils.a.b());
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                com.aliexpress.adc.utils.d.j("CommonRequestParam", th3);
            }
            return linkedHashMap;
        }

        @JvmStatic
        @NotNull
        public final String c(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "175766959")) {
                return (String) iSurgeon.surgeon$dispatch("175766959", new Object[]{this, uri});
            }
            try {
                String strC = com.alibaba.aliexpress.gundam.ocean.mtop.c.d().c(uri.getHost());
                i.e(strC, "getsInstance().getHeaderStrForMtopSsr(uri.host)");
                return strC;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return InitSecurityBridge.BLANK_STRING;
            }
        }

        @JvmStatic
        @NotNull
        public final String d(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2002648928")) {
                return (String) iSurgeon.surgeon$dispatch("2002648928", new Object[]{this, str});
            }
            try {
                Uri uri = Uri.parse(str);
                a aVar = c.a;
                i.e(uri, "uri");
                return aVar.c(uri);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return InitSecurityBridge.BLANK_STRING;
            }
        }
    }
}
