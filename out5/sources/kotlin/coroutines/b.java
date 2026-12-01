package kotlin.coroutines;

import kotlin.ExperimentalStdlibApi;
import kotlin.SinceKotlin;
import kotlin.coroutines.h.a;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
@ExperimentalStdlibApi
public abstract class b<B extends h.a, E extends B> implements h.b<E> {

    @NotNull
    public final Lambda a;

    @NotNull
    public final h.b<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.h$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kv1.l<? super kotlin.coroutines.h$a, ? extends E extends B>] */
    public b(@NotNull h.b<B> baseKey, @NotNull l<? super h.a, ? extends E> safeCast) {
        i.f(baseKey, "baseKey");
        i.f(safeCast, "safeCast");
        this.a = (Lambda) safeCast;
        this.b = baseKey instanceof b ? (h.b<B>) ((b) baseKey).b : baseKey;
    }
}
