package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.i0;
import com.taobao.android.tcrash.UncaughtCrashManager;
import com.taobao.android.tcrash.UncaughtCrashType;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.core.Catcher;
import com.taobao.android.tcrash.tbrest.TBRestProxy;
import com.ut.mini.crashhandler.UTCrashHandlerWapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MotuCrashReporter {
    AtomicBoolean enabling;
    b mCrashReporter;
    static final MotuCrashReporter INSTANCE = new MotuCrashReporter();
    static List listenerList = new ArrayList();
    static List dataListenerList = new ArrayList();
    static List senderListenerList = new ArrayList();

    private MotuCrashReporter() {
        al.b bVar = new al.b();
        bVar.f629c = null;
        this.mCrashReporter = bVar;
        this.enabling = new AtomicBoolean(false);
    }

    public static MotuCrashReporter getInstance() {
        return INSTANCE;
    }

    public void addNativeHeaderInfo(String str, String str2) {
        UncaughtCrashManager uncaughtCrashManager = ((al.b) this.mCrashReporter).f627a;
        if (uncaughtCrashManager != null) {
            uncaughtCrashManager.getUncaughtCrashHeaderByType(UncaughtCrashType.NATIVE_ONLY).addHeaderInfo(str, str2);
        }
    }

    public void changeHost(String str) {
        ((al.b) this.mCrashReporter).getClass();
        Configuration.instance().add(Configuration.adashxServerHost, str);
        bl.b bVar = bl.b.f5961m;
        if (str != null) {
            bVar.f5968g = str;
        } else {
            bVar.getClass();
        }
    }

    public void closeNativeSignalTerm() {
        this.mCrashReporter.getClass();
    }

    @Deprecated
    public boolean enable(Context context, String str, String str2, String str3, String str4, ReporterConfigure reporterConfigure) {
        String str5;
        String str6;
        if (i0.d(str) || "12278902".equals(str) || "21646297".equals(str)) {
            str5 = "12278902@android";
            str6 = "21646297";
        } else {
            str5 = "";
            str6 = str;
        }
        return enable(context, str5, str6, str2, str3, str4, reporterConfigure);
    }

    public int getCrashReporterState() {
        return 0;
    }

    public List getMyDataListenerList() {
        return dataListenerList;
    }

    public List getMyListenerList() {
        ((al.b) this.mCrashReporter).getClass();
        return new ArrayList();
    }

    public List getMySenderListenerList() {
        return senderListenerList;
    }

    public String getStrExtraInfo() {
        return "";
    }

    public boolean isTaobaoApplication(Context context) {
        return !i0.d(((al.b) this.mCrashReporter).f629c) && ((al.b) this.mCrashReporter).f629c.startsWith("com.taobao.taobao");
    }

    public void registerLifeCallbacks(Context context) {
        this.mCrashReporter.getClass();
    }

    public void setAppVersion(String str) {
        b bVar = this.mCrashReporter;
        if (bVar != null) {
            ((al.b) bVar).getClass();
            TBRestProxy.refreshAppVersion(str);
        }
        bl.b bVar2 = bl.b.f5961m;
        if (str != null) {
            bVar2.f5965d = str;
        } else {
            bVar2.getClass();
        }
    }

    public void setCrashCaughtListener(UTCrashHandlerWapper uTCrashHandlerWapper) {
        this.mCrashReporter.getClass();
    }

    public void setCrashReporterState(int i12) {
    }

    public void setExtraInfo(String str) {
    }

    public void setTTid(String str) {
        if (i0.d(str)) {
            return;
        }
        TCrashEnv tCrashEnv = ((al.b) this.mCrashReporter).f628b;
        if (tCrashEnv != null) {
            tCrashEnv.add(Constants.CHANNEL, str);
        }
        bl.b bVar = bl.b.f5961m;
        if (str != null) {
            bVar.f5966e = str;
        } else {
            bVar.getClass();
        }
    }

    public void setUserNick(String str) {
        if (i0.d(str)) {
            return;
        }
        TCrashEnv tCrashEnv = ((al.b) this.mCrashReporter).f628b;
        if (tCrashEnv != null) {
            tCrashEnv.add(Constants.USERNICK, str);
        }
        bl.b bVar = bl.b.f5961m;
        if (str != null) {
            bVar.f5967f = str;
        } else {
            bVar.getClass();
        }
    }

    public void setCrashCaughtListener(IUTCrashCaughtListener iUTCrashCaughtListener) {
        UncaughtCrashManager uncaughtCrashManager = ((al.b) this.mCrashReporter).f627a;
        if (uncaughtCrashManager != null) {
            uncaughtCrashManager.addJvmUncaughtCrashListener(new al.a(iUTCrashCaughtListener));
        }
    }

    public boolean enable(Context context, String str, String str2, String str3, String str4, String str5, ReporterConfigure reporterConfigure) {
        if (this.enabling.compareAndSet(false, true)) {
            try {
                bl.b bVar = bl.b.f5961m;
                bVar.a(context, str, str2, str3, str4, str5);
                a aVar = a.C0142a.f14786a;
                if (reporterConfigure != null) {
                    aVar.a(new e.a(Configuration.enableUncaughtExceptionIgnore, Boolean.valueOf(reporterConfigure.enableUncaughtExceptionIgnore)));
                    aVar.a(new e.a(Configuration.enableExternalLinster, Boolean.valueOf(reporterConfigure.enableExternalLinster)));
                    aVar.a(new e.a(Configuration.enableFinalizeFake, Boolean.valueOf(reporterConfigure.enableFinalizeFake)));
                    aVar.a(new e.a(Configuration.enableUIProcessSafeGuard, Boolean.valueOf(reporterConfigure.enableUIProcessSafeGuard)));
                    aVar.a(new e.a(Configuration.enableSecuritySDK, Boolean.valueOf(reporterConfigure.enableSecuritySDK)));
                    aVar.a(new e.a(Configuration.enableANRCatch, Boolean.valueOf(reporterConfigure.enableCatchANRException)));
                    if (!"h-adashx.ut.taobao.com".equals(reporterConfigure.adashxServerHost)) {
                        aVar.a(new e.a(Configuration.adashxServerHost, reporterConfigure.adashxServerHost));
                        String str6 = reporterConfigure.adashxServerHost;
                        if (str6 != null) {
                            bVar.f5968g = str6;
                        }
                    }
                }
                ((al.b) this.mCrashReporter).a(context, str, str2, str3, str4, aVar);
                UncaughtCrashManager uncaughtCrashManager = ((al.b) this.mCrashReporter).f627a;
                if (uncaughtCrashManager instanceof Catcher) {
                    ((Catcher) uncaughtCrashManager).enable();
                }
                setUserNick(str5);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
