package com.alibaba.appmonitor.event;

import com.alibaba.fastjson.JSONObject;
import com.taobao.message.ripple.constant.RippleMonitorConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CountEvent extends Event {
    public int count;
    public double value;

    public synchronized void addValue(double d12, Long l12) {
        this.value += d12;
        this.count++;
        super.commit(l12);
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        jSONObjectDumpToJSONObject = super.dumpToJSONObject();
        jSONObjectDumpToJSONObject.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, (Object) Integer.valueOf(this.count));
        jSONObjectDumpToJSONObject.put("value", (Object) Double.valueOf(this.value));
        return jSONObjectDumpToJSONObject;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void fill(Object... objArr) {
        super.fill(objArr);
        this.value = 0.0d;
        this.count = 0;
    }
}
