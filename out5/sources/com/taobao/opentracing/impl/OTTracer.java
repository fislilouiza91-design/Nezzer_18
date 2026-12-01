package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.References;
import com.taobao.opentracing.api.Scope;
import com.taobao.opentracing.api.ScopeManager;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.Tracer;
import com.taobao.opentracing.api.propagation.Format;
import com.taobao.opentracing.api.tag.Tag;
import com.taobao.opentracing.impl.exception.UnsupportedFormatException;
import com.taobao.opentracing.impl.propagation.BinaryCodec;
import com.taobao.opentracing.impl.propagation.Codec;
import com.taobao.opentracing.impl.propagation.TextMapCodec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OTTracer implements Tracer {
    private Map<Format<?>, Codec<?>> formatCodecs;
    private Logger logger;
    private ScopeManager scopeManager;

    public class OTSpanBuilder implements Tracer.SpanBuilder {
        private String operationName;
        private long startTimeMicroseconds;
        private List<Reference> references = Collections.EMPTY_LIST;
        private final Map<String, Object> tags = new HashMap();
        private boolean ignoreActiveSpan = false;

        public OTSpanBuilder(String str) {
            this.operationName = str;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder addReference(String str, SpanContext spanContext) {
            if (this.references != null) {
                OTSpanContext oTSpanContext = (OTSpanContext) spanContext;
                if (References.CHILD_OF.equals(str) || References.FOLLOWS_FROM.equals(str)) {
                    if (this.references.isEmpty()) {
                        this.references = Collections.singletonList(new Reference(oTSpanContext, str));
                        return this;
                    }
                    if (this.references.size() == 1) {
                        this.references = new ArrayList(this.references);
                    }
                    this.references.add(new Reference(oTSpanContext, str));
                    return this;
                }
            }
            return this;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder asChildOf(SpanContext spanContext) {
            return addReference(References.CHILD_OF, spanContext);
        }

        public List<Reference> getReferences() {
            return this.references;
        }

        public long getStartTimeMicroseconds() {
            return this.startTimeMicroseconds;
        }

        public Map<String, Object> getTags() {
            return this.tags;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder ignoreActiveSpan() {
            this.ignoreActiveSpan = true;
            return this;
        }

        public boolean isIgnoreActiveSpan() {
            return this.ignoreActiveSpan;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Span start() {
            if (this.startTimeMicroseconds <= 0) {
                this.startTimeMicroseconds = OTSpan.nowMicros();
            }
            if (this.references.isEmpty() && !this.ignoreActiveSpan && OTTracer.this.scopeManager.activeSpan() != null) {
                asChildOf(OTTracer.this.scopeManager.activeSpan());
            }
            return new OTSpan(OTTracer.this, this.operationName, this.startTimeMicroseconds, this.tags, this.references);
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder withStartTimestamp(long j) {
            this.startTimeMicroseconds = j;
            return this;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder withTag(String str, String str2) {
            this.tags.put(str, str2);
            return this;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder asChildOf(Span span) {
            return addReference(References.CHILD_OF, span != null ? span.context() : null);
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder withTag(String str, boolean z) {
            this.tags.put(str, Boolean.valueOf(z));
            return this;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public Tracer.SpanBuilder withTag(String str, Number number) {
            this.tags.put(str, number);
            return this;
        }

        @Override // com.taobao.opentracing.api.Tracer.SpanBuilder
        public <T> Tracer.SpanBuilder withTag(Tag<T> tag, T t) {
            if (tag != null && tag.getKey() != null) {
                this.tags.put(tag.getKey(), t);
            }
            return this;
        }
    }

    public OTTracer() {
        this(new OTScopeManager());
    }

    @Override // com.taobao.opentracing.api.Tracer
    public Scope activateSpan(Span span) {
        return this.scopeManager.activate(span);
    }

    @Override // com.taobao.opentracing.api.Tracer
    public Span activeSpan() {
        return this.scopeManager.activeSpan();
    }

    @Override // com.taobao.opentracing.api.Tracer
    public <C> SpanContext extract(Format<C> format, C c) {
        Codec<?> codec = this.formatCodecs.get(format);
        if (codec != null) {
            return codec.extract(c);
        }
        throw new UnsupportedFormatException(format);
    }

    @Override // com.taobao.opentracing.api.Tracer
    public <T> void inject(SpanContext spanContext, Format<T> format, T t) {
        Codec<?> codec = this.formatCodecs.get(format);
        if (codec == null) {
            throw new UnsupportedFormatException(format);
        }
        codec.inject((OTSpanContext) spanContext, t);
    }

    @Override // com.taobao.opentracing.api.Tracer
    public Logger logger() {
        if (this.logger == null) {
            this.logger = new OTLogger();
        }
        return this.logger;
    }

    @Override // com.taobao.opentracing.api.Tracer
    public void registerLogger(Logger logger) {
        if (logger == null) {
            return;
        }
        this.logger = logger;
    }

    @Override // com.taobao.opentracing.api.Tracer
    public ScopeManager scopeManager() {
        return this.scopeManager;
    }

    public OTTracer(ScopeManager scopeManager) {
        HashMap map = new HashMap();
        this.formatCodecs = map;
        map.put(Format.Builtin.TEXT_MAP, new TextMapCodec(false));
        this.formatCodecs.put(Format.Builtin.HTTP_HEADERS, new TextMapCodec(true));
        this.formatCodecs.put(Format.Builtin.BINARY, new BinaryCodec());
        this.scopeManager = scopeManager;
    }

    @Override // com.taobao.opentracing.api.Tracer
    public OTSpanBuilder buildSpan(String str) {
        return new OTSpanBuilder(str);
    }
}
