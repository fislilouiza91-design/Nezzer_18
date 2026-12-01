package com.taobao.metrickit.processor.stack;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ha.bizerrorreporter.module.AggregationType;
import com.taobao.metrickit.collector.blockstack.BlockStackCollectResult;
import com.taobao.metrickit.collector.blockstack.BlockStackCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.MetricThreadContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.processor.BatchingMetricProcessor;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.tao.log.TLog;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.android.agoo.honor.BuildConfig;
import wk.b;
import xk.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BlockStackProcessor extends BatchingMetricProcessor<BlockStackCollector, BlockStackCollectResult> {
    private static final Set<String> PATH_KEYWORDS;
    private static final String TAG = "MetricKit.BlockStackProcessor";

    static {
        HashSet hashSet = new HashSet();
        PATH_KEYWORDS = hashSet;
        hashSet.add("tmall");
        hashSet.add("cainiao");
        hashSet.add("mtop");
        hashSet.add("com.taobao");
        hashSet.add("com.etao");
        hashSet.add("com.uc.");
        hashSet.add("com.ali");
        hashSet.add("me.ele");
        hashSet.add("com.ut");
        hashSet.add("anet.");
        hashSet.add("anetwork.");
    }

    public BlockStackProcessor(@NonNull MetricContext metricContext, @NonNull BlockStackCollector blockStackCollector) {
        super(metricContext, null, blockStackCollector);
    }

    public static void addPathKeyWords(String str) {
        PATH_KEYWORDS.add(str);
    }

    public static void clearPathKeyWords() {
        PATH_KEYWORDS.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doProcessSingle, reason: merged with bridge method [inline-methods] */
    public a lambda$doBatchingProcess$9(Map<String, ?> map, @NonNull BlockStackCollectResult blockStackCollectResult) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        long triggerDuration = BlockStackCollector.getTriggerDuration();
        Throwable th = new Throwable(a50.a.d(new StringBuilder("The Second Dump Point Difference Stack("), BlockStackCollector.getObserverDuration() + triggerDuration, "ms)"), new Throwable("The First Dump Point Difference Stack(" + triggerDuration + "ms)"));
        StackTraceElement[] stackTraceElementArrDoStackTraceDiff = doStackTraceDiff(blockStackCollectResult.getFirstStackTrace(), blockStackCollectResult.getSecondStackTrace(), th);
        TLog.loge(TAG, "ReportId", blockStackCollectResult.getReportId(), "doStackTraceDiff", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis2), String.valueOf(stackTraceElementArrDoStackTraceDiff == null));
        if (stackTraceElementArrDoStackTraceDiff == null) {
            return null;
        }
        TLog.loge(TAG, "ReportId", blockStackCollectResult.getReportId(), "\n卡顿堆栈公共部分\n", stackTrace2Str(stackTraceElementArrDoStackTraceDiff), "两次卡顿堆栈dump差异部分\n", throwable2Str(th));
        a aVar = new a();
        aVar.a = "HA_MAIN_THREAD_BLOCK";
        aVar.b = AggregationType.STACK;
        aVar.c = aVar.a + SystemClock.uptimeMillis();
        aVar.l = null;
        aVar.e = BuildConfig.VERSION_NAME;
        Throwable th2 = new Throwable("Main thread timeout.");
        th2.setStackTrace(stackTraceElementArrDoStackTraceDiff);
        aVar.k = th2;
        aVar.f = throwable2Str(th);
        aVar.g = doTaskStatDiff(blockStackCollectResult);
        aVar.h = blockStackCollectResult.getLastFrameMetrics();
        TaskStat taskStatDiff = LinuxTaskTracker.diff(blockStackCollectResult.getFirstProcessStat(), blockStackCollectResult.getSecondProcessStat());
        TaskStat taskStatDiff2 = LinuxTaskTracker.diff(blockStackCollectResult.getFirstMainThreadStat(), blockStackCollectResult.getSecondMainThreadStat());
        HashMap map2 = new HashMap();
        aVar.i = map2;
        map2.put("CollectType", "ApmDeltaCollection");
        map2.put("frameTimeNanos", Long.valueOf(blockStackCollectResult.getFrameTimeNanos()));
        map2.put("pageName", getStrFromMap(map, "activity"));
        map2.put("firstCollectTimeNanos", Long.valueOf(blockStackCollectResult.getFirstCollectTimeNanos()));
        map2.put("secondCollectTimeNanos", Long.valueOf(blockStackCollectResult.getSecondCollectTimeNanos()));
        map2.put("firstProcessStat", blockStackCollectResult.getFirstProcessStatString());
        map2.put("secondProcessStat", blockStackCollectResult.getSecondProcessStatString());
        map2.put("firstMainThreadStat", blockStackCollectResult.getFirstMainThreadStatString());
        map2.put("secondMainThreadStat", blockStackCollectResult.getSecondMainThreadStatString());
        map2.put("processDiff", Long.valueOf(taskStatDiff.diffJiffy));
        map2.put("mainThreadDiff", Long.valueOf(taskStatDiff2.diffJiffy));
        map2.put("topActivity", getMetricContext().getCurrActivityName());
        map2.put("topFragment", getMetricContext().getCurrFragmentName());
        map2.put("schemaUrl", getMetricContext().getSchemaUrl());
        map2.put("scrollHitchRate", map.get("scrollHitchRate"));
        Map<String, Object> args = blockStackCollectResult.getArgs();
        if (args != null && !args.isEmpty()) {
            map2.putAll(args);
        }
        TLog.logi(TAG, "exceptionArgs", map2.toString());
        b.a().b(getMetricContext().getApplication(), aVar);
        processCollectingStage("blockStackUpload", null);
        TLog.loge(TAG, "BlockReport run: ", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis), String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
        return aVar;
    }

    private StackTraceElement[] doStackTraceDiff(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2, @NonNull Throwable th) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0 || stackTraceElementArr2 == null || stackTraceElementArr2.length == 0) {
            th.setStackTrace(new StackTraceElement[0]);
            if (th.getCause() != null) {
                th.getCause().setStackTrace(new StackTraceElement[0]);
            }
            return null;
        }
        boolean z = !Switcher.isSwitchOn(Switcher.SWITCH_BLOCK_STACK_DETECT_KEYWORDS);
        int length = stackTraceElementArr.length - 1;
        int i = -1;
        int i2 = -1;
        for (int length2 = stackTraceElementArr2.length - 1; length >= 0 && length2 >= 0; length2--) {
            StackTraceElement stackTraceElement = stackTraceElementArr[length];
            if (!stackTraceElement.equals(stackTraceElementArr2[length2])) {
                i = length + 1;
                i2 = length2 + 1;
                break;
            }
            if (stackTraceElement.getClassName().startsWith("tb.")) {
                if (length != 0 && length2 != 0) {
                    z = true;
                    break;
                }
                z = true;
                i = 0;
                i2 = 0;
                break;
            }
            Iterator<String> it = PATH_KEYWORDS.iterator();
            while (it.hasNext()) {
                if (stackTraceElement.getClassName().contains(it.next())) {
                    if (length != 0 && length2 != 0) {
                        z = true;
                        break;
                    }
                    z = true;
                    i = 0;
                    i2 = 0;
                    break;
                }
            }
            length--;
        }
        if (z && i >= 0 && i <= stackTraceElementArr.length - 1 && i2 <= stackTraceElementArr2.length - 1) {
            th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr2, 0, i2));
            th.getCause().setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr, 0, i));
            return (StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr, i, stackTraceElementArr.length);
        }
        th.setStackTrace(new StackTraceElement[0]);
        if (th.getCause() != null) {
            th.getCause().setStackTrace(new StackTraceElement[0]);
        }
        return null;
    }

    private String doTaskStatDiff(@NonNull BlockStackCollectResult blockStackCollectResult) {
        if (blockStackCollectResult.getFirstThreadStats() != null && blockStackCollectResult.getSecondThreadStats() != null) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            for (TaskStat taskStat : blockStackCollectResult.getFirstThreadStats()) {
                LinuxTaskTracker.parse(taskStat, taskStat.origin, taskStat.bufferSize);
            }
            for (TaskStat taskStat2 : blockStackCollectResult.getSecondThreadStats()) {
                LinuxTaskTracker.parse(taskStat2, taskStat2.origin, taskStat2.bufferSize);
            }
            TaskStat taskStatDiff = LinuxTaskTracker.diff(blockStackCollectResult.getFirstProcessStat(), blockStackCollectResult.getSecondProcessStat());
            TaskStat taskStatDiff2 = LinuxTaskTracker.diff(blockStackCollectResult.getFirstMainThreadStat(), blockStackCollectResult.getSecondMainThreadStat());
            List<TaskStat> listDiff = LinuxTaskTracker.diff(blockStackCollectResult.getFirstThreadStats(), blockStackCollectResult.getSecondThreadStats());
            if (taskStatDiff != null && listDiff != null) {
                Collections.sort(listDiff);
                StringBuilder sb = new StringBuilder("+ --------------------------------------------------------------------------------------------\n| process :\n|   -> pid=");
                sb.append(blockStackCollectResult.getFirstProcessStat().id);
                sb.append("\treportId=");
                sb.append(blockStackCollectResult.getReportId());
                sb.append("\tProcessDiff(jiffies)=");
                sb.append(taskStatDiff.diffJiffy);
                sb.append("\tMainThreadDiff(jiffies)=");
                sb.append(taskStatDiff2.diffJiffy);
                sb.append("\n+ --------------------------------------------------------------------------------------------\n| threads :\n");
                for (TaskStat taskStat3 : listDiff.subList(0, Math.min(listDiff.size(), 8))) {
                    sb.append("|   -> (");
                    sb.append(taskStat3.newAddFlag ? "+" : "~");
                    sb.append("/");
                    sb.append(taskStat3.stat);
                    sb.append(")");
                    sb.append(taskStat3.name);
                    sb.append("(");
                    sb.append(taskStat3.id);
                    sb.append(")\t");
                    sb.append(taskStat3.diffJiffy);
                    sb.append(" jiffies\n");
                }
                String string = sb.toString();
                TLog.loge(TAG, string);
                TLog.loge(TAG, "doTaskStatDiff", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                return string;
            }
        }
        return null;
    }

    private String getMainThreadStat(long j, List<TaskStat> list) {
        if (list == null) {
            return null;
        }
        for (TaskStat taskStat : list) {
            if (j == taskStat.id) {
                return new String(taskStat.origin);
            }
        }
        return null;
    }

    private static String getStrFromMap(Map<String, ?> map, String str) {
        if (map != null && !TextUtils.isEmpty(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    private String stackTrace2Str(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append("\n");
        }
        return sb.toString();
    }

    private String throwable2Str(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // com.taobao.metrickit.processor.BatchingMetricProcessor
    public void doBatchingProcess(int i, final Map<String, ?> map, @NonNull List<BlockStackCollectResult> list) {
        for (final BlockStackCollectResult blockStackCollectResult : list) {
            blockStackCollectResult.setLastFrameMetrics(getStrFromMap(map, "blockFrameMetrics"));
            MetricThreadContext.getInstance().getExecutor().execute(new Runnable() { // from class: zr1.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$doBatchingProcess$9(map, blockStackCollectResult);
                }
            });
        }
    }

    @Override // com.taobao.metrickit.processor.BatchingMetricProcessor
    public int[] getBatchingEvents() {
        return new int[]{12};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[]{9, 10};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void processCollectingStage(String str, @Nullable Map<String, Object> map) {
        getMetricContext().getDefaultInnerHandler().post(new BlockStackUTReportRunnable(str, map));
    }
}
