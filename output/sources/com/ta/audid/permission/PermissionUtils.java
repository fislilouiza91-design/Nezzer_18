package com.ta.audid.permission;

import android.content.Context;
import android.os.Binder;
import com.ta.utdid2.android.utils.BuildCompatUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PermissionUtils {
    public static boolean checkReadPhoneStatePermissionGranted(Context context) {
        try {
            return selfPermissionGranted(context, "android.permission.READ_PHONE_STATE");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean checkSettingsPermissionGranted(Context context) {
        if (BuildCompatUtils.isAtLeastM()) {
            return false;
        }
        try {
            return selfPermissionGranted(context, "android.permission.WRITE_SETTINGS");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean checkStoragePermissionGranted(Context context) {
        try {
            return selfPermissionGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean checkWifiStatePermissionGranted(Context context) {
        try {
            return selfPermissionGranted(context, "android.permission.ACCESS_WIFI_STATE");
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean selfPermissionGranted(Context context, String str) {
        return context != null && context.checkPermission(str, Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
