package org.android.spdy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpdyErrorException extends RuntimeException {
    private int error;

    public SpdyErrorException(int i12) {
        this.error = i12;
    }

    public int SpdyErrorGetCode() {
        return this.error;
    }

    public SpdyErrorException(String str, int i12) {
        super(str);
        this.error = i12;
    }

    public SpdyErrorException(String str, Throwable th2, int i12) {
        super(str, th2);
        this.error = i12;
    }

    public SpdyErrorException(Throwable th2, int i12) {
        super(th2);
        this.error = i12;
    }
}
