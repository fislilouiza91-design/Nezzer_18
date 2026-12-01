package com.uc.webview.base;

import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class UCKnownException extends RuntimeException {
    public static final int CODE_DEFAULT = -1;
    private int mCode;
    private String mCodeDescription;
    private String mMessage;

    public UCKnownException(ErrorCode errorCode, String str, Throwable th2) {
        this(errorCode.code, str, th2);
        this.mCodeDescription = errorCode.toString();
    }

    public final int errCode() {
        return this.mCode;
    }

    public final String errCodeDescription() {
        return this.mCodeDescription;
    }

    public final String errMsg() {
        return this.mMessage;
    }

    public final Throwable getRootCause() {
        Throwable cause = this;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mCode);
        if (!TextUtils.isEmpty(this.mCodeDescription)) {
            sb2.append(Constants.Symbol.COLON);
            sb2.append(this.mCodeDescription);
        }
        sb2.append(Constants.Symbol.COLON);
        sb2.append(super.toString());
        return sb2.toString();
    }

    public UCKnownException(int i12, String str, Throwable th2) {
        super(TextUtils.isEmpty(str) ? String.valueOf(i12) : str, th2);
        this.mCodeDescription = null;
        this.mMessage = null;
        this.mCode = i12;
        this.mMessage = TextUtils.isEmpty(str) ? String.valueOf(this.mCode) : str;
        if (this.mCode == -1) {
            while (th2 != null) {
                if (th2 instanceof UCKnownException) {
                    UCKnownException uCKnownException = (UCKnownException) th2;
                    this.mCode = uCKnownException.mCode;
                    this.mCodeDescription = uCKnownException.mCodeDescription;
                    if (TextUtils.isEmpty(this.mMessage)) {
                        this.mMessage = uCKnownException.mMessage;
                        return;
                    }
                    return;
                }
                if (th2.getCause() == null || th2.getCause() == th2) {
                    return;
                } else {
                    th2 = th2.getCause();
                }
            }
        }
    }

    public UCKnownException(Throwable th2) {
        this(-1, (String) null, th2);
    }
}
