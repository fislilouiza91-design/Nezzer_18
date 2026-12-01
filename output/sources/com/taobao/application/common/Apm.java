package com.taobao.application.common;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface Apm {

    public interface OnActivityLifecycleCallbacks extends Application.ActivityLifecycleCallbacks {
    }

    public interface OnApmEventListener extends IApmEventListener {
    }

    public interface OnAppLaunchListener extends IAppLaunchListener {
    }

    public interface OnPageListener extends IPageListener {
    }
}
