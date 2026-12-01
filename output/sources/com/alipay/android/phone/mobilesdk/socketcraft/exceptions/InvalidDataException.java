package com.alipay.android.phone.mobilesdk.socketcraft.exceptions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InvalidDataException extends Exception {
    private static final long serialVersionUID = 3731842424390998726L;
    private int closecode;

    public InvalidDataException(int i12) {
        this.closecode = i12;
    }

    public int getCloseCode() {
        return this.closecode;
    }

    public InvalidDataException(int i12, String str) {
        super(str);
        this.closecode = i12;
    }

    public InvalidDataException(int i12, Throwable th2) {
        super(th2);
        this.closecode = i12;
    }

    public InvalidDataException(int i12, String str, Throwable th2) {
        super(str, th2);
        this.closecode = i12;
    }
}
