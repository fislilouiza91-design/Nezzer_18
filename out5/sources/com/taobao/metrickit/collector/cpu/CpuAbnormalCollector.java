package com.taobao.metrickit.collector.cpu;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.AsyncCollectCallback;
import com.taobao.metrickit.collector.AsyncCollector;
import com.taobao.metrickit.context.Switcher;
import com.taobao.monitor.performance.cpu.CpuUsageTracker;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.tao.log.TLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuAbnormalCollector extends AsyncCollector<CpuAbnormalCollectResult> {
    private static final String TAG = "MetricKit.CpuAbnormalCollector";
    private final LinuxTaskTracker linuxTaskTracker;
    private final Handler targetRunningHandler;
    private boolean running = false;
    private final int pid = Process.myPid();

    public final class PeriodCollector implements Runnable {
        private final AsyncCollectCallback<CpuAbnormalCollectResult> collectCallback;
        private final long interval;
        private final List<WeakReference<Thread>> observed;
        private final CpuAbnormalCollectResult result;
        private int count = 0;
        private final long targetCount = Switcher.getLong(Switcher.CONFIG_CPU_ABNORMAL_STACK_COUNT, 5);
        Map<String, List<StackTraceElement[]>> stacks = new HashMap();

        public PeriodCollector(@NonNull long j, @NonNull List<WeakReference<Thread>> list, AsyncCollectCallback<CpuAbnormalCollectResult> asyncCollectCallback, CpuAbnormalCollectResult cpuAbnormalCollectResult) {
            this.interval = j;
            this.observed = list;
            this.collectCallback = asyncCollectCallback;
            this.result = cpuAbnormalCollectResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.targetCount > this.count + 1) {
                CpuAbnormalCollector.this.targetRunningHandler.postDelayed(this, this.interval);
            }
            this.count++;
            Iterator<WeakReference<Thread>> it = this.observed.iterator();
            while (it.hasNext()) {
                Thread thread = it.next().get();
                if (thread == null) {
                    it.remove();
                } else {
                    List<StackTraceElement[]> arrayList = this.stacks.get(thread.getName());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.stacks.put(thread.getName(), arrayList);
                    }
                    arrayList.add(thread.getStackTrace());
                }
            }
            if (this.targetCount == this.count) {
                this.collectCallback.onSuccess(new CpuAbnormalCollectResult(this.result, this.stacks));
                CpuAbnormalCollector.this.running = false;
            }
            if (this.observed.isEmpty()) {
                CpuAbnormalCollector.this.targetRunningHandler.removeCallbacks(this);
                this.collectCallback.onSuccess(new CpuAbnormalCollectResult(this.result, this.stacks));
                CpuAbnormalCollector.this.running = false;
            }
        }
    }

    public CpuAbnormalCollector(@NonNull Application application, @NonNull Handler handler) {
        this.targetRunningHandler = handler;
        this.linuxTaskTracker = new LinuxTaskTracker(application.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doAsyncCollect$6(List list, AsyncCollectCallback asyncCollectCallback, int i, Map map, long[] jArr, TaskStat taskStat) throws Throwable {
        boolean z;
        List<TaskStat> list2;
        int i2;
        long j;
        long[] cpuTime = CpuUsageTracker.getCpuTime();
        TaskStat taskStatOf = this.linuxTaskTracker.of();
        List<TaskStat> listOfAllThread = this.linuxTaskTracker.ofAllThread();
        List<TaskStat> listDiff = LinuxTaskTracker.diff((List<TaskStat>) list, listOfAllThread);
        Collections.sort(listDiff);
        List<TaskStat> listSubList = listDiff.subList(0, Math.min(listDiff.size(), (int) Switcher.getLong(Switcher.CONFIG_CPU_ABNORMAL_THREAD_COUNT, 3L)));
        try {
            ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
            if (threadGroup == null) {
                asyncCollectCallback.onFail("ThreadGroup get fail.");
                return;
            }
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            int iActiveCount = threadGroup.activeCount();
            Thread[] threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
            int iEnumerate = threadGroup.enumerate(threadArr);
            ArrayList arrayList = new ArrayList();
            StackTraceElement[] stackTrace = null;
            Thread thread = null;
            int i3 = 0;
            while (i3 < listSubList.size()) {
                String str = listSubList.get(i3).name;
                ArrayList arrayList2 = arrayList;
                long j2 = listSubList.get(i3).id;
                if (TextUtils.isEmpty(str)) {
                    list2 = listSubList;
                    i2 = iEnumerate;
                    arrayList = arrayList2;
                } else {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= iEnumerate) {
                            list2 = listSubList;
                            i2 = iEnumerate;
                            arrayList = arrayList2;
                        } else {
                            Thread thread2 = threadArr[i4];
                            if (thread2 == null) {
                                list2 = listSubList;
                                i2 = iEnumerate;
                                j = j2;
                            } else {
                                list2 = listSubList;
                                String name = thread2.getName();
                                if (TextUtils.isEmpty(name) || !name.startsWith(str)) {
                                    i2 = iEnumerate;
                                    j = j2;
                                    if (j == this.pid && thread2 == Looper.getMainLooper().getThread()) {
                                    }
                                } else {
                                    i2 = iEnumerate;
                                }
                                arrayList = arrayList2;
                                arrayList.add(new WeakReference(thread2));
                                if (thread2.isAlive() && (stackTrace == null || stackTrace.length == 0)) {
                                    stackTrace = thread2.getStackTrace();
                                    thread = thread2;
                                }
                            }
                            i4++;
                            arrayList2 = arrayList2;
                            listSubList = list2;
                            iEnumerate = i2;
                            j2 = j;
                        }
                    }
                }
                i3++;
                listSubList = list2;
                iEnumerate = i2;
            }
            CpuAbnormalCollectResult cpuAbnormalCollectResult = new CpuAbnormalCollectResult(i, map, jArr, cpuTime, taskStat, taskStatOf, list, listOfAllThread, stackTrace, thread);
            long j3 = Switcher.getLong(Switcher.CONFIG_CPU_ABNORMAL_STACK_INTERVAL, 500L);
            z = false;
            try {
                this.targetRunningHandler.postDelayed(new PeriodCollector(j3, arrayList, asyncCollectCallback, cpuAbnormalCollectResult), j3);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                TLog.loge(TAG, "Cpu abnormal collect error: ", e);
                asyncCollectCallback.onFail(e.getMessage());
                this.running = z;
            }
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector
    public void doAsyncCollect(final int i, @NonNull final Map<String, ?> map, @NonNull final AsyncCollectCallback<CpuAbnormalCollectResult> asyncCollectCallback) throws Throwable {
        if (this.running) {
            return;
        }
        this.running = true;
        final long[] cpuTime = CpuUsageTracker.getCpuTime();
        final TaskStat taskStatOf = this.linuxTaskTracker.of();
        final List<TaskStat> listOfAllThread = this.linuxTaskTracker.ofAllThread();
        this.targetRunningHandler.postDelayed(new Runnable() { // from class: com.taobao.metrickit.collector.cpu.a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.lambda$doAsyncCollect$6(listOfAllThread, asyncCollectCallback, i, map, cpuTime, taskStatOf);
            }
        }, Switcher.getLong(Switcher.CONFIG_CPU_ABNORMAL_WATCH_INTERVAL, 20000L));
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector
    public Handler getTargetCallbackThread() {
        return this.targetRunningHandler;
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector, com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }
}
