package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.i;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public interface h {

    public interface a extends h {

        /* JADX INFO: renamed from: kotlin.coroutines.h$a$a, reason: collision with other inner class name */
        public static final class C0690a {
            @NotNull
            public static h a(@NotNull a aVar, @NotNull b<?> key) {
                i.f(key, "key");
                return i.a(aVar.getKey(), key) ? EmptyCoroutineContext.INSTANCE : aVar;
            }

            @NotNull
            public static h b(@NotNull h context, @NotNull a aVar) {
                i.f(context, "context");
                return context == EmptyCoroutineContext.INSTANCE ? aVar : (h) context.fold(aVar, new g());
            }
        }

        @NotNull
        b<?> getKey();
    }

    public interface b<E extends a> {
    }

    <R> R fold(R r6, @NotNull p<? super R, ? super a, ? extends R> pVar);

    @Nullable
    <E extends a> E get(@NotNull b<E> bVar);

    @NotNull
    h minusKey(@NotNull b<?> bVar);

    @NotNull
    h plus(@NotNull h hVar);
}
