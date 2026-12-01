package com.aliexpress.component.performance;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AESimpleDeviceEvaluateHybridPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String DEVICE_EVALUATE_PLUGIN_NAME = "AESimpleDeviceEvaluationBridge";

    private boolean getPerformanceInfo(String str, WVCallBackContext wVCallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034282581")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2034282581", new Object[]{this, str, wVCallBackContext})).booleanValue();
        }
        WVResult wVResult = new WVResult();
        try {
            DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
            wVResult.addData("deviceLevel", Integer.valueOf(deviceEvaluateManager.b() + 1));
            wVResult.addData("deviceLevelEasy", Integer.valueOf(deviceEvaluateManager.c() + 1));
            wVResult.addData("deviceLevelAE", Integer.valueOf(deviceEvaluateManager.d() + 1));
            wVResult.addData("deviceScore", Float.valueOf(deviceEvaluateManager.g()));
            wVCallBackContext.success(wVResult);
            l.a("HomeFlowTaskManager", "result = " + wVResult.toJsonString(), new Object[0]);
            return true;
        } catch (Throwable th) {
            wVResult.addData("errMsg", th.getMessage());
            wVCallBackContext.error(wVResult);
            return false;
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354649912")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1354649912", new Object[]{this, str, str2, wVCallBackContext})).booleanValue();
        }
        return "getPerformanceInfo".equals(str) && getPerformanceInfo(str2, wVCallBackContext);
    }
}
