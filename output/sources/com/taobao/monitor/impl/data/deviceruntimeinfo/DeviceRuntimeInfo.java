package com.taobao.monitor.impl.data.deviceruntimeinfo;

import android.content.Intent;
import android.os.BatteryManager;
import android.os.Debug;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DeviceRuntimeInfo {
    public static final String TAG = "DeviceRuntimeInfo";
    public static int lastPlugged;

    public static JSONObject getSnapshot(boolean z12) {
        JSONObject jSONObject = new JSONObject();
        try {
            Runtime runtime = Runtime.getRuntime();
            jSONObject.put("java", (runtime.totalMemory() >> 20) - (runtime.freeMemory() >> 20));
            long nativeHeapSize = Debug.getNativeHeapSize() >> 20;
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() >> 20;
            jSONObject.put("nativeHeapSize", nativeHeapSize);
            jSONObject.put("nativeHeapAllocatedSize", nativeHeapAllocatedSize);
            jSONObject.put("chargeCounter", ((BatteryManager) Global.instance().context().getSystemService("batterymanager")).getLongProperty(1));
            if (DynamicConstants.needPagePss) {
                jSONObject.put("pss", Debug.getPss() >> 10);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (z12) {
            try {
                Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(Global.instance().context());
                if (batteryIntentImmediately != null) {
                    jSONObject.put("batteryTemp", batteryIntentImmediately.getIntExtra("temperature", -1) / 10.0f);
                    int intExtra = batteryIntentImmediately.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0);
                    int intExtra2 = batteryIntentImmediately.getIntExtra("scale", 100);
                    if (intExtra2 > 0) {
                        jSONObject.put("batteryPct", (intExtra * 100) / intExtra2);
                    }
                    lastPlugged = batteryIntentImmediately.getIntExtra("plugged", 0);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        return jSONObject;
    }
}
