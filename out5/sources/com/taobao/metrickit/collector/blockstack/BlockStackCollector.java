package com.taobao.metrickit.collector.blockstack;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.metrickit.BlockStackHub;
import com.taobao.metrickit.IBlockStackHub;
import com.taobao.metrickit.collector.AsyncCollectCallback;
import com.taobao.metrickit.collector.AsyncCollector;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import com.taobao.monitor.performance.thread.ThreadConverter;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BlockStackCollector extends AsyncCollector<BlockStackCollectResult> implements IBlockStackHub {
    private static final String TAG = "MetricKit.BlockStackCollector";
    private Map<String, ?> lastCpuRecord;
    private Map<String, ?> lastMemoryRecord;
    private final LinuxTaskTracker linuxTaskTracker;
    private final Handler targetRunningHandler;
    private static final int PID = Process.myPid();
    private static long sTriggerDuration = 50;
    private static long sObserverDuration = 83;
    private final Object dumpTaskToken = new Object();
    private volatile long mainThreadId = -1;
    private boolean hasStageOfOpenBlock = false;
    private final Map<String, Object> params = new ConcurrentHashMap();
    private transient boolean blockingStatus = false;

    public final class FirstDump implements Runnable {
        private final AsyncCollectCallback<BlockStackCollectResult> collectCallback;
        private final long frameTimeNanos;

        public FirstDump(@NonNull long j, AsyncCollectCallback<BlockStackCollectResult> asyncCollectCallback) {
            this.frameTimeNanos = j;
            this.collectCallback = asyncCollectCallback;
        }

        private void collectAllThreadStatOrigin(BlockStackCollectResult blockStackCollectResult) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
            if (threadGroup == null) {
                return;
            }
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            int iActiveCount = threadGroup.activeCount();
            Thread[] threadArr = new Thread[(iActiveCount / 2) + iActiveCount];
            int iEnumerate = threadGroup.enumerate(threadArr);
            String str = "/proc/" + BlockStackCollector.PID + "/task/";
            for (int i = 0; i < iEnumerate; i++) {
                long nativeTid = ThreadConverter.getNativeTid(threadArr[i]);
                if (nativeTid >= 0) {
                    hashSet.add(Long.valueOf(nativeTid));
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    TaskStat only = LinuxTaskTracker.readOnly(nativeTid, a50.a.d(sb, nativeTid, "/stat"));
                    if (only != null) {
                        only.id = nativeTid;
                        arrayList.add(only);
                    }
                }
            }
            blockStackCollectResult.setFirstThreadStats(arrayList);
            blockStackCollectResult.setFirstCollectThreadSet(hashSet);
        }

        private void doFirstCollect(BlockStackCollectResult blockStackCollectResult) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setFirstStackTrace(Looper.getMainLooper().getThread().getStackTrace());
            TLog.loge(BlockStackCollector.TAG, "doFirstCollect: getStackTrace()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
            long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setFirstProcessStat(BlockStackCollector.this.linuxTaskTracker.of());
            TLog.loge(BlockStackCollector.TAG, "doFirstCollect: mProcessCpuTracker.of()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis2));
            long jCurrentThreadTimeMillis3 = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setFirstMainThreadStat(BlockStackCollector.this.linuxTaskTracker.of(BlockStackCollector.this.mainThreadId));
            TLog.loge(BlockStackCollector.TAG, "doFirstCollect: mProcessCpuTracker.ofMainThread()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis3));
        }

        @Override // java.lang.Runnable
        public void run() {
            BlockStackCollector.this.blockingStatus = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            BlockStackCollectResult firstCollectTimeNanos = new BlockStackCollectResult().setMainThreadId(BlockStackCollector.this.mainThreadId).setFrameTimeNanos(this.frameTimeNanos).setFirstCollectTimeNanos(System.nanoTime());
            BlockStackCollector.this.targetRunningHandler.postAtTime(BlockStackCollector.this.new SecondDump(firstCollectTimeNanos, this.collectCallback), BlockStackCollector.this.dumpTaskToken, BlockStackCollector.sObserverDuration + SystemClock.uptimeMillis());
            doFirstCollect(firstCollectTimeNanos);
            this.collectCallback.onStage("firstCollect", null);
            TLog.loge(BlockStackCollector.TAG, "isFirstDump:true", "block dump cost: ", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis), String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis), String.valueOf(jUptimeMillis), String.valueOf(jCurrentThreadTimeMillis));
        }
    }

    public final class SecondDump implements Runnable {
        private final AsyncCollectCallback<BlockStackCollectResult> collectCallback;
        private final BlockStackCollectResult collectResult;

        public SecondDump(@NonNull BlockStackCollectResult blockStackCollectResult, AsyncCollectCallback<BlockStackCollectResult> asyncCollectCallback) {
            this.collectResult = blockStackCollectResult;
            this.collectCallback = asyncCollectCallback;
        }

        private void collectAllThreadStatOrigin(BlockStackCollectResult blockStackCollectResult) {
            ArrayList arrayList = new ArrayList();
            ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
            if (threadGroup == null) {
                return;
            }
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            int iActiveCount = threadGroup.activeCount();
            Thread[] threadArr = new Thread[(iActiveCount / 2) + iActiveCount];
            int iEnumerate = threadGroup.enumerate(threadArr);
            Set<Long> firstCollectThreadSet = blockStackCollectResult.getFirstCollectThreadSet();
            if (firstCollectThreadSet == null || firstCollectThreadSet.size() == 0) {
                return;
            }
            String str = "/proc/" + BlockStackCollector.PID + "/task/";
            for (int i = 0; i < iEnumerate; i++) {
                long nativeTid = ThreadConverter.getNativeTid(threadArr[i]);
                if (nativeTid >= 0 && firstCollectThreadSet.contains(Long.valueOf(nativeTid))) {
                    TaskStat only = LinuxTaskTracker.readOnly(nativeTid, str + nativeTid + "/stat");
                    if (only != null) {
                        only.id = nativeTid;
                        arrayList.add(only);
                    }
                }
            }
            blockStackCollectResult.setSecondThreadStats(arrayList);
        }

        private void doSecondCollect(BlockStackCollectResult blockStackCollectResult) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setSecondStackTrace(Looper.getMainLooper().getThread().getStackTrace());
            TLog.loge(BlockStackCollector.TAG, "doSecondCollect: getStackTrace()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
            long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setSecondMainThreadStat(BlockStackCollector.this.linuxTaskTracker.of(BlockStackCollector.this.mainThreadId));
            TLog.loge(BlockStackCollector.TAG, "doSecondCollect: mProcessCpuTracker.ofAllThread()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis2));
            long jCurrentThreadTimeMillis3 = SystemClock.currentThreadTimeMillis();
            blockStackCollectResult.setSecondProcessStat(BlockStackCollector.this.linuxTaskTracker.of());
            TLog.loge(BlockStackCollector.TAG, "doSecondCollect: mProcessCpuTracker.of()", String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis3));
        }

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            try {
                String string = "";
                BlockStackCollector.this.params.put("lastMemoryRecord", BlockStackCollector.this.lastMemoryRecord == null ? "" : new JSONObject(BlockStackCollector.this.lastMemoryRecord).toString());
                Map map = BlockStackCollector.this.params;
                if (BlockStackCollector.this.lastCpuRecord != null) {
                    string = new JSONObject(BlockStackCollector.this.lastCpuRecord).toString();
                }
                map.put("lastCpuRecord", string);
            } catch (Exception unused) {
            }
            this.collectResult.setSecondCollectTimeNanos(System.nanoTime());
            this.collectResult.setArgs(BlockStackCollector.this.params);
            doSecondCollect(this.collectResult);
            this.collectCallback.onSuccess(this.collectResult);
            this.collectCallback.onStage("secondCollect", null);
            TLog.loge(BlockStackCollector.TAG, "isFirstDump:false", "block dump cost: ", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis), String.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis), String.valueOf(jUptimeMillis), String.valueOf(jCurrentThreadTimeMillis));
        }
    }

    public BlockStackCollector(@NonNull Application application, @NonNull Handler handler) {
        this.targetRunningHandler = handler;
        this.linuxTaskTracker = new LinuxTaskTracker(application.getPackageName());
        BlockStackHub.getInstance().setReal(this);
    }

    public static long getObserverDuration() {
        return sObserverDuration;
    }

    public static long getTriggerDuration() {
        return sTriggerDuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$putArg$10(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.params.put(str, obj);
    }

    public static void setObserverDuration(long j) {
        sObserverDuration = j;
    }

    public static void setTriggerDuration(long j) {
        sTriggerDuration = j;
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector
    public void doAsyncCollect(int i, @NonNull Map<String, ?> map, @NonNull AsyncCollectCallback<BlockStackCollectResult> asyncCollectCallback) {
        if (9 == i) {
            if (this.mainThreadId < 0) {
                this.mainThreadId = Process.myTid();
            }
            this.params.clear();
            this.blockingStatus = false;
            this.targetRunningHandler.removeCallbacksAndMessages(this.dumpTaskToken);
            this.targetRunningHandler.postAtTime(new FirstDump(map != null ? ParseUtil.parseLong(map.get("frameTimeNanos"), -1L) : -1L, asyncCollectCallback), this.dumpTaskToken, SystemClock.uptimeMillis() + sTriggerDuration);
            if (!this.hasStageOfOpenBlock) {
                this.hasStageOfOpenBlock = true;
                asyncCollectCallback.onStage("openCollector", null);
            }
        }
        if (10 == i) {
            this.params.clear();
            this.blockingStatus = false;
            this.targetRunningHandler.removeCallbacksAndMessages(this.dumpTaskToken);
        }
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public int[] getInputEvents() {
        return new int[]{15, 81};
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector
    public Handler getTargetCallbackThread() {
        return this.targetRunningHandler;
    }

    @Override // com.taobao.metrickit.collector.AsyncCollector, com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
        super.onForceClosed();
        BlockStackHub.getInstance().setReal(null);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onInputEvent(int i, @NonNull Map<String, ?> map) {
        if (i == 15) {
            this.lastMemoryRecord = map;
        }
        if (i == 81) {
            this.lastCpuRecord = map;
        }
    }

    @Override // com.taobao.metrickit.IBlockStackHub
    public void putArg(final String str, final Object obj) {
        this.targetRunningHandler.postAtTime(new Runnable() { // from class: com.taobao.metrickit.collector.blockstack.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$putArg$10(str, obj);
            }
        }, this.dumpTaskToken, SystemClock.uptimeMillis());
    }
}
