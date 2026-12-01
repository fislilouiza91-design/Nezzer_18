package com.ut.mini.multiprocess;

import android.app.Activity;
import android.os.Bundle;
import com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback;
import com.ut.mini.module.appstatus.UTAppStatusMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTMultiProcessLifeCycleCallback implements MultiProcessLifeCycleCallback {
    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityCreated(int i12, int i13, Activity activity, Bundle bundle) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityCreated(activity, bundle);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityDestroyed(int i12, int i13, Activity activity) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityDestroyed(activity);
        VirtualActivityMgr.onDestroyContainer(i12, i13);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityPaused(int i12, int i13, Activity activity) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityPaused(activity);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityResumed(int i12, int i13, Activity activity) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityResumed(activity);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivitySaveInstanceState(int i12, int i13, Activity activity, Bundle bundle) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivitySaveInstanceState(activity, bundle);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStarted(int i12, int i13, Activity activity) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityStarted(activity);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onActivityStopped(int i12, int i13, Activity activity) {
        if (activity == null) {
            activity = VirtualActivityMgr.getVirtualActivity(i12, i13);
        }
        UTAppStatusMonitor.getInstance().onActivityStopped(activity);
    }

    @Override // com.taobao.process.interaction.lifecycle.MultiProcessLifeCycleCallback
    public void onProcessDestroyed(int i12) {
        VirtualActivityMgr.onDestroyProcess(i12);
    }
}
