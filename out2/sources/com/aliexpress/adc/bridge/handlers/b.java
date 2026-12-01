package com.aliexpress.adc.bridge.handlers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import vp.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public interface a {
        void a(ADCErrorType aDCErrorType, @NonNull String str);

        void onSuccess(@Nullable JSONObject jSONObject);
    }

    void a(@NonNull a aVar, @NonNull jq.c cVar, @NonNull g gVar);
}
