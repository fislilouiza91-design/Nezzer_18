package y;

import android.os.Build;
import android.taobao.windvane.config.WVConfigManager;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f16985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile f f16986b;

    static {
        g gVar = new g();
        gVar.f16987a = SplashScreen.track.spmD;
        gVar.f16988b = 2;
        gVar.f16989c = 2;
        gVar.f16990d = new String[0];
        gVar.f16991e = 1.0d;
        gVar.f16992f = 1.0d;
        gVar.f16993g = false;
        gVar.f16994h = CodeInputView.EMPTY_TEXT;
        gVar.f16995i = CodeInputView.EMPTY_TEXT;
        d dVar = new d();
        dVar.f16966a = CodeInputView.EMPTY_TEXT;
        dVar.f16967b = "20000";
        dVar.f16968c = 5;
        dVar.f16969d = 134217728;
        dVar.f16970e = false;
        dVar.f16971f = 60;
        dVar.f16972g = 8388608;
        dVar.f16973h = 100663296;
        dVar.f16974i = 100663296;
        dVar.a("{}");
        gVar.f16996j = dVar;
        gVar.f16997k = CodeInputView.EMPTY_TEXT;
        gVar.f16998l = CodeInputView.EMPTY_TEXT;
        gVar.f16999m = 0;
        gVar.f17000n = CodeInputView.EMPTY_TEXT;
        gVar.f17001o = false;
        gVar.f17002p = true;
        gVar.f17003q = false;
        gVar.f17004r = CodeInputView.EMPTY_TEXT;
        gVar.f17005s = false;
        gVar.f17006t = 0;
        gVar.f17007u = 1;
        gVar.f17008v = 2;
        gVar.f17009w = 3;
        gVar.f17010x = false;
        gVar.f17011y = true;
        gVar.f17012z = 20L;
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
        f16985a = gVar;
        f16986b = null;
    }

    public static f a() {
        if (f16986b == null) {
            synchronized (f.class) {
                try {
                    if (f16986b == null) {
                        f16986b = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16986b;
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
                String strOptString = jSONObject.optString("v", CodeInputView.EMPTY_TEXT);
                if (!TextUtils.isEmpty(strOptString)) {
                    g gVar = f16985a;
                    gVar.f16987a = strOptString;
                    long jOptLong = jSONObject.optLong("configUpdateInterval", 0L);
                    if (jOptLong >= 0) {
                        WVConfigManager.c().getClass();
                        WVConfigManager.f217f = jOptLong;
                    }
                    jSONObject.optDouble("packagePriorityWeight", 0.1d);
                    gVar.f16988b = jSONObject.optInt("packageAppStatus", 2);
                    gVar.f16989c = jSONObject.optInt("monitorStatus", 2);
                    jSONObject.optInt("urlRuleStatus", 2);
                    jSONObject.optInt("packageMaxAppCount", 100);
                    jSONObject.optString("urlScheme", "http").replace(":", CodeInputView.EMPTY_TEXT);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verifySampleRate");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.toString();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("monitoredApps");
                    if (jSONArrayOptJSONArray != null) {
                        String[] strArr = new String[jSONArrayOptJSONArray.length()];
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            try {
                                strArr[i10] = jSONArrayOptJSONArray.getString(i10);
                            } catch (JSONException e10) {
                                c1.n.c("obtain monitoredApp error ==>", e10.getMessage());
                            }
                        }
                        gVar.f16990d = strArr;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("aliNetworkDegradeDomains");
                    if (jSONArrayOptJSONArray2 != null) {
                        String[] strArr2 = new String[jSONArrayOptJSONArray2.length()];
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                            try {
                                strArr2[i11] = jSONArrayOptJSONArray2.getString(i11);
                            } catch (JSONException e11) {
                                c1.n.c("obtain needDegradeDomains error ==>", e11.getMessage());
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
                    String strOptString3 = jSONObject.optString("ucParam", CodeInputView.EMPTY_TEXT);
                    if (!TextUtils.isEmpty(strOptString3) && (dVar = gVar.f16996j) != null) {
                        dVar.a(strOptString3);
                    }
                    jSONObject.optBoolean("enableUCShareCore", true);
                    gVar.f16993g = jSONObject.optBoolean("useSystemWebView", false);
                    gVar.f16991e = jSONObject.optDouble("ucsdk_alinetwork_rate", 1.0d);
                    gVar.f16992f = jSONObject.optDouble("ucsdk_image_strategy_rate", 1.0d);
                    gVar.f16994h = jSONObject.optString("cookieUrlRule", CodeInputView.EMPTY_TEXT);
                    gVar.f16995i = jSONObject.optString("ucCoreUrl", CodeInputView.EMPTY_TEXT);
                    jSONObject.optString("shareBlankList", CodeInputView.EMPTY_TEXT);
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
                    gVar.f16997k = jSONObject.optString("packageZipPrefix", CodeInputView.EMPTY_TEXT);
                    gVar.f16998l = jSONObject.optString("packageZipPreviewPrefix", CodeInputView.EMPTY_TEXT);
                    gVar.f17002p = jSONObject.optBoolean("ucSkipOldKernel", true);
                    gVar.f17001o = jSONObject.optBoolean("useUCPlayer", false);
                    gVar.f17003q = jSONObject.optBoolean("enableUCPrecache", false);
                    gVar.f17004r = jSONObject.optString("precachePackageName", CodeInputView.EMPTY_TEXT);
                    gVar.f17005s = jSONObject.optBoolean("enableUCPrecacheDoc", false);
                    gVar.f17006t = jSONObject.optInt("initUCCorePolicy", gVar.f17006t);
                    jSONObject.optInt("initWebPolicy", 19);
                    jSONObject.optString("initOldCoreVersions", "3.*");
                    gVar.f17007u = jSONObject.optInt("webMultiPolicy", gVar.f17007u);
                    gVar.f17008v = jSONObject.optInt("gpuMultiPolicy", gVar.f17008v);
                    jSONObject.optInt("ucMultiTimeOut", 8000);
                    jSONObject.optBoolean("ucMultiServiceSpeedUp", false);
                    gVar.f17009w = jSONObject.optInt("downloadCoreType", gVar.f17009w);
                    jSONObject.optBoolean("openLog", false);
                    gVar.C = jSONObject.optInt("UCCookieType", gVar.C);
                    gVar.D = jSONObject.optBoolean("staticWebViewClose", gVar.D);
                    gVar.E = jSONObject.optBoolean("enable_document_preload", gVar.E);
                    gVar.F = jSONObject.optBoolean("enableSsrRequestInSystemWebView", gVar.F);
                    gVar.G = jSONObject.optBoolean("enableMtopSsrRequest", gVar.G);
                    gVar.H = jSONObject.optInt("ucInitWebViewMaxWaitMills", gVar.H);
                    gVar.I = jSONObject.optBoolean("enableAndroid14Adaptation", gVar.I);
                    try {
                        gVar.f16999m = jSONObject.optInt("zipDegradeMode", 0);
                        gVar.f17000n = jSONObject.optString("zipDegradeList", CodeInputView.EMPTY_TEXT);
                        String str2 = Build.BRAND + "@" + Build.VERSION.RELEASE;
                        String str3 = gVar.f17000n;
                        if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split(",")) != null) {
                            for (String str4 : strArrSplit) {
                                if (str2.equalsIgnoreCase(str4)) {
                                    c1.n.g();
                                    gVar.f17010x = true;
                                    if (gVar.f16999m != 2) {
                                        break;
                                    }
                                    gVar.f16988b = 0;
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
