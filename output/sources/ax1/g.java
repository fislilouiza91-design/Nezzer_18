package ax1;

import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
public abstract class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public long f5311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @NotNull
    public h f5312b;

    public g(long j12, @NotNull h hVar) {
        this.f5311a = j12;
        this.f5312b = hVar;
    }

    public g() {
        this(0L, j.f5321g);
    }
}
