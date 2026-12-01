package vm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f71586a;

    public static d a() {
        if (f71586a == null) {
            synchronized (e.class) {
                try {
                    if (f71586a == null) {
                        f71586a = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f71586a;
    }
}
