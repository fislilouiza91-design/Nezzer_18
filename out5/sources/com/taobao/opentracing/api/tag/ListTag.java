package com.taobao.opentracing.api.tag;

import com.taobao.opentracing.api.Span;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListTag extends AbstractTag<List<?>> {
    public ListTag(String str) {
        super(str);
    }

    @Override // com.taobao.opentracing.api.tag.AbstractTag, com.taobao.opentracing.api.tag.Tag
    public void set(Span span, List<?> list) {
        span.setTag(this, list);
    }
}
