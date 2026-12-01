package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
@SourceDebugExtension({"SMAP\nAtomic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Atomic.kt\nkotlinx/coroutines/internal/AtomicOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public abstract class b<T> extends w {

    @NotNull
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");

    @Volatile
    @Nullable
    private volatile Object _consensus = a.a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.w
    @Nullable
    public final Object a(@Nullable Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        c0 c0Var = a.a;
        if (obj2 == c0Var) {
            c0 c0VarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c0Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c0Var, c0VarC)) {
                    if (atomicReferenceFieldUpdater.get(this) != c0Var) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                    }
                }
                obj2 = c0VarC;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t, @Nullable Object obj);

    @Nullable
    public abstract c0 c(Object obj);
}
