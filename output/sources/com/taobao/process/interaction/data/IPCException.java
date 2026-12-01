package com.taobao.process.interaction.data;

import aq0.a0;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IPCException extends IOException {
    public int errorCode;
    public String errorMsg;

    public IPCException() {
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IPCException{errorCode=");
        sb2.append(this.errorCode);
        sb2.append(", errorMsg='");
        return a0.b(sb2, this.errorMsg, "'}");
    }

    public IPCException(String str) {
        super(str);
    }

    public IPCException(String str, Throwable th2) {
        super(str, th2);
    }

    public IPCException(Throwable th2) {
        super(th2);
    }

    public IPCException(int i12, String str) {
        this("errorCode:" + i12 + " errorMsg:" + str);
        this.errorCode = i12;
        this.errorMsg = str;
    }
}
