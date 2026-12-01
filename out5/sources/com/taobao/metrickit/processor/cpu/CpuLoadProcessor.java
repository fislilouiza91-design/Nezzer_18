package com.taobao.metrickit.processor.cpu;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.metrickit.collector.cpu.CpuUsageCollectResult;
import com.taobao.metrickit.collector.cpu.CpuUsageCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.PeriodMetricProcessor;
import com.taobao.metrickit.utils.LruListCache;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.tao.log.TLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuLoadProcessor extends PeriodMetricProcessor<CpuUsageCollector, CpuUsageCollectResult> {
    private static final String TAG = "MetricKit.CpuLoadMetric";
    private final LruListCache<CpuUsageCollectResult> cache;
    int count;
    private boolean isFirstProcess;

    public CpuLoadProcessor(@NonNull MetricContext metricContext, @NonNull IDomainStorage iDomainStorage, @NonNull CpuUsageCollector cpuUsageCollector) {
        super(metricContext, iDomainStorage, cpuUsageCollector);
        int i = (int) (Switcher.getLong(Switcher.CONFIG_FG_CPU_ABNORMAL_INTERVAL, 180L) / Switcher.getLong(Switcher.CONFIG_FG_CPU_COLLECT_INTERVAL, 10L));
        this.count = i;
        this.cache = new LruListCache<>(Math.max(i, 1));
        this.isFirstProcess = true;
    }

    private void checkAbnormalLoad(int i, float f) {
        if (f > 0.5d) {
            HashMap map = new HashMap();
            map.put("time", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("processLoadRate", Float.valueOf(f));
            map.put("type", i == 0 ? "fg3minOver50" : "bg1minOver50");
            EventCenter.getInstance().of(this).dispatchEvent(80, map);
            getStorage().getEditor().incrementInt(i == 0 ? "fgProcessLoadAbnormalCount" : "bgProcessLoadAbnormalCount");
        }
    }

    private void checkAbnormalLoadWithThreshold(@NonNull String str, @Nullable CpuUsageCollectResult cpuUsageCollectResult, @NonNull CpuUsageCollectResult cpuUsageCollectResult2, float f) {
        float fComputeProcessLoadRate = computeProcessLoadRate(cpuUsageCollectResult, cpuUsageCollectResult2);
        if (fComputeProcessLoadRate > f) {
            HashMap map = new HashMap();
            map.put("time", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("processLoadRate", Float.valueOf(fComputeProcessLoadRate));
            map.put("type", str);
            EventCenter.getInstance().of(this).dispatchEvent(80, map);
            getStorage().getSubDomain(str).getEditor().incrementInt("processLoadAbnormalCount");
        }
    }

    private float computeAccumulatedProcessLoadRate(boolean z, float f, CpuUsageCollectResult cpuUsageCollectResult) {
        if (!z || this.cache.size() == this.cache.getCapacity()) {
            return z ? computeProcessLoadRate(this.cache.getLast(), cpuUsageCollectResult) : f;
        }
        return 0.0f;
    }

    private float computeCpuLoadRate(CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult == null || !cpuUsageCollectResult.isValidStat() || !cpuUsageCollectResult2.isValidStat()) {
            return 0.0f;
        }
        long idleCpuTime = cpuUsageCollectResult2.getIdleCpuTime() - cpuUsageCollectResult.getIdleCpuTime();
        long totalCpuTime = cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime();
        if (totalCpuTime <= 0) {
            return 0.0f;
        }
        return ((totalCpuTime - idleCpuTime) * 1.0f) / totalCpuTime;
    }

    private float computeMainThreadLoadRate(CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult == null || !cpuUsageCollectResult.isValidStat() || !cpuUsageCollectResult2.isValidStat()) {
            return 0.0f;
        }
        long totalCpuTime = cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime();
        long j = ((cpuUsageCollectResult2.getMainThreadStat().stime + cpuUsageCollectResult2.getMainThreadStat().utime) - cpuUsageCollectResult.getMainThreadStat().stime) - cpuUsageCollectResult.getMainThreadStat().utime;
        if (totalCpuTime <= 0) {
            return 0.0f;
        }
        return (((1000.0f / LinuxTaskTracker.getJiffyHz()) * j) * 1.0f) / totalCpuTime;
    }

    private Map<String, Float> computeOtherThreadLoadRate(CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult == null || !cpuUsageCollectResult.isValidStat() || !cpuUsageCollectResult2.isValidStat()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        long totalCpuTime = cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime();
        for (Map.Entry<String, TaskStat> entry : cpuUsageCollectResult2.getMonitorTasks().entrySet()) {
            TaskStat taskStat = cpuUsageCollectResult.getMonitorTasks().get(entry.getKey());
            TaskStat value = entry.getValue();
            if (taskStat != null && value != null) {
                map.put(entry.getKey(), Float.valueOf(totalCpuTime <= 0 ? 0.0f : cpuUsageCollectResult.getCpuNum() * (((1000.0f / LinuxTaskTracker.getJiffyHz()) * (((cpuUsageCollectResult2.getMainThreadStat().stime + cpuUsageCollectResult2.getMainThreadStat().utime) - cpuUsageCollectResult.getMainThreadStat().stime) - cpuUsageCollectResult.getMainThreadStat().utime)) / totalCpuTime)));
            }
        }
        return map;
    }

    private float computeProcessLoadRate(CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult == null || !cpuUsageCollectResult.isValidStat() || !cpuUsageCollectResult2.isValidStat()) {
            return 0.0f;
        }
        long totalCpuTime = cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime();
        long j = ((cpuUsageCollectResult2.getProcessStat().stime + cpuUsageCollectResult2.getProcessStat().utime) - cpuUsageCollectResult.getProcessStat().stime) - cpuUsageCollectResult.getProcessStat().utime;
        if (totalCpuTime <= 0) {
            return 0.0f;
        }
        return (((1000.0f / LinuxTaskTracker.getJiffyHz()) * j) * 1.0f) / totalCpuTime;
    }

    private void dispatchCpuLoad(@NonNull CpuUsageCollectResult cpuUsageCollectResult, float f, float f2, float f3) {
        HashMap map = new HashMap();
        map.put("dispatchNanos", Long.valueOf(System.nanoTime()));
        map.put("wholeCpuLoadRate", Float.valueOf(f));
        map.put("processLoadRate", Float.valueOf(f2));
        map.put("mainThreadLoadRate", Float.valueOf(f3));
        TaskStat mainThreadStat = cpuUsageCollectResult.getMainThreadStat();
        TaskStat processStat = cpuUsageCollectResult.getProcessStat();
        if (mainThreadStat != null && processStat != null) {
            map.put("mainThreadSTime", Long.valueOf(mainThreadStat.stime));
            map.put("mainThreadUTime", Long.valueOf(mainThreadStat.utime));
            map.put("totalCpuTime", Long.valueOf(cpuUsageCollectResult.getTotalCpuTime()));
            map.put("processSTime", Long.valueOf(processStat.stime));
            map.put("processUTime", Long.valueOf(processStat.utime));
        }
        EventCenter.getInstance().of(this).dispatchEvent(81, map);
    }

    private void doDiff(@Nullable CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult != null && cpuUsageCollectResult.isValidStat() && cpuUsageCollectResult2.isValidStat()) {
            LinuxTaskTracker.diff(cpuUsageCollectResult.getProcessStat(), cpuUsageCollectResult2.getProcessStat());
            LinuxTaskTracker.diff(cpuUsageCollectResult.getMainThreadStat(), cpuUsageCollectResult2.getMainThreadStat());
        }
    }

    private boolean isFgData(CpuUsageCollectResult cpuUsageCollectResult, CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult != null && cpuUsageCollectResult.getEventType() == cpuUsageCollectResult2.getEventType() && cpuUsageCollectResult2.getEventType() == 0) {
            return true;
        }
        if ((cpuUsageCollectResult != null && cpuUsageCollectResult.getEventType() == cpuUsageCollectResult2.getEventType() && cpuUsageCollectResult2.getEventType() == 1) || cpuUsageCollectResult2.getEventType() == 0) {
            return false;
        }
        cpuUsageCollectResult2.getEventType();
        return true;
    }

    private void logCpuUsage(CpuUsageCollectResult cpuUsageCollectResult, float f, float f2, float f3, Map<String, Float> map) {
        if (cpuUsageCollectResult.isValidStat() && f > 0.0f && f2 > 0.0f && f3 > 0.0f) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventType", cpuUsageCollectResult.getEventType());
                jSONObject.put("optType", cpuUsageCollectResult.getTypedOperation().getType());
                jSONObject.put("jiffyHz", cpuUsageCollectResult.getJiffyHz());
                jSONObject.put("cpuLoadRate", String.format("%.2f", Float.valueOf(f * 100.0f)).concat("%"));
                jSONObject.put("processLoadRate", String.format("%.2f", Float.valueOf(f2 * 100.0f)).concat("%"));
                jSONObject.put("mainThreadLoadRate", String.format("%.2f", Float.valueOf(100.0f * f3)).concat("%"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("stat", cpuUsageCollectResult.getProcessStat().stat);
                jSONObject2.put("utime", cpuUsageCollectResult.getProcessStat().utime);
                jSONObject2.put("stime", cpuUsageCollectResult.getProcessStat().stime);
                jSONObject2.put("cutime", cpuUsageCollectResult.getProcessStat().cutime);
                jSONObject2.put("cstime", cpuUsageCollectResult.getProcessStat().cstime);
                jSONObject2.put("diffJiffy", cpuUsageCollectResult.getProcessStat().diffJiffy);
                jSONObject.put("processStat", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("stat", cpuUsageCollectResult.getMainThreadStat().stat);
                jSONObject3.put("utime", cpuUsageCollectResult.getMainThreadStat().utime);
                jSONObject3.put("stime", cpuUsageCollectResult.getMainThreadStat().stime);
                jSONObject3.put("cutime", cpuUsageCollectResult.getMainThreadStat().cutime);
                jSONObject3.put("cstime", cpuUsageCollectResult.getMainThreadStat().cstime);
                jSONObject3.put("diffJiffy", cpuUsageCollectResult.getMainThreadStat().diffJiffy);
                jSONObject.put("mainThreadStat", jSONObject3);
                jSONObject.put("threads", new JSONObject(map));
                TLog.loge(TAG, jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private void recordCpuHz(CpuUsageCollectResult cpuUsageCollectResult) {
        IDomainStorage.Editor editor = getStorage().getEditor();
        long jiffyHz = cpuUsageCollectResult.getJiffyHz();
        if (!this.isFirstProcess || jiffyHz <= 0) {
            return;
        }
        editor.putLong("CPUJiffyHz", jiffyHz);
        this.isFirstProcess = false;
    }

    private void recordCumulativeData(boolean z, CpuUsageCollectResult cpuUsageCollectResult, @NonNull CpuUsageCollectResult cpuUsageCollectResult2) {
        if (cpuUsageCollectResult2.getProcessStat() != null) {
            getStorage().getEditor().putLong("cumulativeCPUProcessJiffy", cpuUsageCollectResult2.getProcessStat().getJiffies());
        }
        if (cpuUsageCollectResult2.getMainThreadStat() != null) {
            getStorage().getEditor().putLong("cumulativeCPUMainThreadJiffy", cpuUsageCollectResult2.getMainThreadStat().getJiffies());
        }
        if (cpuUsageCollectResult2.getProcessStat() != null && cpuUsageCollectResult != null && cpuUsageCollectResult.getProcessStat() != null) {
            getStorage().getEditor().incrementLong(z ? "cumulativeCPUForegroundProcessJiffy" : "cumulativeCPUBackgroundProcessJiffy", cpuUsageCollectResult2.getProcessStat().getJiffies() - cpuUsageCollectResult.getProcessStat().getJiffies()).incrementLong(z ? "cumulativeCPUForegroundAllocationMs" : "cumulativeCPUBackgroundAllocationMs", cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime());
        }
        getStorage().getEditor().putLong("lastRecordTime", SystemClock.uptimeMillis());
        boolean zIsSkippedScroll = cpuUsageCollectResult2.getTypedOperation().isSkippedScroll(getRepeatInterval(cpuUsageCollectResult2.getEventType()) * 1000);
        if (cpuUsageCollectResult2.getProcessStat() != null && cpuUsageCollectResult != null && cpuUsageCollectResult.getProcessStat() != null && !zIsSkippedScroll) {
            long jiffies = cpuUsageCollectResult2.getProcessStat().getJiffies() - cpuUsageCollectResult.getProcessStat().getJiffies();
            long totalCpuTime = cpuUsageCollectResult2.getTotalCpuTime() - cpuUsageCollectResult.getTotalCpuTime();
            getStorage().getSubDomain(cpuUsageCollectResult2.getTypedOperation().getType()).getEditor().incrementLong("cumulativeCPUProcessJiffy", jiffies).incrementLong("cumulativeCPUAllocationMs", totalCpuTime);
            getStorage().getSubDomain(cpuUsageCollectResult2.getTypedOperation().getType()).getSubDomain(cpuUsageCollectResult2.getTypedOperation().getPageName()).getEditor().incrementLong("cumulativeCPUProcessJiffy", jiffies).incrementLong("cumulativeCPUAllocationMs", totalCpuTime);
        }
        if (zIsSkippedScroll) {
            TLog.loge(TAG, "isSkippedScroll=true");
        }
    }

    private void recordHighLoad(float f) {
        if (f > 0.8d) {
            getStorage().getEditor().incrementInt("highProcessLoadCount");
        }
    }

    private void recordOuterThreadHighLoad(Map<String, Float> map) {
        IDomainStorage.Editor editor = getStorage().getSubDomain("highLoadThreads").getEditor();
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null && entry.getValue().floatValue() >= 0.5d) {
                editor.incrementInt(entry.getKey());
            }
        }
    }

    private void recordOuterThreadLoad(Map<String, Float> map) {
        IDomainStorage.Editor editor = getStorage().getSubDomain("threads").getEditor();
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                editor.addElement(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public long getRepeatInterval(int i) {
        return i == 1 ? Switcher.getLong(Switcher.CONFIG_BG_CPU_COLLECT_INTERVAL, 60L) : Switcher.getLong(Switcher.CONFIG_FG_CPU_COLLECT_INTERVAL, 10L);
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public TimeUnit getRepeatIntervalTimeUnit() {
        return TimeUnit.SECONDS;
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public int[] getStartPeriodEvents() {
        return new int[]{0, 1};
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public int[] getStopPeriodEvents() {
        return new int[]{1, 0};
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public void onStopPeriod() {
        super.onStopPeriod();
        this.cache.clear();
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull CpuUsageCollectResult cpuUsageCollectResult) {
        if (cpuUsageCollectResult.getTotalCpuTime() == 0) {
            return;
        }
        recordCpuHz(cpuUsageCollectResult);
        CpuUsageCollectResult first = this.cache.getFirst();
        doDiff(first, cpuUsageCollectResult);
        float fComputeCpuLoadRate = computeCpuLoadRate(first, cpuUsageCollectResult);
        float fComputeProcessLoadRate = computeProcessLoadRate(first, cpuUsageCollectResult);
        float fComputeMainThreadLoadRate = computeMainThreadLoadRate(first, cpuUsageCollectResult);
        Map<String, Float> mapComputeOtherThreadLoadRate = computeOtherThreadLoadRate(first, cpuUsageCollectResult);
        recordHighLoad(fComputeProcessLoadRate);
        boolean zIsFgData = isFgData(this.cache.getFirst(), cpuUsageCollectResult);
        recordCumulativeData(zIsFgData, first, cpuUsageCollectResult);
        recordOuterThreadLoad(mapComputeOtherThreadLoadRate);
        recordOuterThreadHighLoad(mapComputeOtherThreadLoadRate);
        logCpuUsage(cpuUsageCollectResult, fComputeCpuLoadRate, fComputeProcessLoadRate, fComputeMainThreadLoadRate, mapComputeOtherThreadLoadRate);
        dispatchCpuLoad(cpuUsageCollectResult, fComputeCpuLoadRate, fComputeProcessLoadRate, fComputeMainThreadLoadRate);
        checkAbnormalLoad(cpuUsageCollectResult.getEventType(), computeAccumulatedProcessLoadRate(zIsFgData, fComputeProcessLoadRate, cpuUsageCollectResult));
        if (zIsFgData) {
            checkAbnormalLoadWithThreshold("50sOver80", this.cache.get(4), cpuUsageCollectResult, 0.8f);
            checkAbnormalLoadWithThreshold("90sOver50", this.cache.get(8), cpuUsageCollectResult, 0.5f);
        }
        this.cache.put(cpuUsageCollectResult);
        if (getStorage().getEditor().hasChanged()) {
            getStorage().getEditor().commit();
        }
    }
}
