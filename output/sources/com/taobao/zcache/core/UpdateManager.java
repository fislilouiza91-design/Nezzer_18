package com.taobao.zcache.core;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.PackUpdateFinishedCallback;
import com.taobao.zcache.ZCacheUpdateFinishedCallback;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class UpdateManager {
    private static final HashMap<String, HashSet<PackUpdateFinishedCallback>> _updateListeners = new HashMap<>();
    private static final ConcurrentHashMap<ZCacheUpdateFinishedCallback, Boolean> zcacheUpdateListeners = new ConcurrentHashMap<>();
    private static final AtomicBoolean isFirstUpdateFinished = new AtomicBoolean(false);

    @CalledByNative
    public static void clearUpdateListeners() {
        HashMap<String, HashSet<PackUpdateFinishedCallback>> map = _updateListeners;
        synchronized (map) {
            map.clear();
        }
    }

    public static void onPackUpdated(@NonNull final String str, String[] strArr) {
        final HashSet hashSet = new HashSet();
        synchronized (_updateListeners) {
            try {
                for (String str2 : strArr) {
                    HashSet<PackUpdateFinishedCallback> hashSet2 = _updateListeners.get(str2);
                    if (hashSet2 != null) {
                        hashSet.addAll(hashSet2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hashSet.size() > 0) {
            Tasks.executeTemp(new Runnable() { // from class: com.taobao.zcache.core.UpdateManager.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((PackUpdateFinishedCallback) it.next()).finish(str, null);
                    }
                }
            });
        }
    }

    public static void onZCacheUpdated(int i12) {
        isFirstUpdateFinished.set(true);
        for (Map.Entry<ZCacheUpdateFinishedCallback, Boolean> entry : zcacheUpdateListeners.entrySet()) {
            entry.getKey().updateFinished(i12);
            if (entry.getValue().booleanValue()) {
                zcacheUpdateListeners.remove(entry.getKey());
            }
        }
    }

    public static void registerUpdateListener(@NonNull String str, @NonNull PackUpdateFinishedCallback packUpdateFinishedCallback) {
        boolean z12;
        HashMap<String, HashSet<PackUpdateFinishedCallback>> map = _updateListeners;
        synchronized (map) {
            try {
                HashSet<PackUpdateFinishedCallback> hashSet = map.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    map.put(str, hashSet);
                    z12 = true;
                } else {
                    z12 = false;
                }
                hashSet.add(packUpdateFinishedCallback);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            ZCacheCoreManager.registerUpdateListener(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    public static void unregisterUpdateListener(@NonNull String str, @NonNull PackUpdateFinishedCallback packUpdateFinishedCallback) {
        boolean z12;
        HashMap<String, HashSet<PackUpdateFinishedCallback>> map = _updateListeners;
        synchronized (map) {
            try {
                HashSet<PackUpdateFinishedCallback> hashSet = map.get(str);
                if (hashSet != null) {
                    hashSet.remove(packUpdateFinishedCallback);
                    if (hashSet.isEmpty()) {
                        map.remove(str);
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            ZCacheCoreManager.unregisterUpdateListener(str);
        }
    }

    public static void registerUpdateListener(ZCacheUpdateFinishedCallback zCacheUpdateFinishedCallback, boolean z12) {
        if (z12 && isFirstUpdateFinished.get()) {
            return;
        }
        zcacheUpdateListeners.put(zCacheUpdateFinishedCallback, Boolean.valueOf(z12));
    }

    public static void unregisterUpdateListener(ZCacheUpdateFinishedCallback zCacheUpdateFinishedCallback) {
        zcacheUpdateListeners.remove(zCacheUpdateFinishedCallback);
    }
}
