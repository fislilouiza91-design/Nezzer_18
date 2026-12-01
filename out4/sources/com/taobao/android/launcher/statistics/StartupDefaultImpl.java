package com.taobao.android.launcher.statistics;

import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.SystemClock;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.entity.j;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.facebook.AuthenticationTokenClaims;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.analysis.StageType;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.helper.ThreadPoolHelpers;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.statistics.common.monitor.image.Phenix;
import com.taobao.android.launcher.statistics.common.monitor.network.Network;
import com.taobao.android.launcher.statistics.common.processes.AndroidAppProcess;
import com.taobao.android.launcher.statistics.common.processes.AndroidProcesses;
import com.taobao.android.launcher.statistics.common.processes.Stat;
import com.taobao.android.launcher.statistics.common.processes.Thread;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.util.OrangeUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class StartupDefaultImpl extends Startup {
    private static final String CONTENT_TYPE = "application/json";
    private static final String URL_STARTUP_OFFLINE = "http://tmq-service.taobao.org/api/whiteboxlaunchdata/uploadStartupInfo";
    private static final Map<String, Object> contentBody = new HashMap(16);
    private static final List<Map<String, Object>> stages = new ArrayList(16);
    private static final List<Map<String, Object>> janks = new ArrayList(16);
    private final Phenix phenix = new Phenix();
    private final Network network = new Network();

    private void addExtra() {
        Map<String, Object> map = contentBody;
        map.put("jank", janks);
        map.put("stage", stages);
    }

    private static void addGeneralInfo() {
        HashMap map = new HashMap(20);
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        map.put("device_brand", Build.BRAND);
        map.put("device_core_size", Integer.valueOf(ThreadPoolHelpers.poolSize(0.0d)));
        map.put("device_manufacturer", Build.MANUFACTURER);
        map.put("device_model", Build.MODEL);
        map.put(com.taobao.accs.common.Constants.KEY_OS_VERSION, "android");
        map.put("os_version", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("package_debug", Boolean.valueOf(launchRuntime.isDebuggable()));
        map.put("package_tag", launchRuntime.getPackageTag());
        map.put("packageName", launchRuntime.getPackageName());
        map.put("app_version", launchRuntime.getAppVersion());
        map.put("device_score", Integer.valueOf(launchRuntime.getDeviceScore()));
        map.put("app_status_is_full_new_install", Boolean.valueOf(launchRuntime.isFullNewInstall()));
        map.put("app_status_is_first_launch", Boolean.valueOf(launchRuntime.isFirstLaunch()));
        map.put("start_time", Long.valueOf(launchRuntime.getStartTime()));
        contentBody.putAll(map);
    }

    private void addIO() {
    }

    private void addImages() {
        this.phenix.stop();
        HashMap map = new HashMap(4);
        ArrayList arrayList = new ArrayList(this.phenix.requestedImages.size());
        Iterator<Phenix.ImageInfo> it = this.phenix.requestedImages.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toMap());
        }
        map.put("requested", arrayList);
        ArrayList arrayList2 = new ArrayList(this.phenix.finishedImages.size());
        Iterator<Phenix.ImageInfo> it2 = this.phenix.finishedImages.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().toMap());
        }
        map.put("finished", arrayList2);
        ArrayList arrayList3 = new ArrayList(this.phenix.canceledImages.size());
        Iterator<Phenix.ImageInfo> it3 = this.phenix.canceledImages.iterator();
        while (it3.hasNext()) {
            arrayList3.add(it3.next().toMap());
        }
        map.put("canceled", arrayList3);
        ArrayList arrayList4 = new ArrayList(this.phenix.failedImages.size());
        Iterator<Phenix.ImageInfo> it4 = this.phenix.failedImages.iterator();
        while (it4.hasNext()) {
            arrayList4.add(it4.next().toMap());
        }
        map.put(FalcoSpanStatus.FAILED, arrayList4);
        contentBody.put("image", map);
    }

    private void addNetworks() {
        this.network.stop();
        ArrayList arrayList = new ArrayList(this.network.otherRequests.size());
        Iterator<Network.RequestInfo> it = this.network.otherRequests.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toMap());
        }
        contentBody.put("network", arrayList);
    }

    private void addOrange() {
        Map mapSortMapByKey = OrangeUtils.sortMapByKey(ConfigCenter.getInstance().getConfigCache().getConfigMap(), true);
        HashMap map = new HashMap();
        map.put("total_count", Integer.valueOf(mapSortMapByKey.size()));
        Iterator it = mapSortMapByKey.entrySet().iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int size = 0;
        int size2 = 0;
        int size3 = 0;
        int size4 = 0;
        while (it.hasNext()) {
            ConfigDO configDO = (ConfigDO) ((Map.Entry) it.next()).getValue();
            if ("HIGH".equals(configDO.loadLevel)) {
                i++;
                Map map2 = configDO.content;
                if (map2 != null) {
                    size = map2.size() + size;
                }
            } else if ("HIGH_INIT".equals(configDO.loadLevel)) {
                i2++;
                Map map3 = configDO.content;
                if (map3 != null) {
                    size2 = map3.size() + size2;
                }
            } else if ("HIGH_LAZY".equals(configDO.loadLevel)) {
                i3++;
                Map map4 = configDO.content;
                if (map4 != null) {
                    size3 = map4.size() + size3;
                }
            } else if ("DEFAULT".equals(configDO.loadLevel)) {
                i4++;
                Map map5 = configDO.content;
                if (map5 != null) {
                    size4 = map5.size() + size4;
                }
            }
        }
        androidx.recyclerview.widget.a.b(i, i2, "high_count", "high_init_count", map);
        androidx.recyclerview.widget.a.b(i3, i4, "high_lazy_count", "default_count", map);
        androidx.recyclerview.widget.a.b(size, size2, "high_size", "high_init_size", map);
        map.put("high_lazy_size", Integer.valueOf(size3));
        map.put("default_size", Integer.valueOf(size4));
        map.put("total_size", Integer.valueOf(size + size2 + size3 + size4));
        contentBody.put("orange", map);
    }

    private void addProcessesAndThreads(Context context) {
        List<AndroidAppProcess> runningAppProcesses = AndroidProcesses.getRunningAppProcesses();
        ArrayList arrayList = new ArrayList(runningAppProcesses.size());
        for (AndroidAppProcess androidAppProcess : runningAppProcesses) {
            HashMap map = new HashMap(6);
            map.put(AuthenticationTokenClaims.JSON_KEY_NAME, androidAppProcess.name);
            map.put("is_foreground", Boolean.valueOf(androidAppProcess.foreground));
            try {
                Stat stat = androidAppProcess.stat();
                map.put("start_time", Long.valueOf((stat.starttime() * 10) + (System.currentTimeMillis() - SystemClock.elapsedRealtime())));
            } catch (IOException e) {
                e.printStackTrace();
            }
            List<Thread> threads = androidAppProcess.getThreads();
            ArrayList arrayList2 = new ArrayList(threads.size());
            Iterator<Thread> it = threads.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().name);
            }
            map.put("thread", arrayList2);
            Debug.MemoryInfo memoryInfo = androidAppProcess.getMemoryInfo(context);
            if (memoryInfo != null) {
                map.put("memory", getUnionMemInfo(memoryInfo));
            }
            arrayList.add(map);
        }
        contentBody.put(StageType.PROCESS, arrayList);
    }

    private void addSolibs() {
    }

    private void commit(Context context) {
        y3.a aVar = new y3.a(context, 1);
        j jVar = new j(URL_STARTUP_OFFLINE);
        jVar.d = "POST";
        jVar.g = "UTF-8";
        jVar.b = true;
        jVar.f = 3;
        jVar.addHeader(HttpUrlTransport.HEADER_CONTENT_TYPE, CONTENT_TYPE);
        ByteArrayEntry byteArrayEntry = new ByteArrayEntry(JSON.toJSONBytes(contentBody, new SerializerFeature[0]));
        byteArrayEntry.setContentType(CONTENT_TYPE);
        jVar.h = byteArrayEntry;
        try {
            if (aVar.f(jVar).getStatusCode() == 200) {
                Log.e(Startups.TAG, "[Startup][commit] success", new Object[0]);
            }
        } catch (Throwable th) {
            Log.e(Startups.TAG, "[Startup][commit] failed:", th);
        }
    }

    private static Map<String, String> getUnionMemInfo(Debug.MemoryInfo memoryInfo) {
        if (Build.VERSION.SDK_INT >= 23) {
            return memoryInfo.getMemoryStats();
        }
        HashMap map = new HashMap();
        map.put("summary.java-heap", Integer.toString(memoryInfo.dalvikPss));
        map.put("summary.native-heap", Integer.toString(memoryInfo.nativePss));
        map.put("summary.other", Integer.toString(memoryInfo.otherPss));
        map.put("summary.total-pss", Integer.toString(memoryInfo.getTotalPss()));
        map.put("summary.total-swap", Integer.toString(memoryInfo.getTotalSwappablePss()));
        return map;
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void addJank(int i, long j) {
        HashMap map = new HashMap(2);
        map.put("count", Integer.valueOf(i));
        map.put(CrashHianalyticsData.TIME, Long.valueOf(j));
        janks.add(map);
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void addStage(String str, ExecutionSummary executionSummary, Map<String, ExecutionSummary> map) {
        HashMap map2 = new HashMap(8);
        if (com.taobao.android.launcher.Constants.STAGE_MAIN_BOOT_FINISH.equals(str)) {
            contentBody.put("startup_duration", Long.valueOf(executionSummary.startTime - LaunchRuntimeProvider.getInstance().getLaunchRuntime().getStartTime()));
        }
        map2.put("stage_name", str);
        map2.put("stage_execution_start", Long.valueOf(executionSummary.startTime));
        map2.put("stage_execution_end", Long.valueOf(executionSummary.endTime));
        map2.put("stage_execution_duration", Long.valueOf(executionSummary.endTime - executionSummary.startTime));
        map2.put("stage_execution_node_count_total", Integer.valueOf(executionSummary.total));
        map2.put("stage_execution_node_count_executed", Integer.valueOf(executionSummary.executed));
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, ExecutionSummary> entry : map.entrySet()) {
            HashMap map3 = new HashMap(5);
            map3.put(AuthenticationTokenClaims.JSON_KEY_NAME, entry.getKey());
            ExecutionSummary value = entry.getValue();
            map3.put("start_time", Long.valueOf(value.startTime));
            map3.put("end_time", Long.valueOf(value.endTime));
            map3.put("duration", Long.valueOf(value.endTime - value.startTime));
            map3.put("is_main_thread", Boolean.valueOf(value.isMainThread));
            arrayList.add(map3);
        }
        map2.put("launchers", arrayList);
        stages.add(map2);
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void dump(Context context) {
        try {
            addSolibs();
            addIO();
        } catch (Throwable th) {
            Log.e(Startups.TAG, "dump error:", th);
        }
        try {
            addProcessesAndThreads(context);
            addOrange();
            addImages();
            addNetworks();
        } catch (Throwable th2) {
            Log.e(Startups.TAG, "dump error:", th2);
        }
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void start() {
        this.phenix.start();
        this.network.start();
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void submit(Context context) {
        Log.e(Startups.TAG, "[Startup][commit] start", new Object[0]);
        addGeneralInfo();
        addExtra();
        commit(context);
    }

    @Override // com.taobao.android.launcher.statistics.Startup
    public void teardown() {
        contentBody.clear();
        stages.clear();
        janks.clear();
        this.phenix.clear();
        this.network.clear();
    }
}
