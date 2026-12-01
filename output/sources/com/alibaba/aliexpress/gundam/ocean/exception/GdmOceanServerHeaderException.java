package com.alibaba.aliexpress.gundam.ocean.exception;

import com.alibaba.ability.result.ExecuteError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmOceanServerHeaderException extends GdmBaseException {
    public String apiName;
    public String code;
    public String serverErrorCode;
    public String traceId;

    private GdmOceanServerHeaderException() {
    }

    private GdmOceanServerHeaderException(Throwable th2) {
        super(th2);
    }

    public GdmOceanServerHeaderException(String str, String str2) {
        super(str);
        this.code = ExecuteError.abilityInternalError;
        this.apiName = str2;
    }

    public GdmOceanServerHeaderException(String str, String str2, String str3) {
        super(str2);
        this.code = str;
        this.apiName = str3;
    }

    public GdmOceanServerHeaderException(String str, String str2, String str3, String str4) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.apiName = str4;
    }

    public GdmOceanServerHeaderException(String str, String str2, String str3, String str4, String str5) {
        super(str2);
        this.code = str;
        this.serverErrorCode = str3;
        this.traceId = str4;
        this.apiName = str5;
    }
}
