package xy1;

import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    @Nullable
    public d a;
    public long b;

    @NotNull
    public final String c;
    public final boolean d;

    public a(@NotNull String name, boolean z) {
        i.f(name, "name");
        this.c = name;
        this.d = z;
        this.b = -1L;
    }

    public abstract long a();

    @NotNull
    public final String toString() {
        return this.c;
    }
}
