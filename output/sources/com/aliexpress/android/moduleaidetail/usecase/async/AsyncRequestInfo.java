package com.aliexpress.android.moduleaidetail.usecase.async;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AsyncRequestInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String apiMethod;

    @Nullable
    public String apiName;

    @Nullable
    public String apiVersion;

    @NonNull
    private LinkedHashMap<String, String> configParams = new LinkedHashMap<>();

    @Nullable
    public String mountedKey;

    @Nullable
    public JSONObject params;

    public AsyncRequestInfo() {
    }

    @NonNull
    public LinkedHashMap<String, String> getConfigParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148940951") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("-1148940951", new Object[]{this}) : this.configParams;
    }

    public boolean isHttp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-372756687") ? ((Boolean) iSurgeon.surgeon$dispatch("-372756687", new Object[]{this})).booleanValue() : "httpRequest".equals(this.apiName);
    }

    public void setConfigParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600205489")) {
            iSurgeon.surgeon$dispatch("-600205489", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject != null) {
            for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    this.configParams.put(entry.getKey(), entry.getValue().toString());
                }
            }
        }
    }

    public AsyncRequestInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject) {
        this.apiName = str;
        this.apiVersion = str2;
        this.mountedKey = str3;
        this.apiMethod = str4;
        this.params = jSONObject;
    }
}
