package com.taobao.message.opensdk.component.msgflow.message;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MessageContentConverter<T> {
    T convert(Map<String, Object> map, Map<String, String> map2);
}
