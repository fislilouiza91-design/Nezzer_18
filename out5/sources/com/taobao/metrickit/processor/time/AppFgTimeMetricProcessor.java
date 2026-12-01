package com.taobao.metrickit.processor.time;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.time.AppTimeCollectResult;
import com.taobao.metrickit.collector.time.AppTimeCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.MetricProcessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AppFgTimeMetricProcessor extends MetricProcessor<AppTimeCollector, AppTimeCollectResult> {
    public AppFgTimeMetricProcessor(@NonNull MetricContext metricContext, @NonNull IDomainStorage iDomainStorage, @NonNull AppTimeCollector appTimeCollector) {
        super(metricContext, iDomainStorage, appTimeCollector);
        iDomainStorage.getEditor().putLong("processStartTime", metricContext.getProcessStartTime()).putLong("appLauncherStartTime", metricContext.getLauncherStartTime()).putLong("startupTimestampInterval", System.currentTimeMillis() - SystemClock.uptimeMillis()).commit();
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[]{1};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull AppTimeCollectResult appTimeCollectResult) {
        if (appTimeCollectResult.getCumulativeForegroundTime() == 0) {
            return;
        }
        IDomainStorage.Editor editor = getStorage().getEditor();
        editor.putLong("cumulativeForegroundTime", appTimeCollectResult.getCumulativeForegroundTime() + getStorage().getLong("cumulativeForegroundTime", 0L));
        editor.commit();
    }
}
