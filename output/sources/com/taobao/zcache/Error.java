package com.taobao.zcache;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class Error implements Serializable {
    private final int code;
    private final String message;

    public Error(int i12, String str) {
        this.code = i12;
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
