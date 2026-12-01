package com.alibaba.wireless.security.open;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SecException extends Exception {
    public static final int ERROR_NULL_CONTEXT = -100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15144a;

    public SecException(int i12) {
        this.f15144a = i12;
    }

    public int getErrorCode() {
        return this.f15144a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printStream);
    }

    public void setErrorCode(int i12) {
        this.f15144a = i12;
    }

    public SecException(String str, int i12) {
        super(str);
        this.f15144a = i12;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("ErrorCode = " + getErrorCode());
        super.printStackTrace(printWriter);
    }

    public SecException(String str, Throwable th2, int i12) {
        super(str, th2);
        this.f15144a = i12;
    }

    public SecException(Throwable th2, int i12) {
        super(th2);
        this.f15144a = i12;
    }
}
