package com.taobao.zcache;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class ResourceResponse {
    public static final String ZCacheInfoHeader = "X-ZCache-Info";
    private final boolean _canFallback;
    private final boolean _isAllFromCache;
    private final int _statusCode;
    private final byte[] data;
    private final Error error;
    private final Map<String, String> header;
    private final String md5;

    public ResourceResponse(byte[] bArr, String str, Map<String, String> map, Error error, boolean z12, int i12, boolean z13) {
        this.data = bArr;
        this.md5 = str;
        this.header = map;
        this.error = error;
        this._isAllFromCache = z12;
        this._statusCode = i12;
        this._canFallback = z13;
    }

    public static ResourceResponse getErrorResponse(@NonNull Error error) {
        HashMap map = new HashMap();
        map.put("X-ZCache-Info", "none," + error.getCode());
        return new ResourceResponse(null, null, map, error, false, 404, true);
    }

    public boolean canFallback() {
        return this._canFallback;
    }

    public byte[] getData() {
        return this.data;
    }

    public Error getError() {
        return this.error;
    }

    public Map<String, String> getHeader() {
        return this.header;
    }

    public String getMD5() {
        return this.md5;
    }

    @Deprecated
    public boolean is404() {
        return !this._canFallback;
    }

    public boolean isAllFromCache() {
        return this._isAllFromCache;
    }

    public int statusCode() {
        return this._statusCode;
    }
}
