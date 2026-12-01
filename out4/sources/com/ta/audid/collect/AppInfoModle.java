package com.ta.audid.collect;

import android.content.Context;
import android.os.Process;
import com.ta.audid.Constants;
import com.ta.audid.permission.PermissionUtils;
import com.ta.audid.utils.AppInfoUtils;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppInfoModle {
    private static final String A10_TIMESTAMP = "A10";
    private static final String A11_CHANNEL = "A11";
    private static final String A13_TAOBAO_NICKNAME = "A13";
    private static final String A14_TAOBAO_USERID = "A14";
    private static final String A15_SDKVERSION = "A15";
    private static final String A1_APP_KEY = "A1";
    private static final String A2_APP_VERSION = "A2";
    private static final String A3_TARGET_SDK_VERSION = "A3";
    private static final String A4_WRITE_EXTERNAL_STORAGE = "A4";
    private static final String A5_READ_PHONE_STATE = "A5";
    private static final String A6_ACCESS_WIFI_STATE = "A6";
    private static final String A7_CUR_PROCCESS_ID = "A7";
    private static final String A8_CUR_PROCCESS_NAME = "A8";
    private static final String A9_APP_NAME = "A9";

    public static Map<String, String> getAppInfoModle(Context context) {
        HashMap map = new HashMap();
        map.put(A2_APP_VERSION, AppInfoUtils.getAppVersionName(context));
        map.put(A3_TARGET_SDK_VERSION, "" + AppInfoUtils.getTargetSdkVersion(context));
        boolean zCheckStoragePermissionGranted = PermissionUtils.checkStoragePermissionGranted(context);
        String str = ConnectionServiceManager.TYPE_NONE;
        map.put(A4_WRITE_EXTERNAL_STORAGE, zCheckStoragePermissionGranted ? "1" : ConnectionServiceManager.TYPE_NONE);
        map.put(A5_READ_PHONE_STATE, PermissionUtils.checkReadPhoneStatePermissionGranted(context) ? "1" : ConnectionServiceManager.TYPE_NONE);
        if (PermissionUtils.checkWifiStatePermissionGranted(context)) {
            str = "1";
        }
        map.put(A6_ACCESS_WIFI_STATE, str);
        map.put(A7_CUR_PROCCESS_ID, "" + Process.myPid());
        map.put(A8_CUR_PROCCESS_NAME, AppInfoUtils.getCurProcessName(context));
        map.put(A9_APP_NAME, AppInfoUtils.getAppPackageName(context));
        map.put(A10_TIMESTAMP, "" + System.currentTimeMillis());
        map.put(A15_SDKVERSION, Constants.SDK_VERSION);
        return map;
    }
}
