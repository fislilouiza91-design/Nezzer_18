package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f58128a = new j();

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final List<Type> a() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final boolean c() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @Nullable
    public final Object call(@NotNull Object[] args) {
        kotlin.jvm.internal.i.f(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        kotlin.jvm.internal.i.e(TYPE, "TYPE");
        return TYPE;
    }
}
