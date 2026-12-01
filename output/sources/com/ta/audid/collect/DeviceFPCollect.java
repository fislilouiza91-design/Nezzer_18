package com.ta.audid.collect;

import android.content.Context;
import androidx.appcompat.widget.k;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceFPCollect {
    private static final String V = "V";
    private static final String VERSION = "1.0";

    private static Map<String, String> getDeviceFP(Context context) {
        HashMap mapB = k.b("V", "1.0");
        mapB.putAll(DeviceInfoModle.getDeviceInfoModle(context));
        mapB.putAll(SystemInfoModle.getSystemInfoModle(context));
        mapB.putAll(AppInfoModle.getAppInfoModle(context));
        return mapB;
    }

    public static JSONObject getFPInfo(Context context) {
        if (!UtdidLogger.isDebug()) {
            return new JSONObject(getDeviceFP(context));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject(StringUtils.sortMapByKey(getDeviceFP(context)));
        UtdidLogger.sd(jSONObject.toString(), new Object[0]);
        UtdidLogger.sd("getFPInfo time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        return jSONObject;
    }
}
