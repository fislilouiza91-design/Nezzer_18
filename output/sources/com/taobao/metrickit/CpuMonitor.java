package com.taobao.metrickit;

import androidx.annotation.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuMonitor {
    private static volatile IProperty<String, Integer, Void> propertyManager;
    private static final Object lock = new Object();
    private static final Map<String, Integer> cache = new ConcurrentHashMap();

    public static void addMonitorThread(String str, int i12) {
        if (propertyManager != null) {
            propertyManager.onProperty(str, Integer.valueOf(i12));
            return;
        }
        synchronized (lock) {
            try {
                if (propertyManager != null) {
                    propertyManager.onProperty(str, Integer.valueOf(i12));
                } else {
                    cache.put(str, Integer.valueOf(i12));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setCpuMonitor(@NonNull IProperty<String, Integer, Void> iProperty) {
        synchronized (lock) {
            try {
                propertyManager = iProperty;
                Map<String, Integer> map = cache;
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        propertyManager.onProperty(entry.getKey(), entry.getValue());
                    }
                    cache.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
