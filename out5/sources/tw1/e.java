package tw1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    @NotNull
    public final z0 a;

    @NotNull
    public final e0 b;

    @NotNull
    public final e0 c;

    public e(@NotNull z0 z0Var, @NotNull e0 inProjection, @NotNull e0 outProjection) {
        i.f(inProjection, "inProjection");
        i.f(outProjection, "outProjection");
        this.a = z0Var;
        this.b = inProjection;
        this.c = outProjection;
    }
}
