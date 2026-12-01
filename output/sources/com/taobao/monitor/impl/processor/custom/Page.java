package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.extension.PageProcessExtension;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Page implements IPage {
    private WeakReference<Activity> activityRef;
    private WeakReference<View> fragmentContentView;
    private WeakReference<Fragment> fragmentRef;
    private String groupRelatedId;
    private String lastJumpSchemaUrl;
    private IPage.PageLifecycleCallback lifecycle;
    private WeakReference<View> masterView;
    private long navStartTime;
    private boolean needPageLoadCalculate;
    private volatile long pageCreatedTime;
    private IPage.PageRenderStandard pageRenderStandard;
    private volatile long pageResumeTime;
    private WeakReference<View> pageRootView;
    private WeakReference<Window> pageWindow;
    private IPage parentPage;
    private BasePageProcessor processor;
    private long totalScrollDuration;
    private final String pageSession = String.valueOf(System.nanoTime());
    private String pageName = null;
    private String fullPageName = null;
    private String pageUrl = null;
    private volatile boolean isFinishing = false;
    private final AtomicLong pageOnCreateTime = new AtomicLong(-1);
    private final AtomicLong firstFrameTime = new AtomicLong(-1);
    private final AtomicInteger frameMetricsCount = new AtomicInteger(0);
    private final AtomicInteger frameMetricsDropCount = new AtomicInteger(0);
    private final AtomicInteger scrollFrameMetricsCount = new AtomicInteger(0);
    private final AtomicInteger blockFrameMetricsCount = new AtomicInteger(0);
    private final AtomicInteger frozenFrameMetricsCount = new AtomicInteger(0);
    private final Map<String, Integer> mainBlockFrameCauses = new ConcurrentHashMap();
    private final Map<String, Integer> importantBlockFrameCauses = new ConcurrentHashMap();
    private final LruCache<WeakReference<View>, IPage.IFspBackCalculator> fspBackCalculators = new LruCache<>(20);
    private long blockDuration = 0;

    private boolean isBackCalculateView(View view) {
        if (view == null) {
            return false;
        }
        return ((float) ((view.getBottom() - view.getTop()) * (view.getRight() - view.getLeft()))) / ((float) (ViewUtils.screenHeight * ViewUtils.screenWidth)) > 0.7f;
    }

    @Nullable
    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.activityRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public long getBlockDuration() {
        return this.blockDuration;
    }

    public int getBlockFrameMetricsCount() {
        return this.blockFrameMetricsCount.get();
    }

    public long getClickResponseDuration() {
        if (this.navStartTime <= 0 || this.firstFrameTime.get() <= 0) {
            return 0L;
        }
        return this.firstFrameTime.get() - this.navStartTime;
    }

    @Nullable
    public Context getContext() {
        View pageRootView = getPageRootView();
        if (pageRootView != null) {
            return pageRootView.getContext();
        }
        return null;
    }

    public long getCreate2ResumeTime() {
        if (!isFragmentPage() || this.pageCreatedTime == 0 || this.pageResumeTime == 0) {
            return 0L;
        }
        long j12 = this.pageResumeTime - this.pageCreatedTime;
        if (j12 < 300) {
            return 0L;
        }
        return j12;
    }

    public long getFirstFrameTime() {
        return this.firstFrameTime.get();
    }

    @Nullable
    public Fragment getFragment() {
        WeakReference<Fragment> weakReference = this.fragmentRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Nullable
    public View getFragmentContentView() {
        WeakReference<View> weakReference;
        if (!isFragmentPage() || (weakReference = this.fragmentContentView) == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getFrameMetricsCount() {
        return this.frameMetricsCount.get();
    }

    public int getFrameMetricsDropCount() {
        return this.frameMetricsDropCount.get();
    }

    public int getFrozenFrameMetricsCount() {
        return this.frozenFrameMetricsCount.get();
    }

    public IPage.IFspBackCalculator getFspBackCalculator() {
        View view;
        for (Map.Entry<WeakReference<View>, IPage.IFspBackCalculator> entry : this.fspBackCalculators.snapshot().entrySet()) {
            WeakReference<View> key = entry.getKey();
            if (key != null && (view = key.get()) != null && isBackCalculateView(view)) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Nullable
    public String getFullPageName() {
        return this.fullPageName;
    }

    public String getGroupRelatedId() {
        return this.groupRelatedId;
    }

    public Map<String, Integer> getImportantBlockFrameCauses() {
        return this.importantBlockFrameCauses;
    }

    public String getLastJumpUrl() {
        return this.lastJumpSchemaUrl;
    }

    public Map<String, Integer> getMainBlockFrameCauses() {
        return this.mainBlockFrameCauses;
    }

    public WeakReference<View> getMasterView() {
        return this.masterView;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageBeginStandard getPageBeginStandard() {
        return this.processor;
    }

    public long getPageCreatedTime() {
        return this.pageCreatedTime;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageDataSetter getPageDataSetter() {
        return this.processor;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageLifecycleCallback getPageLifecycleCallback() {
        return this.lifecycle;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @Nullable
    public String getPageName() {
        return this.pageName;
    }

    public long getPageOnCreateTime() {
        return this.pageOnCreateTime.get();
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageRenderStandard getPageRenderStandard() {
        return this.pageRenderStandard;
    }

    public long getPageResumeTime() {
        return this.pageResumeTime;
    }

    @Nullable
    public View getPageRootView() {
        Window window;
        WeakReference<View> weakReference;
        if (isFragmentPage() && DynamicConstants.calculateFragmentOpt && (weakReference = this.fragmentContentView) != null) {
            return weakReference.get();
        }
        WeakReference<View> weakReference2 = this.pageRootView;
        if (weakReference2 != null) {
            return weakReference2.get();
        }
        WeakReference<Window> weakReference3 = this.pageWindow;
        if (weakReference3 == null || (window = weakReference3.get()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public String getPageSession() {
        return this.pageSession;
    }

    @Nullable
    public String getPageUrl() {
        return this.pageUrl;
    }

    public IPage getParentPage() {
        return this.parentPage;
    }

    @Nullable
    public String getReportPageName() {
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        return (pageProcessExtension == null || !pageProcessExtension.isValid()) ? getPageName() : pageProcessExtension.getReportPageName(this);
    }

    public int getScrollFrameMetricsCount() {
        return this.scrollFrameMetricsCount.get();
    }

    public long getTotalScrollDuration() {
        return this.totalScrollDuration;
    }

    public Window getWindow() {
        Window window;
        FragmentActivity activity;
        Window window2;
        Window window3;
        Window window4;
        WeakReference<Window> weakReference = this.pageWindow;
        if (weakReference != null && (window4 = weakReference.get()) != null) {
            return window4;
        }
        Activity activity2 = getActivity();
        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
            setPageWindow(window3);
            return window3;
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (window2 = activity.getWindow()) != null) {
            setPageWindow(window2);
            return window2;
        }
        View pageRootView = getPageRootView();
        if (pageRootView == null) {
            return null;
        }
        Context context = pageRootView.getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return null;
        }
        setPageWindow(window);
        return window;
    }

    public void increaseScrollDuration(long j12) {
        this.totalScrollDuration += j12;
    }

    public void incrementBlockFrameMetricsCount() {
        this.blockFrameMetricsCount.incrementAndGet();
    }

    public void incrementFrameMetricsCount() {
        this.frameMetricsCount.incrementAndGet();
    }

    public void incrementFrameMetricsDropCount(int i12) {
        this.frameMetricsDropCount.addAndGet(i12);
    }

    public void incrementFrozenFrameMetricsCount() {
        this.frozenFrameMetricsCount.incrementAndGet();
    }

    public void incrementScrollFrameMetricsCount() {
        this.scrollFrameMetricsCount.incrementAndGet();
    }

    public boolean isActivityPage() {
        WeakReference<Activity> weakReference = this.activityRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public boolean isFinishing() {
        boolean zIsFinishing;
        Activity activity = getActivity();
        Fragment fragment = getFragment();
        boolean z12 = activity != null && activity.isFinishing();
        if (fragment == null) {
            zIsFinishing = false;
        } else if (fragment.isRemoving()) {
            zIsFinishing = true;
        } else {
            FragmentActivity activity2 = fragment.getActivity();
            if (activity2 != null) {
                zIsFinishing = activity2.isFinishing();
            } else {
                zIsFinishing = false;
            }
        }
        return z12 || zIsFinishing || this.isFinishing;
    }

    public boolean isFragmentPage() {
        WeakReference<Fragment> weakReference = this.fragmentRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public boolean isFragmentPagePending() {
        Fragment fragment;
        FragmentActivity activity;
        return isFragmentPage() && (fragment = getFragment()) != null && ((activity = fragment.getActivity()) == null || !(activity.isDestroyed() || activity.isFinishing())) && !fragment.isResumed() && this.pageResumeTime <= 0;
    }

    public boolean isNeedPageLoadCalculate() {
        return this.needPageLoadCalculate;
    }

    public void setActivity(Activity activity) {
        this.activityRef = new WeakReference<>(activity);
    }

    public void setBlockDuration(long j12) {
        this.blockDuration = j12;
    }

    public void setFinishing(boolean z12) {
        this.isFinishing = z12;
    }

    public void setFirstFrameTime(long j12) {
        this.firstFrameTime.set(j12);
    }

    public void setFragment(Fragment fragment) {
        this.fragmentRef = new WeakReference<>(fragment);
    }

    public void setFragmentContentView(Fragment fragment, View view) {
        if (isFragmentPage() && fragment != null && fragment == getFragment()) {
            this.fragmentContentView = new WeakReference<>(view);
        }
    }

    @Override // com.taobao.monitor.procedure.IPage
    public void setFspBackCalculator(@NonNull View view, @NonNull IPage.IFspBackCalculator iFspBackCalculator) {
        this.fspBackCalculators.put(new WeakReference<>(view), iFspBackCalculator);
    }

    public void setFullPageName(String str) {
        this.fullPageName = str;
    }

    public void setGroupRelatedId(String str) {
        this.groupRelatedId = str;
    }

    public void setImportantBlockFrameCauses(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.importantBlockFrameCauses.get(str);
        if (num == null) {
            num = 0;
        }
        this.importantBlockFrameCauses.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public void setLastJumpUrl(String str) {
        this.lastJumpSchemaUrl = str;
    }

    public void setLifecycle(@NonNull IPage.PageLifecycleCallback pageLifecycleCallback) {
        this.lifecycle = pageLifecycleCallback;
    }

    public void setMainBlockFrameCauses(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.mainBlockFrameCauses.get(str);
        if (num == null) {
            num = 0;
        }
        this.mainBlockFrameCauses.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public void setMasterView(WeakReference<View> weakReference) {
        this.masterView = weakReference;
    }

    public void setNavStartTime(long j12) {
        this.navStartTime = j12;
    }

    public void setNeedPageLoadCalculate(boolean z12) {
        this.needPageLoadCalculate = z12;
    }

    public void setOnCreateTime(long j12) {
        this.pageOnCreateTime.set(j12);
    }

    public void setPageCreatedTime(Fragment fragment, long j12) {
        if (isFragmentPage() && fragment != null && fragment == getFragment() && this.pageCreatedTime <= 0) {
            this.pageCreatedTime = j12;
        }
    }

    public void setPageName(String str) {
        this.pageName = str;
    }

    public void setPageRenderStandard(IPage.PageRenderStandard pageRenderStandard) {
        this.pageRenderStandard = pageRenderStandard;
    }

    public void setPageResumeTime(Fragment fragment, long j12) {
        if (isFragmentPage() && fragment != null && fragment == getFragment()) {
            this.pageResumeTime = j12;
        }
    }

    public void setPageRootView(View view) {
        if (view == null) {
            return;
        }
        this.pageRootView = new WeakReference<>(view);
    }

    public void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public void setPageWindow(Window window) {
        if (window == null) {
            return;
        }
        this.pageWindow = new WeakReference<>(window);
    }

    public void setParentPage(IPage iPage) {
        this.parentPage = iPage;
    }

    public void setProcessor(@NonNull BasePageProcessor basePageProcessor) {
        this.processor = basePageProcessor;
    }
}
