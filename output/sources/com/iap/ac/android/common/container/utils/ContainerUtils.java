package com.iap.ac.android.common.container.utils;

import android.app.Activity;
import com.iap.ac.android.common.log.ACLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ContainerUtils {
    private static final String TAG = "ContainerUtils";

    public static boolean isACContainerExist() {
        try {
            Class.forName("com.iap.ac.android.container.ACContainer");
            return true;
        } catch (ClassNotFoundException e12) {
            ACLog.w(TAG, "ACContainer library not found.", e12);
            return false;
        }
    }

    public static boolean isActivityRunning(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        return !activity.isDestroyed();
    }

    public static boolean isAppContainerExist() {
        try {
            Class.forName("com.alipay.iap.android.webapp.sdk.kit.AppContainerKit");
            return true;
        } catch (ClassNotFoundException e12) {
            ACLog.w(TAG, "AppContainer library not found.", e12);
            return false;
        }
    }
}
