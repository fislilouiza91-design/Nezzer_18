package ts1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static final int a;
    public static final int b;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors + 1;
        b = (iAvailableProcessors * 2) + 1;
    }
}
