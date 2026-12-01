package kotlinx.coroutines.selects;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.BufferedChannel;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<Q> implements g {

    @NotNull
    public final BufferedChannel a;

    @NotNull
    public final FunctionReferenceImpl b;

    @NotNull
    public final FunctionReferenceImpl c;

    @Nullable
    public final q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull BufferedChannel bufferedChannel, @NotNull q qVar, @NotNull q qVar2, @Nullable q qVar3) {
        this.a = bufferedChannel;
        this.b = (FunctionReferenceImpl) qVar;
        this.c = (FunctionReferenceImpl) qVar2;
        this.d = qVar3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.FunctionReferenceImpl, kv1.q<java.lang.Object, kotlinx.coroutines.selects.i<?>, java.lang.Object, kotlin.l>] */
    @Override // kotlinx.coroutines.selects.g
    @NotNull
    public final q<Object, i<?>, Object, kotlin.l> a() {
        return this.b;
    }

    @Override // kotlinx.coroutines.selects.g
    @Nullable
    public final q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> b() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.FunctionReferenceImpl, kv1.q<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object>] */
    @Override // kotlinx.coroutines.selects.g
    @NotNull
    public final q<Object, Object, Object, Object> c() {
        return this.c;
    }

    @Override // kotlinx.coroutines.selects.g
    @NotNull
    public final Object d() {
        return this.a;
    }
}
