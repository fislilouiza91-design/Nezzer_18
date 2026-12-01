package com.taobao.android.launcher.common.api;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface OnDemandReceiver {
    void onActivityCreated(Activity activity);

    void onAppCreated(Context context);

    void onAppCreatedBegin(Context context);

    void onBackground(Activity activity);

    void onBootFinished();

    void onColdLogin();

    void onFirstActivityCreated(Activity activity);

    void onFirstActivityDestroyed(Activity activity);

    void onFirstActivityStarted(Activity activity);

    void onFirstActivityStopped(Activity activity);

    void onForeground(Activity activity);

    void onIdle();

    void onLogin();

    void onLogout();

    void onSchemaWaked(Activity activity);
}
