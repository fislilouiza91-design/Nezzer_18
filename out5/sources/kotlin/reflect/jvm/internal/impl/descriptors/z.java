package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface z extends i {
    @Nullable
    <T> T A0(@NotNull y<T> yVar);

    boolean F(@NotNull z zVar);

    @NotNull
    j0 c0(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @NotNull
    qv1.l j();

    @NotNull
    Collection<kotlin.reflect.jvm.internal.impl.name.c> m(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar);

    @NotNull
    List<z> s0();
}
