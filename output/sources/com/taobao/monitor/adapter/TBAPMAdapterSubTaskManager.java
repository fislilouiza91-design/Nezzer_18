package com.taobao.monitor.adapter;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBAPMAdapterSubTaskManager {
    private static final String TAG = "TBAPMAdapterSubTaskManager";
    private static Map<String, SubTask> mPendingTasks = new HashMap();
    private static Map<String, IProcedure> sProcedureHashMap = new HashMap();
    private static boolean isPendingState = true;

    public static class SubTask {
        private long cpuEndTime;
        private long cpuStartTime;
        private long endTime;
        private boolean isMainThread;
        private long startTime;
        private String threadName;

        private SubTask() {
        }
    }

    private static void async(Runnable runnable) {
        ProcedureGlobal.instance().handler().post(runnable);
    }

    public static void onEndTask(String str) {
        onEndTaskReal(str, null, null);
    }

    private static void onEndTaskReal(final String str, final String str2, final Map<String, Object> map) {
        final long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        final long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        async(new Runnable() { // from class: com.taobao.monitor.adapter.TBAPMAdapterSubTaskManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (TBAPMAdapterSubTaskManager.isPendingState) {
                    if (TBAPMAdapterSubTaskManager.mPendingTasks.keySet().contains(str)) {
                        SubTask subTask = (SubTask) TBAPMAdapterSubTaskManager.mPendingTasks.get(str);
                        subTask.endTime = jCurrentTimeMillis;
                        subTask.cpuEndTime = jCurrentThreadTimeMillis;
                        return;
                    }
                    return;
                }
                IProcedure iProcedureCreateProcedure = (IProcedure) TBAPMAdapterSubTaskManager.sProcedureHashMap.get(str);
                SubTask subTask2 = (SubTask) TBAPMAdapterSubTaskManager.mPendingTasks.get(str);
                if (iProcedureCreateProcedure == null && subTask2 != null) {
                    ProcedureConfig procedureConfigBuild = new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(ProcedureManagerProxy.PROXY.getLauncherProcedure()).build();
                    iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(MMYYInputEditText.Separator + str, procedureConfigBuild);
                    iProcedureCreateProcedure.begin();
                    iProcedureCreateProcedure.stage("taskStart", subTask2.startTime);
                    iProcedureCreateProcedure.stage("cpuStartTime", subTask2.cpuStartTime);
                    iProcedureCreateProcedure.addProperty(AKConst.KEY_IS_MAIN, Boolean.valueOf(subTask2.isMainThread));
                    iProcedureCreateProcedure.addProperty(WidgetConstant.THREAD_NAME, subTask2.threadName);
                    TBAPMAdapterSubTaskManager.mPendingTasks.remove(str);
                }
                if (iProcedureCreateProcedure != null) {
                    iProcedureCreateProcedure.stage("taskEnd", jCurrentTimeMillis);
                    iProcedureCreateProcedure.stage("cpuEndTime", jCurrentThreadTimeMillis);
                    if (!TextUtils.isEmpty(str2)) {
                        iProcedureCreateProcedure.addProperty("errorType", str2);
                    }
                    Map map2 = map;
                    if (map2 != null && map2.size() > 0) {
                        try {
                            for (Map.Entry entry : map.entrySet()) {
                                String strValueOf = String.valueOf(entry.getKey());
                                if (!TextUtils.isEmpty(strValueOf)) {
                                    iProcedureCreateProcedure.addProperty(strValueOf, entry.getValue());
                                }
                            }
                        } catch (Throwable th2) {
                            DataLoggerUtils.log(TBAPMAdapterSubTaskManager.TAG, th2);
                        }
                    }
                    iProcedureCreateProcedure.end();
                    TBAPMAdapterSubTaskManager.sProcedureHashMap.remove(str);
                }
            }
        });
    }

    public static void onFailTask(String str, String str2, Map<String, Object> map) {
        onEndTaskReal(str, str2, map);
    }

    public static void onStartTask(final String str) {
        final long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        final long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        final String name = Thread.currentThread().getName();
        final boolean z12 = Thread.currentThread() == Looper.getMainLooper().getThread();
        async(new Runnable() { // from class: com.taobao.monitor.adapter.TBAPMAdapterSubTaskManager.1
            @Override // java.lang.Runnable
            public void run() {
                if (TBAPMAdapterSubTaskManager.isPendingState) {
                    if (TBAPMAdapterSubTaskManager.mPendingTasks.keySet().contains(str)) {
                        return;
                    }
                    SubTask subTask = new SubTask();
                    subTask.startTime = jCurrentTimeMillis;
                    subTask.cpuStartTime = jCurrentThreadTimeMillis;
                    subTask.isMainThread = z12;
                    subTask.threadName = name;
                    TBAPMAdapterSubTaskManager.mPendingTasks.put(str, subTask);
                    return;
                }
                ProcedureConfig procedureConfigBuild = new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(ProcedureManagerProxy.PROXY.getLauncherProcedure()).build();
                IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(MMYYInputEditText.Separator + str, procedureConfigBuild);
                TBAPMAdapterSubTaskManager.sProcedureHashMap.put(str, iProcedureCreateProcedure);
                iProcedureCreateProcedure.begin();
                iProcedureCreateProcedure.stage("taskStart", jCurrentTimeMillis);
                iProcedureCreateProcedure.stage("cpuStartTime", jCurrentThreadTimeMillis);
                iProcedureCreateProcedure.addProperty(WidgetConstant.THREAD_NAME, name);
                iProcedureCreateProcedure.addProperty(AKConst.KEY_IS_MAIN, Boolean.valueOf(z12));
            }
        });
    }

    public static void onSuccessTask(String str, Map<String, Object> map) {
        onEndTaskReal(str, null, map);
    }

    public static void transferPendingTasks() {
        async(new Runnable() { // from class: com.taobao.monitor.adapter.TBAPMAdapterSubTaskManager.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = TBAPMAdapterSubTaskManager.mPendingTasks.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    SubTask subTask = (SubTask) entry.getValue();
                    if (subTask.endTime != 0) {
                        ProcedureConfig procedureConfigBuild = new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(ProcedureManagerProxy.PROXY.getLauncherProcedure()).build();
                        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(MMYYInputEditText.Separator + str, procedureConfigBuild);
                        iProcedureCreateProcedure.begin();
                        iProcedureCreateProcedure.stage("taskStart", subTask.startTime);
                        iProcedureCreateProcedure.stage("cpuStartTime", subTask.cpuStartTime);
                        iProcedureCreateProcedure.addProperty(AKConst.KEY_IS_MAIN, Boolean.valueOf(subTask.isMainThread));
                        iProcedureCreateProcedure.addProperty(WidgetConstant.THREAD_NAME, subTask.threadName);
                        iProcedureCreateProcedure.stage("taskEnd", subTask.endTime);
                        iProcedureCreateProcedure.stage("cpuEndTime", subTask.cpuEndTime);
                        iProcedureCreateProcedure.end();
                        it.remove();
                    }
                }
                boolean unused = TBAPMAdapterSubTaskManager.isPendingState = false;
            }
        });
    }
}
