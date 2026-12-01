package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,269:1\n107#1,7:270\n1#2:277\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n115#1:270,7\n*E\n"})
public abstract class e<N extends e<N>> {

    @NotNull
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next");

    @NotNull
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev");

    @Volatile
    @Nullable
    private volatile Object _next;

    @Volatile
    @Nullable
    private volatile Object _prev;

    public e(@Nullable a0 a0Var) {
        this._prev = a0Var;
    }

    public final void a() {
        b.lazySet(this, null);
    }

    @Nullable
    public final N b() {
        Object obj = a.get(this);
        if (obj == d.a) {
            return null;
        }
        return (N) obj;
    }

    public abstract boolean c();

    public final void d() {
        e eVarB;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            e eVar = (e) atomicReferenceFieldUpdater.get(this);
            while (eVar != null && eVar.c()) {
                eVar = (e) atomicReferenceFieldUpdater.get(eVar);
            }
            e eVarB2 = b();
            kotlin.jvm.internal.i.c(eVarB2);
            while (eVarB2.c() && (eVarB = eVarB2.b()) != null) {
                eVarB2 = eVarB;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(eVarB2);
                e eVar2 = ((e) obj) == null ? null : eVar;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(eVarB2, obj, eVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(eVarB2) != obj) {
                    }
                }
            }
            if (eVar != null) {
                a.set(eVar, eVarB2);
            }
            if (!eVarB2.c() || eVarB2.b() == null) {
                if (eVar == null || !eVar.c()) {
                    return;
                }
            }
        }
    }
}
