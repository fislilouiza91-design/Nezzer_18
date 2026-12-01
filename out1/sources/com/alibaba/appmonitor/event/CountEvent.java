package com.alibaba.appmonitor.event;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CountEvent extends Event {
    public int count;
    public double value;

    public synchronized void addValue(double d10, Long l10) {
        this.value += d10;
        this.count++;
        super.commit(l10);
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        jSONObjectDumpToJSONObject = super.dumpToJSONObject();
        jSONObjectDumpToJSONObject.put("count", (Object) Integer.valueOf(this.count));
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
