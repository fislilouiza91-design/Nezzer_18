package com.taobao.metrickit.context;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSON;
import com.taobao.monitor.performance.cpu.CpuInfo;
import com.taobao.tao.messagekit.base.network.MtopConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MetricKitPlugin extends WVApiPlugin {
    public static final String ACTION_GET_NUMBER_OF_CPUCORES = "getNumberOfCPUCores";
    public static final String ACTION_SET_MEMORY_REPEAT_INTERVAL = "setMemoryRepeatInterval";
    public static final String NAME = "MetricKitPlugin";

    private void getNumberOfCPUCores(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.addData("numberOfCPUCores", Integer.valueOf(CpuInfo.getNumberOfCPUCores()));
        wVCallBackContext.success(wVResult);
    }

    private void setMemoryRepeatInterval(String str, WVCallBackContext wVCallBackContext) {
        long jLongValue = JSON.parseObject(str).getLong("interval").longValue();
        if (jLongValue <= 0) {
            WVResult wVResult = new WVResult();
            wVResult.addData(MtopConnection.KEY_RESULT, "添加失败，请检查配置！");
            wVCallBackContext.error(wVResult);
        } else {
            Switcher.updateConfig(Switcher.CONFIG_MEMORY_REPEAT_INTERVAL, jLongValue);
            WVResult wVResult2 = new WVResult();
            wVResult2.addData(MtopConnection.KEY_RESULT, "添加成功，重启/前后台切换后生效～");
            wVCallBackContext.success(wVResult2);
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (ACTION_SET_MEMORY_REPEAT_INTERVAL.equals(str)) {
            setMemoryRepeatInterval(str2, wVCallBackContext);
            return false;
        }
        if (!ACTION_GET_NUMBER_OF_CPUCORES.equals(str)) {
            return false;
        }
        getNumberOfCPUCores(str2, wVCallBackContext);
        return false;
    }
}
