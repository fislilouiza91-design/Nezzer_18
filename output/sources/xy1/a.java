package xy1;

import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public d f73480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f73481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f73482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73483d;

    public a(@NotNull String name, boolean z12) {
        i.f(name, "name");
        this.f73482c = name;
        this.f73483d = z12;
        this.f73481b = -1L;
    }

    public abstract long a();

    @NotNull
    public final String toString() {
        return this.f73482c;
    }
}
