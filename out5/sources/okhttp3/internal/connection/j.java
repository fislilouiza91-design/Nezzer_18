package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import okhttp3.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {
    public final LinkedHashSet a = new LinkedHashSet();

    public final synchronized void a(@NotNull g0 route) {
        kotlin.jvm.internal.i.f(route, "route");
        this.a.remove(route);
    }
}
