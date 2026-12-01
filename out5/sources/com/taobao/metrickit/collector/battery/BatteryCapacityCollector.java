package com.taobao.metrickit.collector.battery;

import android.app.Application;
import android.os.BatteryManager;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.taobao.metrickit.collector.opt.TypedOperation;
import com.taobao.metrickit.collector.opt.TypedOperationCollector;
import com.taobao.metrickit.utils.CollectionUtils;
import com.taobao.tao.log.TLog;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 21)
public class BatteryCapacityCollector extends TypedOperationCollector<BatteryCapacityCollectResult> {
    private static final String TAG = "MetricKit.BatteryCollector";

    @Nullable
    private final BatteryManager batteryManager;
    Boolean isCharging;
    boolean receiveDisconnect = false;

    public BatteryCapacityCollector(Application application) {
        this.batteryManager = (BatteryManager) application.getSystemService("batterymanager");
    }

    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector
    @NonNull
    public /* bridge */ /* synthetic */ BatteryCapacityCollectResult doCollect(@NonNull TypedOperation typedOperation, int i, @NonNull Map map) {
        return doCollect(typedOperation, i, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector, com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public int[] getInputEvents() {
        return CollectionUtils.concat(super.getInputEvents(), new int[]{90, 91});
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector, com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onInputEvent(int i, @NonNull Map<String, ?> map) {
        super.onInputEvent(i, map);
        if (i == 90) {
            this.isCharging = Boolean.TRUE;
        } else {
            if (i != 91) {
                return;
            }
            if (this.isCharging == null) {
                this.isCharging = Boolean.FALSE;
            } else {
                this.receiveDisconnect = true;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.metrickit.collector.opt.TypedOperationCollector
    @NonNull
    public BatteryCapacityCollectResult doCollect(@NonNull TypedOperation typedOperation, int i, @NonNull Map<String, ?> map) {
        TypedOperation typedOperation2;
        int i2;
        Map<String, ?> map2;
        BatteryManager batteryManager = this.batteryManager;
        BatteryCapacityCollectResult batteryCapacityCollectResult = null;
        if (batteryManager != null) {
            try {
                typedOperation2 = typedOperation;
                i2 = i;
                map2 = map;
                try {
                    batteryCapacityCollectResult = new BatteryCapacityCollectResult(i2, map2, typedOperation2, batteryManager.getLongProperty(1), this.isCharging.booleanValue(), SystemClock.uptimeMillis());
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    TLog.loge(TAG, th2.getMessage(), th2);
                }
            } catch (Throwable th3) {
                th = th3;
                typedOperation2 = typedOperation;
                i2 = i;
                map2 = map;
            }
            if (this.receiveDisconnect) {
                this.receiveDisconnect = false;
                this.isCharging = Boolean.FALSE;
            }
        } else {
            typedOperation2 = typedOperation;
            i2 = i;
            map2 = map;
        }
        if (batteryCapacityCollectResult != null) {
            return batteryCapacityCollectResult;
        }
        TypedOperation typedOperation3 = typedOperation2;
        return new BatteryCapacityCollectResult(i2, map2, typedOperation3, 0L, true, SystemClock.uptimeMillis());
    }
}
