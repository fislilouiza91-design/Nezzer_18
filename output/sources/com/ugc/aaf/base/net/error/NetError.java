package com.ugc.aaf.base.net.error;

import com.ugc.aaf.base.exception.AFException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetError extends AFException {
    public static final int CODE_NEED_AUTHORIZED = 401;
    protected static final int CODE_NETWORK_AVAILABLE = 2001;
    protected static final int CODE_NOT_LOGIN_ERROR = 2002;
    public static final int CODE_SERVER_AUTHFAILURE = 2006;
    public static final int CODE_SERVER_REFRESHTOKEN = 2005;
    public static final int CODE_SERVER_RESULT_ERROR = 2004;
    public static final int CODE_SERVER_STATUS_ERROR = 2003;
    public String apiName;
    private long duration;

    public NetError() {
        this.apiName = "";
        this.duration = 0L;
    }

    public static NetError build(int i12) {
        return new NetError(i12, "");
    }

    public String getApiName() {
        return this.apiName;
    }

    public int getCode() {
        return this.code;
    }

    public long getDuration() {
        return this.duration;
    }

    public void setApiName(String str) {
        this.apiName = str;
    }

    public void setCode(int i12) {
        this.code = i12;
    }

    public void setDuration(long j12) {
        this.duration = j12;
    }

    public static NetError build(int i12, String str) {
        return new NetError(i12, str);
    }

    public NetError(String str) {
        super(str);
        this.apiName = "";
        this.duration = 0L;
    }

    public NetError(String str, Throwable th2) {
        super(str, th2);
        this.apiName = "";
        this.duration = 0L;
    }

    public NetError(Throwable th2) {
        super(th2);
        this.apiName = "";
        this.duration = 0L;
    }

    public NetError(int i12, String str, String str2) {
        super(str);
        this.duration = 0L;
        this.code = i12;
        this.apiName = str2;
    }

    public NetError(int i12, String str, Throwable th2, String str2) {
        super(str, th2);
        this.duration = 0L;
        this.code = i12;
        this.apiName = str2;
    }

    public NetError(int i12, String str) {
        super(str);
        this.apiName = "";
        this.duration = 0L;
        this.code = i12;
    }
}
