package p51;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k extends eb0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static k f65543a;

    public static k a() {
        if (f65543a == null) {
            synchronized (k.class) {
                try {
                    if (f65543a == null) {
                        f65543a = new k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65543a;
    }
}
