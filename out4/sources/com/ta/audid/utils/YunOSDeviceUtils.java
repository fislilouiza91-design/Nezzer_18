package com.ta.audid.utils;

import android.os.Build;
import android.text.TextUtils;
import com.ta.utdid2.android.utils.StringUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class YunOSDeviceUtils {
    private static String getBuildVersion() {
        try {
            Field declaredField = Build.class.getDeclaredField("YUNOS_BUILD_VERSION");
            if (declaredField == null) {
                return "";
            }
            declaredField.setAccessible(true);
            return (String) declaredField.get(new String());
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getYunOSTVUuid() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getYunOSUuid() {
        String str = com.ta.utdid2.android.utils.SystemProperties.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = com.ta.utdid2.android.utils.SystemProperties.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? getYunOSTVUuid() : str;
    }

    public static String getYunOSVersion() {
        String property = System.getProperty("ro.yunos.version", "");
        String buildVersion = getBuildVersion();
        return !StringUtils.isEmpty(buildVersion) ? buildVersion : property;
    }

    public static boolean isYunOSPhoneSystem() {
        return ((System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) && System.getProperty("ro.yunos.version") == null && TextUtils.isEmpty(com.ta.utdid2.android.utils.SystemProperties.get("ro.yunos.build.version"))) ? false : true;
    }

    public static boolean isYunOSTvSystem() {
        return (TextUtils.isEmpty(com.ta.utdid2.android.utils.SystemProperties.get("ro.yunos.product.chip")) && TextUtils.isEmpty(com.ta.utdid2.android.utils.SystemProperties.get("ro.yunos.hardware"))) ? false : true;
    }
}
