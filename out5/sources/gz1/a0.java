package gz1;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 {
    public static final z a = new z(false, new byte[0], 0, 0);
    public static final int b;
    public static final AtomicReference<z>[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference<z>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        c = atomicReferenceArr;
    }

    @JvmStatic
    public static final void a(@NotNull z segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        if (segment.f != null || segment.g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.d) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.i.e(threadCurrentThread, "Thread.currentThread()");
        AtomicReference<z> atomicReference = c[(int) (threadCurrentThread.getId() & (((long) b) - 1))];
        z zVar = atomicReference.get();
        if (zVar == a) {
            return;
        }
        int i = zVar != null ? zVar.c : 0;
        if (i >= 65536) {
            return;
        }
        segment.f = zVar;
        segment.b = 0;
        segment.c = i + 8192;
        while (!atomicReference.compareAndSet(zVar, segment)) {
            if (atomicReference.get() != zVar) {
                segment.f = null;
                return;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final z b() {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.i.e(threadCurrentThread, "Thread.currentThread()");
        AtomicReference<z> atomicReference = c[(int) (threadCurrentThread.getId() & (((long) b) - 1))];
        z zVar = a;
        z andSet = atomicReference.getAndSet(zVar);
        if (andSet == zVar) {
            return new z();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new z();
        }
        atomicReference.set(andSet.f);
        andSet.f = null;
        andSet.c = 0;
        return andSet;
    }
}
