package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import okhttp3.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f64656a = new LinkedHashSet();

    public final synchronized void a(@NotNull g0 route) {
        kotlin.jvm.internal.i.f(route, "route");
        this.f64656a.remove(route);
    }
}
