package q0;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {
    public static final String JS_ERROR_POINT = "JavaScriptError";
    public static final String MONITOR_POINT_CORE_INIT_TIME = "CoreInitTime";
    public static final String MONITOR_POINT_CORE_TYPE_BY_PV = "CoreTypeByPV";
    public static final String MONITOR_POINT_DIURNAL_OVERVIEW = "DiurnalOverview";
    public static final String MONITOR_POINT_MULTI_PROCESS = "MultiProcess";
    public static final String MONITOR_POINT_PARAM_PARSE_ERROR = "ParamParseError";
    public static final String MONITOR_POINT_WEBVIEW_WRAP_TYPE = "WebViewWrapType";
    public static final String MONITOR_POINT_WEB_CORE_TYPE = "WebViewCoreType";
    public static final String MONITOR_POINT_WEB_CORE_TYPE_BY_PV = "WebViewCoreTypeByPV";
    public static final String MONITOR_POINT_WV_INIT_TIME = "WVInitTime";
    public static final String MONITOR_POINT_ZCACHE_DOWNLOAD_TIME = "ZCacheDownLoadTime";
    public static final String MONITOR_POINT_ZCACHE_RESPONSE_TIME_OUT = "ZcacheResponseTime";
    public static final String NATIVE_ERROR_POINT = "NativeError";
    public static boolean OFF = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15356a = false;

    public static Measure a(String str, double d10, double d11) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(d10), Double.valueOf(d11));
        return measure;
    }

    public static void commitConifgUpdateError(String str, int i10, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "Config", str, Integer.toString(i10), str2);
    }

    public static void commitConifgUpdateInfo(String str, int i10, long j10, int i11, int i12) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(WVPluginManager.KEY_NAME, str);
            dimensionValueSetCreate.setValue("from", Integer.toString(i10));
            dimensionValueSetCreate.setValue("isSuccess", Integer.toString(i11));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateTime", j10);
            measureValueSetCreate.setValue("updateCount", i12);
            AppMonitor.Stat.commit("WindVane", "Config", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitConifgUpdateSuccess(String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("WindVane", "Config", str);
    }

    public static void commitCoreInitTime(long j10, String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("initTime", j10);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_CORE_INIT_TIME, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitCoreTypeByPV(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            dimensionValueSetCreate.setValue("coreType", str2);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_CORE_TYPE_BY_PV, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitEmptyPage(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        c1.n.h();
        AppMonitor.Alarm.commitFail("WindVane", "PageEmpty", str, "101", str2);
    }

    public static void commitFail(String str, int i10, String str2, String str3) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", str, str3, Integer.toString(i10), str2);
    }

    public static void commitInSecurityHost(String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "insecurityHost", "101", str);
    }

    public static void commitJsBridgeReturn(String str, String str2, String str3, String str4) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(WVPluginManager.KEY_NAME, str);
            dimensionValueSetCreate.setValue("ret", str2);
            dimensionValueSetCreate.setValue("message", str3);
            dimensionValueSetCreate.setValue("url", str4);
            AppMonitor.Stat.commit("WindVane", "JSBridgeReturn", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitOffMonitor(String str, String str2, String str3) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "OffMonitor", str2, str3, str);
    }

    public static void commitPackageAppUpdateError(String str, String str2, String str3) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "PackageApp", str3, str, str2);
    }

    public static void commitPackageAppUpdateInfo(u0.a aVar, String str, String str2, long j10, long j11, long j12, long j13) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appName", aVar.name);
            dimensionValueSetCreate.setValue("version", aVar.f16282v);
            dimensionValueSetCreate.setValue("seq", String.valueOf(aVar.f16280s));
            dimensionValueSetCreate.setValue("online", str);
            dimensionValueSetCreate.setValue("networkSupport", str2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateTime", j10);
            measureValueSetCreate.setValue("downloadTime", j11);
            measureValueSetCreate.setValue("publishTime", j12);
            measureValueSetCreate.setValue("notificationTime", j13);
            AppMonitor.Stat.commit("WindVane", "PackageApp", dimensionValueSetCreate, measureValueSetCreate);
            c1.n.f();
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageAppUpdateSuccess(String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("WindVane", "PackageApp", str);
    }

    public static void commitPackageAppVisitError(String str, String str2, String str3) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "PackageAppVisit", str, str3, str2);
    }

    public static void commitPackageAppWarning(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "PackageWarning", str, "1", str2);
    }

    public static void commitPackageClearUpInfo(long j10, int i10, int i11, int i12, float f10, int i13, int i14, float f11, int i15) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("cleanCause", String.valueOf(i15));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("beforeDelSpace", j10);
            measureValueSetCreate.setValue("expectedNum", i10);
            measureValueSetCreate.setValue("installedNum", i11);
            measureValueSetCreate.setValue("willDeleteCount", i12);
            measureValueSetCreate.setValue("customRadio", f10);
            measureValueSetCreate.setValue("noCacheCount", i13);
            measureValueSetCreate.setValue("normalCount", i14);
            measureValueSetCreate.setValue("noCacheRatio", f11);
            AppMonitor.Stat.commit("WindVane", "PackageCleanUp", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageQueueInfo(String str, long j10, long j11) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("isInitialUpdate", str);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("updateCount", j10);
            measureValueSetCreate.setValue("successCount", j11);
            AppMonitor.Stat.commit("WindVane", "PackageQueue", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageUpdateStartInfo(long j10, long j11) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("t_startTime", j10);
            measureValueSetCreate.setValue("t_endTime", j11);
            AppMonitor.Stat.commit("WindVane", "PackageUpdateStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageVisitInfo(String str, String str2, long j10, long j11, long j12, long j13, long j14) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pkgName", str);
            dimensionValueSetCreate.setValue("hasVerifyTime", str2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue(Log.FIELD_NAME_TIME, j10);
            measureValueSetCreate.setValue("matchTime", j11);
            measureValueSetCreate.setValue("readTime", j12);
            measureValueSetCreate.setValue("verifyTime", j13);
            AppMonitor.Stat.commit("WindVane", "PackageAppVisit", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageVisitStartInfo(String str, long j10) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pkgName", str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue(Log.FIELD_NAME_TIME, j10);
            AppMonitor.Stat.commit("WindVane", "PackageVisitStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitPackageVisitSuccess(String str, long j10) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            AppMonitor.Alarm.commitSuccess("WindVane", "PackageAppVisit", str + "-" + j10);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitParamParseError(String str, String str2, String str3, String str4) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pageUrl", str);
            dimensionValueSetCreate.setValue("crashInfo", str2);
            dimensionValueSetCreate.setValue("params", str3);
            dimensionValueSetCreate.setValue("invokeMethod", str4);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_PARAM_PARSE_ERROR, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitPerformanceInfo(l lVar) {
        JSONObject jSONObject;
        l.c cVar;
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", lVar.url);
            dimensionValueSetCreate.setValue("via", lVar.args.via);
            dimensionValueSetCreate.setValue("pkgName", lVar.stat.packageAppName);
            dimensionValueSetCreate.setValue("pkgVersion", lVar.stat.packageAppVersion);
            dimensionValueSetCreate.setValue("pkgSeq", lVar.stat.appSeq);
            dimensionValueSetCreate.setValue("fromType", String.valueOf(lVar.stat.fromType));
            dimensionValueSetCreate.setValue("hasInit", lVar.isInit ? "1" : SplashScreen.track.spmD);
            dimensionValueSetCreate.setValue("isFinished", String.valueOf(lVar.stat.finish));
            dimensionValueSetCreate.setValue("statusCode", String.valueOf(lVar.args.statusCode));
            dimensionValueSetCreate.setValue("verifyError", String.valueOf(lVar.stat.verifyError));
            dimensionValueSetCreate.setValue("protocolType", lVar.protocolType);
            dimensionValueSetCreate.setValue("inMainProcess", c1.a.b(y.a.f16949n) ? "1" : SplashScreen.track.spmD);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("verifyResTime", lVar.stat.verifyResTime);
            measureValueSetCreate.setValue("verifyTime", lVar.stat.verifyTime);
            measureValueSetCreate.setValue("verifyCacheSize", lVar.stat.verifyCacheSize);
            measureValueSetCreate.setValue("allVerifyTime", lVar.stat.allVerifyTime);
            measureValueSetCreate.setValue("initTime", lVar.init);
            measureValueSetCreate.setValue("tcp", 0.0d);
            measureValueSetCreate.setValue("ssl", 0.0d);
            measureValueSetCreate.setValue("firstByte", lVar.stat.firstByteTime);
            measureValueSetCreate.setValue("domLoad", lVar.stat.onDomLoad);
            measureValueSetCreate.setValue("pageLoad", lVar.stat.onLoad);
            try {
                if (TextUtils.isEmpty(lVar.performanceInfo)) {
                    jSONObject = null;
                } else {
                    String strSubstring = lVar.performanceInfo;
                    if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                        strSubstring = lVar.performanceInfo.substring(1, strSubstring.length() - 1);
                    }
                    jSONObject = new JSONObject(strSubstring.replace("\\", CodeInputView.EMPTY_TEXT));
                }
            } catch (Exception unused) {
            }
            if (jSONObject != null) {
                JSONObject jSONObject2 = jSONObject;
                measureValueSetCreate.setValue("c", jSONObject.optInt("c", 0));
                measureValueSetCreate.setValue("dc", jSONObject2.optInt("dc", 0));
                measureValueSetCreate.setValue("dcl", jSONObject2.optInt("dcl", 0));
                measureValueSetCreate.setValue("dl", jSONObject2.optInt("dl", 0));
                measureValueSetCreate.setValue("dns", jSONObject2.optInt("dns", 0));
                measureValueSetCreate.setValue("lee", jSONObject2.optInt("lee", 0));
                measureValueSetCreate.setValue("les", jSONObject2.optInt("les", 0));
                measureValueSetCreate.setValue("req", jSONObject2.optInt("req", 0));
                measureValueSetCreate.setValue("rpe", jSONObject2.optInt("rpe", 0));
                measureValueSetCreate.setValue("rps", jSONObject2.optInt("rps", 0));
                measureValueSetCreate.setValue("scs", jSONObject2.optInt("scs", 0));
            }
            int i10 = lVar.wvAppMonitor;
            String str = "H5";
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "H5_2";
                } else if (i10 == 3) {
                    str = "H5_3";
                } else if (i10 == 4) {
                    str = "H5_4";
                } else if (i10 == 5) {
                    str = "H5_5";
                }
            }
            AppMonitor.Stat.commit("WindVane", str, dimensionValueSetCreate, measureValueSetCreate);
            if (!c1.n.e() || (cVar = lVar.stat) == null) {
                return;
            }
            long j10 = cVar.onLoad;
            int i11 = cVar.fromType;
            c1.n.g();
        } catch (Exception unused2) {
            c1.n.f();
        }
    }

    public static void commitRenderType(String str, String str2, String str3, String str4) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("r_type", str2);
            dimensionValueSetCreate.setValue("process_mode", str3);
            dimensionValueSetCreate.setValue("background", str4);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_MULTI_PROCESS, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
        }
    }

    public static void commitResourceSize(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "ResourceSize", str, "1", str2);
    }

    public static void commitSecurityWarning(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "SecurityWarning", str2, "101", str);
    }

    public static void commitStartTimeInfo(String str, long j10) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("url", c1.p.c(str));
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue(Log.FIELD_NAME_TIME, j10);
            c1.p.c(str);
            c1.n.f();
            AppMonitor.Stat.commit("WindVane", "WebViewStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitStatusCode(String str, String str2, String str3, String str4, String str5) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("isHTML", str4);
            dimensionValueSetCreate.setValue("statusCode", str3);
            dimensionValueSetCreate.setValue("referrer", str2);
            dimensionValueSetCreate.setValue("bizCode", str5);
            AppMonitor.Stat.commit("WindVane", "StatusCode", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitSuccess(String str, String str2) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("WindVane", str, str2);
    }

    public static void commitUCWebviewError(String str, String str2, String str3) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "WVUcwebview", str3, str, str2);
    }

    public static void commitWVInitTime(long j10, long j11) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("tbInitTime", j11);
            measureValueSetCreate.setValue("wvInitTime", j10);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_WV_INIT_TIME, DimensionValueSet.create(), measureValueSetCreate);
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitWVWrapType(String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("type", str);
            AppMonitor.Stat.commit("WindVane", MONITOR_POINT_WEBVIEW_WRAP_TYPE, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitWebPerfCheckInfo(String str, long j10, String str2, String str3, String str4) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("version", str2);
            dimensionValueSetCreate.setValue("bizcode", str3);
            dimensionValueSetCreate.setValue("result", str4);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("score", j10);
            AppMonitor.Stat.commit("WindVane", "WebPerformanceCheck", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            c1.n.f();
        }
    }

    public static void commitZCacheDiurnalOverview(String str) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("installedApps", str);
            AppMonitor.Stat.commit("ZCache", MONITOR_POINT_DIURNAL_OVERVIEW, dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void commitZCacheDownLoadTime(String str, long j10, long j11, long j12, String str2, boolean z10) {
        if (y.f.f16985a.f16989c == 0 || !f15356a) {
            return;
        }
        try {
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("zcacheDownLoadTime", j11);
            measureValueSetCreate.setValue("zcacheTaskTime", j12);
            measureValueSetCreate.setValue("waitTime", j10);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appName", str);
            dimensionValueSetCreate.setValue("msg", str2);
            dimensionValueSetCreate.setValue("isSuccess", z10 ? "true" : "false");
            AppMonitor.Stat.commit("ZCache", MONITOR_POINT_ZCACHE_DOWNLOAD_TIME, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            c1.n.f();
        }
    }

    public static void init() {
        try {
            f15356a = false;
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("isInitialUpdate");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure(a("updateCount", 0.1d, 900.0d));
            measureSetCreate.addMeasure(a("successCount", 0.1d, 900.0d));
            AppMonitor.register("WindVane", "PackageQueue", measureSetCreate, dimensionSetCreate);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension("pkgName");
            dimensionSetCreate2.addDimension("hasVerifyTime");
            MeasureSet measureSetCreate2 = MeasureSet.create();
            measureSetCreate2.addMeasure(a(Log.FIELD_NAME_TIME, 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(a("matchTime", 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(a("readTime", 0.0d, 60000.0d));
            measureSetCreate2.addMeasure(a("verifyTime", 0.0d, 60000.0d));
            AppMonitor.register("WindVane", "PackageAppVisit", measureSetCreate2, dimensionSetCreate2);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension("url");
            dimensionSetCreate3.addDimension("version");
            dimensionSetCreate3.addDimension("bizcode");
            dimensionSetCreate3.addDimension("result");
            MeasureSet measureSetCreate3 = MeasureSet.create();
            measureSetCreate3.addMeasure(a("score", 0.0d, 100.0d));
            AppMonitor.register("WindVane", "WebPerformanceCheck", measureSetCreate3, dimensionSetCreate3);
            DimensionSet dimensionSetCreate4 = DimensionSet.create();
            dimensionSetCreate4.addDimension("pkgName");
            MeasureSet measureSetCreate4 = MeasureSet.create();
            measureSetCreate4.addMeasure(a(Log.FIELD_NAME_TIME, 0.0d, 4.32E7d));
            AppMonitor.register("WindVane", "PackageVisitStart", measureSetCreate4, dimensionSetCreate4);
            DimensionSet dimensionSetCreate5 = DimensionSet.create();
            MeasureSet measureSetCreate5 = MeasureSet.create();
            measureSetCreate5.addMeasure(a("t_startTime", 0.0d, 4.32E7d));
            measureSetCreate5.addMeasure(a("t_endTime", 0.0d, 4.32E7d));
            AppMonitor.register("WindVane", "PackageUpdateStart", measureSetCreate5, dimensionSetCreate5);
            DimensionSet dimensionSetCreate6 = DimensionSet.create();
            dimensionSetCreate6.addDimension("cleanCause");
            MeasureSet measureSetCreate6 = MeasureSet.create();
            measureSetCreate6.addMeasure("beforeDelSpace");
            measureSetCreate6.addMeasure("expectedNum");
            measureSetCreate6.addMeasure("installedNum");
            measureSetCreate6.addMeasure("willDeleteCount");
            measureSetCreate6.addMeasure("customRadio");
            measureSetCreate6.addMeasure("noCacheCount");
            measureSetCreate6.addMeasure("normalCount");
            measureSetCreate6.addMeasure("noCacheRatio");
            AppMonitor.register("WindVane", "PackageCleanUp", measureSetCreate6, dimensionSetCreate6);
            DimensionSet dimensionSetCreate7 = DimensionSet.create();
            dimensionSetCreate7.addDimension("url");
            MeasureSet measureSetCreate7 = MeasureSet.create();
            measureSetCreate7.addMeasure(a(Log.FIELD_NAME_TIME, 0.0d, 1800000.0d));
            AppMonitor.register("WindVane", "WebViewStart", measureSetCreate7, dimensionSetCreate7);
            DimensionSet dimensionSetCreate8 = DimensionSet.create();
            dimensionSetCreate8.addDimension(WVPluginManager.KEY_NAME);
            dimensionSetCreate8.addDimension("from");
            dimensionSetCreate8.addDimension("isSuccess");
            MeasureSet measureSetCreate8 = MeasureSet.create();
            measureSetCreate8.addMeasure(a("updateTime", 0.0d, 600000.0d));
            measureSetCreate8.addMeasure(a("updateCount", 0.0d, 1000.0d));
            AppMonitor.register("WindVane", "Config", measureSetCreate8, dimensionSetCreate8);
            DimensionSet dimensionSetCreate9 = DimensionSet.create();
            dimensionSetCreate9.addDimension("url");
            dimensionSetCreate9.addDimension("isHTML");
            dimensionSetCreate9.addDimension("statusCode");
            dimensionSetCreate9.addDimension("referrer");
            dimensionSetCreate9.addDimension("bizCode");
            AppMonitor.register("WindVane", "StatusCode", MeasureSet.create(), dimensionSetCreate9);
            DimensionSet dimensionSetCreate10 = DimensionSet.create();
            dimensionSetCreate10.addDimension("appName");
            dimensionSetCreate10.addDimension("version");
            dimensionSetCreate10.addDimension("seq");
            dimensionSetCreate10.addDimension("online");
            dimensionSetCreate10.addDimension("networkSupport");
            MeasureSet measureSetCreate9 = MeasureSet.create();
            measureSetCreate9.addMeasure(a("updateTime", 0.0d, 600000.0d));
            measureSetCreate9.addMeasure(a("downloadTime", 0.0d, 600000.0d));
            measureSetCreate9.addMeasure(a("publishTime", 0.0d, 6.048E8d));
            measureSetCreate9.addMeasure(a("notificationTime", 0.0d, 6.048E8d));
            AppMonitor.register("WindVane", "PackageApp", measureSetCreate9, dimensionSetCreate10);
            DimensionSet dimensionSetCreate11 = DimensionSet.create();
            dimensionSetCreate11.addDimension(WVPluginManager.KEY_NAME);
            dimensionSetCreate11.addDimension("ret");
            dimensionSetCreate11.addDimension("msg");
            dimensionSetCreate11.addDimension("url");
            AppMonitor.register("WindVane", "JSBridgeReturn", MeasureSet.create(), dimensionSetCreate11);
            MeasureSet measureSetCreate10 = MeasureSet.create();
            measureSetCreate10.addMeasure("tbInitTime");
            measureSetCreate10.addMeasure("wvInitTime");
            AppMonitor.register("WindVane", MONITOR_POINT_WV_INIT_TIME, measureSetCreate10);
            DimensionSet dimensionSetCreate12 = DimensionSet.create();
            dimensionSetCreate12.addDimension("installedApps");
            AppMonitor.register("ZCache", MONITOR_POINT_DIURNAL_OVERVIEW, MeasureSet.create(), dimensionSetCreate12);
            MeasureSet measureSetCreate11 = MeasureSet.create();
            measureSetCreate11.addMeasure("zcacheDownLoadTime");
            measureSetCreate11.addMeasure("zcacheTaskTime");
            measureSetCreate11.addMeasure("waitTime");
            DimensionSet dimensionSetCreate13 = DimensionSet.create();
            dimensionSetCreate13.addDimension("appName");
            dimensionSetCreate13.addDimension("msg");
            dimensionSetCreate13.addDimension("isSuccess");
            AppMonitor.register("ZCache", MONITOR_POINT_ZCACHE_DOWNLOAD_TIME, measureSetCreate11, dimensionSetCreate13);
            DimensionSet dimensionSetCreate14 = DimensionSet.create();
            dimensionSetCreate14.addDimension("type");
            AppMonitor.register("WindVane", MONITOR_POINT_WEBVIEW_WRAP_TYPE, MeasureSet.create(), dimensionSetCreate14);
            DimensionSet dimensionSetCreate15 = DimensionSet.create();
            dimensionSetCreate15.addDimension("fromType");
            MeasureSet measureSetCreate12 = MeasureSet.create();
            measureSetCreate12.addMeasure("initTime");
            AppMonitor.register("WindVane", MONITOR_POINT_CORE_INIT_TIME, measureSetCreate12, dimensionSetCreate15);
            DimensionSet dimensionSetCreate16 = DimensionSet.create();
            dimensionSetCreate16.addDimension("fromType");
            dimensionSetCreate16.addDimension("coreType");
            AppMonitor.register("WindVane", MONITOR_POINT_CORE_TYPE_BY_PV, MeasureSet.create(), dimensionSetCreate16);
            DimensionSet dimensionSetCreate17 = DimensionSet.create();
            dimensionSetCreate17.addDimension("url");
            dimensionSetCreate17.addDimension("r_type");
            dimensionSetCreate17.addDimension("process_mode");
            dimensionSetCreate17.addDimension("background");
            AppMonitor.register("WindVane", MONITOR_POINT_MULTI_PROCESS, MeasureSet.create(), dimensionSetCreate17);
            DimensionSet dimensionSetCreate18 = DimensionSet.create();
            dimensionSetCreate18.addDimension("pageUrl");
            dimensionSetCreate18.addDimension("crashInfo");
            dimensionSetCreate18.addDimension("params");
            dimensionSetCreate18.addDimension("invokeMethod");
            AppMonitor.register("WindVane", MONITOR_POINT_PARAM_PARSE_ERROR, MeasureSet.create(), dimensionSetCreate18);
            DimensionSet dimensionSetCreate19 = DimensionSet.create();
            dimensionSetCreate19.addDimension("url");
            dimensionSetCreate19.addDimension("via");
            dimensionSetCreate19.addDimension("pkgName");
            dimensionSetCreate19.addDimension("pkgVersion");
            dimensionSetCreate19.addDimension("pkgSeq");
            dimensionSetCreate19.addDimension("fromType");
            dimensionSetCreate19.addDimension("protocolType");
            dimensionSetCreate19.addDimension("hasInit");
            dimensionSetCreate19.addDimension("isFinished");
            dimensionSetCreate19.addDimension("statusCode");
            dimensionSetCreate19.addDimension("verifyError");
            dimensionSetCreate19.addDimension("inMainProcess");
            MeasureSet measureSetCreate13 = MeasureSet.create();
            measureSetCreate13.addMeasure(a("verifyResTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("verifyTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("verifyCacheSize", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("allVerifyTime", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("initTime", 0.0d, 60000.0d));
            measureSetCreate13.addMeasure(a("tcp", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("ssl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("firstByte", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("domLoad", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("pageLoad", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("c", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("dc", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("dcl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("dl", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("dns", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("lee", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("les", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("req", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("rpe", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("rps", 0.0d, 600000.0d));
            measureSetCreate13.addMeasure(a("scs", 0.0d, 600000.0d));
            AppMonitor.register("WindVane", "H5", measureSetCreate13, dimensionSetCreate19);
            AppMonitor.register("WindVane", "H5_2", measureSetCreate13, dimensionSetCreate19);
            AppMonitor.register("WindVane", "H5_3", measureSetCreate13, dimensionSetCreate19);
            AppMonitor.register("WindVane", "H5_4", measureSetCreate13, dimensionSetCreate19);
            AppMonitor.register("WindVane", "H5_5", measureSetCreate13, dimensionSetCreate19);
            f15356a = true;
        } catch (Throwable unused) {
            c1.n.f();
        }
    }
}
