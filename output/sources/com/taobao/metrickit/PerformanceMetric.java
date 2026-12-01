package com.taobao.metrickit;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PerformanceMetric {
    private final List<LowMemoryListener> mLowMemoryListeners;

    public static final class HOLDER {
        private static final PerformanceMetric INSTANCE = new PerformanceMetric();

        private HOLDER() {
        }
    }

    public static PerformanceMetric getInstance() {
        return HOLDER.INSTANCE;
    }

    public void addLowMemoryListener(LowMemoryListener lowMemoryListener) {
        this.mLowMemoryListeners.add(lowMemoryListener);
    }

    public List<LowMemoryListener> getAllLowMemoryListener() {
        return this.mLowMemoryListeners;
    }

    public void removeLowMemoryListener(LowMemoryListener lowMemoryListener) {
        this.mLowMemoryListeners.remove(lowMemoryListener);
    }

    private PerformanceMetric() {
        this.mLowMemoryListeners = new CopyOnWriteArrayList();
    }
}
