package com.taobao.opentracing.api;

import com.taobao.opentracing.api.propagation.Format;
import com.taobao.opentracing.api.tag.Tag;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Tracer {

    public interface SpanBuilder {
        SpanBuilder addReference(String str, SpanContext spanContext);

        SpanBuilder asChildOf(Span span);

        SpanBuilder asChildOf(SpanContext spanContext);

        SpanBuilder ignoreActiveSpan();

        Span start();

        SpanBuilder withStartTimestamp(long j12);

        <T> SpanBuilder withTag(Tag<T> tag, T t7);

        SpanBuilder withTag(String str, Number number);

        SpanBuilder withTag(String str, String str2);

        SpanBuilder withTag(String str, boolean z12);
    }

    Scope activateSpan(Span span);

    Span activeSpan();

    SpanBuilder buildSpan(String str);

    <C> SpanContext extract(Format<C> format, C c12);

    <C> void inject(SpanContext spanContext, Format<C> format, C c12);

    Logger logger();

    void registerLogger(Logger logger);

    ScopeManager scopeManager();
}
