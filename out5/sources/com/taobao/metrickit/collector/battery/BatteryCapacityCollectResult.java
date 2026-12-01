package com.taobao.metrickit.collector.battery;

import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.a;
import com.taobao.metrickit.collector.DefaultCollectorResult;
import com.taobao.metrickit.collector.opt.TypedOperation;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatteryCapacityCollectResult extends DefaultCollectorResult {
    private final long chargeCounter;
    private final long collectTime;
    private long currentNow;
    private final boolean isCharging;
    private final TypedOperation typedOperation;

    public BatteryCapacityCollectResult(int i, @NonNull Map<String, ?> map, @NonNull TypedOperation typedOperation, long j, boolean z, long j2) {
        super(i, map);
        this.typedOperation = typedOperation;
        this.chargeCounter = j;
        this.isCharging = z;
        this.collectTime = j2;
    }

    public long getChargeCounter() {
        return this.chargeCounter;
    }

    public long getCollectTime() {
        return this.collectTime;
    }

    @NonNull
    public TypedOperation getTypedOperation() {
        return this.typedOperation;
    }

    public boolean isCharging() {
        return this.isCharging;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatteryCapacityCollectResult{collectTime=");
        sb.append(this.collectTime);
        sb.append(", typedOperation=");
        sb.append(this.typedOperation);
        sb.append(", isCharging=");
        sb.append(this.isCharging);
        sb.append(", chargeCounter=");
        sb.append(this.chargeCounter);
        sb.append(", currentNow=");
        return a.b(sb, this.currentNow, '}');
    }
}
