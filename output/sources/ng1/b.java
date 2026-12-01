package ng1;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f62938a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ReentrantReadWriteLock f62939b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f62940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f62941d;

    public static void a() {
        if (f62941d) {
            return;
        }
        f62939b.writeLock().lock();
        try {
            if (!f62941d) {
                f62940c = PreferenceManager.getDefaultSharedPreferences(com.facebook.p.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f62941d = true;
            }
        } finally {
            f62939b.writeLock().unlock();
        }
    }
}
