package android.taobao.windvane.cache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f734a;

    public static synchronized e a() {
        try {
            if (f734a == null) {
                f734a = new e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f734a;
    }
}
