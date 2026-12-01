package com.taobao.analysis.v3;

import anet.channel.util.ALog;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class DefaultFalcoMetricsImpl implements FalcoMetrics {
    private static final String TAG = "falco.DefaultFalcoMetrics";
    private static boolean appMonitorValid = false;

    public DefaultFalcoMetricsImpl() {
        try {
            appMonitorValid = true;
        } catch (Exception unused) {
            appMonitorValid = false;
            ALog.e(TAG, "AppMonitor not support.", (String) null, new Object[0]);
        }
    }

    @Override // com.taobao.analysis.v3.FalcoMetrics
    public void onCommit(String str, String str2, Map<String, Double> map, Map<String, String> map2) {
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setMap(map2);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            for (Map.Entry<String, Double> entry : map.entrySet()) {
                measureValueSetCreate.setValue(entry.getKey(), entry.getValue().doubleValue());
            }
            AppMonitor.Stat.commit(str, str2, dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.analysis.v3.FalcoMetrics
    public void onRegister(String str, String str2, Set<String> set, Set<String> set2) {
        if (appMonitorValid) {
            try {
                AppMonitor.register(str, str2, MeasureSet.create(set), DimensionSet.create(set2));
            } catch (Throwable unused) {
            }
        }
    }
}
