package com.taobao.monitor.impl.data.lifecycle;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.fps.FrameRateCollectorManager;
import com.taobao.monitor.impl.extension.PageProcessExtension;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.custom.PageBuilder;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FragmentFunctionDispatcher;
import com.taobao.monitor.impl.trace.FragmentLifecycleDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FragmentLifecycle extends FragmentManager.FragmentLifecycleCallbacks {
    private static final Map<WeakReference<Fragment>, Long> PRE_ATTACH_TIME_MAP = new ConcurrentHashMap();
    private static final String RECOVERY_KEY = "apmFragmentRecovery";
    private static final String TAG = "FragmentLifecycle";
    private final Activity activity;
    private final IPage activityPage;
    private final Map<Fragment, IPage> fragmentCustomPageMap = new HashMap();
    private FragmentFunctionDispatcher functionDispatcher;
    private final String groupRelatedId;
    private FragmentLifecycleDispatcher lifeCycleDispatcher;

    public FragmentLifecycle(Activity activity, IPage iPage, String str) {
        this.activity = activity;
        this.groupRelatedId = str;
        this.activityPage = iPage;
        IDispatcher dispatcher = APMContext.getDispatcher(APMContext.FRAGMENT_LIFECYCLE_DISPATCHER);
        if (dispatcher instanceof FragmentLifecycleDispatcher) {
            this.lifeCycleDispatcher = (FragmentLifecycleDispatcher) dispatcher;
        }
        IDispatcher dispatcher2 = APMContext.getDispatcher(APMContext.FRAGMENT_LIFECYCLE_FUNCTION_DISPATCHER);
        if (dispatcher2 instanceof FragmentFunctionDispatcher) {
            this.functionDispatcher = (FragmentFunctionDispatcher) dispatcher2;
        }
    }

    public static long findPreAttachedTime(Fragment fragment) {
        Fragment fragment2;
        for (Map.Entry<WeakReference<Fragment>, Long> entry : PRE_ATTACH_TIME_MAP.entrySet()) {
            if (entry.getKey() != null && (fragment2 = entry.getKey().get()) != null && fragment2 == fragment) {
                return entry.getValue().longValue();
            }
        }
        return -1L;
    }

    private Map<String, Object> getCreateParams(Activity activity, Fragment fragment, IPage iPage) {
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        String reportPageName = (pageProcessExtension != null && pageProcessExtension.isValid() && (iPage instanceof Page)) ? pageProcessExtension.getReportPageName((Page) iPage) : "";
        HashMap map = new HashMap();
        map.put("activityName", PageUtils.getSimpleName(activity));
        map.put("fullPageName", PageUtils.getPageName(fragment));
        map.put("reportPageName", reportPageName);
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            if (arguments.getBoolean("isFragmentModel", false)) {
                map.put("isFragmentModel", Boolean.TRUE);
                map.put("navStartTime", Long.valueOf(TimeUtils.currentTimeToUptime(arguments.getLong("NAV_TO_URL_START_TIME", -1L))));
                map.put("navStartPageTime", Long.valueOf(TimeUtils.currentTimeToUptime(arguments.getLong("NAV_START_FRAGMENT_TIME", -1L))));
            }
            map.put("constructPageTime", Long.valueOf(arguments.getLong("CONSTRUCT_PAGE_TIME")));
        }
        if (!map.containsKey("navStartTime")) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    map.put("navStartTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra("NAV_TO_URL_START_TIME", -1L))));
                    map.put("navStartPageTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra("NAV_START_ACTIVITY_TIME", -1L))));
                    return map;
                }
            } catch (Exception e) {
                DataLoggerUtils.log(TAG, e);
            }
        }
        return map;
    }

    private String getSchemaUrl(Activity activity, Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null || !arguments.getBoolean("isFragmentModel", false)) {
            return PageUtils.getSchemaUrl(activity);
        }
        Object obj = arguments.get("originActivityUrl");
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private boolean isSecondLevelFragment(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        return arguments != null && arguments.getBoolean("isFragmentModel", false);
    }

    private void logFragmentLifecycle(@NonNull Fragment fragment, @NonNull String str) {
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage == null) {
            DataLoggerUtils.logEvent("PageLifeCycle", "nonFragmentPageSession", PageUtils.getPageName(fragment), str);
        } else {
            DataLoggerUtils.logEvent("PageLifeCycle", iPage.getPageSession(), PageUtils.getPageName(fragment), str);
        }
    }

    public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        Fragment fragment2;
        super.onFragmentActivityCreated(fragmentManager, fragment, bundle);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentActivityCreated", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentActivityCreated");
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentActivityCreated(fragment2, jCurrentTimeMillis);
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment2);
        if (iPage instanceof Page) {
            ((Page) iPage).setPageCreatedTime(fragment2, jCurrentTimeMillis);
        }
    }

    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        Fragment fragment2;
        super.onFragmentAttached(fragmentManager, fragment, context);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentAttached", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentAttached");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentAttached(fragment2, TimeUtils.currentTimeMillis());
    }

    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        Fragment fragment2;
        super.onFragmentCreated(fragmentManager, fragment, bundle);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentCreated", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentCreated");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentCreated(fragment2, TimeUtils.currentTimeMillis());
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment2);
        if (iPage instanceof Page) {
            iPage.getPageDataSetter().addProperty("recoveryFromSavedInstance", bundle == null ? null : bundle.getString(RECOVERY_KEY));
        }
    }

    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentDestroyed(fragmentManager, fragment);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentDestroyed", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentDestroyed");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentDestroyed(fragment2, TimeUtils.currentTimeMillis());
    }

    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentDetached(fragmentManager, fragment);
        logFragmentLifecycle(fragment, "onFragmentDetached");
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageDestroy();
            ProcedureGlobal.PROCEDURE_MANAGER.removeProcedure(iPage);
            this.fragmentCustomPageMap.remove(fragment);
        }
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentDetached", TimeUtils.currentTimeMillis());
        }
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentDetached(fragment2, TimeUtils.currentTimeMillis());
        }
        Iterator<Map.Entry<WeakReference<Fragment>, Long>> it = PRE_ATTACH_TIME_MAP.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Fragment>, Long> next = it.next();
            if (next.getKey() == null || next.getKey().get() == null || next.getKey().get() == fragment2) {
                it.remove();
            }
        }
    }

    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentPaused(fragmentManager, fragment);
        GlobalStats.topFragment = "";
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentPaused", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentPaused");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentPaused(fragment2, TimeUtils.currentTimeMillis());
        }
        FrameRateCollectorManager.getInstance().unlistenSubPage(this.fragmentCustomPageMap.get(fragment2));
        IPage iPage = this.fragmentCustomPageMap.get(fragment2);
        if ((iPage instanceof Page) && (iPage.getPageLifecycleCallback() instanceof CustomPageLifecycle)) {
            ((CustomPageLifecycle) iPage.getPageLifecycleCallback()).onPagePause();
        }
        AppPreferencesImpl.instance().remove("currFragmentName");
    }

    public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        Fragment fragment2;
        super.onFragmentPreAttached(fragmentManager, fragment, context);
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        boolean z = true;
        boolean zIsValidFragmentPage = (pageProcessExtension == null || !pageProcessExtension.isValid()) ? true : pageProcessExtension.isValidFragmentPage(fragmentManager, fragment, context);
        String schemaUrl = getSchemaUrl(this.activity, fragment);
        PageBuilder supportCustomPage = new PageBuilder().setContext(fragment).setSupportCustomPage(zIsValidFragmentPage);
        if (!DynamicConstants.needFragment && !SamplingConfig.inPage(fragment.getClass().getName())) {
            z = false;
        }
        IPage iPageCreate = supportCustomPage.setNeedProcessor(z).setPageWindow(this.activity.getWindow()).setParentPage(this.activityPage).setGroupRelatedId(this.groupRelatedId).create();
        this.fragmentCustomPageMap.put(fragment, iPageCreate);
        ProcedureGlobal.PROCEDURE_MANAGER.putFragmentPage(fragment, iPageCreate);
        Bundle arguments = fragment.getArguments();
        if (arguments != null && arguments.containsKey("CLICK_TIME")) {
            iPageCreate.getPageBeginStandard().onPageClickTime(arguments.getLong("CLICK_TIME"));
        }
        iPageCreate.getPageLifecycleCallback().onPageCreate(PageUtils.getSimpleName(fragment), schemaUrl, getCreateParams(this.activity, fragment, iPageCreate));
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentPreAttached", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentPreAttached");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentPreAttached(fragment2, TimeUtils.currentTimeMillis());
        }
        PRE_ATTACH_TIME_MAP.put(new WeakReference<>(fragment2), Long.valueOf(TimeUtils.currentTimeMillis()));
        if (isSecondLevelFragment(fragment2)) {
            String str = GlobalStats.curJumpPageSchemaUrl;
            AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", str);
            GlobalStats.curJumpPageSchemaUrl = getSchemaUrl(this.activity, fragment2);
            if (iPageCreate instanceof Page) {
                ((Page) iPageCreate).setLastJumpUrl(str);
            }
        }
    }

    public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        Fragment fragment2;
        super.onFragmentPreCreated(fragmentManager, fragment, bundle);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentPreCreated", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentPreCreated");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentPreCreated(fragment2, TimeUtils.currentTimeMillis());
    }

    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentResumed(fragmentManager, fragment);
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        GlobalStats.topFragment = PageUtils.getPageName(fragment);
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        boolean z = iPage instanceof Page;
        if (z) {
            ((Page) iPage).setPageResumeTime(fragment, jCurrentTimeMillis);
        }
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageAppear();
        }
        if (isSecondLevelFragment(fragment)) {
            GlobalStats.curJumpPageSchemaUrl = getSchemaUrl(this.activity, fragment);
            if (z) {
                AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", ((Page) iPage).getLastJumpUrl());
            }
        }
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentResumed", jCurrentTimeMillis);
        }
        logFragmentLifecycle(fragment2, "onFragmentResumed");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentResumed(fragment2, jCurrentTimeMillis);
        }
        FrameRateCollectorManager.getInstance().listenSubPage(this.fragmentCustomPageMap.get(fragment2));
        AppPreferencesImpl.instance().putString("currFragmentName", PageUtils.getPageName(fragment2));
    }

    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        Fragment fragment2;
        super.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentSaveInstanceState", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentSaveInstanceState");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentSaveInstanceState(fragment2, TimeUtils.currentTimeMillis());
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment2);
        if (iPage instanceof Page) {
            bundle.putString(RECOVERY_KEY, iPage.getPageSession());
        }
    }

    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentStarted(fragmentManager, fragment);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentStarted", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentStarted");
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentStarted(fragment2, jCurrentTimeMillis);
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment2);
        if (iPage instanceof Page) {
            ((Page) iPage).setPageCreatedTime(fragment2, jCurrentTimeMillis);
        }
    }

    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentStopped(fragmentManager, fragment);
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage instanceof Page) {
            iPage.getPageLifecycleCallback().onPageDisappear();
        }
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentStopped", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentStopped");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentStopped(fragment2, TimeUtils.currentTimeMillis());
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        Fragment fragment2;
        super.onFragmentViewCreated(fragmentManager, fragment, view, bundle);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentViewCreated", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentViewCreated");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentViewCreated(fragment2, TimeUtils.currentTimeMillis());
        }
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        boolean z = pageProcessExtension != null && pageProcessExtension.isValid() && pageProcessExtension.withFragmentViewAsRootView(fragmentManager, fragment2, view, bundle);
        if (DynamicConstants.calculateFragmentOpt && z) {
            IPage iPage = this.fragmentCustomPageMap.get(fragment2);
            if (iPage instanceof Page) {
                ((Page) iPage).setFragmentContentView(fragment2, view);
            }
        }
    }

    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Fragment fragment2;
        super.onFragmentViewDestroyed(fragmentManager, fragment);
        if (DispatcherManager.isEmpty(this.functionDispatcher)) {
            fragment2 = fragment;
        } else {
            fragment2 = fragment;
            this.functionDispatcher.onFunction(fragment.getActivity(), fragment2, "onFragmentViewDestroyed", TimeUtils.currentTimeMillis());
        }
        logFragmentLifecycle(fragment2, "onFragmentViewDestroyed");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentViewDestroyed(fragment2, TimeUtils.currentTimeMillis());
    }
}
