package com.ta.audid.collect;

import android.content.Context;
import android.text.TextUtils;
import com.ta.audid.utils.UmidUtils;
import com.ta.utdid2.android.utils.BuildCompatUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceInfoModle {
    private static final String D10_PHONENUMBER = "D10";
    private static final String D11_CPUCOUNT = "D11";
    private static final String D12_MAXCPUFREQ = "D12";
    private static final String D13_MEM_SIZE = "D13";
    private static final String D14_EXTMEM_SIZE = "D14";
    private static final String D15_SCREEN_DPI = "D15";
    private static final String D16_SCREEN_RESOLUTION = "D16";
    private static final String D17_UMID = "D17";
    private static final String D18_TFCARD = "D18";
    private static final String D19_GRAVITY = "D19";
    private static final String D1_IMEI = "D1";
    private static final String D20_FINGERPRINT = "D20";
    private static final String D21_GYROSCOPE = "D21";
    private static final String D22_GPS = "D22";
    private static final String D2_IMSI = "D2";
    private static final String D3_WIFI_MAC = "D3";
    private static final String D4_BLUETOOTH_MAC = "D4";
    private static final String D5_GSID = "D5";
    private static final String D6_SN = "D6";
    private static final String D7_SSN = "D7";
    private static final String D8_MMC_CID = "D8";
    private static final String D9_CPU_SERIAL = "D9";

    public static Map<String, String> getDeviceInfoModle(Context context) {
        HashMap map = new HashMap();
        if (BuildCompatUtils.isAtLeastQ()) {
            putMapWithoutEmptyValue(map, D5_GSID, DeviceInfo2.getAndroidID(context));
            return map;
        }
        String imei = DeviceInfo2.getIMEI(context);
        String imsi = DeviceInfo2.getIMSI(context);
        putMapWithoutEmptyValue(map, D1_IMEI, imei);
        putMapWithoutEmptyValue(map, D2_IMSI, imsi);
        putMapWithoutEmptyValue(map, D5_GSID, DeviceInfo2.getAndroidID(context));
        map.put(D17_UMID, UmidUtils.getUmidToken(context));
        return map;
    }

    private static void putMapWithoutEmptyValue(Map<String, String> map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }
}
