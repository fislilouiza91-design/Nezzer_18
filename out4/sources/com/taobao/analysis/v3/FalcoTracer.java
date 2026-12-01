package com.taobao.analysis.v3;

import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.tag.Tag;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoTracer extends com.taobao.opentracing.api.Tracer {

    public interface FalcoSpanBuilder extends com.taobao.opentracing.api.Tracer.SpanBuilder {
        FalcoSpanBuilder addReference(String str, SpanContext spanContext);

        FalcoSpanBuilder asChildOf(Span span);

        FalcoSpanBuilder asChildOf(SpanContext spanContext);

        FalcoSpanBuilder ignoreActiveSpan();

        FalcoSpan start();

        FalcoAbilitySpan startAbilitySpan();

        FalcoBusinessSpan startBusinessSpan();

        FalcoContainerSpan startContainerSpan();

        FalcoNetworkAbilitySpan startNetworkAbilitySpan();

        FalcoSpanBuilder withStartTimestamp(long j);

        <T> FalcoSpanBuilder withTag(Tag<T> tag, T t);

        FalcoSpanBuilder withTag(String str, Number number);

        FalcoSpanBuilder withTag(String str, String str2);

        FalcoSpanBuilder withTag(String str, boolean z);
    }

    FalcoScope activateSpan(Span span);

    FalcoSpan activeSpan();

    FalcoSpanBuilder buildSpan(String str, String str2);

    void disableUTReport(String str);

    SpanContext extractMapToContext(Map<String, String> map);

    Map<String, String> injectContextToMap(SpanContext spanContext);

    FalcoMetrics metrics();

    void registerMetrics(FalcoMetrics falcoMetrics);

    FalcoScopeManager scopeManager();
}
