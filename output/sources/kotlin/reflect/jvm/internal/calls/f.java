package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface f<M extends Member> {

    public static final class a {
        public static <M extends Member> void a(@NotNull f<? extends M> fVar, @NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            if (h.a(fVar) == args.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(h.a(fVar));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(com.alibaba.fastjson.serializer.b.c(args.length, " were provided.", sb2));
        }
    }

    @NotNull
    List<Type> a();

    M b();

    boolean c();

    @Nullable
    Object call(@NotNull Object[] objArr);

    @NotNull
    Type getReturnType();
}
