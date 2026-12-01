package com.taobao.opentracing.impl;

import android.text.TextUtils;
import com.taobao.opentracing.api.SpanContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OTSpanContext implements SpanContext {
    private final Map<String, String> baggage;
    private final String spanId;
    private final String traceId;

    public OTSpanContext(String str, String str2, Map<String, String> map) {
        this.baggage = map != null ? new HashMap(map) : new HashMap();
        this.traceId = str;
        this.spanId = str2;
    }

    public Map<String, String> baggage() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.baggage);
        }
        return map;
    }

    public int baggageCount() {
        int size;
        synchronized (this) {
            size = this.baggage.size();
        }
        return size;
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public Iterable<Map.Entry<String, String>> baggageItems() {
        Set setEntrySet;
        synchronized (this) {
            setEntrySet = new HashMap(this.baggage).entrySet();
        }
        return setEntrySet;
    }

    public String getBaggageItem(String str) {
        String str2;
        synchronized (this) {
            str2 = this.baggage.get(str);
        }
        return str2;
    }

    public void setBaggageItem(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.baggage.remove(str);
                } else {
                    this.baggage.put(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public String toSpanId() {
        return this.spanId;
    }

    public String toString() {
        return "traceId:" + this.traceId + ", spanId:" + this.spanId;
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public String toTraceId() {
        return this.traceId;
    }
}
