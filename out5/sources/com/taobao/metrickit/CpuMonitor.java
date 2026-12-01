package com.taobao.metrickit;

import androidx.annotation.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CpuMonitor {
    private static volatile IProperty<String, Integer, Void> propertyManager;
    private static final Object lock = new Object();
    private static final Map<String, Integer> cache = new ConcurrentHashMap();

    public static void addMonitorThread(String str, int i) {
        if (propertyManager != null) {
            propertyManager.onProperty(str, Integer.valueOf(i));
            return;
        }
        synchronized (lock) {
            try {
                if (propertyManager != null) {
                    propertyManager.onProperty(str, Integer.valueOf(i));
                } else {
                    cache.put(str, Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
