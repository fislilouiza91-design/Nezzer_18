package dp;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f51454b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f51455a = new CopyOnWriteArrayList();

    public static b a() {
        if (f51454b == null) {
            synchronized (b.class) {
                try {
                    if (f51454b == null) {
                        f51454b = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51454b;
    }
}
