package com.ut.mini.behavior;

import android.text.TextUtils;
import com.ut.mini.UTEvent;
import com.ut.mini.behavior.trigger.Scene;
import com.ut.mini.behavior.trigger.TriggerMgr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import ph.e;
import ph.m;
import ph.o;
import ph.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTTrigger {
    private static final String TAG = "UTTrigger";
    private r mHandler;
    private Map<String, List<UTTriggerObserver>> mUTTriggerObserverMap;

    public static class SingletonHolder {
        private static UTTrigger instance = new UTTrigger();

        private SingletonHolder() {
        }
    }

    public static UTTrigger getInstance() {
        return SingletonHolder.instance;
    }

    private synchronized void observeTrigger(final String str, String str2, UTEvent uTEvent) {
        if (uTEvent == null) {
            return;
        }
        try {
            uTEvent.addSceneName(str);
            if (m.e(str2)) {
                observeTrigger(str);
            } else if (str2.startsWith("delay")) {
                try {
                    int i = Integer.parseInt(str2.substring(6));
                    o.b().getClass();
                    ScheduledFuture scheduledFutureC = o.c((ScheduledFuture) null, new Runnable() { // from class: com.ut.mini.behavior.UTTrigger.3
                        @Override // java.lang.Runnable
                        public void run() {
                            UTTrigger.this.observeTrigger(str);
                        }
                    }, i);
                    e.f(TAG, new Object[]{"triggerObserverDelay", str, "delayTime", Integer.valueOf(i)});
                    uTEvent.addScheduledFuture(scheduledFutureC);
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerEvent(Map<String, String> map) {
        List<Scene> sceneList = TriggerMgr.getInstance().getSceneList();
        if (sceneList == null) {
            return;
        }
        for (Scene scene : sceneList) {
            if (TriggerMgr.getInstance().triggerEvent(scene, map)) {
                observeTrigger(scene.name);
            }
        }
    }

    public synchronized void registerTrigger(String str, UTTriggerObserver uTTriggerObserver) {
        try {
            if (!TextUtils.isEmpty(str) && uTTriggerObserver != null) {
                List<UTTriggerObserver> arrayList = this.mUTTriggerObserverMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mUTTriggerObserverMap.put(str, arrayList);
                }
                if (!arrayList.contains(uTTriggerObserver)) {
                    arrayList.add(uTTriggerObserver);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void triggerEventAsync(final Map<String, String> map) {
        if (this.mHandler == null || map == null) {
            return;
        }
        this.mHandler.a.submit(new Runnable() { // from class: com.ut.mini.behavior.UTTrigger.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UTTrigger.this.triggerEvent((Map<String, String>) map);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public synchronized void unRegisterTrigger(String str, UTTriggerObserver uTTriggerObserver) {
        if (!TextUtils.isEmpty(str) && uTTriggerObserver != null) {
            List<UTTriggerObserver> list = this.mUTTriggerObserverMap.get(str);
            if (list == null) {
                return;
            }
            list.remove(uTTriggerObserver);
        }
    }

    private UTTrigger() {
        try {
            this.mHandler = new r();
        } catch (Exception unused) {
        }
        this.mUTTriggerObserverMap = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerEvent(UTEvent uTEvent) {
        List<Scene> sceneList = TriggerMgr.getInstance().getSceneList();
        if (sceneList == null) {
            return;
        }
        for (Scene scene : sceneList) {
            if (uTEvent.containScene(scene.name)) {
                e.f(TAG, new Object[]{"containScene", scene.name});
            } else if (TriggerMgr.getInstance().triggerEvent(scene, uTEvent)) {
                observeTrigger(scene.name, scene.condition, uTEvent);
            }
        }
    }

    public void triggerEventAsync(final UTEvent uTEvent) {
        if (this.mHandler == null || uTEvent == null) {
            return;
        }
        this.mHandler.a.submit(new Runnable() { // from class: com.ut.mini.behavior.UTTrigger.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UTTrigger.this.triggerEvent(uTEvent);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void observeTrigger(String str) {
        try {
            List<UTTriggerObserver> list = this.mUTTriggerObserverMap.get(str);
            e.f(TAG, new Object[]{"triggerObserver", str});
            if (list != null) {
                Iterator<UTTriggerObserver> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onTrigger(str);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
