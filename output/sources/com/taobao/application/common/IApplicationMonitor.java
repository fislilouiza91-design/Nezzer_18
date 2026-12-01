package com.taobao.application.common;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IApplicationMonitor {
    void addActivityLifecycle(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks, boolean z12);

    void addApmBlockListener(IBlockListener iBlockListener);

    void addApmEventListener(IApmEventListener iApmEventListener);

    void addAppLaunchListener(IAppLaunchListener iAppLaunchListener);

    void addPageListener(IPageListener iPageListener);

    void addScrollListener(@NonNull IScrollListener iScrollListener);

    IAppPreferences getAppPreferences();

    Handler getAsyncHandler();

    Looper getAsyncLooper();

    Activity getTopActivity();

    void removeActivityLifecycle(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void removeApmBlockListener(IBlockListener iBlockListener);

    void removeApmEventListener(IApmEventListener iApmEventListener);

    void removeAppLaunchListener(IAppLaunchListener iAppLaunchListener);

    void removePageListener(IPageListener iPageListener);

    void removeScrollListener(@NonNull IScrollListener iScrollListener);
}
