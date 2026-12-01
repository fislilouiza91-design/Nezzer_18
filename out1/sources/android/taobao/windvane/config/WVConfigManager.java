package android.taobao.windvane.config;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import c1.n;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import q0.o;
import r0.e;
import y.f;
import y.g;
import y.h;
import y.i;
import y.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WVConfigManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f215d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f216e = 300000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f217f = 300000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile WVConfigManager f219h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap<String, h> f221b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f220a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap<String, y.b> f222c = new ConcurrentHashMap<>();

    public enum WVConfigUpdateFromType {
        WVConfigUpdateFromTypeCustom,
        WVConfigUpdateFromTypeActive,
        WVConfigUpdateFromTypeFinish,
        WVConfigUpdateFromTypePush,
        WVConfigUpdateFromTypeLaunch,
        WVConfigUpdateFromTypeAppActive,
        WVConfigUpdateFromTypeLocaleChange,
        WVConfigUpdateFromZCache3_0
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVConfigUpdateFromType f223a;

        public a(WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f223a = wVConfigUpdateFromType;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVConfigManager wVConfigManager = WVConfigManager.this;
            wVConfigManager.getClass();
            if (i.a()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                android.taobao.windvane.connect.b bVarC = android.taobao.windvane.connect.b.c();
                String strB = wVConfigManager.b(SplashScreen.track.spmD, SplashScreen.track.spmD, i.b(), SplashScreen.track.spmD);
                android.taobao.windvane.config.b bVar = new android.taobao.windvane.config.b(wVConfigManager, jCurrentTimeMillis, this.f223a);
                bVarC.getClass();
                android.taobao.windvane.connect.b.a(strB, bVar);
            }
        }
    }

    public class b implements WVConfigUpdateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ WVConfigUpdateFromType f229e;

        public b(h hVar, String str, String str2, long j10, WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f225a = hVar;
            this.f226b = str;
            this.f227c = str2;
            this.f228d = j10;
            this.f229e = wVConfigUpdateFromType;
        }

        public final void a(String str, String str2) {
            q0.c configMonitor = o.getConfigMonitor();
            if (configMonitor != null) {
                configMonitor.didOccurUpdateConfigError(this.f226b, 7, com.aliexpress.framework.base.a.a(str, ":", str2));
            }
        }

        public final void b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS config_update_status, int i10) {
            this.f225a.setUpdateStatus(false);
            WVConfigManager wVConfigManager = WVConfigManager.this;
            int i11 = wVConfigManager.f220a + 1;
            wVConfigManager.f220a = i11;
            if (i11 >= wVConfigManager.f221b.size()) {
                wVConfigManager.f220a = 0;
                z0.d.c().d(6002);
            }
            String str = this.f226b;
            if (str.equals("common") || str.equals("domain") || str.equals("monitor") || !Log.DEFAULT_PRIORITY.equals(y.a.f16948m)) {
                boolean zEquals = WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS.equals(config_update_status);
                q0.c configMonitor = o.getConfigMonitor();
                String str2 = this.f227c;
                if (zEquals) {
                    c1.b.h("wv_main_config", str, str2);
                    if (configMonitor != null) {
                        configMonitor.didOccurUpdateConfigSuccess(str);
                    }
                } else if (configMonitor != null && !config_update_status.equals(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR)) {
                    configMonitor.didOccurUpdateConfigError(str, config_update_status.ordinal(), str + ":" + str2 + ":" + config_update_status);
                }
                if (configMonitor != null) {
                    o.getConfigMonitor().didUpdateConfig(this.f226b, this.f229e.ordinal(), System.currentTimeMillis() - this.f228d, zEquals ? 1 : 0, i10);
                }
            }
            Objects.toString(config_update_status);
            n.f();
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f231a;

        static {
            int[] iArr = new int[EnvEnum.values().length];
            f231a = iArr;
            try {
                iArr[EnvEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f231a[EnvEnum.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f231a[EnvEnum.DAILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class d implements z0.b {
        @Override // z0.b
        public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
            android.taobao.windvane.webview.h hVar;
            if (i10 != 3002 && i10 != 1002) {
                return null;
            }
            if (WVConfigManager.f218g && (hVar = aVar.f17364a) != null && (hVar._getContext() instanceof Activity) && !aVar.f17364a._getContext().getClass().getSimpleName().equals("MainActivity3")) {
                WVConfigManager.f218g = false;
            }
            if (i10 == 3002) {
                WVConfigManager.f219h.e(WVConfigUpdateFromType.WVConfigUpdateFromTypeActive);
                return null;
            }
            WVConfigManager.f219h.e(WVConfigUpdateFromType.WVConfigUpdateFromTypeFinish);
            return null;
        }
    }

    static {
        Application application = y.a.f16949n;
        f218g = application != null ? "com.taobao.taobao".equals(application.getPackageName()) : false;
        f219h = null;
    }

    public WVConfigManager() {
        this.f221b = null;
        this.f221b = new ConcurrentHashMap<>();
        z0.d.c().a(new d());
    }

    public static WVConfigManager c() {
        if (f219h == null) {
            synchronized (WVConfigManager.class) {
                try {
                    if (f219h == null) {
                        f219h = new WVConfigManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f219h;
    }

    public final void a(String str, String str2, String str3, WVConfigUpdateFromType wVConfigUpdateFromType) {
        boolean zC;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (!Log.DEFAULT_PRIORITY.equals(y.a.f16948m) || wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0) {
            if (TextUtils.isEmpty(str3)) {
                try {
                    zC = i.c(str2, str);
                } catch (Exception unused) {
                    zC = false;
                }
            } else {
                zC = true;
            }
            if (Log.DEFAULT_PRIORITY.equals(y.a.f16948m)) {
                zC = true;
            }
            n.f();
            if (wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange) {
                zC = true;
            }
            ConcurrentHashMap<String, h> concurrentHashMap = this.f221b;
            if (zC) {
                h hVar = concurrentHashMap.get(str);
                if (hVar != null) {
                    if (hVar.getUpdateStatus() && System.currentTimeMillis() - f215d < f216e) {
                        return;
                    }
                    hVar.setUpdateStatus(true);
                    hVar.setSnapshotN(str2);
                    hVar.update(str3, new b(hVar, str, str2, System.currentTimeMillis(), wVConfigUpdateFromType));
                }
            } else {
                this.f220a++;
            }
            if (this.f220a >= concurrentHashMap.size()) {
                this.f220a = 0;
                z0.d.c().d(6002);
            }
        }
    }

    public final String b(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        char cCharAt;
        String str7 = p.a().f17028a;
        StringBuilder sb2 = new StringBuilder();
        int i10 = c.f231a[y.a.f16947l.ordinal()];
        if (i10 != 2) {
            str5 = i10 != 3 ? "https://wvcfg.alicdn.com" : "https://h5.waptest.taobao.com";
        } else {
            str5 = "http://h5.wapa.taobao.com";
        }
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, str5, "/bizcache/5/windvane/", str, "/");
        sb2.append(str2);
        sb2.append("-");
        sb2.append(str4);
        sb2.append("/");
        sb2.append(y.a.a().f16952b);
        sb2.append("-");
        synchronized (i.class) {
            if (i.f17017c == null) {
                try {
                    String strEncode = URLEncoder.encode(y.a.a().f16954d, "utf-8");
                    i.f17017c = strEncode;
                    strEncode.replace("-", "%2D");
                } catch (Exception unused) {
                }
            }
            str6 = i.f17017c;
        }
        sb2.append(str6);
        if (str7 != null) {
            sb2.append("-");
            sb2.append(str7);
        }
        sb2.append("/");
        if (str3 == null && ('a' > (cCharAt = (str3 = c1.b.e("abt", "a")).charAt(0)) || cCharAt > 'c')) {
            str3 = "a";
        }
        sb2.append(str3);
        sb2.append("/settings.json");
        n.h();
        return sb2.toString();
    }

    public final void d() {
        ConcurrentHashMap<String, h> concurrentHashMap = this.f221b;
        if (concurrentHashMap != null) {
            Enumeration<String> enumerationKeys = concurrentHashMap.keys();
            while (enumerationKeys.hasMoreElements()) {
                c1.b.h("wv_main_config", enumerationKeys.nextElement(), SplashScreen.track.spmD);
            }
        }
        f215d = 0L;
    }

    @TargetApi(11)
    public final void e(WVConfigUpdateFromType wVConfigUpdateFromType) {
        boolean z10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = 0;
        if ("2".equals(y.a.f16948m)) {
            z10 = wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeAppActive || wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange || jCurrentTimeMillis - f215d > f216e;
            if (z10) {
                n.f();
            }
        } else if (wVConfigUpdateFromType != WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0) {
            wVConfigUpdateFromType.name();
            n.f();
            return;
        } else {
            n.f();
            z10 = true;
        }
        if (z10 && i.a()) {
            f215d = jCurrentTimeMillis;
            if (f218g) {
                f216e = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
            } else {
                f216e = f217f;
            }
            n.f();
            AsyncTask.execute(new a(wVConfigUpdateFromType));
        }
        if (i.a()) {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(Calendar.getInstance().getTime());
            String strE = c1.b.e("package_uploadData", SplashScreen.track.spmD);
            n.a();
            if (str.equals(strE) || f.f16985a.f16990d.length == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            Map<String, u0.a> appsTable = e.getWvPackageAppConfig().getGlobalConfig().getAppsTable();
            while (true) {
                g gVar = f.f16985a;
                String[] strArr = gVar.f16990d;
                if (i10 >= strArr.length) {
                    break;
                }
                u0.a aVar = appsTable.get(strArr[i10]);
                if (aVar != null && aVar.isAppInstalled()) {
                    sb2.append(aVar.name);
                    sb2.append("-");
                    sb2.append(aVar.installedSeq);
                    if (i10 != gVar.f16990d.length - 1) {
                        sb2.append(",");
                    }
                }
                i10++;
            }
            if (o.getPackageMonitorInterface() != null) {
                o.getPackageMonitorInterface().commitZCacheDiurnalOverview(sb2.toString());
            }
            c1.b.h("wv_main_config", "package_uploadData", str);
        }
    }
}
