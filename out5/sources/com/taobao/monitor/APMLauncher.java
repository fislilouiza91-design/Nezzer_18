package com.taobao.monitor;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import cd0.d;
import com.taobao.application.common.ApmHelper;
import com.taobao.application.common.data.AppLaunchHelper;
import com.taobao.application.common.data.DeviceHelper;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.ActivityManagerHook;
import com.taobao.monitor.impl.common.Constants;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.battery.SensorManager;
import com.taobao.monitor.impl.data.image.PhenixLifeCycleImpl;
import com.taobao.monitor.impl.data.leave.PageLeaveCollector;
import com.taobao.monitor.impl.data.lifecycle.ActivityLifecycle;
import com.taobao.monitor.impl.data.network.NetworkLifecycleImpl;
import com.taobao.monitor.impl.data.thread.LooperMonitor;
import com.taobao.monitor.impl.data.visible.VisibleCollector;
import com.taobao.monitor.impl.processor.custom.PageFactory;
import com.taobao.monitor.impl.processor.global.GlobalPageProcessor;
import com.taobao.monitor.impl.processor.launcher.LauncherModelLifeCycle;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FPSDispatcher;
import com.taobao.monitor.impl.trace.FirstFrameDispatcher;
import com.taobao.monitor.impl.trace.FragmentFunctionDispatcher;
import com.taobao.monitor.impl.trace.FragmentLifecycleDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.impl.trace.LooperHeavyMsgDispatcher;
import com.taobao.monitor.impl.trace.NetworkStageDispatcher;
import com.taobao.monitor.impl.trace.PageLeaveDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.trace.ScrollHitchRateV2Dispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import com.taobao.monitor.impl.util.ProcessUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.network.UploadStorage;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.procedure.PageFactoryProxy;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.network.lifecycle.MtopLifecycleManager;
import com.taobao.network.lifecycle.NetworkLifecycleManager;
import com.taobao.phenix.lifecycle.PhenixLifeCycleManager;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Observer;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class APMLauncher {
    private static final String TAG = "APMLauncher";
    private static boolean init = false;
    static List<Observer> observers = new ArrayList();
    private static final AppLaunchHelper launchHelper = new AppLaunchHelper();

    private APMLauncher() {
    }

    private static void firstAsyncMessage(final Application application) {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.APMLauncher.3
            @Override // java.lang.Runnable
            public void run() {
                if (DynamicConstants.initPerformanceOpt) {
                    APMLauncher.initDeferrableDispatcher();
                    APMLauncher.initTopActivity(application);
                }
                APMLauncher.initOppoCPUResource();
                if (!DynamicConstants.needFixProcessInitDuration) {
                    APMLauncher.initProcessStartTime();
                }
                if (DynamicConstants.needMainThreadMonitor) {
                    LooperMonitor.start(Looper.getMainLooper());
                }
            }
        });
    }

    public static void init(Application application, Map<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        initParams(application, map);
        initHotCold();
        initDispatcher();
        firstAsyncMessage(application);
        if (DynamicConstants.needFixProcessInitDuration) {
            initProcessStartTime();
        }
        initLifecycle(application);
        initHookActivityManager(observers);
        ApmHelper.inject();
        initLooperObserver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initDeferrableDispatcher() {
    }

    private static void initDispatcher() {
        DispatcherManager.addDispatcher(APMContext.APPLICATION_LOW_MEMORY_DISPATCHER, new ApplicationLowMemoryDispatcher());
        ApplicationBackgroundChangedDispatcher applicationBackgroundChangedDispatcher = new ApplicationBackgroundChangedDispatcher();
        DispatcherManager.addDispatcher(APMContext.APPLICATION_BACKGROUND_CHANGED_DISPATCHER, applicationBackgroundChangedDispatcher);
        DispatcherManager.addDispatcher(APMContext.PAGE_FIRST_FRAME_DISPATCHER, new FirstFrameDispatcher());
        DispatcherManager.addDispatcher(APMContext.ACTIVITY_FPS_DISPATCHER, new FPSDispatcher());
        DispatcherManager.addDispatcher(APMContext.ACTIVITY_SCROLL_HITCH_RATE_V2_DISPATCHER, new ScrollHitchRateV2Dispatcher());
        DispatcherManager.addDispatcher(APMContext.WINDOW_EVENT_DISPATCHER, new WindowEventDispatcher());
        DispatcherManager.addDispatcher(APMContext.PAGE_RENDER_DISPATCHER, new RenderDispatcher());
        DispatcherManager.addDispatcher(APMContext.PAGE_LEAVE_DISPATCHER, new PageLeaveDispatcher());
        ActivityLifeCycleDispatcher activityLifeCycleDispatcher = new ActivityLifeCycleDispatcher();
        activityLifeCycleDispatcher.addListener(new LauncherModelLifeCycle());
        DispatcherManager.addDispatcher(APMContext.ACTIVITY_LIFECYCLE_DISPATCHER, activityLifeCycleDispatcher);
        DispatcherManager.addDispatcher(APMContext.FRAGMENT_LIFECYCLE_DISPATCHER, new FragmentLifecycleDispatcher());
        DispatcherManager.addDispatcher(APMContext.FRAGMENT_LIFECYCLE_FUNCTION_DISPATCHER, new FragmentFunctionDispatcher());
        CustomPageLifecycleDispatcher customPageLifecycleDispatcher = new CustomPageLifecycleDispatcher();
        customPageLifecycleDispatcher.addListener(new PageLeaveCollector());
        customPageLifecycleDispatcher.addListener(new VisibleCollector());
        DispatcherManager.addDispatcher(APMContext.CUSTOM_PAGE_LIFECYCLE_DISPATCHER, customPageLifecycleDispatcher);
        DispatcherManager.addDispatcher(APMContext.IMAGE_STAGE_DISPATCHER, new ImageStageDispatcher());
        PhenixLifeCycleManager.instance().addLifeCycle(new PhenixLifeCycleImpl());
        DispatcherManager.addDispatcher(APMContext.NETWORK_STAGE_DISPATCHER, new NetworkStageDispatcher());
        NetworkLifecycleManager.instance().setLifecycle(new NetworkLifecycleImpl());
        MtopLifecycleManager.instance().setLifecycle(new NetworkLifecycleImpl());
        DispatcherManager.addDispatcher(APMContext.LOOPER_HEAVY_MSG_DISPATCHER, new LooperHeavyMsgDispatcher());
        if (!DynamicConstants.initPerformanceOpt) {
            initDeferrableDispatcher();
        }
        BatteryDispatcher batteryDispatcher = new BatteryDispatcher();
        DispatcherManager.addDispatcher(APMContext.BATTERY_DISPATCHER, batteryDispatcher);
        SensorManager.setBatteryDispatcher(batteryDispatcher);
        if (DynamicConstants.needGlobalPage) {
            GlobalPageProcessor globalPageProcessor = new GlobalPageProcessor();
            applicationBackgroundChangedDispatcher.addListener(globalPageProcessor);
            customPageLifecycleDispatcher.addListener(globalPageProcessor);
            batteryDispatcher.addListener(globalPageProcessor);
        }
    }

    private static void initHookActivityManager(final List<Observer> list) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 28 || !(DynamicConstants.needDowngradeHookAMTo28 || "212200".equals(Global.instance().getTtid()) || i > 30)) {
            runInMain(new Runnable() { // from class: com.taobao.monitor.APMLauncher.2
                @Override // java.lang.Runnable
                public void run() {
                    ActivityManagerHook.start(list);
                }
            });
        }
    }

    private static void initHotCold() {
        Global.instance().handler().postDelayed(new Runnable() { // from class: com.taobao.monitor.APMLauncher.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.getMainLooper();
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.taobao.monitor.APMLauncher.1.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        if (GlobalStats.createdPageCount != 0) {
                            return false;
                        }
                        LauncherProcessor.launcherType = LauncherProcessor.WARM;
                        LauncherProcessor.isBackgroundLaunch = true;
                        APMLauncher.launchHelper.setLaunchType(LauncherProcessor.WARM);
                        return false;
                    }
                });
            }
        }, 3000L);
    }

    private static void initLifecycle(Application application) {
        ActivityLifecycle activityLifecycle = new ActivityLifecycle(application);
        application.registerActivityLifecycleCallbacks(activityLifecycle);
        observers.add(activityLifecycle);
    }

    private static void initLooperObserver() {
        if ((Build.VERSION.SDK_INT < 29 || !DynamicConstants.needLooperObserver) && !u.c("/data/local/tmp/.apm/.looperObserverInit")) {
            return;
        }
        try {
            Class.forName("com.taobao.monitor.impl.data.thread.LooperObserver").getDeclaredMethod("init", new Class[0]).invoke(null, null);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initOppoCPUResource() {
        GlobalStats.oppoCPUResource = System.getProperty("oppoCPUResource", "false");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:14:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:15:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:17:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:20:0x00cb  */
    private static void initParams(Application application, Map<String, Object> map) {
        String string;
        GlobalStats.launchStartTime = TimeUtils.currentTimeMillis();
        AppLaunchHelper appLaunchHelper = launchHelper;
        appLaunchHelper.setLaunchType(LauncherProcessor.COLD);
        appLaunchHelper.setStartAppOnCreateSystemClockTime(SystemClock.uptimeMillis());
        appLaunchHelper.setStartAppOnCreateSystemTime(System.currentTimeMillis());
        GlobalStats.appLauncherStartTime = TimeUtils.currentTimeToUptime(ParseUtil.parseLong(map.get("launchStartTime"), -1L));
        ThreadSwitcher.instance().setHandlerThread(ProcedureGlobal.instance().handlerThread());
        String namespace = parseNamespace(map);
        Global.instance().setContext(application).setNamespace(namespace);
        UploadStorage.getInstance().setNamespace(namespace);
        boolean z = false;
        SharedPreferences sharedPreferences = Global.instance().context().getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0);
        String string2 = sharedPreferences.getString("appVersion", "");
        String string3 = sharedPreferences.getString("lastAppVersion", "");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        boolean z2 = true;
        if (!TextUtils.isEmpty(string2)) {
            GlobalStats.isFirstInstall = false;
            GlobalStats.isFirstLaunch = !string2.equals(GlobalStats.appVersion);
            GlobalStats.installType = "UPDATE";
            if (GlobalStats.isFirstLaunch) {
                editorEdit.putString("appVersion", GlobalStats.appVersion);
                editorEdit.putString("lastAppVersion", string2);
                GlobalStats.lastAppVersion = string2;
            } else {
                GlobalStats.lastAppVersion = string3;
            }
            if (DynamicConstants.initPerformanceOpt) {
                z2 = z;
            } else {
                string = sharedPreferences.getString(Constants.LAST_TOP_ACTIVITY, "");
                GlobalStats.lastTopActivity = string;
                if (TextUtils.isEmpty(string)) {
                    z2 = z;
                } else {
                    editorEdit.putString(Constants.LAST_TOP_ACTIVITY, "");
                }
            }
            if (z2) {
                editorEdit.apply();
            }
            if (!TextUtils.isEmpty(string3)) {
                AppPreferencesImpl.instance().putString("lastAppVersion", string3);
            }
            GlobalStats.lastProcessStartTime = sharedPreferences.getLong("lastStartProcessTime", -1L);
            appLaunchHelper.setIsFirstLaunch(GlobalStats.isFirstLaunch);
            appLaunchHelper.setIsFullNewInstall(GlobalStats.isFirstInstall);
            appLaunchHelper.setLastProcessTime(GlobalStats.lastProcessStartTime);
            new DeviceHelper().setMobileModel(Build.MODEL);
            PageFactoryProxy.getInstance().setReal(new PageFactory());
        }
        GlobalStats.isFirstInstall = true;
        GlobalStats.isFirstLaunch = true;
        GlobalStats.installType = "NEW";
        editorEdit.putString("appVersion", GlobalStats.appVersion);
        z = true;
        if (DynamicConstants.initPerformanceOpt) {
            string = sharedPreferences.getString(Constants.LAST_TOP_ACTIVITY, "");
            GlobalStats.lastTopActivity = string;
            if (TextUtils.isEmpty(string)) {
                editorEdit.putString(Constants.LAST_TOP_ACTIVITY, "");
            } else {
                z2 = z;
            }
        } else {
            z2 = z;
        }
        if (z2) {
            editorEdit.apply();
        }
        if (!TextUtils.isEmpty(string3)) {
            AppPreferencesImpl.instance().putString("lastAppVersion", string3);
        }
        GlobalStats.lastProcessStartTime = sharedPreferences.getLong("lastStartProcessTime", -1L);
        appLaunchHelper.setIsFirstLaunch(GlobalStats.isFirstLaunch);
        appLaunchHelper.setIsFullNewInstall(GlobalStats.isFirstInstall);
        appLaunchHelper.setLastProcessTime(GlobalStats.lastProcessStartTime);
        new DeviceHelper().setMobileModel(Build.MODEL);
        PageFactoryProxy.getInstance().setReal(new PageFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initProcessStartTime() {
        if (Build.VERSION.SDK_INT >= 24) {
            GlobalStats.processStartTime = d.a();
            launchHelper.setStartProcessSystemTime(System.currentTimeMillis() - (SystemClock.uptimeMillis() - GlobalStats.processStartTime));
        } else {
            long processStartSystemTime = ProcessUtils.getProcessStartSystemTime();
            launchHelper.setStartProcessSystemTime(processStartSystemTime);
            if (processStartSystemTime != -1) {
                GlobalStats.processStartTime = TimeUtils.currentTimeMillis() - (System.currentTimeMillis() - processStartSystemTime);
            } else {
                GlobalStats.processStartTime = TimeUtils.currentTimeMillis() - Process.getElapsedCpuTime();
            }
        }
        launchHelper.setStartProcessSystemClockTime(GlobalStats.processStartTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initTopActivity(Application application) {
        SharedPreferences sharedPreferences = application.getSharedPreferences("apm_record", 0);
        String string = sharedPreferences.getString(Constants.LAST_TOP_ACTIVITY, "");
        GlobalStats.lastTopActivity = string;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        sharedPreferences.edit().putString(Constants.LAST_TOP_ACTIVITY, "").apply();
    }

    private static String parseNamespace(Map<String, Object> map) {
        if (map == null) {
            return "ALI_APM/device-id/monitor/procedure";
        }
        GlobalStats.appVersion = ParseUtil.getSafeString(map.get("appVersion"), "unknown");
        Object obj = map.get(Config.KEY_DEVICE_TOKEN);
        if (!(obj instanceof String)) {
            return "ALI_APM/device-id/monitor/procedure";
        }
        String strEncode = (String) obj;
        try {
            strEncode = URLEncoder.encode(strEncode, "UTF-8");
        } catch (Exception unused) {
        }
        return i.b("ALI_APM/", strEncode, "/monitor/procedure");
    }

    private static void runInMain(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (DynamicConstants.needDowngradeHookAMTo28) {
            handler.post(runnable);
        } else {
            handler.postAtFrontOfQueue(runnable);
        }
    }
}
