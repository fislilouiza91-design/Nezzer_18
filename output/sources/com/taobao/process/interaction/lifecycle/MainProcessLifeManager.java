package com.taobao.process.interaction.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MainProcessLifeManager implements MultiProcessLifeCycleCallback {
    private static final String TAG = "MainProcessLifeManager";
    private static volatile MainProcessLifeManager sInstance;
    private static boolean sIsMainProcess;
    private Handler mHandler;
    private List<MultiProcessLifeCycleCallback> mList = new ArrayList();
    private Map<Integer, List<Integer>> mMap = new ConcurrentHashMap();

    public MainProcessLifeManager() {
        sIsMainProcess = ProcessUtils.isMainProcess();
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public static MainProcessLifeManager getInstance() {
        if (sInstance == null) {
            synchronized (MainProcessLifeManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MainProcessLifeManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityCreated(int i12, int i13, Activity activity, Bundle bundle) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityCreated(i12, i13, activity, bundle);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityDestroyed(int i12, int i13, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityDestroyed(i12, i13, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityPaused(int i12, int i13, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityPaused(i12, i13, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityResumed(int i12, int i13, Activity activity) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityResumed(i12, i13, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivitySaveInstanceState(int i12, int i13, Activity activity, Bundle bundle) {
        if (sIsMainProcess) {
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivitySaveInstanceState(i12, i13, activity, bundle);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStarted(int i12, int i13, Activity activity) {
        if (sIsMainProcess) {
            if (i12 != Process.myPid()) {
                if (!this.mMap.containsKey(Integer.valueOf(i12))) {
                    this.mMap.put(Integer.valueOf(i12), new ArrayList());
                }
                this.mMap.get(Integer.valueOf(i12)).add(Integer.valueOf(i13));
            }
            Iterator<MultiProcessLifeCycleCallback> it = this.mList.iterator();
            while (it.hasNext()) {
                it.next().onActivityStarted(i12, i13, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStopped(int i12, int i13, Activity activity) {
        if (sIsMainProcess) {
            if (i12 != Process.myPid()) {
                if (!this.mMap.containsKey(Integer.valueOf(i12))) {
                    this.mMap.put(Integer.valueOf(i12), new ArrayList());
                }
                Iterator<Integer> it = this.mMap.get(Integer.valueOf(i12)).iterator();
                while (it.hasNext()) {
                    if (it.next().intValue() == i13) {
                        it.remove();
                    }
                }
            }
            Iterator<MultiProcessLifeCycleCallback> it2 = this.mList.iterator();
            while (it2.hasNext()) {
                it2.next().onActivityStopped(i12, i13, activity);
            }
        }
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onProcessDestroyed(int i12) {
        if (sIsMainProcess) {
            if (i12 != Process.myPid() && this.mMap.containsKey(Integer.valueOf(i12)) && this.mMap.get(Integer.valueOf(i12)).size() > 0) {
                Iterator<Integer> it = this.mMap.get(Integer.valueOf(i12)).iterator();
                while (it.hasNext()) {
                    onActivityStopped(i12, it.next().intValue(), null);
                }
            }
            Iterator<MultiProcessLifeCycleCallback> it2 = this.mList.iterator();
            while (it2.hasNext()) {
                it2.next().onProcessDestroyed(i12);
            }
        }
    }

    public void registerActivityLifecycleCallbacks(MultiProcessLifeCycleCallback multiProcessLifeCycleCallback) {
        if (!sIsMainProcess || this.mList.contains(multiProcessLifeCycleCallback)) {
            return;
        }
        this.mList.add(multiProcessLifeCycleCallback);
    }

    public void unregisterActivityLifecycleCallbacks(MultiProcessLifeCycleCallback multiProcessLifeCycleCallback) {
        if (sIsMainProcess) {
            this.mList.remove(multiProcessLifeCycleCallback);
        }
    }
}
