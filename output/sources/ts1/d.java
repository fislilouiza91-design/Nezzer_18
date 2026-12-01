package ts1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f69689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f69690b;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f69689a = iAvailableProcessors + 1;
        f69690b = (iAvailableProcessors * 2) + 1;
    }
}
