package com.taobao.opentracing.api.tag;

import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BooleanTag extends AbstractTag<Boolean> {
    public BooleanTag(String str) {
        super(str);
    }

    @Override // com.taobao.opentracing.api.tag.AbstractTag, com.taobao.opentracing.api.tag.Tag
    public void set(Span span, Boolean bool) {
        span.setTag(this.key, bool.booleanValue());
    }
}
