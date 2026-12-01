package com.taobao.message.kit.network;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEFAULT_VERSION = "1.0";

    @NonNull
    private final String mApi;

    @NonNull
    private final String mVersion;

    public IMMtopRequest(@NonNull String str) {
        this(str, "1.0");
    }

    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "853225424") ? (Map) iSurgeon.surgeon$dispatch("853225424", new Object[]{this}) : new a();
    }

    public final Request toRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522390632")) {
            return (Request) iSurgeon.surgeon$dispatch("522390632", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.mApi)) {
            throw new IllegalArgumentException("api is empty");
        }
        Request request = new Request(this.mApi, this.mVersion);
        for (Map.Entry<String, Object> entry : getParams().entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                request.addParam(entry.getKey(), value instanceof String ? (String) value : JSON.toJSONString(value));
            }
        }
        return request;
    }

    public IMMtopRequest(@NonNull String str, @Nullable String str2) {
        this.mApi = str;
        this.mVersion = TextUtils.isEmpty(str2) ? "1.0" : str2;
    }
}
