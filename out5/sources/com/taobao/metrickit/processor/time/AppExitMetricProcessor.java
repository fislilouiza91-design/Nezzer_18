package com.taobao.metrickit.processor.time;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.metrickit.collector.time.ApplicationExitCollectResult;
import com.taobao.metrickit.collector.time.ApplicationExitCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.MetricProcessor;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.statistics.TLogEventConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 30)
public class AppExitMetricProcessor extends MetricProcessor<ApplicationExitCollector, ApplicationExitCollectResult> {
    private static final String TAG = "MetricKit.AppExitMetric";

    public AppExitMetricProcessor(@NonNull MetricContext metricContext, @NonNull IDomainStorage iDomainStorage, @NonNull ApplicationExitCollector applicationExitCollector) {
        super(metricContext, iDomainStorage, applicationExitCollector);
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[]{16};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull ApplicationExitCollectResult applicationExitCollectResult) {
        if (applicationExitCollectResult == ApplicationExitCollectResult.DEFAULT) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.uptimeMillis();
        IDomainStorage.Editor editor = getStorage().getEditor();
        editor.putString("packageName", applicationExitCollectResult.getPackageName());
        editor.putLong("exitTime", applicationExitCollectResult.getTimestamp() - jCurrentTimeMillis);
        editor.putLong("exitTimestampInterval", jCurrentTimeMillis);
        editor.putInt(IpcMessageConstants.EXTRA_PID, applicationExitCollectResult.getPid());
        editor.putString(TLogEventConst.PARAM_UPLOAD_REASON, applicationExitCollectResult.getReason());
        editor.putString("subReason", applicationExitCollectResult.getSubReason());
        editor.putInt("status", applicationExitCollectResult.getStatus());
        editor.putString("description", applicationExitCollectResult.getDescription());
        editor.putLong("pss", applicationExitCollectResult.getPss());
        editor.putLong("rss", applicationExitCollectResult.getRss());
        editor.commit();
        TLog.loge(TAG, applicationExitCollectResult.toString());
    }
}
