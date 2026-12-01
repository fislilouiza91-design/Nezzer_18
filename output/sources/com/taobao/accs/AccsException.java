package com.taobao.accs;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AccsException extends Exception {
    private int mErrorCode;

    public AccsException(int i12) {
        this.mErrorCode = i12;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("errorCode = " + this.mErrorCode);
        super.printStackTrace(printStream);
    }

    public AccsException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("errorCode = " + this.mErrorCode);
        super.printStackTrace(printWriter);
    }

    public AccsException(String str, int i12) {
        super(str);
        this.mErrorCode = i12;
    }

    public AccsException(String str, Throwable th2, int i12) {
        super(str, th2);
        this.mErrorCode = i12;
    }

    public AccsException(Throwable th2, int i12) {
        super(th2);
        this.mErrorCode = i12;
    }
}
