package com.taobao.opentracing.api.propagation;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TextMapExtractAdapter implements TextMapExtract {
    protected final Map<String, String> map;

    public TextMapExtractAdapter(Map<String, String> map) {
        this.map = map;
    }

    @Override // com.taobao.opentracing.api.propagation.TextMapExtract, java.lang.Iterable
    public Iterator<Map.Entry<String, String>> iterator() {
        return this.map.entrySet().iterator();
    }
}
