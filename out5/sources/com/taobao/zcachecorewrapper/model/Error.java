package com.taobao.zcachecorewrapper.model;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class Error implements Serializable {
    public int errCode;
    public String errMsg;

    public Error(com.taobao.zcache.Error error) {
        if (error == null) {
            this.errCode = 0;
            this.errMsg = null;
        } else {
            this.errCode = error.getCode();
            this.errMsg = error.getMessage();
        }
    }
}
