package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.taobao.android.launcher.statistics.a;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.data.deviceruntimeinfo.DeviceRuntimeInfo;
import com.taobao.monitor.impl.data.traffic.TrafficTracker;
import com.taobao.monitor.impl.data.utsession.UTSessionProxy;
import com.taobao.monitor.impl.extension.ExtensionUtils;
import com.taobao.monitor.impl.extension.PageProcessExtension;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.impl.icbu.ApmPageUtils;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.ProcedureUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import com.uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageProcessor extends BasePageProcessor {
    private static final String TAG = "PageProcessor";
    private static final List<String> VALID_PROPERTY_PAGE_PARAM;
    private static final List<String> VALID_STAGE_PAGE_PARAM;
    private static String lastJumpPage = null;
    private static String lastPage = "";
    private static final List<String> linksPage = new ArrayList(4);
    private long blockingGcCount;
    private long blockingGcTime;
    public boolean isFirstAppear;
    private boolean isFirstCustomVisible;
    private boolean isFirstDraw;
    private boolean isFirstFullUsable;
    private boolean isFirstFullVisible;
    private boolean isFirstLeave;
    private boolean isFirstSession;
    private boolean isFirstTouch;
    private long lastAppearTime;
    private long lastBlockingGcCount;
    private long lastBlockingGcTime;
    private int lastPageRenderError;
    private TaskStat lastProcessStat;
    private final LinuxTaskTracker linuxTaskTracker;
    private long loadStartTime;
    private final Map<String, Long> maxRuntimeRecord;
    private long processCpuJiffy;
    private int resumeCounts;
    private final JSONObject runtimeInfo;
    private long[] tempTraffic;
    private final long[] totalTraffic;
    private long totalVisibleDuration;

    static {
        ArrayList arrayList = new ArrayList();
        VALID_PROPERTY_PAGE_PARAM = arrayList;
        ArrayList arrayList2 = new ArrayList();
        VALID_STAGE_PAGE_PARAM = arrayList2;
        arrayList.add("isFragmentModel");
        arrayList.add("lastJumpPageSchemaUrl");
        arrayList.add("fullPageName");
        arrayList.add("activityName");
        arrayList2.add("constructPageTime");
        arrayList2.add("navStartTime");
        arrayList2.add("navStartActivityTime");
        arrayList2.add("navStartPageTime");
        arrayList2.add("jumpTime");
    }

    public PageProcessor(Page page) {
        super(page);
        this.totalVisibleDuration = 0L;
        this.runtimeInfo = new JSONObject();
        this.resumeCounts = 0;
        this.totalTraffic = new long[2];
        this.blockingGcCount = 0L;
        this.blockingGcTime = 0L;
        this.lastBlockingGcCount = 0L;
        this.lastBlockingGcTime = 0L;
        this.linuxTaskTracker = new LinuxTaskTracker(Global.instance().context().getPackageName());
        this.lastProcessStat = null;
        this.processCpuJiffy = 0L;
        this.isFirstSession = true;
        this.maxRuntimeRecord = new HashMap();
        this.isFirstAppear = true;
        this.isFirstLeave = true;
        this.isFirstDraw = true;
        this.isFirstFullVisible = true;
        this.isFirstFullUsable = true;
        this.lastPageRenderError = 1;
        this.isFirstCustomVisible = true;
        this.isFirstTouch = true;
    }

    private void addPageCreateData(String str, String str2, long j, long j2) {
        this.procedure.addProperty("isFirstLoad", Boolean.valueOf(GlobalStats.activityStatusManager.isFirst(this.page.getFullPageName())));
        this.procedure.addProperty("pageName", str);
        this.procedure.addProperty("isFirstInstall", Boolean.valueOf(GlobalStats.isFirstInstall));
        this.procedure.addProperty("isFirstLaunch", Boolean.valueOf(GlobalStats.isFirstLaunch));
        this.procedure.addProperty("lastValidTime", Long.valueOf(GlobalStats.lastValidTime));
        this.procedure.addProperty("lastValidLinksPage", linksPage.toString());
        this.procedure.addProperty("lastValidPage", GlobalStats.lastValidPage);
        this.procedure.addProperty("loadType", "push");
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "fromPageName", lastPage);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "lastJumpPage", lastJumpPage);
        ProcedureUtils.addPropertyIfNotNullStr(this.procedure, "schemaUrl", str2);
        this.procedure.stage("processStartTime", GlobalStats.processStartTime);
        this.procedure.stage("pageStartTime", j2);
        this.procedure.stage("loadStartTime", j);
        HashMap map = new HashMap(1);
        if (!DynamicConstants.needAsync2SyncTime) {
            j2 = TimeUtils.currentTimeMillis();
        }
        map.put("timestamp", Long.valueOf(j2));
        this.procedure.event("onPageCreate", map);
    }

    private void autoAddPageParams(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && VALID_PROPERTY_PAGE_PARAM.contains(entry.getKey()) && entry.getValue() != null) {
                    this.procedure.addProperty(entry.getKey(), entry.getValue());
                }
                if (!TextUtils.isEmpty(entry.getKey()) && VALID_STAGE_PAGE_PARAM.contains(entry.getKey()) && entry.getValue() != null) {
                    this.procedure.stage(entry.getKey(), ParseUtil.parseLong(entry.getValue(), -1L));
                }
            }
            this.page.setNavStartTime(ParseUtil.parseLong(map.get("navStartTime"), -1L));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private JSONObject parseMap2JsonObject(Map map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Object obj : map.keySet()) {
                jSONObject.put(String.valueOf(obj), map.get(obj));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private void processPageInteractiveOpt(long j) {
        String str;
        long create2ResumeTime = this.page.getCreate2ResumeTime();
        long j2 = (j - this.loadStartTime) - create2ResumeTime;
        long blockDuration = this.page.getBlockDuration();
        if (blockDuration <= 50 || ApmPageUtils.isAppStartFinished()) {
            str = "blockDuration";
        } else {
            long j3 = j2 - blockDuration;
            if (j3 > 0) {
                j2 = j3;
            }
            str = "startBlockDuration";
        }
        this.procedure.addProperty(str, Long.valueOf(blockDuration));
        this.procedure.addProperty("interactiveDuration", Long.valueOf(j - this.loadStartTime));
        this.procedure.addProperty("loadDuration", Long.valueOf(j2));
        this.procedure.stage("interactiveTime", j);
        this.procedure.addProperty("errorCode", 0);
        this.procedure.addStatistic("totalRx", Long.valueOf(this.totalTraffic[0]));
        this.procedure.addStatistic("totalTx", Long.valueOf(this.totalTraffic[1]));
        if (create2ResumeTime > 0) {
            this.procedure.addProperty("invisibleDuration", Long.valueOf(create2ResumeTime));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    private void setNavReferrerUrl(Activity activity) {
        String message;
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("referrer");
            if (TextUtils.isEmpty(stringExtra)) {
                message = "null";
            } else {
                try {
                    Uri uri = Uri.parse(stringExtra);
                    message = uri.getHost() + uri.getPath();
                } catch (Exception e) {
                    message = e.getMessage();
                }
            }
        } else {
            message = "null";
        }
        this.procedure.addProperty(MtopJSBridge.MtopJSParam.REFERER, message);
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void batteryChanged(float f, int i, int i2) {
        DeviceRuntimeInfo.lastPlugged = i;
        if (i > 0) {
            this.procedure.addProperty("plugged", Integer.valueOf(i));
        }
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        DataLoggerUtils.log(TAG, "onChanged", Integer.valueOf(i), Long.valueOf(j));
        if (i == 1) {
            HashMap map = new HashMap(1);
            map.put("timestamp", Long.valueOf(j));
            this.procedure.event("foreground2Background", map);
        } else {
            HashMap map2 = new HashMap(1);
            map2.put("timestamp", Long.valueOf(j));
            this.procedure.event("background2Foreground", map2);
        }
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
        if (!(this.page.isFragmentPage() && DynamicConstants.calculateFragmentOpt && this.page.isFragmentPagePending()) && ViewUtils.inOneActivity(activity, this.page.getPageRootView())) {
            int action = keyEvent.getAction();
            int keyCode = keyEvent.getKeyCode();
            if (action == 0) {
                if (keyCode == 4 || keyCode == 3) {
                    HashMap map = new HashMap(2);
                    map.put("timestamp", Long.valueOf(j));
                    map.put("key", Integer.valueOf(keyEvent.getKeyCode()));
                    this.procedure.event("keyEvent", map);
                }
            }
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void onLeave(String str, long j) {
        if (this.isFirstLeave) {
            this.isFirstLeave = false;
            this.procedure.addProperty("leaveType", str);
            IProcedure iProcedure = this.procedure;
            if (!DynamicConstants.needAsync2SyncTime) {
                j = TimeUtils.currentTimeMillis();
            }
            iProcedure.stage("leaveTime", j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher.LowMemoryListener
    public void onLowMemory() {
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(TimeUtils.currentTimeMillis()));
        this.procedure.event("onLowMemory", map);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
    public void onPageClickTime(long j) {
        DataLoggerUtils.log(TAG, "onPageClickTime", Long.valueOf(j));
        this.procedure.stage("clickTime", j);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
    public void onPageNavStartTime(long j) {
        DataLoggerUtils.log(TAG, "onPageNavStartTime", Long.valueOf(j));
        this.procedure.stage("navStartTime", j);
        this.page.setNavStartTime(j);
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
        if (!(this.page.isFragmentPage() && DynamicConstants.calculateFragmentOpt && this.page.isFragmentPagePending()) && ViewUtils.inOneActivity(activity, this.page.getPageRootView())) {
            if (this.isFirstTouch) {
                this.procedure.stage("firstInteractiveTime", j);
                this.procedure.addProperty("firstInteractiveDuration", Long.valueOf(j - this.loadStartTime));
                this.isFirstTouch = false;
            }
            List<String> list = linksPage;
            list.clear();
            list.add(PageUtils.getSimpleName(activity));
            GlobalStats.lastValidPage = PageUtils.getSimpleName(activity);
            GlobalStats.lastValidTime = j;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageAppear(long j) {
        int i;
        DataLoggerUtils.log(TAG, "onPageAppear", this.page.getPageName());
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        this.lastAppearTime = jCurrentTimeMillis;
        this.lastProcessStat = this.linuxTaskTracker.of();
        HashMap map = new HashMap(1);
        if (!DynamicConstants.needAsync2SyncTime) {
            j = TimeUtils.currentTimeMillis();
        }
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageAppear", map);
        lastPage = this.page.getPageName();
        if (this.page.isActivityPage()) {
            lastJumpPage = this.page.getPageName();
        }
        if (this.isFirstAppear && this.tempTraffic != null) {
            this.isFirstAppear = false;
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = (j3 - jArr2[0]) + j2;
            jArr[1] = (flowBean[1] - jArr2[1]) + jArr[1];
        }
        this.tempTraffic = TrafficTracker.getFlowBean();
        GlobalStats.lastValidPage = this.page.getPageName();
        GlobalStats.lastValidTime = jCurrentTimeMillis;
        if (DynamicConstants.runtimeFlag && (i = this.resumeCounts) == 0) {
            this.resumeCounts = i + 1;
            try {
                this.runtimeInfo.put("onAppear", DeviceRuntimeInfo.getSnapshot(true));
                this.procedure.addProperty("plugged", Integer.valueOf(DeviceRuntimeInfo.lastPlugged));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Map mapA = a.a();
            if (mapA != null) {
                this.lastBlockingGcCount = ParseUtil.parseLong(mapA.get("art.gc.blocking-gc-count"), 0L);
                this.lastBlockingGcTime = ParseUtil.parseLong(mapA.get("art.gc.blocking-gc-time"), 0L);
            } else {
                this.lastBlockingGcCount = -1L;
                this.lastBlockingGcTime = -1L;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCreate(String str, String str2, Map<String, Object> map, long j) {
        DataLoggerUtils.log(TAG, "onPageCreate", str, str2, map);
        this.loadStartTime = TimeUtils.currentTimeMillis();
        long[] jArr = this.totalTraffic;
        jArr[0] = 0;
        jArr[1] = 0;
        this.tempTraffic = TrafficTracker.getFlowBean();
        List<String> list = linksPage;
        if (list.size() < 10) {
            list.add(str);
        }
        autoAddPageParams(map);
        Object obj = map != null ? map.get("reportPageName") : null;
        if (obj instanceof String) {
            String str3 = (String) obj;
            if (TextUtils.isEmpty(str3)) {
                addPageCreateData(str, str2, this.loadStartTime, j);
            } else {
                addPageCreateData(str3, str2, this.loadStartTime, j);
            }
        } else {
            addPageCreateData(str, str2, this.loadStartTime, j);
        }
        if (DynamicConstants.runtimeFlag) {
            setNavReferrerUrl(this.page.getActivity());
            try {
                this.runtimeInfo.put("onCreate", DeviceRuntimeInfo.getSnapshot(false));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        if (pageProcessExtension == null || !pageProcessExtension.isValid()) {
            return;
        }
        ExtensionUtils.addProperties(pageProcessExtension.onProcessPageCreate(this.page, str2, map, j), this.procedure);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCustomVisible(long j) {
        this.procedure.stage("customFirstScreenPaint", j);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDestroy(long j) {
        DataLoggerUtils.log(TAG, "onPageDestroy");
        HashMap map = new HashMap(1);
        if (!DynamicConstants.needAsync2SyncTime) {
            j = TimeUtils.currentTimeMillis();
        }
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageDestroy", map);
        if (this.tempTraffic != null) {
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = (j3 - jArr2[0]) + j2;
            jArr[1] = (flowBean[1] - jArr2[1]) + jArr[1];
        }
        if (DynamicConstants.runtimeFlag) {
            try {
                this.runtimeInfo.put(MessageID.onDestroy, DeviceRuntimeInfo.getSnapshot(false));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDisappear(long j) {
        Map mapA;
        DataLoggerUtils.log(TAG, "onPageDisappear");
        this.totalVisibleDuration = (TimeUtils.currentTimeMillis() - this.lastAppearTime) + this.totalVisibleDuration;
        TaskStat taskStatOf = this.linuxTaskTracker.of();
        if (taskStatOf != null && this.lastProcessStat != null) {
            this.processCpuJiffy = (taskStatOf.getJiffies() - this.lastProcessStat.getJiffies()) + this.processCpuJiffy;
        }
        HashMap map = new HashMap(1);
        if (!DynamicConstants.needAsync2SyncTime) {
            j = TimeUtils.currentTimeMillis();
        }
        map.put("timestamp", Long.valueOf(j));
        this.procedure.event("onPageDisappear", map);
        if (this.tempTraffic != null) {
            long[] flowBean = TrafficTracker.getFlowBean();
            long[] jArr = this.totalTraffic;
            long j2 = jArr[0];
            long j3 = flowBean[0];
            long[] jArr2 = this.tempTraffic;
            jArr[0] = (j3 - jArr2[0]) + j2;
            jArr[1] = (flowBean[1] - jArr2[1]) + jArr[1];
            this.tempTraffic = flowBean;
        }
        if (DynamicConstants.runtimeFlag) {
            try {
                this.runtimeInfo.put("onDisappear", DeviceRuntimeInfo.getSnapshot(true));
                int i = DeviceRuntimeInfo.lastPlugged;
                if (i > 0) {
                    this.procedure.addProperty("plugged", Integer.valueOf(i));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (Build.VERSION.SDK_INT < 23 || (mapA = a.a()) == null || this.lastBlockingGcCount < 0 || this.lastBlockingGcTime < 0) {
            return;
        }
        this.blockingGcCount = Math.max(ParseUtil.parseLong(mapA.get("art.gc.blocking-gc-count"), 0L) - this.lastBlockingGcCount, 0L) + this.blockingGcCount;
        this.blockingGcTime = Math.max(ParseUtil.parseLong(mapA.get("art.gc.blocking-gc-time"), 0L) - this.lastBlockingGcTime, 0L) + this.blockingGcTime;
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageInteractive(long j) {
        Page page;
        DataLoggerUtils.log(TAG, "onPageInteractive", Long.valueOf(j));
        if (this.isFirstFullUsable) {
            this.isFirstFullUsable = false;
            this.lastPageRenderError = 0;
            if (DynamicConstants.calculateFragmentOpt && (page = this.page) != null && page.isFragmentPage()) {
                processPageInteractiveOpt(j);
                return;
            }
            this.procedure.addProperty("interactiveDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.addProperty("loadDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("interactiveTime", j);
            this.procedure.addProperty("errorCode", 0);
            this.procedure.addStatistic("totalRx", Long.valueOf(this.totalTraffic[0]));
            this.procedure.addStatistic("totalTx", Long.valueOf(this.totalTraffic[1]));
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageLoadError(int i) {
        DataLoggerUtils.log(TAG, "onPageLoadError", Integer.valueOf(i));
        if (this.lastPageRenderError == 1) {
            this.procedure.addProperty("errorCode", Integer.valueOf(i));
            this.lastPageRenderError = i;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderPercent(float f, long j) {
        DataLoggerUtils.log(TAG, "onPageRenderPercent", Float.valueOf(f), Long.valueOf(j));
        if (this.isFirstFullVisible) {
            this.procedure.addProperty("onRenderPercent", Float.valueOf(f));
            this.procedure.addProperty("drawPercentTime", Long.valueOf(j));
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderStart(long j) {
        DataLoggerUtils.log(TAG, "onPageRenderStart", Long.valueOf(j));
        if (this.isFirstDraw) {
            this.procedure.addProperty("pageInitDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("renderStartTime", j);
            this.isFirstDraw = false;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageVisible(long j) {
        DataLoggerUtils.log(TAG, "onPageVisible", Long.valueOf(j));
        if (this.isFirstFullVisible) {
            this.isFirstFullVisible = false;
            this.procedure.addProperty("displayDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("displayedTime", j);
            this.procedure.stage("firstScreenPaint", j);
            if (!this.isFirstSession || TextUtils.isEmpty(UTSessionProxy.getInstance().getUtsid())) {
                return;
            }
            this.procedure.addProperty("utSession", UTSessionProxy.getInstance().getUtsid());
            this.isFirstSession = false;
        }
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processTriggeredPageVisible(Page page, long j) {
        if (this.isFirstCustomVisible) {
            this.procedure.stage("customDisplayedTime", j);
            this.isFirstCustomVisible = false;
        }
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void screenChanged(@NonNull String str) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorRegister(String str, int i, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorUnRegister(String str) {
    }

    @Override // com.taobao.monitor.impl.processor.AbsProcessor
    public void startProcessor(long j) {
        WindowManager windowManager;
        Display defaultDisplay;
        super.startProcessor(j);
        this.procedure.stage("procedureStartTime", DynamicConstants.needAsync2SyncTime ? j : TimeUtils.currentTimeMillis());
        this.procedure.addProperty("errorCode", 1);
        this.procedure.addProperty("installType", GlobalStats.installType);
        this.procedure.addProperty("timestampInterval", Long.valueOf(System.currentTimeMillis() - SystemClock.uptimeMillis()));
        this.procedure.addProperty("leaveType", "other");
        this.procedure.addProperty("saveMode", Boolean.valueOf(AppPreferencesImpl.instance().getBoolean("saveMode", false)));
        ProcedureUtils.addPropertyIfNotNull(this.procedure, "groupRelatedId", this.page.getGroupRelatedId());
        Window window = this.page.getWindow();
        if (window != null && (windowManager = window.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            this.procedure.addProperty("pageRefreshRate", Integer.valueOf((int) defaultDisplay.getRefreshRate()));
        }
        PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
        if (pageProcessExtension == null || !pageProcessExtension.isValid()) {
            return;
        }
        ExtensionUtils.addProperties(pageProcessExtension.onStartProcess(this.page, j), this.procedure);
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.impl.processor.AbsProcessor
    public void stopProcessor() {
        super.stopProcessor();
        if (this.procedure.isAlive()) {
            if (this.isFirstSession) {
                this.procedure.addProperty("utSession", UTSessionProxy.getInstance().getUtsid());
            }
            if (this.page.getMasterView() != null) {
                this.procedure.addProperty("pageCalculateType", "view_manual_calculate");
            }
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            DataLoggerUtils.log(TAG, "errorCode", Integer.valueOf(this.lastPageRenderError));
            this.procedure.addProperty("totalProcessCpuJiffy", Long.valueOf(this.processCpuJiffy));
            this.procedure.addProperty("totalVisibleDuration", Long.valueOf(this.totalVisibleDuration));
            this.procedure.addProperty(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(appPreferences.getInt(DeviceHelper.KEY_DEVICE_LEVEL, -1)));
            this.procedure.addProperty("totalScrollTime", Long.valueOf(this.page.getTotalScrollDuration()));
            ProcedureUtils.addStageIfGreaterZero(this.procedure, "firstFrameTime", this.page.getFirstFrameTime());
            this.procedure.addStatistic("fps", this.fpsList.toString());
            this.procedure.addStatistic("blockFps", this.blockFps.toString());
            this.procedure.addStatistic("scrollHitchRate", this.hitchRateList.toString());
            this.procedure.addStatistic("scrollFps", this.scrollFpsList.toString());
            this.procedure.addStatistic("frozenFrameCount", Integer.valueOf(this.frozenFrameCount));
            this.procedure.addStatistic("slowFrameCount", Integer.valueOf(this.slowFrameCount));
            this.procedure.addStatistic("jankCount", Integer.valueOf(this.jankCount));
            this.procedure.addStatistic("movieJankCount", Integer.valueOf(this.movieJankCount));
            this.procedure.addStatistic("movieBigJankCount", Integer.valueOf(this.movieBigJankCount));
            this.procedure.addStatistic("image", Integer.valueOf(this.imageRequestedCount));
            this.procedure.addStatistic("imageOnRequest", Integer.valueOf(this.imageRequestedCount));
            this.procedure.addStatistic("imageSuccessCount", Integer.valueOf(this.imageSuccessCount));
            this.procedure.addStatistic("imageFailedCount", Integer.valueOf(this.imageFailedCount));
            this.procedure.addStatistic("imageCanceledCount", Integer.valueOf(this.imageCanceledCount));
            this.procedure.addStatistic("network", Integer.valueOf(this.networkRequestedCount));
            this.procedure.addStatistic("networkOnRequest", Integer.valueOf(this.networkRequestedCount));
            this.procedure.addStatistic("networkSuccessCount", Integer.valueOf(this.networkSuccessCount));
            this.procedure.addStatistic("networkFailedCount", Integer.valueOf(this.networkFailedCount));
            this.procedure.addStatistic("networkCanceledCount", Integer.valueOf(this.networkCanceledCount));
            this.procedure.addStatistic("renderFrameCount", Integer.valueOf(this.page.getFrameMetricsCount()));
            this.procedure.addStatistic("dropRenderFrameCount", Integer.valueOf(this.page.getFrameMetricsDropCount()));
            this.procedure.addStatistic("scrollRenderFrameCount", Integer.valueOf(this.page.getScrollFrameMetricsCount()));
            this.procedure.addStatistic("blockRenderFrameCount", Integer.valueOf(this.page.getBlockFrameMetricsCount()));
            this.procedure.addStatistic("frozenRenderFrameCount", Integer.valueOf(this.page.getFrozenFrameMetricsCount()));
            this.procedure.addStatistic("mainBlockFrameCauses", parseMap2JsonObject(this.page.getMainBlockFrameCauses()));
            this.procedure.addStatistic("importantBlockFrameCauses", parseMap2JsonObject(this.page.getImportantBlockFrameCauses()));
            this.procedure.addStatistic("mainThreadBlock", this.mainThreadBlockMap);
            this.procedure.addStatistic("totalTrafficRxBytes", Long.valueOf(this.totalTraffic[0]));
            this.procedure.addStatistic("totalTrafficTxBytes", Long.valueOf(this.totalTraffic[1]));
            this.procedure.addStatistic("blocking-gc-count", Long.valueOf(this.blockingGcCount));
            this.procedure.addStatistic("blocking-gc-time", Long.valueOf(this.blockingGcTime));
            if (DynamicConstants.runtimeFlag) {
                try {
                    for (Map.Entry<String, Long> entry : this.maxRuntimeRecord.entrySet()) {
                        this.runtimeInfo.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.procedure.addProperty("runtimeInfo", this.runtimeInfo);
            }
            this.procedure.stage("procedureEndTime", TimeUtils.currentTimeMillis());
            this.procedure.end();
            PageProcessExtension pageProcessExtension = ProcessExtensionManager.getInstance().getPageProcessExtension();
            if (pageProcessExtension != null && pageProcessExtension.isValid()) {
                ExtensionUtils.addProperties(pageProcessExtension.onStopProcess(this.page), this.procedure);
            }
        }
        resetCached();
    }
}
