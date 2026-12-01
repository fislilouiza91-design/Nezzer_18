package com.taobao.metrickit.collector.cpu;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.aliexpress.module.home.kr.tab.v;
import com.taobao.metrickit.collector.opt.TypedOperation;
import com.taobao.metrickit.collector.opt.TypedOperationCollector;
import com.taobao.monitor.performance.cpu.CpuUsageTracker;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SuppressLint({"NewApi"})
public class CpuUsageCollector extends TypedOperationCollector<CpuUsageCollectResult> {
    private final Handler defaultInnerHandler;
    protected final LinuxTaskTracker linuxTaskTracker;
    protected volatile long mainThreadTid;
    private final Map<String, Integer> monitorThreads = new HashMap();

    public CpuUsageCollector(String str, Handler handler) {
        this.linuxTaskTracker = new LinuxTaskTracker(str);
        this.defaultInnerHandler = handler;
        new Handler(Looper.getMainLooper()).post(new v(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$7() {
        this.mainThreadTid = Process.myTid();
    }

    public void addMonitorThread(final String str, final int i) {
        this.defaultInnerHandler.post(new Runnable() { // from class: com.taobao.metrickit.collector.cpu.CpuUsageCollector.1
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                CpuUsageCollector.this.monitorThreads.put(str, Integer.valueOf(i));
            }
        });
    }

    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector
    @NonNull
    public /* bridge */ /* synthetic */ CpuUsageCollectResult doCollect(@NonNull TypedOperation typedOperation, int i, @NonNull Map map) {
        return doCollect(typedOperation, i, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector
    @NonNull
    public CpuUsageCollectResult doCollect(@NonNull TypedOperation typedOperation, int i, @NonNull Map<String, ?> map) throws Throwable {
        if (this.mainThreadTid <= 0) {
            return new CpuUsageCollectResult(i, map, typedOperation, CpuUsageTracker.getCpuNum(), LinuxTaskTracker.getJiffyHz(), 0L, 0L, null, null, Collections.EMPTY_MAP);
        }
        long[] cpuTime = CpuUsageTracker.getCpuTime();
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Integer> entry : this.monitorThreads.entrySet()) {
            map2.put(entry.getKey(), this.linuxTaskTracker.of(entry.getValue().intValue()));
        }
        return new CpuUsageCollectResult(i, map, typedOperation, CpuUsageTracker.getCpuNum(), LinuxTaskTracker.getJiffyHz(), cpuTime[0], cpuTime[1], this.linuxTaskTracker.of(), this.linuxTaskTracker.of(this.mainThreadTid), map2);
    }
}
