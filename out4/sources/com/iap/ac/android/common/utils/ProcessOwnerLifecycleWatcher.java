package com.iap.ac.android.common.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.j0;
import androidx.lifecycle.w;
import com.iap.ac.android.common.log.ACLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum ProcessOwnerLifecycleWatcher {
    INSTANCE;

    private static final String TAG = "ProcessOwnerLifecycleWatcher";
    private List<LifecycleCallback> callbackList = new ArrayList();
    private final w mLifecycleObserver = new w() { // from class: com.iap.ac.android.common.utils.ProcessOwnerLifecycleWatcher.1
        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onEnterBackground() {
            ProcessOwnerLifecycleWatcher.this.notifyAppToBackground();
            ACLog.d(ProcessOwnerLifecycleWatcher.TAG, "onEnterBackground");
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onEnterForeground() {
            ACLog.d(ProcessOwnerLifecycleWatcher.TAG, "onEnterForeground");
            ProcessOwnerLifecycleWatcher.this.notifyAppToForeground();
        }
    };

    public interface LifecycleCallback {
        void onAppToBackground();

        void onAppToForeground();
    }

    ProcessOwnerLifecycleWatcher() {
    }

    private boolean isProcessLifecycleOwnerValid() {
        try {
            Class.forName("androidx.lifecycle.ProcessLifecycleOwnerInitializer");
            return true;
        } catch (ClassNotFoundException e) {
            ACLog.d(TAG, "Take it easy. ProcessLifecycleOwnerInitializer not exists! " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAppToBackground() {
        Iterator<LifecycleCallback> it = this.callbackList.iterator();
        while (it.hasNext()) {
            it.next().onAppToBackground();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAppToForeground() {
        Iterator<LifecycleCallback> it = this.callbackList.iterator();
        while (it.hasNext()) {
            it.next().onAppToForeground();
        }
    }

    private void onProcessLifecycleNotValid() {
        ACLog.e(TAG, "ProcessLifecycleOwner is not imported into your project. If you want use this feature please import androidx.lifecycle:lifecycle-process first.");
    }

    public void addLifecycleCallback(LifecycleCallback lifecycleCallback) {
        this.callbackList.add(lifecycleCallback);
    }

    public void clearLifecycleCallback() {
        this.callbackList.clear();
    }

    public boolean isAppForeground() {
        if (!isProcessLifecycleOwnerValid()) {
            onProcessLifecycleNotValid();
            return false;
        }
        StringBuilder sb = new StringBuilder("Current state is: ");
        j0 j0Var = j0.i;
        sb.append(j0Var.f.d.name());
        ACLog.d(TAG, sb.toString());
        return j0Var.f.d.isAtLeast(Lifecycle.State.STARTED);
    }

    public void removeLifecycleCallback(LifecycleCallback lifecycleCallback) {
        this.callbackList.remove(lifecycleCallback);
    }

    public void startWatcher(@NonNull Context context) {
        if (isProcessLifecycleOwnerValid()) {
            j0.i.f.a(this.mLifecycleObserver);
        } else {
            onProcessLifecycleNotValid();
        }
    }

    public void stopWatcher(@NonNull Context context) {
        if (isProcessLifecycleOwnerValid()) {
            j0.i.f.c(this.mLifecycleObserver);
        } else {
            onProcessLifecycleNotValid();
        }
    }
}
