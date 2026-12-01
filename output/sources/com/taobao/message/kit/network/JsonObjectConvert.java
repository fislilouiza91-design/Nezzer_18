package com.taobao.message.kit.network;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface JsonObjectConvert<T> {
    T convert(JSONObject jSONObject) throws Exception;
}
