package com.ta.audid.collect;

import android.content.Context;
import android.os.Build;
import com.ta.audid.utils.YunOSDeviceUtils;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SystemInfoModle {
    private static final String S10_Build_DISPLAY = "S10";
    private static final String S11_Build_ID = "S11";
    private static final String S12_Build_TIME = "S12";
    private static final String S13_Build_BOARD = "S13";
    private static final String S14_Build_DEVICE = "S14";
    private static final String S15_Build_MANUFACTURER = "S15";
    private static final String S16_Build_PRODUCT = "S16";
    private static final String S17_Build_INCREMENTAL = "S17";
    private static final String S18_GSM_SM_STATE = "S18";
    private static final String S19_GSM_SM_STATE2 = "S19";
    private static final String S20_KERNEL_QEMU = "S20";
    private static final String S21_USB_STATE = "S21";
    private static final String S22_WIFI_INTERFACE = "S22";
    private static final String S23_BAND_VERSON = "S23";
    private static final String S24_YUNOS_UUID = "S24";
    private static final String S25_YUNOS_VERSON = "S25";
    private static final String S26_NETWORK_BSSD = "S26";
    private static final String S27_NETWORK_TYPE = "S27";
    private static final String S28_OPERATOR_NAME = "S28";
    private static final String S29_OPERATOR_TYPE = "S29";
    private static final String S2_EMULATOR = "S2";
    private static final String S31_STRONGSEMAPHORE = "S31";
    private static final String S32_BLUETOOTH = "S32";
    private static final String S33_REMANPOWER = "S33";
    private static final String S34_FREEMEMORY = "S34";
    private static final String S36_APP_LIST = "S36";
    private static final String S3_OS_NAME = "S3";
    private static final String S4_BRAND = "S4";
    private static final String S5_MODEL = "S5";
    private static final String S6_BUILD_VERSON_RELEASE = "S6";
    private static final String S7_BUILD_VERSON_SDK = "S7";
    private static final String S8_Build_TYPE = "S8";
    private static final String S9_Build_TAGS = "S9";

    public static Map<String, String> getSystemInfoModle(Context context) {
        String str;
        HashMap map = new HashMap();
        try {
            if (Build.HARDWARE.contains("goldfish") || Build.PRODUCT.contains("sdk") || Build.FINGERPRINT.contains("generic")) {
                map.put(S2_EMULATOR, "1");
            } else {
                map.put(S2_EMULATOR, ConnectionServiceManager.TYPE_NONE);
            }
        } catch (Exception unused) {
        }
        if (YunOSDeviceUtils.isYunOSPhoneSystem()) {
            str = "yp";
        } else {
            str = YunOSDeviceUtils.isYunOSTvSystem() ? "yt" : "a";
        }
        map.put(S3_OS_NAME, str);
        map.put(S4_BRAND, Build.BRAND);
        map.put(S5_MODEL, Build.MODEL);
        map.put(S6_BUILD_VERSON_RELEASE, Build.VERSION.RELEASE);
        map.put(S7_BUILD_VERSON_SDK, Build.VERSION.SDK);
        map.put(S8_Build_TYPE, Build.TYPE);
        map.put(S9_Build_TAGS, Build.TAGS);
        map.put(S10_Build_DISPLAY, Build.DISPLAY);
        map.put(S11_Build_ID, Build.ID);
        map.put(S12_Build_TIME, "" + Build.TIME);
        map.put(S13_Build_BOARD, Build.BOARD);
        map.put(S14_Build_DEVICE, Build.DEVICE);
        map.put(S15_Build_MANUFACTURER, Build.MANUFACTURER);
        map.put(S16_Build_PRODUCT, Build.PRODUCT);
        map.put(S17_Build_INCREMENTAL, Build.VERSION.INCREMENTAL);
        map.put(S24_YUNOS_UUID, YunOSDeviceUtils.getYunOSUuid());
        map.put(S25_YUNOS_VERSON, YunOSDeviceUtils.getYunOSVersion());
        return map;
    }
}
