package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
public final class n extends j1 {

    @JvmField
    @NotNull
    public final j<?> e;

    public n(@NotNull j<?> jVar) {
        this.e = jVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th) {
        n1 n1VarI = i();
        j<?> jVar = this.e;
        jVar.getClass();
        CancellationException cancellationExceptionR = n1VarI.r();
        if (jVar.v()) {
            kotlin.coroutines.e<?> eVar = jVar.d;
            kotlin.jvm.internal.i.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            kotlinx.coroutines.internal.j jVar2 = (kotlinx.coroutines.internal.j) eVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.h;
                Object obj = atomicReferenceFieldUpdater.get(jVar2);
                kotlinx.coroutines.internal.c0 c0Var = kotlinx.coroutines.internal.k.b;
                if (kotlin.jvm.internal.i.a(obj, c0Var)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(jVar2, c0Var, cancellationExceptionR)) {
                        if (atomicReferenceFieldUpdater.get(jVar2) != c0Var) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(jVar2, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(jVar2) == obj);
                }
            }
        }
        jVar.c(cancellationExceptionR);
        if (jVar.v()) {
            return;
        }
        jVar.n();
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
        h(th);
        return kotlin.l.a;
    }
}
