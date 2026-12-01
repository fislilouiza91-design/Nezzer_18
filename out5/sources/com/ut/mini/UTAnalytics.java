package com.ut.mini;

import android.app.Application;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.airbnb.lottie.o;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.analytics.b;
import com.alibaba.analytics.core.config.i;
import com.alibaba.analytics.f;
import com.alibaba.analytics.k;
import com.alibaba.analytics.n;
import com.alibaba.analytics.p;
import com.alibaba.analytics.q;
import com.ugc.aaf.base.net.error.InvokeNetError;
import com.ut.mini.anti_cheat.AntiCheatTracker;
import com.ut.mini.behavior.UTBehavior;
import com.ut.mini.behavior.UTScrollTracker;
import com.ut.mini.behavior.edgecomputing.adapter.WalleDataCollectorAdapter;
import com.ut.mini.behavior.edgecomputing.datacollector.UTDataCollector;
import com.ut.mini.core.sign.IUTRequestAuthentication;
import com.ut.mini.core.sign.UTBaseRequestAuthentication;
import com.ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.ut.mini.crashhandler.UTMiniCrashHandler;
import com.ut.mini.exposure.TrackerManager;
import com.ut.mini.extend.TLogExtend;
import com.ut.mini.extend.UTExtendSwitch;
import com.ut.mini.extend.WindvaneExtend;
import com.ut.mini.internal.RealtimeDebugSwitch;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import com.ut.mini.module.UTOperationStack;
import com.ut.mini.module.appstatus.UTAppBackgroundTimeoutDetector;
import com.ut.mini.module.appstatus.UTAppStatusRegHelper;
import com.ut.mini.module.plugin.UTPlugin;
import com.ut.mini.module.plugin.UTPluginMgr;
import com.ut.mini.module.process.AbsMultiProcessAdapter;
import com.ut.mini.module.process.MultiProcessManager;
import com.ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.ut.mini.mtop.UTMtopConfigExtend;
import com.ut.mini.scene.UTSceneMgr;
import com.ut.mini.scene.UTSceneTracker;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ph.a;
import ph.e;
import ph.l;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTAnalytics {
    private static final String TAG = "UTAnalytics";
    public static final /* synthetic */ int a = 0;
    private UTTracker mDefaultTracker;
    private UTSceneTracker mUTSceneTracker;
    private static UTAnalytics s_instance = new UTAnalytics();
    private static volatile boolean mInit = false;
    private static volatile boolean mInit4app = false;
    private static boolean mIsMainProcess = true;
    private Map<String, UTTracker> mTrackerMap = new HashMap();
    private HashMap<String, UTTracker> mAppkeyTrackMap = new HashMap<>();

    private UTAnalytics() {
    }

    private boolean checkInit() {
        if (!AnalyticsMgr.g) {
            e.m("Please call setAppApplicationInstance() before call other method", new Object[0]);
        }
        return AnalyticsMgr.g;
    }

    private Runnable createTransferLogTask(final Map<String, String> map) {
        return new Runnable() { // from class: com.ut.mini.UTAnalytics.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.b.transferLog(map);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static UTAnalytics getInstance() {
        return s_instance;
    }

    private void initialize(Application application, IUTApplication iUTApplication, boolean z) {
        setAppVersion(iUTApplication.getUTAppVersion());
        setChannel(iUTApplication.getUTChannel());
        if (iUTApplication.isAliyunOsSystem()) {
            getInstance().setToAliyunOsPlatform();
        }
        if (iUTApplication.isUTCrashHandlerDisable()) {
            UTMiniCrashHandler.getInstance().turnOff();
        } else {
            UTMiniCrashHandler.getInstance().turnOn(application.getApplicationContext());
            if (iUTApplication.getUTCrashCraughtListener() != null) {
                UTMiniCrashHandler.getInstance().setCrashCaughtListener(iUTApplication.getUTCrashCraughtListener());
            }
        }
        if (iUTApplication.isUTLogEnable()) {
            turnOnDebug();
        }
        if (!mInit || z) {
            setRequestAuthentication(iUTApplication.getUTRequestAuthInstance());
        }
        mIsMainProcess = a.e(application.getApplicationContext());
        if (mInit) {
            return;
        }
        if (mIsMainProcess) {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            if (multiProcessAdapter != null) {
                try {
                    multiProcessAdapter.registerActivityLifecycleCallbacks();
                } catch (Exception e) {
                    UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
                    e.printStackTrace();
                }
            } else {
                UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
            }
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppBackgroundTimeoutDetector.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTMI1010_2001Event.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(new RealtimeDebugSwitch());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppLaunch.getInstance());
            AntiCheatTracker.getInstance().init(application);
            TrackerManager.getInstance().init(application);
        }
        boolean zEqualsIgnoreCase = false;
        if (mIsMainProcess) {
            UTMtopConfigExtend.init();
            RepeatExposurePageMgr.getInstance().init();
            UTSceneMgr.init();
            UTBehavior.init();
            if (UTExtendSwitch.bUTDataCollector) {
                try {
                    UTDataCollector.init(application, WalleDataCollectorAdapter.getInstance());
                } catch (Throwable th) {
                    e.h("", th, new Object[0]);
                }
            }
            UTPageSequenceMgr.init();
        }
        Context applicationContext = application.getApplicationContext();
        if (applicationContext != null) {
            try {
                String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).applicationInfo.processName;
                String strA = a.a(applicationContext);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strA)) {
                    zEqualsIgnoreCase = strA.equalsIgnoreCase(str);
                }
            } catch (Throwable unused) {
            }
        }
        if (zEqualsIgnoreCase && AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new k(fh.a.a().g));
        }
    }

    private void setAppVersion(String str) {
        Application application = AnalyticsMgr.a;
        e.j("AnalyticsMgr", new Object[]{"aAppVersion", str});
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new o(str, 1));
            AnalyticsMgr.n = str;
        }
    }

    private void setChannel(final String str) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new p(str));
            AnalyticsMgr.k = str;
        }
        try {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.ut.mini.UTAnalytics.2
                @Override // java.lang.Runnable
                public void run() {
                    l.b(fh.a.a().a, "channel", str);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void setDelaySecond(int i) {
        Application application = AnalyticsMgr.a;
        if (i < 0 || i > 30) {
            return;
        }
        AnalyticsMgr.A = i;
    }

    public static void setDisableWindvane(boolean z) {
        UTExtendSwitch.bWindvaneExtend = !z;
    }

    private void setRequestAuthentication(IUTRequestAuthentication iUTRequestAuthentication) {
        String appkey;
        boolean zIsEncode;
        String authcode;
        qh.a.a().getClass();
        boolean z = false;
        e.j(TAG, new Object[]{"[setRequestAuthentication] start...", "6.5.11.9", Boolean.valueOf(AnalyticsMgr.g)});
        if (iUTRequestAuthentication == null) {
            throw new NullPointerException("签名不能为空!");
        }
        if (iUTRequestAuthentication instanceof UTSecurityThridRequestAuthentication) {
            UTSecurityThridRequestAuthentication uTSecurityThridRequestAuthentication = (UTSecurityThridRequestAuthentication) iUTRequestAuthentication;
            appkey = uTSecurityThridRequestAuthentication.getAppkey();
            authcode = uTSecurityThridRequestAuthentication.getAuthcode();
            zIsEncode = false;
            z = true;
        } else {
            if (!(iUTRequestAuthentication instanceof UTBaseRequestAuthentication)) {
                throw new IllegalArgumentException("此签名方式暂不支持!请使用 UTSecuritySDKRequestAuthentication 或 UTBaseRequestAuthentication 设置签名!");
            }
            UTBaseRequestAuthentication uTBaseRequestAuthentication = (UTBaseRequestAuthentication) iUTRequestAuthentication;
            appkey = uTBaseRequestAuthentication.getAppkey();
            String appSecret = uTBaseRequestAuthentication.getAppSecret();
            zIsEncode = uTBaseRequestAuthentication.isEncode();
            authcode = appSecret;
        }
        fh.a.a().c = appkey;
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new com.alibaba.analytics.o(appkey, authcode, z, zIsEncode));
            AnalyticsMgr.m = z;
            AnalyticsMgr.j = appkey;
            AnalyticsMgr.l = authcode;
            AnalyticsMgr.y = zIsEncode;
        }
    }

    private void turnOffCrashHandler() {
        UTMiniCrashHandler.getInstance().turnOff();
    }

    private void turnOnDebug() {
        Application application = AnalyticsMgr.a;
        e.j("AnalyticsMgr", new Object[]{"turnOnDebug"});
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new q());
            AnalyticsMgr.r = true;
            e.a = true;
        }
    }

    public void dispatchLocalHits() {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.ut.mini.UTAnalytics.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.dispatchLocalHits();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:7:0x0015, B:12:0x001c, B:14:0x0020, B:16:0x0027, B:18:0x002d, B:23:0x003a, B:28:0x0048, B:29:0x0050, B:26:0x0043, B:30:0x0052, B:11:0x0019), top: B:35:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0027 A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:7:0x0015, B:12:0x001c, B:14:0x0020, B:16:0x0027, B:18:0x002d, B:23:0x003a, B:28:0x0048, B:29:0x0050, B:26:0x0043, B:30:0x0052, B:11:0x0019), top: B:35:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x002d A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:7:0x0015, B:12:0x001c, B:14:0x0020, B:16:0x0027, B:18:0x002d, B:23:0x003a, B:28:0x0048, B:29:0x0050, B:26:0x0043, B:30:0x0052, B:11:0x0019), top: B:35:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048 A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:7:0x0015, B:12:0x001c, B:14:0x0020, B:16:0x0027, B:18:0x002d, B:23:0x003a, B:28:0x0048, B:29:0x0050, B:26:0x0043, B:30:0x0052, B:11:0x0019), top: B:35:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:7:0x0015, B:12:0x001c, B:14:0x0020, B:16:0x0027, B:18:0x002d, B:23:0x003a, B:28:0x0048, B:29:0x0050, B:26:0x0043, B:30:0x0052, B:11:0x0019), top: B:35:0x0001, inners: #1, #2 }] */
    public synchronized UTTracker getDefaultTracker() throws IllegalAccessException, InstantiationException {
        AbsMultiProcessAdapter multiProcessAdapter;
        UTTracker uTTrackerNewInstance;
        Class<? extends UTTracker> subProcessUTTrackerClass;
        if (m.e(fh.a.a().c)) {
            try {
                throw new RuntimeException("getDefaultTracker error,must call setRequestAuthentication method first");
            } catch (Exception e) {
                e.printStackTrace();
                if (this.mDefaultTracker == null) {
                    multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
                    uTTrackerNewInstance = null;
                    if (multiProcessAdapter != null) {
                        subProcessUTTrackerClass = null;
                    } else if (multiProcessAdapter.isUiSubProcess()) {
                        subProcessUTTrackerClass = multiProcessAdapter.getSubProcessUTTrackerClass();
                    } else {
                        subProcessUTTrackerClass = UTTracker.class;
                    }
                    if (subProcessUTTrackerClass == null) {
                        subProcessUTTrackerClass = UTTracker.class;
                    }
                    uTTrackerNewInstance = subProcessUTTrackerClass.newInstance();
                    if (uTTrackerNewInstance == null) {
                        this.mDefaultTracker = new UTTracker();
                    } else {
                        this.mDefaultTracker = uTTrackerNewInstance;
                    }
                }
                return this.mDefaultTracker;
            }
        }
        if (this.mDefaultTracker == null) {
            multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            uTTrackerNewInstance = null;
            if (multiProcessAdapter != null) {
                subProcessUTTrackerClass = null;
            } else if (multiProcessAdapter.isUiSubProcess()) {
                subProcessUTTrackerClass = multiProcessAdapter.getSubProcessUTTrackerClass();
            } else {
                subProcessUTTrackerClass = UTTracker.class;
            }
            if (subProcessUTTrackerClass == null) {
                subProcessUTTrackerClass = UTTracker.class;
            }
            try {
                uTTrackerNewInstance = subProcessUTTrackerClass.newInstance();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (uTTrackerNewInstance == null) {
                this.mDefaultTracker = new UTTracker();
            } else {
                this.mDefaultTracker = uTTrackerNewInstance;
            }
        }
        throw th;
        return this.mDefaultTracker;
    }

    public String getOperationHistory(int i, String str) {
        return UTOperationStack.getInstance().getOperationHistory(i, str);
    }

    public synchronized UTTracker getTracker(String str) {
        if (m.e(str)) {
            throw new IllegalArgumentException("TrackId is null");
        }
        if (this.mTrackerMap.containsKey(str)) {
            return this.mTrackerMap.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.setTrackId(str);
        this.mTrackerMap.put(str, uTTracker);
        return uTTracker;
    }

    public synchronized UTTracker getTrackerByAppkey(String str) {
        if (m.e(str)) {
            throw new IllegalArgumentException("appkey is null");
        }
        if (this.mAppkeyTrackMap.containsKey(str)) {
            return this.mAppkeyTrackMap.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.setAppKey(str);
        this.mAppkeyTrackMap.put(str, uTTracker);
        return uTTracker;
    }

    public synchronized UTSceneTracker getUTSceneTracker() {
        try {
            if (this.mUTSceneTracker == null) {
                AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
                if (multiProcessAdapter != null && multiProcessAdapter.isUiSubProcess()) {
                    this.mUTSceneTracker = multiProcessAdapter.getSubProcessUTSceneTracker();
                }
                if (this.mUTSceneTracker == null) {
                    this.mUTSceneTracker = new UTSceneTracker();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mUTSceneTracker;
    }

    public synchronized UTScrollTracker getUTScrollTracker() {
        return UTScrollTracker.getInstance();
    }

    public boolean isInit() {
        return mInit;
    }

    public void registerPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().registerPlugin(uTPlugin);
    }

    public void registerWindvane() {
        WindvaneExtend.registerWindvane(mInit);
    }

    @Deprecated
    public void saveCacheDataToLocal() {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.ut.mini.UTAnalytics.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.saveCacheDataToLocal();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public String selfCheck(String str) {
        if (!checkInit()) {
            return "local not init";
        }
        IAnalytics iAnalytics = AnalyticsMgr.b;
        if (iAnalytics == null) {
            return "not bind remote service，waitting 10 second";
        }
        try {
            return iAnalytics.selfCheck(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void sessionTimeout() {
        UTTrackerListenerMgr.getInstance().sessionTimeout();
        com.alibaba.analytics.core.config.q qVarC = com.alibaba.analytics.core.config.q.c();
        synchronized (qVarC) {
            qVarC.b.clear();
        }
        HashMap map = new HashMap();
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new com.alibaba.analytics.e(map));
        }
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new f());
        }
    }

    public synchronized void setAppApplicationInstance(final Application application, IUTApplication iUTApplication) {
        try {
            if (mInit4app) {
                return;
            }
            if (application == null || iUTApplication == null || application.getBaseContext() == null) {
                throw new IllegalArgumentException("application and callback must not be null");
            }
            fh.a.a().a = application.getBaseContext();
            UTAppLaunch.checkFirstLaunch(application);
            i.c().d();
            TLogExtend.registerTLog();
            AnalyticsMgr.d(application);
            initialize(application, iUTApplication, true);
            new Thread("InitSecurity") { // from class: com.ut.mini.UTAnalytics.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        e.f(UTAnalytics.TAG, new Object[]{"initSecurity"});
                        oh.m.a().c(application.getBaseContext());
                    } catch (Throwable th) {
                        e.h((String) null, th, new Object[0]);
                    }
                }
            }.start();
            registerWindvane();
            mInit = true;
            mInit4app = true;
            UTSystemLaunch.sendBootTime(application);
        } catch (Throwable th) {
            th.toString();
        }
    }

    public synchronized void setAppApplicationInstance4sdk(Application application, IUTApplication iUTApplication) {
        try {
            if (mInit) {
                return;
            }
            if (application == null || iUTApplication == null || application.getBaseContext() == null) {
                throw new IllegalArgumentException("application and callback must not be null");
            }
            fh.a.a().a = application.getBaseContext();
            UTAppLaunch.checkFirstLaunch(application);
            i.c().d();
            TLogExtend.registerTLog();
            AnalyticsMgr.d(application);
            initialize(application, iUTApplication, false);
            registerWindvane();
            mInit = true;
            UTSystemLaunch.sendBootTime(application);
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void setToAliyunOsPlatform() {
        fh.a.a().d = true;
    }

    public void transferLog(Map<String, String> map) {
        if (checkInit()) {
            AnalyticsMgr.d.a(createTransferLogTask(map));
        }
    }

    public void turnOffAutoPageTrack() {
        UTPageHitHelper.getInstance().turnOffAutoPageTrack();
    }

    public void turnOffRealTimeDebug() {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new n());
            AnalyticsMgr.s = false;
        }
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new com.alibaba.analytics.m(map));
            AnalyticsMgr.u = map;
            AnalyticsMgr.s = true;
        }
    }

    public void unregisterPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().unregisterPlugin(uTPlugin);
    }

    public void updateSessionProperties(Map<String, String> map) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new b(map));
            AnalyticsMgr.t = map;
        }
    }

    public void updateUserAccount(String str, String str2, String str3) {
        AnalyticsMgr.g(str, str2, str3, (String) null);
        if (m.e(str)) {
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", InvokeNetError.CODE_PARAM_IN_URL_NOT_FOUND, str, str2, null, null);
        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
        getInstance().getDefaultTracker().send(uTOriginalCustomHitBuilder.build());
    }

    public void userRegister(String str) {
        if (m.e(str)) {
            throw new IllegalArgumentException("Usernick can not be null or empty!");
        }
        getDefaultTracker().send(new UTOriginalCustomHitBuilder("UT", InvokeNetError.CODE_FULFILL_INVOKE_EXCEPTION, str, null, null, null).build());
    }

    public void registerPlugin(UTPlugin uTPlugin, boolean z, List<String> list, List<String> list2) {
        UTPluginMgr.getInstance().registerPlugin(uTPlugin, z, list, list2);
    }

    @Deprecated
    public void updateUserAccount(String str, String str2) {
        updateUserAccount(str, str2, null);
    }

    public void updateUserAccount(String str, String str2, String str3, String str4) {
        AnalyticsMgr.g(str, str2, str3, str4);
        if (m.e(str)) {
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", InvokeNetError.CODE_PARAM_IN_URL_NOT_FOUND, str, str2, null, null);
        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
        getInstance().getDefaultTracker().send(uTOriginalCustomHitBuilder.build());
    }
}
