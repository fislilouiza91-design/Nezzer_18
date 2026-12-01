package com.taobao.android.launcher.statistics;

import android.content.Context;
import android.os.Build;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.entity.j;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.helper.ThreadPoolHelpers;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DAGRuntime {
    private static final String CONTENT_TPYE = "application/json";
    private static final String TAG = "DAGRuntime";
    private static final String URL_OFFLINE = "http://tmq-service.taobao.org/task_exec/reportPerformance";

    public static void commitPoints(final Context context) {
        LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.DAGRuntime.2
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Set<TaoTrace.Point>> map = TaoTrace.sCustomPoints;
                if (map != null) {
                    for (String str : map.keySet()) {
                        Set<TaoTrace.Point> set = TaoTrace.sCustomPoints.get(str);
                        StringBuilder sb = new StringBuilder();
                        int size = set.size();
                        long j = 0;
                        long j2 = 0;
                        long j3 = 0;
                        for (TaoTrace.Point point : set) {
                            if (point.isValid()) {
                                Locale locale = Locale.ENGLISH;
                                long j4 = j;
                                long j5 = j3;
                                sb.append(point.name + "#ExecutionSummary{startTime=" + point.startTime + ", endTime=" + point.endTime + ", duration=" + (point.endTime - point.startTime) + ", total=1, executed=1, isMainThread=0}[]");
                                sb.append("|");
                                j3 = point.startTime;
                                if (j5 <= j3 && j5 != j4) {
                                    j3 = j5;
                                }
                                long j6 = point.endTime;
                                if (j2 < j6) {
                                    j2 = j6;
                                }
                                j = j4;
                            }
                        }
                        DAGRuntime.report(context, str, ExecutionSummary.create(size, size, j3, j2), sb.toString());
                    }
                    TaoTrace.sCustomPoints.clear();
                }
            }
        });
    }

    public static boolean isCustomPointEnabled() {
        return TaoTrace.isSwitchOn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void report(Context context, String str, ExecutionSummary executionSummary, String str2) {
        y3.a aVar = new y3.a(context, 1);
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        j jVar = new j(URL_OFFLINE);
        jVar.d = "POST";
        jVar.g = "UTF-8";
        jVar.b = true;
        jVar.f = 3;
        jVar.addHeader(HttpUrlTransport.HEADER_CONTENT_TYPE, CONTENT_TPYE);
        HashMap map = new HashMap(4);
        HashMap map2 = new HashMap(20);
        map2.put("stage_name", str);
        map2.put("stage_execution_start", Long.valueOf(executionSummary.startTime));
        map2.put("stage_execution_end", Long.valueOf(executionSummary.endTime));
        map2.put("stage_execution_node_count_total", Integer.valueOf(executionSummary.total));
        map2.put("stage_execution_node_count_executed", Integer.valueOf(executionSummary.executed));
        map2.put("scene", TAG);
        map2.put("stage_summary", str2);
        map2.put("app_process", launchRuntime.getProcessName());
        map2.put("app_version", launchRuntime.getAppVersion());
        map2.put("app_device_model", Build.MODEL);
        map2.put("app_device_brand", Build.BRAND);
        map2.put("app_device_core_size", Integer.valueOf(ThreadPoolHelpers.poolSize(0.0d)));
        map2.put("app_device_score", Integer.valueOf(launchRuntime.getDeviceScore()));
        map2.put("app_status_is_full_new_install", Boolean.valueOf(launchRuntime.isFullNewInstall()));
        map2.put("app_status_is_first_launch", Boolean.valueOf(launchRuntime.isFirstLaunch()));
        map2.put("app_device_manufacturer", Build.MANUFACTURER);
        map2.put("app_device_os", "android");
        map2.put("app_package_debug", Boolean.valueOf(launchRuntime.isDebuggable()));
        map2.put("app_package_tag", launchRuntime.getPackageTag());
        map.put("data_type", "launch_stage_summary");
        map.put("data", map2);
        map.put("exec_id", Long.valueOf(launchRuntime.getStartTime()));
        ByteArrayEntry byteArrayEntry = new ByteArrayEntry(JSON.toJSONBytes(map, new SerializerFeature[0]));
        byteArrayEntry.setContentType(CONTENT_TPYE);
        jVar.h = byteArrayEntry;
        Log.e(TAG, "[stage:%s][getResponse] exec_id=%d", str, Long.valueOf(launchRuntime.getStartTime()));
        try {
            NetworkResponse networkResponseF = aVar.f(jVar);
            if (networkResponseF.getStatusCode() == 200) {
                Log.e(TAG, "[stage:%s][getResponse] id=%d", str, Long.valueOf(((JSONObject) JSON.parse(networkResponseF.getBytedata(), new Feature[0])).getJSONObject("resultData").getLongValue(ProtocolConst.KEY_ID)));
            }
        } catch (Throwable th) {
            Log.e(TAG, "[stage:%s][getResponse] failed:", str, th);
        }
    }

    public static void reportDAGStage(final Context context, final DAGStage<String, Void> dAGStage, final ExecutionSummary executionSummary) {
        LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.DAGRuntime.1
            @Override // java.lang.Runnable
            public void run() {
                DAGRuntime.reportDAGStageInternal(context, dAGStage, executionSummary);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportDAGStageInternal(Context context, DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
        StringBuilder sb = new StringBuilder();
        Startups.addStage(dAGStage.getName(), executionSummary, dAGStage.print(sb));
        report(context, dAGStage.getName(), executionSummary, sb.toString());
    }

    public static void reportPoint(String str, String str2, long j, long j2) {
        TaoTrace.duration(str, str2, j, j2);
    }
}
