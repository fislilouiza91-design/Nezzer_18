package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.GlobalSettings;
import com.uc.webview.export.extension.IStatsHandler;
import com.uc.webview.export.extension.SettingKeys;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends IStatsHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WVUCWebView.k f388a = new WVUCWebView.k();

        public final boolean stat(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1661436140")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1661436140", new Object[]{this, str})).booleanValue();
            }
            this.f388a.onReceiveValue(str);
            return true;
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577153961")) {
            iSurgeon.surgeon$dispatch("-577153961", new Object[0]);
            return;
        }
        y.g gVar = y.f.f16985a;
        GlobalSettings.set(SettingKeys.UCCookieType, gVar.C);
        String str = SettingKeys.CachePageNumber;
        y.d dVar = gVar.f16996j;
        GlobalSettings.set(str, dVar.f16968c);
        GlobalSettings.set(SettingKeys.JsEvalVerboseBacktrace, true);
        GlobalSettings.set(SettingKeys.EmbedViewReattachList, "map");
        GlobalSettings.set(SettingKeys.EmbedViewEmbedSurfaceEnableList, "0^^*,map,video,camera,ai-camera,canvas");
        GlobalSettings.set(SettingKeys.FocusAutoPopupInputWhitelist, dVar.f16966a);
        GlobalSettings.set(SettingKeys.DiscardableLimitBytes, dVar.f16969d);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeAfterTimeSwitch, dVar.f16970e);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeAfterSecond, dVar.f16971f);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeUntilByte, dVar.f16972g);
        GlobalSettings.set(SettingKeys.GrDiscardableLimitByte, dVar.f16973h);
        GlobalSettings.set(SettingKeys.GrResourceCacheLimitByte, dVar.f16974i);
        GlobalSettings.set(SettingKeys.GpuProcMode, gVar.f17008v);
        GlobalSettings.set(SettingKeys.RenderProcMode, gVar.f17007u);
        try {
            String str2 = y.k.b().f17020b;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            c1.n.f();
            GlobalSettings.set(SettingKeys.CookiesBlacklistForJs, str2);
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context) {
        String strSubstring;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560784446")) {
            iSurgeon.surgeon$dispatch("560784446", new Object[]{context});
            return;
        }
        boolean zF = f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1256076944")) {
            iSurgeon2.surgeon$dispatch("-1256076944", new Object[]{context});
        } else {
            U4Engine.createInitializer();
            a1.b.b().a(new k(context));
        }
        IStatsHandler.Instance.set(new a());
        y.a aVarA = y.a.a();
        y.g gVar = y.f.f16985a;
        GlobalSettings.set(SettingKeys.SdkEnableLogToLogCat, c1.e.a());
        String str = SettingKeys.IsInternationalVersion;
        aVarA.getClass();
        GlobalSettings.set(str, false);
        GlobalSettings.set(SettingKeys.UBISiVersion, aVarA.f16954d);
        GlobalSettings.set(SettingKeys.IsHardwareAC, true);
        GlobalSettings.set(SettingKeys.VideoUseStandardMode, true);
        GlobalSettings.set(SettingKeys.SdkInitFailedAndFallbackSystem, true);
        GlobalSettings.set(SettingKeys.SdkInitWebViewMaxWaitMillis, gVar.H);
        GlobalSettings.set(SettingKeys.SdkUseUCPlayer, gVar.f17001o);
        GlobalSettings.set(SettingKeys.SdkEnableReuseLastCore, gVar.f17002p);
        String str2 = SettingKeys.PrivateDataDirSuffix;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-738389102")) {
            strSubstring = (String) iSurgeon3.surgeon$dispatch("-738389102", new Object[0]);
        } else if (f()) {
            strSubstring = SplashScreen.track.spmD;
        } else {
            strSubstring = c1.a.a(y.a.f16949n).substring(y.a.f16949n.getPackageName().length() + 1);
            if (TextUtils.isEmpty(strSubstring)) {
                throw new RuntimeException(i.b("UCSetupService getMultiProcessPrivateDataDirectorySuffix failure! Subprocess name: ", c1.a.a(y.a.f16949n), " illegal."));
            }
        }
        GlobalSettings.set(str2, strSubstring);
        GlobalSettings.set(SettingKeys.SdkEnableCorruptionDetector, zF);
    }

    public static void c(String str, String str2, Context context, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033398107")) {
            iSurgeon.surgeon$dispatch("-1033398107", new Object[]{context, strArr, str, str2, null});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1.n.a();
        Context applicationContext = context.getApplicationContext();
        try {
            U4Engine.enableLog(true, true);
            y.g gVar = y.f.f16985a;
            GlobalSettings.set(SettingKeys.GpuProcMode, gVar.f17008v);
            GlobalSettings.set(SettingKeys.RenderProcMode, gVar.f17007u);
            GlobalSettings.set(SettingKeys.EnableInRendererGpu, gVar.J);
            U4Engine.Initializer authKey = U4Engine.createInitializer().setContext(applicationContext).setAuthKey(strArr);
            if (!TextUtils.isEmpty(str)) {
                authKey.setSpecifiedDir(new File(str));
            } else if (TextUtils.isEmpty(str2)) {
                TextUtils.isEmpty(null);
            } else {
                authKey.setCompressedFile(new File(str2));
            }
            authKey.setClient(new l(jCurrentTimeMillis)).start();
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
            o oVarB = o.b();
            String message = th2.getMessage();
            android.taobao.windvane.webview.d.a aVar = new android.taobao.windvane.webview.d.a();
            aVar.f585a = "other";
            aVar.f586b = -1;
            oVarB.c(new android.taobao.windvane.webview.d(7, message, aVar));
        }
        ALog.setUseTlog(false);
    }

    public static void d(Context context, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128217522")) {
            iSurgeon.surgeon$dispatch("-2128217522", new Object[]{context, strArr, str});
        } else {
            c(null, str, context, strArr);
        }
    }

    public static void e(Context context, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384539053")) {
            iSurgeon.surgeon$dispatch("1384539053", new Object[]{context, strArr, str});
        } else {
            c(str, null, context, strArr);
        }
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474118051")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1474118051", new Object[0])).booleanValue();
        }
        boolean zB = c1.a.b(y.a.f16949n);
        c1.n.f();
        return zB;
    }

    public static boolean g(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669855180")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1669855180", new Object[]{context})).booleanValue();
        }
        if (context == null) {
            c1.n.g();
            return false;
        }
        String strA = c1.a.a(context);
        String packageName = context.getPackageName();
        if (!TextUtils.equals(strA, packageName + ":sandboxed_privilege_process0")) {
            if (!TextUtils.equals(strA, packageName + ":sandboxed_process0")) {
                if (!TextUtils.equals(strA, packageName + ":gpu_process")) {
                    return false;
                }
            }
        }
        return true;
    }
}
