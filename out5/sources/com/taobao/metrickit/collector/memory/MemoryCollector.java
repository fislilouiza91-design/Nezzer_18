package com.taobao.metrickit.collector.memory;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import androidx.annotation.NonNull;
import com.taobao.android.launcher.statistics.a;
import com.taobao.metrickit.collector.Collector;
import java.util.Collections;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MemoryCollector extends Collector<MemoryCollectResult> {
    private final Application application;
    private final int[] monitorPids = {Process.myPid()};

    public MemoryCollector(Application application) {
        this.application = application;
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public /* bridge */ /* synthetic */ Object doCollect(int i, @NonNull Map map) {
        return doCollect(i, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public MemoryCollectResult doCollect(int i, @NonNull Map<String, ?> map) {
        Debug.MemoryInfo memoryInfo;
        if (Build.VERSION.SDK_INT < 23) {
            return new MemoryCollectResult(Collections.EMPTY_MAP);
        }
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = j - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize();
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        String str = Build.BRAND;
        long pss = (AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(str) || "oneplus".equalsIgnoreCase(str)) ? 0L : Debug.getPss() * 1024;
        if (i == 13 || i == 14) {
            try {
                memoryInfo = ((ActivityManager) this.application.getSystemService("activity")).getProcessMemoryInfo(this.monitorPids)[0];
            } catch (RuntimeException e) {
                e.printStackTrace();
                memoryInfo = null;
            }
        } else {
            memoryInfo = null;
        }
        return new MemoryCollectResult(i, map, jMaxMemory, j, jFreeMemory, nativeHeapSize, nativeHeapAllocatedSize, pss, a.a(), memoryInfo);
    }
}
