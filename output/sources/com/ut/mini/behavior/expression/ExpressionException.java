package com.ut.mini.behavior.expression;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ExpressionException extends RuntimeException {
    private Throwable mRootCause;

    public ExpressionException() {
    }

    public Throwable getRootCause() {
        return this.mRootCause;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (getMessage() == null) {
            return this.mRootCause.toString();
        }
        if (this.mRootCause == null) {
            return getMessage();
        }
        return getMessage() + ": " + this.mRootCause;
    }

    public ExpressionException(String str) {
        super(str);
    }

    public ExpressionException(Throwable th2) {
        this.mRootCause = th2;
    }

    public ExpressionException(String str, Throwable th2) {
        super(str);
        this.mRootCause = th2;
    }
}
