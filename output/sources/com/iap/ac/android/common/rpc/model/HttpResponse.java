package com.iap.ac.android.common.rpc.model;

import androidx.annotation.Nullable;
import com.iap.ac.android.common.json.JsonUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpResponse implements Serializable {

    @Nullable
    public final byte[] data;

    @Nullable
    public final Map<String, List<String>> headers;
    public final int statusCode;

    @Nullable
    public final String statusMessage;

    public HttpResponse(int i12, @Nullable String str, @Nullable byte[] bArr, @Nullable Map<String, List<String>> map) {
        this.statusCode = i12;
        this.statusMessage = str;
        this.data = bArr;
        this.headers = map;
    }

    @Nullable
    private String getDataString() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr);
        } catch (Exception unused) {
            return Arrays.toString(this.data);
        }
    }

    public String toString() {
        return "{\"statusCode\": " + this.statusCode + ",\"statusMessage\": \"" + this.statusMessage + "\",\"data\": " + getDataString() + ",\"headers\": " + JsonUtils.toJson(this.headers) + "}";
    }
}
