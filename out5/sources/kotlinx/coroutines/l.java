package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCancellableContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n*L\n1#1,386:1\n1#2:387\n19#3:388\n*S KotlinDebug\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n380#1:388\n*E\n"})
public final class l {
    @NotNull
    public static final <T> j<T> a(@NotNull kotlin.coroutines.e<? super T> eVar) {
        j<T> jVar;
        j<T> jVar2;
        if (!(eVar instanceof kotlinx.coroutines.internal.j)) {
            return new j<>(1, eVar);
        }
        kotlinx.coroutines.internal.j jVar3 = (kotlinx.coroutines.internal.j) eVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.h;
            Object obj = atomicReferenceFieldUpdater.get(jVar3);
            kotlinx.coroutines.internal.c0 c0Var = kotlinx.coroutines.internal.k.b;
            jVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(jVar3, c0Var);
                jVar2 = null;
                break;
            }
            if (obj instanceof j) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(jVar3, obj, c0Var)) {
                        jVar2 = (j) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(jVar3) == obj);
            } else if (obj != c0Var && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (jVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j.g;
            Object obj2 = atomicReferenceFieldUpdater2.get(jVar2);
            if (!(obj2 instanceof s) || ((s) obj2).d == null) {
                j.f.set(jVar2, 536870911);
                atomicReferenceFieldUpdater2.set(jVar2, b.a);
                jVar = jVar2;
            } else {
                jVar2.n();
            }
            if (jVar != null) {
                return jVar;
            }
        }
        return new j<>(2, eVar);
    }
}
