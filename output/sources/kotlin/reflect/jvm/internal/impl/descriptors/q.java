package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class q {
    @NotNull
    public abstract i1 a();

    @NotNull
    public abstract String b();

    public abstract boolean c(@Nullable p.b bVar, @NotNull m mVar, @NotNull i iVar);

    @NotNull
    public abstract q d();

    @NotNull
    public final String toString() {
        return a().b();
    }
}
