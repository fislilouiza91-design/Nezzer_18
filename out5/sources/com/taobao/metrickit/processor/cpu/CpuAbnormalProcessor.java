package com.taobao.metrickit.processor.cpu;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ha.bizerrorreporter.module.AggregationType;
import com.aliexpress.module.myae.profile.b;
import com.taobao.metrickit.collector.cpu.CpuAbnormalCollectResult;
import com.taobao.metrickit.collector.cpu.CpuAbnormalCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.IEventFilter;
import com.taobao.metrickit.processor.MetricProcessor;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.tao.log.TLog;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xk.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuAbnormalProcessor extends MetricProcessor<CpuAbnormalCollector, CpuAbnormalCollectResult> {
    private static final String TAG = "MetricKit.CpuAbnormalProcessor";
    private long lastAbnormalTime;

    public CpuAbnormalProcessor(@NonNull MetricContext metricContext, @Nullable IDomainStorage iDomainStorage, @NonNull CpuAbnormalCollector cpuAbnormalCollector) {
        super(metricContext, iDomainStorage, cpuAbnormalCollector);
    }

    private float computeThreadLoadRate(long j, TaskStat taskStat, TaskStat taskStat2) {
        long j2 = ((taskStat2.stime + taskStat2.utime) - taskStat.stime) - taskStat.utime;
        if (j <= 0) {
            return 0.0f;
        }
        return (((1000.0f / LinuxTaskTracker.getJiffyHz()) * j2) * 1.0f) / j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getEventFilter$5(int i, Map map) {
        long j = ParseUtil.parseLong(map.get("time"), 0L);
        long j2 = j - this.lastAbnormalTime;
        this.lastAbnormalTime = j;
        return j2 > 300000;
    }

    private String otherStack(Map<String, List<StackTraceElement[]>> map) {
        StringBuilder sb = new StringBuilder();
        boolean zIsEmpty = map.isEmpty();
        if (zIsEmpty) {
            sb.append("\n------stack------\n");
        }
        for (Map.Entry<String, List<StackTraceElement[]>> entry : map.entrySet()) {
            List<StackTraceElement[]> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                sb.append("thread=");
                sb.append(entry.getKey());
                sb.append("\n");
                Iterator<StackTraceElement[]> it = value.iterator();
                while (it.hasNext()) {
                    sb.append(toThrowString(toThrowable(it.next())));
                    sb.append("\n");
                }
            }
        }
        if (zIsEmpty) {
            sb.append("------stack------\n");
        }
        return sb.toString();
    }

    private String toArg3(CpuAbnormalCollectResult cpuAbnormalCollectResult) {
        if (!cpuAbnormalCollectResult.canComputeLoadRate()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("\n");
        long j = cpuAbnormalCollectResult.totalCost();
        List<TaskStat> listDiff = LinuxTaskTracker.diff(cpuAbnormalCollectResult.getBeforeAllThreadStats(), cpuAbnormalCollectResult.getAfterAllThreadStats());
        Collections.sort(listDiff);
        for (TaskStat taskStat : listDiff.subList(0, Math.min(listDiff.size(), 20))) {
            for (TaskStat taskStat2 : cpuAbnormalCollectResult.getBeforeAllThreadStats()) {
                if (taskStat.id == taskStat2.id) {
                    sb.append("id=");
                    sb.append(taskStat.id);
                    sb.append(" name=");
                    sb.append(taskStat.name);
                    sb.append(" threadLoadRate=");
                    sb.append(computeThreadLoadRate(j, taskStat2, taskStat));
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    private Map<String, Object> toArgs(CpuAbnormalCollectResult cpuAbnormalCollectResult) {
        HashMap map = new HashMap();
        float eventFloatData = cpuAbnormalCollectResult.getEventFloatData("processLoadRate", -1.0f);
        map.put("beforeType", cpuAbnormalCollectResult.getEventStringData("type"));
        map.put("processLoadRateCollectingBefore", String.valueOf(eventFloatData));
        map.put("processLoadRateCollectingAfter", String.valueOf(cpuAbnormalCollectResult.getProcessLoadRate()));
        map.put("eventType", EventCenter.event2Str(cpuAbnormalCollectResult.getEventType()));
        map.put("eventTime", String.valueOf(cpuAbnormalCollectResult.getEventLongData("time", -1L)));
        map.put("currActivityName", getMetricContext().getCurrActivityName());
        map.put("schemaUrl", getMetricContext().getSchemaUrl());
        return map;
    }

    private String toThrowString(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private Throwable toThrowable(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return null;
        }
        Throwable th = new Throwable();
        th.setStackTrace(stackTraceElementArr);
        return th;
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    @Nullable
    public IEventFilter getEventFilter() {
        return new b(this);
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[]{80, 54};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull CpuAbnormalCollectResult cpuAbnormalCollectResult) {
        if (cpuAbnormalCollectResult.getStackTraces().size() <= 0) {
            return;
        }
        a aVar = new a();
        aVar.a = "MetricKit_CPU_Exception";
        aVar.b = AggregationType.STACK;
        aVar.c = aVar.a + SystemClock.uptimeMillis();
        aVar.k = toThrowable(cpuAbnormalCollectResult.getKeyStackTraces());
        aVar.l = cpuAbnormalCollectResult.getMainCauseThread();
        aVar.e = "1.0.1";
        aVar.f = otherStack(cpuAbnormalCollectResult.getStackTraces());
        aVar.h = toArg3(cpuAbnormalCollectResult);
        aVar.i = toArgs(cpuAbnormalCollectResult);
        wk.b.a().b(getMetricContext().getApplication(), aVar);
        StringBuilder sb = new StringBuilder();
        Throwable th = aVar.k;
        sb.append(th == null ? null : toThrowString(th));
        sb.append("\n");
        sb.append(aVar.f);
        sb.append("\n");
        sb.append(aVar.g);
        sb.append("\n\n");
        sb.append(aVar.h);
        TLog.loge(TAG, sb.toString());
    }
}
