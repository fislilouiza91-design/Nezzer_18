package ax1;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final String f5315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public static final long f5316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public static final int f5317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public static final int f5318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public static final long f5319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final d f5320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final h f5321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final h f5322h;

    static {
        String property;
        int i12 = e0.f60052a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f5315a = property;
        f5316b = d0.a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i13 = e0.f60052a;
        if (i13 < 2) {
            i13 = 2;
        }
        f5317c = d0.b(i13, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f5318d = d0.b(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f5319e = TimeUnit.SECONDS.toNanos(d0.a("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f5320f = d.f5309a;
        f5321g = new h(0);
        f5322h = new h(1);
    }
}
