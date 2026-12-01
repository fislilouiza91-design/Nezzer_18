package com.taobao.metrickit;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MetricKitEventManager {
    public static final int EVENT_HONOR_PRESSURE_TEMPERATURE = 53;
    public static final int EVENT_MEMORY_COLLECTED = 15;
    public static final int EVENT_POWER_SAVE_MODE_OFF = 93;
    public static final int EVENT_POWER_SAVE_MODE_ON = 92;
    private static IEventManager real;
    private static final Object LOCK = new Object();
    private static final Map<Integer, List<IEventListener>> CACHED = new HashMap();

    public interface IEventListener {
        void onEvent(int i12, @NonNull Map<String, ?> map);
    }

    public interface IEventManager {
        void addObserver(int i12, IEventListener iEventListener);
    }

    public static void addObserver(int i12, IEventListener iEventListener) {
        IEventManager iEventManager = real;
        if (iEventManager != null) {
            iEventManager.addObserver(i12, iEventListener);
            return;
        }
        synchronized (LOCK) {
            try {
                Map<Integer, List<IEventListener>> map = CACHED;
                List<IEventListener> arrayList = map.get(Integer.valueOf(i12));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(Integer.valueOf(i12), arrayList);
                }
                arrayList.add(iEventListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setReal(IEventManager iEventManager) {
        synchronized (LOCK) {
            try {
                real = iEventManager;
                for (Map.Entry<Integer, List<IEventListener>> entry : CACHED.entrySet()) {
                    if (entry.getValue() != null) {
                        Iterator<IEventListener> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            iEventManager.addObserver(entry.getKey().intValue(), it.next());
                        }
                    }
                }
                CACHED.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
