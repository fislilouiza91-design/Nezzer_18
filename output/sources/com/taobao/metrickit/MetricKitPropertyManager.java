package com.taobao.metrickit;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MetricKitPropertyManager {
    private static final Object lock = new Object();
    private static volatile IProperty<String, String, Void> propertyManager;
    private static String utAbtestTraces;

    public static void setPropertyManager(@NonNull IProperty<String, String, Void> iProperty) {
        synchronized (lock) {
            try {
                propertyManager = iProperty;
                if (!TextUtils.isEmpty(utAbtestTraces)) {
                    propertyManager.onProperty("utABTest", utAbtestTraces);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setUtAbTestTraces(@NonNull String str) {
        if (propertyManager != null) {
            propertyManager.onProperty("utABTest", str);
            return;
        }
        synchronized (lock) {
            try {
                if (propertyManager != null) {
                    propertyManager.onProperty("utABTest", str);
                } else {
                    utAbtestTraces = str;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
