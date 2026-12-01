package com.taobao.monitor.impl.data.lifecycle;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.home.ui.c;
import com.taobao.application.common.data.ActivityCountHelper;
import com.taobao.application.common.data.AppLaunchHelper;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.Constants;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.firstframe.WindowFocusChangedCollector;
import com.taobao.monitor.impl.data.fps.FrameRateCollectorManager;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.extension.PageProcessExtension;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.custom.PageBuilder;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.storage.ProcedureStorage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@UiThread
public class ActivityLifecycle implements Application.ActivityLifecycleCallbacks, Observer {
    private static final String RECOVERY_KEY = "apmActivityRecovery";
    static final String TAG = "ActivityLifeCycle";
    private static volatile boolean badActivity = false;
    private static final List<String> blackActivities;
    private final ActivityCountHelper activityCountHelper;
    private final BackgroundForegroundEventImpl backgroundForegroundEventImpl;
    private final Context context;
    private ActivityLifeCycleDispatcher lifeCycleDispatcher;
    private int aliveActivityCount = 0;
    private int fbCount = 0;
    private final Map<Activity, WindowCallbackCollector> windowEventCollectorMap = new HashMap();
    private final Map<Activity, IPage> activityCustomPageMap = new HashMap();
    private WeakReference<Activity> finishingActivity = new WeakReference<>(null);
    private final Application.ActivityLifecycleCallbacks uiCallbackGroup = ApmImpl.instance().getUiCallbackGroup();
    private final Application.ActivityLifecycleCallbacks asyncCallbackGroup = ApmImpl.instance().getAsyncCallbackGroup();

    static {
        ArrayList arrayList = new ArrayList();
        blackActivities = arrayList;
        arrayList.add("com.taobao.tao.welcome.Welcome");
        arrayList.add("com.taobao.browser.BrowserActivity");
        arrayList.add("com.taobao.tao.TBMainActivity");
    }

    public ActivityLifecycle(Application application) {
        this.lifeCycleDispatcher = null;
        BackgroundForegroundEventImpl backgroundForegroundEventImpl = new BackgroundForegroundEventImpl();
        this.backgroundForegroundEventImpl = backgroundForegroundEventImpl;
        ActivityCountHelper activityCountHelper = new ActivityCountHelper();
        this.activityCountHelper = activityCountHelper;
        activityCountHelper.setActivityCount(this.aliveActivityCount);
        this.context = application;
        IDispatcher dispatcher = APMContext.getDispatcher(APMContext.ACTIVITY_LIFECYCLE_DISPATCHER);
        if (dispatcher instanceof ActivityLifeCycleDispatcher) {
            this.lifeCycleDispatcher = (ActivityLifeCycleDispatcher) dispatcher;
        }
        backgroundForegroundEventImpl.init();
    }

