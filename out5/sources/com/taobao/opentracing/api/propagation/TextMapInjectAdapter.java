package com.taobao.opentracing.api.propagation;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TextMapInjectAdapter implements TextMapInject {
    protected final Map<String, ? super String> map;

    public TextMapInjectAdapter(Map<String, ? super String> map) {
        this.map = map;
    }

    @Override // com.taobao.opentracing.api.propagation.TextMapInject
    public void put(String str, String str2) {
        this.map.put(str, str2);
    }
}
