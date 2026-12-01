package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/ChannelSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3055:1\n1#2:3056\n*E\n"})
public final class h<E> extends a0<h<E>> {

    @Nullable
    public final BufferedChannel<E> e;

    @NotNull
    public final AtomicReferenceArray f;

    public h(long j, @Nullable h<E> hVar, @Nullable BufferedChannel<E> bufferedChannel, int i) {
        super(j, hVar, i);
        this.e = bufferedChannel;
        this.f = new AtomicReferenceArray(b.b * 2);
    }

    @Override // kotlinx.coroutines.internal.a0
    public final int f() {
        return b.b;
    }

    @Override // kotlinx.coroutines.internal.a0
    public final void g(int i, @NotNull kotlin.coroutines.h hVar) {
        BufferedChannel<E> bufferedChannel;
        int i2 = b.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.f.get(i * 2);
        while (true) {
            Object objK = k(i);
            boolean z2 = objK instanceof h2;
            bufferedChannel = this.e;
            if (z2 || (objK instanceof s)) {
                if (j(i, objK, z ? b.j : b.k)) {
                    m(i, null);
                    l(i, !z);
                    if (z) {
                        kotlin.jvm.internal.i.c(bufferedChannel);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == b.j || objK == b.k) {
                    break;
                }
                if (objK != b.g && objK != b.f) {
                    if (objK == b.i || objK == b.d || objK == b.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i, null);
        if (z) {
            kotlin.jvm.internal.i.c(bufferedChannel);
        }
    }

    public final boolean j(int i, @Nullable Object obj, @Nullable Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f;
        int i2 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public final Object k(int i) {
        return this.f.get((i * 2) + 1);
    }

    public final void l(int i, boolean z) {
        if (z) {
            BufferedChannel<E> bufferedChannel = this.e;
            kotlin.jvm.internal.i.c(bufferedChannel);
            bufferedChannel.Q((this.c * ((long) b.b)) + ((long) i));
        }
        h();
    }

    public final void m(int i, Object obj) {
        this.f.lazySet(i * 2, obj);
    }

    public final void n(int i, @Nullable c0 c0Var) {
        this.f.set((i * 2) + 1, c0Var);
    }
}
