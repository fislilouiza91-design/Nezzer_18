package com.taobao.message.kit.network;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.exception.NotSupportedException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class JsonObjectConvert2<T> implements JsonObjectConvert<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract T convert(JSONObject jSONObject) throws Exception;

    @Override // com.taobao.message.kit.network.JsonObjectConvert
    public final T convert(org.json.JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483005857")) {
            return (T) iSurgeon.surgeon$dispatch("-483005857", new Object[]{this, jSONObject});
        }
        throw new NotSupportedException("not support org jsonObject");
    }
}
