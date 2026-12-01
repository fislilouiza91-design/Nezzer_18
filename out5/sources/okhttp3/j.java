package okhttp3;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    @NotNull
    public final okhttp3.internal.connection.i a;

    public j(int i, long j, @NotNull TimeUnit timeUnit) {
        kotlin.jvm.internal.i.f(timeUnit, "timeUnit");
        this.a = new okhttp3.internal.connection.i(xy1.e.h, i, j, timeUnit);
    }
}
