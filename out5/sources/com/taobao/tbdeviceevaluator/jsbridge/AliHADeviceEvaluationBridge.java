package com.taobao.tbdeviceevaluator.jsbridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import g7.c;
import g7.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AliHADeviceEvaluationBridge extends WVApiPlugin {
    /* JADX WARN: Code duplicated, block: B:21:0x003d A[Catch: all -> 0x012b, TRY_ENTER, TryCatch #1 {all -> 0x012b, blocks: (B:8:0x0018, B:16:0x002f, B:22:0x0068, B:27:0x00cd, B:31:0x0110, B:35:0x0127, B:34:0x011a, B:30:0x00d7, B:26:0x0074, B:21:0x003d, B:12:0x0022), top: B:42:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x012b, TRY_ENTER, TryCatch #1 {all -> 0x012b, blocks: (B:8:0x0018, B:16:0x002f, B:22:0x0068, B:27:0x00cd, B:31:0x0110, B:35:0x0127, B:34:0x011a, B:30:0x00d7, B:26:0x0074, B:21:0x003d, B:12:0x0022), top: B:42:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7 A[Catch: all -> 0x012b, TryCatch #1 {all -> 0x012b, blocks: (B:8:0x0018, B:16:0x002f, B:22:0x0068, B:27:0x00cd, B:31:0x0110, B:35:0x0127, B:34:0x011a, B:30:0x00d7, B:26:0x0074, B:21:0x003d, B:12:0x0022), top: B:42:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x011a A[Catch: all -> 0x012b, TryCatch #1 {all -> 0x012b, blocks: (B:8:0x0018, B:16:0x002f, B:22:0x0068, B:27:0x00cd, B:31:0x0110, B:35:0x0127, B:34:0x011a, B:30:0x00d7, B:26:0x0074, B:21:0x003d, B:12:0x0022), top: B:42:0x0018 }] */
    private boolean getPerformanceInfo(String str, WVCallBackContext wVCallBackContext) {
        String string;
        boolean z;
        boolean z2;
        WVResult wVResult = new WVResult();
        try {
            string = new JSONObject(str).getString("filter");
        } catch (Throwable th) {
            th.printStackTrace();
            string = "";
        }
        try {
            if (!TextUtils.isEmpty(string)) {
                if (MessageSettingAction.ALL_SWITCH_TYPE.equalsIgnoreCase(string)) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                }
                if (string.contains("outline") || z || z2) {
                    wVResult.addData(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(d.b() + 1));
                    wVResult.addData("deviceLevelEasy", Integer.valueOf(c.e.a.e().b + 1));
                    wVResult.addData("deviceScore", Float.valueOf(d.c()));
                }
                if (string.contains("memory") || z2) {
                    JSONObject jSONObject = new JSONObject();
                    c.c cVarD = c.e.a.d();
                    jSONObject.put("jvmUsedMemory", cVarD.d);
                    jSONObject.put("jvmTotalMemory", cVarD.c);
                    jSONObject.put("nativeUsedMemory", cVarD.f);
                    jSONObject.put("nativeTotalMemory", cVarD.e);
                    jSONObject.put("deviceUsedMemory", cVarD.b);
                    jSONObject.put("deviceTotalMemory", cVarD.a);
                    jSONObject.put("dalvikPSSMemory", cVarD.g);
                    jSONObject.put("nativePSSMemory", cVarD.h);
                    jSONObject.put("totalPSSMemory", cVarD.i);
                    jSONObject.put(DeviceHelper.KEY_DEVICE_LEVEL, cVarD.j);
                    jSONObject.put("runtimeLevel", cVarD.k);
                    wVResult.addData("memoryInfo", jSONObject);
                }
                if (string.contains("cpu") || z2) {
                    JSONObject jSONObject2 = new JSONObject();
                    c.a aVarB = c.e.a.b();
                    jSONObject2.put("frequency", aVarB.b);
                    jSONObject2.put("cpuUsageOfApp", aVarB.c);
                    jSONObject2.put("cpuUsageOfDevice", aVarB.d);
                    jSONObject2.put("cpuCoreNum", aVarB.a);
                    jSONObject2.put(DeviceHelper.KEY_DEVICE_LEVEL, aVarB.e);
                    jSONObject2.put("runtimeLevel", aVarB.f);
                    wVResult.addData("cpuInfo", jSONObject2);
                }
                if (string.contains("opengl") || z2) {
                    wVResult.addData("openGLVersion", c.e.a.c().d);
                }
                wVCallBackContext.success(wVResult);
                return true;
            }
            z = true;
            z2 = false;
            if (string.contains("outline")) {
                wVResult.addData(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(d.b() + 1));
                wVResult.addData("deviceLevelEasy", Integer.valueOf(c.e.a.e().b + 1));
                wVResult.addData("deviceScore", Float.valueOf(d.c()));
            } else {
                wVResult.addData(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(d.b() + 1));
                wVResult.addData("deviceLevelEasy", Integer.valueOf(c.e.a.e().b + 1));
                wVResult.addData("deviceScore", Float.valueOf(d.c()));
            }
            if (string.contains("memory")) {
                JSONObject jSONObject3 = new JSONObject();
                c.c cVarD2 = c.e.a.d();
                jSONObject3.put("jvmUsedMemory", cVarD2.d);
                jSONObject3.put("jvmTotalMemory", cVarD2.c);
                jSONObject3.put("nativeUsedMemory", cVarD2.f);
                jSONObject3.put("nativeTotalMemory", cVarD2.e);
                jSONObject3.put("deviceUsedMemory", cVarD2.b);
                jSONObject3.put("deviceTotalMemory", cVarD2.a);
                jSONObject3.put("dalvikPSSMemory", cVarD2.g);
                jSONObject3.put("nativePSSMemory", cVarD2.h);
                jSONObject3.put("totalPSSMemory", cVarD2.i);
                jSONObject3.put(DeviceHelper.KEY_DEVICE_LEVEL, cVarD2.j);
                jSONObject3.put("runtimeLevel", cVarD2.k);
                wVResult.addData("memoryInfo", jSONObject3);
            } else {
                JSONObject jSONObject4 = new JSONObject();
                c.c cVarD3 = c.e.a.d();
                jSONObject4.put("jvmUsedMemory", cVarD3.d);
                jSONObject4.put("jvmTotalMemory", cVarD3.c);
                jSONObject4.put("nativeUsedMemory", cVarD3.f);
                jSONObject4.put("nativeTotalMemory", cVarD3.e);
                jSONObject4.put("deviceUsedMemory", cVarD3.b);
                jSONObject4.put("deviceTotalMemory", cVarD3.a);
                jSONObject4.put("dalvikPSSMemory", cVarD3.g);
                jSONObject4.put("nativePSSMemory", cVarD3.h);
                jSONObject4.put("totalPSSMemory", cVarD3.i);
                jSONObject4.put(DeviceHelper.KEY_DEVICE_LEVEL, cVarD3.j);
                jSONObject4.put("runtimeLevel", cVarD3.k);
                wVResult.addData("memoryInfo", jSONObject4);
            }
            if (string.contains("cpu")) {
                JSONObject jSONObject5 = new JSONObject();
                c.a aVarB2 = c.e.a.b();
                jSONObject5.put("frequency", aVarB2.b);
                jSONObject5.put("cpuUsageOfApp", aVarB2.c);
                jSONObject5.put("cpuUsageOfDevice", aVarB2.d);
                jSONObject5.put("cpuCoreNum", aVarB2.a);
                jSONObject5.put(DeviceHelper.KEY_DEVICE_LEVEL, aVarB2.e);
                jSONObject5.put("runtimeLevel", aVarB2.f);
                wVResult.addData("cpuInfo", jSONObject5);
            } else {
                JSONObject jSONObject6 = new JSONObject();
                c.a aVarB3 = c.e.a.b();
                jSONObject6.put("frequency", aVarB3.b);
                jSONObject6.put("cpuUsageOfApp", aVarB3.c);
                jSONObject6.put("cpuUsageOfDevice", aVarB3.d);
                jSONObject6.put("cpuCoreNum", aVarB3.a);
                jSONObject6.put(DeviceHelper.KEY_DEVICE_LEVEL, aVarB3.e);
                jSONObject6.put("runtimeLevel", aVarB3.f);
                wVResult.addData("cpuInfo", jSONObject6);
            }
            if (string.contains("opengl")) {
                wVResult.addData("openGLVersion", c.e.a.c().d);
            } else {
                wVResult.addData("openGLVersion", c.e.a.c().d);
            }
            wVCallBackContext.success(wVResult);
            return true;
        } catch (Throwable th2) {
            wVResult.addData(TLogEventConst.PARAM_ERR_MSG, th2.getMessage());
            wVCallBackContext.error(wVResult);
            return false;
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getPerformanceInfo".equals(str)) {
            return getPerformanceInfo(str2, wVCallBackContext);
        }
        return false;
    }
}
