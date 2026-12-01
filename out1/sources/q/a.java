package q;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f15353c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f15354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f15355b;

    public static synchronized a a() {
        try {
            if (f15353c == null) {
                a aVar = new a();
                aVar.f15354a = null;
                aVar.f15355b = null;
                aVar.f15354a = Executors.newSingleThreadExecutor();
                aVar.f15355b = Executors.newFixedThreadPool(20);
                f15353c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15353c;
    }
}
