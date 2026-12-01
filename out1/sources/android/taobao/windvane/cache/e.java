package android.taobao.windvane.cache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f214a;

    public static synchronized e a() {
        try {
            if (f214a == null) {
                f214a = new e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f214a;
    }
}
