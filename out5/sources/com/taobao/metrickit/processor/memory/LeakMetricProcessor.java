package com.taobao.metrickit.processor.memory;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.memory.leak.KeyedWeakReference;
import com.taobao.metrickit.collector.memory.leak.ReachabilityObjectCollector;
import com.taobao.metrickit.collector.memory.leak.ReachabilityObjectCollectorResult;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.MetricProcessor;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.log.TLog;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LeakMetricProcessor extends MetricProcessor<ReachabilityObjectCollector, ReachabilityObjectCollectorResult> {
    private static final String TAG = "MetricKit.LeakMetricProcessor";

    public LeakMetricProcessor(@NonNull MetricContext metricContext, @NonNull IDomainStorage iDomainStorage, @NonNull ReachabilityObjectCollector reachabilityObjectCollector) {
        super(metricContext, iDomainStorage, reachabilityObjectCollector);
    }

    private void logLeak(@NonNull List<KeyedWeakReference> list, long j) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "ALIVE_OBJECTS");
            jSONObject.put("checkUpTime", j);
            JSONArray jSONArray = new JSONArray();
            for (KeyedWeakReference keyedWeakReference : list) {
                if (keyedWeakReference.get() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("object", keyedWeakReference.getClassStr());
                    jSONObject2.put("tag", keyedWeakReference.getTag());
                    jSONObject2.put("watchTime", jUptimeMillis - keyedWeakReference.getWatchUptimeMillis());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(ImageStrategyConfig.DETAIL, jSONArray);
            TLog.loge(TAG, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public int[] getProcessEvents() {
        return new int[]{1};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull ReachabilityObjectCollectorResult reachabilityObjectCollectorResult) {
        logLeak(reachabilityObjectCollectorResult.getLeakObjList(), reachabilityObjectCollectorResult.getStatsCollectTime());
    }
}
