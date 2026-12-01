package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.pool.Reusable;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class Event implements Reusable {
    protected static final String EXTRA_KEY_BASE = "arg";
    public long begin = Long.MAX_VALUE;
    public long end = 0;
    public int eventId;
    public String extraArg;
    public String module;
    public String monitorPoint;

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        this.eventId = 0;
        this.module = null;
        this.monitorPoint = null;
        this.extraArg = null;
        this.begin = Long.MAX_VALUE;
        this.end = 0L;
    }

    public void commit(Long l10) {
        if (l10 == null) {
            l10 = Long.valueOf(System.currentTimeMillis() / 1000);
        }
        if (this.begin > l10.longValue()) {
            this.begin = l10.longValue();
        }
        if (this.end < l10.longValue()) {
            this.end = l10.longValue();
        }
    }

    public JSONObject dumpToJSONObject() {
        JSONObject jSONObject = (JSONObject) ii.a.f14043b.c(ReuseJSONObject.class, new Object[0]);
        jSONObject.put("page", (Object) this.module);
        jSONObject.put("monitorPoint", (Object) this.monitorPoint);
        jSONObject.put("begin", (Object) Long.valueOf(this.begin));
        jSONObject.put("end", (Object) Long.valueOf(this.end));
        String str = this.extraArg;
        if (str != null) {
            jSONObject.put(EXTRA_KEY_BASE, (Object) str);
        }
        return jSONObject;
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        Object obj;
        this.eventId = ((Integer) objArr[0]).intValue();
        this.module = (String) objArr[1];
        this.monitorPoint = (String) objArr[2];
        if (objArr.length <= 3 || (obj = objArr[3]) == null) {
            return;
        }
        this.extraArg = (String) obj;
    }
}
