package mtopsdk.mtop.util;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 8852253200756618077L;
    protected String errCode;
    protected String errInfo;
    protected String errType;
    protected T model;
    protected int statusCode;
    protected boolean success;

    public Result(T t7) {
        this.success = true;
        this.model = t7;
    }

    public String getErrCode() {
        return this.errCode;
    }

    public String getErrInfo() {
        return this.errInfo;
    }

    public String getErrType() {
        return this.errType;
    }

    public T getModel() {
        return this.model;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setErrCode(String str) {
        this.errCode = str;
    }

    public void setErrInfo(String str) {
        this.errInfo = str;
    }

    public void setErrType(String str) {
        this.errType = str;
    }

    public void setModel(T t7) {
        this.model = t7;
    }

    public void setStatusCode(int i12) {
        this.statusCode = i12;
    }

    public void setSuccess(boolean z12) {
        this.success = z12;
    }

    public Result() {
        this.success = true;
    }

    public Result(boolean z12, String str, String str2) {
        this(z12, null, str, str2);
    }

    public Result(boolean z12, String str, String str2, String str3) {
        this.success = z12;
        this.errType = str;
        this.errCode = str2;
        this.errInfo = str3;
    }
}
