package com.taobao.analysis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.view.menu.c;
import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.taobao.analysis.flow.AbnormalFlowReport;
import com.taobao.analysis.flow.BackgroundFlowReport;
import com.taobao.analysis.flow.DayFlowReport;
import com.taobao.analysis.flow.PageFlowReport;
import com.taobao.analysis.flow.SingleFlowReport;
import com.taobao.analysis.flow.UtFlowReport;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.analysis.monitor.AbnormalFlowMonitor;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.analysis.v3.FalcoGlobal;
import com.taobao.analysis.v3.Tracer;
import com.taobao.application.common.Apm;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FlowCenter {
    private static final long DEFAULT_REPORT_INTERVAL = 300000;
    private static final int DEFAULT_THREAD_NUM = 2;
    private static final String NETWORK_FLOW_GROUP = "networkflow";
    private static final String TAG = "NWAnalysis.FlowCenter";
    private static final String WEBVIEW_URL_EXTRA = "URL_REFERER_ORIGIN";
    private static volatile FlowCenter flowCenter;
    private static final AtomicInteger integer = new AtomicInteger(0);
    public static volatile boolean isMainProcess;
    private String curPageActivityName;
    private String curPageWebviewUrl;
    private ScheduledThreadPoolExecutor scheduleThreadPoolExecutor;
    private boolean isBackground = false;
    final InnerListener innerListener = new InnerListener();
    private AtomicBoolean isApmInited = new AtomicBoolean(false);

    public class InnerListener implements NetworkStatusHelper.b {
        private InnerListener() {
        }

        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.c(FlowCenter.TAG, "onNetworkStatusChanged", (String) null, new Object[0]);
            NetAnalyUtils.checkNetworkStatus();
        }

        public void register() {
            NetworkStatusHelper.a(this);
        }

        public void unRegister() {
            NetworkStatusHelper.g(this);
        }
    }

    private FlowCenter() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactory() { // from class: com.taobao.analysis.FlowCenter.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, c.a(FlowCenter.integer.getAndIncrement(), "FLOWCENTER:"));
            }
        });
        this.scheduleThreadPoolExecutor = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
        this.scheduleThreadPoolExecutor.allowCoreThreadTimeOut(true);
        checkApmInitStatus();
        UemAnalysis.setAnalysisDelegate(FullTraceAnalysis.getInstance());
        FalcoGlobal.setContext(g.d());
        Tracer.getInstance().init();
        NWFullTracePlugin.register();
        AbnormalFlowMonitor.getMonitorInstance().init();
        try {
            AbnormalFlowMonitor.getAbnormalFlowConfig(NETWORK_FLOW_GROUP);
            OrangeConfig.getInstance().registerListener(new String[]{NETWORK_FLOW_GROUP}, new OrangeConfigListenerV1() { // from class: com.taobao.analysis.FlowCenter.2
                public void onConfigUpdate(String str, boolean z) {
                    AbnormalFlowReport.getAbnormalFlowConfig(FlowCenter.NETWORK_FLOW_GROUP);
                    boolean z2 = false;
                    try {
                        String config = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "full_trace_tlog_enable", (String) null);
                        if (!TextUtils.isEmpty(config)) {
                            FullTraceAnalysis.getInstance().setTLogTraceEnable(Boolean.valueOf(config).booleanValue());
                        }
                    } catch (Exception e) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e, new Object[0]);
                    }
                    try {
                        String config2 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "important_mtop_apis", (String) null);
                        if (!TextUtils.isEmpty(config2)) {
                            FullTraceAnalysis.getInstance().setImportantMtopApi(config2);
                        }
                    } catch (Exception e2) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e2, new Object[0]);
                    }
                    try {
                        String config3 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "background_flow_max_minute_value", (String) null);
                        if (!TextUtils.isEmpty(config3)) {
                            BackgroundFlowReport.setBackgroundFlowMaxMinuteValue(Integer.valueOf(config3).intValue());
                        }
                    } catch (Exception e3) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e3, new Object[0]);
                    }
                    try {
                        String config4 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "background_flow_monitor", (String) null);
                        if (!TextUtils.isEmpty(config4)) {
                            BackgroundFlowReport.setBackgroundFlowReportMonitor(Boolean.valueOf(config4).booleanValue());
                        }
                    } catch (Exception e4) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e4, new Object[0]);
                    }
                    try {
                        String config5 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "important_network_urls", (String) null);
                        if (!TextUtils.isEmpty(config5)) {
                            FullTraceAnalysis.getInstance().setImportantNetworkUrl(config5);
                        }
                    } catch (Exception e5) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e5, new Object[0]);
                    }
                    try {
                        String config6 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, Tracer.KEY_V3_ENABLE, (String) null);
                        if (TextUtils.isEmpty(config6)) {
                            Tracer.getInstance().removeFullTraceV3EnableConfig();
                        } else {
                            Tracer.getInstance().updateFullTraceV3EnableConfig(Boolean.valueOf(config6).booleanValue());
                        }
                    } catch (Exception e6) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e6, new Object[0]);
                    }
                    try {
                        String config7 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, Tracer.KEY_MODULE_LIST, (String) null);
                        if (!TextUtils.isEmpty(config7)) {
                            Tracer.getInstance().setModuleWhiteList(config7);
                        }
                        Tracer.getInstance().updateWhiteListConfig(Tracer.KEY_MODULE_LIST, config7);
                    } catch (Exception e7) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e7, new Object[0]);
                    }
                    try {
                        String config8 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, Tracer.KEY_SCENE_LIST, (String) null);
                        if (!TextUtils.isEmpty(config8)) {
                            Tracer.getInstance().setSceneWhiteList(config8);
                        }
                        Tracer.getInstance().updateWhiteListConfig(Tracer.KEY_SCENE_LIST, config8);
                    } catch (Exception e8) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e8, new Object[0]);
                    }
                    try {
                        String config9 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, Tracer.KEY_METRICS_SCENE_LIST, (String) null);
                        if (!TextUtils.isEmpty(config9)) {
                            Tracer.getInstance().setMetricsSceneWhiteList(config9);
                        }
                        Tracer.getInstance().updateWhiteListConfig(Tracer.KEY_METRICS_SCENE_LIST, config9);
                    } catch (Exception e9) {
                        ALog.d(FlowCenter.TAG, "[onConfigUpdate]error", (String) null, e9, new Object[0]);
                    }
                    try {
                        String config10 = OrangeConfig.getInstance().getConfig(FlowCenter.NETWORK_FLOW_GROUP, "important_utdids", (String) null);
                        if (!TextUtils.isEmpty(config10)) {
                            JSONArray jSONArray = new JSONArray(config10);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (g.l().equals(jSONArray.getString(i))) {
                                    z2 = true;
                                    break;
                                }
                            }
                            FullTraceAnalysis.getInstance().setImportantUser(z2);
                        }
                    } catch (Exception unused) {
                    }
                    AbnormalFlowMonitor.getAbnormalFlowConfig(FlowCenter.NETWORK_FLOW_GROUP);
                }
            });
            AbnormalFlowReport.getAbnormalFlowConfig(NETWORK_FLOW_GROUP);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkApmInitStatus() {
        if (ApmManager.getAppPreferences() == IAppPreferences.DEFAULT) {
            return false;
        }
        if (this.isApmInited.compareAndSet(false, true)) {
            ApmManager.addApmEventListener(new Apm.OnApmEventListener() { // from class: com.taobao.analysis.FlowCenter.7
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i) {
                    if (i == 50) {
                        FlowCenter.this.enterBackground();
                    } else if (i == 2) {
                        FlowCenter.this.enterForeground();
                        BackgroundFlowReport.getInstance().commitNetworkInfoBg();
                    }
                }
            });
            ApmManager.addActivityLifecycle(new OnActivityLifeCycle() { // from class: com.taobao.analysis.FlowCenter.8
                @Override // com.taobao.analysis.OnActivityLifeCycle, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    if (activity != null) {
                        FlowCenter.this.curPageActivityName = activity.getLocalClassName();
                        PageFlowReport.getInstance().updatePageExitPoint(FlowCenter.this.curPageActivityName);
                    }
                }

                @Override // com.taobao.analysis.OnActivityLifeCycle, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    if (activity != null) {
                        FlowCenter.this.curPageActivityName = activity.getLocalClassName();
                        PageFlowReport.getInstance().updatePageEnterPoint(FlowCenter.this.curPageActivityName);
                        Intent intent = activity.getIntent();
                        if (intent != null) {
                            FlowCenter.this.curPageWebviewUrl = NetAnalyUtils.convertUrl(intent.getStringExtra(FlowCenter.WEBVIEW_URL_EXTRA));
                        }
                    }
                }
            }, false);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterBackground() {
        this.isBackground = true;
        this.curPageActivityName = "";
        this.curPageWebviewUrl = "";
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.6
            @Override // java.lang.Runnable
            public void run() {
                FlowCenter.this.tryCommitStatFlow();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterForeground() {
        this.isBackground = false;
        AbnormalFlowReport.getInstance().setEnterAppPoint();
        AbnormalFlowMonitor.getMonitorInstance().setStartAppTime();
    }

    public static FlowCenter getInstance() {
        if (flowCenter == null) {
            synchronized (FlowCenter.class) {
                try {
                    if (flowCenter == null) {
                        flowCenter = new FlowCenter();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return flowCenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWithContext(Context context) {
        synchronized (FlowCenter.class) {
            try {
                if (NetAnalyUtils.context == null) {
                    NetAnalyUtils.context = context.getApplicationContext();
                    this.innerListener.register();
                    ALog.c(TAG, "initWithContext: innerListener.register", (String) null, new Object[0]);
                    isMainProcess = NetAnalyUtils.isMainProcess();
                    if (!isMainProcess) {
                        this.scheduleThreadPoolExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.taobao.analysis.FlowCenter.3
                            @Override // java.lang.Runnable
                            public void run() {
                                FlowCenter.this.tryCommitStatFlow();
                            }
                        }, DEFAULT_REPORT_INTERVAL, DEFAULT_REPORT_INTERVAL, TimeUnit.MILLISECONDS);
                    }
                    SceneIdentifier.setContext(NetAnalyUtils.context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryCommitStatFlow() {
        UtFlowReport.getInstance().tryCommitUtFlow();
        DayFlowReport.getInstance().tryCommitDayFlow(true);
        if (isMainProcess) {
            PageFlowReport.getInstance().tryCommitPageFlow();
            AbnormalFlowReport.getInstance().tryCommitAbnormalFlow(true);
        }
    }

    public void commitFlow(Context context, String str, String str2, long j, long j2) {
        commitFlow(context, str, null, str2, null, null, j, j2);
    }

    public void createConnectCount(String str, String str2, String str3) {
        if (this.isBackground) {
            BackgroundFlowReport.getInstance().createConnectCount(str, str2, str3);
        }
    }

    public void commitFlow(Context context, String str, boolean z, String str2, long j, long j2) {
        commitFlow(context, str, null, null, null, null, j, j2);
    }

    public void commitFlow(Context context, String str, String str2, String str3, long j, long j2) {
        commitFlow(context, str, str2, str3, this.curPageActivityName, this.curPageWebviewUrl, j, j2);
    }

    public void commitFlow(final int i, final String str, final String str2, final long j, final long j2, final long j3, final long j4) {
        if (j == 0 && j2 == 0) {
            return;
        }
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.4
            @Override // java.lang.Runnable
            public void run() {
                FlowCenter.this.checkApmInitStatus();
                int i2 = i;
                if (i2 == 1 || i2 == 2) {
                    ALog.c("NetworkAnalysis", "start AbnormalFlowMonitor", (String) null, new Object[0]);
                    AbnormalFlowMonitor.getMonitorInstance().putData(str, FlowCenter.this.curPageActivityName, str2, FlowCenter.this.isBackground, j, j2, i);
                } else if (BackgroundFlowReport.isBackgroundFlowReportMonitor()) {
                    ALog.c("NetworkAnalysis", "start BgFlowMonitor", (String) null, new Object[0]);
                    BackgroundFlowReport.getInstance().commitBackgroundFlowReport(FlowCenter.this.isBackground, str2, j, j2, j3, j4);
                }
            }
        });
    }

    private void commitFlow(final Context context, final String str, final String str2, final String str3, final String str4, final String str5, final long j, final long j2) {
        if (j == 0 && j2 == 0) {
            return;
        }
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.5
            @Override // java.lang.Runnable
            public void run() {
                if (context == null) {
                    return;
                }
                if (NetAnalyUtils.context == null) {
                    FlowCenter.this.initWithContext(context);
                }
                FlowCenter.this.checkApmInitStatus();
                if ("ut".equals(str)) {
                    UtFlowReport.getInstance().commitUtFlow(j, j2);
                } else {
                    SingleFlowReport.getInstance().commitFlow(str, FlowCenter.this.isBackground, str2, str3, str4, str5, j, j2);
                }
                DayFlowReport.getInstance().commitFlow(str, FlowCenter.this.isBackground, str3, j, j2);
                if (FlowCenter.isMainProcess) {
                    PageFlowReport.getInstance().commitPageFlow(str4, j, j2);
                    AbnormalFlowReport.getInstance().commitAbnormalFlow(str, str4, str3, FlowCenter.this.isBackground, j, j2);
                }
            }
        });
    }
}
