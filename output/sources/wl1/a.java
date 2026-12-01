package wl1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f72206b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f72208d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorC1044a f72209a = new ExecutorC1044a();

    /* JADX INFO: renamed from: wl1.a$a, reason: collision with other inner class name */
    public static class ExecutorC1044a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f72207c = iAvailableProcessors + 1;
        f72208d = (iAvailableProcessors * 2) + 1;
    }
}
