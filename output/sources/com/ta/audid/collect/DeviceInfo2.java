package com.ta.audid.collect;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.ta.audid.permission.PermissionUtils;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.BuildCompatUtils;
import com.ta.utdid2.android.utils.StringUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceInfo2 {
    public static String getAndroidID(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public static String getIMEI(Context context) {
        String deviceId;
        TelephonyManager telephonyManager;
        if (BuildCompatUtils.isAtLeastQ() || context == null) {
            deviceId = "";
        } else {
            try {
                if (!PermissionUtils.checkReadPhoneStatePermissionGranted(context) || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                    deviceId = "";
                } else {
                    deviceId = telephonyManager.getDeviceId();
                }
            } catch (Exception e12) {
                UtdidLogger.i("", e12.toString());
            }
        }
        return StringUtils.isBlank(deviceId) ? "" : deviceId;
    }

    public static String getIMSI(Context context) {
        return "";
    }
}