    private void ensureInstallDecor(@NonNull Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.getDecorView();
        }
    }

    private Map<String, Object> genPageCreateParams(@NonNull Activity activity, IPage iPage) {
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        String reportPageName = (pageProcessExtension != null && pageProcessExtension.isValid() && (iPage instanceof Page)) ? pageProcessExtension.getReportPageName((Page) iPage) : "";
        HashMap map = new HashMap();
        try {
            Intent intent = activity.getIntent();
            if (intent != null) {
                map.put("lastJumpPageSchemaUrl", GlobalStats.curJumpPageSchemaUrl);
                map.put("schemaUrl", intent.getDataString());
                map.put("navStartTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra("NAV_TO_URL_START_TIME", -1L))));
                map.put("navStartActivityTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra("NAV_START_ACTIVITY_TIME", -1L))));
                map.put("navStartPageTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra("NAV_START_ACTIVITY_TIME", -1L))));
                Bundle bundleExtra = intent.getBundleExtra("afc_bundle");
                if (bundleExtra != null) {
                    map.put("blackPage", bundleExtra.getString("black_page"));
                    map.put("outLink", bundleExtra.getString("out_link"));
                }
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    map.put("isAfcColdContext", Boolean.valueOf(extras.getBoolean("cold_startup_h5", false)));
                }
            }
            map.put("fullPageName", PageUtils.getPageName(activity));
            map.put("jumpTime", Long.valueOf(GlobalStats.jumpTime));
            map.put("reportPageName", reportPageName);
            return map;
        } catch (Exception e) {
            DataLoggerUtils.log(TAG, e);
            return map;
        }
    }

    private void logActivityLifecycle(@NonNull Activity activity, @NonNull String str) {
        IPage iPage = this.activityCustomPageMap.get(activity);
        if (iPage == null) {
            DataLoggerUtils.logEvent("PageLifeCycle", "nonActivityPageSession", PageUtils.getPageName(activity), str);
        } else {
            DataLoggerUtils.logEvent("PageLifeCycle", iPage.getPageSession(), PageUtils.getPageName(activity), str);
        }
    }

    private void saveTopActivity(final String str) {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.ActivityLifecycle.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = Global.instance().context().getSharedPreferences(DynamicConstants.initPerformanceOpt ? "apm_record" : ProcedureStorage.DEFAULT_SAVE_DIR, 0).edit();
                editorEdit.putString(Constants.LAST_TOP_ACTIVITY, str);
                editorEdit.commit();
            }
        });
    }

    public boolean isActivityTokenExist(String str) {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.context.getSystemService("activity")).getRunningTasks(10);
            if (runningTasks == null || runningTasks.size() <= 0) {
                return false;
            }
            for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                if (c.a(runningTaskInfo).getPackageName().equals(this.context.getPackageName()) && c.a(runningTaskInfo).getClassName().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String str = GlobalStats.curJumpPageSchemaUrl;
        AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", str);
        GlobalStats.curJumpPageSchemaUrl = PageUtils.getSchemaUrl(activity);
        ActivityCountHelper activityCountHelper = this.activityCountHelper;
        int i = this.aliveActivityCount + 1;
        this.aliveActivityCount = i;
        activityCountHelper.setActivityCount(i);
        GlobalStats.createdPageCount++;
        String strValueOf = String.valueOf(TimeUtils.currentTimeMillis());
        String string = bundle == null ? null : bundle.getString(RECOVERY_KEY);
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        IPage iPageCreate = new PageBuilder().setSupportCustomPage(DynamicConstants.needActivityPage && ((pageProcessExtension == null || !pageProcessExtension.isValid()) ? true : pageProcessExtension.isValidActivityPage(activity, bundle))).setNeedProcessor(DynamicConstants.needPageLoad || SamplingConfig.inPage(PageUtils.getPageName(activity))).setContext(activity).setPageWindow(activity.getWindow()).setGroupRelatedId(strValueOf).setLastJumpUrl(str).create();
        this.activityCustomPageMap.put(activity, iPageCreate);
        ProcedureGlobal.PROCEDURE_MANAGER.putActivityPage(activity, iPageCreate);
        Map<String, Object> mapGenPageCreateParams = genPageCreateParams(activity, iPageCreate);
        mapGenPageCreateParams.put("groupRelatedId", strValueOf);
        iPageCreate.getPageLifecycleCallback().onPageCreate(PageUtils.getSimpleName(activity), PageUtils.getSchemaUrl(activity), mapGenPageCreateParams);
        iPageCreate.getPageDataSetter().addProperty("recoveryFromSavedInstance", string);
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityCreated(activity, mapGenPageCreateParams, TimeUtils.currentTimeMillis());
        }
        if ((activity instanceof FragmentActivity) && DynamicConstants.needFragmentLifecycle) {
            ((FragmentActivity) activity).getSupportFragmentManager().U(new FragmentLifecycle(activity, iPageCreate, strValueOf), true);
        }
        logActivityLifecycle(activity, "onActivityCreated");
        ApmImpl.instance().setTopActivity(activity);
        AppPreferencesImpl.instance().remove("currFragmentName");
        this.uiCallbackGroup.onActivityCreated(activity, bundle);
        this.asyncCallbackGroup.onActivityCreated(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        logActivityLifecycle(activity, "onActivityDestroyed");
        IPage iPage = this.activityCustomPageMap.get(activity);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageDestroy();
            this.activityCustomPageMap.remove(activity);
            ProcedureGlobal.PROCEDURE_MANAGER.removeProcedure(iPage);
        }
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityDestroyed(activity, TimeUtils.currentTimeMillis());
        }
        if (this.fbCount == 0) {
            saveTopActivity("");
            ApmImpl.instance().setTopActivity((Activity) null);
        }
        this.windowEventCollectorMap.remove(activity);
        this.uiCallbackGroup.onActivityDestroyed(activity);
        this.asyncCallbackGroup.onActivityDestroyed(activity);
        ActivityCountHelper activityCountHelper = this.activityCountHelper;
        int i = this.aliveActivityCount - 1;
        this.aliveActivityCount = i;
        activityCountHelper.setActivityCount(i);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        logActivityLifecycle(activity, "onActivityPaused");
        GlobalStats.topActivity = "";
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityPaused(activity, TimeUtils.currentTimeMillis());
        }
        IPage iPage = this.activityCustomPageMap.get(activity);
        FrameRateCollectorManager.getInstance().unlistenRootPage(iPage);
        if ((iPage instanceof Page) && (iPage.getPageLifecycleCallback() instanceof CustomPageLifecycle)) {
            ((CustomPageLifecycle) iPage.getPageLifecycleCallback()).onPagePause();
        }
        AppPreferencesImpl.instance().remove("currActivityName");
        AppPreferencesImpl.instance().remove("currActivitySimpleName");
        AppPreferencesImpl.instance().remove("schemaUrl");
        this.uiCallbackGroup.onActivityPaused(activity);
        this.asyncCallbackGroup.onActivityPaused(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        logActivityLifecycle(activity, "onActivityResumed");
        GlobalStats.topActivity = PageUtils.getPageName(activity);
        String name = activity.getClass().getName();
        if (blackActivities.contains(name) && badActivity && this.finishingActivity.get() == null) {
            badActivity = false;
            if (!isActivityTokenExist(name)) {
                this.finishingActivity = new WeakReference<>(activity);
                activity.finish();
                return;
            }
        }
        GlobalStats.curJumpPageSchemaUrl = PageUtils.getSchemaUrl(activity);
        IPage iPage = this.activityCustomPageMap.get(activity);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageAppear();
            if (iPage instanceof Page) {
                AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", ((Page) iPage).getLastJumpUrl());
            }
        }
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityResumed(activity, TimeUtils.currentTimeMillis());
        }
        if (this.windowEventCollectorMap.containsKey(activity)) {
            FrameRateCollectorManager.getInstance().listenRootPage(activity, this.windowEventCollectorMap.get(activity), iPage);
        }
        new WindowFocusChangedCollector().start(this.windowEventCollectorMap.get(activity), iPage);
        ApmImpl.instance().setTopActivity(activity);
        AppPreferencesImpl.instance().putString("currActivityName", PageUtils.getPageName(activity));
        AppPreferencesImpl.instance().putString("currActivitySimpleName", PageUtils.getSimpleName(activity));
        try {
            AppPreferencesImpl.instance().putString("currActivitySchemaUrl", activity.getIntent().getDataString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.uiCallbackGroup.onActivityResumed(activity);
        this.asyncCallbackGroup.onActivityResumed(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.uiCallbackGroup.onActivitySaveInstanceState(activity, bundle);
        this.asyncCallbackGroup.onActivitySaveInstanceState(activity, bundle);
        logActivityLifecycle(activity, "onActivitySaveInstanceState");
        IPage iPage = this.activityCustomPageMap.get(activity);
        if (iPage instanceof Page) {
            bundle.putString(RECOVERY_KEY, iPage.getPageSession());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        logActivityLifecycle(activity, "onActivityStarted");
        ensureInstallDecor(activity);
        int i = this.fbCount + 1;
        this.fbCount = i;
        if (i == 1) {
            IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.APPLICATION_BACKGROUND_CHANGED_DISPATCHER);
            if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
                ((ApplicationBackgroundChangedDispatcher) dispatcher).backgroundChanged(0, TimeUtils.currentTimeMillis());
            }
            DataLoggerUtils.logEvent("AppLifeCycle", "background2Foreground");
            this.backgroundForegroundEventImpl.background2Foreground();
        }
        GlobalStats.isBackground = false;
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityStarted(activity, TimeUtils.currentTimeMillis());
        }
        if (!this.windowEventCollectorMap.containsKey(activity)) {
            this.windowEventCollectorMap.put(activity, new WindowCallbackCollector(activity));
        }
        this.windowEventCollectorMap.get(activity).addWindowProxy();
        ApmImpl.instance().setTopActivity(activity);
        this.uiCallbackGroup.onActivityStarted(activity);
        this.asyncCallbackGroup.onActivityStarted(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        logActivityLifecycle(activity, "onActivityStopped");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onActivityStopped(activity, TimeUtils.currentTimeMillis());
        }
        if (this.windowEventCollectorMap.containsKey(activity)) {
            this.windowEventCollectorMap.get(activity).clearListener();
        }
        int i = this.fbCount - 1;
        this.fbCount = i;
        if (i == 0) {
            GlobalStats.isBackground = true;
            ProcedureGlobal.PROCEDURE_MANAGER.clearPageProcedure();
            IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.APPLICATION_BACKGROUND_CHANGED_DISPATCHER);
            if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
                ((ApplicationBackgroundChangedDispatcher) dispatcher).backgroundChanged(1, TimeUtils.currentTimeMillis());
            }
            DataLoggerUtils.logEvent("AppLifeCycle", "foreground2Background");
            GlobalStats.lastValidPage = "background";
            GlobalStats.lastValidTime = -1L;
            this.backgroundForegroundEventImpl.foreground2Background();
            saveTopActivity(PageUtils.getPageName(activity));
            new AppLaunchHelper().setLaunchType(LauncherProcessor.launcherType);
        }
        this.uiCallbackGroup.onActivityStopped(activity);
        this.asyncCallbackGroup.onActivityStopped(activity);
        IPage iPage = this.activityCustomPageMap.get(activity);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageDisappear();
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null && (obj instanceof IllegalArgumentException) && ((IllegalArgumentException) obj).getMessage().contains("ActivityRecord not found")) {
            badActivity = true;
        }
    }
}
