package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 2 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n1#1,269:1\n46#1,8:284\n107#2,7:270\n107#2,7:277\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n*L\n74#1:284,8\n27#1:270,7\n85#1:277,7\n*E\n"})
public final class d {

    @NotNull
    public static final c0 a = new c0("CLOSED");

    @NotNull
    public static final <S extends a0<S>> Object a(@NotNull S s, long j, @NotNull kv1.p<? super Long, ? super S, ? extends S> pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s.c >= j && !s.c()) {
                return s;
            }
            Object obj = e.a.get(s);
            c0 c0Var = a;
            if (obj == c0Var) {
                return c0Var;
            }
            S sInvoke = (S) ((e) obj);
            if (sInvoke == null) {
                sInvoke = pVar.invoke(Long.valueOf(s.c + 1), s);
                do {
                    atomicReferenceFieldUpdater = e.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s, null, sInvoke)) {
                        if (s.c()) {
                            s.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s) == null);
            }
            s = (Object) sInvoke;
        }
    }
}
