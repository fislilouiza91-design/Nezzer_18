package y;

import android.os.Build;
import android.taobao.windvane.config.WVConfigManager;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f73589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile f f73590b;

    static {
        g gVar = new g();
        gVar.f73591a = "0";
        gVar.f73592b = 2;
        gVar.f73593c = 2;
        gVar.f73594d = new String[0];
        gVar.f73595e = 1.0d;
        gVar.f73596f = 1.0d;
        gVar.f73597g = false;
        gVar.f73598h = "";
        gVar.f73599i = "";
        d dVar = new d();
        dVar.f73570a = "";
        dVar.f73571b = "20000";
        dVar.f73572c = 5;
        dVar.f73573d = 134217728;
        dVar.f73574e = false;
        dVar.f73575f = 60;
        dVar.f73576g = 8388608;
        dVar.f73577h = 100663296;
        dVar.f73578i = 100663296;
        dVar.a("{}");
        gVar.f73600j = dVar;
        gVar.f73601k = "";
        gVar.f73602l = "";
        gVar.f73603m = 0;
        gVar.f73604n = "";
        gVar.f73605o = false;
        gVar.f73606p = true;
        gVar.f73607q = false;
        gVar.f73608r = "";
        gVar.f73609s = false;
        gVar.f73610t = 0;
        gVar.f73611u = 1;
        gVar.f73612v = 2;
        gVar.f73613w = 3;
        gVar.f73614x = false;
        gVar.f73615y = true;
        gVar.f73616z = 20L;
        gVar.A = 20L;
        gVar.B = true;
        gVar.C = 1;
        gVar.D = true;
        gVar.E = true;
        gVar.F = false;
        gVar.G = true;
        gVar.H = 4000;
        gVar.I = true;
        gVar.J = false;
        f73589a = gVar;
        f73590b = null;
    }

    public static f a() {
        if (f73590b == null) {
            synchronized (f.class) {
                try {
                    if (f73590b == null) {
                        f73590b = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f73590b;
    }

    public static int b(String str) {
        JSONObject jSONObject;
        String[] strArrSplit;
        d dVar;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.V, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    g gVar = f73589a;
                    gVar.f73591a = strOptString;
                    long jOptLong = jSONObject.optLong("configUpdateInterval", 0L);
                    if (jOptLong >= 0) {
                        WVConfigManager.c().getClass();
                        WVConfigManager.f737f = jOptLong;
                    }
                    jSONObject.optDouble("packagePriorityWeight", 0.1d);
                    gVar.f73592b = jSONObject.optInt("packageAppStatus", 2);
                    gVar.f73593c = jSONObject.optInt("monitorStatus", 2);
                    jSONObject.optInt("urlRuleStatus", 2);
                    jSONObject.optInt("packageMaxAppCount", 100);
                    jSONObject.optString("urlScheme", OConstant.HTTP).replace(Constants.Symbol.COLON, "");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verifySampleRate");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.toString();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("monitoredApps");
                    if (jSONArrayOptJSONArray != null) {
                        String[] strArr = new String[jSONArrayOptJSONArray.length()];
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                            try {
                                strArr[i12] = jSONArrayOptJSONArray.getString(i12);
                            } catch (JSONException e12) {
                                c1.n.c("obtain monitoredApp error ==>", e12.getMessage());
                            }
                        }
                        gVar.f73594d = strArr;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("aliNetworkDegradeDomains");
                    if (jSONArrayOptJSONArray2 != null) {
                        String[] strArr2 = new String[jSONArrayOptJSONArray2.length()];
                        for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                            try {
                                strArr2[i13] = jSONArrayOptJSONArray2.getString(i13);
                            } catch (JSONException e13) {
                                c1.n.c("obtain needDegradeDomains error ==>", e13.getMessage());
                            }
                        }
                    }
                    String strOptString2 = jSONObject.optString("disableInstallPeriod");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        String[] strArrSplit2 = strOptString2.trim().split("-");
                        if (strArrSplit2.length == 2) {
                            if (strArrSplit2[0].matches("^[0-9]*$")) {
                                Long.parseLong(strArrSplit2[0]);
                            }
                            if (strArrSplit2[1].matches("^[0-9]*$")) {
                                Long.parseLong(strArrSplit2[1]);
                            }
                        }
                    }
                    String strOptString3 = jSONObject.optString("ucParam", "");
                    if (!TextUtils.isEmpty(strOptString3) && (dVar = gVar.f73600j) != null) {
                        dVar.a(strOptString3);
                    }
                    jSONObject.optBoolean("enableUCShareCore", true);
                    gVar.f73597g = jSONObject.optBoolean("useSystemWebView", false);
                    gVar.f73595e = jSONObject.optDouble("ucsdk_alinetwork_rate", 1.0d);
                    gVar.f73596f = jSONObject.optDouble("ucsdk_image_strategy_rate", 1.0d);
                    gVar.f73598h = jSONObject.optString("cookieUrlRule", "");
                    gVar.f73599i = jSONObject.optString("ucCoreUrl", "");
                    jSONObject.optString("shareBlankList", "");
                    jSONObject.optString("excludeUCVersions", "1.12.11.0, 1.15.15.0, 1.14.13.0, 1.13.12.0");
                    jSONObject.optBoolean("isOpenCombo", false);
                    jSONObject.optBoolean("isCheckCleanup", true);
                    jSONObject.optBoolean("isAutoRegisterApp", false);
                    jSONObject.optBoolean("isUseTBDownloader", true);
                    jSONObject.optBoolean("isUseAliNetworkDelegate", true);
                    jSONObject.optInt("packageDownloadLimit", 30);
                    jSONObject.optInt("packageAccessInterval", 3000);
                    jSONObject.optInt("packageRemoveInterval", 432000000);
                    jSONObject.optInt("recoveryInterval", 432000000);
                    jSONObject.optInt("customsComboLimit", 1);
                    jSONObject.optInt("customsDirectQueryLimit", 10);
                    gVar.f73601k = jSONObject.optString("packageZipPrefix", "");
                    gVar.f73602l = jSONObject.optString("packageZipPreviewPrefix", "");
                    gVar.f73606p = jSONObject.optBoolean("ucSkipOldKernel", true);
                    gVar.f73605o = jSONObject.optBoolean("useUCPlayer", false);
                    gVar.f73607q = jSONObject.optBoolean("enableUCPrecache", false);
                    gVar.f73608r = jSONObject.optString("precachePackageName", "");
                    gVar.f73609s = jSONObject.optBoolean("enableUCPrecacheDoc", false);
                    gVar.f73610t = jSONObject.optInt("initUCCorePolicy", gVar.f73610t);
                    jSONObject.optInt("initWebPolicy", 19);
                    jSONObject.optString("initOldCoreVersions", "3.*");
                    gVar.f73611u = jSONObject.optInt("webMultiPolicy", gVar.f73611u);
                    gVar.f73612v = jSONObject.optInt("gpuMultiPolicy", gVar.f73612v);
                    jSONObject.optInt("ucMultiTimeOut", JosStatusCodes.RTN_CODE_COMMON_ERROR);
                    jSONObject.optBoolean("ucMultiServiceSpeedUp", false);
                    gVar.f73613w = jSONObject.optInt("downloadCoreType", gVar.f73613w);
                    jSONObject.optBoolean("openLog", false);
                    gVar.C = jSONObject.optInt("UCCookieType", gVar.C);
                    gVar.D = jSONObject.optBoolean("staticWebViewClose", gVar.D);
                    gVar.E = jSONObject.optBoolean("enable_document_preload", gVar.E);
                    gVar.F = jSONObject.optBoolean("enableSsrRequestInSystemWebView", gVar.F);
                    gVar.G = jSONObject.optBoolean("enableMtopSsrRequest", gVar.G);
                    gVar.H = jSONObject.optInt("ucInitWebViewMaxWaitMills", gVar.H);
                    gVar.I = jSONObject.optBoolean("enableAndroid14Adaptation", gVar.I);
                    try {
                        gVar.f73603m = jSONObject.optInt("zipDegradeMode", 0);
                        gVar.f73604n = jSONObject.optString("zipDegradeList", "");
                        String str2 = Build.BRAND + "@" + Build.VERSION.RELEASE;
                        String str3 = gVar.f73604n;
                        if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split(",")) != null) {
                            for (String str4 : strArrSplit) {
                                if (str2.equalsIgnoreCase(str4)) {
                                    c1.n.g();
                                    gVar.f73614x = true;
                                    if (gVar.f73603m != 2) {
                                        break;
                                    }
                                    gVar.f73592b = 0;
                                    c1.n.h();
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    z0.d.c().d(6012);
                    return jSONObject.length();
                }
            }
        }
        return 0;
    }
}
