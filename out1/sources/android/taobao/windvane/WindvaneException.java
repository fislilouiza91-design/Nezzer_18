package android.taobao.windvane;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WindvaneException extends Exception {
    private static final long serialVersionUID = -4046535764429263458L;
    private int errorCode;

    public WindvaneException() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public WindvaneException(String str) {
        super(str);
    }

    public WindvaneException(String str, int i10) {
        super(str);
        this.errorCode = i10;
    }

    public WindvaneException(String str, Throwable th2) {
        super(str, th2);
    }

    public WindvaneException(Throwable th2) {
        super(th2);
    }

    public WindvaneException(Throwable th2, int i10) {
        super(th2);
        this.errorCode = i10;
    }
}
