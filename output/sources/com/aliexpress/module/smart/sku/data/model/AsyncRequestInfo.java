package com.aliexpress.module.smart.sku.data.model;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AsyncRequestInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String apiMethod;

    @Nullable
    public String apiName;

    @Nullable
    public String apiVersion;

    @NotNull
    private LinkedHashMap<String, String> configParams = new LinkedHashMap<>();

    @Nullable
    public String mountedKey;

    @Nullable
    public JSONObject params;

    public AsyncRequestInfo() {
    }

    @NotNull
    public LinkedHashMap<String, String> getConfigParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2043569371") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("-2043569371", new Object[]{this}) : this.configParams;
    }

    public boolean isHttp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767934453") ? ((Boolean) iSurgeon.surgeon$dispatch("1767934453", new Object[]{this})).booleanValue() : TextUtils.equals("httpRequest", this.apiName);
    }

    public void setConfigParams(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455459565")) {
            iSurgeon.surgeon$dispatch("-455459565", new Object[]{this, jSONObject});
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
