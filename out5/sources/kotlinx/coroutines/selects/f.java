package kotlinx.coroutines.selects;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<P, Q> implements g {

    @NotNull
    public final kotlinx.coroutines.channels.c a;

    @NotNull
    public final FunctionReferenceImpl b;

    @NotNull
    public final q<Object, Object, Object, Object> c;

    /* JADX WARN: Multi-variable type inference failed */
    public f(kotlinx.coroutines.channels.c cVar, q qVar, q qVar2) {
        this.a = cVar;
        this.b = (FunctionReferenceImpl) qVar;
        this.c = qVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.FunctionReferenceImpl, kv1.q<java.lang.Object, kotlinx.coroutines.selects.i<?>, java.lang.Object, kotlin.l>] */
    @Override // kotlinx.coroutines.selects.g
    @NotNull
    public final q<Object, i<?>, Object, kotlin.l> a() {
        return this.b;
    }

    @Override // kotlinx.coroutines.selects.g
    @NotNull
    public final q<Object, Object, Object, Object> c() {
        return this.c;
    }
}
