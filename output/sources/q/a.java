package q;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f66072c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f66073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f66074b;

    public static synchronized a a() {
        try {
            if (f66072c == null) {
                a aVar = new a();
                aVar.f66073a = null;
                aVar.f66074b = null;
                aVar.f66073a = Executors.newSingleThreadExecutor();
                aVar.f66074b = Executors.newFixedThreadPool(20);
                f66072c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f66072c;
    }
}
