package com.taobao.metrickit.processor.battery;

import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.battery.BatteryCapacityCollectResult;
import com.taobao.metrickit.collector.battery.BatteryCapacityCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.processor.PeriodMetricProcessor;
import com.taobao.tao.log.TLog;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PowerConsumeProcessor extends PeriodMetricProcessor<BatteryCapacityCollector, BatteryCapacityCollectResult> {
    private static final String TAG = "MetricKit.BatteryMetric";
    private BatteryCapacityCollectResult lastCollectResult;

    public PowerConsumeProcessor(@NonNull MetricContext metricContext, @NonNull IDomainStorage iDomainStorage, @NonNull BatteryCapacityCollector batteryCapacityCollector) {
        super(metricContext, iDomainStorage, batteryCapacityCollector);
    }

    private void logBattery(@NonNull BatteryCapacityCollectResult batteryCapacityCollectResult) {
        if (batteryCapacityCollectResult.getChargeCounter() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", batteryCapacityCollectResult.getTypedOperation().getType());
            jSONObject.put("scrollDuration", batteryCapacityCollectResult.getTypedOperation().getScrollDuration());
            jSONObject.put("charging", batteryCapacityCollectResult.isCharging());
            jSONObject.put("chargeCounter", batteryCapacityCollectResult.getChargeCounter());
            TLog.loge(TAG, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public long getRepeatInterval(int i) {
        return i == 1 ? Switcher.getLong(Switcher.CONFIG_BG_BATTERY_COLLECT_INTERVAL, 180L) : Switcher.getLong(Switcher.CONFIG_FG_BATTERY_COLLECT_INTERVAL, 10L);
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public TimeUnit getRepeatIntervalTimeUnit() {
        return TimeUnit.SECONDS;
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public int[] getStartPeriodEvents() {
        return new int[]{0, 1};
    }

    @Override // com.taobao.metrickit.processor.PeriodMetricProcessor
    public int[] getStopPeriodEvents() {
        return new int[]{1, 0};
    }

    @Override // com.taobao.metrickit.processor.MetricProcessor
    public void doProcess(@NonNull BatteryCapacityCollectResult batteryCapacityCollectResult) {
        logBattery(batteryCapacityCollectResult);
        boolean zIsSkippedScroll = batteryCapacityCollectResult.getTypedOperation().isSkippedScroll(getRepeatInterval(batteryCapacityCollectResult.getEventType()) * 1000);
        if (this.lastCollectResult != null && !batteryCapacityCollectResult.isCharging() && !zIsSkippedScroll) {
            IDomainStorage subDomain = getStorage().getSubDomain(batteryCapacityCollectResult.getTypedOperation().getType());
            subDomain.getEditor().putLong("consumedChargeCounter", subDomain.getLong("consumedChargeCounter", 0L) + (this.lastCollectResult.getChargeCounter() - batteryCapacityCollectResult.getChargeCounter())).putLong("durationMs", subDomain.getLong("durationMs", 0L) + (batteryCapacityCollectResult.getCollectTime() - this.lastCollectResult.getCollectTime())).commit();
            this.lastCollectResult = batteryCapacityCollectResult;
            return;
        }
        TLog.loge(TAG, "lastCollectResult=" + this.lastCollectResult + " isCharging=" + batteryCapacityCollectResult.isCharging() + " isSkippedScroll=" + zIsSkippedScroll);
        this.lastCollectResult = batteryCapacityCollectResult;
    }
}
