package com.taobao.analysis.scene;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Keep;
import anet.channel.util.ALog;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.util.Switcher;
import com.taobao.application.common.Apm;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.mass.Constants;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class SceneIdentifier {
    private static final String ACTION_HOMEPAGE_EXIT_BY_TWO_CLICK = "HOMEPAGE_EXIT_BY_TWO_CLICK";
    public static final int DEVICE_LEVEL_HIGH = 1;
    public static final int DEVICE_LEVEL_LOW = 3;
    public static final int DEVICE_LEVEL_MID = 2;
    public static final int DEVICE_LEVEL_UNKNOWN = 0;
    public static final String PAGE_WELCOME = "com.taobao.tao.welcome.Welcome";
    public static final String TAG = "analysis.SceneIdentifier";
    public static final int TYPE_COVER_LAUNCH = 2;
    public static final int TYPE_FULL_NEW_LAUNCH = 1;
    public static final int TYPE_HOT_LAUNCH = 3;
    public static final int TYPE_LUANCH_UNKNOWN = -1;
    public static final int TYPE_NORMAL_COLD_LAUNCH = 0;
    public static final int USER_TYPE_INNER = 1;
    public static final int USER_TYPE_NORMAL = 0;
    public static final int USER_TYPE_VIP = 2;
    private static volatile long appLaunchTime = 0;
    private static String bgType = null;
    private static volatile String currentPageName = "com.taobao.tao.welcome.Welcome";
    private static volatile int deviceLevel = 0;
    private static volatile long homeCreateTime = 0;
    private static long homeFragmentCreateTime = 0;
    private static volatile boolean isBackground = false;
    private static volatile Boolean isFromExternal = null;
    private static Field isLauncherStartField = null;
    private static boolean isLinkManagerValid = false;
    private static boolean isTbMainValid = false;
    private static Field jumpUrlField = null;
    private static volatile long landingCompletionTime = 0;
    private static volatile long landingCreateTime = 0;
    private static Field landingUrlField = null;
    private static volatile long lastLaunchTime = 0;
    private static long launchPicEndTime = 0;
    private static Class linkMangerClazz = null;
    private static volatile long pageCreateTime = 0;
    private static volatile long pageResumeTime = 0;
    private static final BroadcastReceiver receiver;
    private static volatile int startType = -1;
    private static Class tbMainClazz;
    private static Method tbMainMethod;
    private static List<String> landingWhiteList = new ArrayList();
    private static volatile boolean isLandingFinished = false;
    private static AtomicBoolean isApmInited = new AtomicBoolean(false);
    private static CopyOnWriteArraySet<LifecycleListener> listeners = new CopyOnWriteArraySet<>();
    private static AtomicBoolean contextInitialize = new AtomicBoolean(false);
    private static volatile int userType = 0;

    public interface LifecycleListener {
        void background();

        void foreground();
    }

    static {
        try {
            linkMangerClazz = Class.forName("com.taobao.linkmanager.AfcLifeCycleCenter");
            landingWhiteList.add("com.taobao.search.sf.MainSearchResultActivity");
            landingWhiteList.add("com.taobao.browser.BrowserActivity");
            landingWhiteList.add("com.taobao.android.detail.wrapper.activity.DetailActivity");
            landingWhiteList.add("com.taobao.order.detail.ui.OrderDetailActivity");
            landingWhiteList.add("com.taobao.message.accounts.activity.AccountActivity");
            landingWhiteList.add("com.taobao.android.shop.activity.ShopHomePageActivity");
            landingWhiteList.add("com.taobao.weex.WXActivity");
            landingWhiteList.add("com.taobao.android.trade.cart.CartActivity");
            isLinkManagerValid = true;
        } catch (Exception e12) {
            ALog.d("analysis.SceneIdentifier", "AfcLifeCycleCenter not support.", null, e12, new Object[0]);
            isLinkManagerValid = false;
        }
        try {
            Class<?> cls = Class.forName("com.taobao.tao.TBMainHost");
            tbMainClazz = cls;
            tbMainMethod = cls.getDeclaredMethod("fromActivity", Activity.class);
            isTbMainValid = true;
        } catch (Exception e13) {
            ALog.d("analysis.SceneIdentifier", "TBMainHost not support.", null, e13, new Object[0]);
            isTbMainValid = false;
        }
        checkApmInitStatus();
        receiver = new BroadcastReceiver() { // from class: com.taobao.analysis.scene.SceneIdentifier.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (SceneIdentifier.ACTION_HOMEPAGE_EXIT_BY_TWO_CLICK.equals(intent.getAction())) {
                    String unused = SceneIdentifier.bgType = Constants.BACK;
                }
            }
        };
    }

    private static boolean checkApmInitStatus() {
        if (ApmManager.getAppPreferences() == IAppPreferences.DEFAULT) {
            return false;
        }
        if (isApmInited.compareAndSet(false, true)) {
            ApmManager.addActivityLifecycle(new Apm.OnActivityLifecycleCallbacks() { // from class: com.taobao.analysis.scene.SceneIdentifier.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (activity != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long unused = SceneIdentifier.pageCreateTime = jCurrentTimeMillis;
                        String unused2 = SceneIdentifier.currentPageName = activity.getLocalClassName();
                        FullTraceAnalysis.getInstance().log(null, FullTraceAnalysis.Module.FULL_TRACE, FullTraceAnalysis.Stage.PAGE_IN, SceneIdentifier.currentPageName);
                        if (SceneIdentifier.isTbMain(activity)) {
                            long unused3 = SceneIdentifier.homeCreateTime = jCurrentTimeMillis;
                            if (Switcher.isAnalysisEnable()) {
                                long unused4 = SceneIdentifier.homeCreateTime;
                            }
                        }
                        if (SceneIdentifier.isLandingFinished || !SceneIdentifier.isLandingActivity(activity)) {
                            return;
                        }
                        long unused5 = SceneIdentifier.landingCreateTime = jCurrentTimeMillis;
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    if (activity != null) {
                        String localClassName = activity.getLocalClassName();
                        if (SceneIdentifier.currentPageName != null && SceneIdentifier.currentPageName.equals(localClassName)) {
                            String unused = SceneIdentifier.currentPageName = localClassName;
                            long unused2 = SceneIdentifier.pageResumeTime = System.currentTimeMillis();
                        } else {
                            String unused3 = SceneIdentifier.currentPageName = localClassName;
                            long unused4 = SceneIdentifier.pageResumeTime = System.currentTimeMillis();
                            FullTraceAnalysis.getInstance().log(null, FullTraceAnalysis.Module.FULL_TRACE, FullTraceAnalysis.Stage.PAGE_IN, SceneIdentifier.currentPageName);
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }
            }, true);
            ApmManager.addAppLaunchListener(new Apm.OnAppLaunchListener() { // from class: com.taobao.analysis.scene.SceneIdentifier.2
                @Override // com.taobao.application.common.IAppLaunchListener
                public void onLaunchChanged(int i12, int i13) {
                    int i14 = SceneIdentifier.startType;
                    if (i12 == 1 && i14 != 3) {
                        long unused = SceneIdentifier.appLaunchTime = System.currentTimeMillis();
                        int unused2 = SceneIdentifier.startType = 3;
                        Boolean unused3 = SceneIdentifier.isFromExternal = Boolean.valueOf(SceneIdentifier.updateUrlLaunch());
                    }
                    if (i13 == 0) {
                        boolean unused4 = SceneIdentifier.isLandingFinished = false;
                        if (Switcher.isAnalysisEnable()) {
                            System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (i13 == 1) {
                        if (Switcher.isAnalysisEnable()) {
                            System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (i13 == 2) {
                        if (Switcher.isAnalysisEnable()) {
                            System.currentTimeMillis();
                        }
                    } else if (i13 == 3) {
                        if (Switcher.isAnalysisEnable()) {
                            System.currentTimeMillis();
                        }
                    } else {
                        if (i13 != 4) {
                            return;
                        }
                        boolean unused5 = SceneIdentifier.isLandingFinished = true;
                        long unused6 = SceneIdentifier.landingCompletionTime = System.currentTimeMillis();
                        if (Switcher.isAnalysisEnable()) {
                            System.currentTimeMillis();
                        }
                    }
                }
            });
            ApmManager.addApmEventListener(new Apm.OnApmEventListener() { // from class: com.taobao.analysis.scene.SceneIdentifier.3
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i12) {
                    if (i12 == 1) {
                        boolean unused = SceneIdentifier.isBackground = true;
                        SceneIdentifier.notifyLifecycleListener(true);
                    } else if (i12 == 2) {
                        boolean unused2 = SceneIdentifier.isBackground = false;
                        String unused3 = SceneIdentifier.bgType = null;
                        SceneIdentifier.notifyLifecycleListener(false);
                    }
                }
            });
        }
        return true;
    }

    public static long getAppLaunchTime() {
        if (!checkApmInitStatus()) {
            return 0L;
        }
        long j12 = appLaunchTime;
        if (j12 != 0) {
            return j12;
        }
        long j13 = ApmManager.getAppPreferences().getLong("startProcessSystemTime", 0L);
        appLaunchTime = j13;
        return j13;
    }

    public static String getBgType() {
        if (isBackground) {
            return bgType;
        }
        return null;
    }

    public static String getBucketInfo() {
        return ABTestCenter.getTBSpeedBucket();
    }

    public static String getCurrentPageName() {
        return !checkApmInitStatus() ? PAGE_WELCOME : currentPageName;
    }

    public static int getDeviceLevel() {
        int i12 = 0;
        if (!checkApmInitStatus()) {
            return 0;
        }
        int i13 = deviceLevel;
        if (i13 != 0) {
            return i13;
        }
        switch (ApmManager.getAppPreferences().getInt(DeviceHelper.KEY_DEVICE_LEVEL, -1)) {
            case 0:
                i12 = 1;
                break;
            case 1:
                i12 = 2;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                i12 = 3;
                break;
        }
        deviceLevel = i12;
        return i12;
    }

    public static long getHomeCreateTime() {
        if (checkApmInitStatus()) {
            return homeCreateTime;
        }
        return 0L;
    }

    public static long getHomeFragmentCreateTime() {
        return homeFragmentCreateTime;
    }

    public static String getJumpUrl() {
        if (!isLinkManagerValid) {
            return null;
        }
        try {
            if (jumpUrlField == null) {
                jumpUrlField = linkMangerClazz.getField(WidgetConstant.JUMP_URL);
            }
            return (String) jumpUrlField.get(linkMangerClazz);
        } catch (Exception e12) {
            ALog.d("analysis.SceneIdentifier", "getJumpUrl failed.", null, e12, new Object[0]);
            return null;
        }
    }

    public static long getLandingCompletionTime() {
        if (checkApmInitStatus()) {
            return landingCompletionTime;
        }
        return 0L;
    }

    public static long getLandingCreateTime() {
        if (checkApmInitStatus()) {
            return landingCreateTime;
        }
        return 0L;
    }

    public static String getLandingUrl() {
        if (!isLinkManagerValid) {
            return null;
        }
        try {
            if (landingUrlField == null) {
                landingUrlField = linkMangerClazz.getField("landingUrl");
            }
            return (String) landingUrlField.get(linkMangerClazz);
        } catch (Exception e12) {
            ALog.d("analysis.SceneIdentifier", "getLandingUrl failed.", null, e12, new Object[0]);
            return null;
        }
    }

    public static long getLastLaunchTime() {
        if (!checkApmInitStatus()) {
            return 0L;
        }
        long j12 = lastLaunchTime;
        if (j12 != 0) {
            return j12;
        }
        long j13 = ApmManager.getAppPreferences().getLong("lastStartProcessTime", 0L);
        lastLaunchTime = j13;
        return j13;
    }

    public static long getLaunchFinishTime() {
        return landingCompletionTime;
    }

    public static long getPageCreateTime() {
        if (checkApmInitStatus()) {
            return pageCreateTime;
        }
        return 0L;
    }

    public static long getPageResumeTime() {
        if (checkApmInitStatus()) {
            return pageResumeTime;
        }
        return 0L;
    }

    public static int getStartType() {
        if (!checkApmInitStatus()) {
            return -1;
        }
        int i12 = startType;
        if (i12 != -1) {
            return i12;
        }
        IAppPreferences appPreferences = ApmManager.getAppPreferences();
        boolean z12 = appPreferences.getBoolean("isFullNewInstall", false);
        if (z12) {
            i12 = 1;
        } else {
            boolean z13 = appPreferences.getBoolean("isFirstLaunch", false);
            if (z12 || !z13) {
                String string = appPreferences.getString("launchType", LauncherProcessor.COLD);
                if (!z12 && !z13 && LauncherProcessor.COLD.equalsIgnoreCase(string)) {
                    i12 = 0;
                } else if (LauncherProcessor.HOT.equalsIgnoreCase(string)) {
                    i12 = 3;
                }
            } else {
                i12 = 2;
            }
        }
        startType = i12;
        return i12;
    }

    public static int getUserType() {
        return userType;
    }

    public static boolean isAppBackground() {
        if (checkApmInitStatus()) {
            return isBackground;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isLandingActivity(Activity activity) {
        String name = activity.getClass().getName();
        if (!"com.taobao.browser.BrowserActivity".equals(name)) {
            return landingWhiteList.contains(name) || isTbMain(activity);
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            String dataString = intent.getDataString();
            if (!TextUtils.isEmpty(dataString) && dataString.contains("s.click.taobao.com")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isLaunchFinished() {
        return isLandingFinished;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTbMain(Activity activity) {
        if (!isTbMainValid) {
            return false;
        }
        try {
            return tbMainMethod.invoke(tbMainClazz, activity) != null;
        } catch (Exception unused) {
        }
    }

    public static boolean isUrlLaunch() {
        isFromExternal = Boolean.valueOf(updateUrlLaunch());
        return isFromExternal.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyLifecycleListener(boolean z12) {
        for (LifecycleListener lifecycleListener : listeners) {
            if (z12) {
                try {
                    lifecycleListener.background();
                } catch (Exception e12) {
                    ALog.d("analysis.SceneIdentifier", "notifyListener exception.", null, e12, new Object[0]);
                }
            } else {
                lifecycleListener.foreground();
            }
        }
    }

    public static void registerLifecycleListener(LifecycleListener lifecycleListener) {
        if (lifecycleListener != null) {
            listeners.add(lifecycleListener);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if (com.taobao.android.ab.api.ABGlobal.isFeatureOpened(r4, "taobao", "tbspeed", "home_local_broadcast_optimize") != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setContext(android.content.Context r4) {
        /*
            if (r4 != 0) goto L3
            goto L3e
        L3:
            java.util.concurrent.atomic.AtomicBoolean r0 = com.taobao.analysis.scene.SceneIdentifier.contextInitialize
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L3e
            setUserType(r4)
            java.lang.String r0 = "HOMEPAGE_EXIT_BY_TWO_CLICK"
            android.content.IntentFilter r0 = androidx.appcompat.app.p.a(r0)
            android.content.pm.ApplicationInfo r1 = r4.getApplicationInfo()     // Catch: java.lang.Throwable -> L39
            int r1 = r1.flags     // Catch: java.lang.Throwable -> L39
            r1 = r1 & 2
            if (r1 == 0) goto L21
            goto L2f
        L21:
            java.lang.String r1 = "taobao"
            java.lang.String r2 = "tbspeed"
            java.lang.String r3 = "home_local_broadcast_optimize"
            boolean r1 = com.taobao.android.ab.api.ABGlobal.isFeatureOpened(r4, r1, r2, r3)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L39
        L2f:
            l2.a r4 = l2.a.b(r4)
            android.content.BroadcastReceiver r1 = com.taobao.analysis.scene.SceneIdentifier.receiver
            r4.c(r1, r0)
            return
        L39:
            android.content.BroadcastReceiver r1 = com.taobao.analysis.scene.SceneIdentifier.receiver
            r4.registerReceiver(r1, r0)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.analysis.scene.SceneIdentifier.setContext(android.content.Context):void");
    }

    public static void setLaunchPicEndTime(long j12) {
        Switcher.isAnalysisEnable();
        launchPicEndTime = j12;
    }

    private static void setUserType(Context context) {
        if (context == null) {
            return;
        }
        try {
            userType = context.getSharedPreferences("DiagnoseSP", 0).getInt("user_type", 0);
            ALog.e("analysis.SceneIdentifier", "[setUserType]", null, "userType", Integer.valueOf(userType));
        } catch (Exception e12) {
            userType = 0;
            ALog.d("analysis.SceneIdentifier", "[setUserType]failed.", null, e12, new Object[0]);
        }
    }

    public static void unregisterLifecycleListener(LifecycleListener lifecycleListener) {
        listeners.remove(lifecycleListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean updateUrlLaunch() {
        if (!isLinkManagerValid) {
            return false;
        }
        try {
            if (isLauncherStartField == null) {
                isLauncherStartField = linkMangerClazz.getField("isLauncherStart");
            }
            return !isLauncherStartField.getBoolean(linkMangerClazz);
        } catch (Exception unused) {
            ALog.e("analysis.SceneIdentifier", "isUrlLaunch failed.", null, new Object[0]);
            return false;
        }
    }
}
