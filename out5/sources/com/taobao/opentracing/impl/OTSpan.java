package com.taobao.opentracing.impl;

import android.text.TextUtils;
import androidx.concurrent.futures.a;
import com.taobao.opentracing.api.References;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.tag.Tag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OTSpan implements Span {
    public static final String ROOT_SPAN_ID = "0";
    private static Map<String, Integer> childIndexRecords = new ConcurrentHashMap();
    private OTSpanContext context;
    private long durationMicroseconds;
    private long finishTimeMicroseconds;
    private boolean finished;
    private volatile String operationName;
    private List<Reference> references;
    private long startTimeMicroseconds;
    private Map<String, Object> tags;
    private OTTracer tracer;

    public OTSpan(OTTracer oTTracer, String str, long j, Map<String, Object> map, List<Reference> list) {
        this.finished = false;
        this.operationName = str;
        this.references = list != null ? new ArrayList(list) : null;
        this.tags = map != null ? new HashMap(map) : new HashMap();
        this.startTimeMicroseconds = j;
        this.tracer = oTTracer;
        if (list == null || list.isEmpty()) {
            this.context = createNewSpanContext();
            childIndexRecords.put(this.context.toTraceId() + this.context.toSpanId(), 0);
            return;
        }
        this.context = createChildSpanContext();
        if (isRootSpan()) {
            this.finished = true;
            return;
        }
        childIndexRecords.put(this.context.toTraceId() + this.context.toSpanId(), 0);
    }

    public static long checkTimeMicros(Long l) {
        return (l == null || l.longValue() <= 0) ? nowMicros() : l.longValue();
    }

    private OTSpanContext createChildSpanContext() {
        Reference reference = this.references.get(0);
        for (Reference reference2 : this.references) {
            if (References.CHILD_OF.equals(reference2.getReferenceType()) && !References.CHILD_OF.equals(reference.getReferenceType())) {
                reference = reference2;
                break;
            }
        }
        OTSpanContext spanContext = reference.getSpanContext();
        if (References.FOLLOWS_FROM.equals(reference.getReferenceType())) {
            int iLastIndexOf = spanContext.toSpanId().lastIndexOf(".");
            if (iLastIndexOf == -1) {
                return createNewSpanContext();
            }
            spanContext = new OTSpanContext(spanContext.toTraceId(), spanContext.toSpanId().substring(0, iLastIndexOf), spanContext.baggage());
        }
        int iNextChildIndex = nextChildIndex(spanContext);
        if (iNextChildIndex <= 0) {
            return createNewSpanContext();
        }
        return new OTSpanContext(spanContext.toTraceId(), spanContext.toSpanId() + "." + iNextChildIndex, spanContext.baggage());
    }

    private OTSpanContext createNewSpanContext() {
        return new OTSpanContext(Utils.traceId(), "0", null);
    }

    public static int nextChildIndex(OTSpanContext oTSpanContext) {
        if (oTSpanContext == null) {
            return 0;
        }
        String str = oTSpanContext.toTraceId() + oTSpanContext.toSpanId();
        Integer num = childIndexRecords.get(str);
        if (num == null) {
            return -1;
        }
        int iIntValue = num.intValue() + 1;
        childIndexRecords.put(str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public static long nowMicros() {
        return System.currentTimeMillis();
    }

    private Span setTagInternal(String str, Object obj) {
        this.tags.put(str, obj);
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public SpanContext context() {
        return this.context;
    }

    @Override // com.taobao.opentracing.api.Span
    public void finish() {
        finish(nowMicros());
    }

    @Override // com.taobao.opentracing.api.Span
    public long finishTime() {
        return this.finishTimeMicroseconds;
    }

    @Override // com.taobao.opentracing.api.Span
    public String getBaggageItem(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.context.getBaggageItem(str);
    }

    public long getDurationMicroseconds() {
        return this.durationMicroseconds;
    }

    public Object getTagItem(String str) {
        Object obj;
        synchronized (this) {
            obj = this.tags.get(str);
        }
        return obj;
    }

    public boolean isFinished() {
        boolean z;
        synchronized (this) {
            z = this.finished;
        }
        return z;
    }

    public boolean isRootSpan() {
        return "0".equalsIgnoreCase(context().toSpanId());
    }

    @Override // com.taobao.opentracing.api.Span
    public Span log(Map<String, ?> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder("fields={");
            boolean z = true;
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                z = false;
            }
            sb.append("}");
            this.tracer.logger().releaseLog(this, sb.toString());
        }
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public String operationName() {
        return this.operationName;
    }

    public void removeChildIndexRecord(OTSpanContext oTSpanContext) {
        if (oTSpanContext == null) {
            return;
        }
        childIndexRecords.remove(oTSpanContext.toTraceId() + oTSpanContext.toSpanId());
    }

    @Override // com.taobao.opentracing.api.Span
    public Span setBaggageItem(String str, String str2) {
        this.context.setBaggageItem(str, str2);
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public Span setOperationName(String str) {
        this.operationName = str;
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, String str2) {
        return setTagInternal(str, str2);
    }

    @Override // com.taobao.opentracing.api.Span
    public long startTime() {
        return this.startTimeMicroseconds;
    }

    @Override // com.taobao.opentracing.api.Span
    public Map<String, ?> tags() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.tags);
        }
        return map;
    }

    public String toString() {
        return this.context.toString() + " - " + this.operationName;
    }

    public OTTracer tracer() {
        return this.tracer;
    }

    @Override // com.taobao.opentracing.api.Span
    public void finish(long j) {
        if (j < 0) {
            j = nowMicros();
        }
        synchronized (this) {
            try {
                if (this.finished) {
                    return;
                }
                this.finished = true;
                this.finishTimeMicroseconds = j;
                this.durationMicroseconds = j - this.startTimeMicroseconds;
                removeChildIndexRecord(this.context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, boolean z) {
        return setTagInternal(str, Boolean.valueOf(z));
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, Number number) {
        return setTagInternal(str, number);
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized <T> Span setTag(Tag<T> tag, T t) {
        return setTagInternal(tag.getKey(), t);
    }

    @Override // com.taobao.opentracing.api.Span
    public Span log(long j, Map<String, ?> map) {
        StringBuilder sbA = a.a(j, "timestampMicroseconds=", ", fields={");
        boolean z = true;
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            if (!z) {
                sbA.append(", ");
            }
            sbA.append(entry.getKey());
            sbA.append("=");
            sbA.append(entry.getValue());
            z = false;
        }
        sbA.append("}");
        this.tracer.logger().releaseLog(this, sbA.toString());
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public Span log(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.tracer.logger().releaseLog(this, "event=" + str);
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public Span log(long j, String str) {
        this.tracer.logger().releaseLog(this, "timestampMicroseconds=" + j + ", event=" + str);
        return this;
    }
}
