package ng1;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();

    @Nullable
    public static String c;
    public static volatile boolean d;

    public static void a() {
        if (d) {
            return;
        }
        b.writeLock().lock();
        try {
            if (!d) {
                c = PreferenceManager.getDefaultSharedPreferences(com.facebook.p.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                d = true;
            }
        } finally {
            b.writeLock().unlock();
        }
    }
}
