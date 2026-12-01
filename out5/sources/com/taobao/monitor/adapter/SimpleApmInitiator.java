package com.taobao.monitor.adapter;

import android.app.Application;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.taobao.monitor.APMLauncher;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.ProcedureLauncher;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.network.TBRestSender;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.AbsWebView;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.WebViewProxy;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.impl.util.TopicUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.network.NetworkSenderProxy;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import com.uc.webview.export.WebView;
import java.io.Serializable;
import java.util.HashMap;
import m7.a;
import m7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SimpleApmInitiator implements Serializable {
    private static final String TAG = "TBAPMAdapterLaunchers";
    private long apmStartTime = TimeUtils.currentTimeMillis();
    private long cpuStartTime = SystemClock.currentThreadTimeMillis();

    private void initAPMFunction(Application application, HashMap<String, Object> map) {
        Global.instance().setHandler(ProcedureGlobal.instance().handler());
        initAPMLauncher(application, map);
        initTbRest(application);
        initDataHub(map);
        initLauncherProcedure();
        initWebView();
    }

    private void initAPMLauncher(Application application, HashMap<String, Object> map) {
        ProcedureLauncher.init(application, map);
        APMLauncher.init(application, map);
    }

    private void initDataHub(HashMap<String, Object> map) {
        boolean z = ParseUtil.parseBoolean(map.get(TBAPMConstants.KEY_NEED_DATAHUB), true);
        TBAPMConstants.needDatahub = z;
        if (z) {
            b bVar = b.a.a;
            a aVar = new a() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.1
                private void async(Runnable runnable) {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        Global.instance().handler().post(runnable);
                    } else {
                        runnable.run();
                    }
                }

                public void onBizDataReadyStage() {
                    IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                    if (currentProcedures != null) {
                        currentProcedures.stage("onBizDataReadyTime", TimeUtils.currentTimeMillis());
                    }
                }

                public void onStage(final String str, final String str2, long j) {
                    final long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                    async(new Runnable() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                            if (currentProcedures != null) {
                                HashMap map2 = new HashMap();
                                map2.put(str2, Long.valueOf(jCurrentTimeMillis));
                                currentProcedures.addBizStage(str, map2);
                            }
                        }
                    });
                }

                public void pub(final String str, final HashMap<String, String> map2) {
                    if ("splash".equals(str)) {
                        GlobalStats.hasSplash = true;
                    }
                    async(new Runnable() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                            if (currentProcedures != null) {
                                currentProcedures.addBiz(str, map2);
                            }
                        }
                    });
                }

                public void pubAB(final String str, final HashMap<String, String> map2) {
                    async(new Runnable() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                            if (currentProcedures != null) {
                                currentProcedures.addBizAbTest(str, map2);
                            }
                        }
                    });
                }

                public void setMainBiz(final String str, final String str2) {
                    async(new Runnable() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                            if (currentProcedures != null) {
                                currentProcedures.addProperty("bizID", str);
                                if (TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                currentProcedures.addProperty("bizCode", str2);
                            }
                        }
                    });
                }
            };
            if (bVar.a == null) {
                bVar.a = aVar;
            }
        }
    }

    private void initLauncherProcedure() {
        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(TopicUtils.getFullTopic("/startup"), new ProcedureConfig.Builder().setIndependent(false).setUpload(true).setParentNeedStats(false).setParent(null).build());
        iProcedureCreateProcedure.begin();
        ProcedureGlobal.PROCEDURE_MANAGER.setLauncherProcedure(iProcedureCreateProcedure);
        IProcedure iProcedureCreateProcedure2 = ProcedureFactoryProxy.PROXY.createProcedure("/APMSelf", new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(iProcedureCreateProcedure).build());
        iProcedureCreateProcedure2.begin();
        iProcedureCreateProcedure2.addProperty("isMainThread", Boolean.valueOf(Looper.getMainLooper().getThread() == Thread.currentThread()));
        iProcedureCreateProcedure2.addProperty("threadName", Thread.currentThread().getName());
        iProcedureCreateProcedure2.stage("taskStart", this.apmStartTime);
        iProcedureCreateProcedure2.stage("cpuStartTime", this.cpuStartTime);
        TBAPMAdapterSubTaskManager.transferPendingTasks();
        TBAPMAdapterProperty.transferPendingTasks();
        iProcedureCreateProcedure2.stage("taskEnd", TimeUtils.currentTimeMillis());
        iProcedureCreateProcedure2.stage("cpuEndTime", SystemClock.currentThreadTimeMillis());
        iProcedureCreateProcedure2.end();
    }

    private void initTbRest(Application application) {
        NetworkSenderProxy.instance().addSender(new TBRestSender());
    }

    private void initWebView() {
        if (TBAPMConstants.needWindVane) {
            WebViewProxy.INSTANCE.setReal(new AbsWebView() { // from class: com.taobao.monitor.adapter.SimpleApmInitiator.2
                @Override // com.taobao.monitor.impl.data.AbsWebView
                public int getProgress(View view) {
                    return ((WebView) view).getProgress();
                }

                @Override // com.taobao.monitor.impl.data.AbsWebView, com.taobao.monitor.impl.data.IWebView
                public boolean isWebView(View view) {
                    return view instanceof WebView;
                }
            });
        }
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (!TBAPMConstants.init) {
            Logger.i(TAG, "init start");
            TBAPMConstants.open = true;
            initAPMFunction(application, map);
            Logger.i(TAG, "init end");
            TBAPMConstants.init = true;
        }
        Logger.i(TAG, "apmStartTime:", Long.valueOf(TimeUtils.currentTimeMillis() - this.apmStartTime));
    }
}
