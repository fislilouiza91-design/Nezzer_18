package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.PublishedApi;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
public final class n0<T> extends kotlinx.coroutines.internal.z<T> {

    @NotNull
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(n0.class, "_decision");

    @Volatile
    @JvmField
    private volatile int _decision;

    public n0() {
        throw null;
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.n1
    public final void u(@Nullable Object obj) {
        v(obj);
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.n1
    public final void v(@Nullable Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = e;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                kotlinx.coroutines.internal.k.a(w.a(obj), IntrinsicsKt__IntrinsicsJvmKt.c(this.d));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
