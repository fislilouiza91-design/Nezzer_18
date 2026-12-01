package android.taobao.windvane.jsbridge.api;

import android.os.Looper;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import c1.e;
import c1.n;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import q0.g;
import y.f;
import y.h;
import y.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVDevelopTool extends WVApiPlugin {
    private static final String TAG = "WVDevelopTool";
    private static int mLastMode;
    private boolean mIsDebugOpen = false;

    private void cleanUp(WVCallBackContext wVCallBackContext, String str) {
    }

    private void getConfigVersions(WVCallBackContext wVCallBackContext, String str) {
        WVConfigManager wVConfigManagerC = WVConfigManager.c();
        wVConfigManagerC.getClass();
        HashMap map = new HashMap();
        ConcurrentHashMap<String, h> concurrentHashMap = wVConfigManagerC.f221b;
        if (concurrentHashMap != null) {
            Enumeration<String> enumerationKeys = concurrentHashMap.keys();
            while (enumerationKeys.hasMoreElements()) {
                String strNextElement = enumerationKeys.nextElement();
                String strE = c1.b.e(strNextElement, SplashScreen.track.spmD);
                if (!strE.contains(".")) {
                    long j10 = Long.parseLong(strE);
                    if (j10 == 0) {
                        strE = "NO VERSION";
                    } else if (j10 == Long.MAX_VALUE) {
                        strE = "CUSTOM VERION";
                    }
                }
                map.put(strNextElement, strE);
            }
        }
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        for (String str2 : map.keySet()) {
            wVResult.addData(str2, (String) map.get(str2));
        }
        wVCallBackContext.success(wVResult);
    }

    private void getURLContentType(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("url", CodeInputView.EMPTY_TEXT);
            if (q.b(strOptString)) {
                wVResult.addData("type", (Object) (-1));
            } else if (q.d(strOptString)) {
                wVResult.addData("type", (Object) 8);
            } else if (q.c(strOptString)) {
                wVResult.addData("type", (Object) 2);
            } else {
                wVResult.addData("type", (Object) 1);
            }
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to getURLContentType");
            wVCallBackContext.error(wVResult);
        }
    }

    private void openRemoteLog(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("id", "123");
            jSONObject.optString("server", "http://h5.alibaba-inc.com");
            new String();
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to openRemoteLog");
            wVCallBackContext.error(wVResult);
        }
    }

    private void readMemoryStatisitcs(WVCallBackContext wVCallBackContext, String str) {
        wVCallBackContext.success();
    }

    private void resetConfig(WVCallBackContext wVCallBackContext, String str) {
        WVConfigManager.c().d();
        WVConfigManager.c().e(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
        wVCallBackContext.success();
    }

    private void setDebugEnabled(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            if (new JSONObject(str).optBoolean("logLevel", true)) {
                d1.a aVar = new d1.a();
                HashMap map = n.f4589a;
                if (e.a()) {
                    n.h();
                } else {
                    n.f4590b = aVar;
                }
            } else {
                HashMap map2 = n.f4589a;
            }
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to setDebugEnabled");
            wVCallBackContext.error(wVResult);
        }
    }

    private void updateConfig(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("configName", CodeInputView.EMPTY_TEXT);
            String strOptString2 = jSONObject.optString("configUrl", CodeInputView.EMPTY_TEXT);
            WVConfigManager wVConfigManagerC = WVConfigManager.c();
            String strValueOf = String.valueOf(Long.MAX_VALUE);
            WVConfigManager.WVConfigUpdateFromType wVConfigUpdateFromType = WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0;
            wVConfigManagerC.getClass();
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strValueOf)) {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    a1.b.b().a(new android.taobao.windvane.config.c(wVConfigManagerC, strOptString, strValueOf, strOptString2, wVConfigUpdateFromType));
                } else {
                    wVConfigManagerC.a(strOptString, strValueOf, strOptString2, wVConfigUpdateFromType);
                }
            }
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        }
    }

    public final void clearPackageApp(String str, WVCallBackContext wVCallBackContext) {
    }

    public final void clearWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            a0.b.f6a = false;
            a0.b.f7b = null;
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable clearWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void clearWindVaneCache(String str, WVCallBackContext wVCallBackContext) {
        this.mWebView.clearCache();
        wVCallBackContext.success();
    }

    public void closeLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        g.setOpenLocPerformanceMonitor(false);
    }

    public void closeSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("isDebugEnabled".equals(str)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("global", String.valueOf(e.c()));
            wVCallBackContext.success(wVResult);
            return true;
        }
        if ("clearWindVaneCache".equals(str)) {
            clearWindVaneCache(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewDebugEnabled".equals(str)) {
            setWebViewDebugEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewFinishJs".equals(str)) {
            setWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("clearWebViewFinishJs".equals(str)) {
            clearWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("setPackageAppEnabled".equals(str)) {
            setPackageAppEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("isPackageAppEnabled".equals(str)) {
            isPackageAppEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("setUCEnabled".equals(str)) {
            setUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("isUCEnabled".equals(str)) {
            isUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("readPackageAppMemoryInfo".equals(str)) {
            readPackageAppMemoryInfo(str2, wVCallBackContext);
            return true;
        }
        if ("readMemoryZCacheMap".equals(str)) {
            readMemoryZCacheMap(str2, wVCallBackContext);
            return true;
        }
        if ("readPackageAppDiskConfig".equals(str)) {
            readPackageAppDiskConfig(str2, wVCallBackContext);
            return true;
        }
        if ("clearPackageApp".equals(str)) {
            clearPackageApp(str2, wVCallBackContext);
            return true;
        }
        if ("updatePackageApp".equals(str)) {
            updatePackageApp(str2, wVCallBackContext);
            return true;
        }
        if ("getLocPerformanceData".equals(str)) {
            getLocPerformanceData(str2, wVCallBackContext);
            return true;
        }
        if ("openSpdyforDebug".equals(str)) {
            openSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("closeSpdyforDebug".equals(str)) {
            closeSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("openLocPerformanceMonitor".equals(str)) {
            openLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("closeLocPerformanceMonitor".equals(str)) {
            closeLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("resetConfig".equals(str)) {
            resetConfig(wVCallBackContext, str2);
            return true;
        }
        if ("updateConfig".equals(str)) {
            updateConfig(wVCallBackContext, str2);
            return true;
        }
        if ("getConfigVersions".equals(str)) {
            getConfigVersions(wVCallBackContext, str2);
            return true;
        }
        if ("setDebugEnabled".equals(str)) {
            setDebugEnabled(wVCallBackContext, str2);
            return true;
        }
        if ("readMemoryStatisitcs".equals(str)) {
            readMemoryStatisitcs(wVCallBackContext, str2);
            return true;
        }
        if ("getURLContentType".equals(str)) {
            getURLContentType(wVCallBackContext, str2);
            return true;
        }
        if (!"openRemoteLog".equals(str)) {
            return false;
        }
        openRemoteLog(wVCallBackContext, str2);
        return true;
    }

    public void getLocPerformanceData(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            wVResult.setData(new JSONObject(g.getInstance().getMonitorData().toString()));
            wVCallBackContext.success(wVResult);
        } catch (Exception e10) {
            wVCallBackContext.error(e10.getMessage());
        }
    }

    public final void isPackageAppEnabled(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        f.a();
        if (f.f16985a.f16988b == 0) {
            wVResult.addData("enabled", "false");
        } else {
            wVResult.addData("enabled", "true");
        }
        wVCallBackContext.success(wVResult);
    }

    public final void isUCEnabled(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        f.a();
        if (f.f16985a.f16993g) {
            wVResult.addData("enabled", "false");
        } else {
            wVResult.addData("enabled", "true");
        }
        wVCallBackContext.success(wVResult);
    }

    public void openLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        g.setOpenLocPerformanceMonitor(true);
    }

    public void openSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
    }

    public final void readMemoryPrefixes(String str, WVCallBackContext wVCallBackContext) {
    }

    public final void readMemoryZCacheMap(String str, WVCallBackContext wVCallBackContext) {
        u0.b globalConfig = r0.e.getWvPackageAppConfig() != null ? r0.e.getWvPackageAppConfig().getGlobalConfig() : null;
        if (globalConfig == null) {
            wVCallBackContext.error();
        } else {
            wVCallBackContext.success(JSON.toJSONString(globalConfig.getZcacheResConfig()));
        }
    }

    public final void readPackageAppDiskConfig(String str, WVCallBackContext wVCallBackContext) {
        String globalConfig = r0.g.getInstance().readGlobalConfig(false);
        WVResult wVResult = new WVResult();
        wVResult.addData("text", globalConfig);
        wVCallBackContext.success(wVResult);
    }

    public final void readPackageAppDiskFileList(String str, WVCallBackContext wVCallBackContext) {
    }

    public final void readPackageAppMemoryInfo(String str, WVCallBackContext wVCallBackContext) {
        u0.b globalConfig = r0.e.getWvPackageAppConfig() != null ? r0.e.getWvPackageAppConfig().getGlobalConfig() : null;
        if (globalConfig == null) {
            wVCallBackContext.error();
        } else {
            wVCallBackContext.success(JSON.toJSONString(globalConfig));
        }
    }

    public final void setPackageAppEnabled(String str, WVCallBackContext wVCallBackContext) {
        try {
            if (new JSONObject(str).optBoolean("enable", false)) {
                f.a();
                f.f16985a.f16988b = 2;
            } else {
                f.a();
                f.f16985a.f16988b = 0;
            }
            wVCallBackContext.success();
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public final void setUCEnabled(String str, WVCallBackContext wVCallBackContext) {
        try {
            if (new JSONObject(str).optBoolean("enable", false)) {
                f.a();
                f.f16985a.f16993g = false;
                Toast.makeText(this.mContext, "启用UC, 重启后生效", 1).show();
            } else {
                f.a();
                f.f16985a.f16993g = true;
                Toast.makeText(this.mContext, "关闭UC, 重启后生效", 1).show();
            }
            wVCallBackContext.success();
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public final void setWebViewDebugEnabled(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("enabled", false);
            android.taobao.windvane.webview.h hVar = this.mWebView;
            if (hVar instanceof WVWebView) {
                WebView.setWebContentsDebuggingEnabled(zOptBoolean);
            }
            this.mIsDebugOpen = zOptBoolean;
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable debugging");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void setWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("js");
            boolean z10 = a0.b.f6a;
            if (!TextUtils.isEmpty(strOptString)) {
                a0.b.f6a = true;
                a0.b.f7b = strOptString;
            }
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to enable setWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void updatePackageApp(String str, WVCallBackContext wVCallBackContext) {
        WVConfigManager.c().d();
        WVConfigManager.c().e(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
        wVCallBackContext.success();
    }
}
